package com.squareup.okhttp;

import com.squareup.okhttp.internal.C11892i;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.text.C19749ac;

/* renamed from: com.squareup.okhttp.l */
/* loaded from: classes5.dex */
public final class C11940l {

    /* renamed from: a */
    private static final C11945o f40631a = C11945o.m32061a("application/x-www-form-urlencoded");

    /* renamed from: b */
    private final StringBuilder f40632b = new StringBuilder();

    /* renamed from: a */
    public C11940l m32088a(String str, String str2) {
        if (this.f40632b.length() > 0) {
            this.f40632b.append(C19749ac.f60353c);
        }
        try {
            StringBuilder sb = this.f40632b;
            sb.append(URLEncoder.encode(str, "UTF-8"));
            sb.append('=');
            sb.append(URLEncoder.encode(str2, "UTF-8"));
            return this;
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: a */
    public AbstractC11955t m32089a() {
        if (this.f40632b.length() != 0) {
            return AbstractC11955t.m31947a(f40631a, this.f40632b.toString().getBytes(C11892i.f40402d));
        }
        throw new IllegalStateException("Form encoded body must have at least one part.");
    }
}
