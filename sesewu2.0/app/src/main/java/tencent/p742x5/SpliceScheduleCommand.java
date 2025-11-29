package tencent.p742x5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: tencent.x5.f */
/* loaded from: classes.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new C6728a();

    /* renamed from: a */
    public final List<C6730c> f25206a;

    /* compiled from: SpliceScheduleCommand.java */
    /* renamed from: tencent.x5.f$a */
    /* loaded from: classes.dex */
    public class C6728a implements Parcelable.Creator<SpliceScheduleCommand> {
        @Override // android.os.Parcelable.Creator
        public SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public SpliceScheduleCommand[] newArray(int i) {
            return new SpliceScheduleCommand[i];
        }
    }

    public SpliceScheduleCommand(List<C6730c> list) {
        this.f25206a = Collections.unmodifiableList(list);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int size = this.f25206a.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            C6730c cVar = this.f25206a.get(i2);
            parcel.writeLong(cVar.f25209a);
            parcel.writeByte(cVar.f25210b ? (byte) 1 : (byte) 0);
            parcel.writeByte(cVar.f25211c ? (byte) 1 : (byte) 0);
            parcel.writeByte(cVar.f25212d ? (byte) 1 : (byte) 0);
            int size2 = cVar.f25214f.size();
            parcel.writeInt(size2);
            for (int i3 = 0; i3 < size2; i3++) {
                C6729b bVar = cVar.f25214f.get(i3);
                parcel.writeInt(bVar.f25207a);
                parcel.writeLong(bVar.f25208b);
            }
            parcel.writeLong(cVar.f25213e);
            parcel.writeByte(cVar.f25215g ? (byte) 1 : (byte) 0);
            parcel.writeLong(cVar.f25216h);
            parcel.writeInt(cVar.f25217i);
            parcel.writeInt(cVar.f25218j);
            parcel.writeInt(cVar.f25219k);
        }
    }

    /* compiled from: SpliceScheduleCommand.java */
    /* renamed from: tencent.x5.f$b */
    /* loaded from: classes.dex */
    public static final class C6729b {

        /* renamed from: a */
        public final int f25207a;

        /* renamed from: b */
        public final long f25208b;

        public C6729b(int i, long j) {
            this.f25207a = i;
            this.f25208b = j;
        }

        public C6729b(int i, long j, C6728a aVar) {
            this.f25207a = i;
            this.f25208b = j;
        }
    }

    public SpliceScheduleCommand(Parcel parcel, C6728a aVar) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(new C6730c(parcel));
        }
        this.f25206a = Collections.unmodifiableList(arrayList);
    }

    /* compiled from: SpliceScheduleCommand.java */
    /* renamed from: tencent.x5.f$c */
    /* loaded from: classes.dex */
    public static final class C6730c {

        /* renamed from: a */
        public final long f25209a;

        /* renamed from: b */
        public final boolean f25210b;

        /* renamed from: c */
        public final boolean f25211c;

        /* renamed from: d */
        public final boolean f25212d;

        /* renamed from: e */
        public final long f25213e;

        /* renamed from: f */
        public final List<C6729b> f25214f;

        /* renamed from: g */
        public final boolean f25215g;

        /* renamed from: h */
        public final long f25216h;

        /* renamed from: i */
        public final int f25217i;

        /* renamed from: j */
        public final int f25218j;

        /* renamed from: k */
        public final int f25219k;

        public C6730c(long j, boolean z, boolean z2, boolean z3, List<C6729b> list, long j2, boolean z4, long j3, int i, int i2, int i3) {
            this.f25209a = j;
            this.f25210b = z;
            this.f25211c = z2;
            this.f25212d = z3;
            this.f25214f = Collections.unmodifiableList(list);
            this.f25213e = j2;
            this.f25215g = z4;
            this.f25216h = j3;
            this.f25217i = i;
            this.f25218j = i2;
            this.f25219k = i3;
        }

        public C6730c(Parcel parcel) {
            this.f25209a = parcel.readLong();
            boolean z = false;
            this.f25210b = parcel.readByte() == 1;
            this.f25211c = parcel.readByte() == 1;
            this.f25212d = parcel.readByte() == 1;
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i = 0; i < readInt; i++) {
                arrayList.add(new C6729b(parcel.readInt(), parcel.readLong()));
            }
            this.f25214f = Collections.unmodifiableList(arrayList);
            this.f25213e = parcel.readLong();
            this.f25215g = parcel.readByte() == 1 ? true : z;
            this.f25216h = parcel.readLong();
            this.f25217i = parcel.readInt();
            this.f25218j = parcel.readInt();
            this.f25219k = parcel.readInt();
        }
    }
}
