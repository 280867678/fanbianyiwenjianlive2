package org.eclipse.jetty.util.p574c;

import com.tencent.bugly.Bugly;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: org.eclipse.jetty.util.c.b */
/* loaded from: classes.dex */
public class C20900b extends AbstractC20899a {

    /* renamed from: a */
    private Level f65073a;

    /* renamed from: b */
    private Logger f65074b;

    public C20900b() {
        this("org.eclipse.jetty.util.log");
    }

    public C20900b(String str) {
        this.f65074b = Logger.getLogger(str);
        if (Boolean.parseBoolean(C20902d.f65084c.getProperty("org.eclipse.jetty.util.log.DEBUG", Bugly.SDK_IS_DEV))) {
            this.f65074b.setLevel(Level.FINE);
        }
        this.f65073a = this.f65074b.getLevel();
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public String mo3419a() {
        return this.f65074b.getName();
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public void mo3414a(String str, Object... objArr) {
        this.f65074b.log(Level.WARNING, m3447d(str, objArr));
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public void mo3407a(Throwable th) {
        mo3415a("", th);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public void mo3415a(String str, Throwable th) {
        this.f65074b.log(Level.WARNING, str, th);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: b */
    public void mo3400b(String str, Object... objArr) {
        this.f65074b.log(Level.INFO, m3447d(str, objArr));
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: b */
    public void mo3399b(Throwable th) {
        mo3401b("", th);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: b */
    public void mo3401b(String str, Throwable th) {
        this.f65074b.log(Level.INFO, str, th);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: b */
    public boolean mo3403b() {
        return this.f65074b.isLoggable(Level.FINE);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public void mo3404a(boolean z) {
        if (z) {
            this.f65073a = this.f65074b.getLevel();
            this.f65074b.setLevel(Level.FINE);
            return;
        }
        this.f65074b.setLevel(this.f65073a);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: c */
    public void mo3394c(String str, Object... objArr) {
        this.f65074b.log(Level.FINE, m3447d(str, objArr));
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: c */
    public void mo3393c(Throwable th) {
        mo3395c("", th);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: c */
    public void mo3395c(String str, Throwable th) {
        this.f65074b.log(Level.FINE, str, th);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20899a
    /* renamed from: b */
    protected AbstractC20904e mo3402b(String str) {
        return new C20900b(str);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: d */
    public void mo3390d(Throwable th) {
        if (C20902d.m3427d()) {
            mo3415a(C20902d.f65083b, th);
        }
    }

    /* renamed from: d */
    private String m3447d(String str, Object... objArr) {
        String valueOf = String.valueOf(str);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : objArr) {
            int indexOf = valueOf.indexOf("{}", i);
            if (indexOf < 0) {
                sb.append(valueOf.substring(i));
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append(obj);
                i = valueOf.length();
            } else {
                sb.append(valueOf.substring(i, indexOf));
                sb.append(String.valueOf(obj));
                i = indexOf + 2;
            }
        }
        sb.append(valueOf.substring(i));
        return sb.toString();
    }
}
