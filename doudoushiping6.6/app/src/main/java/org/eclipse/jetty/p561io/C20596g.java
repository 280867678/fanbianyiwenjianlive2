package org.eclipse.jetty.p561io;

import java.text.DateFormatSymbols;
import java.util.Locale;
import org.eclipse.jetty.util.C20949j;

/* renamed from: org.eclipse.jetty.io.g */
/* loaded from: classes.dex */
public class C20596g extends C20949j {

    /* renamed from: a */
    AbstractC20592e f63978a;

    /* renamed from: b */
    String f63979b;

    public C20596g() {
    }

    public C20596g(String str, DateFormatSymbols dateFormatSymbols) {
        super(str, dateFormatSymbols);
    }

    public C20596g(String str, Locale locale) {
        super(str, locale);
    }

    public C20596g(String str) {
        super(str);
    }

    /* renamed from: a */
    public synchronized AbstractC20592e m5419a(long j) {
        String b = super.m3104b(j);
        if (b == this.f63979b) {
            return this.f63978a;
        }
        this.f63979b = b;
        this.f63978a = new C20599j(b);
        return this.f63978a;
    }
}
