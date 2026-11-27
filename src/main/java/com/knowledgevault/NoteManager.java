package com.knowledgevault;

import java.util.*;
import java.sql.*;

public class NoteManager {

    private ArrayList<Note> notes = new ArrayList<>();

    private HashMap<Integer, Note> noteMap = new HashMap<>();

    private HashSet<String> categories = new HashSet<>();

    public NoteManager() {
        loadNotes();
    }

    // Load notes from database
    public void loadNotes() {

        notes.clear();
        noteMap.clear();
        categories.clear();

        String sql = "SELECT * FROM notes";

        try (Connection con = Database.connect();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Note n = new Note(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("content"),
                        rs.getString("category"),
                        rs.getInt("favorite") == 1
                );

                notes.add(n);
                noteMap.put(n.getId(), n);
                categories.add(n.getCategory());
            }

        } catch (SQLException e) {

            System.out.println("Load Error: " + e.getMessage());
        }
    }

    // Add a new note
    public void addNote(String title, String content,
                        String category) {

        String sql = """
                INSERT INTO notes(title, content, category)
                VALUES(?,?,?)
                """;

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setString(2, content);
            ps.setString(3, category);

            ps.executeUpdate();

            loadNotes();

        } catch (SQLException e) {

            System.out.println("Add Error: " + e.getMessage());
        }
    }

    // Delete a note
    public void deleteNote(int id) {

        String sql = "DELETE FROM notes WHERE id=?";

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            loadNotes();

        } catch (SQLException e) {

            System.out.println("Delete Error: " + e.getMessage());
        }
    }

    // Toggle favourite status
    public void toggleFavorite(int id) {

        Note n = noteMap.get(id);

        if (n == null)
            return;

        String sql = "UPDATE notes SET favorite=? WHERE id=?";

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, n.isFavorite() ? 0 : 1);
            ps.setInt(2, id);

            ps.executeUpdate();

            loadNotes();

        } catch (SQLException e) {

            System.out.println("Favorite Error: " + e.getMessage());
        }
    }

    // Return all notes
    public ArrayList<Note> getNotes() {

        return new ArrayList<>(notes);
    }

    // Search using Streams
    public ArrayList<Note> search(String keyword) {

        return notes.stream()

                .filter(n ->
                        n.getTitle().toLowerCase()
                                .contains(keyword.toLowerCase())
                        ||
                        n.getContent().toLowerCase()
                                .contains(keyword.toLowerCase())
                )

                .collect(
                        ArrayList::new,
                        ArrayList::add,
                        ArrayList::addAll
                );
    }

    // Sort notes alphabetically
    public ArrayList<Note> sortByTitle() {

        ArrayList<Note> result =
                new ArrayList<>(notes);

        result.sort(
                Comparator.comparing(
                        Note::getTitle,
                        String.CASE_INSENSITIVE_ORDER
                )
        );

        return result;
    }

    // Return unique categories
    public HashSet<String> getCategories() {

        return new HashSet<>(categories);
    }
}