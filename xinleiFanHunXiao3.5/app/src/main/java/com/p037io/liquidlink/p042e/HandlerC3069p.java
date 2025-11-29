package com.p037io.liquidlink.p042e;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.gen.p031mh.webapps.listener.WebAppInformation;
import com.p037io.liquidlink.C3037a;
import com.p037io.liquidlink.C3044c;
import com.p037io.liquidlink.p039b.C3043b;
import com.p054pm.liquidlink.p056b.C3571a;
import com.p054pm.liquidlink.p056b.C3572b;
import com.p054pm.liquidlink.p056b.EnumC3573c;
import com.p054pm.liquidlink.p057c.C3577b;
import com.p054pm.liquidlink.p057c.C3578c;
import com.p054pm.liquidlink.p057c.C3579d;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: com.io.liquidlink.e.p */
/* loaded from: classes7.dex */
public class HandlerC3069p extends AbstractHandlerC3067n {

    /* renamed from: n */
    private File f1327n;

    /* renamed from: o */
    private Long f1328o;

    /* renamed from: q */
    private boolean f1330q;

    /* renamed from: m */
    private C3579d f1326m = C3579d.m1260a(HandlerC3069p.class);

    /* renamed from: p */
    private long f1329p = System.currentTimeMillis();

    public HandlerC3069p(Context context, Looper looper, C3037a aVar, C3044c cVar, C3043b bVar) {
        super(context, looper, aVar, cVar, bVar);
        this.f1327n = new File(context.getFilesDir(), "AliveLog.txt");
        this.f1330q = cVar.m1460f();
        bVar.m1489a(new C3070q(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m1400c() {
        FileReader fileReader;
        Throwable th;
        if (!this.f1314d.m1526a()) {
            this.f1318h.m1464c();
        } else if (this.f1315e.m1477e()) {
            StringBuilder sb = new StringBuilder();
            if (this.f1327n.exists()) {
                BufferedReader bufferedReader = null;
                try {
                    try {
                        fileReader = new FileReader(this.f1327n);
                        try {
                            BufferedReader bufferedReader2 = new BufferedReader(fileReader);
                            while (true) {
                                try {
                                    String readLine = bufferedReader2.readLine();
                                    if (readLine == null) {
                                        break;
                                    }
                                    sb.append(readLine);
                                } catch (IOException unused) {
                                    bufferedReader = bufferedReader2;
                                    if (fileReader != null) {
                                        fileReader.close();
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    if (TextUtils.isEmpty(sb)) {
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedReader = bufferedReader2;
                                    if (fileReader != null) {
                                        try {
                                            fileReader.close();
                                        } catch (IOException unused2) {
                                            throw th;
                                        }
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    throw th;
                                }
                            }
                            fileReader.close();
                            bufferedReader2.close();
                        } catch (IOException unused3) {
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (IOException unused4) {
                    }
                } catch (IOException unused5) {
                    fileReader = null;
                } catch (Throwable th4) {
                    th = th4;
                    fileReader = null;
                }
                if (TextUtils.isEmpty(sb)) {
                    C3572b a = C3571a.m1278a(false).m1283a(m1398e("stats/events"), m1407i(), sb.toString());
                    m1412d(a.m1267e());
                    if (a.m1277a() == EnumC3573c.SUCCESS) {
                        if (C3578c.f1495a) {
                            C3578c.m1263b("statEvents success : %s", a.m1269d());
                        }
                        if (!TextUtils.isEmpty(a.m1271c()) && C3578c.f1495a) {
                            C3578c.m1262c("statEvents warning : %s", a.m1271c());
                        }
                    } else if (C3578c.f1495a) {
                        C3578c.m1261d("statEvents fail : %s", a.m1271c());
                    }
                    if (a.m1277a() == EnumC3573c.SUCCESS) {
                        if (this.f1327n.exists()) {
                            this.f1327n.delete();
                        }
                        this.f1329p = System.currentTimeMillis();
                        if (this.f1330q) {
                            this.f1318h.m1467a(false);
                            this.f1330q = false;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: e */
    private String m1398e(String str) {
        return String.format("https://%s/api/v2/android/%s/%s", C3577b.f1494a, this.f1316f, str);
    }

    /* renamed from: f */
    private void m1397f(String str) {
        FileWriter fileWriter;
        Throwable th;
        BufferedWriter bufferedWriter;
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                if (!this.f1327n.exists()) {
                    this.f1327n.getParentFile().mkdirs();
                    this.f1327n.createNewFile();
                }
                if (this.f1327n.length() >= WebAppInformation.maxCacheSize) {
                    this.f1327n.delete();
                    this.f1327n.createNewFile();
                }
                fileWriter = new FileWriter(this.f1327n, true);
                try {
                    bufferedWriter = new BufferedWriter(fileWriter);
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException unused2) {
                return;
            }
        } catch (IOException unused3) {
            fileWriter = null;
        } catch (Throwable th3) {
            th = th3;
            fileWriter = null;
        }
        try {
            bufferedWriter.write(str);
            bufferedWriter.newLine();
            bufferedWriter.flush();
            m1409g();
            bufferedWriter.close();
        } catch (IOException unused4) {
            bufferedWriter2 = bufferedWriter;
            if (bufferedWriter2 != null) {
                bufferedWriter2.close();
            }
            if (fileWriter == null) {
                return;
            }
            fileWriter.close();
        } catch (Throwable th4) {
            th = th4;
            bufferedWriter2 = bufferedWriter;
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.close();
                } catch (IOException unused5) {
                    throw th;
                }
            }
            if (fileWriter != null) {
                fileWriter.close();
            }
            throw th;
        }
        fileWriter.close();
    }

    /* renamed from: j */
    private boolean m1396j() {
        if (this.f1328o == null) {
            return false;
        }
        if (this.f1330q) {
            return true;
        }
        return this.f1328o.longValue() * 1000 < System.currentTimeMillis() - this.f1329p;
    }

    @Override // com.p037io.liquidlink.p042e.AbstractHandlerC3067n
    /* renamed from: a */
    protected ThreadPoolExecutor mo1403a() {
        return null;
    }

    @Override // com.p037io.liquidlink.p042e.AbstractHandlerC3067n
    /* renamed from: b */
    protected ThreadPoolExecutor mo1401b() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.p037io.liquidlink.p042e.AbstractHandlerC3067n
    /* renamed from: d */
    public void mo1399d() {
        super.mo1399d();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 21) {
            m1397f((String) ((C3068o) message.obj).m1406a());
        } else if (i == 22) {
            if (m1396j()) {
                m1400c();
            }
        } else if (i == 0) {
            mo1399d();
        }
    }
}
