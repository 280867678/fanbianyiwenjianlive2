package com.qq.ssw.v2.nidongde.papa51.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: PaPaNavResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.papa51.api.model.PaPaNav */
/* loaded from: classes.dex */
public final class PaPaNav implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private final List<Papa_Pa_Id> son;
    private final int vc_id;
    private final String vc_name;

    /* compiled from: PaPaNavResponse.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.papa51.api.model.PaPaNav$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<PaPaNav> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PaPaNav createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new PaPaNav(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PaPaNav[] newArray(int i) {
            return new PaPaNav[i];
        }
    }

    public PaPaNav(int i, String str, List<Papa_Pa_Id> list) {
        C5964j.m2153e(str, "vc_name");
        C5964j.m2153e(list, "son");
        this.vc_id = i;
        this.vc_name = str;
        this.son = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaPaNav copy$default(PaPaNav paPaNav, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = paPaNav.vc_id;
        }
        if ((i2 & 2) != 0) {
            str = paPaNav.vc_name;
        }
        if ((i2 & 4) != 0) {
            list = paPaNav.son;
        }
        return paPaNav.copy(i, str, list);
    }

    public final int component1() {
        return this.vc_id;
    }

    public final String component2() {
        return this.vc_name;
    }

    public final List<Papa_Pa_Id> component3() {
        return this.son;
    }

    public final PaPaNav copy(int i, String str, List<Papa_Pa_Id> list) {
        C5964j.m2153e(str, "vc_name");
        C5964j.m2153e(list, "son");
        return new PaPaNav(i, str, list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaPaNav)) {
            return false;
        }
        PaPaNav paPaNav = (PaPaNav) obj;
        return this.vc_id == paPaNav.vc_id && C5964j.m2157a(this.vc_name, paPaNav.vc_name) && C5964j.m2157a(this.son, paPaNav.son);
    }

    public final List<Papa_Pa_Id> getSon() {
        return this.son;
    }

    public final int getVc_id() {
        return this.vc_id;
    }

    public final String getVc_name() {
        return this.vc_name;
    }

    public int hashCode() {
        return this.son.hashCode() + outline.m3647S(this.vc_name, Integer.hashCode(this.vc_id) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("PaPaNav(vc_id=");
        T.append(this.vc_id);
        T.append(", vc_name=");
        T.append(this.vc_name);
        T.append(", son=");
        return outline.m3651O(T, this.son, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeInt(this.vc_id);
        parcel.writeString(this.vc_name);
        parcel.writeTypedList(this.son);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public PaPaNav(android.os.Parcel r4) {
        /*
            r3 = this;
            java.lang.String r0 = "parcel"
            tencent.p703vs.C5964j.m2153e(r4, r0)
            int r0 = r4.readInt()
            java.lang.String r1 = r4.readString()
            tencent.p703vs.C5964j.m2155c(r1)
            java.lang.String r2 = "parcel.readString()!!"
            tencent.p703vs.C5964j.m2154d(r1, r2)
            com.qq.ssw.v2.nidongde.papa51.api.model.Papa_Pa_Id$CREATOR r2 = com.p003qq.ssw.p004v2.nidongde.papa51.api.model.Papa_Pa_Id.CREATOR
            java.util.ArrayList r4 = r4.createTypedArrayList(r2)
            tencent.p703vs.C5964j.m2155c(r4)
            java.lang.String r2 = "parcel.createTypedArrayList(Papa_Pa_Id)!!"
            tencent.p703vs.C5964j.m2154d(r4, r2)
            r3.<init>(r0, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.papa51.api.model.PaPaNav.<init>(android.os.Parcel):void");
    }
}
