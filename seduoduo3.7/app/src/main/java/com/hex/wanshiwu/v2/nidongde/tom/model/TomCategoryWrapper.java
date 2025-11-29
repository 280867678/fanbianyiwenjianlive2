package com.hex.wanshiwu.v2.nidongde.tom.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TomCategoryWrapper.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.model.TomCategoryWrapper */
/* loaded from: classes2.dex */
public final class TomCategoryWrapper implements Parcelable {
    @NotNull
    public static final CREATOR CREATOR = new CREATOR(null);

    /* renamed from: a */
    public final int f31463a;
    @NotNull

    /* renamed from: b */
    public final String f31464b;

    /* renamed from: c */
    public final boolean f31465c;

    /* compiled from: TomCategoryWrapper.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tom.model.TomCategoryWrapper$CREATOR */
    /* loaded from: classes2.dex */
    public static final class CREATOR implements Parcelable.Creator<TomCategoryWrapper> {
        public CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public TomCategoryWrapper createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m3923c(parcel, "parcel");
            return new TomCategoryWrapper(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public TomCategoryWrapper[] newArray(int i) {
            return new TomCategoryWrapper[i];
        }
    }

    public TomCategoryWrapper(int i, @NotNull String title, boolean z) {
        Intrinsics.m3923c(title, "title");
        this.f31463a = i;
        this.f31464b = title;
        this.f31465c = z;
    }

    /* renamed from: a */
    public final boolean m10846a() {
        return this.f31465c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TomCategoryWrapper)) {
            return false;
        }
        TomCategoryWrapper tomCategoryWrapper = (TomCategoryWrapper) obj;
        return this.f31463a == tomCategoryWrapper.f31463a && Intrinsics.m3933a((Object) this.f31464b, (Object) tomCategoryWrapper.f31464b) && this.f31465c == tomCategoryWrapper.f31465c;
    }

    public final int getId() {
        return this.f31463a;
    }

    @NotNull
    public final String getTitle() {
        return this.f31464b;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31463a).hashCode();
        int hashCode2 = ((hashCode * 31) + this.f31464b.hashCode()) * 31;
        boolean z = this.f31465c;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return hashCode2 + i;
    }

    @NotNull
    public String toString() {
        return "TomCategoryWrapper(id=" + this.f31463a + ", title=" + this.f31464b + ", isCategory=" + this.f31465c + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.m3923c(parcel, "parcel");
        parcel.writeInt(this.f31463a);
        parcel.writeString(this.f31464b);
        parcel.writeByte(this.f31465c ? (byte) 1 : (byte) 0);
    }

    public /* synthetic */ TomCategoryWrapper(int i, String str, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? true : z);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public TomCategoryWrapper(@org.jetbrains.annotations.NotNull android.os.Parcel r4) {
        /*
            r3 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.m3923c(r4, r0)
            int r0 = r4.readInt()
            java.lang.String r1 = r4.readString()
            kotlin.jvm.internal.Intrinsics.m3934a(r1)
            java.lang.String r2 = "parcel.readString()!!"
            kotlin.jvm.internal.Intrinsics.m3926b(r1, r2)
            byte r4 = r4.readByte()
            if (r4 == 0) goto L1d
            r4 = 1
            goto L1e
        L1d:
            r4 = 0
        L1e:
            r3.<init>(r0, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.tom.model.TomCategoryWrapper.<init>(android.os.Parcel):void");
    }
}
