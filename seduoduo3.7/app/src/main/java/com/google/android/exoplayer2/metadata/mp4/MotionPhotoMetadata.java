package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.primitives.Longs;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes.dex */
public final class MotionPhotoMetadata implements Metadata.Entry {
    public static final Parcelable.Creator<MotionPhotoMetadata> CREATOR = new Parcelable.Creator<MotionPhotoMetadata>() { // from class: com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MotionPhotoMetadata createFromParcel(Parcel parcel) {
            return new MotionPhotoMetadata(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MotionPhotoMetadata[] newArray(int i) {
            return new MotionPhotoMetadata[i];
        }
    };

    /* renamed from: a */
    public final long f16291a;

    /* renamed from: b */
    public final long f16292b;

    /* renamed from: c */
    public final long f16293c;

    /* renamed from: d */
    public final long f16294d;

    /* renamed from: e */
    public final long f16295e;

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* renamed from: a */
    public /* synthetic */ void mo27481a(MediaMetadata.Builder builder) {
        p013c.p017b.p018a.p019a.p035g.Metadata.m35955a(this, builder);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    /* renamed from: c */
    public /* synthetic */ Format mo27480c() {
        return p013c.p017b.p018a.p019a.p035g.Metadata.m35954b(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    /* renamed from: d */
    public /* synthetic */ byte[] mo27479d() {
        return p013c.p017b.p018a.p019a.p035g.Metadata.m35956a(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MotionPhotoMetadata.class != obj.getClass()) {
            return false;
        }
        MotionPhotoMetadata motionPhotoMetadata = (MotionPhotoMetadata) obj;
        return this.f16291a == motionPhotoMetadata.f16291a && this.f16292b == motionPhotoMetadata.f16292b && this.f16293c == motionPhotoMetadata.f16293c && this.f16294d == motionPhotoMetadata.f16294d && this.f16295e == motionPhotoMetadata.f16295e;
    }

    public int hashCode() {
        return ((((((((527 + Longs.m17114a(this.f16291a)) * 31) + Longs.m17114a(this.f16292b)) * 31) + Longs.m17114a(this.f16293c)) * 31) + Longs.m17114a(this.f16294d)) * 31) + Longs.m17114a(this.f16295e);
    }

    public String toString() {
        long j = this.f16291a;
        long j2 = this.f16292b;
        long j3 = this.f16293c;
        long j4 = this.f16294d;
        long j5 = this.f16295e;
        StringBuilder sb = new StringBuilder((int) TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION);
        sb.append("Motion photo metadata: photoStartPosition=");
        sb.append(j);
        sb.append(", photoSize=");
        sb.append(j2);
        sb.append(", photoPresentationTimestampUs=");
        sb.append(j3);
        sb.append(", videoStartPosition=");
        sb.append(j4);
        sb.append(", videoSize=");
        sb.append(j5);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f16291a);
        parcel.writeLong(this.f16292b);
        parcel.writeLong(this.f16293c);
        parcel.writeLong(this.f16294d);
        parcel.writeLong(this.f16295e);
    }

    public MotionPhotoMetadata(long j, long j2, long j3, long j4, long j5) {
        this.f16291a = j;
        this.f16292b = j2;
        this.f16293c = j3;
        this.f16294d = j4;
        this.f16295e = j5;
    }

    public MotionPhotoMetadata(Parcel parcel) {
        this.f16291a = parcel.readLong();
        this.f16292b = parcel.readLong();
        this.f16293c = parcel.readLong();
        this.f16294d = parcel.readLong();
        this.f16295e = parcel.readLong();
    }
}
