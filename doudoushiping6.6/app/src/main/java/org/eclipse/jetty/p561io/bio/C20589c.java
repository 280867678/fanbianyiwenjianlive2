package org.eclipse.jetty.p561io.bio;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

/* renamed from: org.eclipse.jetty.io.bio.c */
/* loaded from: classes.dex */
public class C20589c extends C20588b {

    /* renamed from: a */
    String f63962a;

    /* renamed from: b */
    ByteArrayInputStream f63963b;

    /* renamed from: c */
    ByteArrayOutputStream f63964c;

    public C20589c() {
        super(null, null);
        this.f63962a = "UTF-8";
        this.f63963b = new ByteArrayInputStream(new byte[0]);
        this.f63964c = new ByteArrayOutputStream();
        this.f63957d = this.f63963b;
        this.f63958e = this.f63964c;
    }

    public C20589c(String str) {
        this();
        if (str != null) {
            this.f63962a = str;
        }
    }

    /* renamed from: a */
    public void m5476a(String str) {
        try {
            this.f63963b = new ByteArrayInputStream(str.getBytes(this.f63962a));
            this.f63957d = this.f63963b;
            this.f63964c = new ByteArrayOutputStream();
            this.f63958e = this.f63964c;
            this.f63960g = false;
            this.f63961h = false;
        } catch (Exception e) {
            throw new IllegalStateException(e.toString());
        }
    }

    /* renamed from: a */
    public String m5477a() {
        try {
            String str = new String(this.f63964c.toByteArray(), this.f63962a);
            this.f63964c.reset();
            return str;
        } catch (Exception e) {
            final String str2 = this.f63962a;
            throw new IllegalStateException(str2) { // from class: org.eclipse.jetty.io.bio.StringEndPoint$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    initCause(e);
                }
            };
        }
    }

    /* renamed from: b */
    public boolean m5475b() {
        return this.f63963b.available() > 0;
    }
}
