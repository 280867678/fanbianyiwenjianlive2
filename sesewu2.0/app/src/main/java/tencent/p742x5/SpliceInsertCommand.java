package tencent.p742x5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: tencent.x5.d */
/* loaded from: classes.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new C6725a();

    /* renamed from: a */
    public final long f25190a;

    /* renamed from: b */
    public final boolean f25191b;

    /* renamed from: c */
    public final boolean f25192c;

    /* renamed from: d */
    public final boolean f25193d;

    /* renamed from: e */
    public final boolean f25194e;

    /* renamed from: f */
    public final long f25195f;

    /* renamed from: g */
    public final long f25196g;

    /* renamed from: h */
    public final List<C6726b> f25197h;

    /* renamed from: i */
    public final boolean f25198i;

    /* renamed from: j */
    public final long f25199j;

    /* renamed from: k */
    public final int f25200k;

    /* renamed from: l */
    public final int f25201l;

    /* renamed from: m */
    public final int f25202m;

    /* compiled from: SpliceInsertCommand.java */
    /* renamed from: tencent.x5.d$a */
    /* loaded from: classes.dex */
    public class C6725a implements Parcelable.Creator<SpliceInsertCommand> {
        @Override // android.os.Parcelable.Creator
        public SpliceInsertCommand createFromParcel(Parcel parcel) {
            return new SpliceInsertCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public SpliceInsertCommand[] newArray(int i) {
            return new SpliceInsertCommand[i];
        }
    }

    public SpliceInsertCommand(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<C6726b> list, boolean z5, long j4, int i, int i2, int i3) {
        this.f25190a = j;
        this.f25191b = z;
        this.f25192c = z2;
        this.f25193d = z3;
        this.f25194e = z4;
        this.f25195f = j2;
        this.f25196g = j3;
        this.f25197h = Collections.unmodifiableList(list);
        this.f25198i = z5;
        this.f25199j = j4;
        this.f25200k = i;
        this.f25201l = i2;
        this.f25202m = i3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f25190a);
        parcel.writeByte(this.f25191b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f25192c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f25193d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f25194e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f25195f);
        parcel.writeLong(this.f25196g);
        int size = this.f25197h.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            C6726b bVar = this.f25197h.get(i2);
            parcel.writeInt(bVar.f25203a);
            parcel.writeLong(bVar.f25204b);
            parcel.writeLong(bVar.f25205c);
        }
        parcel.writeByte(this.f25198i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f25199j);
        parcel.writeInt(this.f25200k);
        parcel.writeInt(this.f25201l);
        parcel.writeInt(this.f25202m);
    }

    /* compiled from: SpliceInsertCommand.java */
    /* renamed from: tencent.x5.d$b */
    /* loaded from: classes.dex */
    public static final class C6726b {

        /* renamed from: a */
        public final int f25203a;

        /* renamed from: b */
        public final long f25204b;

        /* renamed from: c */
        public final long f25205c;

        public C6726b(int i, long j, long j2) {
            this.f25203a = i;
            this.f25204b = j;
            this.f25205c = j2;
        }

        public C6726b(int i, long j, long j2, C6725a aVar) {
            this.f25203a = i;
            this.f25204b = j;
            this.f25205c = j2;
        }
    }

    public SpliceInsertCommand(Parcel parcel, C6725a aVar) {
        this.f25190a = parcel.readLong();
        boolean z = false;
        this.f25191b = parcel.readByte() == 1;
        this.f25192c = parcel.readByte() == 1;
        this.f25193d = parcel.readByte() == 1;
        this.f25194e = parcel.readByte() == 1;
        this.f25195f = parcel.readLong();
        this.f25196g = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(new C6726b(parcel.readInt(), parcel.readLong(), parcel.readLong()));
        }
        this.f25197h = Collections.unmodifiableList(arrayList);
        this.f25198i = parcel.readByte() == 1 ? true : z;
        this.f25199j = parcel.readLong();
        this.f25200k = parcel.readInt();
        this.f25201l = parcel.readInt();
        this.f25202m = parcel.readInt();
    }
}
