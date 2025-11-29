package tencent.p742x5;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.x5.g */
/* loaded from: classes.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new C6731a();

    /* renamed from: a */
    public final long f25220a;

    /* renamed from: b */
    public final long f25221b;

    /* compiled from: TimeSignalCommand.java */
    /* renamed from: tencent.x5.g$a */
    /* loaded from: classes.dex */
    public class C6731a implements Parcelable.Creator<TimeSignalCommand> {
        @Override // android.os.Parcelable.Creator
        public TimeSignalCommand createFromParcel(Parcel parcel) {
            return new TimeSignalCommand(parcel.readLong(), parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        public TimeSignalCommand[] newArray(int i) {
            return new TimeSignalCommand[i];
        }
    }

    public TimeSignalCommand(long j, long j2) {
        this.f25220a = j;
        this.f25221b = j2;
    }

    /* renamed from: a */
    public static long m1348a(ParsableByteArray b0Var, long j) {
        long t = b0Var.m711t();
        if ((128 & t) != 0) {
            return 8589934591L & ((((t & 1) << 32) | b0Var.m710u()) + j);
        }
        return -9223372036854775807L;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f25220a);
        parcel.writeLong(this.f25221b);
    }

    public TimeSignalCommand(long j, long j2, C6731a aVar) {
        this.f25220a = j;
        this.f25221b = j2;
    }
}
