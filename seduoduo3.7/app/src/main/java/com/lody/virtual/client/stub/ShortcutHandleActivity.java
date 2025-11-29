package com.lody.virtual.client.stub;

import android.app.Activity;

/* loaded from: classes2.dex */
public class ShortcutHandleActivity extends Activity {
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x002f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r8) {
        /*
            r7 = this;
            super.onCreate(r8)
            r7.finish()
            android.content.Intent r8 = r7.getIntent()
            if (r8 != 0) goto Ld
            return
        Ld:
            r0 = 0
            java.lang.String r1 = "_VA_|_user_id_"
            int r1 = r8.getIntExtra(r1, r0)
            java.lang.String r2 = "_VA_|_splash_"
            java.lang.String r2 = r8.getStringExtra(r2)
            java.lang.String r3 = "_VA_|_uri_"
            java.lang.String r3 = r8.getStringExtra(r3)
            r4 = 0
            if (r2 == 0) goto L2c
            android.content.Intent r2 = android.content.Intent.parseUri(r2, r0)     // Catch: java.net.URISyntaxException -> L28
            goto L2d
        L28:
            r2 = move-exception
            r2.printStackTrace()
        L2c:
            r2 = r4
        L2d:
            if (r3 == 0) goto L38
            android.content.Intent r0 = android.content.Intent.parseUri(r3, r0)     // Catch: java.net.URISyntaxException -> L34
            goto L39
        L34:
            r0 = move-exception
            r0.printStackTrace()
        L38:
            r0 = r4
        L39:
            if (r0 != 0) goto L3c
            return
        L3c:
            android.os.Bundle r8 = r8.getExtras()
            if (r8 == 0) goto L6a
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>(r8)
            java.util.Set r8 = r8.keySet()
            java.util.Iterator r8 = r8.iterator()
        L4f:
            boolean r5 = r8.hasNext()
            if (r5 == 0) goto L67
            java.lang.Object r5 = r8.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r6 = "_VA_"
            boolean r6 = r5.startsWith(r6)
            if (r6 == 0) goto L4f
            r3.remove(r5)
            goto L4f
        L67:
            r0.putExtras(r3)
        L6a:
            int r8 = android.os.Build.VERSION.SDK_INT
            r3 = 15
            if (r8 < r3) goto L73
            r0.setSelector(r4)
        L73:
            if (r2 != 0) goto L82
            com.lody.virtual.client.ipc.VActivityManager r8 = com.lody.virtual.client.ipc.VActivityManager.get()     // Catch: java.lang.Throwable -> L7d
            r8.startActivity(r0, r1)     // Catch: java.lang.Throwable -> L7d
            goto La4
        L7d:
            r8 = move-exception
            r8.printStackTrace()
            goto La4
        L82:
            java.lang.String r8 = "KEY_INTENT"
            r2.putExtra(r8, r0)
            java.lang.String r8 = "KEY_USER"
            r2.putExtra(r8, r1)
            java.lang.String r8 = r0.getPackage()
            if (r8 != 0) goto L9c
            android.content.ComponentName r0 = r0.getComponent()
            if (r0 == 0) goto L9c
            java.lang.String r8 = r0.getPackageName()
        L9c:
            java.lang.String r0 = "MODEL_ARGUMENT"
            r2.putExtra(r0, r8)
            r7.startActivity(r2)
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lody.virtual.client.stub.ShortcutHandleActivity.onCreate(android.os.Bundle):void");
    }
}
