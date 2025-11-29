package com.tencent.open;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import com.tencent.open.p413a.C4195f;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.b */
/* loaded from: classes.dex */
public abstract class AbstractDialogC4199b extends Dialog {

    /* renamed from: a */
    protected C4183a f18907a;
    @SuppressLint({"NewApi"})

    /* renamed from: b */
    protected final WebChromeClient f18908b = new WebChromeClient() { // from class: com.tencent.open.b.1
        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            if (consoleMessage == null) {
                return false;
            }
            C4195f.m5591c("openSDK_LOG.JsDialog", "WebChromeClient onConsoleMessage" + consoleMessage.message() + " -- From  111 line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId());
            if (Build.VERSION.SDK_INT <= 7) {
                return true;
            }
            AbstractDialogC4199b.this.mo5537a(consoleMessage == null ? "" : consoleMessage.message());
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onConsoleMessage(String str, int i, String str2) {
            C4195f.m5591c("openSDK_LOG.JsDialog", "WebChromeClient onConsoleMessage" + str + " -- From 222 line " + i + " of " + str2);
            if (Build.VERSION.SDK_INT == 7) {
                AbstractDialogC4199b.this.mo5537a(str);
            }
        }
    };

    /* renamed from: a */
    protected abstract void mo5537a(String str);

    public AbstractDialogC4199b(Context context, int i) {
        super(context, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f18907a = new C4183a();
    }
}
