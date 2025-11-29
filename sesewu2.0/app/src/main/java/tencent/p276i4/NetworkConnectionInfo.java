package tencent.p276i4;

import android.util.SparseArray;
import com.google.auto.value.AutoValue;

@AutoValue
/* renamed from: tencent.i4.t */
/* loaded from: classes.dex */
public abstract class NetworkConnectionInfo {

    /* compiled from: NetworkConnectionInfo.java */
    /* renamed from: tencent.i4.t$a */
    /* loaded from: classes.dex */
    public enum EnumC2369a {
        UNKNOWN_MOBILE_SUBTYPE(0),
        GPRS(1),
        EDGE(2),
        UMTS(3),
        CDMA(4),
        EVDO_0(5),
        EVDO_A(6),
        RTT(7),
        HSDPA(8),
        HSUPA(9),
        HSPA(10),
        IDEN(11),
        EVDO_B(12),
        LTE(13),
        EHRPD(14),
        HSPAP(15),
        GSM(16),
        TD_SCDMA(17),
        IWLAN(18),
        LTE_CA(19),
        COMBINED(100);
        

        /* renamed from: v */
        public static final SparseArray<EnumC2369a> f10611v;
        private final int value;

        static {
            EnumC2369a aVar = UNKNOWN_MOBILE_SUBTYPE;
            EnumC2369a aVar2 = GPRS;
            EnumC2369a aVar3 = EDGE;
            EnumC2369a aVar4 = UMTS;
            EnumC2369a aVar5 = CDMA;
            EnumC2369a aVar6 = EVDO_0;
            EnumC2369a aVar7 = EVDO_A;
            EnumC2369a aVar8 = RTT;
            EnumC2369a aVar9 = HSDPA;
            EnumC2369a aVar10 = HSUPA;
            EnumC2369a aVar11 = HSPA;
            EnumC2369a aVar12 = IDEN;
            EnumC2369a aVar13 = EVDO_B;
            EnumC2369a aVar14 = LTE;
            EnumC2369a aVar15 = EHRPD;
            EnumC2369a aVar16 = HSPAP;
            EnumC2369a aVar17 = GSM;
            EnumC2369a aVar18 = TD_SCDMA;
            EnumC2369a aVar19 = IWLAN;
            EnumC2369a aVar20 = LTE_CA;
            SparseArray<EnumC2369a> sparseArray = new SparseArray<>();
            f10611v = sparseArray;
            sparseArray.put(0, aVar);
            sparseArray.put(1, aVar2);
            sparseArray.put(2, aVar3);
            sparseArray.put(3, aVar4);
            sparseArray.put(4, aVar5);
            sparseArray.put(5, aVar6);
            sparseArray.put(6, aVar7);
            sparseArray.put(7, aVar8);
            sparseArray.put(8, aVar9);
            sparseArray.put(9, aVar10);
            sparseArray.put(10, aVar11);
            sparseArray.put(11, aVar12);
            sparseArray.put(12, aVar13);
            sparseArray.put(13, aVar14);
            sparseArray.put(14, aVar15);
            sparseArray.put(15, aVar16);
            sparseArray.put(16, aVar17);
            sparseArray.put(17, aVar18);
            sparseArray.put(18, aVar19);
            sparseArray.put(19, aVar20);
        }

        EnumC2369a(int i) {
            this.value = i;
        }

        /* renamed from: a */
        public int m8166a() {
            return this.value;
        }
    }

    /* compiled from: NetworkConnectionInfo.java */
    /* renamed from: tencent.i4.t$b */
    /* loaded from: classes.dex */
    public enum EnumC2370b {
        MOBILE(0),
        WIFI(1),
        MOBILE_MMS(2),
        MOBILE_SUPL(3),
        MOBILE_DUN(4),
        MOBILE_HIPRI(5),
        WIMAX(6),
        BLUETOOTH(7),
        DUMMY(8),
        ETHERNET(9),
        MOBILE_FOTA(10),
        MOBILE_IMS(11),
        MOBILE_CBS(12),
        WIFI_P2P(13),
        MOBILE_IA(14),
        MOBILE_EMERGENCY(15),
        PROXY(16),
        VPN(17),
        NONE(-1);
        

        /* renamed from: t */
        public static final SparseArray<EnumC2370b> f10632t;
        private final int value;

        static {
            EnumC2370b bVar = MOBILE;
            EnumC2370b bVar2 = WIFI;
            EnumC2370b bVar3 = MOBILE_MMS;
            EnumC2370b bVar4 = MOBILE_SUPL;
            EnumC2370b bVar5 = MOBILE_DUN;
            EnumC2370b bVar6 = MOBILE_HIPRI;
            EnumC2370b bVar7 = WIMAX;
            EnumC2370b bVar8 = BLUETOOTH;
            EnumC2370b bVar9 = DUMMY;
            EnumC2370b bVar10 = ETHERNET;
            EnumC2370b bVar11 = MOBILE_FOTA;
            EnumC2370b bVar12 = MOBILE_IMS;
            EnumC2370b bVar13 = MOBILE_CBS;
            EnumC2370b bVar14 = WIFI_P2P;
            EnumC2370b bVar15 = MOBILE_IA;
            EnumC2370b bVar16 = MOBILE_EMERGENCY;
            EnumC2370b bVar17 = PROXY;
            EnumC2370b bVar18 = VPN;
            EnumC2370b bVar19 = NONE;
            SparseArray<EnumC2370b> sparseArray = new SparseArray<>();
            f10632t = sparseArray;
            sparseArray.put(0, bVar);
            sparseArray.put(1, bVar2);
            sparseArray.put(2, bVar3);
            sparseArray.put(3, bVar4);
            sparseArray.put(4, bVar5);
            sparseArray.put(5, bVar6);
            sparseArray.put(6, bVar7);
            sparseArray.put(7, bVar8);
            sparseArray.put(8, bVar9);
            sparseArray.put(9, bVar10);
            sparseArray.put(10, bVar11);
            sparseArray.put(11, bVar12);
            sparseArray.put(12, bVar13);
            sparseArray.put(13, bVar14);
            sparseArray.put(14, bVar15);
            sparseArray.put(15, bVar16);
            sparseArray.put(16, bVar17);
            sparseArray.put(17, bVar18);
            sparseArray.put(-1, bVar19);
        }

        EnumC2370b(int i) {
            this.value = i;
        }

        /* renamed from: a */
        public int m8165a() {
            return this.value;
        }
    }

    /* renamed from: a */
    public abstract EnumC2369a mo8168a();

    /* renamed from: b */
    public abstract EnumC2370b mo8167b();
}
