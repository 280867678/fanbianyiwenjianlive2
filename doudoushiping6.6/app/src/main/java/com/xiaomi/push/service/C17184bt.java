package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.util.Pair;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16973fw;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.xiaomi.push.service.bt */
/* loaded from: classes5.dex */
public class C17184bt {

    /* renamed from: a */
    private static final Map<String, byte[]> f54726a = new HashMap();

    /* renamed from: b */
    private static ArrayList<Pair<String, byte[]>> f54727b = new ArrayList<>();

    /* renamed from: a */
    public static void m19285a(Context context, int i, String str) {
        synchronized (f54726a) {
            for (String str2 : f54726a.keySet()) {
                m19284a(context, str2, f54726a.get(str2), i, str);
            }
            f54726a.clear();
        }
    }

    /* renamed from: a */
    public static void m19284a(Context context, String str, byte[] bArr, int i, String str2) {
        Intent intent = new Intent("com.xiaomi.mipush.ERROR");
        intent.setPackage(str);
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mipush_error_code", i);
        intent.putExtra("mipush_error_msg", str2);
        context.sendBroadcast(intent, C17194cc.m19250a(str));
    }

    /* renamed from: a */
    public static void m19283a(XMPushService xMPushService) {
        try {
            synchronized (f54726a) {
                for (String str : f54726a.keySet()) {
                    C17194cc.m19253a(xMPushService, str, f54726a.get(str));
                }
                f54726a.clear();
            }
        } catch (C16973fw e) {
            AbstractC16662c.m22013d("fail to deal with pending register request. " + e);
            xMPushService.m19583a(10, e);
        }
    }

    /* renamed from: a */
    public static void m19282a(String str, byte[] bArr) {
        synchronized (f54726a) {
            f54726a.put(str, bArr);
        }
    }

    /* renamed from: b */
    public static void m19281b(XMPushService xMPushService) {
        ArrayList<Pair<String, byte[]>> arrayList;
        try {
            synchronized (f54727b) {
                arrayList = f54727b;
                f54727b = new ArrayList<>();
            }
            boolean z = Thread.currentThread() == Looper.getMainLooper().getThread();
            Iterator<Pair<String, byte[]>> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Pair<String, byte[]> next = it2.next();
                C17194cc.m19253a(xMPushService, (String) next.first, (byte[]) next.second);
                if (!z) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        } catch (C16973fw e) {
            AbstractC16662c.m22013d("meet error when process pending message. " + e);
            xMPushService.m19583a(10, e);
        }
    }

    /* renamed from: b */
    public static void m19280b(String str, byte[] bArr) {
        synchronized (f54727b) {
            f54727b.add(new Pair<>(str, bArr));
            if (f54727b.size() > 50) {
                f54727b.remove(0);
            }
        }
    }
}
