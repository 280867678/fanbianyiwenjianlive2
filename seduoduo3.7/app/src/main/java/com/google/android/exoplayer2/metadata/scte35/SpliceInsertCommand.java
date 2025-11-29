package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new Parcelable.Creator<SpliceInsertCommand>() { // from class: com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SpliceInsertCommand createFromParcel(Parcel parcel) {
            return new SpliceInsertCommand(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SpliceInsertCommand[] newArray(int i) {
            return new SpliceInsertCommand[i];
        }
    };

    /* renamed from: a */
    public final long f16309a;

    /* renamed from: b */
    public final boolean f16310b;

    /* renamed from: c */
    public final boolean f16311c;

    /* renamed from: d */
    public final boolean f16312d;

    /* renamed from: e */
    public final boolean f16313e;

    /* renamed from: f */
    public final long f16314f;

    /* renamed from: g */
    public final long f16315g;

    /* renamed from: h */
    public final List<ComponentSplice> f16316h;

    /* renamed from: i */
    public final boolean f16317i;

    /* renamed from: j */
    public final long f16318j;

    /* renamed from: k */
    public final int f16319k;

    /* renamed from: l */
    public final int f16320l;

    /* renamed from: m */
    public final int f16321m;

    /* loaded from: classes.dex */
    public static final class ComponentSplice {

        /* renamed from: a */
        public final int f16322a;

        /* renamed from: b */
        public final long f16323b;

        /* renamed from: c */
        public final long f16324c;

        /* renamed from: a */
        public static ComponentSplice m28452a(Parcel parcel) {
            return new ComponentSplice(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        /* renamed from: b */
        public void m28451b(Parcel parcel) {
            parcel.writeInt(this.f16322a);
            parcel.writeLong(this.f16323b);
            parcel.writeLong(this.f16324c);
        }

        public ComponentSplice(int i, long j, long j2) {
            this.f16322a = i;
            this.f16323b = j;
            this.f16324c = j2;
        }
    }

    /* renamed from: a */
    public static SpliceInsertCommand m28453a(ParsableByteArray parsableByteArray, long j, TimestampAdjuster timestampAdjuster) {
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
        long y = parsableByteArray.m25479y();
        boolean z6 = (parsableByteArray.m25481w() & 128) != 0;
        List emptyList = Collections.emptyList();
        if (!z6) {
            int w = parsableByteArray.m25481w();
            boolean z7 = (w & 128) != 0;
            boolean z8 = (w & 64) != 0;
            boolean z9 = (w & 32) != 0;
            boolean z10 = (w & 16) != 0;
            long a = (!z8 || z10) ? -9223372036854775807L : TimeSignalCommand.m28439a(parsableByteArray, j);
            if (!z8) {
                int w2 = parsableByteArray.m25481w();
                list2 = new ArrayList(w2);
                for (int i4 = 0; i4 < w2; i4++) {
                    int w3 = parsableByteArray.m25481w();
                    long a2 = !z10 ? TimeSignalCommand.m28439a(parsableByteArray, j) : -9223372036854775807L;
                    list2.add(new ComponentSplice(w3, a2, timestampAdjuster.m25379b(a2)));
                }
            } else {
                list2 = emptyList;
            }
            if (z9) {
                long w4 = parsableByteArray.m25481w();
                z5 = (128 & w4) != 0;
                j4 = ((((w4 & 1) << 32) | parsableByteArray.m25479y()) * 1000) / 90;
            } else {
                j4 = -9223372036854775807L;
                z5 = false;
            }
            int C = parsableByteArray.m25518C();
            i2 = parsableByteArray.m25481w();
            i = parsableByteArray.m25481w();
            z4 = z7;
            z = z8;
            list = list2;
            z2 = z5;
            i3 = C;
            j2 = j4;
            z3 = z10;
            j3 = a;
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
        return new SpliceInsertCommand(y, z6, z4, z, z3, j3, timestampAdjuster.m25379b(j3), list, z2, j2, i3, i2, i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f16309a);
        parcel.writeByte(this.f16310b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f16311c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f16312d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f16313e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f16314f);
        parcel.writeLong(this.f16315g);
        int size = this.f16316h.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.f16316h.get(i2).m28451b(parcel);
        }
        parcel.writeByte(this.f16317i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f16318j);
        parcel.writeInt(this.f16319k);
        parcel.writeInt(this.f16320l);
        parcel.writeInt(this.f16321m);
    }

    public SpliceInsertCommand(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<ComponentSplice> list, boolean z5, long j4, int i, int i2, int i3) {
        this.f16309a = j;
        this.f16310b = z;
        this.f16311c = z2;
        this.f16312d = z3;
        this.f16313e = z4;
        this.f16314f = j2;
        this.f16315g = j3;
        this.f16316h = Collections.unmodifiableList(list);
        this.f16317i = z5;
        this.f16318j = j4;
        this.f16319k = i;
        this.f16320l = i2;
        this.f16321m = i3;
    }

    public SpliceInsertCommand(Parcel parcel) {
        this.f16309a = parcel.readLong();
        boolean z = false;
        this.f16310b = parcel.readByte() == 1;
        this.f16311c = parcel.readByte() == 1;
        this.f16312d = parcel.readByte() == 1;
        this.f16313e = parcel.readByte() == 1;
        this.f16314f = parcel.readLong();
        this.f16315g = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(ComponentSplice.m28452a(parcel));
        }
        this.f16316h = Collections.unmodifiableList(arrayList);
        this.f16317i = parcel.readByte() == 1 ? true : z;
        this.f16318j = parcel.readLong();
        this.f16319k = parcel.readInt();
        this.f16320l = parcel.readInt();
        this.f16321m = parcel.readInt();
    }
}
