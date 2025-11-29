package org.seamless.util.p596b;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/* renamed from: org.seamless.util.b.a */
/* loaded from: classes.dex */
public class C21468a {

    /* renamed from: a */
    public static final Configuration f66339a;

    /* renamed from: b */
    public static final SessionFactory f66340b;

    static {
        try {
            f66339a = new Configuration().configure();
            f66340b = f66339a.buildSessionFactory();
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    /* renamed from: a */
    public static Configuration m1324a() {
        return f66339a;
    }

    /* renamed from: b */
    public static SessionFactory m1323b() {
        return f66340b;
    }
}
