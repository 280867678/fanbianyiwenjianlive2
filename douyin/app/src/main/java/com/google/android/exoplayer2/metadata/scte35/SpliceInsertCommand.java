package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.util.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new a();
    public final int A0;
    public final long o0;
    public final boolean p0;
    public final boolean q0;
    public final boolean r0;
    public final boolean s0;
    public final long t0;
    public final long u0;
    public final List<b> v0;
    public final boolean w0;
    public final long x0;
    public final int y0;
    public final int z0;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<SpliceInsertCommand> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SpliceInsertCommand createFromParcel(Parcel parcel) {
            return new SpliceInsertCommand(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SpliceInsertCommand[] newArray(int i) {
            return new SpliceInsertCommand[i];
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f4971a;

        /* renamed from: b  reason: collision with root package name */
        public final long f4972b;

        /* renamed from: c  reason: collision with root package name */
        public final long f4973c;

        /* synthetic */ b(int i, long j, long j2, a aVar) {
            this(i, j, j2);
        }

        public static b b(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        public void a(Parcel parcel) {
            parcel.writeInt(this.f4971a);
            parcel.writeLong(this.f4972b);
            parcel.writeLong(this.f4973c);
        }

        private b(int i, long j, long j2) {
            this.f4971a = i;
            this.f4972b = j;
            this.f4973c = j2;
        }
    }

    /* synthetic */ SpliceInsertCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SpliceInsertCommand a(q qVar, long j, y yVar) {
        boolean z;
        int i;
        int i2;
        int i3;
        long j2;
        boolean z2;
        List list;
        long j3;
        boolean z3;
        boolean z4;
        long z5 = qVar.z();
        boolean z6 = (qVar.x() & 128) != 0;
        List emptyList = Collections.emptyList();
        if (!z6) {
            int x = qVar.x();
            z4 = (x & 128) != 0;
            boolean z7 = (x & 64) != 0;
            boolean z8 = (x & 32) != 0;
            boolean z9 = (x & 16) != 0;
            j3 = (!z7 || z9) ? C.f4435b : TimeSignalCommand.a(qVar, j);
            if (!z7) {
                int x2 = qVar.x();
                list = new ArrayList(x2);
                for (int i4 = 0; i4 < x2; i4++) {
                    int x3 = qVar.x();
                    long a2 = !z9 ? TimeSignalCommand.a(qVar, j) : C.f4435b;
                    list.add(new b(x3, a2, yVar.b(a2), null));
                }
            } else {
                list = emptyList;
            }
            if (z8) {
                long x4 = qVar.x();
                z2 = (128 & x4) != 0;
                j2 = ((((x4 & 1) << 32) | qVar.z()) * 1000) / 90;
            } else {
                j2 = C.f4435b;
                z2 = false;
            }
            int D = qVar.D();
            i2 = qVar.x();
            i = qVar.x();
            z = z7;
            i3 = D;
            z3 = z9;
        } else {
            list = emptyList;
            z4 = false;
            z3 = false;
            j3 = C.f4435b;
            z2 = false;
            j2 = C.f4435b;
            i3 = 0;
            i2 = 0;
            i = 0;
            z = false;
        }
        return new SpliceInsertCommand(z5, z6, z4, z, z3, j3, yVar.b(j3), list, z2, j2, i3, i2, i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.o0);
        parcel.writeByte(this.p0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.q0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.r0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.s0 ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.t0);
        parcel.writeLong(this.u0);
        int size = this.v0.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.v0.get(i2).a(parcel);
        }
        parcel.writeByte(this.w0 ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.x0);
        parcel.writeInt(this.y0);
        parcel.writeInt(this.z0);
        parcel.writeInt(this.A0);
    }

    private SpliceInsertCommand(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<b> list, boolean z5, long j4, int i, int i2, int i3) {
        this.o0 = j;
        this.p0 = z;
        this.q0 = z2;
        this.r0 = z3;
        this.s0 = z4;
        this.t0 = j2;
        this.u0 = j3;
        this.v0 = Collections.unmodifiableList(list);
        this.w0 = z5;
        this.x0 = j4;
        this.y0 = i;
        this.z0 = i2;
        this.A0 = i3;
    }

    private SpliceInsertCommand(Parcel parcel) {
        this.o0 = parcel.readLong();
        boolean z = false;
        this.p0 = parcel.readByte() == 1;
        this.q0 = parcel.readByte() == 1;
        this.r0 = parcel.readByte() == 1;
        this.s0 = parcel.readByte() == 1;
        this.t0 = parcel.readLong();
        this.u0 = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(b.b(parcel));
        }
        this.v0 = Collections.unmodifiableList(arrayList);
        this.w0 = parcel.readByte() == 1 ? true : z;
        this.x0 = parcel.readLong();
        this.y0 = parcel.readInt();
        this.z0 = parcel.readInt();
        this.A0 = parcel.readInt();
    }
}
