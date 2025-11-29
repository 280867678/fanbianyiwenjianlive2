package cn.jpush.android.p157q;

import android.content.Context;
import android.content.Intent;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p158r.C1416d;
import cn.jpush.android.p159s.C1438g;

/* renamed from: cn.jpush.android.q.a */
/* loaded from: classes.dex */
public class C1407a {

    /* renamed from: a */
    private static C1407a f6887a;

    /* renamed from: b */
    private Context f6888b;

    public C1407a(Context context) {
        this.f6888b = context;
    }

    /* renamed from: a */
    public static C1407a m18206a(Context context) {
        if (f6887a == null) {
            synchronized (C1407a.class) {
                if (f6887a == null) {
                    f6887a = new C1407a(context);
                }
            }
        }
        return f6887a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00c8  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.content.Intent m18204a(cn.jpush.android.p158r.C1416d r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p157q.C1407a.m18204a(cn.jpush.android.r.d, java.lang.String):android.content.Intent");
    }

    /* renamed from: a */
    public void m18205a(C1416d dVar) {
        Logger.m18398d("InAppDownloadManagerHelper", "DownloadManager==>add()");
        try {
            if (!(this.f6888b == null || dVar == null)) {
                Intent a = m18204a(dVar, "download_add");
                if (a != null) {
                    this.f6888b.startService(a);
                    return;
                }
                return;
            }
            Logger.m18388w("InAppDownloadManagerHelper", "[add] unexpected error, context: " + this.f6888b + ", entry: " + dVar);
            if (dVar != null) {
                C1438g.m18015a(this.f6888b, "add", dVar.f6911a);
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadManagerHelper", "[add] start service failed, " + th.getMessage());
        }
    }
}
