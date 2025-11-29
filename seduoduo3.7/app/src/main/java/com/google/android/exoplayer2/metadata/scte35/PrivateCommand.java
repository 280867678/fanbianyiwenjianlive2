package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new Parcelable.Creator<PrivateCommand>() { // from class: com.google.android.exoplayer2.metadata.scte35.PrivateCommand.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PrivateCommand createFromParcel(Parcel parcel) {
            return new PrivateCommand(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PrivateCommand[] newArray(int i) {
            return new PrivateCommand[i];
        }
    };

    /* renamed from: a */
    public final long f16303a;

    /* renamed from: b */
    public final long f16304b;

    /* renamed from: c */
    public final byte[] f16305c;

    /* renamed from: a */
    public static PrivateCommand m28455a(ParsableByteArray parsableByteArray, int i, long j) {
        long y = parsableByteArray.m25479y();
        byte[] bArr = new byte[i - 4];
        parsableByteArray.m25509a(bArr, 0, bArr.length);
        return new PrivateCommand(y, bArr, j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f16303a);
        parcel.writeLong(this.f16304b);
        parcel.writeByteArray(this.f16305c);
    }

    public PrivateCommand(long j, byte[] bArr, long j2) {
        this.f16303a = j2;
        this.f16304b = j;
        this.f16305c = bArr;
    }

    public PrivateCommand(Parcel parcel) {
        this.f16303a = parcel.readLong();
        this.f16304b = parcel.readLong();
        byte[] createByteArray = parcel.createByteArray();
        Util.m25335a(createByteArray);
        this.f16305c = createByteArray;
    }
}
