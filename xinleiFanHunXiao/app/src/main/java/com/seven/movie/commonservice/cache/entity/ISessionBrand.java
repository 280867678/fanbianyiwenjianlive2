package com.seven.movie.commonservice.cache.entity;

import androidx.annotation.Nullable;

/* loaded from: classes10.dex */
public interface ISessionBrand {
    String getDownloadUrl();

    String getPtUrl();

    @Nullable
    SessionBrand getSessionBrand();

    void setSessionBrand(SessionBrand sessionBrand);
}
