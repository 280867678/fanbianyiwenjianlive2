package com.liulishuo.filedownloader.model;

import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;
import com.liulishuo.filedownloader.n0.h;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public class FileDownloadModel implements Parcelable {
    public static final int A0 = -1;
    public static final int B0 = 100;
    public static final String C0 = "_id";
    public static final Parcelable.Creator<FileDownloadModel> CREATOR = new a();
    public static final String D0 = "url";
    public static final String E0 = "path";
    public static final String F0 = "pathAsDirectory";
    public static final String G0 = "filename";
    public static final String H0 = "status";
    public static final String I0 = "sofar";
    public static final String J0 = "total";
    public static final String K0 = "errMsg";
    public static final String L0 = "etag";
    public static final String M0 = "connectionCount";
    private int o0;
    private String p0;
    private String q0;
    private boolean r0;
    private String s0;
    private final AtomicInteger t0;
    private final AtomicLong u0;
    private long v0;
    private String w0;
    private String x0;
    private int y0;
    private boolean z0;

    /* loaded from: classes2.dex */
    static class a implements Parcelable.Creator<FileDownloadModel> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FileDownloadModel createFromParcel(Parcel parcel) {
            return new FileDownloadModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FileDownloadModel[] newArray(int i) {
            return new FileDownloadModel[i];
        }
    }

    public FileDownloadModel() {
        this.u0 = new AtomicLong();
        this.t0 = new AtomicInteger();
    }

    public void a(String str, boolean z) {
        this.q0 = str;
        this.r0 = z;
    }

    public void b(int i) {
        this.o0 = i;
    }

    public void c(long j) {
        this.z0 = j > 2147483647L;
        this.v0 = j;
    }

    public void d(String str) {
        this.p0 = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.x0;
    }

    public String f() {
        return this.w0;
    }

    public String g() {
        return this.s0;
    }

    public int h() {
        return this.o0;
    }

    public String i() {
        return this.q0;
    }

    public long j() {
        return this.u0.get();
    }

    public byte k() {
        return (byte) this.t0.get();
    }

    public String l() {
        return h.a(i(), r(), g());
    }

    public String m() {
        if (l() == null) {
            return null;
        }
        return h.k(l());
    }

    public long n() {
        return this.v0;
    }

    public String o() {
        return this.p0;
    }

    public boolean p() {
        return this.v0 == -1;
    }

    public boolean q() {
        return this.z0;
    }

    public boolean r() {
        return this.r0;
    }

    public void s() {
        this.y0 = 1;
    }

    public ContentValues t() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(C0, Integer.valueOf(h()));
        contentValues.put("url", o());
        contentValues.put(E0, i());
        contentValues.put("status", Byte.valueOf(k()));
        contentValues.put(I0, Long.valueOf(j()));
        contentValues.put(J0, Long.valueOf(n()));
        contentValues.put(K0, f());
        contentValues.put(L0, e());
        contentValues.put(M0, Integer.valueOf(d()));
        contentValues.put(F0, Boolean.valueOf(r()));
        if (r() && g() != null) {
            contentValues.put(G0, g());
        }
        return contentValues;
    }

    public String toString() {
        return h.a("id[%d], url[%s], path[%s], status[%d], sofar[%s], total[%d], etag[%s], %s", Integer.valueOf(this.o0), this.p0, this.q0, Integer.valueOf(this.t0.get()), this.u0, Long.valueOf(this.v0), this.x0, super.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o0);
        parcel.writeString(this.p0);
        parcel.writeString(this.q0);
        parcel.writeByte(this.r0 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.s0);
        parcel.writeByte((byte) this.t0.get());
        parcel.writeLong(this.u0.get());
        parcel.writeLong(this.v0);
        parcel.writeString(this.w0);
        parcel.writeString(this.x0);
        parcel.writeInt(this.y0);
        parcel.writeByte(this.z0 ? (byte) 1 : (byte) 0);
    }

    public void b(long j) {
        this.u0.set(j);
    }

    public int d() {
        return this.y0;
    }

    public void a(byte b2) {
        this.t0.set(b2);
    }

    public void b(String str) {
        this.w0 = str;
    }

    public void c(String str) {
        this.s0 = str;
    }

    protected FileDownloadModel(Parcel parcel) {
        this.o0 = parcel.readInt();
        this.p0 = parcel.readString();
        this.q0 = parcel.readString();
        boolean z = true;
        this.r0 = parcel.readByte() != 0;
        this.s0 = parcel.readString();
        this.t0 = new AtomicInteger(parcel.readByte());
        this.u0 = new AtomicLong(parcel.readLong());
        this.v0 = parcel.readLong();
        this.w0 = parcel.readString();
        this.x0 = parcel.readString();
        this.y0 = parcel.readInt();
        this.z0 = parcel.readByte() == 0 ? false : z;
    }

    public void a(long j) {
        this.u0.addAndGet(j);
    }

    public void b() {
        c();
        a();
    }

    public void c() {
        String m = m();
        if (m != null) {
            File file = new File(m);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public void a(String str) {
        this.x0 = str;
    }

    public void a(int i) {
        this.y0 = i;
    }

    public void a() {
        String l = l();
        if (l != null) {
            File file = new File(l);
            if (file.exists()) {
                file.delete();
            }
        }
    }
}
