package mirror.android.telephony;

import android.annotation.TargetApi;
import android.telephony.CellIdentityCdma;
import android.telephony.CellSignalStrengthCdma;
import mirror.RefClass;
import mirror.RefConstructor;
import mirror.RefObject;

@TargetApi(17)
/* loaded from: classes.dex */
public class CellInfoCdma {
    public static Class<?> TYPE = android.telephony.CellInfoCdma.class;
    public static RefConstructor<android.telephony.CellInfoCdma> ctor;
    public static RefObject<CellIdentityCdma> mCellIdentityCdma;
    public static RefObject<CellSignalStrengthCdma> mCellSignalStrengthCdma;

    static {
        RefClass.load(CellInfoCdma.class, android.telephony.CellInfoCdma.class);
    }
}
