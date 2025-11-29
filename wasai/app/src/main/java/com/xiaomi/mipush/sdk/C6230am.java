package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6297ad;
import com.xiaomi.push.C6302ai;
import com.xiaomi.push.C6347bm;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.EnumC6549hk;
import com.xiaomi.push.service.C6665aq;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* renamed from: com.xiaomi.mipush.sdk.am */
/* loaded from: classes2.dex */
public class C6230am {
    /* renamed from: a */
    public static void m2974a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        long j = sharedPreferences.getLong("last_sync_info", -1L);
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        long a = C6665aq.m676a(context).m679a(EnumC6549hk.SyncInfoFrequency.m1596a(), 1209600);
        if (j != -1) {
            if (Math.abs(currentTimeMillis - j) > a) {
                m2972a(context, true);
            } else {
                return;
            }
        }
        sharedPreferences.edit().putLong("last_sync_info", currentTimeMillis).commit();
    }

    /* renamed from: a */
    public static void m2973a(Context context, C6570ie ieVar) {
        AbstractC6188c.m3173a("need to update local info with: " + ieVar.m1273a());
        String str = ieVar.m1273a().get("accept_time");
        if (str != null) {
            AbstractC6266g.m2808w(context);
            String[] split = str.split("-");
            if (split.length == 2) {
                AbstractC6266g.m2828f(context, split[0], split[1]);
                if (!"00:00".equals(split[0]) || !"00:00".equals(split[1])) {
                    C6232ao.m2965a(context).m2960a(false);
                } else {
                    C6232ao.m2965a(context).m2960a(true);
                }
            }
        }
        String str2 = ieVar.m1273a().get("aliases");
        if (str2 != null) {
            AbstractC6266g.m2811t(context);
            if (!"".equals(str2)) {
                for (String str3 : str2.split(",")) {
                    AbstractC6266g.m2856a(context, str3);
                }
            }
        }
        String str4 = ieVar.m1273a().get("topics");
        if (str4 != null) {
            AbstractC6266g.m2809v(context);
            if (!"".equals(str4)) {
                for (String str5 : str4.split(",")) {
                    AbstractC6266g.m2832e(context, str5);
                }
            }
        }
        String str6 = ieVar.m1273a().get("user_accounts");
        if (str6 != null) {
            AbstractC6266g.m2810u(context);
            if (!"".equals(str6)) {
                for (String str7 : str6.split(",")) {
                    AbstractC6266g.m2839c(context, str7);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m2972a(Context context, boolean z) {
        C6302ai.m2687a(context).m2678a(new RunnableC6231an(context, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static String m2969c(List<String> list) {
        String a = C6347bm.m2521a(m2968d(list));
        return (TextUtils.isEmpty(a) || a.length() <= 4) ? "" : a.substring(0, 4).toLowerCase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static String m2968d(List<String> list) {
        if (C6297ad.m2694a(list)) {
            return "";
        }
        ArrayList<String> arrayList = new ArrayList(list);
        Collections.sort(arrayList, Collator.getInstance(Locale.CHINA));
        String str = "";
        for (String str2 : arrayList) {
            if (!TextUtils.isEmpty(str)) {
                str = str + ",";
            }
            str = str + str2;
        }
        return str;
    }
}
