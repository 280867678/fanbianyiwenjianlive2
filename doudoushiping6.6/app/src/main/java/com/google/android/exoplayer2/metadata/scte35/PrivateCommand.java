package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.C6836r;

/* loaded from: classes4.dex */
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
    public final long f19632a;

    /* renamed from: b */
    public final long f19633b;

    /* renamed from: c */
    public final byte[] f19634c;

    private PrivateCommand(long j, byte[] bArr, long j2) {
        this.f19632a = j2;
        this.f19633b = j;
        this.f19634c = bArr;
    }

    private PrivateCommand(Parcel parcel) {
        this.f19632a = parcel.readLong();
        this.f19633b = parcel.readLong();
        this.f19634c = new byte[parcel.readInt()];
        parcel.readByteArray(this.f19634c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static PrivateCommand m49878a(C6836r rVar, int i, long j) {
        long q = rVar.m47579q();
        byte[] bArr = new byte[i - 4];
        rVar.m47600a(bArr, 0, bArr.length);
        return new PrivateCommand(q, bArr, j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f19632a);
        parcel.writeLong(this.f19633b);
        parcel.writeInt(this.f19634c.length);
        parcel.writeByteArray(this.f19634c);
    }
}
