package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C2061C;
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
    public final long f15482a;

    /* renamed from: b */
    public final boolean f15483b;

    /* renamed from: c */
    public final boolean f15484c;

    /* renamed from: d */
    public final boolean f15485d;

    /* renamed from: e */
    public final boolean f15486e;

    /* renamed from: f */
    public final long f15487f;

    /* renamed from: g */
    public final long f15488g;

    /* renamed from: h */
    public final List<C2239a> f15489h;

    /* renamed from: i */
    public final boolean f15490i;

    /* renamed from: j */
    public final long f15491j;

    /* renamed from: k */
    public final int f15492k;

    /* renamed from: l */
    public final int f15493l;

    /* renamed from: m */
    public final int f15494m;

    private SpliceInsertCommand(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<C2239a> list, boolean z5, long j4, int i, int i2, int i3) {
        this.f15482a = j;
        this.f15483b = z;
        this.f15484c = z2;
        this.f15485d = z3;
        this.f15486e = z4;
        this.f15487f = j2;
        this.f15488g = j3;
        this.f15489h = Collections.unmodifiableList(list);
        this.f15490i = z5;
        this.f15491j = j4;
        this.f15492k = i;
        this.f15493l = i2;
        this.f15494m = i3;
    }

    private SpliceInsertCommand(Parcel parcel) {
        this.f15482a = parcel.readLong();
        boolean z = false;
        this.f15483b = parcel.readByte() == 1;
        this.f15484c = parcel.readByte() == 1;
        this.f15485d = parcel.readByte() == 1;
        this.f15486e = parcel.readByte() == 1;
        this.f15487f = parcel.readLong();
        this.f15488g = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(C2239a.m22470b(parcel));
        }
        this.f15489h = Collections.unmodifiableList(arrayList);
        this.f15490i = parcel.readByte() == 1 ? true : z;
        this.f15491j = parcel.readLong();
        this.f15492k = parcel.readInt();
        this.f15493l = parcel.readInt();
        this.f15494m = parcel.readInt();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static SpliceInsertCommand m22474a(ParsableByteArray qVar, long j, TimestampAdjuster yVar) {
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
        long q = qVar.m20173q();
        boolean z5 = (qVar.m20182h() & 128) != 0;
        List emptyList = Collections.emptyList();
        if (!z5) {
            int h = qVar.m20182h();
            z4 = (h & 128) != 0;
            boolean z6 = (h & 64) != 0;
            boolean z7 = (h & 32) != 0;
            boolean z8 = (h & 16) != 0;
            j3 = (!z6 || z8) ? C2061C.f13111b : TimeSignalCommand.m22454a(qVar, j);
            if (!z6) {
                int h2 = qVar.m20182h();
                list = new ArrayList(h2);
                for (int i4 = 0; i4 < h2; i4++) {
                    int h3 = qVar.m20182h();
                    long a = !z8 ? TimeSignalCommand.m22454a(qVar, j) : C2061C.f13111b;
                    list.add(new C2239a(h3, a, yVar.m20119b(a)));
                }
            } else {
                list = emptyList;
            }
            if (z7) {
                long h4 = qVar.m20182h();
                z2 = (128 & h4) != 0;
                j2 = ((((h4 & 1) << 32) | qVar.m20173q()) * 1000) / 90;
            } else {
                j2 = C2061C.f13111b;
                z2 = false;
            }
            int i5 = qVar.m20181i();
            i2 = qVar.m20182h();
            i = qVar.m20182h();
            z = z6;
            i3 = i5;
            z3 = z8;
        } else {
            list = emptyList;
            z4 = false;
            z3 = false;
            j3 = C2061C.f13111b;
            z2 = false;
            j2 = C2061C.f13111b;
            i3 = 0;
            i2 = 0;
            i = 0;
            z = false;
        }
        return new SpliceInsertCommand(q, z5, z4, z, z3, j3, yVar.m20119b(j3), list, z2, j2, i3, i2, i);
    }

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$a */
    /* loaded from: classes.dex */
    public static final class C2239a {

        /* renamed from: a */
        public final int f15495a;

        /* renamed from: b */
        public final long f15496b;

        /* renamed from: c */
        public final long f15497c;

        private C2239a(int i, long j, long j2) {
            this.f15495a = i;
            this.f15496b = j;
            this.f15497c = j2;
        }

        /* renamed from: a */
        public void m22471a(Parcel parcel) {
            parcel.writeInt(this.f15495a);
            parcel.writeLong(this.f15496b);
            parcel.writeLong(this.f15497c);
        }

        /* renamed from: b */
        public static C2239a m22470b(Parcel parcel) {
            return new C2239a(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f15482a);
        parcel.writeByte(this.f15483b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f15484c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f15485d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f15486e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f15487f);
        parcel.writeLong(this.f15488g);
        int size = this.f15489h.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.f15489h.get(i2).m22471a(parcel);
        }
        parcel.writeByte(this.f15490i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f15491j);
        parcel.writeInt(this.f15492k);
        parcel.writeInt(this.f15493l);
        parcel.writeInt(this.f15494m);
    }
}
