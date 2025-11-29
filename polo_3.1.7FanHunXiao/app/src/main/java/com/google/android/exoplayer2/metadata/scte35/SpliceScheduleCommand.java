package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* loaded from: classes.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new C1468a();

    /* renamed from: b */
    public final List<C1470c> f3486b;

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand$a */
    /* loaded from: classes.dex */
    public static class C1468a implements Parcelable.Creator<SpliceScheduleCommand> {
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

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand$b */
    /* loaded from: classes.dex */
    public static final class C1469b {

        /* renamed from: a */
        public final int f3487a;

        /* renamed from: b */
        public final long f3488b;

        public /* synthetic */ C1469b(int i, long j, C1468a aVar) {
            this(i, j);
        }

        /* renamed from: c */
        public static C1469b m19112c(Parcel parcel) {
            return new C1469b(parcel.readInt(), parcel.readLong());
        }

        public C1469b(int i, long j) {
            this.f3487a = i;
            this.f3488b = j;
        }

        /* renamed from: a */
        public final void m19115a(Parcel parcel) {
            parcel.writeInt(this.f3487a);
            parcel.writeLong(this.f3488b);
        }
    }

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand$c */
    /* loaded from: classes.dex */
    public static final class C1470c {

        /* renamed from: a */
        public final long f3489a;

        /* renamed from: b */
        public final boolean f3490b;

        /* renamed from: c */
        public final boolean f3491c;

        /* renamed from: d */
        public final boolean f3492d;

        /* renamed from: e */
        public final long f3493e;

        /* renamed from: f */
        public final List<C1469b> f3494f;

        /* renamed from: g */
        public final boolean f3495g;

        /* renamed from: h */
        public final long f3496h;

        /* renamed from: i */
        public final int f3497i;

        /* renamed from: j */
        public final int f3498j;

        /* renamed from: k */
        public final int f3499k;

        public C1470c(long j, boolean z, boolean z2, boolean z3, List<C1469b> list, long j2, boolean z4, long j3, int i, int i2, int i3) {
            this.f3489a = j;
            this.f3490b = z;
            this.f3491c = z2;
            this.f3492d = z3;
            this.f3494f = Collections.unmodifiableList(list);
            this.f3493e = j2;
            this.f3495g = z4;
            this.f3496h = j3;
            this.f3497i = i;
            this.f3498j = i2;
            this.f3499k = i3;
        }

        /* renamed from: c */
        public static C1470c m19106c(Parcel parcel) {
            return new C1470c(parcel);
        }

        /* renamed from: b */
        public static C1470c m19107b(ParsableByteArray vVar) {
            boolean z;
            int i;
            int i2;
            int i3;
            long j;
            boolean z2;
            long j2;
            boolean z3;
            long w = vVar.m6096w();
            boolean z4 = (vVar.m6098u() & 128) != 0;
            ArrayList arrayList = new ArrayList();
            if (!z4) {
                int u = vVar.m6098u();
                z3 = (u & 128) != 0;
                boolean z5 = (u & 64) != 0;
                boolean z6 = (u & 32) != 0;
                j2 = z5 ? vVar.m6096w() : -9223372036854775807L;
                if (!z5) {
                    int u2 = vVar.m6098u();
                    ArrayList arrayList2 = new ArrayList(u2);
                    for (int i4 = 0; i4 < u2; i4++) {
                        arrayList2.add(new C1469b(vVar.m6098u(), vVar.m6096w(), null));
                    }
                    arrayList = arrayList2;
                }
                if (z6) {
                    long u3 = vVar.m6098u();
                    z2 = (128 & u3) != 0;
                    j = ((((u3 & 1) << 32) | vVar.m6096w()) * 1000) / 90;
                } else {
                    z2 = false;
                    j = -9223372036854775807L;
                }
                int A = vVar.m6132A();
                int u4 = vVar.m6098u();
                i = vVar.m6098u();
                z = z5;
                i3 = A;
                i2 = u4;
            } else {
                arrayList = arrayList;
                z3 = false;
                j2 = -9223372036854775807L;
                z2 = false;
                j = -9223372036854775807L;
                i3 = 0;
                i2 = 0;
                i = 0;
                z = false;
            }
            return new C1470c(w, z4, z3, z, arrayList, j2, z2, j, i3, i2, i);
        }

        /* renamed from: a */
        public final void m19111a(Parcel parcel) {
            parcel.writeLong(this.f3489a);
            parcel.writeByte(this.f3490b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f3491c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f3492d ? (byte) 1 : (byte) 0);
            int size = this.f3494f.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                this.f3494f.get(i).m19115a(parcel);
            }
            parcel.writeLong(this.f3493e);
            parcel.writeByte(this.f3495g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f3496h);
            parcel.writeInt(this.f3497i);
            parcel.writeInt(this.f3498j);
            parcel.writeInt(this.f3499k);
        }

        public C1470c(Parcel parcel) {
            this.f3489a = parcel.readLong();
            boolean z = false;
            this.f3490b = parcel.readByte() == 1;
            this.f3491c = parcel.readByte() == 1;
            this.f3492d = parcel.readByte() == 1;
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i = 0; i < readInt; i++) {
                arrayList.add(C1469b.m19112c(parcel));
            }
            this.f3494f = Collections.unmodifiableList(arrayList);
            this.f3493e = parcel.readLong();
            this.f3495g = parcel.readByte() == 1 ? true : z;
            this.f3496h = parcel.readLong();
            this.f3497i = parcel.readInt();
            this.f3498j = parcel.readInt();
            this.f3499k = parcel.readInt();
        }
    }

    public /* synthetic */ SpliceScheduleCommand(Parcel parcel, C1468a aVar) {
        this(parcel);
    }

    /* renamed from: a */
    public static SpliceScheduleCommand m19116a(ParsableByteArray vVar) {
        int u = vVar.m6098u();
        ArrayList arrayList = new ArrayList(u);
        for (int i = 0; i < u; i++) {
            arrayList.add(C1470c.m19107b(vVar));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int size = this.f3486b.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.f3486b.get(i2).m19111a(parcel);
        }
    }

    public SpliceScheduleCommand(List<C1470c> list) {
        this.f3486b = Collections.unmodifiableList(list);
    }

    public SpliceScheduleCommand(Parcel parcel) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(C1470c.m19106c(parcel));
        }
        this.f3486b = Collections.unmodifiableList(arrayList);
    }
}
