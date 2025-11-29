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

/* loaded from: classes.dex */
public class ImageMedia extends BaseMedia implements Parcelable {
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

    /* renamed from: d */
    private static final long f10514d = 1048576;

    /* renamed from: e */
    private static final long f10515e = 1048576;

    /* renamed from: f */
    private boolean f10516f;

    /* renamed from: g */
    private String f10517g;

    /* renamed from: h */
    private String f10518h;

    /* renamed from: i */
    private int f10519i;

    /* renamed from: j */
    private int f10520j;

    /* renamed from: k */
    private IMAGE_TYPE f10521k;

    /* renamed from: l */
    private String f10522l;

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

    public ImageMedia(String str, String str2) {
        super(str, str2);
    }

    public ImageMedia(@NonNull File file) {
        this.f10511b = String.valueOf(System.currentTimeMillis());
        this.f10510a = file.getAbsolutePath();
        this.f10512c = String.valueOf(file.length());
        this.f10516f = true;
    }

    public ImageMedia(C1604a aVar) {
        super(aVar.f10526a, aVar.f10527b);
        this.f10517g = aVar.f10529d;
        this.f10512c = aVar.f10530e;
        this.f10519i = aVar.f10531f;
        this.f10516f = aVar.f10528c;
        this.f10520j = aVar.f10532g;
        this.f10522l = aVar.f10533h;
        this.f10521k = m27932e(aVar.f10533h);
    }

    @Override // com.bilibili.boxing.model.entity.BaseMedia
    /* renamed from: a */
    public BaseMedia.TYPE mo27905a() {
        return BaseMedia.TYPE.IMAGE;
    }

    /* renamed from: e */
    public boolean m27933e() {
        return this.f10516f;
    }

    /* renamed from: a */
    public void m27938a(boolean z) {
        this.f10516f = z;
    }

    /* renamed from: f */
    public boolean m27931f() {
        return m27930g() && m27946c() > 1048576;
    }

    /* renamed from: g */
    public boolean m27930g() {
        return m27928i() == IMAGE_TYPE.GIF;
    }

    /* renamed from: a */
    public boolean m27940a(ImageCompressor fVar) {
        return CompressTask.m27840a(fVar, this, 1048576L);
    }

    /* renamed from: a */
    public boolean m27939a(ImageCompressor fVar, long j) {
        return CompressTask.m27840a(fVar, this, j);
    }

    /* renamed from: h */
    public String m27929h() {
        return m27928i() == IMAGE_TYPE.GIF ? "image/gif" : m27928i() == IMAGE_TYPE.JPG ? "image/jpeg" : "image/jpeg";
    }

    /* renamed from: i */
    public IMAGE_TYPE m27928i() {
        return this.f10521k;
    }

    /* renamed from: e */
    private IMAGE_TYPE m27932e(String str) {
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

    /* renamed from: a */
    public void m27941a(IMAGE_TYPE image_type) {
        this.f10521k = image_type;
    }

    @Override // com.bilibili.boxing.model.entity.BaseMedia
    /* renamed from: b */
    public String mo27937b() {
        return this.f10511b;
    }

    /* renamed from: j */
    public int m27927j() {
        return this.f10519i;
    }

    /* renamed from: k */
    public int m27926k() {
        return this.f10520j;
    }

    /* renamed from: l */
    public String m27925l() {
        return this.f10518h;
    }

    /* renamed from: m */
    public void m27924m() {
        BoxingExifHelper.m27850a(m27944d());
    }

    /* renamed from: a */
    public void m27942a(final ContentResolver contentResolver) {
        BoxingExecutor.m27856a().m27855a(new Runnable() { // from class: com.bilibili.boxing.model.entity.impl.ImageMedia.1
            @Override // java.lang.Runnable
            public void run() {
                if (contentResolver != null && !TextUtils.isEmpty(ImageMedia.this.mo27937b())) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("title", ImageMedia.this.mo27937b());
                    contentValues.put("mime_type", ImageMedia.this.m27929h());
                    contentValues.put("_data", ImageMedia.this.m27944d());
                    contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                }
            }
        });
    }

