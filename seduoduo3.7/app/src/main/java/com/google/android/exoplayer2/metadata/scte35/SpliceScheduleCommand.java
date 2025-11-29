package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new Parcelable.Creator<SpliceScheduleCommand>() { // from class: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SpliceScheduleCommand[] newArray(int i) {
            return new SpliceScheduleCommand[i];
        }
    };

    /* renamed from: a */
    public final List<Event> f16325a;

    /* loaded from: classes.dex */
    public static final class ComponentSplice {

        /* renamed from: a */
        public final int f16326a;

        /* renamed from: b */
        public final long f16327b;

        /* renamed from: b */
        public static ComponentSplice m28447b(Parcel parcel) {
            return new ComponentSplice(parcel.readInt(), parcel.readLong());
        }

        /* renamed from: c */
        public final void m28446c(Parcel parcel) {
            parcel.writeInt(this.f16326a);
            parcel.writeLong(this.f16327b);
        }

        public ComponentSplice(int i, long j) {
            this.f16326a = i;
            this.f16327b = j;
        }
    }

    /* loaded from: classes.dex */
    public static final class Event {

        /* renamed from: a */
        public final long f16328a;

        /* renamed from: b */
        public final boolean f16329b;

        /* renamed from: c */
        public final boolean f16330c;

        /* renamed from: d */
        public final boolean f16331d;

        /* renamed from: e */
        public final long f16332e;

        /* renamed from: f */
        public final List<ComponentSplice> f16333f;

        /* renamed from: g */
        public final boolean f16334g;

        /* renamed from: h */
        public final long f16335h;

        /* renamed from: i */
        public final int f16336i;

        /* renamed from: j */
        public final int f16337j;

        /* renamed from: k */
        public final int f16338k;

        public Event(long j, boolean z, boolean z2, boolean z3, List<ComponentSplice> list, long j2, boolean z4, long j3, int i, int i2, int i3) {
            this.f16328a = j;
            this.f16329b = z;
            this.f16330c = z2;
            this.f16331d = z3;
            this.f16333f = Collections.unmodifiableList(list);
            this.f16332e = j2;
            this.f16334g = z4;
            this.f16335h = j3;
            this.f16336i = i;
            this.f16337j = i2;
            this.f16338k = i3;
        }

        /* renamed from: b */
        public static Event m28441b(ParsableByteArray parsableByteArray) {
            boolean z;
            int i;
            int i2;
            int i3;
            long j;
            boolean z2;
            long j2;
            ArrayList arrayList;
            boolean z3;
            long j3;
            boolean z4;
            long y = parsableByteArray.m25479y();
            boolean z5 = (parsableByteArray.m25481w() & 128) != 0;
            ArrayList arrayList2 = new ArrayList();
            if (!z5) {
                int w = parsableByteArray.m25481w();
                boolean z6 = (w & 128) != 0;
                boolean z7 = (w & 64) != 0;
                boolean z8 = (w & 32) != 0;
                long y2 = z7 ? parsableByteArray.m25479y() : -9223372036854775807L;
                if (!z7) {
                    int w2 = parsableByteArray.m25481w();
                    ArrayList arrayList3 = new ArrayList(w2);
                    for (int i4 = 0; i4 < w2; i4++) {
                        arrayList3.add(new ComponentSplice(parsableByteArray.m25481w(), parsableByteArray.m25479y()));
                    }
                    arrayList2 = arrayList3;
                }
                if (z8) {
                    long w3 = parsableByteArray.m25481w();
                    z4 = (128 & w3) != 0;
                    j3 = ((((w3 & 1) << 32) | parsableByteArray.m25479y()) * 1000) / 90;
                } else {
                    z4 = false;
                    j3 = -9223372036854775807L;
                }
                int C = parsableByteArray.m25518C();
                int w4 = parsableByteArray.m25481w();
                i = parsableByteArray.m25481w();
                z = z7;
                j2 = y2;
                j = j3;
                arrayList = arrayList2;
                i3 = C;
                i2 = w4;
                z3 = z6;
                z2 = z4;
            } else {
                arrayList = arrayList2;
                z3 = false;
                j2 = -9223372036854775807L;
                z2 = false;
                j = -9223372036854775807L;
                i3 = 0;
                i2 = 0;
                i = 0;
                z = false;
            }
            return new Event(y, z5, z3, z, arrayList, j2, z2, j, i3, i2, i);
        }

        /* renamed from: c */
        public final void m28440c(Parcel parcel) {
            parcel.writeLong(this.f16328a);
            parcel.writeByte(this.f16329b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f16330c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f16331d ? (byte) 1 : (byte) 0);
            int size = this.f16333f.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                this.f16333f.get(i).m28446c(parcel);
            }
            parcel.writeLong(this.f16332e);
            parcel.writeByte(this.f16334g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f16335h);
            parcel.writeInt(this.f16336i);
            parcel.writeInt(this.f16337j);
            parcel.writeInt(this.f16338k);
        }

        public Event(Parcel parcel) {
            this.f16328a = parcel.readLong();
            boolean z = false;
            this.f16329b = parcel.readByte() == 1;
            this.f16330c = parcel.readByte() == 1;
            this.f16331d = parcel.readByte() == 1;
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i = 0; i < readInt; i++) {
                arrayList.add(ComponentSplice.m28447b(parcel));
            }
            this.f16333f = Collections.unmodifiableList(arrayList);
            this.f16332e = parcel.readLong();
            this.f16334g = parcel.readByte() == 1 ? true : z;
            this.f16335h = parcel.readLong();
            this.f16336i = parcel.readInt();
            this.f16337j = parcel.readInt();
            this.f16338k = parcel.readInt();
        }

        /* renamed from: b */
        public static Event m28442b(Parcel parcel) {
            return new Event(parcel);
        }
    }

    /* renamed from: a */
    public static SpliceScheduleCommand m28450a(ParsableByteArray parsableByteArray) {
        int w = parsableByteArray.m25481w();
        ArrayList arrayList = new ArrayList(w);
        for (int i = 0; i < w; i++) {
            arrayList.add(Event.m28441b(parsableByteArray));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int size = this.f16325a.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.f16325a.get(i2).m28440c(parcel);
        }
    }

    public SpliceScheduleCommand(List<Event> list) {
        this.f16325a = Collections.unmodifiableList(list);
    }

    public SpliceScheduleCommand(Parcel parcel) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(Event.m28442b(parcel));
        }
        this.f16325a = Collections.unmodifiableList(arrayList);
    }
}
