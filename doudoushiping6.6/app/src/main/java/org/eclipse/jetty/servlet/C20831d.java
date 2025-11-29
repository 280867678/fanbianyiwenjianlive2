package org.eclipse.jetty.servlet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.EventListener;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.servlet.DispatcherType;
import javax.servlet.Filter;
import javax.servlet.FilterRegistration;
import javax.servlet.RequestDispatcher;
import javax.servlet.Servlet;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.ServletException;
import javax.servlet.ServletRegistration;
import javax.servlet.ServletSecurityElement;
import javax.servlet.SessionCookieConfig;
import javax.servlet.SessionTrackingMode;
import javax.servlet.descriptor.JspConfigDescriptor;
import javax.servlet.descriptor.JspPropertyGroupDescriptor;
import javax.servlet.descriptor.TaglibDescriptor;
import org.eclipse.jetty.security.AbstractC20633b;
import org.eclipse.jetty.security.AbstractC20652r;
import org.eclipse.jetty.security.C20634c;
import org.eclipse.jetty.security.C20635d;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.AbstractC20790l;
import org.eclipse.jetty.server.C20786j;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.server.handler.C20761h;
import org.eclipse.jetty.server.handler.C20766j;
import org.eclipse.jetty.server.handler.C20769l;
import org.eclipse.jetty.server.p566d.C20716i;
import org.eclipse.jetty.servlet.Holder;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.p573b.AbstractC20884a;

/* renamed from: org.eclipse.jetty.servlet.d */
/* loaded from: classes.dex */
public class C20831d extends C20751d {

    /* renamed from: c */
    public static final int f64878c = 1;

    /* renamed from: d */
    public static final int f64879d = 2;

    /* renamed from: e */
    public static final int f64880e = 0;

    /* renamed from: g */
    public static final int f64881g = 0;

    /* renamed from: h */
    protected final List<AbstractC20833b> f64882h;

    /* renamed from: i */
    protected Class<? extends AbstractC20652r> f64883i;

    /* renamed from: l */
    protected C20716i f64884l;

    /* renamed from: m */
    protected AbstractC20652r f64885m;

    /* renamed from: n */
    protected C20837e f64886n;

    /* renamed from: o */
    protected C20769l f64887o;

    /* renamed from: p */
    protected int f64888p;

    /* renamed from: q */
    protected JspConfigDescriptor f64889q;

    /* renamed from: r */
    protected Object f64890r;

    /* renamed from: s */
    private boolean f64891s;

    /* renamed from: org.eclipse.jetty.servlet.d$b */
    /* loaded from: classes.dex */
    public interface AbstractC20833b {
        /* renamed from: a */
        <T extends EventListener> T m3808a(T t) throws ServletException;

        /* renamed from: a */
        <T extends Filter> T m3807a(T t) throws ServletException;

        /* renamed from: a */
        <T extends Servlet> T m3806a(T t) throws ServletException;

        /* renamed from: a */
        void m3805a(C20824b bVar) throws ServletException;

        /* renamed from: a */
        void m3804a(C20840f fVar) throws ServletException;

        /* renamed from: b */
        void m3803b(EventListener eventListener);

        /* renamed from: b */
        void m3802b(Filter filter);

        /* renamed from: b */
        void m3801b(Servlet servlet);
    }

    public C20831d() {
        this(null, null, null, null, null);
    }

    public C20831d(int i) {
        this(null, null, i);
    }

    public C20831d(AbstractC20790l lVar, String str) {
        this(lVar, str, null, null, null, null);
    }

    public C20831d(AbstractC20790l lVar, String str, int i) {
        this(lVar, str, null, null, null, null);
        this.f64888p = i;
    }

    public C20831d(AbstractC20790l lVar, String str, boolean z, boolean z2) {
        this(lVar, str, (z ? 1 : 0) | (z2 ? 2 : 0));
    }

