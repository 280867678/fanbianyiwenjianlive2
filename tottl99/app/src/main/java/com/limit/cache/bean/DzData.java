package com.limit.cache.bean;

import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class DzData {
    private final String gameCode;
    private final String mobileUrl;
    private final String pcUrl;
    private final String zhGname;

    public DzData(String str, String str2, String str3, String str4) {
        C7234l.m30617e(str, "gameCode");
        C7234l.m30617e(str2, "zhGname");
        C7234l.m30617e(str3, "pcUrl");
        C7234l.m30617e(str4, "mobileUrl");
        this.gameCode = str;
        this.zhGname = str2;
        this.pcUrl = str3;
        this.mobileUrl = str4;
    }

    public static /* synthetic */ DzData copy$default(DzData dzData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dzData.gameCode;
        }
        if ((i & 2) != 0) {
            str2 = dzData.zhGname;
        }
        if ((i & 4) != 0) {
            str3 = dzData.pcUrl;
        }
        if ((i & 8) != 0) {
            str4 = dzData.mobileUrl;
        }
        return dzData.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.gameCode;
    }

    public final String component2() {
        return this.zhGname;
    }

    public final String component3() {
        return this.pcUrl;
    }

    public final String component4() {
        return this.mobileUrl;
    }

    public final DzData copy(String str, String str2, String str3, String str4) {
        C7234l.m30617e(str, "gameCode");
        C7234l.m30617e(str2, "zhGname");
        C7234l.m30617e(str3, "pcUrl");
        C7234l.m30617e(str4, "mobileUrl");
        return new DzData(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DzData)) {
            return false;
        }
        DzData dzData = (DzData) obj;
        return C7234l.m30613a(this.gameCode, dzData.gameCode) && C7234l.m30613a(this.zhGname, dzData.zhGname) && C7234l.m30613a(this.pcUrl, dzData.pcUrl) && C7234l.m30613a(this.mobileUrl, dzData.mobileUrl);
    }

    public final String getGameCode() {
        return this.gameCode;
    }

    public final String getMobileUrl() {
        return this.mobileUrl;
    }

    public final String getPcUrl() {
        return this.pcUrl;
    }

    public final String getZhGname() {
        return this.zhGname;
    }

    public int hashCode() {
        return (((((this.gameCode.hashCode() * 31) + this.zhGname.hashCode()) * 31) + this.pcUrl.hashCode()) * 31) + this.mobileUrl.hashCode();
    }

    public String toString() {
        return "DzData(gameCode=" + this.gameCode + ", zhGname=" + this.zhGname + ", pcUrl=" + this.pcUrl + ", mobileUrl=" + this.mobileUrl + ')';
    }
}
