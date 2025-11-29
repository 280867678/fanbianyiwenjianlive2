package com.youdao.sdk.app.other;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentLinkedQueue;

public class e {
    private d a;
    private a b;
    private b c = null;
    private volatile ConcurrentLinkedQueue<String> d = null;
    private com.youdao.sdk.app.other.p.a e;
    private Context f;

    class a extends Handler {
        final /* synthetic */ e a;

        a(e eVar) {
            this.a = eVar;
        }

        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                if (this.a.a != null && this.a.a.a() >= 16) {
                    this.a.c();
                }
            } else if (i == 2) {
                this.a.c();
            } else if (i == 3) {
                String str = (String) message.obj;
                if (this.a.a != null) {
                    i = this.a.a.a();
                    if (i < 512 && this.a.a.a(str) > 0) {
                        if (i >= 16) {
                            this.a.c();
                        } else if (i == 0) {
                            removeMessages(2);
                            sendEmptyMessageDelayed(2, 15000);
                        }
                    }
                }
            }
        }
    }

    class b implements Runnable {
        Handler a;
        final /* synthetic */ e b;

        private b(e eVar) {
            this.b = eVar;
            this.a = null;
        }

        public void run() {
            Looper.prepare();
            this.a = new a(this.b);
            Looper.loop();
        }
    }

    public e(android.content.Context r4, java.lang.String r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r3.<init>();
        r0 = 0;
        r3.c = r0;
        r3.d = r0;
        if (r4 != 0) goto L_0x000b;
    L_0x000a:
        return;
    L_0x000b:
        r1 = r4.getApplicationContext();
        r3.f = r1;
        r1 = new com.youdao.sdk.app.other.a;
        r1.<init>(r4);
        r3.b = r1;
        r1 = r4.getApplicationContext();	 Catch:{ SQLiteException -> 0x0022 }
        r2 = 0;	 Catch:{ SQLiteException -> 0x0022 }
        r5 = r1.openOrCreateDatabase(r5, r2, r0);	 Catch:{ SQLiteException -> 0x0022 }
        goto L_0x0023;
    L_0x0022:
        r5 = r0;
    L_0x0023:
        if (r5 == 0) goto L_0x002c;
    L_0x0025:
        r1 = new com.youdao.sdk.app.other.d;
        r1.<init>(r5);
        r3.a = r1;
    L_0x002c:
        r5 = new com.youdao.sdk.app.other.p$a;
        r4 = r4.getApplicationContext();
        r5.<init>(r4);
        r3.e = r5;
        r4 = new com.youdao.sdk.app.other.e$b;
        r4.<init>();
        r3.c = r4;
        r4 = new java.lang.Thread;
        r5 = r3.c;
        r4.<init>(r5);
        r4.start();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.app.other.e.<init>(android.content.Context, java.lang.String):void");
    }

    private synchronized void c() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r6 = this;
        monitor-enter(r6);
        r0 = r6.a;	 Catch:{ all -> 0x0070 }
        if (r0 != 0) goto L_0x0007;
    L_0x0005:
        monitor-exit(r6);
        return;
    L_0x0007:
        r0 = r6.a;	 Catch:{ all -> 0x0070 }
        r0 = r0.a();	 Catch:{ all -> 0x0070 }
        if (r0 != 0) goto L_0x0011;
    L_0x000f:
        monitor-exit(r6);
        return;
    L_0x0011:
        r0 = r6.a;	 Catch:{ all -> 0x0070 }
        r0 = r0.b();	 Catch:{ all -> 0x0070 }
        r2 = new java.lang.StringBuffer;	 Catch:{ all -> 0x0070 }
        r2.<init>();	 Catch:{ all -> 0x0070 }
        r3 = r6.a;	 Catch:{ all -> 0x0070 }
        r3 = r3.a(r0);	 Catch:{ all -> 0x0070 }
        r4 = 91;
        r2.append(r4);	 Catch:{ Exception -> 0x006b, all -> 0x0066 }
        r4 = r3.moveToFirst();	 Catch:{ Exception -> 0x006b, all -> 0x0066 }
        if (r4 == 0) goto L_0x0061;	 Catch:{ Exception -> 0x006b, all -> 0x0066 }
    L_0x002d:
        r4 = 0;	 Catch:{ Exception -> 0x006b, all -> 0x0066 }
        r5 = r3.getString(r4);	 Catch:{ Exception -> 0x006b, all -> 0x0066 }
        r2.append(r5);	 Catch:{ Exception -> 0x006b, all -> 0x0066 }
    L_0x0035:
        r5 = r3.moveToNext();	 Catch:{ Exception -> 0x006b, all -> 0x0066 }
        if (r5 == 0) goto L_0x0048;	 Catch:{ Exception -> 0x006b, all -> 0x0066 }
    L_0x003b:
        r5 = 44;	 Catch:{ Exception -> 0x006b, all -> 0x0066 }
        r2.append(r5);	 Catch:{ Exception -> 0x006b, all -> 0x0066 }
        r5 = r3.getString(r4);	 Catch:{ Exception -> 0x006b, all -> 0x0066 }
        r2.append(r5);	 Catch:{ Exception -> 0x006b, all -> 0x0066 }
        goto L_0x0035;	 Catch:{ Exception -> 0x006b, all -> 0x0066 }
    L_0x0048:
        r4 = 93;	 Catch:{ Exception -> 0x006b, all -> 0x0066 }
        r2.append(r4);	 Catch:{ Exception -> 0x006b, all -> 0x0066 }
        r3.close();	 Catch:{ all -> 0x0070 }
        r2 = r2.toString();	 Catch:{ all -> 0x0070 }
        r2 = r6.b(r2);	 Catch:{ all -> 0x0070 }
        if (r2 == 0) goto L_0x005f;	 Catch:{ all -> 0x0070 }
    L_0x005a:
        r2 = r6.a;	 Catch:{ all -> 0x0070 }
        r2.b(r0);	 Catch:{ all -> 0x0070 }
    L_0x005f:
        monitor-exit(r6);
        return;
    L_0x0061:
        r3.close();	 Catch:{ all -> 0x0070 }
        monitor-exit(r6);
        return;
    L_0x0066:
        r0 = move-exception;
        r3.close();	 Catch:{ all -> 0x0070 }
        throw r0;	 Catch:{ all -> 0x0070 }
    L_0x006b:
        r3.close();	 Catch:{ all -> 0x0070 }
        monitor-exit(r6);
        return;
    L_0x0070:
        r0 = move-exception;
        monitor-exit(r6);
        goto L_0x0074;
    L_0x0073:
        throw r0;
    L_0x0074:
        goto L_0x0073;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.app.other.e.c():void");
    }

    private boolean b(java.lang.String r13) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r12 = this;
        r0 = "batchLog";
        r1 = 0;
        if (r13 == 0) goto L_0x00e4;
    L_0x0005:
        r2 = r13.length();
        if (r2 > 0) goto L_0x000d;
    L_0x000b:
        goto L_0x00e4;
    L_0x000d:
        r2 = r12.f;
        if (r2 != 0) goto L_0x0012;
    L_0x0011:
        return r1;
    L_0x0012:
        r2 = new org.apache.http.impl.client.DefaultHttpClient;
        r2.<init>();
        r3 = com.youdao.sdk.app.YouDaoApplication.isForeignVersion();	 Catch:{ Exception -> 0x00d6 }
        if (r3 == 0) goto L_0x0020;	 Catch:{ Exception -> 0x00d6 }
    L_0x001d:
        r3 = "http://openapi-sg.youdao.com/log";	 Catch:{ Exception -> 0x00d6 }
        goto L_0x0022;	 Catch:{ Exception -> 0x00d6 }
    L_0x0020:
        r3 = "http://openapi.youdao.com/log";	 Catch:{ Exception -> 0x00d6 }
    L_0x0022:
        r4 = new org.apache.http.client.methods.HttpPost;	 Catch:{ Exception -> 0x00d6 }
        r4.<init>(r3);	 Catch:{ Exception -> 0x00d6 }
        r3 = "Accept-Encoding";	 Catch:{ Exception -> 0x00d6 }
        r5 = "gzip";	 Catch:{ Exception -> 0x00d6 }
        r4.addHeader(r3, r5);	 Catch:{ Exception -> 0x00d6 }
        r3 = new java.util.ArrayList;	 Catch:{ Exception -> 0x00d6 }
        r3.<init>();	 Catch:{ Exception -> 0x00d6 }
        r5 = r12.b;	 Catch:{ Exception -> 0x00d6 }
        r5 = r5.b();	 Catch:{ Exception -> 0x00d6 }
        r6 = new com.youdao.sdk.ydtranslate.TranslateSdk;	 Catch:{ Exception -> 0x00d6 }
        r6.<init>();	 Catch:{ Exception -> 0x00d6 }
        r7 = new java.util.Random;	 Catch:{ Exception -> 0x00d6 }
        r7.<init>();	 Catch:{ Exception -> 0x00d6 }
        r8 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;	 Catch:{ Exception -> 0x00d6 }
        r7 = r7.nextInt(r8);	 Catch:{ Exception -> 0x00d6 }
        r8 = "";	 Catch:{ Exception -> 0x00d6 }
        r9 = r12.f;	 Catch:{ Exception -> 0x00d6 }
        r10 = com.youdao.sdk.app.YouDaoApplication.mAppKey;	 Catch:{ Exception -> 0x00d6 }
        r11 = java.lang.String.valueOf(r7);	 Catch:{ Exception -> 0x00d6 }
        r6 = r6.sign(r9, r10, r8, r11);	 Catch:{ Exception -> 0x00d6 }
        r9 = "q";	 Catch:{ Exception -> 0x00d6 }
        r5.put(r9, r8);	 Catch:{ Exception -> 0x00d6 }
        r8 = "salt";	 Catch:{ Exception -> 0x00d6 }
        r7 = java.lang.String.valueOf(r7);	 Catch:{ Exception -> 0x00d6 }
        r5.put(r8, r7);	 Catch:{ Exception -> 0x00d6 }
        r7 = "signType";	 Catch:{ Exception -> 0x00d6 }
        r8 = "v1";	 Catch:{ Exception -> 0x00d6 }
        r5.put(r7, r8);	 Catch:{ Exception -> 0x00d6 }
        r7 = "sign";	 Catch:{ Exception -> 0x00d6 }
        r5.put(r7, r6);	 Catch:{ Exception -> 0x00d6 }
        r5.put(r0, r13);	 Catch:{ Exception -> 0x00d6 }
        r13 = "method";	 Catch:{ Exception -> 0x00d6 }
        r5.put(r13, r0);	 Catch:{ Exception -> 0x00d6 }
        r13 = "appKey";	 Catch:{ Exception -> 0x00d6 }
        r0 = com.youdao.sdk.app.YouDaoApplication.mAppKey;	 Catch:{ Exception -> 0x00d6 }
        r5.put(r13, r0);	 Catch:{ Exception -> 0x00d6 }
        r13 = r12.a(r5);	 Catch:{ Exception -> 0x00d6 }
        r13 = com.youdao.sdk.app.EncryptHelper.generateEncryptV1(r13);	 Catch:{ Exception -> 0x00d6 }
        r0 = new org.apache.http.message.BasicNameValuePair;	 Catch:{ Exception -> 0x00d6 }
        r5 = "s";	 Catch:{ Exception -> 0x00d6 }
        r6 = r13[r1];	 Catch:{ Exception -> 0x00d6 }
        r0.<init>(r5, r6);	 Catch:{ Exception -> 0x00d6 }
        r3.add(r0);	 Catch:{ Exception -> 0x00d6 }
        r0 = new org.apache.http.message.BasicNameValuePair;	 Catch:{ Exception -> 0x00d6 }
        r5 = "et";	 Catch:{ Exception -> 0x00d6 }
        r6 = 1;	 Catch:{ Exception -> 0x00d6 }
        r13 = r13[r6];	 Catch:{ Exception -> 0x00d6 }
        r0.<init>(r5, r13);	 Catch:{ Exception -> 0x00d6 }
        r3.add(r0);	 Catch:{ Exception -> 0x00d6 }
        r13 = new org.apache.http.client.entity.UrlEncodedFormEntity;	 Catch:{ Exception -> 0x00d6 }
        r0 = "UTF-8";	 Catch:{ Exception -> 0x00d6 }
        r13.<init>(r3, r0);	 Catch:{ Exception -> 0x00d6 }
        r0 = "Content-Type";	 Catch:{ Exception -> 0x00d6 }
        r3 = "application/x-www-form-urlencoded; charset=utf-8";	 Catch:{ Exception -> 0x00d6 }
        r4.setHeader(r0, r3);	 Catch:{ Exception -> 0x00d6 }
        r4.setEntity(r13);	 Catch:{ Exception -> 0x00d6 }
        r0 = r12.e;	 Catch:{ Exception -> 0x00d6 }
        r0.a(r2);	 Catch:{ Exception -> 0x00d6 }
        r0 = r2.execute(r4);	 Catch:{ Exception -> 0x00d6 }
        r0 = r0.getStatusLine();	 Catch:{ Exception -> 0x00d6 }
        r0 = r0.getStatusCode();	 Catch:{ Exception -> 0x00d6 }
        r0 = r0 / 100;	 Catch:{ Exception -> 0x00d6 }
        r3 = 2;	 Catch:{ Exception -> 0x00d6 }
        if (r0 != r3) goto L_0x00c9;	 Catch:{ Exception -> 0x00d6 }
    L_0x00c8:
        r1 = 1;	 Catch:{ Exception -> 0x00d6 }
    L_0x00c9:
        r13.consumeContent();	 Catch:{ Exception -> 0x00d6 }
    L_0x00cc:
        r13 = r2.getConnectionManager();	 Catch:{ Exception -> 0x00db }
        r13.shutdown();	 Catch:{ Exception -> 0x00db }
        goto L_0x00db;
    L_0x00d4:
        r13 = move-exception;
        goto L_0x00dc;
    L_0x00d6:
        r13 = move-exception;
        r13.printStackTrace();	 Catch:{ all -> 0x00d4 }
        goto L_0x00cc;
    L_0x00db:
        return r1;
    L_0x00dc:
        r0 = r2.getConnectionManager();	 Catch:{ Exception -> 0x00e3 }
        r0.shutdown();	 Catch:{ Exception -> 0x00e3 }
    L_0x00e3:
        throw r13;
    L_0x00e4:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.app.other.e.b(java.lang.String):boolean");
    }

    String a(Map<String, String> map) {
        StringBuilder stringBuilder = new StringBuilder("");
        map = map.entrySet().iterator();
        while (map.hasNext()) {
            Entry entry = (Entry) map.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (!TextUtils.isEmpty(str2)) {
                stringBuilder.append(str);
                stringBuilder.append("=");
                stringBuilder.append(Uri.encode(str2));
                stringBuilder.append(com.alipay.sdk.sys.a.b);
            }
        }
        return stringBuilder.toString();
    }

    public boolean a(String str) {
        d dVar = this.a;
        if ((dVar != null ? dVar.a() : 0) < 512) {
            b bVar = this.c;
            if (bVar != null) {
                Handler handler = bVar.a;
                if (handler != null) {
                    return this.c.a.sendMessage(handler.obtainMessage(3, str));
                }
            }
        }
        return false;
    }

    public void a() {
        this.a.c();
    }

    public void b() {
        b bVar = this.c;
        if (bVar != null) {
            Handler handler = bVar.a;
            if (handler != null) {
                handler.sendEmptyMessage(1);
            }
        }
    }
}
