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
    public final long f17505a;

    /* renamed from: b */
    public final long f17506b;

    /* renamed from: c */
    public final byte[] f17507c;

    private PrivateCommand(long j, byte[] bArr, long j2) {
        this.f17505a = j2;
        this.f17506b = j;
        this.f17507c = bArr;
    }

    private PrivateCommand(Parcel parcel) {
        this.f17505a = parcel.readLong();
        this.f17506b = parcel.readLong();
        this.f17507c = new byte[parcel.readInt()];
        parcel.readByteArray(this.f17507c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static PrivateCommand m25062a(ParsableByteArray qVar, int i, long j) {
        long q = qVar.m22758q();
        byte[] bArr = new byte[i - 4];
        qVar.m22779a(bArr, 0, bArr.length);
        return new PrivateCommand(q, bArr, j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f17505a);
        parcel.writeLong(this.f17506b);
        parcel.writeInt(this.f17507c.length);
        parcel.writeByteArray(this.f17507c);
    }
}
