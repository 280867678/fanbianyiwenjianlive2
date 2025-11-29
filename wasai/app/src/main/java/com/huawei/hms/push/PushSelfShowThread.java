package com.huawei.hms.push;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.push.s */
/* loaded from: classes.dex */
public class PushSelfShowThread extends Thread {

    /* renamed from: a */
    private Context f16218a;

    /* renamed from: b */
    private PushSelfShowMessage f16219b;

    public PushSelfShowThread(Context context, PushSelfShowMessage nVar) {
        this.f16218a = context;
        this.f16219b = nVar;
    }

    /* renamed from: a */
    private static Intent m8090a(Context context, PushSelfShowMessage nVar) {
        if (nVar == null) {
            return null;
        }
        Intent b = C3432t.m8078b(context, nVar.m8126m());
        if (nVar.m8137g() != null) {
            try {
                Intent parseUri = Intent.parseUri(nVar.m8137g(), 0);
                HMSLog.m7979a("PushSelfShowLog", "Intent.parseUri(msg.intentUri, 0)，" + parseUri.getAction());
                return C3432t.m8081a(context, nVar.m8126m(), parseUri).booleanValue() ? parseUri : b;
            } catch (Exception e) {
                HMSLog.m7976c("PushSelfShowLog", "intentUri error" + e.toString());
                return b;
            }
        } else {
            if (nVar.m8125n() != null) {
                Intent intent = new Intent(nVar.m8125n());
                if (C3432t.m8081a(context, nVar.m8126m(), intent).booleanValue()) {
                    b = intent;
                }
            }
            b.setPackage(nVar.m8126m());
            return b;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        HMSLog.m7977b("PushSelfShowLog", "enter run()");
        try {
            if (m8091a(this.f16218a) && !m8088b(this.f16218a, this.f16219b)) {
                PushNotification.m8103a(this.f16218a, this.f16219b);
            }
        } catch (Exception e) {
            HMSLog.m7975d("PushSelfShowLog", e.toString());
        }
    }

    /* renamed from: a */
    private boolean m8091a(Context context) {
        if ("cosa".equals(this.f16219b.m8131j())) {
            return m8089b(context);
        }
        return true;
    }

    /* renamed from: b */
    private boolean m8089b(Context context) {
        return C3432t.m8077c(context, this.f16219b.m8126m());
    }

    /* renamed from: b */
    private boolean m8088b(Context context, PushSelfShowMessage nVar) {
        boolean z = false;
        if (!"cosa".equals(nVar.m8131j())) {
            return false;
        }
        Intent a = m8090a(context, nVar);
        if (a == null) {
            HMSLog.m7979a("PushSelfShowLog", "launchCosaApp,intent == null");
            z = true;
        }
        if (C3432t.m8084a(context, a)) {
            return z;
        }
        HMSLog.m7977b("PushSelfShowLog", "no permission to start activity");
        return true;
    }
}
