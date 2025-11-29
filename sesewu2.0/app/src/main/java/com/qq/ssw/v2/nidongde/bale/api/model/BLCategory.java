package com.qq.ssw.v2.nidongde.bale.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: BLCategory.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bale.api.model.BLCategory */
/* loaded from: classes.dex */
public final class BLCategory implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);

    /* renamed from: id */
    private final int f2710id;
    private final String title;

    /* compiled from: BLCategory.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.bale.api.model.BLCategory$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<BLCategory> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BLCategory createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new BLCategory(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BLCategory[] newArray(int i) {
            return new BLCategory[i];
        }
    }

    public BLCategory(int i, String str) {
        C5964j.m2153e(str, "title");
        this.f2710id = i;
        this.title = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int getId() {
        return this.f2710id;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeInt(this.f2710id);
        parcel.writeString(this.title);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public BLCategory(android.os.Parcel r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.bale.api.model.BLCategory.<init>(android.os.Parcel):void");
    }
}
