package com.google.firebase.iid;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.firebase.iid.aa */
/* loaded from: classes2.dex */
public final class RunnableC4454aa implements Runnable {

    /* renamed from: a */
    private final long f25159a;

    /* renamed from: b */
    private final PowerManager.WakeLock f25160b = ((PowerManager) m16607a().getSystemService("power")).newWakeLock(1, "fiid-sync");

    /* renamed from: c */
    private final FirebaseInstanceId f25161c;

    /* renamed from: d */
    private final C4456ac f25162d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    public RunnableC4454aa(FirebaseInstanceId firebaseInstanceId, C4496q qVar, C4456ac acVar, long j) {
        this.f25161c = firebaseInstanceId;
        this.f25162d = acVar;
        this.f25159a = j;
        this.f25160b.setReferenceCounted(false);
    }

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public final void run() {
        try {
            if (C4505z.m16486a().m16485a(m16607a())) {
                this.f25160b.acquire();
            }
            this.f25161c.m16644a(true);
            if (!this.f25161c.m16624l()) {
                this.f25161c.m16644a(false);
            } else if (!C4505z.m16486a().m16482b(m16607a()) || m16606b()) {
                if (!m16605c() || !this.f25162d.m16599a(this.f25161c)) {
                    this.f25161c.m16653a(this.f25159a);
                } else {
                    this.f25161c.m16644a(false);
                }
                if (C4505z.m16486a().m16485a(m16607a())) {
                    this.f25160b.release();
                }
            } else {
                new C4458ae(this).m16594a();
                if (C4505z.m16486a().m16485a(m16607a())) {
                    this.f25160b.release();
                }
            }
        } finally {
            if (C4505z.m16486a().m16485a(m16607a())) {
                this.f25160b.release();
            }
        }
    }

    @VisibleForTesting
    /* renamed from: c */
    private final boolean m16605c() {
        C4455ab h = this.f25161c.m16628h();
        if (!this.f25161c.m16621o() && !this.f25161c.m16650a(h)) {
            return true;
        }
        try {
            String i = this.f25161c.m16627i();
            if (i == null) {
                Log.e("FirebaseInstanceId", "Token retrieval failed: null");
                return false;
            }
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                Log.d("FirebaseInstanceId", "Token successfully retrieved");
            }
            if (h == null || (h != null && !i.equals(h.f25164a))) {
                Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
                intent.putExtra("token", i);
                Context a = m16607a();
                Intent intent2 = new Intent(a, FirebaseInstanceIdReceiver.class);
                intent2.setAction("com.google.firebase.MESSAGING_EVENT");
                intent2.putExtra("wrapped_intent", intent);
                a.sendBroadcast(intent2);
            }
            return true;
        } catch (IOException | SecurityException e) {
            String valueOf = String.valueOf(e.getMessage());
            Log.e("FirebaseInstanceId", valueOf.length() != 0 ? "Token retrieval failed: ".concat(valueOf) : new String("Token retrieval failed: "));
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final Context m16607a() {
        return this.f25161c.m16643b().m16817a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final boolean m16606b() {
        ConnectivityManager connectivityManager = (ConnectivityManager) m16607a().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }
}
