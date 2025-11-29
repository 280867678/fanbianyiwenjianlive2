package io.fabric.sdk.android.services.common;

import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.services.network.AbstractC17691c;
import io.fabric.sdk.android.services.network.HttpMethod;
import io.fabric.sdk.android.services.network.HttpRequest;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: io.fabric.sdk.android.services.common.a */
/* loaded from: classes.dex */
public abstract class AbstractC17607a {

    /* renamed from: a */
    private static final Pattern f55901a = Pattern.compile("http(s?)://[^\\/]+", 2);

    /* renamed from: e */
    public static final String f55902e = "X-CRASHLYTICS-API-KEY";

    /* renamed from: f */
    public static final String f55903f = "X-CRASHLYTICS-DEVELOPER-TOKEN";

    /* renamed from: g */
    public static final String f55904g = "X-CRASHLYTICS-API-CLIENT-TYPE";

    /* renamed from: h */
    public static final String f55905h = "X-CRASHLYTICS-API-CLIENT-VERSION";

    /* renamed from: i */
    public static final String f55906i = "X-REQUEST-ID";

    /* renamed from: j */
    public static final String f55907j = "User-Agent";

    /* renamed from: k */
    public static final String f55908k = "Accept";

    /* renamed from: l */
    public static final String f55909l = "Crashlytics Android SDK/";

    /* renamed from: m */
    public static final String f55910m = "application/json";

    /* renamed from: n */
    public static final String f55911n = "470fa2b4ae81cd56ecbcda9735803434cec591fa";

    /* renamed from: o */
    public static final int f55912o = 10000;

    /* renamed from: p */
    public static final String f55913p = "android";

    /* renamed from: b */
    private final String f55914b;

    /* renamed from: c */
    private final AbstractC17691c f55915c;

    /* renamed from: d */
    private final HttpMethod f55916d;

    /* renamed from: q */
    protected final AbstractC17568i f55917q;

    /* renamed from: r */
    private final String f55918r;

    public AbstractC17607a(AbstractC17568i iVar, String str, String str2, AbstractC17691c cVar, HttpMethod httpMethod) {
        if (str2 == null) {
            throw new IllegalArgumentException("url must not be null.");
        } else if (cVar != null) {
            this.f55917q = iVar;
            this.f55918r = str;
            this.f55914b = m17839a(str2);
            this.f55915c = cVar;
            this.f55916d = httpMethod;
        } else {
            throw new IllegalArgumentException("requestFactory must not be null.");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public String m17840a() {
        return this.f55914b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public HttpRequest m17837b() {
        return m17838a(Collections.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public HttpRequest m17838a(Map<String, String> map) {
        HttpRequest e = this.f55915c.mo17496a(this.f55916d, m17840a(), map).m17583d(false).m17581e(10000);
        return e.m17635a("User-Agent", f55909l + this.f55917q.mo18019a()).m17635a(f55903f, "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }

    /* renamed from: a */
    private String m17839a(String str) {
        return !CommonUtils.m17878e(this.f55918r) ? f55901a.matcher(str).replaceFirst(this.f55918r) : str;
    }
}
