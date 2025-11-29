package com.kwai.filedownloader.c;

import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.NotificationCompat;
import com.kwai.filedownloader.e.f;
import com.umeng.analytics.pro.aq;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes6.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new Parcelable.Creator<c>() { // from class: com.kwai.filedownloader.c.c.1
        private static c a(Parcel parcel) {
            return new c(parcel);
        }

        private static c[] a(int i) {
            return new c[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ c createFromParcel(Parcel parcel) {
            return a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ c[] newArray(int i) {
            return a(i);
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private int f3850a;

    /* renamed from: b  reason: collision with root package name */
    private String f3851b;
    private String c;
    private boolean d;
    private String e;
    private final AtomicInteger f;
    private final AtomicLong g;
    private long h;
    private String i;
    private String j;
    private int k;
    private boolean l;

    public c() {
        this.g = new AtomicLong();
        this.f = new AtomicInteger();
    }

    protected c(Parcel parcel) {
        this.f3850a = parcel.readInt();
        this.f3851b = parcel.readString();
        this.c = parcel.readString();
        boolean z = true;
        this.d = parcel.readByte() != 0;
        this.e = parcel.readString();
        this.f = new AtomicInteger(parcel.readByte());
        this.g = new AtomicLong(parcel.readLong());
        this.h = parcel.readLong();
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readInt();
        this.l = parcel.readByte() == 0 ? false : z;
    }

    private String q() {
        return this.i;
    }

    public final int a() {
        return this.f3850a;
    }

    public final void a(byte b2) {
        this.f.set(b2);
    }

    public final void a(int i) {
        this.f3850a = i;
    }

    public final void a(long j) {
        this.g.set(j);
    }

    public final void a(String str) {
        this.f3851b = str;
    }

    public final void a(String str, boolean z) {
        this.c = str;
        this.d = z;
    }

    public final String b() {
        return this.f3851b;
    }

    public final void b(int i) {
        this.k = i;
    }

    public final void b(long j) {
        this.g.addAndGet(j);
    }

    public final void b(String str) {
        this.j = str;
    }

    public final String c() {
        return this.c;
    }

    public final void c(long j) {
        this.l = j > 2147483647L;
        this.h = j;
    }

    public final void c(String str) {
        this.i = str;
    }

    public final String d() {
        return f.a(c(), k(), l());
    }

    public final void d(String str) {
        this.e = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String e() {
        if (d() == null) {
            return null;
        }
        return f.b(d());
    }

    public final byte f() {
        return (byte) this.f.get();
    }

    public final long g() {
        return this.g.get();
    }

    public final long h() {
        return this.h;
    }

    public final boolean i() {
        return this.h == -1;
    }

    public final String j() {
        return this.j;
    }

    public final boolean k() {
        return this.d;
    }

    public final String l() {
        return this.e;
    }

    public final int m() {
        return this.k;
    }

    public final void n() {
        this.k = 1;
    }

    public final ContentValues o() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(aq.d, Integer.valueOf(a()));
        contentValues.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, b());
        contentValues.put("path", c());
        contentValues.put(NotificationCompat.CATEGORY_STATUS, Byte.valueOf(f()));
        contentValues.put("sofar", Long.valueOf(g()));
        contentValues.put("total", Long.valueOf(h()));
        contentValues.put("errMsg", q());
        contentValues.put("etag", j());
        contentValues.put("connectionCount", Integer.valueOf(m()));
        contentValues.put("pathAsDirectory", Boolean.valueOf(k()));
        if (k() && l() != null) {
            contentValues.put("filename", l());
        }
        return contentValues;
    }

    public final boolean p() {
        return this.l;
    }

    public final String toString() {
        return f.a("id[%d], url[%s], path[%s], status[%d], sofar[%s], total[%d], etag[%s], %s", Integer.valueOf(this.f3850a), this.f3851b, this.c, Integer.valueOf(this.f.get()), this.g, Long.valueOf(this.h), this.j, super.toString());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f3850a);
        parcel.writeString(this.f3851b);
        parcel.writeString(this.c);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.e);
        parcel.writeByte((byte) this.f.get());
        parcel.writeLong(this.g.get());
        parcel.writeLong(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeInt(this.k);
        parcel.writeByte(this.l ? (byte) 1 : (byte) 0);
    }
}
