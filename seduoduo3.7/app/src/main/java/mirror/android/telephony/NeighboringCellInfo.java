package mirror.android.telephony;

import mirror.RefClass;
import mirror.RefInt;

/* loaded from: classes.dex */
public class NeighboringCellInfo {
    public static Class<?> TYPE = android.telephony.NeighboringCellInfo.class;
    public static RefInt mCid;
    public static RefInt mLac;
    public static RefInt mRssi;

    static {
        RefClass.load(NeighboringCellInfo.class, android.telephony.NeighboringCellInfo.class);
    }
}
