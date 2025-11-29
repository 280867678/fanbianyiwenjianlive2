package com.tencent.open.web.security;

import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import com.tencent.open.p413a.C4195f;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.web.security.a */
/* loaded from: classes.dex */
public class C4248a extends InputConnectionWrapper {

    /* renamed from: a */
    public static String f19029a = null;

    /* renamed from: b */
    public static boolean f19030b = false;

    /* renamed from: c */
    public static boolean f19031c = false;

    public C4248a(InputConnection inputConnection, boolean z) {
        super(inputConnection, z);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence, int i) {
        f19031c = true;
        f19029a = charSequence.toString();
        C4195f.m5597a("openSDK_LOG.CaptureInputConnection", "-->setComposingText: " + charSequence.toString());
        return super.setComposingText(charSequence, i);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i) {
        f19031c = true;
        f19029a = charSequence.toString();
        C4195f.m5597a("openSDK_LOG.CaptureInputConnection", "-->commitText: " + charSequence.toString());
        return super.commitText(charSequence, i);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            C4195f.m5591c("openSDK_LOG.CaptureInputConnection", "sendKeyEvent");
            f19029a = String.valueOf((char) keyEvent.getUnicodeChar());
            f19031c = true;
            C4195f.m5594b("openSDK_LOG.CaptureInputConnection", "s: " + f19029a);
        }
        C4195f.m5594b("openSDK_LOG.CaptureInputConnection", "-->sendKeyEvent: " + f19029a);
        return super.sendKeyEvent(keyEvent);
    }
}
