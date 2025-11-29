package tencent.p711w5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import tencent.p525q5.Metadata;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.w5.c */
/* loaded from: classes.dex */
public final class SlowMotionData implements Metadata.AbstractC4477b {
    public static final Parcelable.Creator<SlowMotionData> CREATOR = new C6114a();

    /* renamed from: a */
    public final List<C6115b> f23413a;

    /* compiled from: SlowMotionData.java */
    /* renamed from: tencent.w5.c$a */
    /* loaded from: classes.dex */
    public class C6114a implements Parcelable.Creator<SlowMotionData> {
        @Override // android.os.Parcelable.Creator
        public SlowMotionData createFromParcel(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, C6115b.class.getClassLoader());
            return new SlowMotionData(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public SlowMotionData[] newArray(int i) {
            return new SlowMotionData[i];
        }
    }

    /* compiled from: SlowMotionData.java */
    /* renamed from: tencent.w5.c$b */
    /* loaded from: classes.dex */
    public static final class C6115b implements Parcelable {
        public static final Parcelable.Creator<C6115b> CREATOR = new C6116a();

        /* renamed from: a */
        public final long f23414a;

        /* renamed from: b */
        public final long f23415b;

        /* renamed from: c */
        public final int f23416c;

        /* compiled from: SlowMotionData.java */
        /* renamed from: tencent.w5.c$b$a */
        /* loaded from: classes.dex */
        public class C6116a implements Parcelable.Creator<C6115b> {
            @Override // android.os.Parcelable.Creator
            public C6115b createFromParcel(Parcel parcel) {
                return new C6115b(parcel.readLong(), parcel.readLong(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            public C6115b[] newArray(int i) {
                return new C6115b[i];
            }
        }

        public C6115b(long j, long j2, int i) {
            C5817h0.m2460f(j < j2);
            this.f23414a = j;
            this.f23415b = j2;
            this.f23416c = i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C6115b.class != obj.getClass()) {
                return false;
            }
            C6115b bVar = (C6115b) obj;
            return this.f23414a == bVar.f23414a && this.f23415b == bVar.f23415b && this.f23416c == bVar.f23416c;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{Long.valueOf(this.f23414a), Long.valueOf(this.f23415b), Integer.valueOf(this.f23416c)});
        }

        public String toString() {
            return C6958m0.m615n("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f23414a), Long.valueOf(this.f23415b), Integer.valueOf(this.f23416c));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.f23414a);
            parcel.writeLong(this.f23415b);
            parcel.writeInt(this.f23416c);
        }
    }

    public SlowMotionData(List<C6115b> list) {
        this.f23413a = list;
        boolean z = false;
        if (!list.isEmpty()) {
            long j = list.get(0).f23415b;
            int i = 1;
            while (true) {
                if (i >= list.size()) {
                    break;
                } else if (list.get(i).f23414a < j) {
                    z = true;
                    break;
                } else {
                    j = list.get(i).f23415b;
                    i++;
                }
            }
        }
        C5817h0.m2460f(!z);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SlowMotionData.class != obj.getClass()) {
            return false;
        }
        return this.f23413a.equals(((SlowMotionData) obj).f23413a);
    }

    public int hashCode() {
        return this.f23413a.hashCode();
    }

    public String toString() {
        String valueOf = String.valueOf(this.f23413a);
        StringBuilder sb = new StringBuilder(valueOf.length() + 21);
        sb.append("SlowMotion: segments=");
        sb.append(valueOf);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f23413a);
    }
}
