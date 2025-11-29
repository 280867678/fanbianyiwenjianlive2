package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.util.y;

/* loaded from: classes.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new a();
    public final long o0;
    public final long p0;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<TimeSignalCommand> {
        a() {
        }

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

    /* synthetic */ TimeSignalCommand(long j, long j2, a aVar) {
        this(j, j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static TimeSignalCommand a(q qVar, long j, y yVar) {
        long a2 = a(qVar, j);
        return new TimeSignalCommand(a2, yVar.b(a2));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.o0);
        parcel.writeLong(this.p0);
    }

    private TimeSignalCommand(long j, long j2) {
        this.o0 = j;
        this.p0 = j2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long a(q qVar, long j) {
        long x = qVar.x();
        return (128 & x) != 0 ? 8589934591L & ((((x & 1) << 32) | qVar.z()) + j) : C.f4435b;
    }
}
