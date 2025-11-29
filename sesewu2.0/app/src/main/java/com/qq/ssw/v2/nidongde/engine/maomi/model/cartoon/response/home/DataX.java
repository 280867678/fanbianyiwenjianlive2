package com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.response.home;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: DataX.kt */
/* renamed from: com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.response.home.DataX */
/* loaded from: classes.dex */
public final class DataX {
    private final String descriptions;

    /* renamed from: id */
    private final int f2743id;
    private final String thumb;
    private final String title;

    public DataX(String str, int i, String str2, String str3) {
        outline.m3612n0(str, "descriptions", str2, "thumb", str3, "title");
        this.descriptions = str;
        this.f2743id = i;
        this.thumb = str2;
        this.title = str3;
    }

    public static /* synthetic */ DataX copy$default(DataX dataX, String str, int i, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dataX.descriptions;
        }
        if ((i2 & 2) != 0) {
            i = dataX.f2743id;
        }
        if ((i2 & 4) != 0) {
            str2 = dataX.thumb;
        }
        if ((i2 & 8) != 0) {
            str3 = dataX.title;
        }
        return dataX.copy(str, i, str2, str3);
    }

    public final String component1() {
        return this.descriptions;
    }

    public final int component2() {
        return this.f2743id;
    }

    public final String component3() {
        return this.thumb;
    }

    public final String component4() {
        return this.title;
    }

    public final DataX copy(String str, int i, String str2, String str3) {
        C5964j.m2153e(str, "descriptions");
        C5964j.m2153e(str2, "thumb");
        C5964j.m2153e(str3, "title");
        return new DataX(str, i, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataX)) {
            return false;
        }
        DataX dataX = (DataX) obj;
        return C5964j.m2157a(this.descriptions, dataX.descriptions) && this.f2743id == dataX.f2743id && C5964j.m2157a(this.thumb, dataX.thumb) && C5964j.m2157a(this.title, dataX.title);
    }

    public final String getDescriptions() {
        return this.descriptions;
    }

    public final int getId() {
        return this.f2743id;
    }

    public final String getThumb() {
        return this.thumb;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.title.hashCode() + outline.m3647S(this.thumb, outline.m3637b(this.f2743id, this.descriptions.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("DataX(descriptions=");
        T.append(this.descriptions);
        T.append(", id=");
        T.append(this.f2743id);
        T.append(", thumb=");
        T.append(this.thumb);
        T.append(", title=");
        return outline.m3654L(T, this.title, ')');
    }
}
