package tencent.p742x5;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: tencent.x5.e */
/* loaded from: classes.dex */
public final class SpliceNullCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceNullCommand> CREATOR = new C6727a();

    /* compiled from: SpliceNullCommand.java */
    /* renamed from: tencent.x5.e$a */
    /* loaded from: classes.dex */
    public class C6727a implements Parcelable.Creator<SpliceNullCommand> {
        @Override // android.os.Parcelable.Creator
        public SpliceNullCommand createFromParcel(Parcel parcel) {
            return new SpliceNullCommand();
        }

        @Override // android.os.Parcelable.Creator
        public SpliceNullCommand[] newArray(int i) {
            return new SpliceNullCommand[i];
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }
}
