package com.p262mh.webappStart.util.p266b;

import com.gen.p172mh.webapps.utils.Logger;
import com.p262mh.webappStart.util.C8255j;
import com.p262mh.webappStart.util.HandlerC8254i;
import com.p262mh.webappStart.util.bean.NetworkType;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.AbstractC19999e;
import okhttp3.AbstractC20001f;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20164z;

/* renamed from: com.mh.webappStart.util.b.a */
/* loaded from: classes4.dex */
public class C8223a {

    /* renamed from: a */
    private static final C8223a f26436a = new C8223a();

    /* renamed from: d */
    private long f26439d = 52428800;

    /* renamed from: e */
    private int f26440e = 20;

    /* renamed from: b */
    private final C20164z f26437b = new C20164z.C20166a().m7531b(60, TimeUnit.SECONDS).m7524c(600, TimeUnit.SECONDS).m7521d(60, TimeUnit.SECONDS).m7525c();

    /* renamed from: c */
    private Map<String, C8224a> f26438c = new HashMap();

    /* renamed from: com.mh.webappStart.util.b.a$b */
    /* loaded from: classes4.dex */
    public interface AbstractC8227b {
        void onFailure(Exception exc);

        void onProgress(long j, long j2);

        void onResponse(C19977ad adVar);

        void onSuccess(File file);
    }

    /* renamed from: a */
    public static C8223a m43402a() {
        return f26436a;
    }

    private C8223a() {
    }

    /* renamed from: a */
    public void m43399a(String str, String str2, Map<String, String> map, String str3, String str4, AbstractC8227b bVar) {
        if (NetworkType.NETWORK_NO != C8255j.m43331a()) {
            C19971ab.C19972a aVar = new C19971ab.C19972a();
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    aVar.m8548b(entry.getKey(), entry.getValue());
                }
            }
            C8224a aVar2 = new C8224a(str, str3, str4, this.f26437b.mo7596a(aVar.m8558a(str2).m8544d()), bVar);
            this.f26438c.put(str, aVar2);
            aVar2.m43396a();
        } else if (bVar != null) {
            bVar.onFailure(new Exception("无网络"));
        }
    }

    /* renamed from: a */
    public void m43400a(String str) {
        C8224a aVar = this.f26438c.get(str);
        if (aVar != null) {
            aVar.m43393b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mh.webappStart.util.b.a$a */
    /* loaded from: classes4.dex */
    public class C8224a {

        /* renamed from: a */
        boolean f26441a;

        /* renamed from: b */
        String f26442b;

        /* renamed from: c */
        String f26443c;

        /* renamed from: d */
        String f26444d;

        /* renamed from: e */
        AbstractC19999e f26445e;

        /* renamed from: f */
        AbstractC8227b f26446f;

        public C8224a(String str, String str2, String str3, AbstractC19999e eVar, AbstractC8227b bVar) {
            this.f26441a = false;
            this.f26442b = str;
            this.f26443c = str2;
            this.f26444d = str3;
            this.f26445e = eVar;
            this.f26446f = bVar;
            this.f26441a = false;
        }

        /* renamed from: a */
        void m43396a() {
            this.f26445e.mo8430a(new AbstractC20001f() { // from class: com.mh.webappStart.util.b.a.a.1
                @Override // okhttp3.AbstractC20001f
                public void onFailure(AbstractC19999e eVar, IOException iOException) {
                    if (C8224a.this.f26446f != null) {
                        C8224a.this.f26446f.onFailure(iOException);
                    }
                }

                @Override // okhttp3.AbstractC20001f
                public void onResponse(AbstractC19999e eVar, C19977ad adVar) throws IOException {
                    if (adVar.m8535d()) {
                        if (C8224a.this.f26446f != null) {
                            C8224a.this.f26446f.onResponse(adVar);
                        }
                        C8224a.this.m43394a(adVar);
                    } else if (C8224a.this.f26446f != null) {
                        AbstractC8227b bVar = C8224a.this.f26446f;
                        bVar.onFailure(new Exception("请求失败,code = " + adVar.m8536c() + ",errorMsg = " + adVar.m8534e()));
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m43394a(C19977ad adVar) throws IOException {
            Throwable th;
            final long b = adVar.m8531h().mo343b();
            adVar.m8537b("Content-Type");
            long j = 0;
            if (C8223a.this.f26439d <= 0 || C8223a.this.f26439d >= b) {
                FileOutputStream fileOutputStream = null;
                InputStream d = adVar.m8531h().m8499d();
                File file = new File(this.f26443c, this.f26444d);
                try {
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[1024];
                        long j2 = 0;
                        while (true) {
                            int read = d.read(bArr);
                            if (read == -1) {
                                break;
                            } else if (this.f26441a) {
                                Logger.m51440i("OkHttpDownloadUtil", "abort");
                                file.delete();
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, read);
                                final long j3 = j2 + read;
                                if (j3 % C8223a.this.f26440e == j) {
                                    HandlerC8254i.m43332a().post(new Runnable() { // from class: com.mh.webappStart.util.b.a.a.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            if (C8224a.this.f26446f != null) {
                                                C8224a.this.f26446f.onProgress(j3, b);
                                            }
                                        }
                                    });
                                }
                                j2 = j3;
                                j = 0;
                            }
                        }
                        if (this.f26446f != null) {
                            this.f26446f.onSuccess(file);
                        }
                        C8223a.this.f26438c.remove(this.f26442b);
                        if (d != null) {
                            try {
                                d.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th = th2;
                        if (d != null) {
                            try {
                                d.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                                throw th;
                            }
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                AbstractC8227b bVar = this.f26446f;
                if (bVar != null) {
                    bVar.onFailure(new Exception("文件过大，超过最大上限" + C8223a.this.f26439d));
                }
            }
        }

        /* renamed from: b */
        public void m43393b() {
            this.f26441a = true;
            this.f26445e.mo8428c();
        }
    }
}
