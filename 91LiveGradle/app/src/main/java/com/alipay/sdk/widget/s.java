package com.alipay.sdk.widget;

import android.webkit.WebChromeClient;

/* loaded from: classes2.dex */
public class s extends WebChromeClient {

    /* renamed from: a */
    final /* synthetic */ p f414a;

    public s(p pVar) {
        this.f414a = pVar;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: com.alipay.sdk.widget.p.d(com.alipay.sdk.widget.p):android.widget.ProgressBar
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
    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(android.webkit.WebView r2, int r3) {
        /*
            r1 = this;
            r2 = 4
            r0 = 100
            if (r3 != r0) goto L_0x000f
            com.alipay.sdk.widget.p r3 = r1.f414a
            android.widget.ProgressBar r3 = com.alipay.sdk.widget.p.d(r3)
            r3.setVisibility(r2)
            goto L_0x002e
        L_0x000f:
            com.alipay.sdk.widget.p r0 = r1.f414a
            android.widget.ProgressBar r0 = com.alipay.sdk.widget.p.d(r0)
            int r0 = r0.getVisibility()
            if (r2 != r0) goto L_0x0025
            com.alipay.sdk.widget.p r2 = r1.f414a
            android.widget.ProgressBar r2 = com.alipay.sdk.widget.p.d(r2)
            r0 = 0
            r2.setVisibility(r0)
        L_0x0025:
            com.alipay.sdk.widget.p r2 = r1.f414a
            android.widget.ProgressBar r2 = com.alipay.sdk.widget.p.d(r2)
            r2.setProgress(r3)
        L_0x002e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.widget.s.onProgressChanged(android.webkit.WebView, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: com.alipay.sdk.widget.p.e(com.alipay.sdk.widget.p):com.alipay.sdk.widget.p$a
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:76)
        	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:51)
        Caused by: java.lang.ArrayIndexOutOfBoundsException: 33
        	at java.util.ArrayList.add(ArrayList.java:463)
        	at jadx.core.utils.ListUtils.safeReplace(ListUtils.java:82)
        	at jadx.core.dex.visitors.InlineMethods.replaceClsUsage(InlineMethods.java:179)
        	at jadx.core.dex.visitors.InlineMethods.lambda$updateUsageInfo$0(InlineMethods.java:170)
        	at jadx.core.dex.nodes.InsnNode.visitInsns(InsnNode.java:295)
        	at jadx.core.dex.visitors.InlineMethods.updateUsageInfo(InlineMethods.java:149)
        	at jadx.core.dex.visitors.InlineMethods.inlineMethod(InlineMethods.java:122)
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:74)
        	... 1 more
        */
    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(android.webkit.WebView r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, android.webkit.JsPromptResult r11) {
        /*
            r6 = this;
            com.alipay.sdk.widget.p r7 = r6.f414a
            com.alipay.sdk.widget.p$a r0 = com.alipay.sdk.widget.p.e(r7)
            com.alipay.sdk.widget.p r1 = r6.f414a
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            boolean r7 = r0.a(r1, r2, r3, r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.widget.s.onJsPrompt(android.webkit.WebView, java.lang.String, java.lang.String, java.lang.String, android.webkit.JsPromptResult):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: com.alipay.sdk.widget.p.e(com.alipay.sdk.widget.p):com.alipay.sdk.widget.p$a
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
    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(android.webkit.WebView r2, java.lang.String r3) {
        /*
            r1 = this;
            com.alipay.sdk.widget.p r2 = r1.f414a
            com.alipay.sdk.widget.p$a r2 = com.alipay.sdk.widget.p.e(r2)
            com.alipay.sdk.widget.p r0 = r1.f414a
            r2.a(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.widget.s.onReceivedTitle(android.webkit.WebView, java.lang.String):void");
    }
}
