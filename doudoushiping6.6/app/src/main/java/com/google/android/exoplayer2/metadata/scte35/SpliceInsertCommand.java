package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.util.C6809aa;
import com.google.android.exoplayer2.util.C6836r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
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
    public final long f19635a;

    /* renamed from: b */
    public final boolean f19636b;

    /* renamed from: c */
    public final boolean f19637c;

    /* renamed from: d */
    public final boolean f19638d;

    /* renamed from: e */
    public final boolean f19639e;

    /* renamed from: f */
    public final long f19640f;

    /* renamed from: g */
    public final long f19641g;

    /* renamed from: h */
    public final List<C6293a> f19642h;

    /* renamed from: i */
    public final boolean f19643i;

    /* renamed from: j */
    public final long f19644j;

    /* renamed from: k */
    public final int f19645k;

    /* renamed from: l */
    public final int f19646l;

    /* renamed from: m */
    public final int f19647m;

    private SpliceInsertCommand(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<C6293a> list, boolean z5, long j4, int i, int i2, int i3) {
        this.f19635a = j;
        this.f19636b = z;
        this.f19637c = z2;
        this.f19638d = z3;
        this.f19639e = z4;
        this.f19640f = j2;
        this.f19641g = j3;
        this.f19642h = Collections.unmodifiableList(list);
        this.f19643i = z5;
        this.f19644j = j4;
        this.f19645k = i;
        this.f19646l = i2;
        this.f19647m = i3;
    }

    private SpliceInsertCommand(Parcel parcel) {
        this.f19635a = parcel.readLong();
        boolean z = false;
        this.f19636b = parcel.readByte() == 1;
        this.f19637c = parcel.readByte() == 1;
        this.f19638d = parcel.readByte() == 1;
        this.f19639e = parcel.readByte() == 1;
        this.f19640f = parcel.readLong();
        this.f19641g = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(C6293a.m49871b(parcel));
        }
        this.f19642h = Collections.unmodifiableList(arrayList);
        this.f19643i = parcel.readByte() == 1 ? true : z;
        this.f19644j = parcel.readLong();
        this.f19645k = parcel.readInt();
        this.f19646l = parcel.readInt();
        this.f19647m = parcel.readInt();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static SpliceInsertCommand m49875a(C6836r rVar, long j, C6809aa aaVar) {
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
        List list2;
        boolean z5;
        long j4;
        long q = rVar.m47579q();
        boolean z6 = (rVar.m47588h() & 128) != 0;
        List emptyList = Collections.emptyList();
        if (!z6) {
            int h = rVar.m47588h();
            boolean z7 = (h & 128) != 0;
            boolean z8 = (h & 64) != 0;
            boolean z9 = (h & 32) != 0;
            boolean z10 = (h & 16) != 0;
            long a = (!z8 || z10) ? C6011c.f17743b : TimeSignalCommand.m49855a(rVar, j);
            if (!z8) {
                int h2 = rVar.m47588h();
                list2 = new ArrayList(h2);
                for (int i4 = 0; i4 < h2; i4++) {
                    int h3 = rVar.m47588h();
                    long a2 = !z10 ? TimeSignalCommand.m49855a(rVar, j) : C6011c.f17743b;
                    list2.add(new C6293a(h3, a2, aaVar.m47817b(a2)));
                }
            } else {
                list2 = emptyList;
            }
            if (z9) {
                long h4 = rVar.m47588h();
                z5 = (128 & h4) != 0;
                j4 = ((((h4 & 1) << 32) | rVar.m47579q()) * 1000) / 90;
            } else {
                j4 = C6011c.f17743b;
                z5 = false;
            }
            int i5 = rVar.m47587i();
            i2 = rVar.m47588h();
            i = rVar.m47588h();
            z4 = z7;
            z = z8;
            list = list2;
            z2 = z5;
            i3 = i5;
            j2 = j4;
            z3 = z10;
            j3 = a;
        } else {
            list = emptyList;
            z4 = false;
            z3 = false;
            j3 = C6011c.f17743b;
            z2 = false;
            j2 = C6011c.f17743b;
            i3 = 0;
            i2 = 0;
            i = 0;
            z = false;
        }
        return new SpliceInsertCommand(q, z6, z4, z, z3, j3, aaVar.m47817b(j3), list, z2, j2, i3, i2, i);
    }

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$a */
    /* loaded from: classes4.dex */
    public static final class C6293a {

        /* renamed from: a */
        public final int f19648a;

        /* renamed from: b */
        public final long f19649b;

        /* renamed from: c */
        public final long f19650c;

        private C6293a(int i, long j, long j2) {
            this.f19648a = i;
            this.f19649b = j;
            this.f19650c = j2;
        }

        /* renamed from: a */
        public void m49872a(Parcel parcel) {
            parcel.writeInt(this.f19648a);
            parcel.writeLong(this.f19649b);
            parcel.writeLong(this.f19650c);
        }

        /* renamed from: b */
        public static C6293a m49871b(Parcel parcel) {
            return new C6293a(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f19635a);
        parcel.writeByte(this.f19636b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f19637c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f19638d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f19639e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f19640f);
        parcel.writeLong(this.f19641g);
        int size = this.f19642h.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.f19642h.get(i2).m49872a(parcel);
        }
        parcel.writeByte(this.f19643i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f19644j);
        parcel.writeInt(this.f19645k);
        parcel.writeInt(this.f19646l);
        parcel.writeInt(this.f19647m);
    }
}
