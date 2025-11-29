package io.fabric.sdk.android;

import android.os.SystemClock;
import android.text.TextUtils;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: io.fabric.sdk.android.f */
/* loaded from: classes.dex */
public class CallableC17563f implements Callable<Map<String, C17570k>> {

    /* renamed from: a */
    static final String f55766a = "fabric/";

    /* renamed from: c */
    private static final String f55767c = "fabric-identifier";

    /* renamed from: d */
    private static final String f55768d = "fabric-version";

    /* renamed from: e */
    private static final String f55769e = "fabric-build-type";

    /* renamed from: b */
    final String f55770b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC17563f(String str) {
        this.f55770b = str;
    }

    /* renamed from: a */
    public Map<String, C17570k> call() throws Exception {
        HashMap hashMap = new HashMap();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        hashMap.putAll(m18041c());
        hashMap.putAll(m18040d());
        AbstractC17571l i = C17558d.m18063i();
        i.mo17999b(C17558d.f55732a, "finish scanning in " + (SystemClock.elapsedRealtime() - elapsedRealtime));
        return hashMap;
    }

    /* renamed from: c */
    private Map<String, C17570k> m18041c() {
        HashMap hashMap = new HashMap();
        try {
            Class.forName("com.google.android.gms.ads.AdView");
            C17570k kVar = new C17570k("com.google.firebase.firebase-ads", "0.0.0", "binary");
            hashMap.put(kVar.m18022a(), kVar);
            C17558d.m18063i().mo17999b(C17558d.f55732a, "Found kit: com.google.firebase.firebase-ads");
        } catch (Exception unused) {
        }
        return hashMap;
    }

    /* renamed from: d */
    private Map<String, C17570k> m18040d() throws Exception {
        C17570k a;
        HashMap hashMap = new HashMap();
        ZipFile b = m18042b();
        Enumeration<? extends ZipEntry> entries = b.entries();
        while (entries.hasMoreElements()) {
            ZipEntry nextElement = entries.nextElement();
            if (nextElement.getName().startsWith(f55766a) && nextElement.getName().length() > 7 && (a = m18043a(nextElement, b)) != null) {
                hashMap.put(a.m18022a(), a);
                C17558d.m18063i().mo17999b(C17558d.f55732a, String.format("Found kit:[%s] version:[%s]", a.m18022a(), a.m18021b()));
            }
        }
        if (b != null) {
            try {
                b.close();
            } catch (IOException unused) {
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    private C17570k m18043a(ZipEntry zipEntry, ZipFile zipFile) {
        Throwable th;
        InputStream inputStream;
        IOException e;
        try {
            try {
                inputStream = zipFile.getInputStream(zipEntry);
                try {
                    Properties properties = new Properties();
                    properties.load(inputStream);
                    String property = properties.getProperty(f55767c);
                    String property2 = properties.getProperty(f55768d);
                    String property3 = properties.getProperty(f55769e);
                    if (TextUtils.isEmpty(property) || TextUtils.isEmpty(property2)) {
                        throw new IllegalStateException("Invalid format of fabric file," + zipEntry.getName());
                    }
                    C17570k kVar = new C17570k(property, property2, property3);
                    CommonUtils.m17909a((Closeable) inputStream);
                    return kVar;
                } catch (IOException e2) {
                    e = e2;
                    C17558d.m18063i().mo17992e(C17558d.f55732a, "Error when parsing fabric properties " + zipEntry.getName(), e);
                    CommonUtils.m17909a((Closeable) inputStream);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                CommonUtils.m17909a(zipFile);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            zipFile = null;
            CommonUtils.m17909a(zipFile);
            throw th;
        }
    }

    /* renamed from: b */
    protected ZipFile m18042b() throws IOException {
        return new ZipFile(this.f55770b);
    }
}
