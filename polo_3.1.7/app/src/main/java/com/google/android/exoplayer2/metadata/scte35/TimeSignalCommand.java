package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import e.j.a.a.w0.f0;
import e.j.a.a.w0.v;

/* loaded from: classes.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new a();

    /* renamed from: b  reason: collision with root package name */
    public final long f2506b;

    /* renamed from: c  reason: collision with root package name */
    public final long f2507c;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<TimeSignalCommand> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TimeSignalCommand createFromParcel(Parcel parcel) {
            return new TimeSignalCommand(parcel.readLong(), parcel.readLong(), null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TimeSignalCommand[] newArray(int i2) {
            return new TimeSignalCommand[i2];
        }
    }

    public /* synthetic */ TimeSignalCommand(long j, long j2, a aVar) {
        this(j, j2);
    }

    public static TimeSignalCommand a(v vVar, long j, f0 f0Var) {
        long a2 = a(vVar, j);
        return new TimeSignalCommand(a2, f0Var.b(a2));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f2506b);
        parcel.writeLong(this.f2507c);
    }

    public TimeSignalCommand(long j, long j2) {
        this.f2506b = j;
        this.f2507c = j2;
    }

    public static long a(v vVar, long j) {
        long u = vVar.u();
        if ((128 & u) != 0) {
            return 8589934591L & ((((u & 1) << 32) | vVar.w()) + j);
        }
        return -9223372036854775807L;
    }
}
