package com.xiaomi.push.service;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.one.cucumber.constants.C8917j;
import com.tomatolive.library.utils.DateUtils;
import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.AbstractC16837bx;
import com.xiaomi.push.AbstractC16936ep;
import com.xiaomi.push.C16790am;
import com.xiaomi.push.C16834bu;
import com.xiaomi.push.C16838by;
import com.xiaomi.push.C16873cz;
import com.xiaomi.push.C16876da;
import com.xiaomi.push.C16970ft;
import com.xiaomi.push.C16988gf;
import com.xiaomi.push.C16991gh;
import com.xiaomi.push.C17076je;
import com.xiaomi.push.EnumC16944ew;
import com.xiaomi.push.service.C17132ak;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.xiaomi.push.service.ac */
/* loaded from: classes5.dex */
public class C17122ac extends C17132ak.AbstractC17133a implements C16838by.AbstractC16839a {

    /* renamed from: a */
    private XMPushService f54565a;

    /* renamed from: b */
    private long f54566b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.ac$a */
    /* loaded from: classes5.dex */
    public static class C17123a implements C16838by.AbstractC16840b {
        C17123a() {
        }

        @Override // com.xiaomi.push.C16838by.AbstractC16840b
        /* renamed from: a */
        public String mo19474a(String str) {
            Uri.Builder buildUpon = Uri.parse(str).buildUpon();
            buildUpon.appendQueryParameter("sdkver", String.valueOf(43));
            buildUpon.appendQueryParameter("osver", String.valueOf(Build.VERSION.SDK_INT));
            buildUpon.appendQueryParameter("os", C16970ft.m20487a(Build.MODEL + C16737c.f52579I + Build.VERSION.INCREMENTAL));
            buildUpon.appendQueryParameter(C8917j.C8920c.f29402d, String.valueOf(C17076je.m19646b()));
            String builder = buildUpon.toString();
            AbstractC16662c.m22015c("fetch bucket from : " + builder);
            URL url = new URL(builder);
            int port = url.getPort() == -1 ? 80 : url.getPort();
            try {
                long currentTimeMillis = System.currentTimeMillis();
                String a = C16790am.m21408a(C17076je.m19649a(), url);
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                C16991gh.m20410a(url.getHost() + C16737c.f52579I + port, (int) currentTimeMillis2, null);
                return a;
            } catch (IOException e) {
                C16991gh.m20410a(url.getHost() + C16737c.f52579I + port, -1, e);
                throw e;
            }
        }
    }

    /* renamed from: com.xiaomi.push.service.ac$b */
    /* loaded from: classes5.dex */
    static class C17124b extends C16838by {
        protected C17124b(Context context, AbstractC16837bx bxVar, C16838by.AbstractC16840b bVar, String str) {
            super(context, bxVar, bVar, str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xiaomi.push.C16838by
        /* renamed from: a */
        public String mo19473a(ArrayList<String> arrayList, String str, String str2, boolean z) {
            try {
                if (C16988gf.m20428a().m20421c()) {
                    str2 = C17132ak.m19441e();
                }
                return super.mo19473a(arrayList, str, str2, z);
            } catch (IOException e) {
                C16991gh.m20413a(0, EnumC16944ew.GSLB_ERR.m20630a(), 1, null, C16790am.m21397d(f52853c) ? 1 : 0);
                throw e;
            }
        }
    }

    C17122ac(XMPushService xMPushService) {
        this.f54565a = xMPushService;
    }

    /* renamed from: a */
    public static void m19475a(XMPushService xMPushService) {
        C17122ac acVar = new C17122ac(xMPushService);
        C17132ak.m19452a().m19450a(acVar);
        synchronized (C16838by.class) {
            C16838by.m21234a(acVar);
            C16838by.m21235a(xMPushService, null, new C17123a(), "0", "push", "2.2");
        }
    }

    @Override // com.xiaomi.push.C16838by.AbstractC16839a
    /* renamed from: a */
    public C16838by mo19476a(Context context, AbstractC16837bx bxVar, C16838by.AbstractC16840b bVar, String str) {
        return new C17124b(context, bxVar, bVar, str);
    }

    @Override // com.xiaomi.push.service.C17132ak.AbstractC17133a
    /* renamed from: a */
    public void mo19436a(C16873cz.C16874a aVar) {
    }

    @Override // com.xiaomi.push.service.C17132ak.AbstractC17133a
    /* renamed from: a */
    public void mo19435a(C16876da.C16878b bVar) {
        C16834bu b;
        if (bVar.m21008b() && bVar.m21013a() && System.currentTimeMillis() - this.f54566b > DateUtils.ONE_HOUR_MILLIONS) {
            AbstractC16662c.m22023a("fetch bucket :" + bVar.m21013a());
            this.f54566b = System.currentTimeMillis();
            C16838by a = C16838by.m21236a();
            a.m21224d();
            a.m21220f();
            AbstractC16936ep h = this.f54565a.m19536h();
            if (h != null && (b = a.m21227b(h.m20655d().m20634e())) != null) {
                ArrayList<String> d = b.m21251d();
                boolean z = true;
                Iterator<String> it2 = d.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (it2.next().equals(h.mo20573e())) {
                            z = false;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (z && !d.isEmpty()) {
                    AbstractC16662c.m22023a("bucket changed, force reconnect");
                    this.f54565a.m19583a(0, (Exception) null);
                    this.f54565a.m19561a(false);
                }
            }
        }
    }
}
