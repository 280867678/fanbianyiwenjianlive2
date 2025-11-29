package com.io.liquidlink.p070e;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.gen.p060mh.webapps.listener.WebAppInformation;
import com.io.liquidlink.C2055a;
import com.io.liquidlink.C2062c;
import com.io.liquidlink.p067b.C2061b;
import com.pm.liquidlink.p088b.C2711a;
import com.pm.liquidlink.p088b.C2712b;
import com.pm.liquidlink.p088b.EnumC2713c;
import com.pm.liquidlink.p089c.C2717b;
import com.pm.liquidlink.p089c.C2718c;
import com.pm.liquidlink.p089c.C2719d;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: com.io.liquidlink.e.p */
public class HandlerC2087p extends AbstractHandlerC2085n {

    /* renamed from: n */
    private File f1490n;

    /* renamed from: o */
    private Long f1491o;

    /* renamed from: p */
    private long f1492p = System.currentTimeMillis();

    /* renamed from: q */
    private boolean f1493q;

    public HandlerC2087p(Context context, Looper looper, C2055a aVar, C2062c cVar, C2061b bVar) {
        super(context, looper, aVar, cVar, bVar);
        C2719d.m2095a(HandlerC2087p.class);
        this.f1490n = new File(context.getFilesDir(), "AliveLog.txt");
        this.f1493q = cVar.mo33397f();
        bVar.mo33367a(new C2088q(this));
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0050 A[SYNTHETIC, Splitter:B:30:0x0050] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0055 A[Catch:{ IOException -> 0x0058 }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x006a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x006b  */
    /* renamed from: c */
    private void m1841c() {
        FileReader fileReader;
        Throwable th;
        if (!this.f1478d.mo33344a()) {
            this.f1482h.mo33393c();
        } else if (this.f1479e.mo33377e()) {
            StringBuilder sb = new StringBuilder();
            if (this.f1490n.exists()) {
                BufferedReader bufferedReader = null;
                try {
                    fileReader = new FileReader(this.f1490n);
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(fileReader);
                        while (true) {
                            try {
                                String readLine = bufferedReader2.readLine();
                                if (readLine != null) {
                                    sb.append(readLine);
                                } else {
                                    try {
                                        break;
                                    } catch (IOException unused) {
                                    }
                                }
                            } catch (IOException unused2) {
                                bufferedReader = bufferedReader2;
                                if (fileReader != null) {
                                }
                                if (bufferedReader != null) {
                                }
                                if (TextUtils.isEmpty(sb)) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedReader = bufferedReader2;
                                if (fileReader != null) {
                                }
                                if (bufferedReader != null) {
                                }
                                throw th;
                            }
                        }
                        fileReader.close();
                        bufferedReader2.close();
                    } catch (IOException unused3) {
                        if (fileReader != null) {
                        }
                        if (bufferedReader != null) {
                        }
                        if (TextUtils.isEmpty(sb)) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (fileReader != null) {
                        }
                        if (bufferedReader != null) {
                        }
                        throw th;
                    }
                } catch (IOException unused4) {
                    fileReader = null;
                    if (fileReader != null) {
                        fileReader.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (TextUtils.isEmpty(sb)) {
                    }
                } catch (Throwable th4) {
                    th = th4;
                    fileReader = null;
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (IOException unused5) {
                            throw th;
                        }
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
                if (TextUtils.isEmpty(sb)) {
                    C2712b a = C2711a.m2072a(false).mo39763a(m1842e("stats/events"), mo33442i(), sb.toString());
                    mo33438d(a.mo39775e());
                    if (a.mo39766a() == EnumC2713c.SUCCESS) {
                        if (C2718c.f1804a) {
                            C2718c.m2092b("statEvents success : %s", a.mo39773d());
                        }
                        if (!TextUtils.isEmpty(a.mo39771c()) && C2718c.f1804a) {
                            C2718c.m2093c("statEvents warning : %s", a.mo39771c());
                        }
                    } else if (C2718c.f1804a) {
                        C2718c.m2094d("statEvents fail : %s", a.mo39771c());
                    }
                    if (a.mo39766a() == EnumC2713c.SUCCESS) {
                        if (this.f1490n.exists()) {
                            this.f1490n.delete();
                        }
                        this.f1492p = System.currentTimeMillis();
                        if (this.f1493q) {
                            this.f1482h.mo33390a(false);
                            this.f1493q = false;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: e */
    private String m1842e(String str) {
        return String.format("https://%s/api/v2/android/%s/%s", C2717b.f1803a, this.f1480f, str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0059 A[SYNTHETIC, Splitter:B:24:0x0059] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x005e A[Catch:{ IOException -> 0x0061 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    private void m1843f(String str) {
        FileWriter fileWriter;
        Throwable th;
        BufferedWriter bufferedWriter;
        BufferedWriter bufferedWriter2 = null;
        try {
            if (!this.f1490n.exists()) {
                this.f1490n.getParentFile().mkdirs();
                this.f1490n.createNewFile();
            }
            if (this.f1490n.length() >= WebAppInformation.maxCacheSize) {
                this.f1490n.delete();
                this.f1490n.createNewFile();
            }
            fileWriter = new FileWriter(this.f1490n, true);
            try {
                bufferedWriter = new BufferedWriter(fileWriter);
            } catch (IOException unused) {
                if (bufferedWriter2 != null) {
                }
                if (fileWriter == null) {
                }
                fileWriter.close();
            } catch (Throwable th2) {
                th = th2;
                if (bufferedWriter2 != null) {
                }
                if (fileWriter != null) {
                }
                throw th;
            }
            try {
                bufferedWriter.write(str);
                bufferedWriter.newLine();
                bufferedWriter.flush();
                mo33440g();
                try {
                    bufferedWriter.close();
                } catch (IOException unused2) {
                    return;
                }
            } catch (IOException unused3) {
                bufferedWriter2 = bufferedWriter;
                if (bufferedWriter2 != null) {
                }
                if (fileWriter == null) {
                }
                fileWriter.close();
            } catch (Throwable th3) {
                th = th3;
                bufferedWriter2 = bufferedWriter;
                if (bufferedWriter2 != null) {
                }
                if (fileWriter != null) {
                }
                throw th;
            }
        } catch (IOException unused4) {
            fileWriter = null;
            if (bufferedWriter2 != null) {
                bufferedWriter2.close();
            }
            if (fileWriter == null) {
                return;
            }
            fileWriter.close();
        } catch (Throwable th4) {
            th = th4;
            fileWriter = null;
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
    private boolean m1844j() {
        if (this.f1491o == null) {
            return false;
        }
        if (this.f1493q) {
            return true;
        }
        return this.f1491o.longValue() * 1000 < System.currentTimeMillis() - this.f1492p;
    }

    /* access modifiers changed from: protected */
    @Override // com.p065io.liquidlink.p070e.AbstractHandlerC2085n
    /* renamed from: a */
    public ThreadPoolExecutor mo33415a() {
        return null;
    }

    /* access modifiers changed from: protected */
    @Override // com.p065io.liquidlink.p070e.AbstractHandlerC2085n
    /* renamed from: b */
    public ThreadPoolExecutor mo33416b() {
        return null;
    }

    /* access modifiers changed from: protected */
    @Override // com.p065io.liquidlink.p070e.AbstractHandlerC2085n
    /* renamed from: d */
    public void mo33418d() {
        super.mo33418d();
    }

    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 21) {
            m1843f((String) ((C2086o) message.obj).mo33443a());
        } else if (i == 22) {
            if (m1844j()) {
                m1841c();
            }
        } else if (i == 0) {
            mo33418d();
        }
    }
}
