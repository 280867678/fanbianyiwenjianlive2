package cn.jiguang.common.app.entity;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* loaded from: classes.dex */
public final class Stat extends ProcFile {
    public static final Parcelable.Creator<Stat> CREATOR = new Parcelable.Creator<Stat>() { // from class: cn.jiguang.common.app.entity.Stat.1
        /* renamed from: a */
        public Stat createFromParcel(Parcel parcel) {
            return new Stat(parcel);
        }

        /* renamed from: a */
        public Stat[] newArray(int i) {
            return new Stat[i];
        }
    };

    /* renamed from: a */
    private final String[] f6012a;

    private Stat(Parcel parcel) {
        super(parcel);
        this.f6012a = parcel.createStringArray();
    }

    private Stat(String str) {
        super(str);
        this.f6012a = this.f6011b.split("\\s+");
    }

    /* renamed from: a */
    public static Stat m19690a(int i) {
        return new Stat(String.format(Locale.ENGLISH, "/proc/%d/stat", Integer.valueOf(i)));
    }

    /* renamed from: a */
    public String m19691a() {
        return this.f6012a[1].replace("(", "").replace(")", "");
    }

    /* renamed from: b */
    public char m19689b() {
        return this.f6012a[2].charAt(0);
    }

    /* renamed from: c */
    public int m19688c() {
        return Integer.parseInt(this.f6012a[7]);
    }

    /* renamed from: d */
    public long m19687d() {
        return Long.parseLong(this.f6012a[13]);
    }

    /* renamed from: e */
    public long m19686e() {
        return Long.parseLong(this.f6012a[14]);
    }

    /* renamed from: f */
    public long m19685f() {
        return Long.parseLong(this.f6012a[15]);
    }

    /* renamed from: g */
    public long m19684g() {
        return Long.parseLong(this.f6012a[16]);
    }

    /* renamed from: h */
    public long m19683h() {
        return Long.parseLong(this.f6012a[17]);
    }

    /* renamed from: i */
    public long m19682i() {
        return Long.parseLong(this.f6012a[19]);
    }

    /* renamed from: j */
    public long m19681j() {
        return Long.parseLong(this.f6012a[21]);
    }

    /* renamed from: k */
    public long m19680k() {
        return Long.parseLong(this.f6012a[22]);
    }

    /* renamed from: l */
    public int m19679l() {
        return Integer.parseInt(this.f6012a[39]);
    }

    /* renamed from: m */
    public int m19678m() {
        return Integer.parseInt(this.f6012a[40]);
    }

    @Override // cn.jiguang.common.app.entity.ProcFile, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeStringArray(this.f6012a);
    }
}
