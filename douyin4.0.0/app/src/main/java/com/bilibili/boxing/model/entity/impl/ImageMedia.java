package com.bilibili.boxing.model.entity.impl;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.utils.BoxingExecutor;
import com.bilibili.boxing.utils.BoxingExifHelper;
import com.bilibili.boxing.utils.BoxingFileHelper;
import com.bilibili.boxing.utils.CompressTask;
import com.bilibili.boxing.utils.ImageCompressor;
import java.io.File;
import java.io.Serializable;

/* loaded from: classes.dex */
public class ImageMedia extends BaseMedia implements Parcelable, Serializable {
    public static final Parcelable.Creator<ImageMedia> CREATOR = new Parcelable.Creator<ImageMedia>() { // from class: com.bilibili.boxing.model.entity.impl.ImageMedia.2
        /* renamed from: a */
        public ImageMedia createFromParcel(Parcel parcel) {
            return new ImageMedia(parcel);
        }

        /* renamed from: a */
        public ImageMedia[] newArray(int i) {
            return new ImageMedia[i];
        }
    };

    /* renamed from: a */
    private static final long f12043a = 1048576;

    /* renamed from: b */
    private static final long f12044b = 1048576;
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

    @Override // com.bilibili.boxing.model.entity.BaseMedia, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ImageMedia() {
    }

    public ImageMedia(String str, String str2) {
        super(str, str2);
    }

    public ImageMedia(@NonNull File file) {
        this.mId = String.valueOf(System.currentTimeMillis());
        this.mPath = file.getAbsolutePath();
        this.mSize = String.valueOf(file.length());
        this.mIsSelected = true;
    }

    public ImageMedia(C1816a aVar) {
        super(aVar.f12048a, aVar.f12049b);
        this.mThumbnailPath = aVar.f12051d;
        this.mSize = aVar.f12052e;
        this.mHeight = aVar.f12053f;
        this.mIsSelected = aVar.f12050c;
        this.mWidth = aVar.f12054g;
        this.mMimeType = aVar.f12055h;
        this.mImageType = m31793a(aVar.f12055h);
    }

    @Override // com.bilibili.boxing.model.entity.BaseMedia
    public BaseMedia.TYPE getType() {
        return BaseMedia.TYPE.IMAGE;
    }

    public boolean isSelected() {
        return this.mIsSelected;
    }

    public void setSelected(boolean z) {
        this.mIsSelected = z;
    }

    public boolean isGifOverSize() {
        return isGif() && getSize() > 1048576;
    }

    public boolean isGif() {
        return getImageType() == IMAGE_TYPE.GIF;
    }

    public boolean compress(ImageCompressor fVar) {
        return CompressTask.m31719a(fVar, this, 1048576L);
    }

    public boolean compress(ImageCompressor fVar, long j) {
        return CompressTask.m31719a(fVar, this, j);
    }

    public String getMimeType() {
        return getImageType() == IMAGE_TYPE.GIF ? "image/gif" : getImageType() == IMAGE_TYPE.JPG ? "image/jpeg" : "image/jpeg";
    }

    public IMAGE_TYPE getImageType() {
        return this.mImageType;
    }

    /* renamed from: a */
    private IMAGE_TYPE m31793a(String str) {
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

    public void setImageType(IMAGE_TYPE image_type) {
        this.mImageType = image_type;
    }

    @Override // com.bilibili.boxing.model.entity.BaseMedia
    public String getId() {
        return this.mId;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public String getCompressPath() {
        return this.mCompressPath;
    }

    public void removeExif() {
        BoxingExifHelper.m31729a(getPath());
    }

    public void saveMediaStore(final ContentResolver contentResolver) {
        BoxingExecutor.m31735a().m31734a(new Runnable() { // from class: com.bilibili.boxing.model.entity.impl.ImageMedia.1
            @Override // java.lang.Runnable
            public void run() {
                if (contentResolver != null && !TextUtils.isEmpty(ImageMedia.this.getId())) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("title", ImageMedia.this.getId());
                    contentValues.put("mime_type", ImageMedia.this.getMimeType());
                    contentValues.put("_data", ImageMedia.this.getPath());
                    contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                }
            }
        });
    }

    public void setCompressPath(String str) {
        this.mCompressPath = str;
    }

    @Override // com.bilibili.boxing.model.entity.BaseMedia
    public void setSize(String str) {
        this.mSize = str;
    }

    public void setHeight(int i) {
        this.mHeight = i;
    }

    public void setWidth(int i) {
        this.mWidth = i;
    }

    public String toString() {
        return "ImageMedia{, mThumbnailPath='" + this.mThumbnailPath + "', mCompressPath='" + this.mCompressPath + "', mSize='" + this.mSize + "', mHeight=" + this.mHeight + ", mWidth=" + this.mWidth;
    }

    public int hashCode() {
        return (this.mId.hashCode() * 31) + (this.mPath != null ? this.mPath.hashCode() : 0);
    }

    @NonNull
    public String getThumbnailPath() {
        if (BoxingFileHelper.m31722c(this.mThumbnailPath)) {
            return this.mThumbnailPath;
        }
        if (BoxingFileHelper.m31722c(this.mCompressPath)) {
            return this.mCompressPath;
        }
        return this.mPath;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ImageMedia imageMedia = (ImageMedia) obj;
        return !TextUtils.isEmpty(this.mPath) && !TextUtils.isEmpty(imageMedia.mPath) && this.mPath.equals(imageMedia.mPath);
    }

    /* renamed from: com.bilibili.boxing.model.entity.impl.ImageMedia$a */
    /* loaded from: classes.dex */
    public static class C1816a {

        /* renamed from: a */
        private String f12048a;

        /* renamed from: b */
        private String f12049b;

        /* renamed from: c */
        private boolean f12050c;

        /* renamed from: d */
        private String f12051d;

        /* renamed from: e */
        private String f12052e;

        /* renamed from: f */
        private int f12053f;

        /* renamed from: g */
        private int f12054g;

        /* renamed from: h */
        private String f12055h;

        public C1816a(String str, String str2) {
            this.f12048a = str;
            this.f12049b = str2;
        }

        /* renamed from: a */
        public C1816a m31786a(boolean z) {
            this.f12050c = z;
            return this;
        }

        /* renamed from: a */
        public C1816a m31787a(String str) {
            this.f12051d = str;
            return this;
        }

        /* renamed from: a */
        public C1816a m31789a(int i) {
            this.f12053f = i;
            return this;
        }

        /* renamed from: b */
        public C1816a m31785b(int i) {
            this.f12054g = i;
            return this;
        }

        /* renamed from: b */
        public C1816a m31783b(String str) {
            this.f12055h = str;
            return this;
        }

        /* renamed from: c */
        public C1816a m31781c(String str) {
            this.f12052e = str;
            return this;
        }

        /* renamed from: a */
        public ImageMedia m31790a() {
            return new ImageMedia(this);
        }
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
