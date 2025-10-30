package com.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Import your Post class properly
import com.User.Post;
import com.User.UserDetails;

public class PostDAO {

    private Connection conn;

    // Constructor to initialize the connection
    public PostDAO(Connection conn) {
        this.conn = conn;
    }

    // Method to add a new note to the database
    public boolean addNotes(String title, String content, int userId) {
        String query = "INSERT INTO post(title, content, uid) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, title);
            ps.setString(2, content);
            ps.setInt(3, userId);

            int result = ps.executeUpdate();
            return result == 1;
        } catch (SQLException e) {
            e.printStackTrace(); // Use logging in real projects
            return false;
        }
    }

    // Method to fetch all notes for a specific user
    public List<Post> getData(int id) {
        List<Post> list = new ArrayList<>();
        
        try {
            String qu = "SELECT * FROM post WHERE uid = ? ORDER BY id DESC";
            PreparedStatement ps = conn.prepareStatement(qu);
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Post po = new Post();
                po.setId(rs.getInt("id"));
                po.setTitle(rs.getString("title"));
                po.setContent(rs.getString("content"));
                po.setPdate(rs.getTimestamp("date")); // Adjust column name if necessary
                list.add(po);
            }
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            e.printStackTrace(); // Use logging in real projects
        }
        
        return list;
    }
    public Post getDataById(int noteId) {
        Post p = null;
        try {
            String qu = "SELECT * FROM post WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(qu);
            ps.setInt(1, noteId);

            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                p = new Post();
                p.setId(rs.getInt("id"));
                p.setTitle(rs.getString("title"));
                p.setContent(rs.getString("content"));
                p.setPdate(rs.getTimestamp("date"));

                UserDetails user = new UserDetails();
                user.setId(rs.getInt("uid"));
                p.setUser(user);
            }
            rs.close();
            ps.close();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return p;
    }


    public boolean DeleteNotes(int nid) {
    	boolean f=false;
    	try {
    		String qu="delete from post where id=?";
    		
    		PreparedStatement ps=conn.prepareStatement(qu);
    		ps.setInt(1, nid);
    		int x=ps.executeUpdate();
    		if(x==1) {
    		f=true;
    		}
    	}
    	catch(Exception e) {
    		e.printStackTrace();
    	}
    	
    	return f;
    }
    
    public boolean PostUpdate(int nid,String ti,String co) {
    	boolean f=false;
    	try {
    		String qu="update post set title=?,content=? where id=?";
    		PreparedStatement ps=conn.prepareStatement(qu);
    		ps.setString(1, ti);
    		ps.setString(2, co);
    		ps.setInt(3, nid);
    		int i=ps.executeUpdate();
    		
    		if(i==1) {
    			f=true;
    		}
    	}
    	catch(Exception e) {
    		e.printStackTrace();
    	}
    	
    	return f;
    }
}




















