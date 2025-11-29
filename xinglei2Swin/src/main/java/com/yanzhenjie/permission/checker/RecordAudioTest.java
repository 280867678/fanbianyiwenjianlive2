package com.yanzhenjie.permission.checker;

import android.content.Context;

class RecordAudioTest implements PermissionTest {
    private Context mContext;

    public boolean test() throws java.lang.Throwable {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.yanzhenjie.permission.checker.RecordAudioTest.test():boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:305)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 5 more
*/
        /*
        r0 = this;
        r0 = new android.media.MediaRecorder;
        r0.<init>();
        r1 = 1;
        r2 = 0;
        r3 = "permission";
        r4 = "test";
        r2 = java.io.File.createTempFile(r3, r4);
        r0.setAudioSource(r1);
        r3 = 3;
        r0.setOutputFormat(r3);
        r0.setAudioEncoder(r1);
        r3 = r2.getAbsolutePath();
        r0.setOutputFile(r3);
        r0.prepare();
        r0.start();
        r0.stop();
    L_0x0029:
        r0.release();
        goto L_0x002e;
        if (r2 == 0) goto L_0x0039;
        r0 = r2.exists();
        if (r0 == 0) goto L_0x0039;
        r2.delete();
        return r1;
    L_0x003a:
        r3 = r5.mContext;
        r3 = r3.getPackageManager();
        r4 = "android.hardware.microphone";
        r3 = r3.hasSystemFeature(r4);
        r1 = r1 ^ r3;
        r0.stop();
        r0.release();
        goto L_0x004f;
        if (r2 == 0) goto L_0x005a;
        r0 = r2.exists();
        if (r0 == 0) goto L_0x005a;
        r2.delete();
        return r1;
        r1 = move-exception;
        r0.stop();
        r0.release();
        goto L_0x0064;
        if (r2 == 0) goto L_0x006f;
        r0 = r2.exists();
        if (r0 == 0) goto L_0x006f;
        r2.delete();
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yanzhenjie.permission.checker.RecordAudioTest.test():boolean");
    }

    RecordAudioTest(Context context) {
        this.mContext = context;
    }
}
