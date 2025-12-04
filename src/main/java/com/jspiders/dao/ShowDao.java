package com.jspiders.dao;

import com.jspiders.entity.ShowEntity;

public interface ShowDao {
    void addShow(ShowEntity showEntity);
    ShowEntity getShow(long audiId);
    void updateShow(long audiId);
    void deleteShow(long audiId);
}
