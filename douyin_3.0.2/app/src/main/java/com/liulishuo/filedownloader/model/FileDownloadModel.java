package com.liulishuo.filedownloader.model;

import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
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
    public static final int f25355a = -1;

    /* renamed from: b */
    public static final int f25356b = 100;

    /* renamed from: c */
    public static final String f25357c = "_id";

    /* renamed from: d */
    public static final String f25358d = "url";

    /* renamed from: e */
    public static final String f25359e = "path";

    /* renamed from: f */
    public static final String f25360f = "pathAsDirectory";

    /* renamed from: g */
    public static final String f25361g = "filename";

    /* renamed from: h */
    public static final String f25362h = "status";

    /* renamed from: i */
    public static final String f25363i = "sofar";

    /* renamed from: j */
    public static final String f25364j = "total";

    /* renamed from: k */
    public static final String f25365k = "errMsg";

    /* renamed from: l */
    public static final String f25366l = "etag";

    /* renamed from: m */
    public static final String f25367m = "connectionCount";

    /* renamed from: n */
    private int f25368n;

    /* renamed from: o */
    private String f25369o;

    /* renamed from: p */
    private String f25370p;

    /* renamed from: q */
    private boolean f25371q;

    /* renamed from: r */
    private String f25372r;

    /* renamed from: s */
    private final AtomicInteger f25373s;

    /* renamed from: t */
    private final AtomicLong f25374t;

    /* renamed from: u */
    private long f25375u;

    /* renamed from: v */
    private String f25376v;

    /* renamed from: w */
    private String f25377w;

    /* renamed from: x */
    private int f25378x;

    /* renamed from: y */
    private boolean f25379y;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: a */
    public void m11185a(int i) {
        this.f25368n = i;
    }

    /* renamed from: a */
    public void m11183a(String str) {
        this.f25369o = str;
    }

    /* renamed from: a */
    public void m11182a(String str, boolean z) {
        this.f25370p = str;
        this.f25371q = z;
    }

    /* renamed from: a */
    public void m11186a(byte b) {
        this.f25373s.set(b);
    }

    /* renamed from: a */
    public void m11184a(long j) {
        this.f25374t.set(j);
    }

    /* renamed from: b */
    public void m11179b(long j) {
        this.f25374t.addAndGet(j);
    }

    /* renamed from: c */
    public void m11176c(long j) {
        this.f25379y = j > 2147483647L;
        this.f25375u = j;
    }

    /* renamed from: a */
    public int m11187a() {
        return this.f25368n;
    }

    /* renamed from: b */
    public String m11181b() {
        return this.f25369o;
    }

    /* renamed from: c */
    public String m11177c() {
        return this.f25370p;
    }

    /* renamed from: d */
    public String m11174d() {
        return FileDownloadUtils.m11305a(m11177c(), m11165l(), m11164m());
    }

    /* renamed from: e */
    public String m11172e() {
        if (m11174d() == null) {
            return null;
        }
        return FileDownloadUtils.m11283e(m11174d());
    }

    /* renamed from: f */
    public byte m11171f() {
        return (byte) this.f25373s.get();
    }

    /* renamed from: g */
    public long m11170g() {
        return this.f25374t.get();
    }

    /* renamed from: h */
    public long m11169h() {
        return this.f25375u;
    }

    /* renamed from: i */
    public boolean m11168i() {
        return this.f25375u == -1;
    }

    /* renamed from: j */
    public String m11167j() {
        return this.f25377w;
    }

    /* renamed from: b */
    public void m11178b(String str) {
        this.f25377w = str;
    }

    /* renamed from: k */
    public String m11166k() {
        return this.f25376v;
    }

    /* renamed from: c */
    public void m11175c(String str) {
        this.f25376v = str;
    }

    /* renamed from: d */
    public void m11173d(String str) {
        this.f25372r = str;
    }

    /* renamed from: l */
    public boolean m11165l() {
        return this.f25371q;
    }

    /* renamed from: m */
    public String m11164m() {
        return this.f25372r;
    }

    /* renamed from: b */
    public void m11180b(int i) {
        this.f25378x = i;
    }

    /* renamed from: n */
    public int m11163n() {
        return this.f25378x;
    }

    /* renamed from: o */
    public void m11162o() {
        this.f25378x = 1;
    }

    /* renamed from: p */
    public ContentValues m11161p() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(f25357c, Integer.valueOf(m11187a()));
        contentValues.put("url", m11181b());
        contentValues.put(f25359e, m11177c());
        contentValues.put("status", Byte.valueOf(m11171f()));
        contentValues.put(f25363i, Long.valueOf(m11170g()));
        contentValues.put(f25364j, Long.valueOf(m11169h()));
        contentValues.put(f25365k, m11166k());
        contentValues.put(f25366l, m11167j());
        contentValues.put(f25367m, Integer.valueOf(m11163n()));
        contentValues.put(f25360f, Boolean.valueOf(m11165l()));
        if (m11165l() && m11164m() != null) {
            contentValues.put(f25361g, m11164m());
        }
        return contentValues;
    }

    /* renamed from: q */
    public boolean m11160q() {
        return this.f25379y;
    }

    /* renamed from: r */
    public void m11159r() {
        m11158s();
        m11157t();
    }

    /* renamed from: s */
    public void m11158s() {
        String e = m11172e();
        if (e != null) {
            File file = new File(e);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* renamed from: t */
    public void m11157t() {
        String d = m11174d();
        if (d != null) {
            File file = new File(d);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public String toString() {
        return FileDownloadUtils.m11304a("id[%d], url[%s], path[%s], status[%d], sofar[%s], total[%d], etag[%s], %s", Integer.valueOf(this.f25368n), this.f25369o, this.f25370p, Integer.valueOf(this.f25373s.get()), this.f25374t, Long.valueOf(this.f25375u), this.f25377w, super.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f25368n);
        parcel.writeString(this.f25369o);
        parcel.writeString(this.f25370p);
        parcel.writeByte(this.f25371q ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f25372r);
        parcel.writeByte((byte) this.f25373s.get());
        parcel.writeLong(this.f25374t.get());
        parcel.writeLong(this.f25375u);
        parcel.writeString(this.f25376v);
        parcel.writeString(this.f25377w);
        parcel.writeInt(this.f25378x);
        parcel.writeByte(this.f25379y ? (byte) 1 : (byte) 0);
    }

    public FileDownloadModel() {
        this.f25374t = new AtomicLong();
        this.f25373s = new AtomicInteger();
    }

    protected FileDownloadModel(Parcel parcel) {
        this.f25368n = parcel.readInt();
        this.f25369o = parcel.readString();
        this.f25370p = parcel.readString();
        boolean z = true;
        this.f25371q = parcel.readByte() != 0;
        this.f25372r = parcel.readString();
        this.f25373s = new AtomicInteger(parcel.readByte());
        this.f25374t = new AtomicLong(parcel.readLong());
        this.f25375u = parcel.readLong();
        this.f25376v = parcel.readString();
        this.f25377w = parcel.readString();
        this.f25378x = parcel.readInt();
        this.f25379y = parcel.readByte() == 0 ? false : z;
    }
}
