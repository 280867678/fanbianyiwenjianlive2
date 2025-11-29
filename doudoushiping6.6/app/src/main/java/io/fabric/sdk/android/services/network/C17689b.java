package io.fabric.sdk.android.services.network;

import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17557c;
import io.fabric.sdk.android.C17558d;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: io.fabric.sdk.android.services.network.b */
/* loaded from: classes.dex */
public class C17689b implements AbstractC17691c {

    /* renamed from: a */
    private static final String f56135a = "https";

    /* renamed from: b */
    private final AbstractC17571l f56136b;

    /* renamed from: c */
    private AbstractC17693e f56137c;

    /* renamed from: d */
    private SSLSocketFactory f56138d;

    /* renamed from: e */
    private boolean f56139e;

    public C17689b() {
        this(new C17557c());
    }

    public C17689b(AbstractC17571l lVar) {
        this.f56136b = lVar;
    }

    @Override // io.fabric.sdk.android.services.network.AbstractC17691c
    /* renamed from: a */
    public AbstractC17693e mo17498a() {
        return this.f56137c;
    }

    @Override // io.fabric.sdk.android.services.network.AbstractC17691c
    /* renamed from: a */
    public void mo17495a(AbstractC17693e eVar) {
        if (this.f56137c != eVar) {
            this.f56137c = eVar;
            m17501b();
        }
    }

    /* renamed from: b */
    private synchronized void m17501b() {
        this.f56139e = false;
        this.f56138d = null;
    }

    @Override // io.fabric.sdk.android.services.network.AbstractC17691c
    /* renamed from: a */
    public HttpRequest mo17497a(HttpMethod httpMethod, String str) {
        return mo17496a(httpMethod, str, Collections.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.fabric.sdk.android.services.network.b$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C176901 {

        /* renamed from: a */
        static final /* synthetic */ int[] f56140a = new int[HttpMethod.values().length];

        static {
            try {
                f56140a[HttpMethod.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56140a[HttpMethod.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56140a[HttpMethod.PUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f56140a[HttpMethod.DELETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // io.fabric.sdk.android.services.network.AbstractC17691c
    /* renamed from: a */
    public HttpRequest mo17496a(HttpMethod httpMethod, String str, Map<String, String> map) {
        HttpRequest httpRequest;
        SSLSocketFactory c;
        int i = C176901.f56140a[httpMethod.ordinal()];
        if (i == 1) {
            httpRequest = HttpRequest.m17646a((CharSequence) str, (Map<?, ?>) map, true);
        } else if (i == 2) {
            httpRequest = HttpRequest.m17612b((CharSequence) str, (Map<?, ?>) map, true);
        } else if (i == 3) {
            httpRequest = HttpRequest.m17589d((CharSequence) str);
        } else if (i == 4) {
            httpRequest = HttpRequest.m17580e((CharSequence) str);
        } else {
            throw new IllegalArgumentException("Unsupported HTTP method!");
        }
        if (!(!m17502a(str) || this.f56137c == null || (c = m17500c()) == null)) {
            ((HttpsURLConnection) httpRequest.m17662a()).setSSLSocketFactory(c);
        }
        return httpRequest;
    }

    /* renamed from: a */
    private boolean m17502a(String str) {
        return str != null && str.toLowerCase(Locale.US).startsWith("https");
    }

    /* renamed from: c */
    private synchronized SSLSocketFactory m17500c() {
        if (this.f56138d == null && !this.f56139e) {
            this.f56138d = m17499d();
        }
        return this.f56138d;
    }

    /* renamed from: d */
    private synchronized SSLSocketFactory m17499d() {
        SSLSocketFactory a;
        this.f56139e = true;
        try {
            a = C17692d.m17494a(this.f56137c);
            this.f56136b.mo18001a(C17558d.f55732a, "Custom SSL pinning enabled");
        } catch (Exception e) {
            this.f56136b.mo17992e(C17558d.f55732a, "Exception while validating pinned certs", e);
            return null;
        }
        return a;
    }
}
