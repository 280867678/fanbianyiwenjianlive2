package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new Parcelable.Creator<SpliceInsertCommand>() { // from class: com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand.1
        /* renamed from: a */
        public SpliceInsertCommand createFromParcel(Parcel parcel) {
            return new SpliceInsertCommand(parcel);
        }

        /* renamed from: a */
        public SpliceInsertCommand[] newArray(int i) {
            return new SpliceInsertCommand[i];
        }
    };

    /* renamed from: a */
    public final long f17508a;

    /* renamed from: b */
    public final boolean f17509b;

    /* renamed from: c */
    public final boolean f17510c;

    /* renamed from: d */
    public final boolean f17511d;

    /* renamed from: e */
    public final boolean f17512e;

    /* renamed from: f */
    public final long f17513f;

    /* renamed from: g */
    public final long f17514g;

    /* renamed from: h */
    public final List<C2601a> f17515h;

    /* renamed from: i */
    public final boolean f17516i;

    /* renamed from: j */
    public final long f17517j;

    /* renamed from: k */
    public final int f17518k;

    /* renamed from: l */
    public final int f17519l;

    /* renamed from: m */
    public final int f17520m;

    private SpliceInsertCommand(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<C2601a> list, boolean z5, long j4, int i, int i2, int i3) {
        this.f17508a = j;
        this.f17509b = z;
        this.f17510c = z2;
        this.f17511d = z3;
        this.f17512e = z4;
        this.f17513f = j2;
        this.f17514g = j3;
        this.f17515h = Collections.unmodifiableList(list);
        this.f17516i = z5;
        this.f17517j = j4;
        this.f17518k = i;
        this.f17519l = i2;
        this.f17520m = i3;
    }

    private SpliceInsertCommand(Parcel parcel) {
        this.f17508a = parcel.readLong();
        boolean z = false;
        this.f17509b = parcel.readByte() == 1;
        this.f17510c = parcel.readByte() == 1;
        this.f17511d = parcel.readByte() == 1;
        this.f17512e = parcel.readByte() == 1;
        this.f17513f = parcel.readLong();
        this.f17514g = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(C2601a.m25055b(parcel));
        }
        this.f17515h = Collections.unmodifiableList(arrayList);
        this.f17516i = parcel.readByte() == 1 ? true : z;
        this.f17517j = parcel.readLong();
        this.f17518k = parcel.readInt();
        this.f17519l = parcel.readInt();
        this.f17520m = parcel.readInt();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static SpliceInsertCommand m25059a(ParsableByteArray qVar, long j, TimestampAdjuster yVar) {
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
        long q = qVar.m22758q();
        boolean z5 = (qVar.m22767h() & 128) != 0;
        List emptyList = Collections.emptyList();
        if (!z5) {
            int h = qVar.m22767h();
            z4 = (h & 128) != 0;
            boolean z6 = (h & 64) != 0;
            boolean z7 = (h & 32) != 0;
            boolean z8 = (h & 16) != 0;
            j3 = (!z6 || z8) ? C2423C.f15137b : TimeSignalCommand.m25039a(qVar, j);
            if (!z6) {
                int h2 = qVar.m22767h();
                list = new ArrayList(h2);
                for (int i4 = 0; i4 < h2; i4++) {
                    int h3 = qVar.m22767h();
                    long a = !z8 ? TimeSignalCommand.m25039a(qVar, j) : C2423C.f15137b;
                    list.add(new C2601a(h3, a, yVar.m22704b(a)));
                }
            } else {
                list = emptyList;
            }
            if (z7) {
                long h4 = qVar.m22767h();
                z2 = (128 & h4) != 0;
                j2 = ((((h4 & 1) << 32) | qVar.m22758q()) * 1000) / 90;
            } else {
                j2 = C2423C.f15137b;
                z2 = false;
            }
            int i5 = qVar.m22766i();
            i2 = qVar.m22767h();
            i = qVar.m22767h();
            z = z6;
            i3 = i5;
            z3 = z8;
        } else {
            list = emptyList;
            z4 = false;
            z3 = false;
            j3 = C2423C.f15137b;
            z2 = false;
            j2 = C2423C.f15137b;
            i3 = 0;
            i2 = 0;
            i = 0;
            z = false;
        }
        return new SpliceInsertCommand(q, z5, z4, z, z3, j3, yVar.m22704b(j3), list, z2, j2, i3, i2, i);
    }

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$a */
    /* loaded from: classes.dex */
    public static final class C2601a {

        /* renamed from: a */
        public final int f17521a;

        /* renamed from: b */
        public final long f17522b;

        /* renamed from: c */
        public final long f17523c;

        private C2601a(int i, long j, long j2) {
            this.f17521a = i;
            this.f17522b = j;
            this.f17523c = j2;
        }

        /* renamed from: a */
        public void m25056a(Parcel parcel) {
            parcel.writeInt(this.f17521a);
            parcel.writeLong(this.f17522b);
            parcel.writeLong(this.f17523c);
        }

        /* renamed from: b */
        public static C2601a m25055b(Parcel parcel) {
            return new C2601a(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f17508a);
        parcel.writeByte(this.f17509b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f17510c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f17511d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f17512e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f17513f);
        parcel.writeLong(this.f17514g);
        int size = this.f17515h.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.f17515h.get(i2).m25056a(parcel);
        }
        parcel.writeByte(this.f17516i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f17517j);
        parcel.writeInt(this.f17518k);
        parcel.writeInt(this.f17519l);
        parcel.writeInt(this.f17520m);
    }
}
