package com.umeng.commonsdk.config;

import android.content.Context;
import android.util.Pair;
import com.umeng.commonsdk.config.FieldTable;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class FieldManager {

    /* renamed from: a */
    private static final String f3908a = "cfgfield";

    /* renamed from: b */
    private static CollectController f3909b = CollectController.m11002a();

    /* renamed from: com.umeng.commonsdk.config.FieldManager$a */
    /* loaded from: classes.dex */
    public static class C0658a {

        /* renamed from: a */
        private static final FieldManager f3910a = new FieldManager();

        private C0658a() {
        }
    }

    /* renamed from: a */
    public static FieldManager m11012a() {
        return C0658a.f3910a;
    }

    public static boolean allow(String str) {
        return CollectController.m11001a(str);
    }

    private FieldManager() {
    }

    /* renamed from: a */
    public void m11011a(Context context) {
        String str;
        String[] strArr = {FieldTable.EnumC0661a.class.getName(), FieldTable.EnumC0662b.class.getName(), FieldTable.EnumC0663c.class.getName(), FieldTable.EnumC0664d.class.getName()};
        String str2 = "1001@1073741823,536870911,262143,2047";
        Pair<Long, String> a = m11010a(UMEnvelopeBuild.imprintProperty(context, f3908a, str2));
        if (((Long) a.first).longValue() > 1000 && (str = (String) a.second) != null && str.length() > 0) {
            str2 = str;
        }
        String[] split = str2.split(",");
        int length = split.length;
        if (length > 0) {
            ArrayList arrayList = new ArrayList();
            SensitiveFieldHandler gVar = new SensitiveFieldHandler();
            for (int i = 0; i < length; i++) {
                arrayList.add(gVar);
                ((IConfigHandler) arrayList.get(i)).mo10996a(split[i], f3909b, FieldTable.m10998b(strArr[i]));
            }
        }
    }

    /* renamed from: a */
    private static Pair<Long, String> m11010a(String str) {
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
