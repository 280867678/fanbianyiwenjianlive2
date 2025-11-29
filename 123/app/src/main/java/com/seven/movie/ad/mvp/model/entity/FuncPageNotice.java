package com.seven.movie.ad.mvp.model.entity;

import com.seven.movie.commonservice.cache.entity.SessionNotice;
import java.util.List;

/* loaded from: classes8.dex */
public class FuncPageNotice {
    private boolean isPop;
    private List<SessionNotice> sessionNotices;

    public boolean isPop() {
        return this.isPop;
    }

    public void setPop(boolean z) {
        this.isPop = z;
    }

    public List<SessionNotice> getSessionNotices() {
        return this.sessionNotices;
    }

    public void setSessionNotices(List<SessionNotice> list) {
        this.sessionNotices = list;
    }
}
