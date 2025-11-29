package com.zhihu.matisse.internal.entity;

import android.content.Context;
import android.database.Cursor;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import com.zhihu.matisse.C17369R;

/* loaded from: classes5.dex */
public class Album implements Parcelable {
    public static final Parcelable.Creator<Album> CREATOR = new Parcelable.Creator<Album>() { // from class: com.zhihu.matisse.internal.entity.Album.1
        @AbstractC0209ag
        /* renamed from: a */
        public Album createFromParcel(Parcel parcel) {
            return new Album(parcel);
        }

        /* renamed from: a */
        public Album[] newArray(int i) {
            return new Album[i];
        }
    };

    /* renamed from: a */
    public static final String f55231a = String.valueOf(-1);

    /* renamed from: b */
    public static final String f55232b = "All";

    /* renamed from: c */
    private final String f55233c;

    /* renamed from: d */
    private final String f55234d;

    /* renamed from: e */
    private final String f55235e;

    /* renamed from: f */
    private long f55236f;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    Album(String str, String str2, String str3, long j) {
        this.f55233c = str;
        this.f55234d = str2;
        this.f55235e = str3;
        this.f55236f = j;
    }

    Album(Parcel parcel) {
        this.f55233c = parcel.readString();
        this.f55234d = parcel.readString();
        this.f55235e = parcel.readString();
        this.f55236f = parcel.readLong();
    }

    /* renamed from: a */
    public static Album m18437a(Cursor cursor) {
        return new Album(cursor.getString(cursor.getColumnIndex("bucket_id")), cursor.getString(cursor.getColumnIndex("_data")), cursor.getString(cursor.getColumnIndex("bucket_display_name")), cursor.getLong(cursor.getColumnIndex("count")));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f55233c);
        parcel.writeString(this.f55234d);
        parcel.writeString(this.f55235e);
        parcel.writeLong(this.f55236f);
    }

    /* renamed from: a */
    public String m18439a() {
        return this.f55233c;
    }

    /* renamed from: b */
    public String m18436b() {
        return this.f55234d;
    }

    /* renamed from: c */
    public long m18435c() {
        return this.f55236f;
    }

    /* renamed from: d */
    public void m18434d() {
        this.f55236f++;
    }

    /* renamed from: a */
    public String m18438a(Context context) {
        if (m18433e()) {
            return context.getString(C17369R.string.album_name_all);
        }
        return this.f55235e;
    }

    /* renamed from: e */
    public boolean m18433e() {
        return f55231a.equals(this.f55233c);
    }

    /* renamed from: f */
    public boolean m18432f() {
        return this.f55236f == 0;
    }
}
