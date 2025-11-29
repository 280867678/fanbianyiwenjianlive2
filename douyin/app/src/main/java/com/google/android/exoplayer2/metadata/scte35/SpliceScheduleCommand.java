package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new a();
    public final List<c> o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<SpliceScheduleCommand> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SpliceScheduleCommand[] newArray(int i) {
            return new SpliceScheduleCommand[i];
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f4974a;

        /* renamed from: b  reason: collision with root package name */
        public final long f4975b;

        /* synthetic */ b(int i, long j, a aVar) {
            this(i, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b b(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(Parcel parcel) {
            parcel.writeInt(this.f4974a);
            parcel.writeLong(this.f4975b);
        }

        private b(int i, long j) {
            this.f4974a = i;
            this.f4975b = j;
        }
    }

    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final long f4976a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f4977b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f4978c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f4979d;
        public final long e;
        public final List<b> f;
        public final boolean g;
        public final long h;
        public final int i;
        public final int j;
        public final int k;

        private c(long j, boolean z, boolean z2, boolean z3, List<b> list, long j2, boolean z4, long j3, int i, int i2, int i3) {
            this.f4976a = j;
            this.f4977b = z;
            this.f4978c = z2;
            this.f4979d = z3;
            this.f = Collections.unmodifiableList(list);
            this.e = j2;
            this.g = z4;
            this.h = j3;
            this.i = i;
            this.j = i2;
            this.k = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c b(q qVar) {
            boolean z;
            int i;
            int i2;
            int i3;
            long j;
            boolean z2;
            long j2;
            boolean z3;
            long z4 = qVar.z();
            boolean z5 = (qVar.x() & 128) != 0;
            ArrayList arrayList = new ArrayList();
            if (!z5) {
                int x = qVar.x();
                z3 = (x & 128) != 0;
                boolean z6 = (x & 64) != 0;
                boolean z7 = (x & 32) != 0;
                j2 = z6 ? qVar.z() : C.f4435b;
                if (!z6) {
                    int x2 = qVar.x();
                    ArrayList arrayList2 = new ArrayList(x2);
                    for (int i4 = 0; i4 < x2; i4++) {
                        arrayList2.add(new b(qVar.x(), qVar.z(), null));
                    }
                    arrayList = arrayList2;
                }
                if (z7) {
                    long x3 = qVar.x();
                    z2 = (128 & x3) != 0;
                    j = ((((x3 & 1) << 32) | qVar.z()) * 1000) / 90;
                } else {
                    z2 = false;
                    j = C.f4435b;
                }
                int D = qVar.D();
                int x4 = qVar.x();
                i = qVar.x();
                z = z6;
                i3 = D;
                i2 = x4;
            } else {
                arrayList = arrayList;
                z3 = false;
                j2 = C.f4435b;
                z2 = false;
                j = C.f4435b;
                i3 = 0;
                i2 = 0;
                i = 0;
                z = false;
            }
            return new c(z4, z5, z3, z, arrayList, j2, z2, j, i3, i2, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(Parcel parcel) {
            parcel.writeLong(this.f4976a);
            parcel.writeByte(this.f4977b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f4978c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f4979d ? (byte) 1 : (byte) 0);
            int size = this.f.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                this.f.get(i).c(parcel);
            }
            parcel.writeLong(this.e);
            parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.h);
            parcel.writeInt(this.i);
            parcel.writeInt(this.j);
            parcel.writeInt(this.k);
        }

        private c(Parcel parcel) {
            this.f4976a = parcel.readLong();
            boolean z = false;
            this.f4977b = parcel.readByte() == 1;
            this.f4978c = parcel.readByte() == 1;
            this.f4979d = parcel.readByte() == 1;
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i = 0; i < readInt; i++) {
                arrayList.add(b.b(parcel));
            }
            this.f = Collections.unmodifiableList(arrayList);
            this.e = parcel.readLong();
            this.g = parcel.readByte() == 1 ? true : z;
            this.h = parcel.readLong();
            this.i = parcel.readInt();
            this.j = parcel.readInt();
            this.k = parcel.readInt();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c b(Parcel parcel) {
            return new c(parcel);
        }
    }

    /* synthetic */ SpliceScheduleCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SpliceScheduleCommand a(q qVar) {
        int x = qVar.x();
        ArrayList arrayList = new ArrayList(x);
        for (int i = 0; i < x; i++) {
            arrayList.add(c.b(qVar));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int size = this.o0.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.o0.get(i2).c(parcel);
        }
    }

    private SpliceScheduleCommand(List<c> list) {
        this.o0 = Collections.unmodifiableList(list);
    }

    private SpliceScheduleCommand(Parcel parcel) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(c.b(parcel));
        }
        this.o0 = Collections.unmodifiableList(arrayList);
    }
}
