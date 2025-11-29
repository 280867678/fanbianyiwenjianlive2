package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6347bm;
import com.xiaomi.push.C6547hi;
import com.xiaomi.push.C6548hj;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6581ip;
import com.xiaomi.push.C6749t;
import com.xiaomi.push.C6754y;
import com.xiaomi.push.EnumC6554hp;
import java.text.SimpleDateFormat;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.xiaomi.push.service.bm */
/* loaded from: classes2.dex */
public class C6699bm {

    /* renamed from: a */
    private static AtomicLong f26005a = new AtomicLong(0);

    /* renamed from: a */
    private static SimpleDateFormat f26004a = new SimpleDateFormat("yyyy/MM/dd");

    /* renamed from: a */
    private static String f26003a = f26004a.format(Long.valueOf(System.currentTimeMillis()));

    /* renamed from: a */
    private static C6570ie m565a(String str, String str2, C6547hi hiVar) {
        return new C6570ie("-1", false).m1251d(str).m1258b(str2).m1261a(C6754y.m400a(C6581ip.m1017a(hiVar))).m1254c(EnumC6554hp.UploadTinyData.f25135a);
    }

    /* renamed from: a */
    public static synchronized String m569a() {
        String str;
        synchronized (C6699bm.class) {
            String format = f26004a.format(Long.valueOf(System.currentTimeMillis()));
            if (!TextUtils.equals(f26003a, format)) {
                f26005a.set(0L);
                f26003a = format;
            }
            str = format + "-" + f26005a.incrementAndGet();
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList<com.xiaomi.push.C6570ie> m564a(java.util.List<com.xiaomi.push.C6548hj> r10, java.lang.String r11, java.lang.String r12, int r13) {
        /*
            r0 = 0
            if (r10 != 0) goto L_0x0009
            java.lang.String r10 = "requests can not be null in TinyDataHelper.transToThriftObj()."
        L_0x0005:
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3163d(r10)
            return r0
        L_0x0009:
            int r1 = r10.size()
            if (r1 != 0) goto L_0x0012
            java.lang.String r10 = "requests.length is 0 in TinyDataHelper.transToThriftObj()."
            goto L_0x0005
        L_0x0012:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.xiaomi.push.hi r2 = new com.xiaomi.push.hi
            r2.<init>()
            r3 = 0
            r4 = r2
            r2 = 0
            r5 = 0
        L_0x0020:
            int r6 = r10.size()
            if (r2 >= r6) goto L_0x00af
            java.lang.Object r6 = r10.get(r2)
            com.xiaomi.push.hj r6 = (com.xiaomi.push.C6548hj) r6
            if (r6 != 0) goto L_0x0030
            goto L_0x00ab
        L_0x0030:
            java.util.Map r7 = r6.m1630a()
            if (r7 == 0) goto L_0x0073
            java.util.Map r7 = r6.m1630a()
            java.lang.String r8 = "item_size"
            boolean r7 = r7.containsKey(r8)
            if (r7 == 0) goto L_0x0073
            java.util.Map r7 = r6.m1630a()
            java.lang.String r8 = "item_size"
            java.lang.Object r7 = r7.get(r8)
            java.lang.String r7 = (java.lang.String) r7
            boolean r8 = android.text.TextUtils.isEmpty(r7)
            if (r8 != 0) goto L_0x0059
            int r7 = java.lang.Integer.parseInt(r7)     // Catch: Exception -> 0x0059
            goto L_0x005a
        L_0x0059:
            r7 = 0
        L_0x005a:
            java.util.Map r8 = r6.m1630a()
            int r8 = r8.size()
            r9 = 1
            if (r8 != r9) goto L_0x0069
            r6.m1622a(r0)
            goto L_0x0074
        L_0x0069:
            java.util.Map r8 = r6.m1630a()
            java.lang.String r9 = "item_size"
            r8.remove(r9)
            goto L_0x0074
        L_0x0073:
            r7 = 0
        L_0x0074:
            if (r7 > 0) goto L_0x007b
            byte[] r7 = com.xiaomi.push.C6581ip.m1017a(r6)
            int r7 = r7.length
        L_0x007b:
            if (r7 <= r13) goto L_0x0096
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "TinyData is too big, ignore upload request item:"
            r7.append(r8)
            java.lang.String r6 = r6.m1610d()
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3163d(r6)
            goto L_0x00ab
        L_0x0096:
            int r8 = r5 + r7
            if (r8 <= r13) goto L_0x00a7
            com.xiaomi.push.ie r4 = m565a(r11, r12, r4)
            r1.add(r4)
            com.xiaomi.push.hi r4 = new com.xiaomi.push.hi
            r4.<init>()
            r5 = 0
        L_0x00a7:
            r4.m1633a(r6)
            int r5 = r5 + r7
        L_0x00ab:
            int r2 = r2 + 1
            goto L_0x0020
        L_0x00af:
            int r10 = r4.m1638a()
            if (r10 == 0) goto L_0x00bc
            com.xiaomi.push.ie r10 = m565a(r11, r12, r4)
            r1.add(r10)
        L_0x00bc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C6699bm.m564a(java.util.List, java.lang.String, java.lang.String, int):java.util.ArrayList");
    }

    /* renamed from: a */
    public static void m568a(Context context, String str, String str2, long j, String str3) {
        C6548hj hjVar = new C6548hj();
        hjVar.m1608d(str);
        hjVar.m1612c(str2);
        hjVar.m1627a(j);
        hjVar.m1616b(str3);
        hjVar.m1624a("push_sdk_channel");
        hjVar.m1601g(context.getPackageName());
        hjVar.m1605e(context.getPackageName());
        hjVar.m1621a(true);
        hjVar.m1617b(System.currentTimeMillis());
        hjVar.m1603f(m569a());
        C6700bn.m562a(context, hjVar);
    }

    /* renamed from: a */
    public static boolean m567a(C6548hj hjVar, boolean z) {
        String str;
        if (hjVar == null) {
            str = "item is null, verfiy ClientUploadDataItem failed.";
        } else if (!z && TextUtils.isEmpty(hjVar.f24926a)) {
            str = "item.channel is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (TextUtils.isEmpty(hjVar.f24933d)) {
            str = "item.category is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (TextUtils.isEmpty(hjVar.f24932c)) {
            str = "item.name is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (!C6347bm.m2520a(hjVar.f24933d)) {
            str = "item.category can only contain ascii char, verfiy ClientUploadDataItem failed.";
        } else if (!C6347bm.m2520a(hjVar.f24932c)) {
            str = "item.name can only contain ascii char, verfiy ClientUploadDataItem failed.";
        } else if (hjVar.f24931b == null || hjVar.f24931b.length() <= 10240) {
            return false;
        } else {
            str = "item.data is too large(" + hjVar.f24931b.length() + "), max size for data is 10240 , verfiy ClientUploadDataItem failed.";
        }
        AbstractC6188c.m3173a(str);
        return true;
    }

    /* renamed from: a */
    public static boolean m566a(String str) {
        return !C6749t.m415b() || "com.miui.hybrid".equals(str);
    }
}
