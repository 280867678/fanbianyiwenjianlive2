package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16797ap;
import com.xiaomi.push.C16800as;
import com.xiaomi.push.C16948f;
import com.xiaomi.push.C16993gi;
import com.xiaomi.push.C17001gp;
import com.xiaomi.push.C17026hj;
import com.xiaomi.push.C17069iy;
import com.xiaomi.push.C17083jk;
import com.xiaomi.push.C17088m;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.xiaomi.push.service.ap */
/* loaded from: classes3.dex */
public class C17139ap {

    /* renamed from: a */
    public static final Object f54605a = new Object();

    /* renamed from: a */
    public static void m19417a(Context context, C17026hj hjVar) {
        if (C17138ao.m19421a(hjVar.m20273e())) {
            C17088m.m19613a(context).m19607a(new RunnableC17140aq(context, hjVar));
        }
    }

    /* renamed from: a */
    public static byte[] m19418a(Context context) {
        String b = C17069iy.m19659a(context).m19655b("mipush", "td_key", "");
        if (TextUtils.isEmpty(b)) {
            b = C16800as.m21355a(20);
            C17069iy.m19659a(context).m19656a("mipush", "td_key", b);
        }
        return m19416a(b);
    }

    /* renamed from: a */
    private static byte[] m19416a(String str) {
        byte[] copyOf = Arrays.copyOf(C16797ap.m21361c(str), 16);
        copyOf[0] = 68;
        copyOf[15] = 84;
        return copyOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* renamed from: c */
    public static void m19414c(Context context, C17026hj hjVar) {
        Throwable th;
        String str;
        Exception e;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        String str2;
        BufferedOutputStream a = m19418a(context);
        try {
            try {
                byte[] b = C16993gi.m20403b(a, C17001gp.m20341a(hjVar));
                if (b != null && b.length >= 1) {
                    if (b.length > 10240) {
                        str2 = "TinyData write to cache file failed case too much data content item:" + hjVar.m20276d() + "  ts:" + System.currentTimeMillis();
                        AbstractC16662c.m22023a(str2);
                        C17083jk.m19626a((Closeable) null);
                        C17083jk.m19626a((Closeable) null);
                    }
                    BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(new FileOutputStream(new File(context.getFilesDir(), "tiny_data.data"), true));
                    try {
                        bufferedOutputStream3.write(C16948f.m20587a(b.length));
                        bufferedOutputStream3.write(b);
                        bufferedOutputStream3.flush();
                        C17083jk.m19626a((Closeable) null);
                        C17083jk.m19626a(bufferedOutputStream3);
                        return;
                    } catch (IOException e2) {
                        e = e2;
                        bufferedOutputStream = bufferedOutputStream3;
                        str = "TinyData write to cache file failed cause io exception item:" + hjVar.m20276d();
                        a = bufferedOutputStream;
                        AbstractC16662c.m22021a(str, e);
                        C17083jk.m19626a((Closeable) null);
                        C17083jk.m19626a((Closeable) a);
                        return;
                    } catch (Exception e3) {
                        e = e3;
                        bufferedOutputStream2 = bufferedOutputStream3;
                        str = "TinyData write to cache file  failed item:" + hjVar.m20276d();
                        a = bufferedOutputStream2;
                        AbstractC16662c.m22021a(str, e);
                        C17083jk.m19626a((Closeable) null);
                        C17083jk.m19626a((Closeable) a);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        a = bufferedOutputStream3;
                        C17083jk.m19626a((Closeable) null);
                        C17083jk.m19626a((Closeable) a);
                        throw th;
                    }
                }
                str2 = "TinyData write to cache file failed case encryption fail item:" + hjVar.m20276d() + "  ts:" + System.currentTimeMillis();
                AbstractC16662c.m22023a(str2);
                C17083jk.m19626a((Closeable) null);
                C17083jk.m19626a((Closeable) null);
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
