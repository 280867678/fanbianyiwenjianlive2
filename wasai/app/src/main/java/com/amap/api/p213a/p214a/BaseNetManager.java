package com.amap.api.p213a.p214a;

import com.amap.api.maps.AMapException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;

/* renamed from: com.amap.api.a.a.iv */
/* loaded from: classes.dex */
public class BaseNetManager {

    /* renamed from: a */
    public static int f10283a = 0;

    /* renamed from: b */
    public static String f10284b = "";

    /* renamed from: c */
    private static BaseNetManager f10285c;

    /* compiled from: BaseNetManager.java */
    /* renamed from: com.amap.api.a.a.iv$a */
    /* loaded from: classes.dex */
    public interface AbstractC2151a {
        /* renamed from: a */
        URLConnection m14424a(Proxy proxy, URL url);
    }

    /* renamed from: a */
    public static BaseNetManager m14428a() {
        if (f10285c == null) {
            f10285c = new BaseNetManager();
        }
        return f10285c;
    }

    /* renamed from: a */
    public byte[] m14427a(AbstractC2158ja jaVar) throws AMapCoreException {
        try {
            ResponseEntity a = m14426a(jaVar, true);
            if (a != null) {
                return a.f10314a;
            }
            return null;
        } catch (AMapCoreException e) {
            throw e;
        }
    }

    /* renamed from: b */
    public byte[] mo14389b(AbstractC2158ja jaVar) throws AMapCoreException {
        try {
            ResponseEntity a = m14426a(jaVar, false);
            if (a != null) {
                return a.f10314a;
            }
            return null;
        } catch (AMapCoreException e) {
            throw e;
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "bm", "msp");
            throw new AMapCoreException(AMapException.ERROR_UNKNOWN);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void m14425c(AbstractC2158ja jaVar) throws AMapCoreException {
        if (jaVar == null) {
            throw new AMapCoreException("requeust is null");
        } else if (jaVar.getURL() == null || "".equals(jaVar.getURL())) {
            throw new AMapCoreException("request url is empty");
        }
    }

    /* renamed from: a */
    public ResponseEntity m14426a(AbstractC2158ja jaVar, boolean z) throws AMapCoreException {
        try {
            m14425c(jaVar);
            return new HttpUrlUtil(jaVar.f10311a, jaVar.f10312b, jaVar.f10313c == null ? null : jaVar.f10313c, z).m14409a(jaVar.m14384b(), jaVar.isIPRequest(), jaVar.getIPDNSName(), jaVar.getRequestHead(), jaVar.m14383c(), jaVar.isIgnoreGZip());
        } catch (AMapCoreException e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new AMapCoreException(AMapException.ERROR_UNKNOWN);
        }
    }
}
