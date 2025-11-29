package com.cgfay.scan.model;

import android.content.Context;
import android.database.Cursor;
import android.os.Parcel;
import android.os.Parcelable;
import com.cgfay.scan.R;
import com.luck.picture.lib.config.PictureConfig;

/* loaded from: classes6.dex */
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
    private final String id;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    AlbumItem(String str, String str2, String str3, long j) {
        this.id = str;
        this.coverPath = str2;
        this.displayName = str3;
        this.count = j;
    }

    AlbumItem(Parcel parcel) {
        this.id = parcel.readString();
        this.coverPath = parcel.readString();
        this.displayName = parcel.readString();
        this.count = parcel.readLong();
    }

    public static AlbumItem valueOf(Cursor cursor) {
        return new AlbumItem(cursor.getString(cursor.getColumnIndex(PictureConfig.EXTRA_BUCKET_ID)), cursor.getString(cursor.getColumnIndex("_data")), cursor.getString(cursor.getColumnIndex("bucket_display_name")), cursor.getLong(cursor.getColumnIndex("count")));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.coverPath);
        parcel.writeString(this.displayName);
        parcel.writeLong(this.count);
    }

    public String getId() {
        return this.id;
    }

    public String getCoverPath() {
        return this.coverPath;
    }

    public String getDisplayName(Context context) {
        if (isAll()) {
            return context.getString(R.string.album_name_all);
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
        return "-1".equals(this.id);
    }

    public boolean isEmpty() {
        return this.count == 0;
    }
}
