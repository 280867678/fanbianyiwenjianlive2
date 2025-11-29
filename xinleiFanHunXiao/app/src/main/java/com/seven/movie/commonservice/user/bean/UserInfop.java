package com.seven.movie.commonservice.user.bean;

import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.cache.entity.SessionUser;

/* loaded from: classes10.dex */
public class UserInfop {
    private boolean isNewRegist;
    private SessionUser userDetail;
    private String withdrawTimeLimit;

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

    public String getWithdrawTimeLimit() {
        return StringUtils.emptyString(this.withdrawTimeLimit);
    }

    public void setWithdrawTimeLimit(String str) {
        this.withdrawTimeLimit = str;
    }
}
