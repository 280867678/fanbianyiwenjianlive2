package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;

/* loaded from: classes.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new Parcelable.Creator<TimeSignalCommand>() { // from class: com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand.1
        /* renamed from: a */
        public TimeSignalCommand createFromParcel(Parcel parcel) {
            return new TimeSignalCommand(parcel.readLong(), parcel.readLong());
        }

        /* renamed from: a */
        public TimeSignalCommand[] newArray(int i) {
            return new TimeSignalCommand[i];
        }
    };

    /* renamed from: a */
    public final long f17538a;

    /* renamed from: b */
    public final long f17539b;

    private TimeSignalCommand(long j, long j2) {
        this.f17538a = j;
        this.f17539b = j2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static TimeSignalCommand m25038a(ParsableByteArray qVar, long j, TimestampAdjuster yVar) {
        long a = m25039a(qVar, j);
        return new TimeSignalCommand(a, yVar.m22704b(a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static long m25039a(ParsableByteArray qVar, long j) {
        long h = qVar.m22767h();
        return (128 & h) != 0 ? 8589934591L & ((((h & 1) << 32) | qVar.m22758q()) + j) : C2423C.f15137b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f17538a);
        parcel.writeLong(this.f17539b);
    }
}
