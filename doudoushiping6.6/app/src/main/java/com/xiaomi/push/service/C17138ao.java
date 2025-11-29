package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16800as;
import com.xiaomi.push.C17001gp;
import com.xiaomi.push.C17025hi;
import com.xiaomi.push.C17026hj;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.C17076je;
import com.xiaomi.push.C17083jk;
import com.xiaomi.push.EnumC17032hp;
import java.text.SimpleDateFormat;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.xiaomi.push.service.ao */
/* loaded from: classes3.dex */
public class C17138ao {

    /* renamed from: a */
    private static AtomicLong f54602a = new AtomicLong(0);

    /* renamed from: b */
    private static SimpleDateFormat f54603b = new SimpleDateFormat("yyyy/MM/dd");

    /* renamed from: c */
    private static String f54604c = f54603b.format(Long.valueOf(System.currentTimeMillis()));

    /* renamed from: a */
    private static C17048ie m19420a(String str, String str2, C17025hi hiVar) {
        return new C17048ie("-1", false).m19955d(str).m19962b(str2).m19965a(C17083jk.m19621a(C17001gp.m20341a(hiVar))).m19958c(EnumC17032hp.UploadTinyData.f53842a);
    }

    /* renamed from: a */
    public static synchronized String m19424a() {
        String str;
        synchronized (C17138ao.class) {
            String format = f54603b.format(Long.valueOf(System.currentTimeMillis()));
            if (!TextUtils.equals(f54604c, format)) {
                f54602a.set(0L);
                f54604c = format;
            }
            str = format + C16737c.f52603s + f54602a.incrementAndGet();
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList<com.xiaomi.push.C17048ie> m19419a(java.util.List<com.xiaomi.push.C17026hj> r11, java.lang.String r12, java.lang.String r13, int r14) {
        /*
            r0 = 0
            if (r11 != 0) goto L9
            java.lang.String r11 = "requests can not be null in TinyDataHelper.transToThriftObj()."
        L5:
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22013d(r11)
            return r0
        L9:
            int r1 = r11.size()
            if (r1 != 0) goto L12
            java.lang.String r11 = "requests.length is 0 in TinyDataHelper.transToThriftObj()."
            goto L5
        L12:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.xiaomi.push.hi r2 = new com.xiaomi.push.hi
            r2.<init>()
            r3 = 0
            r4 = r2
            r2 = 0
            r5 = 0
        L20:
            int r6 = r11.size()
            if (r2 >= r6) goto Lab
            java.lang.Object r6 = r11.get(r2)
            com.xiaomi.push.hj r6 = (com.xiaomi.push.C17026hj) r6
            if (r6 != 0) goto L30
            goto La7
        L30:
            java.util.Map r7 = r6.m20296a()
            if (r7 == 0) goto L6f
            java.util.Map r7 = r6.m20296a()
            java.lang.String r8 = "item_size"
            boolean r7 = r7.containsKey(r8)
            if (r7 == 0) goto L6f
            java.util.Map r7 = r6.m20296a()
            java.lang.Object r7 = r7.get(r8)
            java.lang.String r7 = (java.lang.String) r7
            boolean r9 = android.text.TextUtils.isEmpty(r7)
            if (r9 != 0) goto L57
            int r7 = java.lang.Integer.parseInt(r7)     // Catch: java.lang.Exception -> L57
            goto L58
        L57:
            r7 = 0
        L58:
            java.util.Map r9 = r6.m20296a()
            int r9 = r9.size()
            r10 = 1
            if (r9 != r10) goto L67
            r6.m20288a(r0)
            goto L70
        L67:
            java.util.Map r9 = r6.m20296a()
            r9.remove(r8)
            goto L70
        L6f:
            r7 = 0
        L70:
            if (r7 > 0) goto L77
            byte[] r7 = com.xiaomi.push.C17001gp.m20341a(r6)
            int r7 = r7.length
        L77:
            if (r7 <= r14) goto L92
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "TinyData is too big, ignore upload request item:"
            r7.append(r8)
            java.lang.String r6 = r6.m20276d()
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22013d(r6)
            goto La7
        L92:
            int r8 = r5 + r7
            if (r8 <= r14) goto La3
            com.xiaomi.push.ie r4 = m19420a(r12, r13, r4)
            r1.add(r4)
            com.xiaomi.push.hi r4 = new com.xiaomi.push.hi
            r4.<init>()
            r5 = 0
        La3:
            r4.m20299a(r6)
            int r5 = r5 + r7
        La7:
            int r2 = r2 + 1
            goto L20
        Lab:
            int r11 = r4.m20304a()
            if (r11 == 0) goto Lb8
            com.xiaomi.push.ie r11 = m19420a(r12, r13, r4)
            r1.add(r11)
        Lb8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C17138ao.m19419a(java.util.List, java.lang.String, java.lang.String, int):java.util.ArrayList");
    }

    /* renamed from: a */
    public static void m19423a(Context context, String str, String str2, long j, String str3) {
        C17026hj hjVar = new C17026hj();
        hjVar.m20274d(str);
        hjVar.m20278c(str2);
        hjVar.m20293a(j);
        hjVar.m20282b(str3);
        hjVar.m20290a("push_sdk_channel");
        hjVar.m20267g(context.getPackageName());
        hjVar.m20271e(context.getPackageName());
        hjVar.m20287a(true);
        hjVar.m20283b(System.currentTimeMillis());
        hjVar.m20269f(m19424a());
        C17139ap.m19417a(context, hjVar);
    }

    /* renamed from: a */
    public static boolean m19422a(C17026hj hjVar, boolean z) {
        String str;
        if (hjVar == null) {
            str = "item is null, verfiy ClientUploadDataItem failed.";
        } else if (!z && TextUtils.isEmpty(hjVar.f53633a)) {
            str = "item.channel is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (TextUtils.isEmpty(hjVar.f53640d)) {
            str = "item.category is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (TextUtils.isEmpty(hjVar.f53639c)) {
            str = "item.name is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (!C16800as.m21345d(hjVar.f53640d)) {
            str = "item.category can only contain ascii char, verfiy ClientUploadDataItem failed.";
        } else if (!C16800as.m21345d(hjVar.f53639c)) {
            str = "item.name can only contain ascii char, verfiy ClientUploadDataItem failed.";
        } else if (hjVar.f53638b == null || hjVar.f53638b.length() <= 10240) {
            return false;
        } else {
            str = "item.data is too large(" + hjVar.f53638b.length() + "), max size for data is 10240 , verfiy ClientUploadDataItem failed.";
        }
        AbstractC16662c.m22023a(str);
        return true;
    }

    /* renamed from: a */
    public static boolean m19421a(String str) {
        return !C17076je.m19642d() || C16737c.f52604t.equals(str);
    }
}