    /* renamed from: d */
    public void m27934d(String str) {
        this.f10518h = str;
    }

    @Override // com.bilibili.boxing.model.entity.BaseMedia
    /* renamed from: b */
    public void mo27935b(String str) {
        this.f10512c = str;
    }

    /* renamed from: a */
    public void m27943a(int i) {
        this.f10519i = i;
    }

    /* renamed from: b */
    public void m27936b(int i) {
        this.f10520j = i;
    }

    public String toString() {
        return "ImageMedia{, mThumbnailPath='" + this.f10517g + "', mCompressPath='" + this.f10518h + "', mSize='" + this.f10512c + "', mHeight=" + this.f10519i + ", mWidth=" + this.f10520j;
    }

    public int hashCode() {
        return (this.f10511b.hashCode() * 31) + (this.f10510a != null ? this.f10510a.hashCode() : 0);
    }

    @NonNull
    /* renamed from: n */
    public String m27923n() {
        if (BoxingFileHelper.m27843c(this.f10517g)) {
            return this.f10517g;
        }
        if (BoxingFileHelper.m27843c(this.f10518h)) {
            return this.f10518h;
        }
        return this.f10510a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ImageMedia imageMedia = (ImageMedia) obj;
        return !TextUtils.isEmpty(this.f10510a) && !TextUtils.isEmpty(imageMedia.f10510a) && this.f10510a.equals(imageMedia.f10510a);
    }

    /* renamed from: com.bilibili.boxing.model.entity.impl.ImageMedia$a */
    /* loaded from: classes.dex */
    public static class C1604a {

        /* renamed from: a */
        private String f10526a;

        /* renamed from: b */
        private String f10527b;

        /* renamed from: c */
        private boolean f10528c;

        /* renamed from: d */
        private String f10529d;

        /* renamed from: e */
        private String f10530e;

        /* renamed from: f */
        private int f10531f;

        /* renamed from: g */
        private int f10532g;

        /* renamed from: h */
        private String f10533h;

        public C1604a(String str, String str2) {
            this.f10526a = str;
            this.f10527b = str2;
        }

        /* renamed from: a */
        public C1604a m27916a(boolean z) {
            this.f10528c = z;
            return this;
        }

        /* renamed from: a */
        public C1604a m27917a(String str) {
            this.f10529d = str;
            return this;
        }

        /* renamed from: a */
        public C1604a m27919a(int i) {
            this.f10531f = i;
            return this;
        }

        /* renamed from: b */
        public C1604a m27915b(int i) {
            this.f10532g = i;
            return this;
        }

        /* renamed from: b */
        public C1604a m27913b(String str) {
            this.f10533h = str;
            return this;
        }

        /* renamed from: c */
        public C1604a m27911c(String str) {
            this.f10530e = str;
            return this;
        }

        /* renamed from: a */
        public ImageMedia m27920a() {
            return new ImageMedia(this);
        }
    }

    @Override // com.bilibili.boxing.model.entity.BaseMedia, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.f10516f ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f10517g);
        parcel.writeString(this.f10518h);
        parcel.writeInt(this.f10519i);
        parcel.writeInt(this.f10520j);
        IMAGE_TYPE image_type = this.f10521k;
        parcel.writeInt(image_type == null ? -1 : image_type.ordinal());
        parcel.writeString(this.f10522l);
    }

    protected ImageMedia(Parcel parcel) {
        super(parcel);
        this.f10516f = parcel.readByte() != 0;
        this.f10517g = parcel.readString();
        this.f10518h = parcel.readString();
        this.f10519i = parcel.readInt();
        this.f10520j = parcel.readInt();
        int readInt = parcel.readInt();
        this.f10521k = readInt == -1 ? null : IMAGE_TYPE.values()[readInt];
        this.f10522l = parcel.readString();
    }
}
