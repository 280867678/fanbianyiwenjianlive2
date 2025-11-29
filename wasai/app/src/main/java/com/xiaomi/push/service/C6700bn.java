package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6296ac;
import com.xiaomi.push.C6302ai;
import com.xiaomi.push.C6344bj;
import com.xiaomi.push.C6347bm;
import com.xiaomi.push.C6537h;
import com.xiaomi.push.C6548hj;
import com.xiaomi.push.C6581ip;
import com.xiaomi.push.C6617p;
import com.xiaomi.push.C6754y;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.xiaomi.push.service.bn */
/* loaded from: classes2.dex */
public class C6700bn {

    /* renamed from: a */
    public static final Object f26006a = new Object();

    /* renamed from: a */
    public static void m562a(Context context, C6548hj hjVar) {
        if (C6699bm.m566a(hjVar.m1607e())) {
            C6302ai.m2687a(context).m2678a(new RunnableC6701bo(context, hjVar));
        }
    }

    /* renamed from: a */
    public static byte[] m563a(Context context) {
        String a = C6617p.m919a(context).m916a("mipush", "td_key", "");
        if (TextUtils.isEmpty(a)) {
            a = C6347bm.m2522a(20);
            C6617p.m919a(context).m915a("mipush", "td_key", a);
        }
        return m561a(a);
    }

    /* renamed from: a */
    private static byte[] m561a(String str) {
        byte[] copyOf = Arrays.copyOf(C6344bj.m2533a(str), 16);
        copyOf[0] = 68;
        copyOf[15] = 84;
        return copyOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* renamed from: c */
    public static void m559c(Context context, C6548hj hjVar) {
        Throwable th;
        String str;
        Exception e;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        String str2;
        BufferedOutputStream a = m563a(context);
        try {
            try {
                byte[] b = C6537h.m1666b(a, C6581ip.m1017a(hjVar));
                if (b != null && b.length >= 1) {
                    if (b.length > 10240) {
                        str2 = "TinyData write to cache file failed case too much data content item:" + hjVar.m1610d() + "  ts:" + System.currentTimeMillis();
                        AbstractC6188c.m3173a(str2);
                        C6754y.m407a((Closeable) null);
                        C6754y.m407a((Closeable) null);
                    }
                    BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(new FileOutputStream(new File(context.getFilesDir(), "tiny_data.data"), true));
                    try {
                        bufferedOutputStream3.write(C6296ac.m2696a(b.length));
                        bufferedOutputStream3.write(b);
                        bufferedOutputStream3.flush();
                        C6754y.m407a((Closeable) null);
                        C6754y.m407a(bufferedOutputStream3);
                        return;
                    } catch (IOException e2) {
                        e = e2;
                        bufferedOutputStream = bufferedOutputStream3;
                        str = "TinyData write to cache file failed cause io exception item:" + hjVar.m1610d();
                        a = bufferedOutputStream;
                        AbstractC6188c.m3171a(str, e);
                        C6754y.m407a((Closeable) null);
                        C6754y.m407a((Closeable) a);
                        return;
                    } catch (Exception e3) {
                        e = e3;
                        bufferedOutputStream2 = bufferedOutputStream3;
                        str = "TinyData write to cache file  failed item:" + hjVar.m1610d();
                        a = bufferedOutputStream2;
                        AbstractC6188c.m3171a(str, e);
                        C6754y.m407a((Closeable) null);
                        C6754y.m407a((Closeable) a);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        a = bufferedOutputStream3;
                        C6754y.m407a((Closeable) null);
                        C6754y.m407a((Closeable) a);
                        throw th;
                    }
                }
                str2 = "TinyData write to cache file failed case encryption fail item:" + hjVar.m1610d() + "  ts:" + System.currentTimeMillis();
                AbstractC6188c.m3173a(str2);
                C6754y.m407a((Closeable) null);
                C6754y.m407a((Closeable) null);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e4) {
            e = e4;
            bufferedOutputStream = null;
        } catch (Exception e5) {
            e = e5;
            bufferedOutputStream2 = null;
        } catch (Throwable th4) {
            th = th4;
            a = 0;
        }
    }
}
