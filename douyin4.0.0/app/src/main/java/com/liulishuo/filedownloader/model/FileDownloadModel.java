package com.liulishuo.filedownloader.model;

import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public class FileDownloadModel implements Parcelable {
    public static final Parcelable.Creator<FileDownloadModel> CREATOR = new Parcelable.Creator<FileDownloadModel>() { // from class: com.liulishuo.filedownloader.model.FileDownloadModel.1
        /* renamed from: a */
        public FileDownloadModel createFromParcel(Parcel parcel) {
            return new FileDownloadModel(parcel);
        }

        /* renamed from: a */
        public FileDownloadModel[] newArray(int i) {
            return new FileDownloadModel[i];
        }
    };

    /* renamed from: a */
    public static final int f27539a = -1;

    /* renamed from: b */
    public static final int f27540b = 100;

    /* renamed from: c */
    public static final String f27541c = "_id";

    /* renamed from: d */
    public static final String f27542d = "url";

    /* renamed from: e */
    public static final String f27543e = "path";

    /* renamed from: f */
    public static final String f27544f = "pathAsDirectory";

    /* renamed from: g */
    public static final String f27545g = "filename";

    /* renamed from: h */
    public static final String f27546h = "status";

    /* renamed from: i */
    public static final String f27547i = "sofar";

    /* renamed from: j */
    public static final String f27548j = "total";

    /* renamed from: k */
    public static final String f27549k = "errMsg";

    /* renamed from: l */
    public static final String f27550l = "etag";

    /* renamed from: m */
    public static final String f27551m = "connectionCount";

    /* renamed from: n */
    private int f27552n;

    /* renamed from: o */
    private String f27553o;

    /* renamed from: p */
    private String f27554p;

    /* renamed from: q */
    private boolean f27555q;

    /* renamed from: r */
    private String f27556r;

    /* renamed from: s */
    private final AtomicInteger f27557s;

    /* renamed from: t */
    private final AtomicLong f27558t;

    /* renamed from: u */
    private long f27559u;

    /* renamed from: v */
    private String f27560v;

    /* renamed from: w */
    private String f27561w;

    /* renamed from: x */
    private int f27562x;

    /* renamed from: y */
    private boolean f27563y;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: a */
    public void m13587a(int i) {
        this.f27552n = i;
    }

    /* renamed from: a */
    public void m13585a(String str) {
        this.f27553o = str;
    }

    /* renamed from: a */
    public void m13584a(String str, boolean z) {
        this.f27554p = str;
        this.f27555q = z;
    }

    /* renamed from: a */
    public void m13588a(byte b) {
        this.f27557s.set(b);
    }

    /* renamed from: a */
    public void m13586a(long j) {
        this.f27558t.set(j);
    }

    /* renamed from: b */
    public void m13581b(long j) {
        this.f27558t.addAndGet(j);
    }

    /* renamed from: c */
    public void m13578c(long j) {
        this.f27563y = j > 2147483647L;
        this.f27559u = j;
    }

    /* renamed from: a */
    public int m13589a() {
        return this.f27552n;
    }

    /* renamed from: b */
    public String m13583b() {
        return this.f27553o;
    }

    /* renamed from: c */
    public String m13579c() {
        return this.f27554p;
    }

    /* renamed from: d */
    public String m13576d() {
        return FileDownloadUtils.m13707a(m13579c(), m13567l(), m13566m());
    }

    /* renamed from: e */
    public String m13574e() {
        if (m13576d() == null) {
            return null;
        }
        return FileDownloadUtils.m13685e(m13576d());
    }

    /* renamed from: f */
    public byte m13573f() {
        return (byte) this.f27557s.get();
    }

    /* renamed from: g */
    public long m13572g() {
        return this.f27558t.get();
    }

    /* renamed from: h */
    public long m13571h() {
        return this.f27559u;
    }

    /* renamed from: i */
    public boolean m13570i() {
        return this.f27559u == -1;
    }

    /* renamed from: j */
    public String m13569j() {
        return this.f27561w;
    }

    /* renamed from: b */
    public void m13580b(String str) {
        this.f27561w = str;
    }

    /* renamed from: k */
    public String m13568k() {
        return this.f27560v;
    }

    /* renamed from: c */
    public void m13577c(String str) {
        this.f27560v = str;
    }

    /* renamed from: d */
    public void m13575d(String str) {
        this.f27556r = str;
    }

    /* renamed from: l */
    public boolean m13567l() {
        return this.f27555q;
    }

    /* renamed from: m */
    public String m13566m() {
        return this.f27556r;
    }

    /* renamed from: b */
    public void m13582b(int i) {
        this.f27562x = i;
    }

    /* renamed from: n */
    public int m13565n() {
        return this.f27562x;
    }

    /* renamed from: o */
    public void m13564o() {
        this.f27562x = 1;
    }

    /* renamed from: p */
    public ContentValues m13563p() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(f27541c, Integer.valueOf(m13589a()));
        contentValues.put("url", m13583b());
        contentValues.put(f27543e, m13579c());
        contentValues.put("status", Byte.valueOf(m13573f()));
        contentValues.put(f27547i, Long.valueOf(m13572g()));
        contentValues.put(f27548j, Long.valueOf(m13571h()));
        contentValues.put(f27549k, m13568k());
        contentValues.put(f27550l, m13569j());
        contentValues.put(f27551m, Integer.valueOf(m13565n()));
        contentValues.put(f27544f, Boolean.valueOf(m13567l()));
        if (m13567l() && m13566m() != null) {
            contentValues.put(f27545g, m13566m());
        }
        return contentValues;
    }

    /* renamed from: q */
    public boolean m13562q() {
        return this.f27563y;
    }

    /* renamed from: r */
    public void m13561r() {
        m13560s();
        m13559t();
    }

    /* renamed from: s */
    public void m13560s() {
        String e = m13574e();
        if (e != null) {
            File file = new File(e);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* renamed from: t */
    public void m13559t() {
        String d = m13576d();
        if (d != null) {
            File file = new File(d);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public String toString() {
        return FileDownloadUtils.m13706a("id[%d], url[%s], path[%s], status[%d], sofar[%s], total[%d], etag[%s], %s", Integer.valueOf(this.f27552n), this.f27553o, this.f27554p, Integer.valueOf(this.f27557s.get()), this.f27558t, Long.valueOf(this.f27559u), this.f27561w, super.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f27552n);
        parcel.writeString(this.f27553o);
        parcel.writeString(this.f27554p);
        parcel.writeByte(this.f27555q ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f27556r);
        parcel.writeByte((byte) this.f27557s.get());
        parcel.writeLong(this.f27558t.get());
        parcel.writeLong(this.f27559u);
        parcel.writeString(this.f27560v);
        parcel.writeString(this.f27561w);
        parcel.writeInt(this.f27562x);
        parcel.writeByte(this.f27563y ? (byte) 1 : (byte) 0);
    }

    public FileDownloadModel() {
        this.f27558t = new AtomicLong();
        this.f27557s = new AtomicInteger();
    }

    protected FileDownloadModel(Parcel parcel) {
        this.f27552n = parcel.readInt();
        this.f27553o = parcel.readString();
        this.f27554p = parcel.readString();
        boolean z = true;
        this.f27555q = parcel.readByte() != 0;
        this.f27556r = parcel.readString();
        this.f27557s = new AtomicInteger(parcel.readByte());
        this.f27558t = new AtomicLong(parcel.readLong());
        this.f27559u = parcel.readLong();
        this.f27560v = parcel.readString();
        this.f27561w = parcel.readString();
        this.f27562x = parcel.readInt();
        this.f27563y = parcel.readByte() == 0 ? false : z;
    }
}
