package tencent.p742x5;

import tencent.p525q5.Metadata;

/* renamed from: tencent.x5.b */
/* loaded from: classes.dex */
public abstract class SpliceCommand implements Metadata.AbstractC4477b {
    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        return simpleName.length() != 0 ? "SCTE-35 splice command: type=".concat(simpleName) : new String("SCTE-35 splice command: type=");
    }
}
