package com.cgfay.scan.model;

import android.content.Context;
import android.database.Cursor;
import android.os.Parcel;
import android.os.Parcelable;
import com.cgfay.scan.C1554R;
import com.luck.picture.lib.config.PictureConfig;

/* loaded from: classes7.dex */
public class AlbumItem implements Parcelable {
    public static final String ALBUM_ID_ALL = "-1";
    public static final String ALBUM_NAME_ALL = "All";
    public static final Parcelable.Creator<AlbumItem> CREATOR = new Parcelable.Creator<AlbumItem>() { // from class: com.cgfay.scan.model.AlbumItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AlbumItem createFromParcel(Parcel parcel) {
            return new AlbumItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AlbumItem[] newArray(int i) {
            return new AlbumItem[i];
        }
    };
    private long count;
    private final String coverPath;
    private final String displayName;

    /* renamed from: id */
    private final String f924id;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    AlbumItem(String str, String str2, String str3, long j) {
        this.f924id = str;
        this.coverPath = str2;
        this.displayName = str3;
        this.count = j;
    }

    AlbumItem(Parcel parcel) {
        this.f924id = parcel.readString();
        this.coverPath = parcel.readString();
        this.displayName = parcel.readString();
        this.count = parcel.readLong();
    }

    public static AlbumItem valueOf(Cursor cursor) {
        return new AlbumItem(cursor.getString(cursor.getColumnIndex(PictureConfig.EXTRA_BUCKET_ID)), cursor.getString(cursor.getColumnIndex("_data")), cursor.getString(cursor.getColumnIndex("bucket_display_name")), cursor.getLong(cursor.getColumnIndex("count")));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f924id);
        parcel.writeString(this.coverPath);
        parcel.writeString(this.displayName);
        parcel.writeLong(this.count);
    }

    public String getId() {
        return this.f924id;
    }

    public String getCoverPath() {
        return this.coverPath;
    }

    public String getDisplayName(Context context) {
        if (isAll()) {
            return context.getString(C1554R.string.album_name_all);
        }
        return this.displayName;
    }

    public long getCount() {
        return this.count;
    }

    public void addCaptureCount() {
        this.count++;
    }

    public boolean isAll() {
        return "-1".equals(this.f924id);
    }

    public boolean isEmpty() {
        return this.count == 0;
    }
}
