package com.alipay.sdk.widget;

import android.app.Activity;
import android.content.Context;
import android.webkit.WebView;
import com.alipay.sdk.app.b;
import com.alipay.sdk.app.j;
import com.alipay.sdk.app.k;
import com.alipay.sdk.sys.a;

public class h extends g {
    private b b;
    private WebView c;

    public h(Activity activity, a aVar) {
        super(activity);
        this.c = new WebView(activity);
        a((Context) activity);
        addView(this.c);
        this.b = new b(activity, aVar);
        this.c.setWebViewClient(this.b);
    }

    public boolean b() {
        if (!this.c.canGoBack()) {
            j.a(j.c());
            this.a.finish();
        } else if (this.b.b()) {
            k b = k.b(k.NETWORK_ERROR.a());
            j.a(j.a(b.a(), b.b(), ""));
            this.a.finish();
        }
        return true;
    }

    public void a() {
        this.b.a();
        removeAllViews();
    }

    private void a(android.content.Context r8) {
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
        r7 = this;
        r0 = "accessibilityTraversal";
        r1 = "accessibility";
        r2 = "searchBoxJavaBridge_";
        r3 = r7.c;
        r3 = r3.getSettings();
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = r3.getUserAgentString();
        r4.append(r5);
        r8 = com.alipay.sdk.util.n.c(r8);
        r4.append(r8);
        r8 = r4.toString();
        r3.setUserAgentString(r8);
        r8 = android.webkit.WebSettings.RenderPriority.HIGH;
        r3.setRenderPriority(r8);
        r8 = 1;
        r3.setSupportMultipleWindows(r8);
        r3.setJavaScriptEnabled(r8);
        r4 = 0;
        r3.setSavePassword(r4);
        r3.setJavaScriptCanOpenWindowsAutomatically(r8);
        r5 = r3.getMinimumFontSize();
        r5 = r5 + 8;
        r3.setMinimumFontSize(r5);
        r3.setAllowFileAccess(r4);
        r5 = android.webkit.WebSettings.TextSize.NORMAL;
        r3.setTextSize(r5);
        r3.setDomStorageEnabled(r8);
        r3.setCacheMode(r8);
        r3 = r7.c;
        r3.resumeTimers();
        r3 = r7.c;
        r3.setVerticalScrollbarOverlay(r8);
        r3 = r7.c;
        r5 = new com.alipay.sdk.widget.i;
        r5.<init>(r7);
        r3.setDownloadListener(r5);
        r3 = r7.c;	 Catch:{ all -> 0x0074 }
        r3.removeJavascriptInterface(r2);	 Catch:{ all -> 0x0074 }
        r3 = r7.c;	 Catch:{ all -> 0x0074 }
        r3.removeJavascriptInterface(r1);	 Catch:{ all -> 0x0074 }
        r3 = r7.c;	 Catch:{ all -> 0x0074 }
        r3.removeJavascriptInterface(r0);	 Catch:{ all -> 0x0074 }
        goto L_0x009f;
    L_0x0074:
        r3 = r7.c;	 Catch:{ all -> 0x009f }
        r3 = r3.getClass();	 Catch:{ all -> 0x009f }
        r5 = "removeJavascriptInterface";	 Catch:{ all -> 0x009f }
        r6 = new java.lang.Class[r4];	 Catch:{ all -> 0x009f }
        r3 = r3.getMethod(r5, r6);	 Catch:{ all -> 0x009f }
        if (r3 == 0) goto L_0x009f;	 Catch:{ all -> 0x009f }
    L_0x0084:
        r5 = r7.c;	 Catch:{ all -> 0x009f }
        r6 = new java.lang.Object[r8];	 Catch:{ all -> 0x009f }
        r6[r4] = r2;	 Catch:{ all -> 0x009f }
        r3.invoke(r5, r6);	 Catch:{ all -> 0x009f }
        r2 = r7.c;	 Catch:{ all -> 0x009f }
        r5 = new java.lang.Object[r8];	 Catch:{ all -> 0x009f }
        r5[r4] = r1;	 Catch:{ all -> 0x009f }
        r3.invoke(r2, r5);	 Catch:{ all -> 0x009f }
        r1 = r7.c;	 Catch:{ all -> 0x009f }
        r8 = new java.lang.Object[r8];	 Catch:{ all -> 0x009f }
        r8[r4] = r0;	 Catch:{ all -> 0x009f }
        r3.invoke(r1, r8);	 Catch:{ all -> 0x009f }
    L_0x009f:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.widget.h.a(android.content.Context):void");
    }

    public void a(String str) {
        this.c.loadUrl(str);
    }
}
