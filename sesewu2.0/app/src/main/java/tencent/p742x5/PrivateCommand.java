package tencent.p742x5;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.x5.a */
/* loaded from: classes.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new C6724a();

    /* renamed from: a */
    public final long f25184a;

    /* renamed from: b */
    public final long f25185b;

    /* renamed from: c */
    public final byte[] f25186c;

    /* compiled from: PrivateCommand.java */
    /* renamed from: tencent.x5.a$a */
    /* loaded from: classes.dex */
    public class C6724a implements Parcelable.Creator<PrivateCommand> {
        @Override // android.os.Parcelable.Creator
        public PrivateCommand createFromParcel(Parcel parcel) {
            return new PrivateCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public PrivateCommand[] newArray(int i) {
            return new PrivateCommand[i];
        }
    }

    public PrivateCommand(long j, byte[] bArr, long j2) {
        this.f25184a = j2;
        this.f25185b = j;
        this.f25186c = bArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f25184a);
        parcel.writeLong(this.f25185b);
        parcel.writeByteArray(this.f25186c);
    }

    public PrivateCommand(Parcel parcel, C6724a aVar) {
        this.f25184a = parcel.readLong();
        this.f25185b = parcel.readLong();
        byte[] createByteArray = parcel.createByteArray();
        int i = C6958m0.f26345a;
        this.f25186c = createByteArray;
    }
}
