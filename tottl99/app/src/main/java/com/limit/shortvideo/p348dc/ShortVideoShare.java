package com.limit.shortvideo.p348dc;

import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.shortvideo.dc.ShortVideoShare */
/* loaded from: classes.dex */
public final class ShortVideoShare {

    /* renamed from: id */
    private final String f22476id;
    private final String share_desc;
    private final String share_describe;
    private final int share_num;

    public ShortVideoShare(String str, String str2, String str3, int i) {
        C7234l.m30617e(str, "id");
        C7234l.m30617e(str2, "share_desc");
        C7234l.m30617e(str3, "share_describe");
        this.f22476id = str;
        this.share_desc = str2;
        this.share_describe = str3;
        this.share_num = i;
    }

    public static /* synthetic */ ShortVideoShare copy$default(ShortVideoShare shortVideoShare, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = shortVideoShare.f22476id;
        }
        if ((i2 & 2) != 0) {
            str2 = shortVideoShare.share_desc;
        }
        if ((i2 & 4) != 0) {
            str3 = shortVideoShare.share_describe;
        }
        if ((i2 & 8) != 0) {
            i = shortVideoShare.share_num;
        }
        return shortVideoShare.copy(str, str2, str3, i);
    }

    public final String component1() {
        return this.f22476id;
    }

    public final String component2() {
        return this.share_desc;
    }

    public final String component3() {
        return this.share_describe;
    }

    public final int component4() {
        return this.share_num;
    }

    public final ShortVideoShare copy(String str, String str2, String str3, int i) {
        C7234l.m30617e(str, "id");
        C7234l.m30617e(str2, "share_desc");
        C7234l.m30617e(str3, "share_describe");
        return new ShortVideoShare(str, str2, str3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortVideoShare)) {
            return false;
        }
        ShortVideoShare shortVideoShare = (ShortVideoShare) obj;
        return C7234l.m30613a(this.f22476id, shortVideoShare.f22476id) && C7234l.m30613a(this.share_desc, shortVideoShare.share_desc) && C7234l.m30613a(this.share_describe, shortVideoShare.share_describe) && this.share_num == shortVideoShare.share_num;
    }

    public final String getId() {
        return this.f22476id;
    }

    public final String getShare_desc() {
        return this.share_desc;
    }

    public final String getShare_describe() {
        return this.share_describe;
    }

    public final int getShare_num() {
        return this.share_num;
    }

    public int hashCode() {
        return (((((this.f22476id.hashCode() * 31) + this.share_desc.hashCode()) * 31) + this.share_describe.hashCode()) * 31) + this.share_num;
    }

    public String toString() {
        return "ShortVideoShare(id=" + this.f22476id + ", share_desc=" + this.share_desc + ", share_describe=" + this.share_describe + ", share_num=" + this.share_num + ')';
    }
}
