package com.seven.movie.commonservice.cache.entity;

import androidx.annotation.Nullable;

public interface ISessionToken {
    void clearToken();

    String getPromotionToken();

    @Nullable
    SessionToken getSessionToken();

    void setPromotionToken(String str);

    void setSessionToken(SessionToken sessionToken);
}
