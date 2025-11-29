package mirror.android.telephony;

import android.annotation.TargetApi;
import mirror.RefClass;
import mirror.RefConstructor;
import mirror.RefInt;

@TargetApi(17)
/* loaded from: classes.dex */
public class CellIdentityCdma {
    public static Class<?> TYPE = android.telephony.CellIdentityCdma.class;
    public static RefConstructor<android.telephony.CellIdentityCdma> ctor;
    public static RefInt mBasestationId;
    public static RefInt mNetworkId;
    public static RefInt mSystemId;

    static {
        RefClass.load(CellIdentityCdma.class, android.telephony.CellIdentityCdma.class);
    }
}
