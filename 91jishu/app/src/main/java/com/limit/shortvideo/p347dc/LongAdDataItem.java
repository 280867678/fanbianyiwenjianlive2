package com.limit.shortvideo.p347dc;

import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.shortvideo.dc.LongAdDataItem */
/* loaded from: classes.dex */
public final class LongAdDataItem {

    /* renamed from: id */
    private final String f24624id;
    private final int time;
    private final int type;
    private final String url_path;

    public LongAdDataItem(String str, int i, String str2, int i2) {
        C7261l.m1863e(str, "url_path");
        C7261l.m1863e(str2, "id");
        this.url_path = str;
        this.type = i;
        this.f24624id = str2;
        this.time = i2;
    }

    public /* synthetic */ LongAdDataItem(String str, int i, String str2, int i2, int i3, C7256g c7256g) {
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
            str2 = longAdDataItem.f24624id;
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
        return this.f24624id;
    }

    public final int component4() {
        return this.time;
    }

    public final LongAdDataItem copy(String str, int i, String str2, int i2) {
        C7261l.m1863e(str, "url_path");
        C7261l.m1863e(str2, "id");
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
        return C7261l.m1867a(this.url_path, longAdDataItem.url_path) && this.type == longAdDataItem.type && C7261l.m1867a(this.f24624id, longAdDataItem.f24624id) && this.time == longAdDataItem.time;
    }

    public final String getId() {
        return this.f24624id;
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
        return (((((this.url_path.hashCode() * 31) + this.type) * 31) + this.f24624id.hashCode()) * 31) + this.time;
    }

    public String toString() {
        return "LongAdDataItem(url_path=" + this.url_path + ", type=" + this.type + ", id=" + this.f24624id + ", time=" + this.time + ')';
    }
}
