package com.yanzhenjie.permission.overlay;

import android.content.Context;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.Rationale;
import com.yanzhenjie.permission.RequestExecutor;
import com.yanzhenjie.permission.source.Source;

abstract class BaseRequest implements OverlayRequest {
    private Action<Void> mDenied;
    private Action<Void> mGranted;
    private Rationale<Void> mRationale = new Rationale<Void>() {
        public void showRationale(Context context, Void voidR, RequestExecutor requestExecutor) {
            requestExecutor.execute();
        }
    };
    private Source mSource;

    BaseRequest(Source source) {
        this.mSource = source;
    }

    public final OverlayRequest rationale(Rationale<Void> rationale) {
        this.mRationale = rationale;
        return this;
    }

    public final OverlayRequest onGranted(Action<Void> action) {
        this.mGranted = action;
        return this;
    }

    public final OverlayRequest onDenied(Action<Void> action) {
        this.mDenied = action;
        return this;
    }

    final void showRationale(RequestExecutor requestExecutor) {
        this.mRationale.showRationale(this.mSource.getContext(), null, requestExecutor);
    }

    final void callbackSucceed() {
        Action action = this.mGranted;
        if (action != null) {
            action.onAction(null);
        }
    }

    final void callbackFailed() {
        Action action = this.mDenied;
        if (action != null) {
            action.onAction(null);
        }
    }

    static boolean tryDisplayDialog(android.content.Context r2) {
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
        r0 = new android.app.Dialog;
        r1 = com.yanzhenjie.permission.R.style.Permission_Theme_Dialog;
        r0.<init>(r2, r1);
        r2 = android.os.Build.VERSION.SDK_INT;
        r1 = 26;
        if (r2 < r1) goto L_0x0010;
    L_0x000d:
        r2 = 2038; // 0x7f6 float:2.856E-42 double:1.007E-320;
        goto L_0x0012;
    L_0x0010:
        r2 = 2003; // 0x7d3 float:2.807E-42 double:9.896E-321;
    L_0x0012:
        r1 = r0.getWindow();
        r1.setType(r2);
        r0.show();	 Catch:{ Exception -> 0x0032, all -> 0x0027 }
        r2 = r0.isShowing();
        if (r2 == 0) goto L_0x0025;
    L_0x0022:
        r0.dismiss();
    L_0x0025:
        r2 = 1;
        return r2;
    L_0x0027:
        r2 = move-exception;
        r1 = r0.isShowing();
        if (r1 == 0) goto L_0x0031;
    L_0x002e:
        r0.dismiss();
    L_0x0031:
        throw r2;
    L_0x0032:
        r2 = 0;
        r1 = r0.isShowing();
        if (r1 == 0) goto L_0x003c;
    L_0x0039:
        r0.dismiss();
    L_0x003c:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yanzhenjie.permission.overlay.BaseRequest.tryDisplayDialog(android.content.Context):boolean");
    }
}
