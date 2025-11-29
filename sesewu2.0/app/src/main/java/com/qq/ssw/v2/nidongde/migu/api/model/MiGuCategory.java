package com.qq.ssw.v2.nidongde.migu.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: MiGuCategory.kt */
/* renamed from: com.qq.ssw.v2.nidongde.migu.api.model.MiGuCategory */
/* loaded from: classes.dex */
public final class MiGuCategory implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);

    /* renamed from: id */
    private final String f2889id;
    private final String name;

    /* compiled from: MiGuCategory.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.migu.api.model.MiGuCategory$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<MiGuCategory> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MiGuCategory createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new MiGuCategory(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MiGuCategory[] newArray(int i) {
            return new MiGuCategory[i];
        }
    }

    public MiGuCategory(String str, String str2) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "name");
        this.f2889id = str;
        this.name = str2;
    }

    public static /* synthetic */ MiGuCategory copy$default(MiGuCategory miGuCategory, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = miGuCategory.f2889id;
        }
        if ((i & 2) != 0) {
            str2 = miGuCategory.name;
        }
        return miGuCategory.copy(str, str2);
    }

    public final String component1() {
        return this.f2889id;
    }

    public final String component2() {
        return this.name;
    }

    public final MiGuCategory copy(String str, String str2) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "name");
        return new MiGuCategory(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiGuCategory)) {
            return false;
        }
        MiGuCategory miGuCategory = (MiGuCategory) obj;
        return C5964j.m2157a(this.f2889id, miGuCategory.f2889id) && C5964j.m2157a(this.name, miGuCategory.name);
    }

    public final String getId() {
        return this.f2889id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + (this.f2889id.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MiGuCategory(id=");
        T.append(this.f2889id);
        T.append(", name=");
        return outline.m3654L(T, this.name, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeString(this.f2889id);
        parcel.writeString(this.name);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MiGuCategory(android.os.Parcel r3) {
        /*
            r2 = this;
            java.lang.String r0 = "parcel"
            tencent.p703vs.C5964j.m2153e(r3, r0)
            java.lang.String r0 = r3.readString()
            tencent.p703vs.C5964j.m2155c(r0)
            java.lang.String r1 = "parcel.readString()!!"
            tencent.p703vs.C5964j.m2154d(r0, r1)
            java.lang.String r3 = r3.readString()
            tencent.p703vs.C5964j.m2155c(r3)
            tencent.p703vs.C5964j.m2154d(r3, r1)
            r2.<init>(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.migu.api.model.MiGuCategory.<init>(android.os.Parcel):void");
    }
}
