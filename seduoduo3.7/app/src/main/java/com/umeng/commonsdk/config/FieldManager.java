package com.umeng.commonsdk.config;

import android.content.Context;
import android.util.Pair;
import com.umeng.commonsdk.config.FieldTable;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class FieldManager {

    /* renamed from: a */
    public static CollectController f34303a = CollectController.m7125a();

    /* renamed from: com.umeng.commonsdk.config.FieldManager$a */
    /* loaded from: classes2.dex */
    private static class C4993a {

        /* renamed from: a */
        public static final FieldManager f34304a = new FieldManager();
    }

    /* renamed from: a */
    public static FieldManager m7131a() {
        return C4993a.f34304a;
    }

    /* renamed from: b */
    public static boolean m7128b(String str) {
        CollectController bVar = f34303a;
        return CollectController.m7124a(str);
    }

    public FieldManager() {
    }

    /* renamed from: a */
    public void m7130a(Context context) {
        String str;
        String[] strArr = {FieldTable.EnumC4996a.class.getName(), FieldTable.EnumC4997b.class.getName(), FieldTable.EnumC4998c.class.getName(), FieldTable.EnumC4999d.class.getName()};
        Pair<Long, String> a = m7129a(UMEnvelopeBuild.m7100a(context, "cfgfield", "1001@1073741823,536870911,262143,2047"));
        if (((Long) a.first).longValue() <= 1000 || (str = (String) a.second) == null || str.length() <= 0) {
            str = "1001@1073741823,536870911,262143,2047";
        }
        String[] split = str.split(",");
        int length = split.length;
        if (length > 0) {
            ArrayList arrayList = new ArrayList();
            SensitiveFieldHandler gVar = new SensitiveFieldHandler();
            for (int i = 0; i < length; i++) {
                arrayList.add(gVar);
                ((IConfigHandler) arrayList.get(i)).mo7119a(split[i], f34303a, FieldTable.m7120b(strArr[i]));
            }
        }
    }

    /* renamed from: a */
    public static Pair<Long, String> m7129a(String str) {
        Pair<Long, String> pair = new Pair<>(-1L, null);
        if (str != null && str.length() >= 2) {
            String[] split = str.split("@");
            if (split.length < 2) {
                return pair;
            }
            try {
                long parseLong = Long.parseLong(split[0]);
                return new Pair<>(Long.valueOf(parseLong), split[1]);
            } catch (Throwable unused) {
            }
        }
        return pair;
    }
}
