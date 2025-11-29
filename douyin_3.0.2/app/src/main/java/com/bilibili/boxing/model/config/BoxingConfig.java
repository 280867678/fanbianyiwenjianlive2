package com.bilibili.boxing.model.config;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.DrawableRes;

/* loaded from: classes.dex */
public class BoxingConfig implements Parcelable {
    public static final Parcelable.Creator<BoxingConfig> CREATOR = new Parcelable.Creator<BoxingConfig>() { // from class: com.bilibili.boxing.model.config.BoxingConfig.1
        /* renamed from: a */
        public BoxingConfig createFromParcel(Parcel parcel) {
            return new BoxingConfig(parcel);
        }

        /* renamed from: a */
        public BoxingConfig[] newArray(int i) {
            return new BoxingConfig[i];
        }
    };

    /* renamed from: a */
    public static final int f10482a = 9;

    /* renamed from: b */
    private Mode f10483b;

    /* renamed from: c */
    private ViewMode f10484c;

    /* renamed from: d */
    private BoxingCropOption f10485d;

    /* renamed from: e */
    private int f10486e;

    /* renamed from: f */
    private int f10487f;

    /* renamed from: g */
    private int f10488g;

    /* renamed from: h */
    private int f10489h;

    /* renamed from: i */
    private int f10490i;

    /* renamed from: j */
    private int f10491j;

    /* renamed from: k */
    private boolean f10492k;

    /* renamed from: l */
    private boolean f10493l;

    /* renamed from: m */
    private boolean f10494m;

    /* renamed from: n */
    private int f10495n;

    /* renamed from: o */
    private int f10496o;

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

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BoxingConfig() {
        this.f10483b = Mode.SINGLE_IMG;
        this.f10484c = ViewMode.PREVIEW;
        this.f10493l = true;
        this.f10494m = true;
        this.f10495n = 0;
        this.f10496o = 9;
    }

    public BoxingConfig(Mode mode) {
        this.f10483b = Mode.SINGLE_IMG;
        this.f10484c = ViewMode.PREVIEW;
        this.f10493l = true;
        this.f10494m = true;
        this.f10495n = 0;
        this.f10496o = 9;
        this.f10483b = mode;
    }

    /* renamed from: a */
    public boolean m27996a() {
        return this.f10492k;
    }

    /* renamed from: b */
    public boolean m27991b() {
        return this.f10494m;
    }

    /* renamed from: c */
    public int m27989c() {
        return this.f10495n;
    }

    /* renamed from: a */
    public void m27995a(int i) {
        this.f10495n = i;
    }

    /* renamed from: d */
    public Mode m27987d() {
        return this.f10483b;
    }

    /* renamed from: e */
    public ViewMode m27985e() {
        return this.f10484c;
    }

    /* renamed from: f */
    public BoxingCropOption m27983f() {
        return this.f10485d;
    }

    /* renamed from: g */
    public int m27981g() {
        int i = this.f10496o;
        if (i > 0) {
            return i;
        }
        return 9;
    }

    @DrawableRes
    /* renamed from: h */
    public int m27979h() {
        return this.f10486e;
    }

    @DrawableRes
    /* renamed from: i */
    public int m27977i() {
        return this.f10487f;
    }

    @DrawableRes
    /* renamed from: j */
    public int m27975j() {
        return this.f10488g;
    }

    @DrawableRes
    /* renamed from: k */
    public int m27974k() {
        return this.f10491j;
    }

    @DrawableRes
    /* renamed from: l */
    public int m27973l() {
        return this.f10489h;
    }

    @DrawableRes
    /* renamed from: m */
    public int m27972m() {
        return this.f10490i;
    }

    /* renamed from: n */
    public boolean m27971n() {
        return this.f10484c == ViewMode.EDIT;
    }

    /* renamed from: o */
    public boolean m27970o() {
        return this.f10484c != ViewMode.PREVIEW;
    }

    /* renamed from: p */
    public boolean m27969p() {
        return this.f10483b == Mode.VIDEO;
    }

    /* renamed from: q */
    public boolean m27968q() {
        return this.f10483b == Mode.MULTI_IMG;
    }

