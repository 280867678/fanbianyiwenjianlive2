package com.limit.shortvideo.p348dc;

import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.shortvideo.dc.UpLoadVideoResult */
/* loaded from: classes.dex */
public final class UpLoadVideoResult {
    private final String src;
    private final String time;
    private final String type;

    public UpLoadVideoResult(String str, String str2, String str3) {
        C7234l.m30617e(str, "type");
        C7234l.m30617e(str2, "time");
        C7234l.m30617e(str3, "src");
        this.type = str;
        this.time = str2;
        this.src = str3;
    }

    public static /* synthetic */ UpLoadVideoResult copy$default(UpLoadVideoResult upLoadVideoResult, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = upLoadVideoResult.type;
        }
        if ((i & 2) != 0) {
            str2 = upLoadVideoResult.time;
        }
        if ((i & 4) != 0) {
            str3 = upLoadVideoResult.src;
        }
        return upLoadVideoResult.copy(str, str2, str3);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.time;
    }

    public final String component3() {
        return this.src;
    }

    public final UpLoadVideoResult copy(String str, String str2, String str3) {
        C7234l.m30617e(str, "type");
        C7234l.m30617e(str2, "time");
        C7234l.m30617e(str3, "src");
        return new UpLoadVideoResult(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpLoadVideoResult)) {
            return false;
        }
        UpLoadVideoResult upLoadVideoResult = (UpLoadVideoResult) obj;
        return C7234l.m30613a(this.type, upLoadVideoResult.type) && C7234l.m30613a(this.time, upLoadVideoResult.time) && C7234l.m30613a(this.src, upLoadVideoResult.src);
    }

    public final String getSrc() {
        return this.src;
    }

    public final String getTime() {
        return this.time;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.time.hashCode()) * 31) + this.src.hashCode();
    }

    public String toString() {
        return "UpLoadVideoResult(type=" + this.type + ", time=" + this.time + ", src=" + this.src + ')';
    }
}
