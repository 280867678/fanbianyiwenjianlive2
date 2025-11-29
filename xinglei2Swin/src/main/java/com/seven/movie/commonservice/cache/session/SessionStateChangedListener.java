package com.seven.movie.commonservice.cache.session;

public interface SessionStateChangedListener {
    void onTokenInfoChanged(SessionManager sessionManager);

    void onUserInfoChanged(SessionManager sessionManager);
}
