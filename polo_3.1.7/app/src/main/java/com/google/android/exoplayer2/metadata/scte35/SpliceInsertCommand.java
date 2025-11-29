package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import e.j.a.a.w0.f0;
import e.j.a.a.w0.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new a();

    /* renamed from: b  reason: collision with root package name */
    public final long f2483b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f2484c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f2485d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f2486e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f2487f;

    /* renamed from: g  reason: collision with root package name */
    public final long f2488g;

    /* renamed from: h  reason: collision with root package name */
    public final long f2489h;

    /* renamed from: i  reason: collision with root package name */
    public final List<b> f2490i;
    public final boolean j;
    public final long k;
    public final int l;
    public final int m;
    public final int n;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<SpliceInsertCommand> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SpliceInsertCommand createFromParcel(Parcel parcel) {
            return new SpliceInsertCommand(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SpliceInsertCommand[] newArray(int i2) {
            return new SpliceInsertCommand[i2];
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f2491a;

        /* renamed from: b  reason: collision with root package name */
        public final long f2492b;

        /* renamed from: c  reason: collision with root package name */
        public final long f2493c;

        public /* synthetic */ b(int i2, long j, long j2, a aVar) {
            this(i2, j, j2);
        }

        public static b b(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        public void a(Parcel parcel) {
            parcel.writeInt(this.f2491a);
            parcel.writeLong(this.f2492b);
            parcel.writeLong(this.f2493c);
        }

        public b(int i2, long j, long j2) {
            this.f2491a = i2;
            this.f2492b = j;
            this.f2493c = j2;
        }
    }

    public /* synthetic */ SpliceInsertCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static SpliceInsertCommand a(v vVar, long j, f0 f0Var) {
        boolean z;
        int i2;
        int i3;
        int i4;
        long j2;
        boolean z2;
        List list;
        long j3;
        boolean z3;
        boolean z4;
        long w = vVar.w();
        boolean z5 = (vVar.u() & 128) != 0;
        List emptyList = Collections.emptyList();
        if (!z5) {
            int u = vVar.u();
            z4 = (u & 128) != 0;
            boolean z6 = (u & 64) != 0;
            boolean z7 = (u & 32) != 0;
            boolean z8 = (u & 16) != 0;
            j3 = (!z6 || z8) ? -9223372036854775807L : TimeSignalCommand.a(vVar, j);
            if (!z6) {
                int u2 = vVar.u();
                list = new ArrayList(u2);
                for (int i5 = 0; i5 < u2; i5++) {
                    int u3 = vVar.u();
                    long a2 = !z8 ? TimeSignalCommand.a(vVar, j) : -9223372036854775807L;
                    list.add(new b(u3, a2, f0Var.b(a2), null));
                }
            } else {
                list = emptyList;
            }
            if (z7) {
                long u4 = vVar.u();
                z2 = (128 & u4) != 0;
                j2 = ((((u4 & 1) << 32) | vVar.w()) * 1000) / 90;
            } else {
                j2 = -9223372036854775807L;
                z2 = false;
            }
            int A = vVar.A();
            i3 = vVar.u();
            i2 = vVar.u();
            z = z6;
            i4 = A;
            z3 = z8;
        } else {
            list = emptyList;
            z4 = false;
            z3 = false;
            j3 = -9223372036854775807L;
            z2 = false;
            j2 = -9223372036854775807L;
            i4 = 0;
            i3 = 0;
            i2 = 0;
            z = false;
        }
        return new SpliceInsertCommand(w, z5, z4, z, z3, j3, f0Var.b(j3), list, z2, j2, i4, i3, i2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f2483b);
        parcel.writeByte(this.f2484c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f2485d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f2486e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f2487f ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f2488g);
        parcel.writeLong(this.f2489h);
        int size = this.f2490i.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            this.f2490i.get(i3).a(parcel);
        }
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.k);
        parcel.writeInt(this.l);
        parcel.writeInt(this.m);
        parcel.writeInt(this.n);
    }

    public SpliceInsertCommand(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<b> list, boolean z5, long j4, int i2, int i3, int i4) {
        this.f2483b = j;
        this.f2484c = z;
        this.f2485d = z2;
        this.f2486e = z3;
        this.f2487f = z4;
        this.f2488g = j2;
        this.f2489h = j3;
        this.f2490i = Collections.unmodifiableList(list);
        this.j = z5;
        this.k = j4;
        this.l = i2;
        this.m = i3;
        this.n = i4;
    }

    public SpliceInsertCommand(Parcel parcel) {
        this.f2483b = parcel.readLong();
        boolean z = false;
        this.f2484c = parcel.readByte() == 1;
        this.f2485d = parcel.readByte() == 1;
        this.f2486e = parcel.readByte() == 1;
        this.f2487f = parcel.readByte() == 1;
        this.f2488g = parcel.readLong();
        this.f2489h = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            arrayList.add(b.b(parcel));
        }
        this.f2490i = Collections.unmodifiableList(arrayList);
        this.j = parcel.readByte() == 1 ? true : z;
        this.k = parcel.readLong();
        this.l = parcel.readInt();
        this.m = parcel.readInt();
        this.n = parcel.readInt();
    }
}
