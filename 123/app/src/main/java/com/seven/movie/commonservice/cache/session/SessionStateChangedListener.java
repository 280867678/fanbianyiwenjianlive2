package com.seven.movie.commonservice.cache.session;

/* loaded from: classes10.dex */
public interface SessionStateChangedListener {
    void onTokenInfoChanged(SessionManager sessionManager);

    void onUserInfoChanged(SessionManager sessionManager);
}
