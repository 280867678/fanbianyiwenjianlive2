package com.google.firebase.iid;

import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.tasks.k;
import com.google.android.gms.tasks.l;
import com.google.android.gms.tasks.n;
import com.google.firebase.d;
import com.google.firebase.o.g;
import java.io.IOException;
import java.util.concurrent.Executor;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class u0 implements b {

    /* renamed from: a  reason: collision with root package name */
    private final d f7148a;

    /* renamed from: b  reason: collision with root package name */
    private final r f7149b;

    /* renamed from: c  reason: collision with root package name */
    private final y f7150c;

    /* renamed from: d  reason: collision with root package name */
    private final Executor f7151d;
    private final g e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u0(d dVar, r rVar, Executor executor, g gVar) {
        this(dVar, rVar, executor, new y(dVar.b(), rVar), gVar);
    }

    @Override // com.google.firebase.iid.b
    public final k<Void> a(String str) {
        return null;
    }

    @Override // com.google.firebase.iid.b
    public final k<Void> a(String str, String str2) {
        return n.a((Object) null);
    }

    @Override // com.google.firebase.iid.b
    public final boolean a() {
        return true;
    }

    @Override // com.google.firebase.iid.b
    public final k<Void> b(String str, String str2, String str3, String str4) {
        Bundle bundle = new Bundle();
        bundle.putString("delete", "1");
        return a(b(a(str, str3, str4, bundle)));
    }

    @Override // com.google.firebase.iid.b
    public final boolean b() {
        return false;
    }

    @Override // com.google.firebase.iid.b
    public final boolean c() {
        return this.f7149b.a() != 0;
    }

    @Override // com.google.firebase.iid.b
    public final k<String> a(String str, String str2, String str3, String str4) {
        return b(a(str, str3, str4, new Bundle()));
    }

    @VisibleForTesting
    private u0(d dVar, r rVar, Executor executor, y yVar, g gVar) {
        this.f7148a = dVar;
        this.f7149b = rVar;
        this.f7150c = yVar;
        this.f7151d = executor;
        this.e = gVar;
    }

    @Override // com.google.firebase.iid.b
    public final k<Void> a(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        String valueOf = String.valueOf(str3);
        bundle.putString("gcm.topic", valueOf.length() != 0 ? "/topics/".concat(valueOf) : new String("/topics/"));
        bundle.putString("delete", "1");
        String valueOf2 = String.valueOf(str3);
        return a(b(a(str, str2, valueOf2.length() != 0 ? "/topics/".concat(valueOf2) : new String("/topics/"), bundle)));
    }

    @Override // com.google.firebase.iid.b
    public final k<Void> b(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("iid-operation", "delete");
        bundle.putString("delete", "1");
        return a(b(a(str, "*", "*", bundle)));
    }

    @Override // com.google.firebase.iid.b
    public final k<Void> b(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        String valueOf = String.valueOf(str3);
        bundle.putString("gcm.topic", valueOf.length() != 0 ? "/topics/".concat(valueOf) : new String("/topics/"));
        String valueOf2 = String.valueOf(str3);
        return a(b(a(str, str2, valueOf2.length() != 0 ? "/topics/".concat(valueOf2) : new String("/topics/"), bundle)));
    }

    private final k<Bundle> a(String str, String str2, String str3, final Bundle bundle) {
        bundle.putString("scope", str3);
        bundle.putString("sender", str2);
        bundle.putString("subtype", str2);
        bundle.putString("appid", str);
        bundle.putString("gmp_app_id", this.f7148a.d().b());
        bundle.putString("gmsv", Integer.toString(this.f7149b.d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f7149b.b());
        bundle.putString("app_ver_name", this.f7149b.c());
        bundle.putString("cliv", "fiid-12451000");
        bundle.putString("Firebase-Client", this.e.a());
        final l lVar = new l();
        this.f7151d.execute(new Runnable(this, bundle, lVar) { // from class: com.google.firebase.iid.t0
            private final u0 o0;
            private final Bundle p0;
            private final l q0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.o0 = this;
                this.p0 = bundle;
                this.q0 = lVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.o0.a(this.p0, this.q0);
            }
        });
        return lVar.a();
    }

    private final k<String> b(k<Bundle> kVar) {
        return kVar.a(this.f7151d, new v0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String a(Bundle bundle) throws IOException {
        if (bundle != null) {
            String string = bundle.getString("registration_id");
            if (string != null) {
                return string;
            }
            String string2 = bundle.getString("unregistered");
            if (string2 != null) {
                return string2;
            }
            String string3 = bundle.getString(IjkMediaPlayer.f.m);
            if ("RST".equals(string3)) {
                throw new IOException("INSTANCE_ID_RESET");
            } else if (string3 != null) {
                throw new IOException(string3);
            } else {
                String valueOf = String.valueOf(bundle);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
                sb.append("Unexpected response: ");
                sb.append(valueOf);
                Log.w("FirebaseInstanceId", sb.toString(), new Throwable());
                throw new IOException("SERVICE_NOT_AVAILABLE");
            }
        } else {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
    }

    private final <T> k<Void> a(k<T> kVar) {
        return kVar.a(k0.a(), new w0(this));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(Bundle bundle, l lVar) {
        try {
            lVar.a((l) this.f7150c.a(bundle));
        } catch (IOException e) {
            lVar.a((Exception) e);
        }
    }
}
