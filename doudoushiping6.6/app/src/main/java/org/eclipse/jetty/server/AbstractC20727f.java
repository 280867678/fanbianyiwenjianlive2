package org.eclipse.jetty.server;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.server.AbstractC20671ac;

/* renamed from: org.eclipse.jetty.server.f */
/* loaded from: classes.dex */
public interface AbstractC20727f {

    /* renamed from: c */
    public static final AbstractC20727f f64475c = new AbstractC20727f() { // from class: org.eclipse.jetty.server.f.1
        public String toString() {
            return "UNAUTHENTICATED";
        }
    };

    /* renamed from: d */
    public static final AbstractC20727f f64476d = new AbstractC20727f() { // from class: org.eclipse.jetty.server.f.2
        public String toString() {
            return "NOT CHECKED";
        }
    };

    /* renamed from: e */
    public static final AbstractC20727f f64477e = new AbstractC20733a() { // from class: org.eclipse.jetty.server.f.3
        public String toString() {
            return "CHALLENGE";
        }
    };

    /* renamed from: f */
    public static final AbstractC20727f f64478f = new AbstractC20735c() { // from class: org.eclipse.jetty.server.f.4
        public String toString() {
            return "FAILURE";
        }
    };

    /* renamed from: g */
    public static final AbstractC20727f f64479g = new AbstractC20737e() { // from class: org.eclipse.jetty.server.f.5
        public String toString() {
            return "SEND_SUCCESS";
        }
    };

    /* renamed from: org.eclipse.jetty.server.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC20733a extends AbstractC20736d {
    }

    /* renamed from: org.eclipse.jetty.server.f$b */
    /* loaded from: classes.dex */
    public interface AbstractC20734b extends AbstractC20727f {
        /* renamed from: a */
        AbstractC20727f mo4642a(String str, Object obj, ServletRequest servletRequest);

        /* renamed from: a */
        AbstractC20727f mo4641a(ServletRequest servletRequest);

        /* renamed from: a */
        AbstractC20727f mo4640a(ServletRequest servletRequest, ServletResponse servletResponse);
    }

    /* renamed from: org.eclipse.jetty.server.f$c */
    /* loaded from: classes.dex */
    public interface AbstractC20735c extends AbstractC20736d {
    }

    /* renamed from: org.eclipse.jetty.server.f$d */
    /* loaded from: classes.dex */
    public interface AbstractC20736d extends AbstractC20727f {
    }

    /* renamed from: org.eclipse.jetty.server.f$e */
    /* loaded from: classes.dex */
    public interface AbstractC20737e extends AbstractC20736d {
    }

    /* renamed from: org.eclipse.jetty.server.f$f */
    /* loaded from: classes.dex */
    public interface AbstractC20738f extends AbstractC20727f {
        String getAuthMethod();

        AbstractC20671ac getUserIdentity();

        boolean isUserInRole(AbstractC20671ac.AbstractC20673a aVar, String str);

        void logout();
    }

    /* renamed from: org.eclipse.jetty.server.f$g */
    /* loaded from: classes.dex */
    public interface AbstractC20739g extends AbstractC20727f {
        /* renamed from: a */
        HttpServletRequest m4639a();

        /* renamed from: b */
        HttpServletResponse m4638b();
    }
}
