package com.amap.api.p215b.p216a;

import com.amap.api.maps.AMapException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;

/* compiled from: BaseNetManager.java */
/* renamed from: com.amap.api.b.a.bh */
/* loaded from: classes.dex */
public class C2278bh {

    /* renamed from: a */
    public static int f11138a = 0;

    /* renamed from: b */
    public static String f11139b = "";

    /* renamed from: c */
    private static C2278bh f11140c;

    /* compiled from: BaseNetManager.java */
    /* renamed from: com.amap.api.b.a.bh$a */
    /* loaded from: classes.dex */
    public interface AbstractC2279a {
        /* renamed from: a */
        URLConnection m13426a(Proxy proxy, URL url);
    }

    /* renamed from: a */
    public static C2278bh m13430a() {
        if (f11140c == null) {
            f11140c = new C2278bh();
        }
        return f11140c;
    }

    /* renamed from: a */
    public byte[] m13429a(AbstractC2290bm bmVar) throws C2343i {
        try {
            C2292bo a = m13428a(bmVar, true);
            if (a != null) {
                return a.f11169a;
            }
            return null;
        } catch (C2343i e) {
            throw e;
        }
    }

    /* renamed from: b */
    public byte[] mo13389b(AbstractC2290bm bmVar) throws C2343i {
        try {
            C2292bo a = m13428a(bmVar, false);
            if (a != null) {
                return a.f11169a;
            }
            return null;
        } catch (C2343i e) {
            throw e;
        } catch (Throwable th) {
            C2222ab.m13687a(th, "bm", "msp");
            throw new C2343i(AMapException.ERROR_UNKNOWN);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void m13427c(AbstractC2290bm bmVar) throws C2343i {
        if (bmVar == null) {
            throw new C2343i("requeust is null");
        } else if (bmVar.mo13213d_() == null || "".equals(bmVar.mo13213d_())) {
            throw new C2343i("request url is empty");
        }
    }

    /* renamed from: a */
    public C2292bo m13428a(AbstractC2290bm bmVar, boolean z) throws C2343i {
        try {
            m13427c(bmVar);
            return new C2283bk(bmVar.f11166f, bmVar.f11167g, bmVar.f11168h == null ? null : bmVar.f11168h, z).m13406a(bmVar.m13384m(), bmVar.m13382o(), bmVar.m13383n(), bmVar.mo13212e(), bmVar.m13380q(), bmVar.m13381p());
        } catch (C2343i e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new C2343i(AMapException.ERROR_UNKNOWN);
        }
    }
}
