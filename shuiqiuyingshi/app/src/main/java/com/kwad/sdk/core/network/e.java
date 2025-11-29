package com.kwad.sdk.core.network;

import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ap;
import com.kwad.sdk.utils.at;
import java.io.File;
import java.nio.charset.Charset;

/* loaded from: classes6.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static volatile e f3333a;

    /* renamed from: b  reason: collision with root package name */
    private String f3334b = c();

    private e() {
    }

    public static e a() {
        if (f3333a == null) {
            synchronized (e.class) {
                if (f3333a == null) {
                    f3333a = new e();
                }
            }
        }
        return f3333a;
    }

    private static void b(String str) {
        try {
            com.kwad.sdk.utils.o.a(new File(ap.e(((com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class)).a())), str, Charset.forName("UTF-8"), false);
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
        }
    }

    private static String c() {
        try {
            return com.kwad.sdk.utils.o.a(new File(ap.e(((com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class)).a())), Charset.forName("UTF-8"));
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
            return null;
        }
    }

    public final void a(String str) {
        if (!at.a(this.f3334b, str)) {
            this.f3334b = str;
            b(str);
        }
    }

    public final String b() {
        return this.f3334b;
    }
}
