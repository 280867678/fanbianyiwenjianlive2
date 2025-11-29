package com.zhihu.matisse.internal.entity;

import android.content.ContentUris;
import android.database.Cursor;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.support.annotation.AbstractC0209ag;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.zhihu.matisse.MimeType;

/* loaded from: classes5.dex */
public class Item implements Parcelable {
    public static final Parcelable.Creator<Item> CREATOR = new Parcelable.Creator<Item>() { // from class: com.zhihu.matisse.internal.entity.Item.1
        @AbstractC0209ag
        /* renamed from: a */
        public Item createFromParcel(Parcel parcel) {
            return new Item(parcel);
        }

        /* renamed from: a */
        public Item[] newArray(int i) {
            return new Item[i];
        }
    };

    /* renamed from: a */
    public static final long f55237a = -1;

    /* renamed from: b */
    public static final String f55238b = "Capture";

    /* renamed from: c */
    public final long f55239c;

    /* renamed from: d */
    public final String f55240d;

    /* renamed from: e */
    public final Uri f55241e;

    /* renamed from: f */
    public final long f55242f;

    /* renamed from: g */
    public final long f55243g;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private Item(long j, String str, long j2, long j3) {
        Uri uri;
        this.f55239c = j;
        this.f55240d = str;
        if (m18426c()) {
            uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else if (m18424e()) {
            uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        } else {
            uri = MediaStore.Files.getContentUri("external");
        }
        this.f55241e = ContentUris.withAppendedId(uri, j);
        this.f55242f = j2;
        this.f55243g = j3;
    }

    private Item(Parcel parcel) {
        this.f55239c = parcel.readLong();
        this.f55240d = parcel.readString();
        this.f55241e = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f55242f = parcel.readLong();
        this.f55243g = parcel.readLong();
    }

    /* renamed from: a */
    public static Item m18428a(Cursor cursor) {
        return new Item(cursor.getLong(cursor.getColumnIndex(TransferTable.f7658b)), cursor.getString(cursor.getColumnIndex("mime_type")), cursor.getLong(cursor.getColumnIndex("_size")), cursor.getLong(cursor.getColumnIndex("duration")));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f55239c);
        parcel.writeString(this.f55240d);
        parcel.writeParcelable(this.f55241e, 0);
        parcel.writeLong(this.f55242f);
        parcel.writeLong(this.f55243g);
    }

    /* renamed from: a */
    public Uri m18429a() {
        return this.f55241e;
    }

    /* renamed from: b */
    public boolean m18427b() {
        return this.f55239c == -1;
    }

    /* renamed from: c */
    public boolean m18426c() {
        String str = this.f55240d;
        if (str == null) {
            return false;
        }
        return str.equals(MimeType.JPEG.toString()) || this.f55240d.equals(MimeType.PNG.toString()) || this.f55240d.equals(MimeType.GIF.toString()) || this.f55240d.equals(MimeType.BMP.toString()) || this.f55240d.equals(MimeType.WEBP.toString());
    }

    /* renamed from: d */
    public boolean m18425d() {
        String str = this.f55240d;
        if (str == null) {
            return false;
        }
        return str.equals(MimeType.GIF.toString());
    }

    /* renamed from: e */
    public boolean m18424e() {
        String str = this.f55240d;
        if (str == null) {
            return false;
        }
        return str.equals(MimeType.MPEG.toString()) || this.f55240d.equals(MimeType.MP4.toString()) || this.f55240d.equals(MimeType.QUICKTIME.toString()) || this.f55240d.equals(MimeType.THREEGPP.toString()) || this.f55240d.equals(MimeType.THREEGPP2.toString()) || this.f55240d.equals(MimeType.MKV.toString()) || this.f55240d.equals(MimeType.WEBM.toString()) || this.f55240d.equals(MimeType.TS.toString()) || this.f55240d.equals(MimeType.AVI.toString());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Item)) {
            return false;
        }
        Item item = (Item) obj;
        if (this.f55239c != item.f55239c) {
            return false;
        }
        String str = this.f55240d;
        if ((str == null || !str.equals(item.f55240d)) && (this.f55240d != null || item.f55240d != null)) {
            return false;
        }
        Uri uri = this.f55241e;
        return ((uri != null && uri.equals(item.f55241e)) || (this.f55241e == null && item.f55241e == null)) && this.f55242f == item.f55242f && this.f55243g == item.f55243g;
    }

    public int hashCode() {
        int hashCode = Long.valueOf(this.f55239c).hashCode() + 31;
        String str = this.f55240d;
        if (str != null) {
            hashCode = (hashCode * 31) + str.hashCode();
        }
        return (((((hashCode * 31) + this.f55241e.hashCode()) * 31) + Long.valueOf(this.f55242f).hashCode()) * 31) + Long.valueOf(this.f55243g).hashCode();
    }
}
