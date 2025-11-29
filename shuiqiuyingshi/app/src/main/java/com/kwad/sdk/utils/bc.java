package com.kwad.sdk.utils;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class bc extends Handler {

    /* renamed from: a */
    private WeakReference<a> f3736a;

    /* loaded from: classes6.dex */
    public interface a {
        void a(Message message);
    }

    public bc(a aVar) {
        this.f3736a = new WeakReference<>(aVar);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        WeakReference<a> weakReference;
        a aVar;
        try {
            weakReference = this.f3736a;
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(e);
        }
        if (weakReference == null || (aVar = weakReference.get()) == null) {
            return;
        }
        aVar.a(message);
        super.handleMessage(message);
    }
}
