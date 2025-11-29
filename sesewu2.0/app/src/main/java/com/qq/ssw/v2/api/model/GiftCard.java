package com.qq.ssw.v2.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: InviteConfig.kt */
/* renamed from: com.qq.ssw.v2.api.model.GiftCard */
/* loaded from: classes.dex */
public final class GiftCard implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private final String buyCode;
    private final int status;

    /* compiled from: InviteConfig.kt */
    /* renamed from: com.qq.ssw.v2.api.model.GiftCard$CREATOR */
    /* loaded from: classes.dex */
    public static final class CREATOR implements Parcelable.Creator<GiftCard> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker fVar) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GiftCard createFromParcel(Parcel parcel) {
            C5964j.m2153e(parcel, "parcel");
            return new GiftCard(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GiftCard[] newArray(int i) {
            return new GiftCard[i];
        }
    }

    public GiftCard(String str, int i) {
        C5964j.m2153e(str, "buyCode");
        this.buyCode = str;
        this.status = i;
    }

    public static /* synthetic */ GiftCard copy$default(GiftCard giftCard, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = giftCard.buyCode;
        }
        if ((i2 & 2) != 0) {
            i = giftCard.status;
        }
        return giftCard.copy(str, i);
    }

    public final String component1() {
        return this.buyCode;
    }

    public final int component2() {
        return this.status;
    }

    public final GiftCard copy(String str, int i) {
        C5964j.m2153e(str, "buyCode");
        return new GiftCard(str, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GiftCard)) {
            return false;
        }
        GiftCard giftCard = (GiftCard) obj;
        return C5964j.m2157a(this.buyCode, giftCard.buyCode) && this.status == giftCard.status;
    }

    public final String getBuyCode() {
        return this.buyCode;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Integer.hashCode(this.status) + (this.buyCode.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("GiftCard(buyCode=");
        T.append(this.buyCode);
        T.append(", status=");
        return outline.m3658H(T, this.status, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C5964j.m2153e(parcel, "parcel");
        parcel.writeString(this.buyCode);
        parcel.writeInt(this.status);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public GiftCard(android.os.Parcel r3) {
        /*
            r2 = this;
            java.lang.String r0 = "parcel"
            tencent.p703vs.C5964j.m2153e(r3, r0)
            java.lang.String r0 = r3.readString()
            tencent.p703vs.C5964j.m2155c(r0)
            java.lang.String r1 = "parcel.readString()!!"
            tencent.p703vs.C5964j.m2154d(r0, r1)
            int r3 = r3.readInt()
            r2.<init>(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.api.model.GiftCard.<init>(android.os.Parcel):void");
    }
}
