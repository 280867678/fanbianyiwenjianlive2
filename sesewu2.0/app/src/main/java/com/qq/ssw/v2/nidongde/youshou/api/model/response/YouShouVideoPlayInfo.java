package com.qq.ssw.v2.nidongde.youshou.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YouShouVideoDetail.kt */
/* renamed from: com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouVideoPlayInfo */
/* loaded from: classes.dex */
public final class YouShouVideoPlayInfo {
    private final String key;
    private final String m3u8;
    private final String sid;

    public YouShouVideoPlayInfo(String str, String str2, String str3) {
        outline.m3612n0(str, "m3u8", str2, "key", str3, "sid");
        this.m3u8 = str;
        this.key = str2;
        this.sid = str3;
    }

    public static /* synthetic */ YouShouVideoPlayInfo copy$default(YouShouVideoPlayInfo youShouVideoPlayInfo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = youShouVideoPlayInfo.m3u8;
        }
        if ((i & 2) != 0) {
            str2 = youShouVideoPlayInfo.key;
        }
        if ((i & 4) != 0) {
            str3 = youShouVideoPlayInfo.sid;
        }
        return youShouVideoPlayInfo.copy(str, str2, str3);
    }

    public final String component1() {
        return this.m3u8;
    }

    public final String component2() {
        return this.key;
    }

    public final String component3() {
        return this.sid;
    }

    public final YouShouVideoPlayInfo copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "m3u8");
        C5964j.m2153e(str2, "key");
        C5964j.m2153e(str3, "sid");
        return new YouShouVideoPlayInfo(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YouShouVideoPlayInfo)) {
            return false;
        }
        YouShouVideoPlayInfo youShouVideoPlayInfo = (YouShouVideoPlayInfo) obj;
        return C5964j.m2157a(this.m3u8, youShouVideoPlayInfo.m3u8) && C5964j.m2157a(this.key, youShouVideoPlayInfo.key) && C5964j.m2157a(this.sid, youShouVideoPlayInfo.sid);
    }

    public final String getKey() {
        return this.key;
    }

    public final String getM3u8() {
        return this.m3u8;
    }

    public final String getSid() {
        return this.sid;
    }

    public int hashCode() {
        return this.sid.hashCode() + outline.m3647S(this.key, this.m3u8.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YouShouVideoPlayInfo(m3u8=");
        T.append(this.m3u8);
        T.append(", key=");
        T.append(this.key);
        T.append(", sid=");
        return outline.m3654L(T, this.sid, ')');
    }
}
