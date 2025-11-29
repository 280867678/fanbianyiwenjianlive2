package com.bilibili.boxing.model.config;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.DrawableRes;
import com.blankj.utilcode.constant.TimeConstants;

/* loaded from: classes.dex */
public class BoxingConfig implements Parcelable {
    public static final Parcelable.Creator<BoxingConfig> CREATOR = new a();
    public static final int E0 = 9;
    private int A0;
    private int B0;
    private long C0;
    private int D0;
    private Mode o0;
    private ViewMode p0;
    private BoxingCropOption q0;
    private int r0;
    private int s0;
    private int t0;
    private int u0;
    private int v0;
    private int w0;
    private boolean x0;
    private boolean y0;
    private boolean z0;

    /* loaded from: classes.dex */
    public enum Mode {
        SINGLE_IMG,
        MULTI_IMG,
        VIDEO
    }

    /* loaded from: classes.dex */
    public enum ViewMode {
        PREVIEW,
        EDIT,
        PRE_EDIT
    }

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<BoxingConfig> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BoxingConfig createFromParcel(Parcel parcel) {
            return new BoxingConfig(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BoxingConfig[] newArray(int i) {
            return new BoxingConfig[i];
        }
    }

    public BoxingConfig() {
        this.o0 = Mode.SINGLE_IMG;
        this.p0 = ViewMode.PREVIEW;
        this.y0 = true;
        this.z0 = true;
        this.A0 = 0;
        this.B0 = TimeConstants.e;
        this.C0 = -1L;
        this.D0 = 9;
    }

    public void a(long j) {
        this.C0 = j;
    }

    public void b(int i) {
        this.A0 = i;
    }

    public BoxingCropOption c() {
        return this.q0;
    }

    public int d() {
        int i = this.D0;
        if (i > 0) {
            return i;
        }
        return 9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @DrawableRes
    public int e() {
        return this.s0;
    }

    @DrawableRes
    public int f() {
        return this.r0;
    }

    @DrawableRes
    public int g() {
        return this.t0;
    }

    public Mode h() {
        return this.o0;
    }

    @DrawableRes
    public int i() {
        return this.v0;
    }

    public ViewMode j() {
        return this.p0;
    }

    public int k() {
        return this.A0;
    }

    public int l() {
        return this.B0;
    }

    public long m() {
        return this.C0;
    }

    public boolean n() {
        return this.o0 == Mode.MULTI_IMG;
    }

    public boolean o() {
        return this.x0;
    }

    public boolean p() {
        return this.p0 != ViewMode.PREVIEW;
    }

    public boolean q() {
        return this.y0;
    }

    public boolean r() {
        return this.p0 == ViewMode.EDIT;
    }

    public boolean s() {
        return this.z0;
    }

    public boolean t() {
        return this.o0 == Mode.SINGLE_IMG;
    }

    public String toString() {
        return "BoxingConfig{mMode=" + this.o0 + ", mViewMode=" + this.p0 + '}';
    }

    public boolean u() {
        return this.o0 == Mode.VIDEO;
    }

    public BoxingConfig v() {
        this.y0 = true;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Mode mode = this.o0;
        int i2 = -1;
        parcel.writeInt(mode == null ? -1 : mode.ordinal());
        ViewMode viewMode = this.p0;
        if (viewMode != null) {
            i2 = viewMode.ordinal();
        }
        parcel.writeInt(i2);
        parcel.writeParcelable(this.q0, i);
        parcel.writeInt(this.r0);
        parcel.writeInt(this.s0);
        parcel.writeInt(this.t0);
        parcel.writeInt(this.u0);
        parcel.writeInt(this.v0);
        parcel.writeInt(this.w0);
        parcel.writeByte(this.x0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.y0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.z0 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.D0);
        parcel.writeInt(this.A0);
    }

    @DrawableRes
    public int a() {
        return this.u0;
    }

    @DrawableRes
    public int b() {
        return this.w0;
    }

    public BoxingConfig c(@DrawableRes int i) {
        this.u0 = i;
        return this;
    }

    public BoxingConfig d(int i) {
        if (i < 1) {
            return this;
        }
        this.D0 = i;
        return this;
    }

    public BoxingConfig e(@DrawableRes int i) {
        this.s0 = i;
        return this;
    }

    public BoxingConfig f(@DrawableRes int i) {
        this.r0 = i;
        return this;
    }

    public BoxingConfig g(@DrawableRes int i) {
        this.t0 = i;
        return this;
    }

    public BoxingConfig h(@DrawableRes int i) {
        this.v0 = i;
        return this;
    }

    public BoxingConfig i(int i) {
        this.A0 = i;
        return this;
    }

    public BoxingConfig j(int i) {
        this.B0 = i;
        return this;
    }

    public BoxingConfig a(@DrawableRes int i) {
        this.w0 = i;
        this.x0 = true;
        return this;
    }

    public BoxingConfig a(boolean z) {
        this.z0 = z;
        return this;
    }

    public BoxingConfig a(ViewMode viewMode) {
        this.p0 = viewMode;
        return this;
    }

    public BoxingConfig a(BoxingCropOption boxingCropOption) {
        this.q0 = boxingCropOption;
        return this;
    }

    public BoxingConfig(Mode mode) {
        this.o0 = Mode.SINGLE_IMG;
        this.p0 = ViewMode.PREVIEW;
        this.y0 = true;
        this.z0 = true;
        this.A0 = 0;
        this.B0 = TimeConstants.e;
        this.C0 = -1L;
        this.D0 = 9;
        this.o0 = mode;
    }

    protected BoxingConfig(Parcel parcel) {
        this.o0 = Mode.SINGLE_IMG;
        this.p0 = ViewMode.PREVIEW;
        boolean z = true;
        this.y0 = true;
        this.z0 = true;
        this.A0 = 0;
        this.B0 = TimeConstants.e;
        this.C0 = -1L;
        this.D0 = 9;
        int readInt = parcel.readInt();
        ViewMode viewMode = null;
        this.o0 = readInt == -1 ? null : Mode.values()[readInt];
        int readInt2 = parcel.readInt();
        this.p0 = readInt2 != -1 ? ViewMode.values()[readInt2] : viewMode;
        this.q0 = (BoxingCropOption) parcel.readParcelable(BoxingCropOption.class.getClassLoader());
        this.r0 = parcel.readInt();
        this.s0 = parcel.readInt();
        this.t0 = parcel.readInt();
        this.u0 = parcel.readInt();
        this.v0 = parcel.readInt();
        this.w0 = parcel.readInt();
        this.x0 = parcel.readByte() != 0;
        this.y0 = parcel.readByte() != 0;
        this.z0 = parcel.readByte() == 0 ? false : z;
        this.D0 = parcel.readInt();
        this.A0 = parcel.readInt();
    }
}
