package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* loaded from: classes.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new Parcelable.Creator<PrivateCommand>() { // from class: com.google.android.exoplayer2.metadata.scte35.PrivateCommand.1
        /* renamed from: a */
        public PrivateCommand createFromParcel(Parcel parcel) {
            return new PrivateCommand(parcel);
        }

        /* renamed from: a */
        public PrivateCommand[] newArray(int i) {
            return new PrivateCommand[i];
        }
    };

    /* renamed from: a */
    public final long f15479a;

    /* renamed from: b */
    public final long f15480b;

    /* renamed from: c */
    public final byte[] f15481c;

    private PrivateCommand(long j, byte[] bArr, long j2) {
        this.f15479a = j2;
        this.f15480b = j;
        this.f15481c = bArr;
    }

    private PrivateCommand(Parcel parcel) {
        this.f15479a = parcel.readLong();
        this.f15480b = parcel.readLong();
        this.f15481c = new byte[parcel.readInt()];
        parcel.readByteArray(this.f15481c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static PrivateCommand m22477a(ParsableByteArray qVar, int i, long j) {
        long q = qVar.m20173q();
        byte[] bArr = new byte[i - 4];
        qVar.m20194a(bArr, 0, bArr.length);
        return new PrivateCommand(q, bArr, j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f15479a);
        parcel.writeLong(this.f15480b);
        parcel.writeInt(this.f15481c.length);
        parcel.writeByteArray(this.f15481c);
    }
}
