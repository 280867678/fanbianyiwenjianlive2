package com.alipay.sdk.widget;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alipay.sdk.widget.p;

/* loaded from: classes2.dex */
public class t extends WebViewClient {

    /* renamed from: a */
    final /* synthetic */ p f415a;

    public t(p pVar) {
        this.f415a = pVar;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: com.alipay.sdk.widget.p.f(com.alipay.sdk.widget.p):com.alipay.sdk.widget.p$b
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:76)
        	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:51)
        Caused by: java.lang.ArrayIndexOutOfBoundsException: 33
        	at java.util.ArrayList.indexOf(ArrayList.java:321)
        	at jadx.core.utils.ListUtils.safeReplace(ListUtils.java:78)
        	at jadx.core.dex.visitors.InlineMethods.replaceClsUsage(InlineMethods.java:179)
        	at jadx.core.dex.visitors.InlineMethods.lambda$updateUsageInfo$0(InlineMethods.java:170)
        	at jadx.core.dex.nodes.InsnNode.visitInsns(InsnNode.java:295)
        	at jadx.core.dex.visitors.InlineMethods.updateUsageInfo(InlineMethods.java:149)
        	at jadx.core.dex.visitors.InlineMethods.inlineMethod(InlineMethods.java:122)
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:74)
        	... 1 more
        */
    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(android.webkit.WebView r3, java.lang.String r4) {
        /*
            r2 = this;
            com.alipay.sdk.widget.p r0 = r2.f415a
            com.alipay.sdk.widget.p$b r0 = com.alipay.sdk.widget.p.f(r0)
            com.alipay.sdk.widget.p r1 = r2.f415a
            boolean r0 = r0.b(r1, r4)
            if (r0 != 0) goto L_0x0013
            boolean r3 = super.shouldOverrideUrlLoading(r3, r4)
            return r3
        L_0x0013:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.widget.t.shouldOverrideUrlLoading(android.webkit.WebView, java.lang.String):boolean");
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        p.b bVar;
        bVar = this.f415a.h;
        if (!bVar.c(this.f415a, str)) {
            super.onPageFinished(webView, str);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: com.alipay.sdk.widget.p.f(com.alipay.sdk.widget.p):com.alipay.sdk.widget.p$b
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:76)
        	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:51)
        Caused by: java.lang.ArrayIndexOutOfBoundsException: 33
        	at java.util.ArrayList.indexOf(ArrayList.java:321)
        	at jadx.core.utils.ListUtils.safeReplace(ListUtils.java:78)
        	at jadx.core.dex.visitors.InlineMethods.replaceClsUsage(InlineMethods.java:179)
        	at jadx.core.dex.visitors.InlineMethods.lambda$updateUsageInfo$0(InlineMethods.java:170)
        	at jadx.core.dex.nodes.InsnNode.visitInsns(InsnNode.java:295)
        	at jadx.core.dex.visitors.InlineMethods.updateUsageInfo(InlineMethods.java:149)
        	at jadx.core.dex.visitors.InlineMethods.inlineMethod(InlineMethods.java:122)
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:74)
        	... 1 more
        */
    @Override // android.webkit.WebViewClient
    public void onReceivedError(android.webkit.WebView r3, int r4, java.lang.String r5, java.lang.String r6) {
        /*
            r2 = this;
            com.alipay.sdk.widget.p r0 = r2.f415a
            com.alipay.sdk.widget.p$b r0 = com.alipay.sdk.widget.p.f(r0)
            com.alipay.sdk.widget.p r1 = r2.f415a
            boolean r0 = r0.a(r1, r4, r5, r6)
            if (r0 != 0) goto L_0x0011
            super.onReceivedError(r3, r4, r5, r6)
        L_0x0011:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.widget.t.onReceivedError(android.webkit.WebView, int, java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: com.alipay.sdk.widget.p.f(com.alipay.sdk.widget.p):com.alipay.sdk.widget.p$b
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:76)
        	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:51)
        Caused by: java.lang.ArrayIndexOutOfBoundsException: 33
        	at java.util.ArrayList.indexOf(ArrayList.java:321)
        	at jadx.core.utils.ListUtils.safeReplace(ListUtils.java:78)
        	at jadx.core.dex.visitors.InlineMethods.replaceClsUsage(InlineMethods.java:179)
        	at jadx.core.dex.visitors.InlineMethods.lambda$updateUsageInfo$0(InlineMethods.java:170)
        	at jadx.core.dex.nodes.InsnNode.visitInsns(InsnNode.java:295)
        	at jadx.core.dex.visitors.InlineMethods.updateUsageInfo(InlineMethods.java:149)
        	at jadx.core.dex.visitors.InlineMethods.inlineMethod(InlineMethods.java:122)
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:74)
        	... 1 more
        */
    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(android.webkit.WebView r3, android.webkit.SslErrorHandler r4, android.net.http.SslError r5) {
        /*
            r2 = this;
            com.alipay.sdk.widget.p r0 = r2.f415a
            com.alipay.sdk.widget.p$b r0 = com.alipay.sdk.widget.p.f(r0)
            com.alipay.sdk.widget.p r1 = r2.f415a
            boolean r0 = r0.a(r1, r4, r5)
            if (r0 != 0) goto L_0x0011
            super.onReceivedSslError(r3, r4, r5)
        L_0x0011:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.widget.t.onReceivedSslError(android.webkit.WebView, android.webkit.SslErrorHandler, android.net.http.SslError):void");
    }
}
