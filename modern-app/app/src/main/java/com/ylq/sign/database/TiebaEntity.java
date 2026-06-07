package com.ylq.sign.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Entity class for Tieba (forum) data
 * Replaces old TiebaDb model with Room annotations
 */
@Entity(tableName = "tieba")
public class TiebaEntity {
    
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    private String name;
    private String cookie;
    private String avatarUrl;
    private long lastSignTime;
    private int totalSignDays;
    private boolean isActive;
    
    public TiebaEntity() {}
    
    public TiebaEntity(String name, String cookie) {
        this.name = name;
        this.cookie = cookie;
        this.lastSignTime = 0;
        this.totalSignDays = 0;
        this.isActive = true;
    }
    
    // Getters and Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getCookie() { return cookie; }
    public void setCookie(String cookie) { this.cookie = cookie; }
    
    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }
    
    public long getLastSignTime() { return lastSignTime; }
    public void setLastSignTime(long lastSignTime) { this.lastSignTime = lastSignTime; }
    
    public int getTotalSignDays() { return totalSignDays; }
    public void setTotalSignDays(int totalSignDays) { this.totalSignDays = totalSignDays; }
    
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}
