package com.ta.utdid2.device;

import android.content.Context;
import android.os.Binder;
import android.text.TextUtils;
import com.amazonaws.services.s3.internal.Constants;
import com.facebook.stetho.dumpapp.Framer;
import com.seven.movie.common.utils.IOUtils;
import com.ta.utdid2.a.a.b;
import com.ta.utdid2.a.a.f;
import com.ta.utdid2.a.a.g;
import java.io.File;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.crypto.signers.PSSSigner;

public class c {
    private static c a;
    private static final Object e = new Object();
    private static final String k;
    private com.ta.utdid2.b.a.c a = null;
    private d a = null;
    private com.ta.utdid2.b.a.c b = null;
    private Pattern b = Pattern.compile("[^0-9a-zA-Z=/+]+");
    private String h = null;
    private String i = "xx_utdid_key";
    private String j = "xx_utdid_domain";
    private Context mContext = null;

    private void h(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.ta.utdid2.device.c.h(java.lang.String):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = "mqBRboGZkQPcAkyk";
        r1 = r3.f();
        if (r1 == 0) goto L_0x0045;
        r1 = r3.b(r4);
        if (r1 == 0) goto L_0x0045;
        r1 = "\n";
        r1 = r4.endsWith(r1);
        if (r1 == 0) goto L_0x0021;
        r1 = 0;
        r2 = r4.length();
        r2 = r2 + -1;
        r4 = r4.substring(r1, r2);
        r1 = 24;
        r2 = r4.length();
        if (r1 != r2) goto L_0x0045;
        r1 = 0;
        r2 = r3.mContext;
        r2 = r2.getContentResolver();
        r1 = android.provider.Settings.System.getString(r2, r0);
        goto L_0x0036;
        r1 = r3.b(r1);
        if (r1 != 0) goto L_0x0045;
        r1 = r3.mContext;
        r1 = r1.getContentResolver();
        android.provider.Settings.System.putString(r1, r0, r4);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.device.c.h(java.lang.String):void");
    }

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(".UTSystemConfig");
        stringBuilder.append(File.separator);
        stringBuilder.append("Global");
        k = stringBuilder.toString();
    }

    private c(Context context) {
        this.mContext = context;
        this.b = new com.ta.utdid2.b.a.c(context, k, "Alvin2", false, true);
        this.a = new com.ta.utdid2.b.a.c(context, ".DataStorage", "ContextData", false, true);
        this.a = new d();
        this.i = String.format("K_%d", new Object[]{Integer.valueOf(g.a(this.i))});
        this.j = String.format("D_%d", new Object[]{Integer.valueOf(g.a(this.j))});
    }

    private void c() {
        com.ta.utdid2.b.a.c cVar = this.b;
        if (cVar != null) {
            if (g.a(cVar.getString("UTDID2"))) {
                String string = this.b.getString("UTDID");
                if (!g.a(string)) {
                    f(string);
                }
            }
            Object obj = null;
            String str = "DID";
            if (!g.a(this.b.getString(str))) {
                this.b.remove(str);
                obj = 1;
            }
            str = "EI";
            if (!g.a(this.b.getString(str))) {
                this.b.remove(str);
                obj = 1;
            }
            str = "SI";
            if (!g.a(this.b.getString(str))) {
                this.b.remove(str);
                obj = 1;
            }
            if (obj != null) {
                this.b.commit();
            }
        }
    }

    public static c a(Context context) {
        if (context != null && a == null) {
            synchronized (e) {
                if (a == null) {
                    a = new c(context);
                    a.c();
                }
            }
        }
        return a;
    }

    private void f(String str) {
        if (b(str)) {
            if (str.endsWith(IOUtils.LINE_SEPARATOR_UNIX)) {
                str = str.substring(0, str.length() - 1);
            }
            if (str.length() == 24) {
                com.ta.utdid2.b.a.c cVar = this.b;
                if (cVar != null) {
                    cVar.putString("UTDID2", str);
                    this.b.commit();
                }
            }
        }
    }

    private void g(String str) {
        if (str != null) {
            com.ta.utdid2.b.a.c cVar = this.a;
            if (cVar != null && !str.equals(cVar.getString(this.i))) {
                this.a.putString(this.i, str);
                this.a.commit();
            }
        }
    }

    private void i(java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = "dxCRMxhQkdGePGnp";
        r1 = r2.mContext;	 Catch:{ Exception -> 0x000d }
        r1 = r1.getContentResolver();	 Catch:{ Exception -> 0x000d }
        r1 = android.provider.Settings.System.getString(r1, r0);	 Catch:{ Exception -> 0x000d }
        goto L_0x000e;
    L_0x000d:
        r1 = 0;
    L_0x000e:
        r1 = r3.equals(r1);
        if (r1 != 0) goto L_0x001d;
    L_0x0014:
        r1 = r2.mContext;	 Catch:{ Exception -> 0x001d }
        r1 = r1.getContentResolver();	 Catch:{ Exception -> 0x001d }
        android.provider.Settings.System.putString(r1, r0, r3);	 Catch:{ Exception -> 0x001d }
    L_0x001d:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.device.c.i(java.lang.String):void");
    }

    private void j(String str) {
        if (f() && str != null) {
            i(str);
        }
    }

    private String g() {
        com.ta.utdid2.b.a.c cVar = this.b;
        if (cVar != null) {
            String string = cVar.getString("UTDID2");
            if (!(g.a(string) || this.a.c(string) == null)) {
                return string;
            }
        }
        return null;
    }

    private boolean b(String str) {
        if (str != null) {
            if (str.endsWith(IOUtils.LINE_SEPARATOR_UNIX)) {
                str = str.substring(0, str.length() - 1);
            }
            return 24 == str.length() && this.b.matcher(str).find() == null;
        }
    }

    public synchronized String getValue() {
        if (this.h != null) {
            return this.h;
        }
        return h();
    }

    public synchronized String h() {
        this.h = i();
        if (TextUtils.isEmpty(this.h)) {
            try {
                byte[] c = c();
                if (c != null) {
                    this.h = b.encodeToString(c, 2);
                    f(this.h);
                    String c2 = this.a.c(c);
                    if (c2 != null) {
                        j(c2);
                        g(c2);
                    }
                    return this.h;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }
        return this.h;
    }

    public synchronized java.lang.String i() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        monitor-enter(r6);
        r0 = "";	 Catch:{ all -> 0x00e5 }
        r1 = r6.mContext;	 Catch:{ Exception -> 0x000f }
        r1 = r1.getContentResolver();	 Catch:{ Exception -> 0x000f }
        r2 = "mqBRboGZkQPcAkyk";	 Catch:{ Exception -> 0x000f }
        r0 = android.provider.Settings.System.getString(r1, r2);	 Catch:{ Exception -> 0x000f }
    L_0x000f:
        r1 = r6.b(r0);	 Catch:{ all -> 0x00e5 }
        if (r1 == 0) goto L_0x0017;
    L_0x0015:
        monitor-exit(r6);
        return r0;
    L_0x0017:
        r0 = new com.ta.utdid2.device.e;	 Catch:{ all -> 0x00e5 }
        r0.<init>();	 Catch:{ all -> 0x00e5 }
        r1 = 0;
        r2 = 0;
        r3 = r6.mContext;	 Catch:{ Exception -> 0x002b }
        r3 = r3.getContentResolver();	 Catch:{ Exception -> 0x002b }
        r4 = "dxCRMxhQkdGePGnp";	 Catch:{ Exception -> 0x002b }
        r3 = android.provider.Settings.System.getString(r3, r4);	 Catch:{ Exception -> 0x002b }
        goto L_0x002c;
    L_0x002b:
        r3 = r2;
    L_0x002c:
        r4 = com.ta.utdid2.a.a.g.a(r3);	 Catch:{ all -> 0x00e5 }
        if (r4 != 0) goto L_0x0083;	 Catch:{ all -> 0x00e5 }
    L_0x0032:
        r4 = r0.e(r3);	 Catch:{ all -> 0x00e5 }
        r5 = r6.b(r4);	 Catch:{ all -> 0x00e5 }
        if (r5 == 0) goto L_0x0041;	 Catch:{ all -> 0x00e5 }
    L_0x003c:
        r6.h(r4);	 Catch:{ all -> 0x00e5 }
        monitor-exit(r6);
        return r4;
    L_0x0041:
        r4 = r0.d(r3);	 Catch:{ all -> 0x00e5 }
        r5 = r6.b(r4);	 Catch:{ all -> 0x00e5 }
        if (r5 == 0) goto L_0x0066;	 Catch:{ all -> 0x00e5 }
    L_0x004b:
        r5 = r6.a;	 Catch:{ all -> 0x00e5 }
        r4 = r5.c(r4);	 Catch:{ all -> 0x00e5 }
        r5 = com.ta.utdid2.a.a.g.a(r4);	 Catch:{ all -> 0x00e5 }
        if (r5 != 0) goto L_0x0066;	 Catch:{ all -> 0x00e5 }
    L_0x0057:
        r6.j(r4);	 Catch:{ all -> 0x00e5 }
        r4 = r6.mContext;	 Catch:{ Exception -> 0x0066 }
        r4 = r4.getContentResolver();	 Catch:{ Exception -> 0x0066 }
        r5 = "dxCRMxhQkdGePGnp";	 Catch:{ Exception -> 0x0066 }
        r3 = android.provider.Settings.System.getString(r4, r5);	 Catch:{ Exception -> 0x0066 }
    L_0x0066:
        r4 = r6.a;	 Catch:{ all -> 0x00e5 }
        r4 = r4.d(r3);	 Catch:{ all -> 0x00e5 }
        r5 = r6.b(r4);	 Catch:{ all -> 0x00e5 }
        if (r5 == 0) goto L_0x0084;	 Catch:{ all -> 0x00e5 }
    L_0x0072:
        r6.h = r4;	 Catch:{ all -> 0x00e5 }
        r6.f(r4);	 Catch:{ all -> 0x00e5 }
        r6.g(r3);	 Catch:{ all -> 0x00e5 }
        r0 = r6.h;	 Catch:{ all -> 0x00e5 }
        r6.h(r0);	 Catch:{ all -> 0x00e5 }
        r0 = r6.h;	 Catch:{ all -> 0x00e5 }
        monitor-exit(r6);
        return r0;
    L_0x0083:
        r1 = 1;
    L_0x0084:
        r3 = r6.g();	 Catch:{ all -> 0x00e5 }
        r4 = r6.b(r3);	 Catch:{ all -> 0x00e5 }
        if (r4 == 0) goto L_0x00a3;	 Catch:{ all -> 0x00e5 }
    L_0x008e:
        r0 = r6.a;	 Catch:{ all -> 0x00e5 }
        r0 = r0.c(r3);	 Catch:{ all -> 0x00e5 }
        if (r1 == 0) goto L_0x0099;	 Catch:{ all -> 0x00e5 }
    L_0x0096:
        r6.j(r0);	 Catch:{ all -> 0x00e5 }
    L_0x0099:
        r6.h(r3);	 Catch:{ all -> 0x00e5 }
        r6.g(r0);	 Catch:{ all -> 0x00e5 }
        r6.h = r3;	 Catch:{ all -> 0x00e5 }
        monitor-exit(r6);
        return r3;
    L_0x00a3:
        r3 = r6.a;	 Catch:{ all -> 0x00e5 }
        r4 = r6.i;	 Catch:{ all -> 0x00e5 }
        r3 = r3.getString(r4);	 Catch:{ all -> 0x00e5 }
        r4 = com.ta.utdid2.a.a.g.a(r3);	 Catch:{ all -> 0x00e5 }
        if (r4 != 0) goto L_0x00e3;	 Catch:{ all -> 0x00e5 }
    L_0x00b1:
        r0 = r0.d(r3);	 Catch:{ all -> 0x00e5 }
        r4 = r6.b(r0);	 Catch:{ all -> 0x00e5 }
        if (r4 != 0) goto L_0x00c1;	 Catch:{ all -> 0x00e5 }
    L_0x00bb:
        r0 = r6.a;	 Catch:{ all -> 0x00e5 }
        r0 = r0.d(r3);	 Catch:{ all -> 0x00e5 }
    L_0x00c1:
        r3 = r6.b(r0);	 Catch:{ all -> 0x00e5 }
        if (r3 == 0) goto L_0x00e3;	 Catch:{ all -> 0x00e5 }
    L_0x00c7:
        r3 = r6.a;	 Catch:{ all -> 0x00e5 }
        r3 = r3.c(r0);	 Catch:{ all -> 0x00e5 }
        r4 = com.ta.utdid2.a.a.g.a(r0);	 Catch:{ all -> 0x00e5 }
        if (r4 != 0) goto L_0x00e3;	 Catch:{ all -> 0x00e5 }
    L_0x00d3:
        r6.h = r0;	 Catch:{ all -> 0x00e5 }
        if (r1 == 0) goto L_0x00da;	 Catch:{ all -> 0x00e5 }
    L_0x00d7:
        r6.j(r3);	 Catch:{ all -> 0x00e5 }
    L_0x00da:
        r0 = r6.h;	 Catch:{ all -> 0x00e5 }
        r6.f(r0);	 Catch:{ all -> 0x00e5 }
        r0 = r6.h;	 Catch:{ all -> 0x00e5 }
        monitor-exit(r6);
        return r0;
    L_0x00e3:
        monitor-exit(r6);
        return r2;
    L_0x00e5:
        r0 = move-exception;
        monitor-exit(r6);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.device.c.i():java.lang.String");
    }

    private byte[] c() throws java.lang.Exception {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = new java.io.ByteArrayOutputStream;
        r0.<init>();
        r1 = java.lang.System.currentTimeMillis();
        r3 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        r1 = r1 / r3;
        r2 = (int) r1;
        r1 = new java.util.Random;
        r1.<init>();
        r1 = r1.nextInt();
        r2 = com.ta.utdid2.a.a.d.getBytes(r2);
        r1 = com.ta.utdid2.a.a.d.getBytes(r1);
        r3 = 4;
        r4 = 0;
        r0.write(r2, r4, r3);
        r0.write(r1, r4, r3);
        r1 = 3;
        r0.write(r1);
        r0.write(r4);
        r1 = r5.mContext;	 Catch:{ Exception -> 0x0034 }
        r1 = com.ta.utdid2.a.a.e.a(r1);	 Catch:{ Exception -> 0x0034 }
        goto L_0x004e;
    L_0x0034:
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "";
        r1.append(r2);
        r2 = new java.util.Random;
        r2.<init>();
        r2 = r2.nextInt();
        r1.append(r2);
        r1 = r1.toString();
    L_0x004e:
        r1 = com.ta.utdid2.a.a.g.a(r1);
        r1 = com.ta.utdid2.a.a.d.getBytes(r1);
        r0.write(r1, r4, r3);
        r1 = r0.toByteArray();
        r1 = b(r1);
        r1 = com.ta.utdid2.a.a.g.a(r1);
        r1 = com.ta.utdid2.a.a.d.getBytes(r1);
        r0.write(r1);
        r0 = r0.toByteArray();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.device.c.c():byte[]");
    }

    public static String b(byte[] bArr) throws Exception {
        byte[] bArr2 = new byte[]{(byte) 69, (byte) 114, (byte) 116, (byte) -33, (byte) 125, (byte) -54, (byte) -31, (byte) 86, (byte) -11, (byte) 11, (byte) -78, (byte) -96, (byte) -17, (byte) -99, (byte) 64, (byte) 23, (byte) -95, (byte) -126, (byte) -82, (byte) -64, (byte) 113, (byte) 116, (byte) -16, (byte) -103, (byte) 49, (byte) -30, (byte) 9, (byte) -39, Framer.ENTER_FRAME_PREFIX, (byte) -80, PSSSigner.TRAILER_IMPLICIT, (byte) -78, (byte) -117, TarConstants.LF_DIR, (byte) 30, (byte) -122, (byte) 64, (byte) -104, (byte) 74, (byte) -49, (byte) 106, (byte) 85, (byte) -38, (byte) -93};
        Mac instance = Mac.getInstance(Constants.HMAC_SHA1_ALGORITHM);
        instance.init(new SecretKeySpec(f.a(bArr2), instance.getAlgorithm()));
        return b.encodeToString(instance.doFinal(bArr), 2);
    }

    private boolean f() {
        return this.mContext.checkPermission("android.permission.WRITE_SETTINGS", Binder.getCallingPid(), Binder.getCallingUid()) == 0;
    }
}
