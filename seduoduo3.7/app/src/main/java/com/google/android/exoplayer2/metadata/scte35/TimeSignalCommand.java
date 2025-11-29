package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;

/* loaded from: classes.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new Parcelable.Creator<TimeSignalCommand>() { // from class: com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TimeSignalCommand createFromParcel(Parcel parcel) {
            return new TimeSignalCommand(parcel.readLong(), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TimeSignalCommand[] newArray(int i) {
            return new TimeSignalCommand[i];
        }
    };

    /* renamed from: a */
    public final long f16339a;

    /* renamed from: b */
    public final long f16340b;

    /* renamed from: a */
    public static TimeSignalCommand m28438a(ParsableByteArray parsableByteArray, long j, TimestampAdjuster timestampAdjuster) {
        long a = m28439a(parsableByteArray, j);
        return new TimeSignalCommand(a, timestampAdjuster.m25379b(a));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f16339a);
        parcel.writeLong(this.f16340b);
    }

    public TimeSignalCommand(long j, long j2) {
        this.f16339a = j;
        this.f16340b = j2;
    }

    /* renamed from: a */
    public static long m28439a(ParsableByteArray parsableByteArray, long j) {
        long w = parsableByteArray.m25481w();
        if ((128 & w) != 0) {
            return 8589934591L & ((((w & 1) << 32) | parsableByteArray.m25479y()) + j);
        }
        return -9223372036854775807L;
    }
}
