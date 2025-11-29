package com.p037io.liquidlink.p042e;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import com.gen.p031mh.webapps.listener.WebAppInformation;
import com.p037io.liquidlink.C3039a;
import com.p037io.liquidlink.C3046c;
import com.p037io.liquidlink.p039b.C3045b;
import com.p054pm.liquidlink.p057c.C3589b;
import com.p054pm.liquidlink.p057c.C3591d;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: com.io.liquidlink.e.p */
/* loaded from: classes7.dex */
public class HandlerC3071p extends AbstractHandlerC3069n {

    /* renamed from: n */
    private File f1327n;

    /* renamed from: o */
    private Long f1328o;

    /* renamed from: q */
    private boolean f1330q;

    /* renamed from: m */
    private C3591d f1326m = C3591d.m1387a(HandlerC3071p.class);

    /* renamed from: p */
    private long f1329p = System.currentTimeMillis();

    public HandlerC3071p(Context context, Looper looper, C3039a aVar, C3046c cVar, C3045b bVar) {
        super(context, looper, aVar, cVar, bVar);
        this.f1327n = new File(context.getFilesDir(), "AliveLog.txt");
        this.f1330q = cVar.m1587f();
        bVar.m1616a(new C3072q(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m1527c() {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p037io.liquidlink.p042e.HandlerC3071p.m1527c():void");
    }

    /* renamed from: e */
    private String m1525e(String str) {
        return String.format("https://%s/api/v2/android/%s/%s", C3589b.f1495a, this.f1316f, str);
    }

    /* renamed from: f */
    private void m1524f(String str) {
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
            m1536g();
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
    private boolean m1523j() {
        if (this.f1328o == null) {
            return false;
        }
        if (this.f1330q) {
            return true;
        }
        return this.f1328o.longValue() * 1000 < System.currentTimeMillis() - this.f1329p;
    }

    @Override // com.p037io.liquidlink.p042e.AbstractHandlerC3069n
    /* renamed from: a */
    protected ThreadPoolExecutor mo1530a() {
        return null;
    }

    @Override // com.p037io.liquidlink.p042e.AbstractHandlerC3069n
    /* renamed from: b */
    protected ThreadPoolExecutor mo1528b() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.p037io.liquidlink.p042e.AbstractHandlerC3069n
    /* renamed from: d */
    public void mo1526d() {
        super.mo1526d();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 21) {
            m1524f((String) ((C3070o) message.obj).m1533a());
        } else if (i == 22) {
            if (m1523j()) {
                m1527c();
            }
        } else if (i == 0) {
            mo1526d();
        }
    }
}
