package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16800as;
import com.xiaomi.push.C17016h;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.C17088m;
import com.xiaomi.push.EnumC17027hk;
import com.xiaomi.push.service.C17219s;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* renamed from: com.xiaomi.mipush.sdk.ar */
/* loaded from: classes3.dex */
public class C16709ar {
    /* renamed from: a */
    public static void m21793a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        long j = sharedPreferences.getLong("last_sync_info", -1L);
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        long a = C17219s.m19098a(context).m19101a(EnumC17027hk.SyncInfoFrequency.m20262a(), 1209600);
        if (j != -1) {
            if (Math.abs(currentTimeMillis - j) > a) {
                m21791a(context, true);
            } else {
                return;
            }
        }
        sharedPreferences.edit().putLong("last_sync_info", currentTimeMillis).commit();
    }

    /* renamed from: a */
    public static void m21792a(Context context, C17048ie ieVar) {
        AbstractC16662c.m22023a("need to update local info with: " + ieVar.m19977a());
        String str = ieVar.m19977a().get(C16737c.f52592h);
        if (str != null) {
            AbstractC16744j.m21569x(context);
            String[] split = str.split(C16737c.f52603s);
            if (split.length == 2) {
                AbstractC16744j.m21588i(context, split[0], split[1]);
                if (!"00:00".equals(split[0]) || !"00:00".equals(split[1])) {
                    C16712au.m21784a(context).m21779a(false);
                } else {
                    C16712au.m21784a(context).m21779a(true);
                }
            }
        }
        String str2 = ieVar.m19977a().get(C16737c.f52594j);
        if (str2 != null) {
            AbstractC16744j.m21572u(context);
            if (!"".equals(str2)) {
                for (String str3 : str2.split(C16737c.f52602r)) {
                    AbstractC16744j.m21604d(context, str3);
                }
            }
        }
        String str4 = ieVar.m19977a().get("topics");
        if (str4 != null) {
            AbstractC16744j.m21570w(context);
            if (!"".equals(str4)) {
                for (String str5 : str4.split(C16737c.f52602r)) {
                    AbstractC16744j.m21592h(context, str5);
                }
            }
        }
        String str6 = ieVar.m19977a().get(C16737c.f52598n);
        if (str6 != null) {
            AbstractC16744j.m21571v(context);
            if (!"".equals(str6)) {
                for (String str7 : str6.split(C16737c.f52602r)) {
                    AbstractC16744j.m21598f(context, str7);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m21791a(Context context, boolean z) {
        C17088m.m19613a(context).m19607a(new RunnableC16710as(context, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static String m21788c(List<String> list) {
        String a = C16800as.m21354a(m21787d(list));
        return (TextUtils.isEmpty(a) || a.length() <= 4) ? "" : a.substring(0, 4).toLowerCase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static String m21787d(List<String> list) {
        String str = "";
        if (C17016h.m20313a(list)) {
            return str;
        }
        ArrayList<String> arrayList = new ArrayList(list);
        Collections.sort(arrayList, Collator.getInstance(Locale.CHINA));
        for (String str2 : arrayList) {
            if (!TextUtils.isEmpty(str)) {
                str = str + C16737c.f52602r;
            }
            str = str + str2;
        }
        return str;
    }
}
