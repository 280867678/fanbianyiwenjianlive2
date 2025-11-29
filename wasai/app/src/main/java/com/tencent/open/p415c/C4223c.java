package com.tencent.open.p415c;

import android.content.Context;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.tencent.open.p413a.C4195f;
import com.tencent.open.web.security.C4248a;
import com.tencent.open.web.security.SecureJsInterface;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.c.c */
/* loaded from: classes.dex */
public class C4223c extends C4222b {

    /* renamed from: a */
    public static boolean f18969a;

    /* renamed from: b */
    private KeyEvent f18970b;

    /* renamed from: c */
    private C4248a f18971c;

    public C4223c(Context context) {
        super(context);
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int unicodeChar;
        C4195f.m5594b("openSDK_LOG.SecureWebView", "-->dispatchKeyEvent, is device support: " + f18969a);
        if (!f18969a) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() != 0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        switch (keyCode) {
            case 66:
                return super.dispatchKeyEvent(keyEvent);
            case 67:
                C4248a.f19030b = true;
                return super.dispatchKeyEvent(keyEvent);
            default:
                if (keyEvent.getUnicodeChar() == 0) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                if (!SecureJsInterface.isPWDEdit || (((unicodeChar = keyEvent.getUnicodeChar()) < 33 || unicodeChar > 95) && (unicodeChar < 97 || unicodeChar > 125))) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                this.f18970b = new KeyEvent(0, 17);
                return super.dispatchKeyEvent(this.f18970b);
        }
    }

    @Override // android.webkit.WebView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        int unicodeChar;
        C4195f.m5594b("openSDK_LOG.SecureWebView", "-->onKeyDown, is device support: " + f18969a);
        if (!f18969a) {
            return super.onKeyDown(i, keyEvent);
        }
        if (keyEvent.getAction() != 0) {
            return super.onKeyDown(i, keyEvent);
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 4) {
            return super.onKeyDown(i, keyEvent);
        }
        switch (keyCode) {
            case 66:
                return super.onKeyDown(i, keyEvent);
            case 67:
                C4248a.f19030b = true;
                return super.onKeyDown(i, keyEvent);
            default:
                if (keyEvent.getUnicodeChar() == 0) {
                    return super.onKeyDown(i, keyEvent);
                }
                if (!SecureJsInterface.isPWDEdit || (((unicodeChar = keyEvent.getUnicodeChar()) < 33 || unicodeChar > 95) && (unicodeChar < 97 || unicodeChar > 125))) {
                    return super.onKeyDown(i, keyEvent);
                }
                this.f18970b = new KeyEvent(0, 17);
                return super.onKeyDown(this.f18970b.getKeyCode(), this.f18970b);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        C4195f.m5591c("openSDK_LOG.SecureWebView", "-->create input connection, is edit: " + SecureJsInterface.isPWDEdit);
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        C4195f.m5597a("openSDK_LOG.SecureWebView", "-->onCreateInputConnection, inputConn is " + onCreateInputConnection);
        if (onCreateInputConnection != null) {
            f18969a = true;
            this.f18971c = new C4248a(super.onCreateInputConnection(editorInfo), false);
            return this.f18971c;
        }
        f18969a = false;
        return onCreateInputConnection;
    }
}
