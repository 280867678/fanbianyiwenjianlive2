package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* loaded from: classes.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new C1471a();

    /* renamed from: b */
    public final long f3500b;

    /* renamed from: c */
    public final long f3501c;

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand$a */
    /* loaded from: classes.dex */
    public static class C1471a implements Parcelable.Creator<TimeSignalCommand> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TimeSignalCommand createFromParcel(Parcel parcel) {
            return new TimeSignalCommand(parcel.readLong(), parcel.readLong(), null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TimeSignalCommand[] newArray(int i) {
            return new TimeSignalCommand[i];
        }
    }

    public /* synthetic */ TimeSignalCommand(long j, long j2, C1471a aVar) {
        this(j, j2);
    }

    /* renamed from: a */
    public static TimeSignalCommand m19104a(ParsableByteArray vVar, long j, TimestampAdjuster f0Var) {
        long a = m19105a(vVar, j);
        return new TimeSignalCommand(a, f0Var.m6322b(a));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f3500b);
        parcel.writeLong(this.f3501c);
    }

    public TimeSignalCommand(long j, long j2) {
        this.f3500b = j;
        this.f3501c = j2;
    }

    /* renamed from: a */
    public static long m19105a(ParsableByteArray vVar, long j) {
        long u = vVar.m6098u();
        if ((128 & u) != 0) {
            return 8589934591L & ((((u & 1) << 32) | vVar.m6096w()) + j);
        }
        return -9223372036854775807L;
    }
}
