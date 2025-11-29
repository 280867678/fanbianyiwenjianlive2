package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* loaded from: classes.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new C1465a();

    /* renamed from: b */
    public final long f3470b;

    /* renamed from: c */
    public final boolean f3471c;

    /* renamed from: d */
    public final boolean f3472d;

    /* renamed from: e */
    public final boolean f3473e;

    /* renamed from: f */
    public final boolean f3474f;

    /* renamed from: g */
    public final long f3475g;

    /* renamed from: h */
    public final long f3476h;

    /* renamed from: i */
    public final List<C1466b> f3477i;

    /* renamed from: j */
    public final boolean f3478j;

    /* renamed from: k */
    public final long f3479k;

    /* renamed from: l */
    public final int f3480l;

    /* renamed from: m */
    public final int f3481m;

    /* renamed from: n */
    public final int f3482n;

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$a */
    /* loaded from: classes.dex */
    public static class C1465a implements Parcelable.Creator<SpliceInsertCommand> {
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

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$b */
    /* loaded from: classes.dex */
    public static final class C1466b {

        /* renamed from: a */
        public final int f3483a;

        /* renamed from: b */
        public final long f3484b;

        /* renamed from: c */
        public final long f3485c;

        public /* synthetic */ C1466b(int i, long j, long j2, C1465a aVar) {
            this(i, j, j2);
        }

        /* renamed from: b */
        public static C1466b m19117b(Parcel parcel) {
            return new C1466b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        /* renamed from: a */
        public void m19118a(Parcel parcel) {
            parcel.writeInt(this.f3483a);
            parcel.writeLong(this.f3484b);
            parcel.writeLong(this.f3485c);
        }

        public C1466b(int i, long j, long j2) {
            this.f3483a = i;
            this.f3484b = j;
            this.f3485c = j2;
        }
    }

    public /* synthetic */ SpliceInsertCommand(Parcel parcel, C1465a aVar) {
        this(parcel);
    }

    /* renamed from: a */
    public static SpliceInsertCommand m19119a(ParsableByteArray vVar, long j, TimestampAdjuster f0Var) {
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
        long w = vVar.m6096w();
        boolean z5 = (vVar.m6098u() & 128) != 0;
        List emptyList = Collections.emptyList();
        if (!z5) {
            int u = vVar.m6098u();
            z4 = (u & 128) != 0;
            boolean z6 = (u & 64) != 0;
            boolean z7 = (u & 32) != 0;
            boolean z8 = (u & 16) != 0;
            j3 = (!z6 || z8) ? -9223372036854775807L : TimeSignalCommand.m19105a(vVar, j);
            if (!z6) {
                int u2 = vVar.m6098u();
                list = new ArrayList(u2);
                for (int i4 = 0; i4 < u2; i4++) {
                    int u3 = vVar.m6098u();
                    long a = !z8 ? TimeSignalCommand.m19105a(vVar, j) : -9223372036854775807L;
                    list.add(new C1466b(u3, a, f0Var.m6322b(a), null));
                }
            } else {
                list = emptyList;
            }
            if (z7) {
                long u4 = vVar.m6098u();
                z2 = (128 & u4) != 0;
                j2 = ((((u4 & 1) << 32) | vVar.m6096w()) * 1000) / 90;
            } else {
                j2 = -9223372036854775807L;
                z2 = false;
            }
            int A = vVar.m6132A();
            i2 = vVar.m6098u();
            i = vVar.m6098u();
            z = z6;
            i3 = A;
            z3 = z8;
        } else {
            list = emptyList;
            z4 = false;
            z3 = false;
            j3 = -9223372036854775807L;
            z2 = false;
            j2 = -9223372036854775807L;
            i3 = 0;
            i2 = 0;
            i = 0;
            z = false;
        }
        return new SpliceInsertCommand(w, z5, z4, z, z3, j3, f0Var.m6322b(j3), list, z2, j2, i3, i2, i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f3470b);
        parcel.writeByte(this.f3471c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3472d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3473e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3474f ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f3475g);
        parcel.writeLong(this.f3476h);
        int size = this.f3477i.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.f3477i.get(i2).m19118a(parcel);
        }
        parcel.writeByte(this.f3478j ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f3479k);
        parcel.writeInt(this.f3480l);
        parcel.writeInt(this.f3481m);
        parcel.writeInt(this.f3482n);
    }

    public SpliceInsertCommand(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<C1466b> list, boolean z5, long j4, int i, int i2, int i3) {
        this.f3470b = j;
        this.f3471c = z;
        this.f3472d = z2;
        this.f3473e = z3;
        this.f3474f = z4;
        this.f3475g = j2;
        this.f3476h = j3;
        this.f3477i = Collections.unmodifiableList(list);
        this.f3478j = z5;
        this.f3479k = j4;
        this.f3480l = i;
        this.f3481m = i2;
        this.f3482n = i3;
    }

    public SpliceInsertCommand(Parcel parcel) {
        this.f3470b = parcel.readLong();
        boolean z = false;
        this.f3471c = parcel.readByte() == 1;
        this.f3472d = parcel.readByte() == 1;
        this.f3473e = parcel.readByte() == 1;
        this.f3474f = parcel.readByte() == 1;
        this.f3475g = parcel.readLong();
        this.f3476h = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(C1466b.m19117b(parcel));
        }
        this.f3477i = Collections.unmodifiableList(arrayList);
        this.f3478j = parcel.readByte() == 1 ? true : z;
        this.f3479k = parcel.readLong();
        this.f3480l = parcel.readInt();
        this.f3481m = parcel.readInt();
        this.f3482n = parcel.readInt();
    }
}
