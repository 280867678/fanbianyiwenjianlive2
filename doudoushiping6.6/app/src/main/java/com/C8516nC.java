package com;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import arm.s0;
import java.util.ArrayList;

/* compiled from: ۢۢۢۖۢۢۖۢۖۢۢۢۢۢۢۖۖۖۢۖۢۖۖۢۢۢۢۢۖۢ */
/* renamed from: com.nC */
/* loaded from: classes6.dex */
public final class C8516nC implements Parcelable {
    public static final Parcelable.Creator<s0> CREATOR = new C8515nB();

    /* renamed from: a */
    public final int[] f27497a;

    /* renamed from: b */
    public final int f27498b;

    /* renamed from: c */
    public final int f27499c;

    /* renamed from: d */
    public final String f27500d;

    /* renamed from: e */
    public final int f27501e;

    /* renamed from: f */
    public final int f27502f;

    /* renamed from: g */
    public final CharSequence f27503g;

    /* renamed from: h */
    public final int f27504h;

    /* renamed from: i */
    public final CharSequence f27505i;

    /* renamed from: j */
    public final ArrayList<String> f27506j;

    /* renamed from: k */
    public final ArrayList<String> f27507k;

    /* renamed from: l */
    public final boolean f27508l;

    public C8516nC(Parcel parcel) {
        this.f27497a = parcel.createIntArray();
        this.f27498b = parcel.readInt();
        this.f27499c = parcel.readInt();
        this.f27500d = parcel.readString();
        this.f27501e = parcel.readInt();
        this.f27502f = parcel.readInt();
        this.f27503g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f27504h = parcel.readInt();
        this.f27505i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f27506j = parcel.createStringArrayList();
        this.f27507k = parcel.createStringArrayList();
        this.f27508l = parcel.readInt() != 0;
    }

    public C8516nC(C8094mK mKVar) {
        int size = mKVar.f26312b.size();
        this.f27497a = new int[size * 6];
        if (mKVar.f26319i) {
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                C8092mI mIVar = mKVar.f26312b.get(i2);
                int[] iArr = this.f27497a;
                int i3 = i + 1;
                iArr[i] = mIVar.f26305a;
                int i4 = i3 + 1;
                ComponentCallbacksC4668fJ fJVar = mIVar.f26306b;
                iArr[i3] = fJVar != null ? fJVar.f13597e : -1;
                int[] iArr2 = this.f27497a;
                int i5 = i4 + 1;
                iArr2[i4] = mIVar.f26307c;
                int i6 = i5 + 1;
                iArr2[i5] = mIVar.f26308d;
                int i7 = i6 + 1;
                iArr2[i6] = mIVar.f26309e;
                i = i7 + 1;
                iArr2[i7] = mIVar.f26310f;
            }
            this.f27498b = mKVar.f26317g;
            this.f27499c = mKVar.f26318h;
            this.f27500d = mKVar.f26320j;
            this.f27501e = mKVar.f26322l;
            this.f27502f = mKVar.f26323m;
            this.f27503g = mKVar.f26324n;
            this.f27504h = mKVar.f26325o;
            this.f27505i = mKVar.f26326p;
            this.f27506j = mKVar.f26327q;
            this.f27507k = mKVar.f26328r;
            this.f27508l = mKVar.f26329s;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f27497a);
        parcel.writeInt(this.f27498b);
        parcel.writeInt(this.f27499c);
        parcel.writeString(this.f27500d);
        parcel.writeInt(this.f27501e);
        parcel.writeInt(this.f27502f);
        TextUtils.writeToParcel(this.f27503g, parcel, 0);
        parcel.writeInt(this.f27504h);
        TextUtils.writeToParcel(this.f27505i, parcel, 0);
        parcel.writeStringList(this.f27506j);
        parcel.writeStringList(this.f27507k);
        parcel.writeInt(this.f27508l ? 1 : 0);
    }
}
