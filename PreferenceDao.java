package com.aikeyboard;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface PreferenceDao {
    @Query("SELECT * FROM preferences")
    List<Preference> getAll();
    @Query("SELECT value FROM preferences WHERE key = :k LIMIT 1")
    String getValue(String k);
    @Insert
    long insert(Preference p);
    @Update
    void update(Preference p);
}
