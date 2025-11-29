package com.google.firebase.iid;

import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.tasks.AbstractC3826k;
import com.google.android.gms.tasks.C3827l;
import com.google.android.gms.tasks.C3830n;
import com.google.firebase.C4034c;
import com.google.firebase.p217g.AbstractC4082g;
import java.io.IOException;
import java.util.concurrent.Executor;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.firebase.iid.at */
/* loaded from: classes.dex */
public final class C4110at implements AbstractC4117b {

    /* renamed from: a */
    private final C4034c f23182a;

    /* renamed from: b */
    private final C4133q f23183b;

    /* renamed from: c */
    private final C4140x f23184c;

    /* renamed from: d */
    private final Executor f23185d;

    /* renamed from: e */
    private final AbstractC4082g f23186e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4110at(C4034c cVar, C4133q qVar, Executor executor, AbstractC4082g gVar) {
        this(cVar, qVar, executor, new C4140x(cVar.m14232a(), qVar), gVar);
    }

    @Override // com.google.firebase.iid.AbstractC4117b
    /* renamed from: a */
    public final boolean mo13980a() {
        return true;
    }

    @Override // com.google.firebase.iid.AbstractC4117b
    /* renamed from: b */
    public final AbstractC3826k<Void> mo13974b(String str) {
        return null;
    }

    @Override // com.google.firebase.iid.AbstractC4117b
    /* renamed from: c */
    public final boolean mo13971c() {
        return false;
    }

    @VisibleForTesting
    private C4110at(C4034c cVar, C4133q qVar, Executor executor, C4140x xVar, AbstractC4082g gVar) {
        this.f23182a = cVar;
        this.f23183b = qVar;
        this.f23184c = xVar;
        this.f23185d = executor;
        this.f23186e = gVar;
    }

    @Override // com.google.firebase.iid.AbstractC4117b
    /* renamed from: b */
    public final boolean mo13975b() {
        return this.f23183b.m13933a() != 0;
    }

    @Override // com.google.firebase.iid.AbstractC4117b
    /* renamed from: a */
    public final AbstractC3826k<Void> mo13978a(String str, String str2) {
        return C3830n.m15556a((Object) null);
    }

    @Override // com.google.firebase.iid.AbstractC4117b
    /* renamed from: a */
    public final AbstractC3826k<String> mo13976a(String str, String str2, String str3, String str4) {
        return m13991b(m13992a(str, str3, str4, new Bundle()));
    }

    @Override // com.google.firebase.iid.AbstractC4117b
    /* renamed from: b */
    public final AbstractC3826k<Void> mo13972b(String str, String str2, String str3, String str4) {
        Bundle bundle = new Bundle();
        bundle.putString("delete", "1");
        return m13994a(m13991b(m13992a(str, str3, str4, bundle)));
    }

    @Override // com.google.firebase.iid.AbstractC4117b
    /* renamed from: a */
    public final AbstractC3826k<Void> mo13979a(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("iid-operation", "delete");
        bundle.putString("delete", "1");
        return m13994a(m13991b(m13992a(str, "*", "*", bundle)));
    }

    @Override // com.google.firebase.iid.AbstractC4117b
    /* renamed from: a */
    public final AbstractC3826k<Void> mo13977a(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        String valueOf = String.valueOf("/topics/");
        String valueOf2 = String.valueOf(str3);
        bundle.putString("gcm.topic", valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
        String valueOf3 = String.valueOf("/topics/");
        String valueOf4 = String.valueOf(str3);
        return m13994a(m13991b(m13992a(str, str2, valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3), bundle)));
    }

    @Override // com.google.firebase.iid.AbstractC4117b
    /* renamed from: b */
    public final AbstractC3826k<Void> mo13973b(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        String valueOf = String.valueOf("/topics/");
        String valueOf2 = String.valueOf(str3);
        bundle.putString("gcm.topic", valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
        bundle.putString("delete", "1");
        String valueOf3 = String.valueOf("/topics/");
        String valueOf4 = String.valueOf(str3);
        return m13994a(m13991b(m13992a(str, str2, valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3), bundle)));
    }

    /* renamed from: a */
    private final AbstractC3826k<Bundle> m13992a(String str, String str2, String str3, final Bundle bundle) {
        bundle.putString("scope", str3);
        bundle.putString("sender", str2);
        bundle.putString("subtype", str2);
        bundle.putString("appid", str);
        bundle.putString("gmp_app_id", this.f23182a.m14212c().m14089b());
        bundle.putString("gmsv", Integer.toString(this.f23183b.m13927d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f23183b.m13929b());
        bundle.putString("app_ver_name", this.f23183b.m13928c());
        bundle.putString("cliv", "fiid-12451000");
        bundle.putString("Firebase-Client", this.f23186e.mo14093a());
        final C3827l lVar = new C3827l();
        this.f23185d.execute(new Runnable(this, bundle, lVar) { // from class: com.google.firebase.iid.as

            /* renamed from: a */
            private final C4110at f23179a;

            /* renamed from: b */
            private final Bundle f23180b;

            /* renamed from: c */
            private final C3827l f23181c;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23179a = this;
                this.f23180b = bundle;
                this.f23181c = lVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f23179a.m13995a(this.f23180b, this.f23181c);
            }
        });
        return lVar.m15567a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static String m13996a(Bundle bundle) throws IOException {
        if (bundle != null) {
            String string = bundle.getString("registration_id");
            if (string != null) {
                return string;
            }
            String string2 = bundle.getString("unregistered");
            if (string2 != null) {
                return string2;
            }
            String string3 = bundle.getString(IjkMediaPlayer.AbstractC6581e.f34281n);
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
    private final <T> AbstractC3826k<Void> m13994a(AbstractC3826k<T> kVar) {
        return kVar.mo15579a(C4100aj.m14005a(), new C4112av(this));
    }

    /* renamed from: b */
    private final AbstractC3826k<String> m13991b(AbstractC3826k<Bundle> kVar) {
        return kVar.mo15579a(this.f23185d, new C4111au(this));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final /* synthetic */ void m13995a(Bundle bundle, C3827l lVar) {
        try {
            lVar.m15564a((C3827l) this.f23184c.m13918a(bundle));
        } catch (IOException e) {
            lVar.m15565a((Exception) e);
        }
    }
}
