package com.kwad.components.a;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebResourceResponse;
import com.kwad.components.a.a.a;
import com.kwad.components.a.b.b;
import com.kwad.components.core.j.e;
import com.kwad.sdk.core.NetworkMonitor;
import com.kwad.sdk.core.c;
import com.kwad.sdk.core.config.d;
import com.kwad.sdk.core.response.model.SdkConfigData;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.at;
import com.kwad.sdk.utils.g;
import com.kwad.sdk.utils.o;
import com.kwad.sdk.utils.r;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public class a {

    /* renamed from: a */
    private static volatile a f1350a;
    private Context c;
    private long g;

    /* renamed from: b */
    private volatile boolean f1351b = false;
    private final List<com.kwad.sdk.e.kwai.b> d = new CopyOnWriteArrayList();
    private final List<String> e = new CopyOnWriteArrayList();
    private final List<String> f = new CopyOnWriteArrayList();
    private final NetworkMonitor.a h = new NetworkMonitor.a() { // from class: com.kwad.components.a.a.3
        {
            a.this = this;
        }

        @Override // com.kwad.sdk.core.NetworkMonitor.a
        public final void a(NetworkMonitor.NetworkState networkState) {
            if (networkState == NetworkMonitor.NetworkState.NETWORK_WIFI || networkState == NetworkMonitor.NetworkState.NETWORK_MOBILE) {
                a.this.c();
            }
        }
    };

    private a() {
    }

    private WebResourceResponse a(String str) {
        try {
            b.a aVar = new b.a();
            synchronized (this.d) {
                for (String str2 : this.e) {
                    WebResourceResponse a2 = a(str2, str, aVar, true);
                    if (a2 != null) {
                        return a2;
                    }
                }
                return null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private WebResourceResponse a(String str, String str2, b.a aVar, boolean z) {
        com.kwad.sdk.e.kwai.b c = c(str);
        if (c == null) {
            com.kwad.sdk.e.kwai.b b2 = b(str);
            if (b2 == null) {
                aVar.f1367a = "配置文件没有下发该zip资源";
                return null;
            }
            aVar.f1367a = "资源未下载:" + b2.h;
            b(b2);
            return null;
        }
        return b.a(this.c, str2, c, aVar, z);
    }

    public static a a() {
        if (f1350a == null) {
            synchronized (a.class) {
                if (f1350a == null) {
                    f1350a = new a();
                }
            }
        }
        return f1350a;
    }

    public void a(com.kwad.sdk.e.kwai.b bVar) {
        if (this.f.contains(bVar.f3610a)) {
            return;
        }
        com.kwad.components.a.a.a.a(this.c, bVar, new a.AbstractC0227a() { // from class: com.kwad.components.a.a.5
            {
                a.this = this;
            }

            @Override // com.kwad.components.a.a.a.AbstractC0227a
            public final void a(com.kwad.sdk.e.kwai.b bVar2) {
                a.this.f.add(bVar2.f3610a);
                com.kwad.sdk.core.d.b.a("HybridPackageManager", "download onStart: " + bVar2.toString());
            }

            @Override // com.kwad.components.a.a.a.AbstractC0227a
            public final void b(com.kwad.sdk.e.kwai.b bVar2) {
                com.kwad.sdk.core.d.b.a("HybridPackageManager", "download success: " + bVar2.toString());
                if (com.kwad.components.a.a.b.a(a.this.c, bVar2)) {
                    com.kwad.sdk.core.d.b.a("HybridPackageManager", "install success: " + bVar2.toString());
                    a.this.d.add(bVar2);
                    a aVar = a.this;
                    aVar.b(aVar.c);
                    com.kwad.components.a.b.b.a(bVar2, 4);
                }
                a.this.f.remove(bVar2.f3610a);
            }

            @Override // com.kwad.components.a.a.a.AbstractC0227a
            public final void c(com.kwad.sdk.e.kwai.b bVar2) {
                com.kwad.sdk.core.d.b.a("HybridPackageManager", "download failure: " + bVar2.toString());
                a.this.f.remove(bVar2.f3610a);
            }
        });
    }

    private void a(com.kwad.sdk.e.kwai.b bVar, com.kwad.sdk.e.kwai.a aVar) {
        bVar.f3610a = aVar.f3608a;
        if (!TextUtils.isEmpty(bVar.e)) {
            String b2 = com.kwad.components.a.b.a.b(bVar.e);
            if (TextUtils.isEmpty(b2)) {
                return;
            }
            bVar.f3611b = b2;
            bVar.c = com.kwad.components.a.b.a.b(this.c, bVar.f3611b);
        }
    }

    public void a(List<com.kwad.sdk.e.kwai.b> list) {
        synchronized (this.d) {
            c(this.c);
            for (com.kwad.sdk.e.kwai.b bVar : this.d) {
                if (list.contains(bVar)) {
                    list.remove(bVar);
                } else {
                    o.l(new File(bVar.c));
                    this.d.remove(bVar);
                }
            }
            b(this.c);
        }
    }

    private WebResourceResponse b(String str, String str2) {
        int i;
        String str3;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            b.a aVar = new b.a();
            this.e.add(str);
            WebResourceResponse a2 = a(str, str2, aVar, false);
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            if (a2 != null) {
                com.kwad.sdk.core.d.b.a("HybridPackageManager", "load success time:" + currentTimeMillis2 + "--url:" + str2);
                i = 1;
                str3 = "";
            } else {
                com.kwad.sdk.core.d.b.a("HybridPackageManager", "load fail errorMsg:" + aVar.f1367a + "-url:" + str2);
                i = 0;
                str3 = aVar.f1367a;
            }
            com.kwad.components.a.b.b.a(str2, str, i, str3, currentTimeMillis2);
            return a2;
        } catch (Throwable th) {
            com.kwad.sdk.core.d.b.b(th);
            long currentTimeMillis3 = System.currentTimeMillis() - currentTimeMillis;
            com.kwad.components.a.b.b.a(str2, str, 0, "HybridWebViewClient中 Exception " + Log.getStackTraceString(th), currentTimeMillis3);
            return null;
        }
    }

    private com.kwad.sdk.e.kwai.b b(String str) {
        List<com.kwad.sdk.e.kwai.b> d = d();
        if (d != null && !d.isEmpty()) {
            for (com.kwad.sdk.e.kwai.b bVar : d) {
                if (at.a(str, bVar.f3610a)) {
                    return bVar;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044 A[Catch: all -> 0x005c, TryCatch #4 {, blocks: (B:10:0x001e, B:11:0x0033, B:12:0x003e, B:14:0x0044, B:17:0x004e, B:22:0x0056, B:32:0x0058, B:33:0x005b, B:28:0x0030), top: B:4:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(Context context) {
        String jSONArray;
        FileOutputStream fileOutputStream;
        synchronized (this.d) {
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    File a2 = com.kwad.components.a.b.a.a(context);
                    jSONArray = r.b(this.d).toString();
                    fileOutputStream = new FileOutputStream(a2);
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                fileOutputStream.write(jSONArray.getBytes());
                com.kwad.sdk.crash.utils.b.a(fileOutputStream);
            } catch (Exception unused2) {
                fileOutputStream2 = fileOutputStream;
                com.kwad.sdk.core.d.b.e("updatePackageIndexFile", "read packageIndex file error");
                com.kwad.sdk.crash.utils.b.a(fileOutputStream2);
                this.e.clear();
                while (r5.hasNext()) {
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                com.kwad.sdk.crash.utils.b.a(fileOutputStream2);
                throw th;
            }
            this.e.clear();
            for (com.kwad.sdk.e.kwai.b bVar : this.d) {
                if (bVar.j) {
                    this.e.add(bVar.f3610a);
                }
            }
        }
    }

    private void b(final com.kwad.sdk.e.kwai.b bVar) {
        g.a(new Runnable() { // from class: com.kwad.components.a.a.6
            {
                a.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a.this.a(bVar);
            }
        });
    }

    private com.kwad.sdk.e.kwai.b c(String str) {
        synchronized (this.d) {
            if (!TextUtils.isEmpty(str) && this.d.size() > 0) {
                for (com.kwad.sdk.e.kwai.b bVar : this.d) {
                    if (TextUtils.equals(str, bVar.f3610a)) {
                        return bVar;
                    }
                }
                return null;
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b A[Catch: all -> 0x0070, TryCatch #0 {, blocks: (B:11:0x002a, B:14:0x003b, B:15:0x0045, B:16:0x0050, B:18:0x0056, B:21:0x0060, B:26:0x0068, B:32:0x0036, B:36:0x006c, B:37:0x006f), top: B:4:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0056 A[Catch: all -> 0x0070, TryCatch #0 {, blocks: (B:11:0x002a, B:14:0x003b, B:15:0x0045, B:16:0x0050, B:18:0x0056, B:21:0x0060, B:26:0x0068, B:32:0x0036, B:36:0x006c, B:37:0x006f), top: B:4:0x0004 }] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(Context context) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        synchronized (this.d) {
            FileInputStream fileInputStream3 = null;
            try {
                File a2 = com.kwad.components.a.b.a.a(context);
                if (o.a(a2)) {
                    fileInputStream = new FileInputStream(a2);
                    try {
                        try {
                            fileInputStream3 = fileInputStream;
                            fileInputStream2 = r.a(com.kwad.sdk.crash.utils.g.a(new InputStreamReader(fileInputStream)), new c<com.kwad.sdk.e.kwai.b>() { // from class: com.kwad.components.a.a.7
                                {
                                    a.this = this;
                                }

                                private static com.kwad.sdk.e.kwai.b b() {
                                    return new com.kwad.sdk.e.kwai.b();
                                }

                                @Override // com.kwad.sdk.core.c
                                public final /* synthetic */ com.kwad.sdk.e.kwai.b a() {
                                    return b();
                                }
                            });
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            com.kwad.sdk.crash.utils.b.a(fileInputStream);
                            if (fileInputStream3 != null) {
                            }
                            this.e.clear();
                            while (r5.hasNext()) {
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream3 = fileInputStream;
                        com.kwad.sdk.crash.utils.b.a(fileInputStream3);
                        throw th;
                    }
                } else {
                    fileInputStream2 = null;
                }
                com.kwad.sdk.crash.utils.b.a(fileInputStream3);
                fileInputStream3 = fileInputStream2;
            } catch (Exception e2) {
                e = e2;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                com.kwad.sdk.crash.utils.b.a(fileInputStream3);
                throw th;
            }
            if (fileInputStream3 != null) {
                this.d.clear();
                this.d.addAll(fileInputStream3);
            }
            this.e.clear();
            for (com.kwad.sdk.e.kwai.b bVar : this.d) {
                if (bVar.j) {
                    this.e.add(bVar.f3610a);
                }
            }
        }
    }

    public List<com.kwad.sdk.e.kwai.b> d() {
        List<com.kwad.sdk.e.kwai.a> list;
        SdkConfigData G = d.G();
        if (G == null || (list = G.h5PreloadConfigs) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (com.kwad.sdk.e.kwai.a aVar : list) {
            for (com.kwad.sdk.e.kwai.b bVar : aVar.f3609b) {
                a(bVar, aVar);
                if (bVar.b()) {
                    arrayList.add(bVar);
                }
            }
        }
        return arrayList;
    }

    public final WebResourceResponse a(String str, String str2) {
        if (!this.f1351b) {
            return null;
        }
        String a2 = com.kwad.components.a.b.a.a(str);
        if (TextUtils.isEmpty(a2)) {
            return a(str);
        }
        com.kwad.components.a.b.b.a(str2, a2, str);
        WebResourceResponse b2 = b(a2, str);
        com.kwad.components.a.b.b.b(str2, a2, str);
        return b2;
    }

    public final void a(final Context context) {
        if (d.U() && !this.f1351b && context != null) {
            this.g = System.currentTimeMillis();
            this.f1351b = true;
            this.c = context;
            g.a(new Runnable() { // from class: com.kwad.components.a.a.1
                {
                    a.this = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    a.this.c(context);
                }
            });
            e.a(new e.a() { // from class: com.kwad.components.a.a.2
                {
                    a.this = this;
                }

                @Override // com.kwad.components.core.j.e.a
                public final void a() {
                }

                @Override // com.kwad.components.core.j.e.a
                public final void a(SdkConfigData sdkConfigData) {
                    a.this.c();
                }
            });
            NetworkMonitor.a().a(this.c, this.h);
        }
    }

    public final long b() {
        return this.g;
    }

    public final void c() {
        if (!d.U()) {
            return;
        }
        g.a(new Runnable() { // from class: com.kwad.components.a.a.4
            {
                a.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                List<com.kwad.sdk.e.kwai.b> d = a.this.d();
                if (d == null || d.isEmpty()) {
                    return;
                }
                a.this.a(d);
                for (com.kwad.sdk.e.kwai.b bVar : d) {
                    if (bVar.i == 1 && (bVar.h == 1 || (bVar.h == 2 && ac.c(a.this.c)))) {
                        a.this.a(bVar);
                    }
                }
            }
        });
    }
}
