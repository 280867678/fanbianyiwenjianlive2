package com.qq.ssw.v2.nidongde.manmanlu.api.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p127dc.C1557u;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: ManManLuComic.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComic */
/* loaded from: classes.dex */
public final class ManManLuComic implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private final int chapter;
    private final String cover_path;

    /* renamed from: id */
    private final int f2852id;
    private final String name;
    private final int pages;
    private final String series;

    /* compiled from: ManManLuComic.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComic$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<ManManLuComic> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ManManLuComic createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new ManManLuComic(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ManManLuComic[] newArray(int i) {
            return new ManManLuComic[i];
        }
    }

    public ManManLuComic(int i, String str, String str2, String str3, int i2, int i3) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "cover_path");
        this.f2852id = i;
        this.name = str;
        this.cover_path = str2;
        this.series = str3;
        this.pages = i2;
        this.chapter = i3;
    }

    public static /* synthetic */ ManManLuComic copy$default(ManManLuComic manManLuComic, int i, String str, String str2, String str3, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = manManLuComic.f2852id;
        }
        if ((i4 & 2) != 0) {
            str = manManLuComic.name;
        }
        String str4 = str;
        if ((i4 & 4) != 0) {
            str2 = manManLuComic.cover_path;
        }
        String str5 = str2;
        if ((i4 & 8) != 0) {
            str3 = manManLuComic.series;
        }
        String str6 = str3;
        if ((i4 & 16) != 0) {
            i2 = manManLuComic.pages;
        }
        int i5 = i2;
        if ((i4 & 32) != 0) {
            i3 = manManLuComic.chapter;
        }
        return manManLuComic.copy(i, str4, str5, str6, i5, i3);
    }

    public final int component1() {
        return this.f2852id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.cover_path;
    }

    public final String component4() {
        return this.series;
    }

    public final int component5() {
        return this.pages;
    }

    public final int component6() {
        return this.chapter;
    }

    public final ManManLuComic copy(int i, String str, String str2, String str3, int i2, int i3) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "cover_path");
        return new ManManLuComic(i, str, str2, str3, i2, i3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuComic)) {
            return false;
        }
        ManManLuComic manManLuComic = (ManManLuComic) obj;
        return this.f2852id == manManLuComic.f2852id && C5964j.m2157a(this.name, manManLuComic.name) && C5964j.m2157a(this.cover_path, manManLuComic.cover_path) && C5964j.m2157a(this.series, manManLuComic.series) && this.pages == manManLuComic.pages && this.chapter == manManLuComic.chapter;
    }

    public final int getChapter() {
        return this.chapter;
    }

    public final String getCover_path() {
        return this.cover_path;
    }

    public final int getId() {
        return this.f2852id;
    }

    public final String getImgUrl() {
        return C5964j.m2149i(C1557u.f7729d, this.cover_path);
    }

    public final String getName() {
        return this.name;
    }

    public final int getPages() {
        return this.pages;
    }

    public final String getSeries() {
        return this.series;
    }

    public final String getTitle() {
        String str = this.series;
        return str == null ? this.name : str;
    }

    public int hashCode() {
        int S = outline.m3647S(this.cover_path, outline.m3647S(this.name, Integer.hashCode(this.f2852id) * 31, 31), 31);
        String str = this.series;
        return Integer.hashCode(this.chapter) + outline.m3637b(this.pages, (S + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ManManLuComic(id=");
        T.append(this.f2852id);
        T.append(", name=");
        T.append(this.name);
        T.append(", cover_path=");
        T.append(this.cover_path);
        T.append(", series=");
        T.append((Object) this.series);
        T.append(", pages=");
        T.append(this.pages);
        T.append(", chapter=");
        return outline.m3658H(T, this.chapter, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeInt(this.f2852id);
        parcel.writeString(this.name);
        parcel.writeString(this.cover_path);
        parcel.writeString(this.series);
        parcel.writeInt(this.pages);
        parcel.writeInt(this.chapter);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ManManLuComic(android.os.Parcel r9) {
        /*
            r8 = this;
            java.lang.String r0 = "parcel"
            tencent.p703vs.C5964j.m2153e(r9, r0)
            int r2 = r9.readInt()
            java.lang.String r3 = r9.readString()
            tencent.p703vs.C5964j.m2155c(r3)
            java.lang.String r0 = "parcel.readString()!!"
            tencent.p703vs.C5964j.m2154d(r3, r0)
            java.lang.String r4 = r9.readString()
            tencent.p703vs.C5964j.m2155c(r4)
            tencent.p703vs.C5964j.m2154d(r4, r0)
            java.lang.String r5 = r9.readString()
            int r6 = r9.readInt()
            int r7 = r9.readInt()
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.manmanlu.api.model.response.ManManLuComic.<init>(android.os.Parcel):void");
    }
}
