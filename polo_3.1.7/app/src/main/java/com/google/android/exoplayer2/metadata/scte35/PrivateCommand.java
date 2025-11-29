package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import e.j.a.a.w0.v;

/* loaded from: classes.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new a();

    /* renamed from: b  reason: collision with root package name */
    public final long f2480b;

    /* renamed from: c  reason: collision with root package name */
    public final long f2481c;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f2482d;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<PrivateCommand> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PrivateCommand createFromParcel(Parcel parcel) {
            return new PrivateCommand(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PrivateCommand[] newArray(int i2) {
            return new PrivateCommand[i2];
        }
    }

    public /* synthetic */ PrivateCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static PrivateCommand a(v vVar, int i2, long j) {
        long w = vVar.w();
        byte[] bArr = new byte[i2 - 4];
        vVar.a(bArr, 0, bArr.length);
        return new PrivateCommand(w, bArr, j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f2480b);
        parcel.writeLong(this.f2481c);
        parcel.writeInt(this.f2482d.length);
        parcel.writeByteArray(this.f2482d);
    }

    public PrivateCommand(long j, byte[] bArr, long j2) {
        this.f2480b = j2;
        this.f2481c = j;
        this.f2482d = bArr;
    }

    public PrivateCommand(Parcel parcel) {
        this.f2480b = parcel.readLong();
        this.f2481c = parcel.readLong();
        this.f2482d = new byte[parcel.readInt()];
        parcel.readByteArray(this.f2482d);
    }
}
