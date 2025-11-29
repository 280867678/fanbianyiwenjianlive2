package com.xiaomi.push.service;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import cn.jiguang.internal.JConstants;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.AbstractC6385cr;
import com.xiaomi.push.AbstractC6485fl;
import com.xiaomi.push.C6337bg;
import com.xiaomi.push.C6382co;
import com.xiaomi.push.C6386cs;
import com.xiaomi.push.C6420dt;
import com.xiaomi.push.C6422du;
import com.xiaomi.push.C6520gn;
import com.xiaomi.push.C6532gx;
import com.xiaomi.push.C6535gz;
import com.xiaomi.push.C6749t;
import com.xiaomi.push.EnumC6464ew;
import com.xiaomi.push.service.C6693bi;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.xiaomi.push.service.ba */
/* loaded from: classes2.dex */
public class C6683ba extends C6693bi.AbstractC6694a implements C6386cs.AbstractC6387a {

    /* renamed from: a */
    private long f25966a;

    /* renamed from: a */
    private XMPushService f25967a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.ba$a */
    /* loaded from: classes2.dex */
    public static class C6684a implements C6386cs.AbstractC6388b {
        C6684a() {
        }

        @Override // com.xiaomi.push.C6386cs.AbstractC6388b
        /* renamed from: a */
        public String mo620a(String str) {
            Uri.Builder buildUpon = Uri.parse(str).buildUpon();
            buildUpon.appendQueryParameter("sdkver", String.valueOf(43));
            buildUpon.appendQueryParameter("osver", String.valueOf(Build.VERSION.SDK_INT));
            buildUpon.appendQueryParameter("os", C6520gn.m1727a(Build.MODEL + ":" + Build.VERSION.INCREMENTAL));
            buildUpon.appendQueryParameter("mi", String.valueOf(C6749t.m424a()));
            String builder = buildUpon.toString();
            AbstractC6188c.m3165c("fetch bucket from : " + builder);
            URL url = new URL(builder);
            int port = url.getPort() == -1 ? 80 : url.getPort();
            try {
                long currentTimeMillis = System.currentTimeMillis();
                String a = C6337bg.m2572a(C6749t.m423a(), url);
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                C6535gz.m1672a(url.getHost() + ":" + port, (int) currentTimeMillis2, null);
                return a;
            } catch (IOException e) {
                C6535gz.m1672a(url.getHost() + ":" + port, -1, e);
                throw e;
            }
        }
    }

    /* renamed from: com.xiaomi.push.service.ba$b */
    /* loaded from: classes2.dex */
    static class C6685b extends C6386cs {
        protected C6685b(Context context, AbstractC6385cr crVar, C6386cs.AbstractC6388b bVar, String str) {
            super(context, crVar, bVar, str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xiaomi.push.C6386cs
        /* renamed from: a */
        public String mo619a(ArrayList<String> arrayList, String str, String str2, boolean z) {
            try {
                if (C6532gx.m1688a().m1686a()) {
                    str2 = C6693bi.m595a();
                }
                return super.mo619a(arrayList, str, str2, z);
            } catch (IOException e) {
                C6535gz.m1675a(0, EnumC6464ew.GSLB_ERR.m1981a(), 1, null, C6337bg.m2562c(f24195a) ? 1 : 0);
                throw e;
            }
        }
    }

    C6683ba(XMPushService xMPushService) {
        this.f25967a = xMPushService;
    }

    /* renamed from: a */
    public static void m621a(XMPushService xMPushService) {
        C6683ba baVar = new C6683ba(xMPushService);
        C6693bi.m596a().m592a(baVar);
        synchronized (C6386cs.class) {
            C6386cs.m2354a(baVar);
            C6386cs.m2355a(xMPushService, null, new C6684a(), "0", "push", "2.2");
        }
    }

    @Override // com.xiaomi.push.C6386cs.AbstractC6387a
    /* renamed from: a */
    public C6386cs mo622a(Context context, AbstractC6385cr crVar, C6386cs.AbstractC6388b bVar, String str) {
        return new C6685b(context, crVar, bVar, str);
    }

    @Override // com.xiaomi.push.service.C6693bi.AbstractC6694a
    /* renamed from: a */
    public void mo582a(C6420dt.C6421a aVar) {
    }

    @Override // com.xiaomi.push.service.C6693bi.AbstractC6694a
    /* renamed from: a */
    public void mo581a(C6422du.C6424b bVar) {
        C6382co b;
        if (bVar.mo26328b() && bVar.mo26326a() && System.currentTimeMillis() - this.f25966a > JConstants.HOUR) {
            AbstractC6188c.m3173a("fetch bucket :" + bVar.mo26326a());
            this.f25966a = System.currentTimeMillis();
            C6386cs a = C6386cs.m2360a();
            a.m2357a();
            a.m2345b();
            AbstractC6485fl a2 = this.f25967a.m896a();
            if (a2 != null && (b = a.m2344b(a2.m1881a().m1849c())) != null) {
                ArrayList<String> a3 = b.m2390a();
                boolean z = true;
                Iterator<String> it2 = a3.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (it2.next().equals(a2.m1880a())) {
                            z = false;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (z && !a3.isEmpty()) {
                    AbstractC6188c.m3173a("bucket changed, force reconnect");
                    this.f25967a.m888a(0, (Exception) null);
                    this.f25967a.m859a(false);
                }
            }
        }
    }
}
