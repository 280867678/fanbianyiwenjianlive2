package cn.jiguang.p101bg;

import android.os.SystemClock;
import android.text.TextUtils;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p100bf.C1055a;
import cn.jiguang.p103bi.C1103f;
import cn.jiguang.p106bl.AbstractC1124a;
import cn.jiguang.p106bl.C1125b;
import cn.jiguang.p113d.C1171b;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p116f.C1191i;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.concurrent.Callable;

/* renamed from: cn.jiguang.bg.b */
/* loaded from: classes.dex */
public class CallableC1057b implements Callable<AbstractC1124a> {

    /* renamed from: a */
    private final C1069k f5655a;

    /* renamed from: b */
    private final C1075p f5656b;

    /* renamed from: c */
    private final C1064f f5657c;

    /* renamed from: d */
    private final C1066h f5658d;

    public CallableC1057b(C1069k kVar, C1075p pVar, C1064f fVar, C1066h hVar) {
        this.f5656b = pVar;
        this.f5655a = kVar;
        this.f5657c = fVar;
        this.f5658d = hVar;
    }

    /* renamed from: a */
    public AbstractC1124a call() {
        try {
            if (this.f5657c == null) {
                return null;
            }
            return m20225a(this.f5657c.m20200a(this.f5655a.m20155b()));
        } catch (Throwable th) {
            C1037c.m20337g("ConnTask", "run e:" + th);
            return null;
        }
    }

    /* renamed from: a */
    public AbstractC1124a m20225a(C1065g gVar) {
        if (this.f5656b.m20142a()) {
            return null;
        }
        C1066h hVar = this.f5658d;
        if (hVar == null || hVar.f5675a) {
            this.f5656b.m20139a(new C1103f(-991, null));
            return null;
        } else if (gVar == null) {
            return null;
        } else {
            if (!TextUtils.isEmpty(C1055a.f5645c)) {
                gVar.f5672a = C1055a.f5645c;
                gVar.f5674c = InetAddress.getByName(C1055a.f5645c);
            }
            if (C1055a.f5646d > 0) {
                gVar.f5673b = C1055a.f5646d;
            }
            C1037c.m20342d("ConnTask", "Open connection with ip=" + gVar.f5674c + ", port:" + gVar.f5673b);
            long uptimeMillis = SystemClock.uptimeMillis();
            C1125b bVar = new C1125b(8128, 20);
            int a = bVar.mo19837a(gVar.f5672a, gVar.f5673b);
            if (this.f5656b.m20142a()) {
                C1191i.m19397a(bVar);
                return null;
            } else if (this.f5658d.f5675a) {
                this.f5656b.m20139a(new C1103f(-991, null));
                C1191i.m19397a(bVar);
                return null;
            } else if (a == 0) {
                C1193b.m19321a(this.f5655a.f5687a, C1192a.m19357c((gVar.f5674c instanceof Inet4Address) || C1189g.m19413f(gVar.f5672a)).m19365a((C1192a<String>) gVar.toString()));
                C1037c.m20338f("ConnTask", "Succeed to open connection - ip:" + gVar.f5674c + ", port:" + gVar.f5673b);
                this.f5656b.m20139a(bVar);
                C1062e.m20205a(this.f5655a.f5687a, gVar, 1, 0L);
                return bVar;
            } else {
                long uptimeMillis2 = SystemClock.uptimeMillis() - uptimeMillis;
                this.f5655a.m20164a(2, gVar.f5672a, gVar.f5673b, C1171b.m19577b(this.f5655a.f5687a), uptimeMillis2, a);
                C1037c.m20340e("ConnTask", "Failed(" + a + ") to open connection - ip:" + gVar.f5674c + ", port:" + gVar.f5673b + ", cost:" + uptimeMillis2);
                C1062e.m20205a(this.f5655a.f5687a, gVar, -1, uptimeMillis2);
                C1191i.m19397a(bVar);
                return null;
            }
        }
    }
}
