package com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.response.detail;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: Data.kt */
/* renamed from: com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.response.detail.Data */
/* loaded from: classes.dex */
public final class Data {
    private final int comic_id;
    private final String create_at;

    /* renamed from: id */
    private final int f2742id;
    private final String image;
    private final int list_id;
    private final int sort;
    private final String update_at;

    public Data(int i, String str, int i2, String str2, int i3, int i4, String str3) {
        outline.m3612n0(str, "create_at", str2, "image", str3, "update_at");
        this.comic_id = i;
        this.create_at = str;
        this.f2742id = i2;
        this.image = str2;
        this.list_id = i3;
        this.sort = i4;
        this.update_at = str3;
    }

    public static /* synthetic */ Data copy$default(Data data, int i, String str, int i2, String str2, int i3, int i4, String str3, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = data.comic_id;
        }
        if ((i5 & 2) != 0) {
            str = data.create_at;
        }
        String str4 = str;
        if ((i5 & 4) != 0) {
            i2 = data.f2742id;
        }
        int i6 = i2;
        if ((i5 & 8) != 0) {
            str2 = data.image;
        }
        String str5 = str2;
        if ((i5 & 16) != 0) {
            i3 = data.list_id;
        }
        int i7 = i3;
        if ((i5 & 32) != 0) {
            i4 = data.sort;
        }
        int i8 = i4;
        if ((i5 & 64) != 0) {
            str3 = data.update_at;
        }
        return data.copy(i, str4, i6, str5, i7, i8, str3);
    }

    public final int component1() {
        return this.comic_id;
    }

    public final String component2() {
        return this.create_at;
    }

    public final int component3() {
        return this.f2742id;
    }

    public final String component4() {
        return this.image;
    }

    public final int component5() {
        return this.list_id;
    }

    public final int component6() {
        return this.sort;
    }

    public final String component7() {
        return this.update_at;
    }

    public final Data copy(int i, String str, int i2, String str2, int i3, int i4, String str3) {
        C5964j.m2153e(str, "create_at");
        C5964j.m2153e(str2, "image");
        C5964j.m2153e(str3, "update_at");
        return new Data(i, str, i2, str2, i3, i4, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Data)) {
            return false;
        }
        Data data = (Data) obj;
        return this.comic_id == data.comic_id && C5964j.m2157a(this.create_at, data.create_at) && this.f2742id == data.f2742id && C5964j.m2157a(this.image, data.image) && this.list_id == data.list_id && this.sort == data.sort && C5964j.m2157a(this.update_at, data.update_at);
    }

    public final int getComic_id() {
        return this.comic_id;
    }

    public final String getCreate_at() {
        return this.create_at;
    }

    public final int getId() {
        return this.f2742id;
    }

    public final String getImage() {
        return this.image;
    }

    public final int getList_id() {
        return this.list_id;
    }

    public final int getSort() {
        return this.sort;
    }

    public final String getUpdate_at() {
        return this.update_at;
    }

    public int hashCode() {
        return this.update_at.hashCode() + outline.m3637b(this.sort, outline.m3637b(this.list_id, outline.m3647S(this.image, outline.m3637b(this.f2742id, outline.m3647S(this.create_at, Integer.hashCode(this.comic_id) * 31, 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Data(comic_id=");
        T.append(this.comic_id);
        T.append(", create_at=");
        T.append(this.create_at);
        T.append(", id=");
        T.append(this.f2742id);
        T.append(", image=");
        T.append(this.image);
        T.append(", list_id=");
        T.append(this.list_id);
        T.append(", sort=");
        T.append(this.sort);
        T.append(", update_at=");
        return outline.m3654L(T, this.update_at, ')');
    }
}
