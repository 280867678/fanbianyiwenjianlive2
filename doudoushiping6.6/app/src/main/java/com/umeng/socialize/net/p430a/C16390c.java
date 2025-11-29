package com.umeng.socialize.net.p430a;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alipay.sdk.util.C2794j;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.media.UMediaObject;
import com.umeng.socialize.net.base.C16394a;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.net.dplus.C16402b;
import com.umeng.socialize.net.utils.URequest;
import com.umeng.socialize.p429g.C16337a;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16505d;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.umeng.socialize.net.a.c */
/* loaded from: classes5.dex */
public final class C16390c {

    /* renamed from: a */
    private static C16394a f51244a = new C16394a();

    /* renamed from: b */
    private static ExecutorService f51245b = Executors.newCachedThreadPool();

    /* renamed from: a */
    public static void m22990a(final Context context, final String str, String str2, final UMediaObject uMediaObject) {
        if (uMediaObject != null) {
            m22988a(new Runnable() { // from class: com.umeng.socialize.net.a.c.1
                @Override // java.lang.Runnable
                public void run() {
                    C16388a aVar = new C16388a(context, str, "");
                    aVar.m23002a(uMediaObject);
                    aVar.m22968a(1);
                    C16389b bVar = (C16389b) C16390c.f51244a.m22962a((URequest) aVar);
                    if (bVar == null || !bVar.m22958b()) {
                        C16504c.m22566f(" fail to send log");
                    } else {
                        C16504c.m22566f(" send log succeed");
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public static void m22992a(Context context, SHARE_MEDIA share_media, String str, boolean z, String str2) {
        C16402b.m22923a(context, z, share_media, str2);
    }

    /* renamed from: a */
    public static void m22991a(Context context, SHARE_MEDIA share_media, String str, boolean z, String str2, String str3, Map<String, String> map) {
        C16402b.m22927a(context, share_media, str3, str, str2);
        if (map != null) {
            C16402b.m22924a(context, map, z, share_media, str3);
        }
    }

    /* renamed from: a */
    public static void m22994a(Context context, SHARE_MEDIA share_media, String str, String str2, String str3) {
        C16402b.m22913b(context, share_media, str3, str, str2);
    }

    /* renamed from: a */
    public static void m22995a(Context context, SHARE_MEDIA share_media, String str) {
        C16402b.m22928a(context, share_media, str);
    }

    /* renamed from: a */
    public static void m22993a(Context context, SHARE_MEDIA share_media, String str, String str2, String str3, Map<String, String> map) {
        C16402b.m22903c(context, share_media, str3, str, str2);
        if (map != null) {
            C16402b.m22925a(context, map, share_media, str3);
        }
    }

    /* renamed from: a */
    public static void m22989a(Context context, boolean z) {
        Bundle c = C16337a.m23171c();
        int i = (c.getBoolean("isjump") ? 33554432 : 0) | (c.getBoolean("share") ? 536870912 : 0) | (c.getBoolean("auth") ? C16398a.f51297ad : 0) | (C16337a.m23170d() ? 16777216 : 0);
        String f = C16505d.m22548f(context);
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(f)) {
            String[] split = f.split(C2794j.f5764b);
            if (split.length == 2) {
                String str = split[0];
                String str2 = split[1];
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    hashMap.put(C16398a.f51281O, split[1]);
                    hashMap.put(C16398a.f51282P, split[0]);
                    C16402b.m22926a(context, hashMap, i);
                    return;
                }
                return;
            }
            return;
        }
        C16402b.m22926a(context, (Map<String, String>) null, i);
    }

    /* renamed from: a */
    private static void m22988a(Runnable runnable) {
        ExecutorService executorService = f51245b;
        if (executorService != null && runnable != null) {
            executorService.execute(runnable);
        }
    }
}
