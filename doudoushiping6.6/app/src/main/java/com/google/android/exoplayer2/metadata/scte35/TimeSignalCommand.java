package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.util.C6809aa;
import com.google.android.exoplayer2.util.C6836r;

/* loaded from: classes4.dex */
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
    public final long f19665a;

    /* renamed from: b */
    public final long f19666b;

    private TimeSignalCommand(long j, long j2) {
        this.f19665a = j;
        this.f19666b = j2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static TimeSignalCommand m49854a(C6836r rVar, long j, C6809aa aaVar) {
        long a = m49855a(rVar, j);
        return new TimeSignalCommand(a, aaVar.m47817b(a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static long m49855a(C6836r rVar, long j) {
        long h = rVar.m47588h();
        return (128 & h) != 0 ? 8589934591L & ((((h & 1) << 32) | rVar.m47579q()) + j) : C6011c.f17743b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f19665a);
        parcel.writeLong(this.f19666b);
    }
}
