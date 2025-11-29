package com.io.liquidlink.e;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import com.io.liquidlink.a;
import com.io.liquidlink.b.b;
import com.io.liquidlink.c;
import com.pm.liquidlink.c.d;
import java.io.File;
import java.util.concurrent.ThreadPoolExecutor;

public class p extends n {
    private d m = d.a(p.class);
    private File n;
    private Long o;
    private long p;
    private boolean q;

    public p(Context context, Looper looper, a aVar, c cVar, b bVar) {
        super(context, looper, aVar, cVar, bVar);
        this.n = new File(context.getFilesDir(), "AliveLog.txt");
        this.q = cVar.f();
        this.p = System.currentTimeMillis();
        bVar.a(new q(this));
    }

    private void c() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.io.liquidlink.e.p.c():void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = r5.d;
        r0 = r0.a();
        if (r0 != 0) goto L_0x000e;
        r0 = r5.h;
        r0.c();
        return;
        r0 = r5.e;
        r0 = r0.e();
        if (r0 != 0) goto L_0x0017;
        return;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = r5.n;
        r1 = r1.exists();
        if (r1 != 0) goto L_0x0025;
        return;
        r1 = 0;
        r2 = new java.io.FileReader;
        r3 = r5.n;
        r2.<init>(r3);
        r3 = new java.io.BufferedReader;
        r3.<init>(r2);
        r1 = r3.readLine();
        if (r1 == 0) goto L_0x003c;
        r0.append(r1);
        goto L_0x0032;
        r2.close();
        r3.close();
        goto L_0x0064;
        goto L_0x0064;
    L_0x0045:
        r0 = move-exception;
        r1 = r3;
        goto L_0x004e;
    L_0x0048:
        r1 = r3;
        goto L_0x005a;
    L_0x004a:
        r0 = move-exception;
        goto L_0x004e;
    L_0x004c:
        r0 = move-exception;
        r2 = r1;
        if (r2 == 0) goto L_0x0053;
        r2.close();
        if (r1 == 0) goto L_0x0058;
        r1.close();
        throw r0;
    L_0x0059:
        r2 = r1;
    L_0x005a:
        if (r2 == 0) goto L_0x005f;
        r2.close();
        if (r1 == 0) goto L_0x0064;
        r1.close();
        r1 = android.text.TextUtils.isEmpty(r0);
        if (r1 == 0) goto L_0x006b;
        return;
        r0 = r0.toString();
        r1 = 0;
        r2 = com.pm.liquidlink.b.a.a(r1);
        r3 = "stats/events";
        r3 = r5.e(r3);
        r4 = r5.i();
        r0 = r2.a(r3, r4, r0);
        r2 = r0.e();
        r5.d(r2);
        r2 = r0.a();
        r3 = com.pm.liquidlink.b.c.a;
        r4 = 1;
        if (r2 != r3) goto L_0x00bf;
        r2 = com.pm.liquidlink.c.c.a;
        if (r2 == 0) goto L_0x00a3;
        r2 = new java.lang.Object[r4];
        r3 = r0.d();
        r2[r1] = r3;
        r3 = "statEvents success : %s";
        com.pm.liquidlink.c.c.b(r3, r2);
        r2 = r0.c();
        r2 = android.text.TextUtils.isEmpty(r2);
        if (r2 != 0) goto L_0x00d0;
        r2 = com.pm.liquidlink.c.c.a;
        if (r2 == 0) goto L_0x00d0;
        r2 = new java.lang.Object[r4];
        r3 = r0.c();
        r2[r1] = r3;
        r3 = "statEvents warning : %s";
        com.pm.liquidlink.c.c.c(r3, r2);
        goto L_0x00d0;
        r2 = com.pm.liquidlink.c.c.a;
        if (r2 == 0) goto L_0x00d0;
        r2 = new java.lang.Object[r4];
        r3 = r0.c();
        r2[r1] = r3;
        r3 = "statEvents fail : %s";
        com.pm.liquidlink.c.c.d(r3, r2);
        r0 = r0.a();
        r2 = com.pm.liquidlink.b.c.a;
        if (r0 != r2) goto L_0x00f6;
        r0 = r5.n;
        r0 = r0.exists();
        if (r0 == 0) goto L_0x00e5;
        r0 = r5.n;
        r0.delete();
        r2 = java.lang.System.currentTimeMillis();
        r5.p = r2;
        r0 = r5.q;
        if (r0 == 0) goto L_0x00f6;
        r0 = r5.h;
        r0.a(r1);
        r5.q = r1;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.io.liquidlink.e.p.c():void");
    }

    private String e(String str) {
        return String.format("https://%s/api/v2/android/%s/%s", new Object[]{com.pm.liquidlink.c.b.a, this.f, str});
    }

    private void f(java.lang.String r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = 0;
        r1 = r6.n;	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
        r1 = r1.exists();	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
        if (r1 != 0) goto L_0x0017;	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
    L_0x0009:
        r1 = r6.n;	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
        r1 = r1.getParentFile();	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
        r1.mkdirs();	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
        r1 = r6.n;	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
        r1.createNewFile();	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
    L_0x0017:
        r1 = r6.n;	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
        r1 = r1.length();	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
        r3 = 10485760; // 0xa00000 float:1.469368E-38 double:5.180654E-317;	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
        r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
        if (r5 < 0) goto L_0x002e;	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
    L_0x0024:
        r1 = r6.n;	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
        r1.delete();	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
        r1 = r6.n;	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
        r1.createNewFile();	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
    L_0x002e:
        r1 = new java.io.FileWriter;	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
        r2 = r6.n;	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
        r3 = 1;	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
        r1.<init>(r2, r3);	 Catch:{ IOException -> 0x0062, all -> 0x0055 }
        r2 = new java.io.BufferedWriter;	 Catch:{ IOException -> 0x0063, all -> 0x0053 }
        r2.<init>(r1);	 Catch:{ IOException -> 0x0063, all -> 0x0053 }
        r2.write(r7);	 Catch:{ IOException -> 0x0051, all -> 0x004e }
        r2.newLine();	 Catch:{ IOException -> 0x0051, all -> 0x004e }
        r2.flush();	 Catch:{ IOException -> 0x0051, all -> 0x004e }
        r6.g();	 Catch:{ IOException -> 0x0051, all -> 0x004e }
        r2.close();	 Catch:{ IOException -> 0x006b }
    L_0x004a:
        r1.close();	 Catch:{ IOException -> 0x006b }
        goto L_0x006b;
    L_0x004e:
        r7 = move-exception;
        r0 = r2;
        goto L_0x0057;
    L_0x0051:
        r0 = r2;
        goto L_0x0063;
    L_0x0053:
        r7 = move-exception;
        goto L_0x0057;
    L_0x0055:
        r7 = move-exception;
        r1 = r0;
    L_0x0057:
        if (r0 == 0) goto L_0x005c;
    L_0x0059:
        r0.close();	 Catch:{ IOException -> 0x0061 }
    L_0x005c:
        if (r1 == 0) goto L_0x0061;	 Catch:{ IOException -> 0x0061 }
    L_0x005e:
        r1.close();	 Catch:{ IOException -> 0x0061 }
    L_0x0061:
        throw r7;
    L_0x0062:
        r1 = r0;
    L_0x0063:
        if (r0 == 0) goto L_0x0068;
    L_0x0065:
        r0.close();	 Catch:{ IOException -> 0x006b }
    L_0x0068:
        if (r1 == 0) goto L_0x006b;
    L_0x006a:
        goto L_0x004a;
    L_0x006b:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.io.liquidlink.e.p.f(java.lang.String):void");
    }

    private boolean j() {
        boolean z = false;
        if (this.o == null) {
            return false;
        }
        if (this.q) {
            return true;
        }
        if (this.o.longValue() * 1000 < System.currentTimeMillis() - this.p) {
            z = true;
        }
        return z;
    }

    protected ThreadPoolExecutor a() {
        return null;
    }

    protected ThreadPoolExecutor b() {
        return null;
    }

    protected void d() {
        super.d();
    }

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
