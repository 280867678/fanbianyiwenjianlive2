package com.google.firebase.iid;

import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.tasks.AbstractC4189k;
import com.google.android.gms.tasks.C4190l;
import com.google.android.gms.tasks.C4193n;
import com.google.firebase.C4397c;
import com.google.firebase.p237g.AbstractC4445g;
import java.io.IOException;
import java.util.concurrent.Executor;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.firebase.iid.at */
/* loaded from: classes2.dex */
public final class C4473at implements AbstractC4480b {

    /* renamed from: a */
    private final C4397c f25208a;

    /* renamed from: b */
    private final C4496q f25209b;

    /* renamed from: c */
    private final C4503x f25210c;

    /* renamed from: d */
    private final Executor f25211d;

    /* renamed from: e */
    private final AbstractC4445g f25212e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4473at(C4397c cVar, C4496q qVar, Executor executor, AbstractC4445g gVar) {
        this(cVar, qVar, executor, new C4503x(cVar.m16817a(), qVar), gVar);
    }

    @Override // com.google.firebase.iid.AbstractC4480b
    /* renamed from: a */
    public final boolean mo16565a() {
        return true;
    }

    @Override // com.google.firebase.iid.AbstractC4480b
    /* renamed from: b */
    public final AbstractC4189k<Void> mo16559b(String str) {
        return null;
    }

    @Override // com.google.firebase.iid.AbstractC4480b
    /* renamed from: c */
    public final boolean mo16556c() {
        return false;
    }

    @VisibleForTesting
    private C4473at(C4397c cVar, C4496q qVar, Executor executor, C4503x xVar, AbstractC4445g gVar) {
        this.f25208a = cVar;
        this.f25209b = qVar;
        this.f25210c = xVar;
        this.f25211d = executor;
        this.f25212e = gVar;
    }

    @Override // com.google.firebase.iid.AbstractC4480b
    /* renamed from: b */
    public final boolean mo16560b() {
        return this.f25209b.m16518a() != 0;
    }

    @Override // com.google.firebase.iid.AbstractC4480b
    /* renamed from: a */
    public final AbstractC4189k<Void> mo16563a(String str, String str2) {
        return C4193n.m18141a((Object) null);
    }

    @Override // com.google.firebase.iid.AbstractC4480b
    /* renamed from: a */
    public final AbstractC4189k<String> mo16561a(String str, String str2, String str3, String str4) {
        return m16576b(m16577a(str, str3, str4, new Bundle()));
    }

    @Override // com.google.firebase.iid.AbstractC4480b
    /* renamed from: b */
    public final AbstractC4189k<Void> mo16557b(String str, String str2, String str3, String str4) {
        Bundle bundle = new Bundle();
        bundle.putString("delete", "1");
        return m16579a(m16576b(m16577a(str, str3, str4, bundle)));
    }

    @Override // com.google.firebase.iid.AbstractC4480b
    /* renamed from: a */
    public final AbstractC4189k<Void> mo16564a(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("iid-operation", "delete");
        bundle.putString("delete", "1");
        return m16579a(m16576b(m16577a(str, "*", "*", bundle)));
    }

    @Override // com.google.firebase.iid.AbstractC4480b
    /* renamed from: a */
    public final AbstractC4189k<Void> mo16562a(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        String valueOf = String.valueOf("/topics/");
        String valueOf2 = String.valueOf(str3);
        bundle.putString("gcm.topic", valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
        String valueOf3 = String.valueOf("/topics/");
        String valueOf4 = String.valueOf(str3);
        return m16579a(m16576b(m16577a(str, str2, valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3), bundle)));
    }

    @Override // com.google.firebase.iid.AbstractC4480b
    /* renamed from: b */
    public final AbstractC4189k<Void> mo16558b(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        String valueOf = String.valueOf("/topics/");
        String valueOf2 = String.valueOf(str3);
        bundle.putString("gcm.topic", valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
        bundle.putString("delete", "1");
        String valueOf3 = String.valueOf("/topics/");
        String valueOf4 = String.valueOf(str3);
        return m16579a(m16576b(m16577a(str, str2, valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3), bundle)));
    }

    /* renamed from: a */
    private final AbstractC4189k<Bundle> m16577a(String str, String str2, String str3, final Bundle bundle) {
        bundle.putString("scope", str3);
        bundle.putString("sender", str2);
        bundle.putString("subtype", str2);
        bundle.putString("appid", str);
        bundle.putString("gmp_app_id", this.f25208a.m16797c().m16674b());
        bundle.putString("gmsv", Integer.toString(this.f25209b.m16512d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f25209b.m16514b());
        bundle.putString("app_ver_name", this.f25209b.m16513c());
        bundle.putString("cliv", "fiid-12451000");
        bundle.putString("Firebase-Client", this.f25212e.mo16678a());
        final C4190l lVar = new C4190l();
        this.f25211d.execute(new Runnable(this, bundle, lVar) { // from class: com.google.firebase.iid.as

            /* renamed from: a */
            private final C4473at f25205a;

            /* renamed from: b */
            private final Bundle f25206b;

            /* renamed from: c */
            private final C4190l f25207c;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25205a = this;
                this.f25206b = bundle;
                this.f25207c = lVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f25205a.m16580a(this.f25206b, this.f25207c);
            }
        });
        return lVar.m18152a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static String m16581a(Bundle bundle) throws IOException {
        if (bundle != null) {
            String string = bundle.getString("registration_id");
            if (string != null) {
                return string;
            }
            String string2 = bundle.getString("unregistered");
            if (string2 != null) {
                return string2;
            }
            String string3 = bundle.getString(IjkMediaPlayer.AbstractC7649e.f37799n);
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

    /* renamed from: a */
    private final <T> AbstractC4189k<Void> m16579a(AbstractC4189k<T> kVar) {
        return kVar.mo18164a(C4463aj.m16590a(), new C4475av(this));
    }

    /* renamed from: b */
    private final AbstractC4189k<String> m16576b(AbstractC4189k<Bundle> kVar) {
        return kVar.mo18164a(this.f25211d, new C4474au(this));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final /* synthetic */ void m16580a(Bundle bundle, C4190l lVar) {
        try {
            lVar.m18149a((C4190l) this.f25210c.m16503a(bundle));
        } catch (IOException e) {
            lVar.m18150a((Exception) e);
        }
    }
}
