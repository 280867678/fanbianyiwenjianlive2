package f.c.e;

import android.content.Context;
import f.b.c.e;
import java.util.Set;

/* compiled from: MtopFeatureManager.java */
/* loaded from: classes.dex */
public final class c {

    /* compiled from: MtopFeatureManager.java */
    /* loaded from: classes.dex */
    public enum a {
        SUPPORT_RELATIVE_URL(1),
        UNIT_INFO_FEATURE(2),
        DISABLE_WHITEBOX_SIGN(3),
        SUPPORT_UTDID_UNIT(4),
        DISABLE_X_COMMAND(5),
        SUPPORT_OPEN_ACCOUNT(6);
        

        /* renamed from: a  reason: collision with root package name */
        long f11553a;

        a(long j2) {
            this.f11553a = j2;
        }

        public final long a() {
            return this.f11553a;
        }
    }

    public static long a(int i2) {
        if (i2 <= 0) {
            return 0L;
        }
        return 1 << (i2 - 1);
    }

    public static long a(f.c.g.a aVar) {
        if (aVar == null) {
            aVar = f.c.g.a.a((Context) null);
        }
        long j2 = 0;
        try {
            for (Integer num : aVar.e().E) {
                j2 |= a(num.intValue());
            }
        } catch (Exception e2) {
            e.e("mtopsdk.MtopFeatureManager", aVar.d() + " [getMtopTotalFeatures] get mtop total features error.---" + e2.toString());
        }
        return j2;
    }

    public static int a(a aVar) {
        if (aVar == null) {
            return 0;
        }
        switch (b.f11551a[aVar.ordinal()]) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            default:
                return 0;
        }
    }

    public static void a(f.c.g.a aVar, int i2, boolean z) {
        if (aVar == null) {
            aVar = f.c.g.a.a((Context) null);
        }
        Set<Integer> set = aVar.e().E;
        if (z) {
            set.add(Integer.valueOf(i2));
        } else {
            set.remove(Integer.valueOf(i2));
        }
        if (e.a(e.a.InfoEnable)) {
            e.c("mtopsdk.MtopFeatureManager", aVar.d() + " [setMtopFeatureFlag] set feature=" + i2 + " , openFlag=" + z);
        }
    }
}
