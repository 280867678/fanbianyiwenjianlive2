package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.util.C6836r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new Parcelable.Creator<SpliceScheduleCommand>() { // from class: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand.1
        /* renamed from: a */
        public SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel);
        }

        /* renamed from: a */
        public SpliceScheduleCommand[] newArray(int i) {
            return new SpliceScheduleCommand[i];
        }
    };

    /* renamed from: a */
    public final List<C6297b> f19651a;

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand$b */
    /* loaded from: classes4.dex */
    public static final class C6297b {

        /* renamed from: a */
        public final long f19654a;

        /* renamed from: b */
        public final boolean f19655b;

        /* renamed from: c */
        public final boolean f19656c;

        /* renamed from: d */
        public final boolean f19657d;

        /* renamed from: e */
        public final long f19658e;

        /* renamed from: f */
        public final List<C6296a> f19659f;

        /* renamed from: g */
        public final boolean f19660g;

        /* renamed from: h */
        public final long f19661h;

        /* renamed from: i */
        public final int f19662i;

        /* renamed from: j */
        public final int f19663j;

        /* renamed from: k */
        public final int f19664k;

        private C6297b(long j, boolean z, boolean z2, boolean z3, List<C6296a> list, long j2, boolean z4, long j3, int i, int i2, int i3) {
            this.f19654a = j;
            this.f19655b = z;
            this.f19656c = z2;
            this.f19657d = z3;
            this.f19659f = Collections.unmodifiableList(list);
            this.f19658e = j2;
            this.f19660g = z4;
            this.f19661h = j3;
            this.f19662i = i;
            this.f19663j = i2;
            this.f19664k = i3;
        }

        private C6297b(Parcel parcel) {
            this.f19654a = parcel.readLong();
            boolean z = false;
            this.f19655b = parcel.readByte() == 1;
            this.f19656c = parcel.readByte() == 1;
            this.f19657d = parcel.readByte() == 1;
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i = 0; i < readInt; i++) {
                arrayList.add(C6296a.m49863b(parcel));
            }
            this.f19659f = Collections.unmodifiableList(arrayList);
            this.f19658e = parcel.readLong();
            this.f19660g = parcel.readByte() == 1 ? true : z;
            this.f19661h = parcel.readLong();
            this.f19662i = parcel.readInt();
            this.f19663j = parcel.readInt();
            this.f19664k = parcel.readInt();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static C6297b m49857b(C6836r rVar) {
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
            long q = rVar.m47579q();
            boolean z5 = (rVar.m47588h() & 128) != 0;
            ArrayList arrayList2 = new ArrayList();
            if (!z5) {
                int h = rVar.m47588h();
                boolean z6 = (h & 128) != 0;
                boolean z7 = (h & 64) != 0;
                boolean z8 = (h & 32) != 0;
                long q2 = z7 ? rVar.m47579q() : C6011c.f17743b;
                if (!z7) {
                    int h2 = rVar.m47588h();
                    ArrayList arrayList3 = new ArrayList(h2);
                    for (int i4 = 0; i4 < h2; i4++) {
                        arrayList3.add(new C6296a(rVar.m47588h(), rVar.m47579q()));
                    }
                    arrayList2 = arrayList3;
                }
                if (z8) {
                    long h3 = rVar.m47588h();
                    z4 = (128 & h3) != 0;
                    j3 = ((((h3 & 1) << 32) | rVar.m47579q()) * 1000) / 90;
                } else {
                    z4 = false;
                    j3 = C6011c.f17743b;
                }
                int i5 = rVar.m47587i();
                int h4 = rVar.m47588h();
                i = rVar.m47588h();
                z = z7;
                j2 = q2;
                j = j3;
                arrayList = arrayList2;
                i3 = i5;
                i2 = h4;
                z3 = z6;
                z2 = z4;
            } else {
                arrayList = arrayList2;
                z3 = false;
                j2 = C6011c.f17743b;
                z2 = false;
                j = C6011c.f17743b;
                i3 = 0;
                i2 = 0;
                i = 0;
                z = false;
            }
            return new C6297b(q, z5, z3, z, arrayList, j2, z2, j, i3, i2, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m49858b(Parcel parcel) {
            parcel.writeLong(this.f19654a);
            parcel.writeByte(this.f19655b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f19656c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f19657d ? (byte) 1 : (byte) 0);
            int size = this.f19659f.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                this.f19659f.get(i).m49862c(parcel);
            }
            parcel.writeLong(this.f19658e);
            parcel.writeByte(this.f19660g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f19661h);
            parcel.writeInt(this.f19662i);
            parcel.writeInt(this.f19663j);
            parcel.writeInt(this.f19664k);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static C6297b m49856c(Parcel parcel) {
            return new C6297b(parcel);
        }
    }

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand$a */
    /* loaded from: classes4.dex */
    public static final class C6296a {

        /* renamed from: a */
        public final int f19652a;

        /* renamed from: b */
        public final long f19653b;

        private C6296a(int i, long j) {
            this.f19652a = i;
            this.f19653b = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static C6296a m49863b(Parcel parcel) {
            return new C6296a(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m49862c(Parcel parcel) {
            parcel.writeInt(this.f19652a);
            parcel.writeLong(this.f19653b);
        }
    }

    private SpliceScheduleCommand(List<C6297b> list) {
        this.f19651a = Collections.unmodifiableList(list);
    }

    private SpliceScheduleCommand(Parcel parcel) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(C6297b.m49856c(parcel));
        }
        this.f19651a = Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static SpliceScheduleCommand m49868a(C6836r rVar) {
        int h = rVar.m47588h();
        ArrayList arrayList = new ArrayList(h);
        for (int i = 0; i < h; i++) {
            arrayList.add(C6297b.m49857b(rVar));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int size = this.f19651a.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.f19651a.get(i2).m49858b(parcel);
        }
    }
}