    public C20831d(AbstractC20790l lVar, C20716i iVar, AbstractC20652r rVar, C20837e eVar, C20761h hVar) {
        this(lVar, null, iVar, rVar, eVar, hVar);
    }

    public C20831d(AbstractC20790l lVar, String str, C20716i iVar, AbstractC20652r rVar, C20837e eVar, C20761h hVar) {
        super((C20751d.C20757f) null);
        this.f64882h = new ArrayList();
        this.f64883i = C20635d.class;
        this.f64891s = true;
        this.f64528b = new C20832a();
        this.f64884l = iVar;
        this.f64885m = rVar;
        this.f64886n = eVar;
        if (hVar != null) {
            m4501a(hVar);
        }
        if (str != null) {
            m4478e(str);
        }
        if (lVar instanceof C20769l) {
            ((C20769l) lVar).m4365a((AbstractC20789k) this);
        } else if (lVar instanceof C20766j) {
            ((C20766j) lVar).m4371a((AbstractC20789k) this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.C20751d, org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        super.doStop();
        List<AbstractC20833b> list = this.f64882h;
        if (list != null) {
            list.clear();
        }
        C20769l lVar = this.f64887o;
        if (lVar != null) {
            lVar.m4365a((AbstractC20789k) null);
        }
    }

    /* renamed from: K */
    public Class<? extends AbstractC20652r> m3864K() {
        return this.f64883i;
    }

    /* renamed from: d */
    public void m3837d(Class<? extends AbstractC20652r> cls) {
        this.f64883i = cls;
    }

    /* renamed from: L */
    protected C20716i m3863L() {
        return new C20716i();
    }

    /* renamed from: M */
    protected AbstractC20652r m3862M() {
        try {
            return this.f64883i.newInstance();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: N */
    protected C20837e m3861N() {
        return new C20837e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.C20751d
    /* renamed from: w */
    public void mo3834w() throws Exception {
        m3858R();
        m3860O();
        m3859Q();
        C20769l lVar = this.f64886n;
        AbstractC20652r rVar = this.f64885m;
        if (rVar != null) {
            rVar.m4365a((AbstractC20789k) lVar);
            lVar = this.f64885m;
        }
        C20716i iVar = this.f64884l;
        if (iVar != null) {
            iVar.m4365a((AbstractC20789k) lVar);
            lVar = this.f64884l;
        }
        this.f64887o = this;
        while (true) {
            C20769l lVar2 = this.f64887o;
            if (lVar2 == lVar || !(lVar2.m4366J() instanceof C20769l)) {
                break;
            }
            this.f64887o = (C20769l) this.f64887o.m4366J();
        }
        C20769l lVar3 = this.f64887o;
        if (lVar3 != lVar) {
            if (lVar3.m4366J() == null) {
                this.f64887o.m4365a((AbstractC20789k) lVar);
            } else {
                throw new IllegalStateException("!ScopedHandler");
            }
        }
        super.mo3834w();
        C20837e eVar = this.f64886n;
        if (eVar != null && eVar.isStarted()) {
            for (int size = this.f64882h.size() - 1; size >= 0; size--) {
                AbstractC20833b bVar = this.f64882h.get(size);
                if (this.f64886n.m3728d() != null) {
                    for (C20824b bVar2 : this.f64886n.m3728d()) {
                        bVar.m3805a(bVar2);
                    }
                }
                if (this.f64886n.m3724g() != null) {
                    for (C20840f fVar : this.f64886n.m3724g()) {
                        bVar.m3804a(fVar);
                    }
                }
            }
            this.f64886n.m3721j();
        }
    }

    /* renamed from: O */
    public AbstractC20652r m3860O() {
        if (this.f64885m == null && (this.f64888p & 2) != 0 && !isStarted()) {
            this.f64885m = m3862M();
        }
        return this.f64885m;
    }

    /* renamed from: Q */
    public C20837e m3859Q() {
        if (this.f64886n == null && !isStarted()) {
            this.f64886n = m3861N();
        }
        return this.f64886n;
    }

    /* renamed from: R */
    public C20716i m3858R() {
        if (this.f64884l == null && (this.f64888p & 1) != 0 && !isStarted()) {
            this.f64884l = m3863L();
        }
        return this.f64884l;
    }

    /* renamed from: c */
    public C20840f m3838c(String str, String str2) {
        return m3859Q().m3762a(str, str2);
    }

    /* renamed from: a */
    public C20840f m3855a(Class<? extends Servlet> cls, String str) {
        return m3859Q().m3762a(cls.getName(), str);
    }

    /* renamed from: a */
    public void m3841a(C20840f fVar, String str) {
        m3859Q().m3745a(fVar, str);
    }

    /* renamed from: a */
    public void m3845a(C20824b bVar, String str, EnumSet<DispatcherType> enumSet) {
        m3859Q().m3750a(bVar, str, enumSet);
    }

    /* renamed from: a */
    public C20824b m3854a(Class<? extends Filter> cls, String str, EnumSet<DispatcherType> enumSet) {
        return m3859Q().m3764a(cls, str, enumSet);
    }

    /* renamed from: a */
    public C20824b m3853a(String str, String str2, EnumSet<DispatcherType> enumSet) {
        return m3859Q().m3760a(str, str2, enumSet);
    }

    /* renamed from: a */
    protected ServletRegistration.Dynamic m3842a(C20840f fVar) {
        return fVar.m3711C();
    }

    /* renamed from: g */
    protected void m3835g(String... strArr) {
        AbstractC20652r rVar = this.f64885m;
        if (rVar != null && (rVar instanceof AbstractC20633b)) {
            HashSet hashSet = new HashSet();
            Set<String> W_ = ((AbstractC20633b) this.f64885m).mo5278W_();
            if (W_ != null) {
                hashSet.addAll(W_);
            }
            hashSet.addAll(Arrays.asList(strArr));
            ((C20635d) this.f64885m).m5269a((Set<String>) hashSet);
        }
    }

    /* renamed from: a */
    public Set<String> m3848a(ServletRegistration.Dynamic dynamic, ServletSecurityElement servletSecurityElement) {
        Collection<String> a = dynamic.mo3678a();
        if (a != null) {
            for (String str : a) {
                for (C20634c cVar : C20635d.m5276a(dynamic.mo3667c(), str, servletSecurityElement)) {
                    ((AbstractC20633b) m3860O()).mo5268a(cVar);
                }
            }
        }
        return Collections.emptySet();
    }

    @Override // org.eclipse.jetty.server.handler.C20751d
    /* renamed from: b */
    public void mo3840b(EventListener eventListener) {
        if (this.f64891s && (eventListener instanceof ServletContextListener)) {
            this.f64890r = LazyList.add(this.f64890r, eventListener);
        }
    }

    /* renamed from: S */
    public boolean m3857S() {
        return this.f64891s;
    }

    /* renamed from: f */
    public void m3836f(boolean z) {
        this.f64891s = z;
    }

    @Override // org.eclipse.jetty.server.handler.C20751d
    /* renamed from: a */
    public void mo3849a(ServletContextListener servletContextListener, ServletContextEvent servletContextEvent) {
        try {
            if (LazyList.contains(this.f64890r, servletContextListener)) {
                m4495b().m4440a(false);
            }
            super.mo3849a(servletContextListener, servletContextEvent);
        } finally {
            m4495b().m4440a(true);
        }
    }

    @Override // org.eclipse.jetty.server.handler.C20751d
    /* renamed from: b */
    public void mo3839b(ServletContextListener servletContextListener, ServletContextEvent servletContextEvent) {
        super.mo3839b(servletContextListener, servletContextEvent);
    }

    /* renamed from: a */
    public void m3846a(C20716i iVar) {
        if (!isStarted()) {
            this.f64884l = iVar;
            return;
        }
        throw new IllegalStateException(AbstractC20884a.STARTED);
    }

    /* renamed from: a */
    public void m3847a(AbstractC20652r rVar) {
        if (!isStarted()) {
            this.f64885m = rVar;
            return;
        }
        throw new IllegalStateException(AbstractC20884a.STARTED);
    }

    /* renamed from: a */
    public void m3843a(C20837e eVar) {
        if (!isStarted()) {
            this.f64886n = eVar;
            return;
        }
        throw new IllegalStateException(AbstractC20884a.STARTED);
    }

    /* renamed from: T */
    public List<AbstractC20833b> m3856T() {
        return Collections.unmodifiableList(this.f64882h);
    }

    /* renamed from: a */
    public void m3852a(List<AbstractC20833b> list) {
        this.f64882h.clear();
        this.f64882h.addAll(list);
    }

    /* renamed from: a */
    public void m3844a(AbstractC20833b bVar) {
        this.f64882h.add(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m3850a(Servlet servlet) {
        for (AbstractC20833b bVar : this.f64882h) {
            bVar.m3801b(servlet);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m3851a(Filter filter) {
        for (AbstractC20833b bVar : this.f64882h) {
            bVar.m3802b(filter);
        }
    }

    /* renamed from: org.eclipse.jetty.servlet.d$d */
    /* loaded from: classes.dex */
    public static class C20835d implements JspPropertyGroupDescriptor {

        /* renamed from: b */
        private String f64896b;

        /* renamed from: c */
        private String f64897c;

        /* renamed from: d */
        private String f64898d;

        /* renamed from: e */
        private String f64899e;

        /* renamed from: h */
        private String f64902h;

        /* renamed from: i */
        private String f64903i;

        /* renamed from: j */
        private String f64904j;

        /* renamed from: k */
        private String f64905k;

        /* renamed from: l */
        private String f64906l;

        /* renamed from: a */
        private List<String> f64895a = new ArrayList();

        /* renamed from: f */
        private List<String> f64900f = new ArrayList();

        /* renamed from: g */
        private List<String> f64901g = new ArrayList();

        @Override // javax.servlet.descriptor.JspPropertyGroupDescriptor
        /* renamed from: a */
        public Collection<String> mo3796a() {
            return new ArrayList(this.f64895a);
        }

        /* renamed from: a */
        public void m3795a(String str) {
            if (!this.f64895a.contains(str)) {
                this.f64895a.add(str);
            }
        }

        @Override // javax.servlet.descriptor.JspPropertyGroupDescriptor
        /* renamed from: b */
        public String mo3794b() {
            return this.f64896b;
        }

        /* renamed from: b */
        public void m3793b(String str) {
            this.f64896b = str;
        }

        @Override // javax.servlet.descriptor.JspPropertyGroupDescriptor
        /* renamed from: c */
        public String mo3792c() {
            return this.f64897c;
        }

        /* renamed from: c */
        public void m3791c(String str) {
            this.f64897c = str;
        }

        /* renamed from: d */
        public void m3789d(String str) {
            this.f64898d = str;
        }

        /* renamed from: e */
        public void m3787e(String str) {
            this.f64899e = str;
        }

        /* renamed from: f */
        public void m3785f(String str) {
            this.f64902h = str;
        }

        /* renamed from: g */
        public void m3783g(String str) {
            this.f64903i = str;
        }

        /* renamed from: h */
        public void m3781h(String str) {
            this.f64904j = str;
        }

        /* renamed from: i */
        public void m3779i(String str) {
            this.f64905k = str;
        }

        /* renamed from: j */
        public void m3777j(String str) {
            this.f64906l = str;
        }

        @Override // javax.servlet.descriptor.JspPropertyGroupDescriptor
        /* renamed from: d */
        public String mo3790d() {
            return this.f64898d;
        }

        @Override // javax.servlet.descriptor.JspPropertyGroupDescriptor
        /* renamed from: e */
        public String mo3788e() {
            return this.f64899e;
        }

        @Override // javax.servlet.descriptor.JspPropertyGroupDescriptor
        /* renamed from: f */
        public Collection<String> mo3786f() {
            return new ArrayList(this.f64900f);
        }

        /* renamed from: k */
        public void m3775k(String str) {
            if (!this.f64900f.contains(str)) {
                this.f64900f.add(str);
            }
        }

        @Override // javax.servlet.descriptor.JspPropertyGroupDescriptor
        /* renamed from: g */
        public Collection<String> mo3784g() {
            return new ArrayList(this.f64901g);
        }

        /* renamed from: l */
        public void m3773l(String str) {
            if (!this.f64901g.contains(str)) {
                this.f64901g.add(str);
            }
        }

        @Override // javax.servlet.descriptor.JspPropertyGroupDescriptor
        /* renamed from: h */
        public String mo3782h() {
            return this.f64902h;
        }

        @Override // javax.servlet.descriptor.JspPropertyGroupDescriptor
        /* renamed from: i */
        public String mo3780i() {
            return this.f64903i;
        }

        @Override // javax.servlet.descriptor.JspPropertyGroupDescriptor
        /* renamed from: j */
        public String mo3778j() {
            return this.f64904j;
        }

        @Override // javax.servlet.descriptor.JspPropertyGroupDescriptor
        /* renamed from: k */
        public String mo3776k() {
            return this.f64905k;
        }

        @Override // javax.servlet.descriptor.JspPropertyGroupDescriptor
        /* renamed from: l */
        public String mo3774l() {
            return this.f64906l;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("JspPropertyGroupDescriptor:");
            stringBuffer.append(" el-ignored=" + this.f64896b);
            stringBuffer.append(" is-xml=" + this.f64899e);
            stringBuffer.append(" page-encoding=" + this.f64897c);
            stringBuffer.append(" scripting-invalid=" + this.f64898d);
            stringBuffer.append(" deferred-syntax-allowed-as-literal=" + this.f64902h);
            stringBuffer.append(" trim-directive-whitespaces" + this.f64903i);
            stringBuffer.append(" default-content-type=" + this.f64904j);
            stringBuffer.append(" buffer=" + this.f64905k);
            stringBuffer.append(" error-on-undeclared-namespace=" + this.f64906l);
            Iterator<String> it2 = this.f64900f.iterator();
            while (it2.hasNext()) {
                stringBuffer.append(" include-prelude=" + it2.next());
            }
            Iterator<String> it3 = this.f64901g.iterator();
            while (it3.hasNext()) {
                stringBuffer.append(" include-coda=" + it3.next());
            }
            return stringBuffer.toString();
        }
    }

    /* renamed from: org.eclipse.jetty.servlet.d$e */
    /* loaded from: classes.dex */
    public static class C20836e implements TaglibDescriptor {

        /* renamed from: a */
        private String f64907a;

        /* renamed from: b */
        private String f64908b;

        @Override // javax.servlet.descriptor.TaglibDescriptor
        /* renamed from: a */
        public String mo3772a() {
            return this.f64907a;
        }

        /* renamed from: a */
        public void m3771a(String str) {
            this.f64907a = str;
        }

        @Override // javax.servlet.descriptor.TaglibDescriptor
        /* renamed from: b */
        public String mo3770b() {
            return this.f64908b;
        }

        /* renamed from: b */
        public void m3769b(String str) {
            this.f64908b = str;
        }

        public String toString() {
            return "TagLibDescriptor: taglib-uri=" + this.f64907a + " location=" + this.f64908b;
        }
    }

    /* renamed from: org.eclipse.jetty.servlet.d$c */
    /* loaded from: classes.dex */
    public static class C20834c implements JspConfigDescriptor {

        /* renamed from: a */
        private List<TaglibDescriptor> f64893a = new ArrayList();

        /* renamed from: b */
        private List<JspPropertyGroupDescriptor> f64894b = new ArrayList();

        @Override // javax.servlet.descriptor.JspConfigDescriptor
        /* renamed from: a */
        public Collection<TaglibDescriptor> mo3800a() {
            return new ArrayList(this.f64893a);
        }

        /* renamed from: a */
        public void m3798a(TaglibDescriptor taglibDescriptor) {
            this.f64893a.add(taglibDescriptor);
        }

        @Override // javax.servlet.descriptor.JspConfigDescriptor
        /* renamed from: b */
        public Collection<JspPropertyGroupDescriptor> mo3797b() {
            return new ArrayList(this.f64894b);
        }

        /* renamed from: a */
        public void m3799a(JspPropertyGroupDescriptor jspPropertyGroupDescriptor) {
            this.f64894b.add(jspPropertyGroupDescriptor);
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("JspConfigDescriptor: \n");
            Iterator<TaglibDescriptor> it2 = this.f64893a.iterator();
            while (it2.hasNext()) {
                stringBuffer.append(it2.next() + "\n");
            }
            Iterator<JspPropertyGroupDescriptor> it3 = this.f64894b.iterator();
            while (it3.hasNext()) {
                stringBuffer.append(it3.next() + "\n");
            }
            return stringBuffer.toString();
        }
    }

    /* renamed from: org.eclipse.jetty.servlet.d$a */
    /* loaded from: classes.dex */
    public class C20832a extends C20751d.C20757f {
        public C20832a() {
            super();
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: g */
        public RequestDispatcher mo3818g(String str) {
            C20840f c;
            C20831d dVar = C20831d.this;
            if (dVar.f64886n == null || (c = C20831d.this.f64886n.m3730c(str)) == null || !c.m3684u()) {
                return null;
            }
            return new C20786j(dVar, str);
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: b */
        public FilterRegistration.Dynamic mo3823b(String str, Class<? extends Filter> cls) {
            if (C20831d.this.isStarted()) {
                throw new IllegalStateException();
            } else if (this.f64552e) {
                C20837e Q = C20831d.this.m3859Q();
                C20824b d = Q.m3727d(str);
                if (d == null) {
                    C20824b b = Q.m3734b(Holder.Source.JAVAX_API);
                    b.m3921d(str);
                    b.m3931a((Class) cls);
                    Q.m3752a(b);
                    return b.m3890c();
                } else if (d.m3919f() != null || d.m3918g() != null) {
                    return null;
                } else {
                    d.m3931a((Class) cls);
                    return d.m3890c();
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: c */
        public FilterRegistration.Dynamic mo3820c(String str, String str2) {
            if (C20831d.this.isStarted()) {
                throw new IllegalStateException();
            } else if (this.f64552e) {
                C20837e Q = C20831d.this.m3859Q();
                C20824b d = Q.m3727d(str);
                if (d == null) {
                    C20824b b = Q.m3734b(Holder.Source.JAVAX_API);
                    b.m3921d(str);
                    b.m3924b(str2);
                    Q.m3752a(b);
                    return b.m3890c();
                } else if (d.m3919f() != null || d.m3918g() != null) {
                    return null;
                } else {
                    d.m3924b(str2);
                    return d.m3890c();
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: a */
        public FilterRegistration.Dynamic mo3830a(String str, Filter filter) {
            if (C20831d.this.isStarted()) {
                throw new IllegalStateException();
            } else if (this.f64552e) {
                C20837e Q = C20831d.this.m3859Q();
                C20824b d = Q.m3727d(str);
                if (d == null) {
                    C20824b b = Q.m3734b(Holder.Source.JAVAX_API);
                    b.m3921d(str);
                    b.m3891a(filter);
                    Q.m3752a(b);
                    return b.m3890c();
                } else if (d.m3919f() != null || d.m3918g() != null) {
                    return null;
                } else {
                    d.m3891a(filter);
                    return d.m3890c();
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: a */
        public ServletRegistration.Dynamic mo3832a(String str, Class<? extends Servlet> cls) {
            if (!C20831d.this.isStarting()) {
                throw new IllegalStateException();
            } else if (this.f64552e) {
                C20837e Q = C20831d.this.m3859Q();
                C20840f c = Q.m3730c(str);
                if (c == null) {
                    C20840f a = Q.m3753a(Holder.Source.JAVAX_API);
                    a.m3921d(str);
                    a.m3931a((Class) cls);
                    Q.m3746a(a);
                    return C20831d.this.m3842a(a);
                } else if (c.m3919f() != null || c.m3918g() != null) {
                    return null;
                } else {
                    c.m3931a((Class) cls);
                    return c.m3711C();
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: b */
        public ServletRegistration.Dynamic mo3822b(String str, String str2) {
            if (!C20831d.this.isStarting()) {
                throw new IllegalStateException();
            } else if (this.f64552e) {
                C20837e Q = C20831d.this.m3859Q();
                C20840f c = Q.m3730c(str);
                if (c == null) {
                    C20840f a = Q.m3753a(Holder.Source.JAVAX_API);
                    a.m3921d(str);
                    a.m3924b(str2);
                    Q.m3746a(a);
                    return C20831d.this.m3842a(a);
                } else if (c.m3919f() != null || c.m3918g() != null) {
                    return null;
                } else {
                    c.m3924b(str2);
                    return c.m3711C();
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: a */
        public ServletRegistration.Dynamic mo3829a(String str, Servlet servlet) {
            if (!C20831d.this.isStarting()) {
                throw new IllegalStateException();
            } else if (this.f64552e) {
                C20837e Q = C20831d.this.m3859Q();
                C20840f c = Q.m3730c(str);
                if (c == null) {
                    C20840f a = Q.m3753a(Holder.Source.JAVAX_API);
                    a.m3921d(str);
                    a.m3702a(servlet);
                    Q.m3746a(a);
                    return C20831d.this.m3842a(a);
                } else if (c.m3919f() != null || c.m3918g() != null) {
                    return null;
                } else {
                    c.m3702a(servlet);
                    return c.m3711C();
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: a */
        public boolean mo3831a(String str, String str2) {
            if (!C20831d.this.isStarting()) {
                throw new IllegalStateException();
            } else if (this.f64552e) {
                return super.mo3831a(str, str2);
            } else {
                throw new UnsupportedOperationException();
            }
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: b */
        public <T extends Filter> T mo3824b(Class<T> cls) throws ServletException {
            try {
                T newInstance = cls.newInstance();
                for (int size = C20831d.this.f64882h.size() - 1; size >= 0; size--) {
                    newInstance = (T) C20831d.this.f64882h.get(size).m3807a((AbstractC20833b) newInstance);
                }
                return newInstance;
            } catch (IllegalAccessException e) {
                throw new ServletException(e);
            } catch (InstantiationException e2) {
                throw new ServletException(e2);
            }
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: a */
        public <T extends Servlet> T mo3833a(Class<T> cls) throws ServletException {
            try {
                T newInstance = cls.newInstance();
                for (int size = C20831d.this.f64882h.size() - 1; size >= 0; size--) {
                    newInstance = (T) C20831d.this.f64882h.get(size).m3806a((AbstractC20833b) newInstance);
                }
                return newInstance;
            } catch (IllegalAccessException e) {
                throw new ServletException(e);
            } catch (InstantiationException e2) {
                throw new ServletException(e2);
            }
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: o */
        public Set<SessionTrackingMode> mo3813o() {
            if (C20831d.this.f64884l != null) {
                return C20831d.this.f64884l.m4701a().mo4850j();
            }
            return null;
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: p */
        public Set<SessionTrackingMode> mo3811p() {
            if (C20831d.this.f64884l != null) {
                return C20831d.this.f64884l.m4701a().mo4849k();
            }
            return null;
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: o */
        public FilterRegistration mo3812o(String str) {
            if (this.f64552e) {
                C20824b d = C20831d.this.m3859Q().m3727d(str);
                if (d == null) {
                    return null;
                }
                return d.m3890c();
            }
            throw new UnsupportedOperationException();
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: m */
        public Map<String, ? extends FilterRegistration> mo3816m() {
            if (this.f64552e) {
                HashMap hashMap = new HashMap();
                C20824b[] d = C20831d.this.m3859Q().m3728d();
                if (d != null) {
                    for (C20824b bVar : d) {
                        hashMap.put(bVar.m3925b(), bVar.m3890c());
                    }
                }
                return hashMap;
            }
            throw new UnsupportedOperationException();
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: n */
        public ServletRegistration mo3814n(String str) {
            if (this.f64552e) {
                C20840f c = C20831d.this.m3859Q().m3730c(str);
                if (c == null) {
                    return null;
                }
                return c.m3711C();
            }
            throw new UnsupportedOperationException();
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: l */
        public Map<String, ? extends ServletRegistration> mo3817l() {
            if (this.f64552e) {
                HashMap hashMap = new HashMap();
                C20840f[] g = C20831d.this.m3859Q().m3724g();
                if (g != null) {
                    for (C20840f fVar : g) {
                        hashMap.put(fVar.m3925b(), fVar.m3711C());
                    }
                }
                return hashMap;
            }
            throw new UnsupportedOperationException();
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: n */
        public SessionCookieConfig mo3815n() {
            if (!this.f64552e) {
                throw new UnsupportedOperationException();
            } else if (C20831d.this.f64884l != null) {
                return C20831d.this.f64884l.m4701a().mo4848l();
            } else {
                return null;
            }
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: a */
        public void mo3827a(Set<SessionTrackingMode> set) {
            if (!C20831d.this.isStarting()) {
                throw new IllegalStateException();
            } else if (!this.f64552e) {
                throw new UnsupportedOperationException();
            } else if (C20831d.this.f64884l != null) {
                C20831d.this.f64884l.m4701a().mo4882a(set);
            }
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: p */
        public void mo3810p(String str) {
            if (!C20831d.this.isStarting()) {
                throw new IllegalStateException();
            } else if (this.f64552e) {
                super.mo3810p(str);
            } else {
                throw new UnsupportedOperationException();
            }
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: a */
        public <T extends EventListener> void mo3828a(T t) {
            if (!C20831d.this.isStarting()) {
                throw new IllegalStateException();
            } else if (this.f64552e) {
                super.mo3828a((C20832a) t);
            } else {
                throw new UnsupportedOperationException();
            }
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: c */
        public void mo3821c(Class<? extends EventListener> cls) {
            if (!C20831d.this.isStarting()) {
                throw new IllegalStateException();
            } else if (this.f64552e) {
                super.mo3821c(cls);
            } else {
                throw new UnsupportedOperationException();
            }
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: d */
        public <T extends EventListener> T mo3819d(Class<T> cls) throws ServletException {
            try {
                T t = (T) super.mo3819d(cls);
                for (int size = C20831d.this.f64882h.size() - 1; size >= 0; size--) {
                    t = (T) C20831d.this.f64882h.get(size).m3808a((AbstractC20833b) t);
                }
                return t;
            } catch (ServletException e) {
                throw e;
            } catch (Exception e2) {
                throw new ServletException(e2);
            }
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: q */
        public JspConfigDescriptor mo3809q() {
            return C20831d.this.f64889q;
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f
        /* renamed from: a */
        public void mo3826a(JspConfigDescriptor jspConfigDescriptor) {
            C20831d.this.f64889q = jspConfigDescriptor;
        }

        @Override // org.eclipse.jetty.server.handler.C20751d.C20757f, javax.servlet.ServletContext
        /* renamed from: a */
        public void mo3825a(String... strArr) {
            if (!C20831d.this.isStarting()) {
                throw new IllegalStateException();
            } else if (this.f64552e) {
                C20831d.this.m3835g(strArr);
            } else {
                throw new UnsupportedOperationException();
            }
        }
    }
}
