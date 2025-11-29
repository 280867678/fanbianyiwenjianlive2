package com.limit.shortvideo.p348dc;

import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.shortvideo.dc.LongAdDataItem */
/* loaded from: classes.dex */
public final class LongAdDataItem {

    /* renamed from: id */
    private final String f22472id;
    private final int time;
    private final int type;
    private final String url_path;

    public LongAdDataItem(String str, int i, String str2, int i2) {
        C7234l.m30617e(str, "url_path");
        C7234l.m30617e(str2, "id");
        this.url_path = str;
        this.type = i;
        this.f22472id = str2;
        this.time = i2;
    }

    public /* synthetic */ LongAdDataItem(String str, int i, String str2, int i2, int i3, C7229g c7229g) {
        this((i3 & 1) != 0 ? "" : str, i, (i3 & 4) != 0 ? "" : str2, i2);
    }

    public static /* synthetic */ LongAdDataItem copy$default(LongAdDataItem longAdDataItem, String str, int i, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = longAdDataItem.url_path;
        }
        if ((i3 & 2) != 0) {
            i = longAdDataItem.type;
        }
        if ((i3 & 4) != 0) {
            str2 = longAdDataItem.f22472id;
        }
        if ((i3 & 8) != 0) {
            i2 = longAdDataItem.time;
        }
        return longAdDataItem.copy(str, i, str2, i2);
    }

    public final String component1() {
        return this.url_path;
    }

    public final int component2() {
        return this.type;
    }

    public final String component3() {
        return this.f22472id;
    }

    public final int component4() {
        return this.time;
    }

    public final LongAdDataItem copy(String str, int i, String str2, int i2) {
        C7234l.m30617e(str, "url_path");
        C7234l.m30617e(str2, "id");
        return new LongAdDataItem(str, i, str2, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongAdDataItem)) {
            return false;
        }
        LongAdDataItem longAdDataItem = (LongAdDataItem) obj;
        return C7234l.m30613a(this.url_path, longAdDataItem.url_path) && this.type == longAdDataItem.type && C7234l.m30613a(this.f22472id, longAdDataItem.f22472id) && this.time == longAdDataItem.time;
    }

    public final String getId() {
        return this.f22472id;
    }

    public final int getTime() {
        return this.time;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUrl_path() {
        return this.url_path;
    }

    public int hashCode() {
        return (((((this.url_path.hashCode() * 31) + this.type) * 31) + this.f22472id.hashCode()) * 31) + this.time;
    }

    public String toString() {
        return "LongAdDataItem(url_path=" + this.url_path + ", type=" + this.type + ", id=" + this.f22472id + ", time=" + this.time + ')';
    }
}
