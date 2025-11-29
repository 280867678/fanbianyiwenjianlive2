package org.eclipse.jetty.servlet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import javax.servlet.DispatcherType;
import javax.servlet.Filter;
import javax.servlet.FilterConfig;
import javax.servlet.FilterRegistration;
import javax.servlet.ServletException;
import org.eclipse.jetty.servlet.C20831d;
import org.eclipse.jetty.servlet.Holder;
import org.eclipse.jetty.util.C20976v;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.servlet.b */
/* loaded from: classes.dex */
public class C20824b extends Holder<Filter> {

    /* renamed from: i */
    private static final AbstractC20904e f64858i = C20902d.m3444a(C20824b.class);

    /* renamed from: j */
    private transient Filter f64859j;

    /* renamed from: k */
    private transient C20825a f64860k;

    /* renamed from: l */
    private transient FilterRegistration.Dynamic f64861l;

    public C20824b() {
        this(Holder.Source.EMBEDDED);
    }

    public C20824b(Holder.Source source) {
        super(source);
    }

    public C20824b(Class<? extends Filter> cls) {
        this(Holder.Source.EMBEDDED);
        m3931a((Class) cls);
    }

    public C20824b(Filter filter) {
        this(Holder.Source.EMBEDDED);
        m3891a(filter);
    }

    @Override // org.eclipse.jetty.servlet.Holder, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        super.doStart();
        if (Filter.class.isAssignableFrom(this.f64829a)) {
            if (this.f64859j == null) {
                try {
                    this.f64859j = ((C20831d.C20832a) this.f64836h.m3726e()).mo3824b((Class<Filter>) m3918g());
                } catch (ServletException e) {
                    Throwable rootCause = e.getRootCause();
                    if (rootCause instanceof InstantiationException) {
                        throw ((InstantiationException) rootCause);
                    } else if (rootCause instanceof IllegalAccessException) {
                        throw ((IllegalAccessException) rootCause);
                    } else {
                        throw e;
                    }
                }
            }
            this.f64860k = new C20825a();
            this.f64859j.mo5828a(this.f64860k);
            return;
        }
        String str = this.f64829a + " is not a javax.servlet.Filter";
        super.stop();
        throw new IllegalStateException(str);
    }

    @Override // org.eclipse.jetty.servlet.Holder, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        Filter filter = this.f64859j;
        if (filter != null) {
            try {
                mo3704a((Object) filter);
            } catch (Exception e) {
                f64858i.mo3407a(e);
            }
        }
        if (!this.f64833e) {
            this.f64859j = null;
        }
        this.f64860k = null;
        super.doStop();
    }

    @Override // org.eclipse.jetty.servlet.Holder
    /* renamed from: a */
    public void mo3704a(Object obj) throws Exception {
        if (obj != null) {
            Filter filter = (Filter) obj;
            filter.mo5831a();
            m3914k().m3759a(filter);
        }
    }

    /* renamed from: a */
    public synchronized void m3891a(Filter filter) {
        this.f64859j = filter;
        this.f64833e = true;
        m3931a((Class) filter.getClass());
        if (m3925b() == null) {
            m3921d(filter.getClass().getName());
        }
    }

    /* renamed from: a */
    public Filter m3892a() {
        return this.f64859j;
    }

    @Override // org.eclipse.jetty.servlet.Holder
    public String toString() {
        return m3925b();
    }

    /* renamed from: c */
    public FilterRegistration.Dynamic m3890c() {
        if (this.f64861l == null) {
            this.f64861l = new C20826b();
        }
        return this.f64861l;
    }

    /* renamed from: org.eclipse.jetty.servlet.b$b */
    /* loaded from: classes.dex */
    protected class C20826b extends Holder<Filter>.C20817b implements FilterRegistration.Dynamic {
        protected C20826b() {
            super();
        }

        @Override // javax.servlet.FilterRegistration
        /* renamed from: a */
        public void mo3885a(EnumSet<DispatcherType> enumSet, boolean z, String... strArr) {
            C20824b.this.m3912n();
            C20829c cVar = new C20829c();
            cVar.m3874a(C20824b.this);
            cVar.m3869b(strArr);
            cVar.m3876a(enumSet);
            if (z) {
                C20824b.this.f64836h.m3748a(cVar);
            } else {
                C20824b.this.f64836h.m3733b(cVar);
            }
        }

        @Override // javax.servlet.FilterRegistration
        /* renamed from: b */
        public void mo3882b(EnumSet<DispatcherType> enumSet, boolean z, String... strArr) {
            C20824b.this.m3912n();
            C20829c cVar = new C20829c();
            cVar.m3874a(C20824b.this);
            cVar.m3873a(strArr);
            cVar.m3876a(enumSet);
            if (z) {
                C20824b.this.f64836h.m3748a(cVar);
            } else {
                C20824b.this.f64836h.m3733b(cVar);
            }
        }

        @Override // javax.servlet.FilterRegistration
        /* renamed from: a */
        public Collection<String> mo3886a() {
            String[] d;
            C20829c[] c = C20824b.this.f64836h.m3731c();
            ArrayList arrayList = new ArrayList();
            for (C20829c cVar : c) {
                if (cVar.m3872b() == C20824b.this && (d = cVar.m3866d()) != null && d.length > 0) {
                    arrayList.addAll(Arrays.asList(d));
                }
            }
            return arrayList;
        }

        @Override // javax.servlet.FilterRegistration
        /* renamed from: b */
        public Collection<String> mo3883b() {
            C20829c[] c = C20824b.this.f64836h.m3731c();
            ArrayList arrayList = new ArrayList();
            for (C20829c cVar : c) {
                if (cVar.m3872b() == C20824b.this) {
                    arrayList.addAll(C20976v.m2934a(cVar.m3868c()));
                }
            }
            return arrayList;
        }
    }

    /* renamed from: org.eclipse.jetty.servlet.b$a */
    /* loaded from: classes.dex */
    class C20825a extends Holder<Filter>.C20816a implements FilterConfig {
        C20825a() {
            super();
        }

        @Override // javax.servlet.FilterConfig
        /* renamed from: a */
        public String mo3889a() {
            return C20824b.this.f64835g;
        }
    }
}
