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

    /* renamed from: d */
    private static final long f10534d = 1048576;

    /* renamed from: e */
    private String f10535e;

    /* renamed from: f */
    private String f10536f;

    /* renamed from: g */
    private String f10537g;

    /* renamed from: h */
    private String f10538h;

    @Override // com.bilibili.boxing.model.entity.BaseMedia, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private VideoMedia() {
    }

    @Override // com.bilibili.boxing.model.entity.BaseMedia
    /* renamed from: a */
    public BaseMedia.TYPE mo27905a() {
        return BaseMedia.TYPE.VIDEO;
    }

    public VideoMedia(C1606a aVar) {
        super(aVar.f10539a, aVar.f10541c);
        this.f10535e = aVar.f10540b;
        this.f10536f = aVar.f10542d;
        this.f10512c = aVar.f10543e;
        this.f10537g = aVar.f10544f;
        this.f10538h = aVar.f10545g;
    }

    /* renamed from: e */
    public String m27902e() {
        try {
            return m27904a(Long.parseLong(this.f10536f));
        } catch (NumberFormatException unused) {
            return "0:00";
        }
    }

    /* renamed from: a */
    public String m27904a(long j) {
        if (j <= 0) {
            return String.format(Locale.US, "%02d:%02d", 0, 0);
        }
        long j2 = j / 1000;
        long j3 = j2 % 60;
        long j4 = (j2 / 60) % 60;
        long j5 = j2 / 3600;
        return j5 > 0 ? String.format(Locale.US, "%02d:%02d", Long.valueOf((j5 * 60) + j4), Long.valueOf(j3)) : String.format(Locale.US, "%02d:%02d", Long.valueOf(j4), Long.valueOf(j3));
    }

    /* renamed from: d */
    public void m27903d(String str) {
        this.f10535e = str;
    }

    /* renamed from: e */
    public void m27901e(String str) {
        this.f10536f = str;
    }

    /* renamed from: f */
    public String m27900f() {
        return this.f10535e;
    }

    /* renamed from: g */
    public String m27899g() {
        double c = m27946c();
        if (c == 0.0d) {
            return "0K";
        }
        if (c >= 1048576.0d) {
            return String.format(Locale.getDefault(), "%.1f", Double.valueOf(c / 1048576.0d)) + "M";
        }
        return String.format(Locale.getDefault(), "%.1f", Double.valueOf(c / 1024.0d)) + "K";
    }

    /* renamed from: h */
    public String m27898h() {
        return this.f10537g;
    }

    /* renamed from: i */
    public String m27897i() {
        return this.f10538h;
    }

    /* renamed from: com.bilibili.boxing.model.entity.impl.VideoMedia$a */
    /* loaded from: classes.dex */
    public static class C1606a {

        /* renamed from: a */
        private String f10539a;

        /* renamed from: b */
        private String f10540b;

        /* renamed from: c */
        private String f10541c;

        /* renamed from: d */
        private String f10542d;

        /* renamed from: e */
        private String f10543e;

        /* renamed from: f */
        private String f10544f;

        /* renamed from: g */
        private String f10545g;

        public C1606a(String str, String str2) {
            this.f10539a = str;
            this.f10541c = str2;
        }

        /* renamed from: a */
        public C1606a m27892a(String str) {
            this.f10540b = str;
            return this;
        }

        /* renamed from: b */
        public C1606a m27890b(String str) {
            this.f10542d = str;
            return this;
        }

        /* renamed from: c */
        public C1606a m27888c(String str) {
            this.f10543e = str;
            return this;
        }

        /* renamed from: d */
        public C1606a m27886d(String str) {
            this.f10544f = str;
            return this;
        }

        /* renamed from: e */
        public C1606a m27884e(String str) {
            this.f10545g = str;
            return this;
        }

        /* renamed from: a */
        public VideoMedia m27894a() {
            return new VideoMedia(this);
        }
    }

    @Override // com.bilibili.boxing.model.entity.BaseMedia, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f10535e);
        parcel.writeString(this.f10536f);
        parcel.writeString(this.f10537g);
        parcel.writeString(this.f10538h);
    }

    protected VideoMedia(Parcel parcel) {
        super(parcel);
        this.f10535e = parcel.readString();
        this.f10536f = parcel.readString();
        this.f10537g = parcel.readString();
        this.f10538h = parcel.readString();
    }
}