    /* renamed from: r */
    public boolean m27967r() {
        return this.f10483b == Mode.SINGLE_IMG;
    }

    /* renamed from: s */
    public boolean m27966s() {
        return this.f10493l;
    }

    /* renamed from: t */
    public BoxingConfig m27965t() {
        this.f10493l = true;
        return this;
    }

    /* renamed from: b */
    public BoxingConfig m27990b(@DrawableRes int i) {
        this.f10491j = i;
        this.f10492k = true;
        return this;
    }

    /* renamed from: a */
    public BoxingConfig m27992a(boolean z) {
        this.f10494m = z;
        return this;
    }

    /* renamed from: a */
    public BoxingConfig m27994a(ViewMode viewMode) {
        this.f10484c = viewMode;
        return this;
    }

    /* renamed from: a */
    public BoxingConfig m27993a(BoxingCropOption boxingCropOption) {
        this.f10485d = boxingCropOption;
        return this;
    }

    /* renamed from: c */
    public BoxingConfig m27988c(int i) {
        this.f10495n = i;
        return this;
    }

    /* renamed from: d */
    public BoxingConfig m27986d(int i) {
        if (i < 1) {
            return this;
        }
        this.f10496o = i;
        return this;
    }

    /* renamed from: e */
    public BoxingConfig m27984e(@DrawableRes int i) {
        this.f10486e = i;
        return this;
    }

    /* renamed from: f */
    public BoxingConfig m27982f(@DrawableRes int i) {
        this.f10487f = i;
        return this;
    }

    /* renamed from: g */
    public BoxingConfig m27980g(@DrawableRes int i) {
        this.f10488g = i;
        return this;
    }

    /* renamed from: h */
    public BoxingConfig m27978h(@DrawableRes int i) {
        this.f10489h = i;
        return this;
    }

    /* renamed from: i */
    public BoxingConfig m27976i(@DrawableRes int i) {
        this.f10490i = i;
        return this;
    }

    public String toString() {
        return "BoxingConfig{mMode=" + this.f10483b + ", mViewMode=" + this.f10484c + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Mode mode = this.f10483b;
        int i2 = -1;
        parcel.writeInt(mode == null ? -1 : mode.ordinal());
        ViewMode viewMode = this.f10484c;
        if (viewMode != null) {
            i2 = viewMode.ordinal();
        }
        parcel.writeInt(i2);
        parcel.writeParcelable(this.f10485d, i);
        parcel.writeInt(this.f10486e);
        parcel.writeInt(this.f10487f);
        parcel.writeInt(this.f10488g);
        parcel.writeInt(this.f10489h);
        parcel.writeInt(this.f10490i);
        parcel.writeInt(this.f10491j);
        parcel.writeByte(this.f10492k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f10493l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f10494m ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f10496o);
        parcel.writeInt(this.f10495n);
    }

    protected BoxingConfig(Parcel parcel) {
        this.f10483b = Mode.SINGLE_IMG;
        this.f10484c = ViewMode.PREVIEW;
        boolean z = true;
        this.f10493l = true;
        this.f10494m = true;
        this.f10495n = 0;
        this.f10496o = 9;
        int readInt = parcel.readInt();
        ViewMode viewMode = null;
        this.f10483b = readInt == -1 ? null : Mode.values()[readInt];
        int readInt2 = parcel.readInt();
        this.f10484c = readInt2 != -1 ? ViewMode.values()[readInt2] : viewMode;
        this.f10485d = (BoxingCropOption) parcel.readParcelable(BoxingCropOption.class.getClassLoader());
        this.f10486e = parcel.readInt();
        this.f10487f = parcel.readInt();
        this.f10488g = parcel.readInt();
        this.f10489h = parcel.readInt();
        this.f10490i = parcel.readInt();
        this.f10491j = parcel.readInt();
        this.f10492k = parcel.readByte() != 0;
        this.f10493l = parcel.readByte() != 0;
        this.f10494m = parcel.readByte() == 0 ? false : z;
        this.f10496o = parcel.readInt();
        this.f10495n = parcel.readInt();
    }
}
