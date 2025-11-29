package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import e.j.a.a.w0.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new a();

    /* renamed from: b  reason: collision with root package name */
    public final List<c> f2494b;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<SpliceScheduleCommand> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SpliceScheduleCommand[] newArray(int i2) {
            return new SpliceScheduleCommand[i2];
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f2495a;

        /* renamed from: b  reason: collision with root package name */
        public final long f2496b;

        public /* synthetic */ b(int i2, long j, a aVar) {
            this(i2, j);
        }

        public static b c(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong());
        }

        public b(int i2, long j) {
            this.f2495a = i2;
            this.f2496b = j;
        }

        public final void a(Parcel parcel) {
            parcel.writeInt(this.f2495a);
            parcel.writeLong(this.f2496b);
        }
    }

    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final long f2497a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f2498b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f2499c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f2500d;

        /* renamed from: e  reason: collision with root package name */
        public final long f2501e;

        /* renamed from: f  reason: collision with root package name */
        public final List<b> f2502f;

        /* renamed from: g  reason: collision with root package name */
        public final boolean f2503g;

        /* renamed from: h  reason: collision with root package name */
        public final long f2504h;

        /* renamed from: i  reason: collision with root package name */
        public final int f2505i;
        public final int j;
        public final int k;

        public c(long j, boolean z, boolean z2, boolean z3, List<b> list, long j2, boolean z4, long j3, int i2, int i3, int i4) {
            this.f2497a = j;
            this.f2498b = z;
            this.f2499c = z2;
            this.f2500d = z3;
            this.f2502f = Collections.unmodifiableList(list);
            this.f2501e = j2;
            this.f2503g = z4;
            this.f2504h = j3;
            this.f2505i = i2;
            this.j = i3;
            this.k = i4;
        }

        public static c c(Parcel parcel) {
            return new c(parcel);
        }

        public static c b(v vVar) {
            boolean z;
            int i2;
            int i3;
            int i4;
            long j;
            boolean z2;
            long j2;
            boolean z3;
            long w = vVar.w();
            boolean z4 = (vVar.u() & 128) != 0;
            ArrayList arrayList = new ArrayList();
            if (!z4) {
                int u = vVar.u();
                z3 = (u & 128) != 0;
                boolean z5 = (u & 64) != 0;
                boolean z6 = (u & 32) != 0;
                j2 = z5 ? vVar.w() : -9223372036854775807L;
                if (!z5) {
                    int u2 = vVar.u();
                    ArrayList arrayList2 = new ArrayList(u2);
                    for (int i5 = 0; i5 < u2; i5++) {
                        arrayList2.add(new b(vVar.u(), vVar.w(), null));
                    }
                    arrayList = arrayList2;
                }
                if (z6) {
                    long u3 = vVar.u();
                    z2 = (128 & u3) != 0;
                    j = ((((u3 & 1) << 32) | vVar.w()) * 1000) / 90;
                } else {
                    z2 = false;
                    j = -9223372036854775807L;
                }
                int A = vVar.A();
                int u4 = vVar.u();
                i2 = vVar.u();
                z = z5;
                i4 = A;
                i3 = u4;
            } else {
                arrayList = arrayList;
                z3 = false;
                j2 = -9223372036854775807L;
                z2 = false;
                j = -9223372036854775807L;
                i4 = 0;
                i3 = 0;
                i2 = 0;
                z = false;
            }
            return new c(w, z4, z3, z, arrayList, j2, z2, j, i4, i3, i2);
        }

        public final void a(Parcel parcel) {
            parcel.writeLong(this.f2497a);
            parcel.writeByte(this.f2498b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f2499c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f2500d ? (byte) 1 : (byte) 0);
            int size = this.f2502f.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                this.f2502f.get(i2).a(parcel);
            }
            parcel.writeLong(this.f2501e);
            parcel.writeByte(this.f2503g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f2504h);
            parcel.writeInt(this.f2505i);
            parcel.writeInt(this.j);
            parcel.writeInt(this.k);
        }

        public c(Parcel parcel) {
            this.f2497a = parcel.readLong();
            boolean z = false;
            this.f2498b = parcel.readByte() == 1;
            this.f2499c = parcel.readByte() == 1;
            this.f2500d = parcel.readByte() == 1;
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i2 = 0; i2 < readInt; i2++) {
                arrayList.add(b.c(parcel));
            }
            this.f2502f = Collections.unmodifiableList(arrayList);
            this.f2501e = parcel.readLong();
            this.f2503g = parcel.readByte() == 1 ? true : z;
            this.f2504h = parcel.readLong();
            this.f2505i = parcel.readInt();
            this.j = parcel.readInt();
            this.k = parcel.readInt();
        }
    }

    public /* synthetic */ SpliceScheduleCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static SpliceScheduleCommand a(v vVar) {
        int u = vVar.u();
        ArrayList arrayList = new ArrayList(u);
        for (int i2 = 0; i2 < u; i2++) {
            arrayList.add(c.b(vVar));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int size = this.f2494b.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            this.f2494b.get(i3).a(parcel);
        }
    }

    public SpliceScheduleCommand(List<c> list) {
        this.f2494b = Collections.unmodifiableList(list);
    }

    public SpliceScheduleCommand(Parcel parcel) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            arrayList.add(c.c(parcel));
        }
        this.f2494b = Collections.unmodifiableList(arrayList);
    }
}
