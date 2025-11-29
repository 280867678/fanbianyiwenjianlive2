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
/* loaded from: classes.dex */
public final class RunnableC4091aa implements Runnable {

    /* renamed from: a */
    private final long f23133a;

    /* renamed from: b */
    private final PowerManager.WakeLock f23134b = ((PowerManager) m14022a().getSystemService("power")).newWakeLock(1, "fiid-sync");

    /* renamed from: c */
    private final FirebaseInstanceId f23135c;

    /* renamed from: d */
    private final C4093ac f23136d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    public RunnableC4091aa(FirebaseInstanceId firebaseInstanceId, C4133q qVar, C4093ac acVar, long j) {
        this.f23135c = firebaseInstanceId;
        this.f23136d = acVar;
        this.f23133a = j;
        this.f23134b.setReferenceCounted(false);
    }

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public final void run() {
        try {
            if (C4142z.m13901a().m13900a(m14022a())) {
                this.f23134b.acquire();
            }
            this.f23135c.m14059a(true);
            if (!this.f23135c.m14039l()) {
                this.f23135c.m14059a(false);
            } else if (!C4142z.m13901a().m13897b(m14022a()) || m14021b()) {
                if (!m14020c() || !this.f23136d.m14014a(this.f23135c)) {
                    this.f23135c.m14068a(this.f23133a);
                } else {
                    this.f23135c.m14059a(false);
                }
                if (C4142z.m13901a().m13900a(m14022a())) {
                    this.f23134b.release();
                }
            } else {
                new C4095ae(this).m14009a();
                if (C4142z.m13901a().m13900a(m14022a())) {
                    this.f23134b.release();
                }
            }
        } finally {
            if (C4142z.m13901a().m13900a(m14022a())) {
                this.f23134b.release();
            }
        }
    }

    @VisibleForTesting
    /* renamed from: c */
    private final boolean m14020c() {
        C4092ab h = this.f23135c.m14043h();
        if (!this.f23135c.m14036o() && !this.f23135c.m14065a(h)) {
            return true;
        }
        try {
            String i = this.f23135c.m14042i();
            if (i == null) {
                Log.e("FirebaseInstanceId", "Token retrieval failed: null");
                return false;
            }
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                Log.d("FirebaseInstanceId", "Token successfully retrieved");
            }
            if (h == null || (h != null && !i.equals(h.f23138a))) {
                Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
                intent.putExtra("token", i);
                Context a = m14022a();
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
    public final Context m14022a() {
        return this.f23135c.m14058b().m14232a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final boolean m14021b() {
        ConnectivityManager connectivityManager = (ConnectivityManager) m14022a().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }
}
