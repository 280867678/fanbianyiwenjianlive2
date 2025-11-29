package com.qq.ssw.v2.nidongde.papa51.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: PaPaMainTabVideoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.papa51.api.model.PaPaMainTabVideoResponse */
/* loaded from: classes.dex */
public final class PaPaMainTabVideoResponse implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private final List<PaPaVideo> data_list;
    private final int pa_id;
    private final String pa_name;

    /* compiled from: PaPaMainTabVideoResponse.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.papa51.api.model.PaPaMainTabVideoResponse$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<PaPaMainTabVideoResponse> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PaPaMainTabVideoResponse createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new PaPaMainTabVideoResponse(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PaPaMainTabVideoResponse[] newArray(int i) {
            return new PaPaMainTabVideoResponse[i];
        }
    }

    public PaPaMainTabVideoResponse(int i, String str, List<PaPaVideo> list) {
        C5964j.m2153e(str, "pa_name");
        C5964j.m2153e(list, "data_list");
        this.pa_id = i;
        this.pa_name = str;
        this.data_list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaPaMainTabVideoResponse copy$default(PaPaMainTabVideoResponse paPaMainTabVideoResponse, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = paPaMainTabVideoResponse.pa_id;
        }
        if ((i2 & 2) != 0) {
            str = paPaMainTabVideoResponse.pa_name;
        }
        if ((i2 & 4) != 0) {
            list = paPaMainTabVideoResponse.data_list;
        }
        return paPaMainTabVideoResponse.copy(i, str, list);
    }

    public final int component1() {
        return this.pa_id;
    }

    public final String component2() {
        return this.pa_name;
    }

    public final List<PaPaVideo> component3() {
        return this.data_list;
    }

    public final PaPaMainTabVideoResponse copy(int i, String str, List<PaPaVideo> list) {
        C5964j.m2153e(str, "pa_name");
        C5964j.m2153e(list, "data_list");
        return new PaPaMainTabVideoResponse(i, str, list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaPaMainTabVideoResponse)) {
            return false;
        }
        PaPaMainTabVideoResponse paPaMainTabVideoResponse = (PaPaMainTabVideoResponse) obj;
        return this.pa_id == paPaMainTabVideoResponse.pa_id && C5964j.m2157a(this.pa_name, paPaMainTabVideoResponse.pa_name) && C5964j.m2157a(this.data_list, paPaMainTabVideoResponse.data_list);
    }

    public final List<PaPaVideo> getData_list() {
        return this.data_list;
    }

    public final int getPa_id() {
        return this.pa_id;
    }

    public final String getPa_name() {
        return this.pa_name;
    }

    public int hashCode() {
        return this.data_list.hashCode() + outline.m3647S(this.pa_name, Integer.hashCode(this.pa_id) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("PaPaMainTabVideoResponse(pa_id=");
        T.append(this.pa_id);
        T.append(", pa_name=");
        T.append(this.pa_name);
        T.append(", data_list=");
        return outline.m3651O(T, this.data_list, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeInt(this.pa_id);
        parcel.writeString(this.pa_name);
        parcel.writeTypedList(this.data_list);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public PaPaMainTabVideoResponse(android.os.Parcel r4) {
        /*
            r3 = this;
            java.lang.String r0 = "parcel"
            tencent.p703vs.C5964j.m2153e(r4, r0)
            int r0 = r4.readInt()
            java.lang.String r1 = r4.readString()
            tencent.p703vs.C5964j.m2155c(r1)
            java.lang.String r2 = "parcel.readString()!!"
            tencent.p703vs.C5964j.m2154d(r1, r2)
            com.qq.ssw.v2.nidongde.papa51.api.model.PaPaVideo$CREATOR r2 = com.p003qq.ssw.p004v2.nidongde.papa51.api.model.PaPaVideo.CREATOR
            java.util.ArrayList r4 = r4.createTypedArrayList(r2)
            tencent.p703vs.C5964j.m2155c(r4)
            java.lang.String r2 = "parcel.createTypedArrayList(PaPaVideo)!!"
            tencent.p703vs.C5964j.m2154d(r4, r2)
            r3.<init>(r0, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.papa51.api.model.PaPaMainTabVideoResponse.<init>(android.os.Parcel):void");
    }
}
