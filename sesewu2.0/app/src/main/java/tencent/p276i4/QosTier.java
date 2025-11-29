package tencent.p276i4;

import android.util.SparseArray;

/* renamed from: tencent.i4.u */
/* loaded from: classes.dex */
public enum QosTier {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4),
    UNRECOGNIZED(-1);
    

    /* renamed from: g */
    public static final SparseArray<QosTier> f10640g;
    private final int value;

    static {
        QosTier uVar = DEFAULT;
        QosTier uVar2 = UNMETERED_ONLY;
        QosTier uVar3 = UNMETERED_OR_DAILY;
        QosTier uVar4 = FAST_IF_RADIO_AWAKE;
        QosTier uVar5 = NEVER;
        QosTier uVar6 = UNRECOGNIZED;
        SparseArray<QosTier> sparseArray = new SparseArray<>();
        f10640g = sparseArray;
        sparseArray.put(0, uVar);
        sparseArray.put(1, uVar2);
        sparseArray.put(2, uVar3);
        sparseArray.put(3, uVar4);
        sparseArray.put(4, uVar5);
        sparseArray.put(-1, uVar6);
    }

    QosTier(int i) {
        this.value = i;
    }
}
