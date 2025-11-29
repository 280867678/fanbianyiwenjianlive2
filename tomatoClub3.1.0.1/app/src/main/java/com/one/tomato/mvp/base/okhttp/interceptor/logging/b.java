package com.one.tomato.mvp.base.okhttp.interceptor.logging;

import okhttp3.internal.platform.Platform;

/* compiled from: Logger.java */
/* loaded from: classes.dex */
public interface b {

    /* compiled from: Logger.java */
    /* loaded from: classes.dex */
    static class a implements b {
        a() {
        }

        @Override // com.one.tomato.mvp.base.okhttp.interceptor.logging.b
        public void a(int i, String str, String str2) {
            Platform.get().log(i, str2, null);
        }
    }

    static {
        new a();
    }

    void a(int i, String str, String str2);
}
