package com.seven.movie.commonservice.wallet.bean;

import com.common.use.util.StringUtils;

/* loaded from: classes10.dex */
public class Sharep {
    private String longAddr;
    private String shortAddr;

    public String getLongAddr() {
        return StringUtils.emptyString(this.longAddr);
    }

    public void setLongAddr(String str) {
        this.longAddr = str;
    }

    public String getShortAddr() {
        return StringUtils.emptyString(this.shortAddr);
    }

    public void setShortAddr(String str) {
        this.shortAddr = str;
    }
}
