package com.io.liquidlink.e;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import com.gen.mh.webapps.listener.WebAppInformation;
import com.io.liquidlink.a;
import com.io.liquidlink.b.b;
import com.io.liquidlink.c;
import com.pm.liquidlink.c.d;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes7.dex */
public class p extends n {
    private File n;
    private Long o;
    private boolean q;
    private d m = d.a(p.class);
    private long p = System.currentTimeMillis();

    public p(Context context, Looper looper, a aVar, c cVar, b bVar) {
        super(context, looper, aVar, cVar, bVar);
        this.n = new File(context.getFilesDir(), "AliveLog.txt");
        this.q = cVar.f();
        bVar.a(new q(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void c() {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.io.liquidlink.e.p.c():void");
    }

    private String e(String str) {
        return String.format("https://%s/api/v2/android/%s/%s", com.pm.liquidlink.c.b.a, this.f, str);
    }

    private void f(String str) {
        FileWriter fileWriter;
        Throwable th;
        BufferedWriter bufferedWriter;
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                if (!this.n.exists()) {
                    this.n.getParentFile().mkdirs();
                    this.n.createNewFile();
                }
                if (this.n.length() >= WebAppInformation.maxCacheSize) {
                    this.n.delete();
                    this.n.createNewFile();
                }
                fileWriter = new FileWriter(this.n, true);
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
            g();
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

    private boolean j() {
        if (this.o == null) {
            return false;
        }
        if (this.q) {
            return true;
        }
        return this.o.longValue() * 1000 < System.currentTimeMillis() - this.p;
    }

    @Override // com.io.liquidlink.e.n
    protected ThreadPoolExecutor a() {
        return null;
    }

    @Override // com.io.liquidlink.e.n
    protected ThreadPoolExecutor b() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.io.liquidlink.e.n
    public void d() {
        super.d();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 21) {
            f((String) ((o) message.obj).a());
        } else if (i == 22) {
            if (j()) {
                c();
            }
        } else if (i == 0) {
            d();
        }
    }
}
