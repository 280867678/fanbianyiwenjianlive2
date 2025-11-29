package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C2061C;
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
    public final List<C2243b> f15498a;

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand$b */
    /* loaded from: classes.dex */
    public static final class C2243b {

        /* renamed from: a */
        public final long f15501a;

        /* renamed from: b */
        public final boolean f15502b;

        /* renamed from: c */
        public final boolean f15503c;

        /* renamed from: d */
        public final boolean f15504d;

        /* renamed from: e */
        public final long f15505e;

        /* renamed from: f */
        public final List<C2242a> f15506f;

        /* renamed from: g */
        public final boolean f15507g;

        /* renamed from: h */
        public final long f15508h;

        /* renamed from: i */
        public final int f15509i;

        /* renamed from: j */
        public final int f15510j;

        /* renamed from: k */
        public final int f15511k;

        private C2243b(long j, boolean z, boolean z2, boolean z3, List<C2242a> list, long j2, boolean z4, long j3, int i, int i2, int i3) {
            this.f15501a = j;
            this.f15502b = z;
            this.f15503c = z2;
            this.f15504d = z3;
            this.f15506f = Collections.unmodifiableList(list);
            this.f15505e = j2;
            this.f15507g = z4;
            this.f15508h = j3;
            this.f15509i = i;
            this.f15510j = i2;
            this.f15511k = i3;
        }

        private C2243b(Parcel parcel) {
            this.f15501a = parcel.readLong();
            boolean z = false;
            this.f15502b = parcel.readByte() == 1;
            this.f15503c = parcel.readByte() == 1;
            this.f15504d = parcel.readByte() == 1;
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i = 0; i < readInt; i++) {
                arrayList.add(C2242a.m22462b(parcel));
            }
            this.f15506f = Collections.unmodifiableList(arrayList);
            this.f15505e = parcel.readLong();
            this.f15507g = parcel.readByte() == 1 ? true : z;
            this.f15508h = parcel.readLong();
            this.f15509i = parcel.readInt();
            this.f15510j = parcel.readInt();
            this.f15511k = parcel.readInt();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static C2243b m22456b(ParsableByteArray qVar) {
            boolean z;
            int i;
            int i2;
            int i3;
            long j;
            boolean z2;
            long j2;
            boolean z3;
            long q = qVar.m20173q();
            boolean z4 = (qVar.m20182h() & 128) != 0;
            ArrayList arrayList = new ArrayList();
            if (!z4) {
                int h = qVar.m20182h();
                z3 = (h & 128) != 0;
                boolean z5 = (h & 64) != 0;
                boolean z6 = (h & 32) != 0;
                j2 = z5 ? qVar.m20173q() : C2061C.f13111b;
                if (!z5) {
                    int h2 = qVar.m20182h();
                    ArrayList arrayList2 = new ArrayList(h2);
                    for (int i4 = 0; i4 < h2; i4++) {
                        arrayList2.add(new C2242a(qVar.m20182h(), qVar.m20173q()));
                    }
                    arrayList = arrayList2;
                }
                if (z6) {
                    long h3 = qVar.m20182h();
                    z2 = (128 & h3) != 0;
                    j = ((((h3 & 1) << 32) | qVar.m20173q()) * 1000) / 90;
                } else {
                    z2 = false;
                    j = C2061C.f13111b;
                }
                int i5 = qVar.m20181i();
                int h4 = qVar.m20182h();
                i = qVar.m20182h();
                z = z5;
                i3 = i5;
                i2 = h4;
            } else {
                arrayList = arrayList;
                z3 = false;
                j2 = C2061C.f13111b;
                z2 = false;
                j = C2061C.f13111b;
                i3 = 0;
                i2 = 0;
                i = 0;
                z = false;
            }
            return new C2243b(q, z4, z3, z, arrayList, j2, z2, j, i3, i2, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m22457b(Parcel parcel) {
            parcel.writeLong(this.f15501a);
            parcel.writeByte(this.f15502b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f15503c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f15504d ? (byte) 1 : (byte) 0);
            int size = this.f15506f.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                this.f15506f.get(i).m22461c(parcel);
            }
            parcel.writeLong(this.f15505e);
            parcel.writeByte(this.f15507g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f15508h);
            parcel.writeInt(this.f15509i);
            parcel.writeInt(this.f15510j);
            parcel.writeInt(this.f15511k);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static C2243b m22455c(Parcel parcel) {
            return new C2243b(parcel);
        }
    }

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand$a */
    /* loaded from: classes.dex */
    public static final class C2242a {

        /* renamed from: a */
        public final int f15499a;

        /* renamed from: b */
        public final long f15500b;

        private C2242a(int i, long j) {
            this.f15499a = i;
            this.f15500b = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static C2242a m22462b(Parcel parcel) {
            return new C2242a(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m22461c(Parcel parcel) {
            parcel.writeInt(this.f15499a);
            parcel.writeLong(this.f15500b);
        }
    }

    private SpliceScheduleCommand(List<C2243b> list) {
        this.f15498a = Collections.unmodifiableList(list);
    }

    private SpliceScheduleCommand(Parcel parcel) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(C2243b.m22455c(parcel));
        }
        this.f15498a = Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static SpliceScheduleCommand m22467a(ParsableByteArray qVar) {
        int h = qVar.m20182h();
        ArrayList arrayList = new ArrayList(h);
        for (int i = 0; i < h; i++) {
            arrayList.add(C2243b.m22456b(qVar));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int size = this.f15498a.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.f15498a.get(i2).m22457b(parcel);
        }
    }
}
