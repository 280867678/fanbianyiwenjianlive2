package com.seven.movie.commonservice.cache.entity;

import androidx.annotation.Nullable;

public interface ISessionBrand {
    String getDownloadUrl();

    String getPtUrl();

    @Nullable
    SessionBrand getSessionBrand();

    void setSessionBrand(SessionBrand sessionBrand);
}
