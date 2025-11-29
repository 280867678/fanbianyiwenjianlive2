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
/* loaded from: classes.dex */
public final class b0 implements Runnable {
    private final long o0;
    private final PowerManager.WakeLock p0 = ((PowerManager) a().getSystemService("power")).newWakeLock(1, "fiid-sync");
    private final FirebaseInstanceId q0;
    private final d0 r0;

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    public b0(FirebaseInstanceId firebaseInstanceId, r rVar, d0 d0Var, long j) {
        this.q0 = firebaseInstanceId;
        this.r0 = d0Var;
        this.o0 = j;
        this.p0.setReferenceCounted(false);
    }

    @VisibleForTesting
    private final boolean c() {
        c0 g = this.q0.g();
        if (!this.q0.m() && !this.q0.a(g)) {
            return true;
        }
        try {
            String h = this.q0.h();
            if (h == null) {
                Log.e("FirebaseInstanceId", "Token retrieval failed: null");
                return false;
            }
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                Log.d("FirebaseInstanceId", "Token successfully retrieved");
            }
            if (g == null || (g != null && !h.equals(g.f7105a))) {
                Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
                intent.putExtra("token", h);
                Context a2 = a();
                Intent intent2 = new Intent(a2, FirebaseInstanceIdReceiver.class);
                intent2.setAction("com.google.firebase.MESSAGING_EVENT");
                intent2.putExtra("wrapped_intent", intent);
                a2.sendBroadcast(intent2);
            }
            return true;
        } catch (IOException | SecurityException e) {
            String valueOf = String.valueOf(e.getMessage());
            Log.e("FirebaseInstanceId", valueOf.length() != 0 ? "Token retrieval failed: ".concat(valueOf) : new String("Token retrieval failed: "));
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Context a() {
        return this.q0.f().b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean b() {
        ConnectivityManager connectivityManager = (ConnectivityManager) a().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public final void run() {
        try {
            if (a0.b().a(a())) {
                this.p0.acquire();
            }
            this.q0.a(true);
            if (!this.q0.j()) {
                this.q0.a(false);
            } else if (!a0.b().b(a()) || b()) {
                if (!c() || !this.r0.a(this.q0)) {
                    this.q0.a(this.o0);
                } else {
                    this.q0.a(false);
                }
                if (a0.b().a(a())) {
                    this.p0.release();
                }
            } else {
                new f0(this).a();
                if (a0.b().a(a())) {
                    this.p0.release();
                }
            }
        } finally {
            if (a0.b().a(a())) {
                this.p0.release();
            }
        }
    }
}
