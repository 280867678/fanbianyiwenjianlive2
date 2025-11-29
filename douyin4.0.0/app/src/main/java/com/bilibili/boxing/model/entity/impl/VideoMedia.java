package com.bilibili.boxing.model.entity.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.bilibili.boxing.model.entity.BaseMedia;
import java.util.Locale;

/* loaded from: classes.dex */
public class VideoMedia extends BaseMedia {
    public static final Parcelable.Creator<VideoMedia> CREATOR = new Parcelable.Creator<VideoMedia>() { // from class: com.bilibili.boxing.model.entity.impl.VideoMedia.1
        /* renamed from: a */
        public VideoMedia createFromParcel(Parcel parcel) {
            return new VideoMedia(parcel);
        }

        /* renamed from: a */
        public VideoMedia[] newArray(int i) {
            return new VideoMedia[i];
        }
    };

    /* renamed from: a */
    private static final long f12056a = 1048576;
    private String mDateTaken;
    private String mDuration;
    private String mMimeType;
    private String mTitle;

    @Override // com.bilibili.boxing.model.entity.BaseMedia, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VideoMedia() {
    }

    @Override // com.bilibili.boxing.model.entity.BaseMedia
    public BaseMedia.TYPE getType() {
        return BaseMedia.TYPE.VIDEO;
    }

    public VideoMedia(C1818a aVar) {
        super(aVar.f12057a, aVar.f12059c);
        this.mTitle = aVar.f12058b;
        this.mDuration = aVar.f12060d;
        this.mSize = aVar.f12061e;
        this.mDateTaken = aVar.f12062f;
        this.mMimeType = aVar.f12063g;
    }

    public String getDuration() {
        try {
            return formatTimeWithMin(Long.parseLong(this.mDuration));
        } catch (NumberFormatException unused) {
            return "0:00";
        }
    }

    public String formatTimeWithMin(long j) {
        if (j <= 0) {
            return String.format(Locale.US, "%02d:%02d", 0, 0);
        }
        long j2 = j / 1000;
        long j3 = j2 % 60;
        long j4 = (j2 / 60) % 60;
        long j5 = j2 / 3600;
        return j5 > 0 ? String.format(Locale.US, "%02d:%02d", Long.valueOf((j5 * 60) + j4), Long.valueOf(j3)) : String.format(Locale.US, "%02d:%02d", Long.valueOf(j4), Long.valueOf(j3));
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    public void setDuration(String str) {
        this.mDuration = str;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public String getSizeByUnit() {
        double size = getSize();
        if (size == 0.0d) {
            return "0K";
        }
        if (size >= 1048576.0d) {
            return String.format(Locale.getDefault(), "%.1f", Double.valueOf(size / 1048576.0d)) + "M";
        }
        return String.format(Locale.getDefault(), "%.1f", Double.valueOf(size / 1024.0d)) + "K";
    }

    public String getDateTaken() {
        return this.mDateTaken;
    }

    public String getMimeType() {
        return this.mMimeType;
    }

    /* renamed from: com.bilibili.boxing.model.entity.impl.VideoMedia$a */
    /* loaded from: classes.dex */
    public static class C1818a {

        /* renamed from: a */
        private String f12057a;

        /* renamed from: b */
        private String f12058b;

        /* renamed from: c */
        private String f12059c;

        /* renamed from: d */
        private String f12060d;

        /* renamed from: e */
        private String f12061e;

        /* renamed from: f */
        private String f12062f;

        /* renamed from: g */
        private String f12063g;

        public C1818a(String str, String str2) {
            this.f12057a = str;
            this.f12059c = str2;
        }

        /* renamed from: a */
        public C1818a m31771a(String str) {
            this.f12058b = str;
            return this;
        }

        /* renamed from: b */
        public C1818a m31769b(String str) {
            this.f12060d = str;
            return this;
        }

        /* renamed from: c */
        public C1818a m31767c(String str) {
            this.f12061e = str;
            return this;
        }

        /* renamed from: d */
        public C1818a m31765d(String str) {
            this.f12062f = str;
            return this;
        }

        /* renamed from: e */
        public C1818a m31763e(String str) {
            this.f12063g = str;
            return this;
        }

        /* renamed from: a */
        public VideoMedia m31773a() {
            return new VideoMedia(this);
        }
    }

    @Override // com.bilibili.boxing.model.entity.BaseMedia, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.mTitle);
        parcel.writeString(this.mDuration);
        parcel.writeString(this.mDateTaken);
        parcel.writeString(this.mMimeType);
    }

    protected VideoMedia(Parcel parcel) {
        super(parcel);
        this.mTitle = parcel.readString();
        this.mDuration = parcel.readString();
        this.mDateTaken = parcel.readString();
        this.mMimeType = parcel.readString();
    }
}
