package com.qq.ssw.v2.nidongde.fiftygrey.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: FGStyle.kt */
/* renamed from: com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGStyle */
/* loaded from: classes.dex */
public final class FGStyle implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);

    /* renamed from: id */
    private final int f2748id;
    private final String name;

    /* compiled from: FGStyle.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGStyle$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<FGStyle> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FGStyle createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new FGStyle(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FGStyle[] newArray(int i) {
            return new FGStyle[i];
        }
    }

    public FGStyle(int i, String str) {
        C5964j.m2153e(str, "name");
        this.f2748id = i;
        this.name = str;
    }

    public static /* synthetic */ FGStyle copy$default(FGStyle fGStyle, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = fGStyle.f2748id;
        }
        if ((i2 & 2) != 0) {
            str = fGStyle.name;
        }
        return fGStyle.copy(i, str);
    }

    public final int component1() {
        return this.f2748id;
    }

    public final String component2() {
        return this.name;
    }

    public final FGStyle copy(int i, String str) {
        C5964j.m2153e(str, "name");
        return new FGStyle(i, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FGStyle)) {
            return false;
        }
        FGStyle fGStyle = (FGStyle) obj;
        return this.f2748id == fGStyle.f2748id && C5964j.m2157a(this.name, fGStyle.name);
    }

    public final int getId() {
        return this.f2748id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + (Integer.hashCode(this.f2748id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("FGStyle(id=");
        T.append(this.f2748id);
        T.append(", name=");
        return outline.m3654L(T, this.name, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeInt(this.f2748id);
        parcel.writeString(this.name);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public FGStyle(android.os.Parcel r3) {
        /*
            r2 = this;
            java.lang.String r0 = "parcel"
            tencent.p703vs.C5964j.m2153e(r3, r0)
            int r0 = r3.readInt()
            java.lang.String r3 = r3.readString()
            tencent.p703vs.C5964j.m2155c(r3)
            java.lang.String r1 = "parcel.readString()!!"
            tencent.p703vs.C5964j.m2154d(r3, r1)
            r2.<init>(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.fiftygrey.api.model.FGStyle.<init>(android.os.Parcel):void");
    }
}
