package com.limit.shortvideo.p352dc;

import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.shortvideo.dc.LongAdDataItem */
/* loaded from: classes.dex */
public final class LongAdDataItem {

    /* renamed from: id */
    private final String f25382id;
    private final int time;
    private final int type;
    private final String url_path;

    public LongAdDataItem(String str, int i, String str2, int i2) {
        C7603l.m1980e(str, "url_path");
        C7603l.m1980e(str2, "id");
        this.url_path = str;
        this.type = i;
        this.f25382id = str2;
        this.time = i2;
    }

    public /* synthetic */ LongAdDataItem(String str, int i, String str2, int i2, int i3, C7598g c7598g) {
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
            str2 = longAdDataItem.f25382id;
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
        return this.f25382id;
    }

    public final int component4() {
        return this.time;
    }

    public final LongAdDataItem copy(String str, int i, String str2, int i2) {
        C7603l.m1980e(str, "url_path");
        C7603l.m1980e(str2, "id");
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
        return C7603l.m1984a(this.url_path, longAdDataItem.url_path) && this.type == longAdDataItem.type && C7603l.m1984a(this.f25382id, longAdDataItem.f25382id) && this.time == longAdDataItem.time;
    }

    public final String getId() {
        return this.f25382id;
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
        return (((((this.url_path.hashCode() * 31) + this.type) * 31) + this.f25382id.hashCode()) * 31) + this.time;
    }

    public String toString() {
        return "LongAdDataItem(url_path=" + this.url_path + ", type=" + this.type + ", id=" + this.f25382id + ", time=" + this.time + ')';
    }
}
