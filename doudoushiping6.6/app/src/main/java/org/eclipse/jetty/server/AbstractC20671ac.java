package org.eclipse.jetty.server;

import java.security.Principal;
import java.util.Map;
import javax.security.auth.Subject;

/* renamed from: org.eclipse.jetty.server.ac */
/* loaded from: classes.dex */
public interface AbstractC20671ac {

    /* renamed from: a */
    public static final AbstractC20671ac f64224a = new AbstractC20674b() { // from class: org.eclipse.jetty.server.ac.1
        @Override // org.eclipse.jetty.server.AbstractC20671ac
        /* renamed from: a */
        public Subject mo5073a() {
            return null;
        }

        @Override // org.eclipse.jetty.server.AbstractC20671ac
        /* renamed from: a */
        public boolean mo5072a(String str, AbstractC20673a aVar) {
            return false;
        }

        @Override // org.eclipse.jetty.server.AbstractC20671ac
        /* renamed from: b */
        public Principal mo5071b() {
            return null;
        }

        public String toString() {
            return "UNAUTHENTICATED";
        }
    };

    /* renamed from: org.eclipse.jetty.server.ac$a */
    /* loaded from: classes.dex */
    public interface AbstractC20673a {
        /* renamed from: a */
        String mo3706a();

        /* renamed from: b */
        String m5070b();

        /* renamed from: c */
        Map<String, String> mo3694c();
    }

    /* renamed from: org.eclipse.jetty.server.ac$b */
    /* loaded from: classes.dex */
    public interface AbstractC20674b extends AbstractC20671ac {
    }

    /* renamed from: a */
    Subject mo5073a();

    /* renamed from: a */
    boolean mo5072a(String str, AbstractC20673a aVar);

    /* renamed from: b */
    Principal mo5071b();
}
