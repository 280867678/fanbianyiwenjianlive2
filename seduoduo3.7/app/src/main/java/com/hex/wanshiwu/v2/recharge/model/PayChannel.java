package com.hex.wanshiwu.v2.recharge.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PayChannel.kt */
/* renamed from: com.hex.wanshiwu.v2.recharge.model.PayChannel */
/* loaded from: classes2.dex */
public final class PayChannel implements Parcelable {
    @NotNull
    public static final CREATOR CREATOR = new CREATOR(null);

    /* renamed from: a */
    public final int f32262a;

    /* compiled from: PayChannel.kt */
    /* renamed from: com.hex.wanshiwu.v2.recharge.model.PayChannel$CREATOR */
    /* loaded from: classes2.dex */
    public static final class CREATOR implements Parcelable.Creator<PayChannel> {
        public CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public PayChannel createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m3923c(parcel, "parcel");
            return new PayChannel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public PayChannel[] newArray(int i) {
            return new PayChannel[i];
        }
    }

    public PayChannel(int i) {
        this.f32262a = i;
    }

    /* renamed from: a */
    public final int m9079a() {
        return this.f32262a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.m3923c(parcel, "parcel");
        parcel.writeInt(this.f32262a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PayChannel(@NotNull Parcel parcel) {
        this(parcel.readInt());
        Intrinsics.m3923c(parcel, "parcel");
    }
}
