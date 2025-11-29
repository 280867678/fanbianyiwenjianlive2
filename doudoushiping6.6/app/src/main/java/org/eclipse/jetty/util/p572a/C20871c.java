package org.eclipse.jetty.util.p572a;

import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.eclipse.jetty.util.C20949j;
import org.eclipse.jetty.util.p572a.C20859a;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.util.a.c */
/* loaded from: classes.dex */
public class C20871c implements C20859a.AbstractC20863c {

    /* renamed from: a */
    private static final AbstractC20904e f65027a = C20902d.m3444a(C20871c.class);

    /* renamed from: b */
    private final boolean f65028b;

    /* renamed from: c */
    private final C20949j f65029c;

    /* renamed from: d */
    private final SimpleDateFormat f65030d;

    public C20871c() {
        this(false);
    }

    public C20871c(boolean z) {
        this(C20949j.f65274c, TimeZone.getTimeZone("GMT"), z);
    }

    public C20871c(String str, TimeZone timeZone, boolean z) {
        this.f65029c = new C20949j(str);
        this.f65029c.m3106a(timeZone);
        this.f65028b = z;
        this.f65030d = new SimpleDateFormat(str);
        this.f65030d.setTimeZone(timeZone);
    }

    public C20871c(String str, TimeZone timeZone, boolean z, Locale locale) {
        this.f65029c = new C20949j(str, locale);
        this.f65029c.m3106a(timeZone);
        this.f65028b = z;
        this.f65030d = new SimpleDateFormat(str, new DateFormatSymbols(locale));
        this.f65030d.setTimeZone(timeZone);
    }

    @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20863c
    /* renamed from: a */
    public Object mo3500a(Map map) {
        Object parseObject;
        if (this.f65028b) {
            try {
                synchronized (this.f65030d) {
                    parseObject = this.f65030d.parseObject((String) map.get("value"));
                }
                return parseObject;
            } catch (Exception e) {
                f65027a.mo3407a(e);
                return null;
            }
        } else {
            throw new UnsupportedOperationException();
        }
    }

    @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20863c
    /* renamed from: a */
    public void mo3501a(Object obj, C20859a.AbstractC20866f fVar) {
        String a = this.f65029c.m3107a((Date) obj);
        if (this.f65028b) {
            fVar.mo3534a((Class) obj.getClass());
            fVar.mo3530a("value", a);
            return;
        }
        fVar.mo3533a(a);
    }
}
