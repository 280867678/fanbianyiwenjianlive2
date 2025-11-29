package com.seven.movie.commonservice.cache.entity;

import androidx.annotation.Nullable;
import java.util.List;

public interface ISessionNotice {
    @Nullable
    List<SessionNotice> getSessionNotice();

    void setSessionNotice(List<SessionNotice> list);
}
