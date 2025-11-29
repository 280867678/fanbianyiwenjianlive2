package com.yanzhenjie.permission.source;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

public class ContextSource extends Source {
    private Context mContext;

    public ContextSource(Context context) {
        this.mContext = context;
    }

    public Context getContext() {
        return this.mContext;
    }

    public void startActivity(Intent intent) {
        Context context = this.mContext;
        if (context instanceof Activity) {
            context.startActivity(intent);
            return;
        }
        intent.addFlags(268435456);
        this.mContext.startActivity(intent);
    }

    public void startActivityForResult(Intent intent, int i) {
        Context context = this.mContext;
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, i);
            return;
        }
        intent.addFlags(268435456);
        this.mContext.startActivity(intent);
    }

    public boolean isShowRationalePermission(java.lang.String r8) {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r7 = this;
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 0;
        r2 = 23;
        if (r0 >= r2) goto L_0x0008;
    L_0x0007:
        return r1;
    L_0x0008:
        r0 = r7.mContext;
        r2 = r0 instanceof android.app.Activity;
        if (r2 == 0) goto L_0x0015;
    L_0x000e:
        r0 = (android.app.Activity) r0;
        r8 = r0.shouldShowRequestPermissionRationale(r8);
        return r8;
    L_0x0015:
        r0 = r0.getPackageManager();
        r2 = r0.getClass();
        r3 = "shouldShowRequestPermissionRationale";	 Catch:{ Exception -> 0x0042 }
        r4 = 1;	 Catch:{ Exception -> 0x0042 }
        r5 = new java.lang.Class[r4];	 Catch:{ Exception -> 0x0042 }
        r6 = java.lang.String.class;	 Catch:{ Exception -> 0x0042 }
        r5[r1] = r6;	 Catch:{ Exception -> 0x0042 }
        r2 = r2.getMethod(r3, r5);	 Catch:{ Exception -> 0x0042 }
        r3 = r2.isAccessible();	 Catch:{ Exception -> 0x0042 }
        if (r3 != 0) goto L_0x0033;	 Catch:{ Exception -> 0x0042 }
    L_0x0030:
        r2.setAccessible(r4);	 Catch:{ Exception -> 0x0042 }
    L_0x0033:
        r3 = new java.lang.Object[r4];	 Catch:{ Exception -> 0x0042 }
        r3[r1] = r8;	 Catch:{ Exception -> 0x0042 }
        r8 = r2.invoke(r0, r3);	 Catch:{ Exception -> 0x0042 }
        r8 = (java.lang.Boolean) r8;	 Catch:{ Exception -> 0x0042 }
        r8 = r8.booleanValue();	 Catch:{ Exception -> 0x0042 }
        return r8;
    L_0x0042:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yanzhenjie.permission.source.ContextSource.isShowRationalePermission(java.lang.String):boolean");
    }
}
