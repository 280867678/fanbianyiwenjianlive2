package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new Parcelable.Creator<SpliceScheduleCommand>() { // from class: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand.1
        /* renamed from: a */
        public SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel);
        }

        /* renamed from: a */
        public SpliceScheduleCommand[] newArray(int i) {
            return new SpliceScheduleCommand[i];
        }
    };

    /* renamed from: a */
    public final List<C2605b> f17524a;

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand$b */
    /* loaded from: classes.dex */
    public static final class C2605b {

        /* renamed from: a */
        public final long f17527a;

        /* renamed from: b */
        public final boolean f17528b;

        /* renamed from: c */
        public final boolean f17529c;

        /* renamed from: d */
        public final boolean f17530d;

        /* renamed from: e */
        public final long f17531e;

        /* renamed from: f */
        public final List<C2604a> f17532f;

        /* renamed from: g */
        public final boolean f17533g;

        /* renamed from: h */
        public final long f17534h;

        /* renamed from: i */
        public final int f17535i;

        /* renamed from: j */
        public final int f17536j;

        /* renamed from: k */
        public final int f17537k;

        private C2605b(long j, boolean z, boolean z2, boolean z3, List<C2604a> list, long j2, boolean z4, long j3, int i, int i2, int i3) {
            this.f17527a = j;
            this.f17528b = z;
            this.f17529c = z2;
            this.f17530d = z3;
            this.f17532f = Collections.unmodifiableList(list);
            this.f17531e = j2;
            this.f17533g = z4;
            this.f17534h = j3;
            this.f17535i = i;
            this.f17536j = i2;
            this.f17537k = i3;
        }

        private C2605b(Parcel parcel) {
            this.f17527a = parcel.readLong();
            boolean z = false;
            this.f17528b = parcel.readByte() == 1;
            this.f17529c = parcel.readByte() == 1;
            this.f17530d = parcel.readByte() == 1;
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i = 0; i < readInt; i++) {
                arrayList.add(C2604a.m25047b(parcel));
            }
            this.f17532f = Collections.unmodifiableList(arrayList);
            this.f17531e = parcel.readLong();
            this.f17533g = parcel.readByte() == 1 ? true : z;
            this.f17534h = parcel.readLong();
            this.f17535i = parcel.readInt();
            this.f17536j = parcel.readInt();
            this.f17537k = parcel.readInt();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static C2605b m25041b(ParsableByteArray qVar) {
            boolean z;
            int i;
            int i2;
            int i3;
            long j;
            boolean z2;
            long j2;
            boolean z3;
            long q = qVar.m22758q();
            boolean z4 = (qVar.m22767h() & 128) != 0;
            ArrayList arrayList = new ArrayList();
            if (!z4) {
                int h = qVar.m22767h();
                z3 = (h & 128) != 0;
                boolean z5 = (h & 64) != 0;
                boolean z6 = (h & 32) != 0;
                j2 = z5 ? qVar.m22758q() : C2423C.f15137b;
                if (!z5) {
                    int h2 = qVar.m22767h();
                    ArrayList arrayList2 = new ArrayList(h2);
                    for (int i4 = 0; i4 < h2; i4++) {
                        arrayList2.add(new C2604a(qVar.m22767h(), qVar.m22758q()));
                    }
                    arrayList = arrayList2;
                }
                if (z6) {
                    long h3 = qVar.m22767h();
                    z2 = (128 & h3) != 0;
                    j = ((((h3 & 1) << 32) | qVar.m22758q()) * 1000) / 90;
                } else {
                    z2 = false;
                    j = C2423C.f15137b;
                }
                int i5 = qVar.m22766i();
                int h4 = qVar.m22767h();
                i = qVar.m22767h();
                z = z5;
                i3 = i5;
                i2 = h4;
            } else {
                arrayList = arrayList;
                z3 = false;
                j2 = C2423C.f15137b;
                z2 = false;
                j = C2423C.f15137b;
                i3 = 0;
                i2 = 0;
                i = 0;
                z = false;
            }
            return new C2605b(q, z4, z3, z, arrayList, j2, z2, j, i3, i2, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m25042b(Parcel parcel) {
            parcel.writeLong(this.f17527a);
            parcel.writeByte(this.f17528b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f17529c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f17530d ? (byte) 1 : (byte) 0);
            int size = this.f17532f.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                this.f17532f.get(i).m25046c(parcel);
            }
            parcel.writeLong(this.f17531e);
            parcel.writeByte(this.f17533g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f17534h);
            parcel.writeInt(this.f17535i);
            parcel.writeInt(this.f17536j);
            parcel.writeInt(this.f17537k);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static C2605b m25040c(Parcel parcel) {
            return new C2605b(parcel);
        }
    }

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand$a */
    /* loaded from: classes.dex */
    public static final class C2604a {

        /* renamed from: a */
        public final int f17525a;

        /* renamed from: b */
        public final long f17526b;

        private C2604a(int i, long j) {
            this.f17525a = i;
            this.f17526b = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static C2604a m25047b(Parcel parcel) {
            return new C2604a(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m25046c(Parcel parcel) {
            parcel.writeInt(this.f17525a);
            parcel.writeLong(this.f17526b);
        }
    }

    private SpliceScheduleCommand(List<C2605b> list) {
        this.f17524a = Collections.unmodifiableList(list);
    }

    private SpliceScheduleCommand(Parcel parcel) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(C2605b.m25040c(parcel));
        }
        this.f17524a = Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static SpliceScheduleCommand m25052a(ParsableByteArray qVar) {
        int h = qVar.m22767h();
        ArrayList arrayList = new ArrayList(h);
        for (int i = 0; i < h; i++) {
            arrayList.add(C2605b.m25041b(qVar));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int size = this.f17524a.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.f17524a.get(i2).m25042b(parcel);
        }
    }
}
