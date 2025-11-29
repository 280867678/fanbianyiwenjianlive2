package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.q;

/* loaded from: classes.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new a();
    public final long o0;
    public final long p0;
    public final byte[] q0;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<PrivateCommand> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PrivateCommand createFromParcel(Parcel parcel) {
            return new PrivateCommand(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PrivateCommand[] newArray(int i) {
            return new PrivateCommand[i];
        }
    }

    /* synthetic */ PrivateCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static PrivateCommand a(q qVar, int i, long j) {
        long z = qVar.z();
        byte[] bArr = new byte[i - 4];
        qVar.a(bArr, 0, bArr.length);
        return new PrivateCommand(z, bArr, j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.o0);
        parcel.writeLong(this.p0);
        parcel.writeInt(this.q0.length);
        parcel.writeByteArray(this.q0);
    }

    private PrivateCommand(long j, byte[] bArr, long j2) {
        this.o0 = j2;
        this.p0 = j;
        this.q0 = bArr;
    }

    private PrivateCommand(Parcel parcel) {
        this.o0 = parcel.readLong();
        this.p0 = parcel.readLong();
        this.q0 = new byte[parcel.readInt()];
        parcel.readByteArray(this.q0);
    }
}
