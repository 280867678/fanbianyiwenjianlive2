package tencent.p711w5;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p525q5.Metadata;
import tencent.p583s1.outline;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.w5.b */
/* loaded from: classes.dex */
public final class MotionPhotoMetadata implements Metadata.AbstractC4477b {
    public static final Parcelable.Creator<MotionPhotoMetadata> CREATOR = new C6113a();

    /* renamed from: a */
    public final long f23408a;

    /* renamed from: b */
    public final long f23409b;

    /* renamed from: c */
    public final long f23410c;

    /* renamed from: d */
    public final long f23411d;

    /* renamed from: e */
    public final long f23412e;

    /* compiled from: MotionPhotoMetadata.java */
    /* renamed from: tencent.w5.b$a */
    /* loaded from: classes.dex */
    public class C6113a implements Parcelable.Creator<MotionPhotoMetadata> {
        @Override // android.os.Parcelable.Creator
        public MotionPhotoMetadata createFromParcel(Parcel parcel) {
            return new MotionPhotoMetadata(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public MotionPhotoMetadata[] newArray(int i) {
            return new MotionPhotoMetadata[i];
        }
    }

    public MotionPhotoMetadata(long j, long j2, long j3, long j4, long j5) {
        this.f23408a = j;
        this.f23409b = j2;
        this.f23410c = j3;
        this.f23411d = j4;
        this.f23412e = j5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MotionPhotoMetadata.class != obj.getClass()) {
            return false;
        }
        MotionPhotoMetadata bVar = (MotionPhotoMetadata) obj;
        return this.f23408a == bVar.f23408a && this.f23409b == bVar.f23409b && this.f23410c == bVar.f23410c && this.f23411d == bVar.f23411d && this.f23412e == bVar.f23412e;
    }

    public int hashCode() {
        int Y = AnimatorSetCompat.m2356Y(this.f23409b);
        int Y2 = AnimatorSetCompat.m2356Y(this.f23410c);
        int Y3 = AnimatorSetCompat.m2356Y(this.f23411d);
        return AnimatorSetCompat.m2356Y(this.f23412e) + ((Y3 + ((Y2 + ((Y + ((AnimatorSetCompat.m2356Y(this.f23408a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        long j = this.f23408a;
        long j2 = this.f23409b;
        long j3 = this.f23410c;
        long j4 = this.f23411d;
        long j5 = this.f23412e;
        StringBuilder Q = outline.m3649Q(218, "Motion photo metadata: photoStartPosition=", j, ", photoSize=");
        Q.append(j2);
        Q.append(", photoPresentationTimestampUs=");
        Q.append(j3);
        Q.append(", videoStartPosition=");
        Q.append(j4);
        Q.append(", videoSize=");
        Q.append(j5);
        return Q.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f23408a);
        parcel.writeLong(this.f23409b);
        parcel.writeLong(this.f23410c);
        parcel.writeLong(this.f23411d);
        parcel.writeLong(this.f23412e);
    }

    public MotionPhotoMetadata(Parcel parcel, C6113a aVar) {
        this.f23408a = parcel.readLong();
        this.f23409b = parcel.readLong();
        this.f23410c = parcel.readLong();
        this.f23411d = parcel.readLong();
        this.f23412e = parcel.readLong();
    }
}
