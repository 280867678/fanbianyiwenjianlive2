package com.slzhibo.library.p018ui.view.widget.matisse.internal.entity;

import android.content.ContentUris;
import android.database.Cursor;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.support.annotation.Nullable;
import com.luck.picture.lib.model.LocalMediaLoader;
import com.slzhibo.library.utils.picker.MimeType;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item */
/* loaded from: classes2.dex */
public class Item implements Parcelable {
    public static final Parcelable.Creator<Item> CREATOR = new C2919a();

    /* renamed from: b */
    public final long f8879b;

    /* renamed from: c */
    public final String f8880c;

    /* renamed from: d */
    public final Uri f8881d;

    /* renamed from: e */
    public final long f8882e;

    /* renamed from: f */
    public final long f8883f;

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item$a */
    /* loaded from: classes2.dex */
    public static class C2919a implements Parcelable.Creator<Item> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @Nullable
        public Item createFromParcel(Parcel parcel) {
            return new Item(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Item[] newArray(int i) {
            return new Item[i];
        }
    }

    public /* synthetic */ Item(Parcel parcel, C2919a aVar) {
        this(parcel);
    }

    /* renamed from: a */
    public static Item m13797a(Cursor cursor) {
        return new Item(cursor.getLong(cursor.getColumnIndex("_id")), cursor.getString(cursor.getColumnIndex("mime_type")), cursor.getLong(cursor.getColumnIndex("_size")), cursor.getLong(cursor.getColumnIndex(LocalMediaLoader.DURATION)));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Item)) {
            return false;
        }
        Item item = (Item) obj;
        if (this.f8879b != item.f8879b) {
            return false;
        }
        String str = this.f8880c;
        if ((str == null || !str.equals(item.f8880c)) && (this.f8880c != null || item.f8880c != null)) {
            return false;
        }
        Uri uri = this.f8881d;
        return ((uri != null && uri.equals(item.f8881d)) || (this.f8881d == null && item.f8881d == null)) && this.f8882e == item.f8882e && this.f8883f == item.f8883f;
    }

    public int hashCode() {
        int hashCode = Long.valueOf(this.f8879b).hashCode() + 31;
        String str = this.f8880c;
        if (str != null) {
            hashCode = (hashCode * 31) + str.hashCode();
        }
        return (((((hashCode * 31) + this.f8881d.hashCode()) * 31) + Long.valueOf(this.f8882e).hashCode()) * 31) + Long.valueOf(this.f8883f).hashCode();
    }

    /* renamed from: n */
    public Uri m13796n() {
        return this.f8881d;
    }

    /* renamed from: o */
    public boolean m13795o() {
        return this.f8879b == -1;
    }

    /* renamed from: p */
    public boolean m13794p() {
        return MimeType.isGif(this.f8880c);
    }

    /* renamed from: q */
    public boolean m13793q() {
        return MimeType.isImage(this.f8880c);
    }

    /* renamed from: r */
    public boolean m13792r() {
        return MimeType.isVideo(this.f8880c);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f8879b);
        parcel.writeString(this.f8880c);
        parcel.writeParcelable(this.f8881d, 0);
        parcel.writeLong(this.f8882e);
        parcel.writeLong(this.f8883f);
    }

    public Item(long j, String str, long j2, long j3) {
        Uri uri;
        this.f8879b = j;
        this.f8880c = str;
        if (m13793q()) {
            uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else if (m13792r()) {
            uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        } else {
            uri = MediaStore.Files.getContentUri("external");
        }
        this.f8881d = ContentUris.withAppendedId(uri, j);
        this.f8882e = j2;
        this.f8883f = j3;
    }

    public Item(Parcel parcel) {
        this.f8879b = parcel.readLong();
        this.f8880c = parcel.readString();
        this.f8881d = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f8882e = parcel.readLong();
        this.f8883f = parcel.readLong();
    }
}
