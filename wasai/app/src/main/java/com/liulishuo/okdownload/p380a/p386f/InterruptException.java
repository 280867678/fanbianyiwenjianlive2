package com.liulishuo.okdownload.p380a.p386f;

import java.io.IOException;

/* renamed from: com.liulishuo.okdownload.a.f.c */
/* loaded from: classes.dex */
public class InterruptException extends IOException {

    /* renamed from: a */
    public static final InterruptException f16865a = new InterruptException() { // from class: com.liulishuo.okdownload.a.f.c.1
        @Override // java.lang.Throwable
        public void printStackTrace() {
            throw new IllegalAccessError("Stack is ignored for signal");
        }
    };

    private InterruptException() {
        super("Interrupted");
    }
}
