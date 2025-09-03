package com.aikeyboard;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "preferences")
public class Preference {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String key;
    public String value;
    public Preference(int id, String key, String value) { this.id = id; this.key = key; this.value = value; }
}
