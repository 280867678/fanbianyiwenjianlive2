package com.seven.movie.pay.mvp.model.entity.rep;

import com.seven.movie.commonservice.cache.entity.SessionUser;

/* loaded from: classes2.dex */
public class UserInfop {
    private boolean isNewRegist;
    private SessionUser userDetail;

    public boolean isNewRegist() {
        return this.isNewRegist;
    }

    public void setNewRegist(boolean z) {
        this.isNewRegist = z;
    }

    public SessionUser getUserDetail() {
        return this.userDetail;
    }

    public void setUserDetail(SessionUser sessionUser) {
        this.userDetail = sessionUser;
    }
}
