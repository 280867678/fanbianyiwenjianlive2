package com.bilibili.boxing.model.entity.impl;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.utils.e;
import com.bilibili.boxing.utils.f;
import java.io.File;
import java.io.Serializable;

/* loaded from: classes.dex */
public class ImageMedia extends BaseMedia implements Parcelable, Serializable {
    public static final Parcelable.Creator<ImageMedia> CREATOR = new b();
    private static final long o0 = 1048576;
    private static final long p0 = 1048576;
    private String mCompressPath;
    private int mHeight;
    private IMAGE_TYPE mImageType;
    private boolean mIsSelected;
    private String mMimeType;
    private String mThumbnailPath;
    private int mWidth;

    /* loaded from: classes.dex */
    public enum IMAGE_TYPE {
        PNG,
        JPG,
        GIF
    }

    /* loaded from: classes.dex */
    class a implements Runnable {
        final /* synthetic */ ContentResolver o0;

        a(ContentResolver contentResolver) {
            this.o0 = contentResolver;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.o0 != null && !TextUtils.isEmpty(ImageMedia.this.getId())) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("title", ImageMedia.this.getId());
                contentValues.put("mime_type", ImageMedia.this.getMimeType());
                contentValues.put("_data", ImageMedia.this.getPath());
                this.o0.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            }
        }
    }

    /* loaded from: classes.dex */
    static class b implements Parcelable.Creator<ImageMedia> {
        b() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImageMedia createFromParcel(Parcel parcel) {
            return new ImageMedia(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImageMedia[] newArray(int i) {
            return new ImageMedia[i];
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private String f3377a;

        /* renamed from: b  reason: collision with root package name */
        private String f3378b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f3379c;

        /* renamed from: d  reason: collision with root package name */
        private String f3380d;
        private String e;
        private int f;
        private int g;
        private String h;

        public c(String str, String str2) {
            this.f3377a = str;
            this.f3378b = str2;
        }

        public c a(boolean z) {
            this.f3379c = z;
            return this;
        }

        public c b(int i) {
            this.g = i;
            return this;
        }

        public c c(String str) {
            this.f3380d = str;
            return this;
        }

        public c a(int i) {
            this.f = i;
            return this;
        }

        public c b(String str) {
            this.e = str;
            return this;
        }

        public c a(String str) {
            this.h = str;
            return this;
        }

        public ImageMedia a() {
            return new ImageMedia(this);
        }
    }

    public ImageMedia() {
    }

    private IMAGE_TYPE a(String str) {
        if (TextUtils.isEmpty(str)) {
            return IMAGE_TYPE.PNG;
        }
        if ("image/gif".equals(str)) {
            return IMAGE_TYPE.GIF;
        }
        if ("image/png".equals(str)) {
            return IMAGE_TYPE.PNG;
        }
        return IMAGE_TYPE.JPG;
    }

    public boolean compress(f fVar) {
        return e.a(fVar, this, 1048576L);
    }

    @Override // com.bilibili.boxing.model.entity.BaseMedia, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ImageMedia.class != obj.getClass()) {
            return false;
        }
        ImageMedia imageMedia = (ImageMedia) obj;
        return !TextUtils.isEmpty(this.mPath) && !TextUtils.isEmpty(imageMedia.mPath) && this.mPath.equals(imageMedia.mPath);
    }

    public String getCompressPath() {
        return this.mCompressPath;
    }

    public int getHeight() {
        return this.mHeight;
    }

    @Override // com.bilibili.boxing.model.entity.BaseMedia
    public String getId() {
        return this.mId;
    }

    public IMAGE_TYPE getImageType() {
        return this.mImageType;
    }

    public String getMimeType() {
        if (getImageType() == IMAGE_TYPE.GIF) {
            return "image/gif";
        }
        if (getImageType() == IMAGE_TYPE.JPG) {
        }
        return "image/jpeg";
    }

    @NonNull
    public String getThumbnailPath() {
        if (com.bilibili.boxing.utils.c.c(this.mThumbnailPath)) {
            return this.mThumbnailPath;
        }
        if (com.bilibili.boxing.utils.c.c(this.mCompressPath)) {
            return this.mCompressPath;
        }
        return this.mPath;
    }

    @Override // com.bilibili.boxing.model.entity.BaseMedia
    public BaseMedia.TYPE getType() {
        return BaseMedia.TYPE.IMAGE;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public int hashCode() {
        int hashCode = this.mId.hashCode() * 31;
        String str = this.mPath;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public boolean isGif() {
        return getImageType() == IMAGE_TYPE.GIF;
    }

    public boolean isGifOverSize() {
        return isGif() && getSize() > 1048576;
    }

    public boolean isSelected() {
        return this.mIsSelected;
    }

    public void removeExif() {
        com.bilibili.boxing.utils.b.b(getPath());
    }

    public void saveMediaStore(ContentResolver contentResolver) {
        com.bilibili.boxing.utils.a.c().b(new a(contentResolver));
    }

    public void setCompressPath(String str) {
        this.mCompressPath = str;
    }

    public void setHeight(int i) {
        this.mHeight = i;
    }

    public void setImageType(IMAGE_TYPE image_type) {
        this.mImageType = image_type;
    }

    public void setSelected(boolean z) {
        this.mIsSelected = z;
    }

    @Override // com.bilibili.boxing.model.entity.BaseMedia
    public void setSize(String str) {
        this.mSize = str;
    }

    public void setWidth(int i) {
        this.mWidth = i;
    }

    public String toString() {
        return "ImageMedia{, mThumbnailPath='" + this.mThumbnailPath + "', mCompressPath='" + this.mCompressPath + "', mSize='" + this.mSize + "', mHeight=" + this.mHeight + ", mWidth=" + this.mWidth;
    }

    @Override // com.bilibili.boxing.model.entity.BaseMedia, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.mIsSelected ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mThumbnailPath);
        parcel.writeString(this.mCompressPath);
        parcel.writeInt(this.mHeight);
        parcel.writeInt(this.mWidth);
        IMAGE_TYPE image_type = this.mImageType;
        parcel.writeInt(image_type == null ? -1 : image_type.ordinal());
        parcel.writeString(this.mMimeType);
    }

    public ImageMedia(String str, String str2) {
        super(str, str2);
    }

    public boolean compress(f fVar, long j) {
        return e.a(fVar, this, j);
    }

    public ImageMedia(@NonNull File file) {
        this.mId = String.valueOf(System.currentTimeMillis());
        this.mPath = file.getAbsolutePath();
        this.mSize = String.valueOf(file.length());
        this.mIsSelected = true;
    }

    public ImageMedia(c cVar) {
        super(cVar.f3377a, cVar.f3378b);
        this.mThumbnailPath = cVar.f3380d;
        this.mSize = cVar.e;
        this.mHeight = cVar.f;
        this.mIsSelected = cVar.f3379c;
        this.mWidth = cVar.g;
        this.mMimeType = cVar.h;
        this.mImageType = a(cVar.h);
    }

    protected ImageMedia(Parcel parcel) {
        super(parcel);
        this.mIsSelected = parcel.readByte() != 0;
        this.mThumbnailPath = parcel.readString();
        this.mCompressPath = parcel.readString();
        this.mHeight = parcel.readInt();
        this.mWidth = parcel.readInt();
        int readInt = parcel.readInt();
        this.mImageType = readInt == -1 ? null : IMAGE_TYPE.values()[readInt];
        this.mMimeType = parcel.readString();
    }
}
