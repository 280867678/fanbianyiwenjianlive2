package com.io.liquidlink.f;

import android.content.Context;
import android.os.Environment;
import java.io.File;

public class b extends a {
    public b(Context context) {
        super(context);
    }

    private java.lang.String a(java.io.File r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.io.liquidlink.f.b.a(java.io.File):java.lang.String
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
        r0 = 0;
        r0 = new byte[r0];
        r1 = 0;
        r2 = new java.io.RandomAccessFile;
        r3 = "r";
        r2.<init>(r6, r3);
        r3 = r2.length();
        r6 = (int) r3;
        r0 = new byte[r6];
        r2.readFully(r0);
        r2.close();
        r2.close();
        goto L_0x002c;
        goto L_0x002c;
    L_0x001e:
        r6 = move-exception;
        goto L_0x0022;
    L_0x0020:
        r6 = move-exception;
        r2 = r1;
        if (r2 == 0) goto L_0x0027;
        r2.close();
        throw r6;
    L_0x0028:
        r2 = r1;
    L_0x0029:
        if (r2 == 0) goto L_0x002c;
        goto L_0x0018;
        r6 = r0.length;
        if (r6 != 0) goto L_0x0030;
        goto L_0x0035;
        r1 = new java.lang.String;
        r1.<init>(r0);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.io.liquidlink.f.b.a(java.io.File):java.lang.String");
    }

    private boolean a(java.io.File r3, java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = 0;
        r1 = new java.io.FileOutputStream;	 Catch:{ IOException -> 0x001e, all -> 0x0017 }
        r1.<init>(r3);	 Catch:{ IOException -> 0x001e, all -> 0x0017 }
        r3 = r4.getBytes();	 Catch:{ IOException -> 0x0015, all -> 0x0012 }
        r1.write(r3);	 Catch:{ IOException -> 0x0015, all -> 0x0012 }
        r3 = 1;
        r1.close();	 Catch:{ IOException -> 0x0024 }
        goto L_0x0024;
    L_0x0012:
        r3 = move-exception;
        r0 = r1;
        goto L_0x0018;
    L_0x0015:
        r0 = r1;
        goto L_0x001e;
    L_0x0017:
        r3 = move-exception;
    L_0x0018:
        if (r0 == 0) goto L_0x001d;
    L_0x001a:
        r0.close();	 Catch:{ IOException -> 0x001d }
    L_0x001d:
        throw r3;
    L_0x001e:
        if (r0 == 0) goto L_0x0023;
    L_0x0020:
        r0.close();	 Catch:{ IOException -> 0x0023 }
    L_0x0023:
        r3 = 0;
    L_0x0024:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.io.liquidlink.f.b.a(java.io.File, java.lang.String):boolean");
    }

    public boolean b(java.lang.String r4, java.lang.String r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = android.os.Environment.getExternalStorageState();
        r1 = "mounted";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x003c;
    L_0x000c:
        r0 = android.os.Environment.getExternalStorageDirectory();
        r1 = new java.io.File;	 Catch:{ Exception -> 0x003c }
        r2 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x003c }
        r2.<init>();	 Catch:{ Exception -> 0x003c }
        r0 = r0.getAbsolutePath();	 Catch:{ Exception -> 0x003c }
        r2.append(r0);	 Catch:{ Exception -> 0x003c }
        r0 = "/Installation";	 Catch:{ Exception -> 0x003c }
        r2.append(r0);	 Catch:{ Exception -> 0x003c }
        r0 = r2.toString();	 Catch:{ Exception -> 0x003c }
        r1.<init>(r0, r4);	 Catch:{ Exception -> 0x003c }
        r4 = r1.getParentFile();	 Catch:{ Exception -> 0x003c }
        r0 = r4.exists();	 Catch:{ Exception -> 0x003c }
        if (r0 != 0) goto L_0x0037;	 Catch:{ Exception -> 0x003c }
    L_0x0034:
        r4.mkdirs();	 Catch:{ Exception -> 0x003c }
    L_0x0037:
        r4 = r3.a(r1, r5);	 Catch:{ Exception -> 0x003c }
        return r4;
    L_0x003c:
        r4 = 0;
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.io.liquidlink.f.b.b(java.lang.String, java.lang.String):boolean");
    }

    public java.lang.String c(java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = android.os.Environment.getExternalStorageState();
        r1 = "mounted";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x002f;
    L_0x000c:
        r0 = android.os.Environment.getExternalStorageDirectory();
        r1 = new java.io.File;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r0 = r0.getAbsolutePath();
        r2.append(r0);
        r0 = "/Installation";
        r2.append(r0);
        r0 = r2.toString();
        r1.<init>(r0, r4);
        r4 = r3.a(r1);	 Catch:{ Exception -> 0x002f }
        return r4;
    L_0x002f:
        r4 = 0;
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.io.liquidlink.f.b.c(java.lang.String):java.lang.String");
    }

    public boolean d(String str) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return false;
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(externalStorageDirectory.getAbsolutePath());
        stringBuilder.append("/Installation");
        return new File(stringBuilder.toString(), str).delete();
    }
}
