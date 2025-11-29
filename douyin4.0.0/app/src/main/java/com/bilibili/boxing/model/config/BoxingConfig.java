package com.bilibili.boxing.model.config;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.DrawableRes;
import com.blankj.utilcode.constant.TimeConstants;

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
    public static final int f12012a = 9;

    /* renamed from: b */
    private Mode f12013b;

    /* renamed from: c */
    private ViewMode f12014c;

    /* renamed from: d */
    private BoxingCropOption f12015d;

    /* renamed from: e */
    private int f12016e;

    /* renamed from: f */
    private int f12017f;

    /* renamed from: g */
    private int f12018g;

    /* renamed from: h */
    private int f12019h;

    /* renamed from: i */
    private int f12020i;

    /* renamed from: j */
    private int f12021j;

    /* renamed from: k */
    private boolean f12022k;

    /* renamed from: l */
    private boolean f12023l;

    /* renamed from: m */
    private boolean f12024m;

    /* renamed from: n */
    private int f12025n;

    /* renamed from: o */
    private int f12026o;

    /* renamed from: p */
    private long f12027p;

    /* renamed from: q */
    private int f12028q;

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
        this.f12013b = Mode.SINGLE_IMG;
        this.f12014c = ViewMode.PREVIEW;
        this.f12023l = true;
        this.f12024m = true;
        this.f12025n = 0;
        this.f12026o = TimeConstants.f12256e;
        this.f12027p = -1L;
        this.f12028q = 9;
    }

    public BoxingConfig(Mode mode) {
        this.f12013b = Mode.SINGLE_IMG;
        this.f12014c = ViewMode.PREVIEW;
        this.f12023l = true;
        this.f12024m = true;
        this.f12025n = 0;
        this.f12026o = TimeConstants.f12256e;
        this.f12027p = -1L;
        this.f12028q = 9;
        this.f12013b = mode;
    }

    /* renamed from: a */
    public boolean m31846a() {
        return this.f12022k;
    }

    /* renamed from: b */
    public boolean m31840b() {
        return this.f12024m;
    }

    /* renamed from: c */
    public long m31838c() {
        return this.f12027p;
    }

    /* renamed from: a */
    public void m31844a(long j) {
        this.f12027p = j;
    }

    /* renamed from: d */
    public int m31836d() {
        return this.f12025n;
    }

    /* renamed from: e */
    public int m31834e() {
        return this.f12026o;
    }

    /* renamed from: a */
    public void m31845a(int i) {
        this.f12025n = i;
    }

    /* renamed from: f */
    public Mode m31832f() {
        return this.f12013b;
    }

    /* renamed from: g */
    public ViewMode m31830g() {
        return this.f12014c;
    }

    /* renamed from: h */
    public BoxingCropOption m31828h() {
        return this.f12015d;
    }

    /* renamed from: i */
    public int m31826i() {
        int i = this.f12028q;
        if (i > 0) {
            return i;
        }
        return 9;
    }

    @DrawableRes
    /* renamed from: j */
    public int m31824j() {
        return this.f12016e;
    }

    @DrawableRes
    /* renamed from: k */
    public int m31822k() {
        return this.f12017f;
    }

    @DrawableRes
    /* renamed from: l */
    public int m31821l() {
        return this.f12018g;
    }

    @DrawableRes
    /* renamed from: m */
    public int m31820m() {
        return this.f12021j;
    }

    @DrawableRes
    /* renamed from: n */
    public int m31819n() {
        return this.f12019h;
    }

    @DrawableRes
    /* renamed from: o */
    public int m31818o() {
        return this.f12020i;
    }

    /* renamed from: p */
    public boolean m31817p() {
        return this.f12014c == ViewMode.EDIT;
    }

    /* renamed from: q */
    public boolean m31816q() {
        return this.f12014c != ViewMode.PREVIEW;
    }

    /* renamed from: r */
    public boolean m31815r() {
        return this.f12013b == Mode.VIDEO;
    }

    /* renamed from: s */
    public boolean m31814s() {
        return this.f12013b == Mode.MULTI_IMG;
    }

    /* renamed from: t */
    public boolean m31813t() {
        return this.f12013b == Mode.SINGLE_IMG;
    }

    /* renamed from: u */
    public boolean m31812u() {
        return this.f12023l;
    }

    /* renamed from: v */
    public BoxingConfig m31811v() {
        this.f12023l = true;
        return this;
    }

    /* renamed from: b */
    public BoxingConfig m31839b(@DrawableRes int i) {
        this.f12021j = i;
        this.f12022k = true;
        return this;
    }

    /* renamed from: a */
    public BoxingConfig m31841a(boolean z) {
        this.f12024m = z;
        return this;
    }

    /* renamed from: a */
    public BoxingConfig m31843a(ViewMode viewMode) {
        this.f12014c = viewMode;
        return this;
    }

    /* renamed from: a */
    public BoxingConfig m31842a(BoxingCropOption boxingCropOption) {
        this.f12015d = boxingCropOption;
        return this;
    }

    /* renamed from: c */
    public BoxingConfig m31837c(int i) {
        this.f12025n = i;
        return this;
    }

    /* renamed from: d */
    public BoxingConfig m31835d(int i) {
        this.f12026o = i;
        return this;
    }

    /* renamed from: e */
    public BoxingConfig m31833e(int i) {
        if (i < 1) {
            return this;
        }
        this.f12028q = i;
        return this;
    }

    /* renamed from: f */
    public BoxingConfig m31831f(@DrawableRes int i) {
        this.f12016e = i;
        return this;
    }

    /* renamed from: g */
    public BoxingConfig m31829g(@DrawableRes int i) {
        this.f12017f = i;
        return this;
    }

    /* renamed from: h */
    public BoxingConfig m31827h(@DrawableRes int i) {
        this.f12018g = i;
        return this;
    }

    /* renamed from: i */
    public BoxingConfig m31825i(@DrawableRes int i) {
        this.f12019h = i;
        return this;
    }

    /* renamed from: j */
    public BoxingConfig m31823j(@DrawableRes int i) {
        this.f12020i = i;
        return this;
    }

    public String toString() {
        return "BoxingConfig{mMode=" + this.f12013b + ", mViewMode=" + this.f12014c + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Mode mode = this.f12013b;
        int i2 = -1;
        parcel.writeInt(mode == null ? -1 : mode.ordinal());
        ViewMode viewMode = this.f12014c;
        if (viewMode != null) {
            i2 = viewMode.ordinal();
        }
        parcel.writeInt(i2);
        parcel.writeParcelable(this.f12015d, i);
        parcel.writeInt(this.f12016e);
        parcel.writeInt(this.f12017f);
        parcel.writeInt(this.f12018g);
        parcel.writeInt(this.f12019h);
        parcel.writeInt(this.f12020i);
        parcel.writeInt(this.f12021j);
        parcel.writeByte(this.f12022k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f12023l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f12024m ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f12028q);
        parcel.writeInt(this.f12025n);
    }

    protected BoxingConfig(Parcel parcel) {
        this.f12013b = Mode.SINGLE_IMG;
        this.f12014c = ViewMode.PREVIEW;
        boolean z = true;
        this.f12023l = true;
        this.f12024m = true;
        this.f12025n = 0;
        this.f12026o = TimeConstants.f12256e;
        this.f12027p = -1L;
        this.f12028q = 9;
        int readInt = parcel.readInt();
        ViewMode viewMode = null;
        this.f12013b = readInt == -1 ? null : Mode.values()[readInt];
        int readInt2 = parcel.readInt();
        this.f12014c = readInt2 != -1 ? ViewMode.values()[readInt2] : viewMode;
        this.f12015d = (BoxingCropOption) parcel.readParcelable(BoxingCropOption.class.getClassLoader());
        this.f12016e = parcel.readInt();
        this.f12017f = parcel.readInt();
        this.f12018g = parcel.readInt();
        this.f12019h = parcel.readInt();
        this.f12020i = parcel.readInt();
        this.f12021j = parcel.readInt();
        this.f12022k = parcel.readByte() != 0;
        this.f12023l = parcel.readByte() != 0;
        this.f12024m = parcel.readByte() == 0 ? false : z;
        this.f12028q = parcel.readInt();
        this.f12025n = parcel.readInt();
    }
}
