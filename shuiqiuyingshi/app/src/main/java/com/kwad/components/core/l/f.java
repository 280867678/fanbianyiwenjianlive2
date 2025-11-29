package com.kwad.components.core.l;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.kwad.sdk.utils.bc;

/* loaded from: classes6.dex */
public final class f implements bc.a {

    /* renamed from: b  reason: collision with root package name */
    private a f2610b;
    private String c;
    private BroadcastReceiver d = new BroadcastReceiver() { // from class: com.kwad.components.core.l.f.1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String schemeSpecificPart = (!TextUtils.equals("android.intent.action.PACKAGE_ADDED", intent.getAction()) || intent.getData() == null) ? null : intent.getData().getSchemeSpecificPart();
            if (TextUtils.isEmpty(schemeSpecificPart)) {
                return;
            }
            Message obtainMessage = f.this.f2609a.obtainMessage(242);
            obtainMessage.obj = schemeSpecificPart;
            obtainMessage.sendToTarget();
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private Handler f2609a = new bc(this);

    /* loaded from: classes6.dex */
    public interface a {
        void d();
    }

    public f(String str) {
        this.c = str;
    }

    public final void a(Context context) {
        if (context != null) {
            try {
                context.unregisterReceiver(this.d);
            } catch (Throwable th) {
                com.kwad.sdk.core.d.b.b(th);
            }
        }
        this.f2610b = null;
    }

    public final void a(Context context, a aVar) {
        if (context == null) {
            return;
        }
        this.f2610b = aVar;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        try {
            context.registerReceiver(this.d, intentFilter);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.b.b(th);
        }
    }

    @Override // com.kwad.sdk.utils.bc.a
    public final void a(Message message) {
        a aVar;
        if (message.what != 242 || message.obj == null || !message.obj.equals(this.c) || (aVar = this.f2610b) == null) {
            return;
        }
        aVar.d();
    }

    public final void a(String str) {
        this.c = str;
    }
}
