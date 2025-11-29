package com.seven.movie.pay.mvp.model.entity.rep;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;

@Parcelize
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010#\u001a\u00020\u0003HÖ\u0001J\u0006\u0010$\u001a\u00020\u0003J\u0006\u0010%\u001a\u00020\u0003J\u0006\u0010&\u001a\u00020\u0003J\u0006\u0010'\u001a\u00020\fJ\u0006\u0010(\u001a\u00020)J\u0019\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010\u0010¨\u0006/"}, m104d2 = {"Lcom/seven/movie/pay/mvp/model/entity/rep/UsdtNewConfigp;", "Landroid/os/Parcelable;", "isSwitch", "", "perCardinalNumber", "perFrequency", "perMaxAmount", "perMinAmount", "perTaxRate", "", "perTotalAmount", "payTime", "", "(IIIIIDIJ)V", "()I", "setSwitch", "(I)V", "getPayTime", "()J", "setPayTime", "(J)V", "getPerCardinalNumber", "setPerCardinalNumber", "getPerFrequency", "setPerFrequency", "getPerMaxAmount", "setPerMaxAmount", "getPerMinAmount", "setPerMinAmount", "getPerTaxRate", "()D", "setPerTaxRate", "(D)V", "getPerTotalAmount", "setPerTotalAmount", "describeContents", "getRealCardinalNumber", "getRealMaxAmount", "getRealMinAmount", "getRealPayTime", "isMSwitch", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class UsdtNewConfigp implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    private int isSwitch;
    private long payTime;
    private int perCardinalNumber;
    private int perFrequency;
    private int perMaxAmount;
    private int perMinAmount;
    private double perTaxRate;
    private int perTotalAmount;

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* loaded from: classes2.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new UsdtNewConfigp(in.readInt(), in.readInt(), in.readInt(), in.readInt(), in.readInt(), in.readDouble(), in.readInt(), in.readLong());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new UsdtNewConfigp[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.isSwitch);
        parcel.writeInt(this.perCardinalNumber);
        parcel.writeInt(this.perFrequency);
        parcel.writeInt(this.perMaxAmount);
        parcel.writeInt(this.perMinAmount);
        parcel.writeDouble(this.perTaxRate);
        parcel.writeInt(this.perTotalAmount);
        parcel.writeLong(this.payTime);
    }

    public UsdtNewConfigp(int i, int i2, int i3, int i4, int i5, double d, int i6, long j) {
        this.isSwitch = i;
        this.perCardinalNumber = i2;
        this.perFrequency = i3;
        this.perMaxAmount = i4;
        this.perMinAmount = i5;
        this.perTaxRate = d;
        this.perTotalAmount = i6;
        this.payTime = j;
    }

    public final int isSwitch() {
        return this.isSwitch;
    }

    public final void setSwitch(int i) {
        this.isSwitch = i;
    }

    public final int getPerCardinalNumber() {
        return this.perCardinalNumber;
    }

    public final void setPerCardinalNumber(int i) {
        this.perCardinalNumber = i;
    }

    public final int getPerFrequency() {
        return this.perFrequency;
    }

    public final void setPerFrequency(int i) {
        this.perFrequency = i;
    }

    public final int getPerMaxAmount() {
        return this.perMaxAmount;
    }

    public final void setPerMaxAmount(int i) {
        this.perMaxAmount = i;
    }

    public final int getPerMinAmount() {
        return this.perMinAmount;
    }

    public final void setPerMinAmount(int i) {
        this.perMinAmount = i;
    }

    public final double getPerTaxRate() {
        return this.perTaxRate;
    }

    public final void setPerTaxRate(double d) {
        this.perTaxRate = d;
    }

    public final int getPerTotalAmount() {
        return this.perTotalAmount;
    }

    public final void setPerTotalAmount(int i) {
        this.perTotalAmount = i;
    }

    public final long getPayTime() {
        return this.payTime;
    }

    public final void setPayTime(long j) {
        this.payTime = j;
    }

    public final boolean isMSwitch() {
        return this.isSwitch == 1;
    }

    public final int getRealMaxAmount() {
        return this.perMaxAmount / 100;
    }

    public final int getRealMinAmount() {
        return this.perMinAmount / 100;
    }

    public final int getRealCardinalNumber() {
        return this.perCardinalNumber / 100;
    }

    public final long getRealPayTime() {
        return this.payTime * 1000;
    }
}
