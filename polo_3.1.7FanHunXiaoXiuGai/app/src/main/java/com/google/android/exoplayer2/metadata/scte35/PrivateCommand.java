package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* loaded from: classes.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new C1464a();

    /* renamed from: b */
    public final long f3467b;

    /* renamed from: c */
    public final long f3468c;

    /* renamed from: d */
    public final byte[] f3469d;

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.PrivateCommand$a */
    /* loaded from: classes.dex */
    public static class C1464a implements Parcelable.Creator<PrivateCommand> {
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

    public /* synthetic */ PrivateCommand(Parcel parcel, C1464a aVar) {
        this(parcel);
    }

    /* renamed from: a */
    public static PrivateCommand m19120a(ParsableByteArray vVar, int i, long j) {
        long w = vVar.m6096w();
        byte[] bArr = new byte[i - 4];
        vVar.m6123a(bArr, 0, bArr.length);
        return new PrivateCommand(w, bArr, j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f3467b);
        parcel.writeLong(this.f3468c);
        parcel.writeInt(this.f3469d.length);
        parcel.writeByteArray(this.f3469d);
    }

    public PrivateCommand(long j, byte[] bArr, long j2) {
        this.f3467b = j2;
        this.f3468c = j;
        this.f3469d = bArr;
    }

    public PrivateCommand(Parcel parcel) {
        this.f3467b = parcel.readLong();
        this.f3468c = parcel.readLong();
        this.f3469d = new byte[parcel.readInt()];
        parcel.readByteArray(this.f3469d);
    }
}
