package com.qq.ssw.v2.nidongde.p012ks.api.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: KSTabResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ks.api.model.response.KSTab */
/* loaded from: classes.dex */
public final class KSTab implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private String api;
    private final String name;
    private final String params;
    private final String type;

    /* compiled from: KSTabResponse.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.ks.api.model.response.KSTab$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<KSTab> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public KSTab createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new KSTab(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public KSTab[] newArray(int i) {
            return new KSTab[i];
        }
    }

    public KSTab(String str, String str2, String str3, String str4) {
        outline.m3612n0(str, "name", str2, "type", str4, "params");
        this.name = str;
        this.type = str2;
        this.api = str3;
        this.params = str4;
    }

    public static /* synthetic */ KSTab copy$default(KSTab kSTab, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kSTab.name;
        }
        if ((i & 2) != 0) {
            str2 = kSTab.type;
        }
        if ((i & 4) != 0) {
            str3 = kSTab.api;
        }
        if ((i & 8) != 0) {
            str4 = kSTab.params;
        }
        return kSTab.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.type;
    }

    public final String component3() {
        return this.api;
    }

    public final String component4() {
        return this.params;
    }

    public final KSTab copy(String str, String str2, String str3, String str4) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "type");
        C5964j.m2153e(str4, "params");
        return new KSTab(str, str2, str3, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KSTab)) {
            return false;
        }
        KSTab kSTab = (KSTab) obj;
        return C5964j.m2157a(this.name, kSTab.name) && C5964j.m2157a(this.type, kSTab.type) && C5964j.m2157a(this.api, kSTab.api) && C5964j.m2157a(this.params, kSTab.params);
    }

    public final String getApi() {
        return this.api;
    }

    public final String getName() {
        return this.name;
    }

    public final String getParams() {
        return this.params;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int S = outline.m3647S(this.type, this.name.hashCode() * 31, 31);
        String str = this.api;
        return this.params.hashCode() + ((S + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final void setApi(String str) {
        this.api = str;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KSTab(name=");
        T.append(this.name);
        T.append(", type=");
        T.append(this.type);
        T.append(", api=");
        T.append((Object) this.api);
        T.append(", params=");
        return outline.m3654L(T, this.params, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeString(this.name);
        parcel.writeString(this.type);
        parcel.writeString(this.api);
        parcel.writeString(this.params);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public KSTab(android.os.Parcel r5) {
        /*
            r4 = this;
            java.lang.String r0 = "parcel"
            tencent.p703vs.C5964j.m2153e(r5, r0)
            java.lang.String r0 = r5.readString()
            tencent.p703vs.C5964j.m2155c(r0)
            java.lang.String r1 = "parcel.readString()!!"
            tencent.p703vs.C5964j.m2154d(r0, r1)
            java.lang.String r2 = r5.readString()
            tencent.p703vs.C5964j.m2155c(r2)
            tencent.p703vs.C5964j.m2154d(r2, r1)
            java.lang.String r3 = r5.readString()
            if (r3 != 0) goto L23
            java.lang.String r3 = ""
        L23:
            java.lang.String r5 = r5.readString()
            tencent.p703vs.C5964j.m2155c(r5)
            tencent.p703vs.C5964j.m2154d(r5, r1)
            r4.<init>(r0, r2, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.nidongde.p012ks.api.model.response.KSTab.<init>(android.os.Parcel):void");
    }
}
