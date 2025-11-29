package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Objects;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import p013c.p017b.p018a.p019a.p035g.p037b.C0905a;

/* loaded from: classes.dex */
public final class SlowMotionData implements Metadata.Entry {
    public static final Parcelable.Creator<SlowMotionData> CREATOR = new Parcelable.Creator<SlowMotionData>() { // from class: com.google.android.exoplayer2.metadata.mp4.SlowMotionData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SlowMotionData createFromParcel(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, Segment.class.getClassLoader());
            return new SlowMotionData(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SlowMotionData[] newArray(int i) {
            return new SlowMotionData[i];
        }
    };

    /* renamed from: a */
    public final List<Segment> f16296a;

    /* loaded from: classes.dex */
    public static final class Segment implements Parcelable {

        /* renamed from: b */
        public final long f16298b;

        /* renamed from: c */
        public final long f16299c;

        /* renamed from: d */
        public final int f16300d;

        /* renamed from: a */
        public static final Comparator<Segment> f16297a = C0905a.f6793a;
        public static final Parcelable.Creator<Segment> CREATOR = new Parcelable.Creator<Segment>() { // from class: com.google.android.exoplayer2.metadata.mp4.SlowMotionData.Segment.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Segment createFromParcel(Parcel parcel) {
                return new Segment(parcel.readLong(), parcel.readLong(), parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Segment[] newArray(int i) {
                return new Segment[i];
            }
        };

        public Segment(long j, long j2, int i) {
            Assertions.m25714a(j < j2);
            this.f16298b = j;
            this.f16299c = j2;
            this.f16300d = i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Segment.class != obj.getClass()) {
                return false;
            }
            Segment segment = (Segment) obj;
            return this.f16298b == segment.f16298b && this.f16299c == segment.f16299c && this.f16300d == segment.f16300d;
        }

        public int hashCode() {
            return Objects.m19051a(Long.valueOf(this.f16298b), Long.valueOf(this.f16299c), Integer.valueOf(this.f16300d));
        }

        public String toString() {
            return Util.m25329a("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f16298b), Long.valueOf(this.f16299c), Integer.valueOf(this.f16300d));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.f16298b);
            parcel.writeLong(this.f16299c);
            parcel.writeInt(this.f16300d);
        }
    }

    public SlowMotionData(List<Segment> list) {
        this.f16296a = list;
        Assertions.m25714a(!m28457a(list));
    }

    /* renamed from: a */
    public static boolean m28457a(List<Segment> list) {
        if (list.isEmpty()) {
            return false;
        }
        long j = list.get(0).f16299c;
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).f16298b < j) {
                return true;
            }
            j = list.get(i).f16299c;
        }
        return false;
    }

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
        if (obj == null || SlowMotionData.class != obj.getClass()) {
            return false;
        }
        return this.f16296a.equals(((SlowMotionData) obj).f16296a);
    }

    public int hashCode() {
        return this.f16296a.hashCode();
    }

    public String toString() {
        String valueOf = String.valueOf(this.f16296a);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
        sb.append("SlowMotion: segments=");
        sb.append(valueOf);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f16296a);
    }
}
