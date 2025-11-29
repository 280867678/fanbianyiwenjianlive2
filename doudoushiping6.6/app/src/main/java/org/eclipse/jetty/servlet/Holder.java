package org.eclipse.jetty.servlet;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.servlet.Registration;
import javax.servlet.ServletContext;
import javax.servlet.UnavailableException;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.util.C20958m;
import org.eclipse.jetty.util.p573b.AbstractC20884a;
import org.eclipse.jetty.util.p573b.AbstractC20893e;
import org.eclipse.jetty.util.p573b.C20886b;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* loaded from: classes.dex */
public class Holder<T> extends AbstractC20884a implements AbstractC20893e {

    /* renamed from: j */
    private static final AbstractC20904e f64828j = C20902d.m3444a(Holder.class);

    /* renamed from: a */
    protected transient Class<? extends T> f64829a;

    /* renamed from: b */
    protected final Map<String, String> f64830b = new HashMap(3);

    /* renamed from: c */
    protected String f64831c;

    /* renamed from: d */
    protected String f64832d;

    /* renamed from: e */
    protected boolean f64833e;

    /* renamed from: f */
    protected boolean f64834f;

    /* renamed from: g */
    protected String f64835g;

    /* renamed from: h */
    protected C20837e f64836h;

    /* renamed from: i */
    private final Source f64837i;

    /* loaded from: classes.dex */
    public enum Source {
        EMBEDDED,
        JAVAX_API,
        DESCRIPTOR,
        ANNOTATION
    }

    /* renamed from: a */
    public void mo3704a(Object obj) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Holder(Source source) {
        this.f64837i = source;
        int i = C208151.f64838a[this.f64837i.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            this.f64834f = false;
        } else {
            this.f64834f = true;
        }
    }

    /* renamed from: org.eclipse.jetty.servlet.Holder$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C208151 {

        /* renamed from: a */
        static final /* synthetic */ int[] f64838a = new int[Source.values().length];

        static {
            try {
                f64838a[Source.JAVAX_API.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f64838a[Source.DESCRIPTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f64838a[Source.ANNOTATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: d */
    public Source m3922d() {
        return this.f64837i;
    }

    /* renamed from: e */
    public boolean m3920e() {
        return this.f64833e;
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        String str;
        if (this.f64829a == null && ((str = this.f64831c) == null || str.equals(""))) {
            throw new UnavailableException("No class for Servlet or Filter for " + this.f64835g);
        } else if (this.f64829a == null) {
            try {
                this.f64829a = C20958m.m3064a(Holder.class, this.f64831c);
                if (f64828j.mo3403b()) {
                    f64828j.mo3394c("Holding {}", this.f64829a);
                }
            } catch (Exception e) {
                f64828j.mo3407a(e);
                throw new UnavailableException(e.getMessage());
            }
        }
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        if (!this.f64833e) {
            this.f64829a = null;
        }
    }

    /* renamed from: f */
    public String m3919f() {
        return this.f64831c;
    }

    /* renamed from: g */
    public Class<? extends T> m3918g() {
        return this.f64829a;
    }

    /* renamed from: h */
    public String m3917h() {
        return this.f64832d;
    }

    /* renamed from: a */
    public String m3930a(String str) {
        Map<String, String> map = this.f64830b;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* renamed from: i */
    public Enumeration m3916i() {
        Map<String, String> map = this.f64830b;
        if (map == null) {
            return Collections.enumeration(Collections.EMPTY_LIST);
        }
        return Collections.enumeration(map.keySet());
    }

    /* renamed from: j */
    public Map<String, String> m3915j() {
        return this.f64830b;
    }

    /* renamed from: b */
    public String m3925b() {
        return this.f64835g;
    }

    /* renamed from: k */
    public C20837e m3914k() {
        return this.f64836h;
    }

    /* renamed from: b */
    public void m3924b(String str) {
        this.f64831c = str;
        this.f64829a = null;
    }

    /* renamed from: a */
    public void m3931a(Class<? extends T> cls) {
        this.f64829a = cls;
        if (cls != null) {
            this.f64831c = cls.getName();
            if (this.f64835g == null) {
                this.f64835g = cls.getName() + C16737c.f52603s + hashCode();
            }
        }
    }

    /* renamed from: c */
    public void m3923c(String str) {
        this.f64832d = str;
    }

    /* renamed from: a */
    public void m3929a(String str, String str2) {
        this.f64830b.put(str, str2);
    }

    /* renamed from: a */
    public void m3928a(Map<String, String> map) {
        this.f64830b.clear();
        this.f64830b.putAll(map);
    }

    /* renamed from: d */
    public void m3921d(String str) {
        this.f64835g = str;
    }

    /* renamed from: a */
    public void m3927a(C20837e eVar) {
        this.f64836h = eVar;
    }

    /* renamed from: a */
    public void m3926a(boolean z) {
        this.f64834f = z;
    }

    /* renamed from: l */
    public boolean m3913l() {
        return this.f64834f;
    }

    public String toString() {
        return this.f64835g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n */
    public void m3912n() {
        C20751d.C20757f fVar;
        C20837e eVar = this.f64836h;
        if (eVar != null && (fVar = (C20751d.C20757f) eVar.m3726e()) != null && fVar.m4416s().isStarted()) {
            throw new IllegalStateException("Started");
        }
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: a */
    public void mo3151a(Appendable appendable, String str) throws IOException {
        appendable.append(this.f64835g).append("==").append(this.f64831c).append(" - ").append(AbstractC20884a.getState(this)).append("\n");
        C20886b.m3493a(appendable, str, this.f64830b.entrySet());
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: m */
    public String mo3150m() {
        return C20886b.m3490a((AbstractC20893e) this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: org.eclipse.jetty.servlet.Holder$a */
    /* loaded from: classes.dex */
    public class C20816a {
        /* JADX INFO: Access modifiers changed from: protected */
        public C20816a() {
        }

        public ServletContext getServletContext() {
            return Holder.this.f64836h.m3726e();
        }

        public String getInitParameter(String str) {
            return Holder.this.m3930a(str);
        }

        public Enumeration getInitParameterNames() {
            return Holder.this.m3916i();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: org.eclipse.jetty.servlet.Holder$b */
    /* loaded from: classes.dex */
    public class C20817b implements Registration.Dynamic {
        /* JADX INFO: Access modifiers changed from: protected */
        public C20817b() {
        }

        @Override // javax.servlet.Registration.Dynamic
        /* renamed from: a */
        public void mo3671a(boolean z) {
            Holder.this.m3912n();
            Holder.this.m3926a(z);
        }

        /* renamed from: c */
        public void mo3666c(String str) {
            if (Holder.f64828j.mo3403b()) {
                AbstractC20904e eVar = Holder.f64828j;
                eVar.mo3394c(this + " is " + str, new Object[0]);
            }
        }

        @Override // javax.servlet.Registration
        /* renamed from: d */
        public String mo3665d() {
            return Holder.this.m3919f();
        }

        @Override // javax.servlet.Registration
        /* renamed from: a */
        public String mo3676a(String str) {
            return Holder.this.m3930a(str);
        }

        @Override // javax.servlet.Registration
        /* renamed from: e */
        public Map<String, String> mo3664e() {
            return Holder.this.m3915j();
        }

        @Override // javax.servlet.Registration
        /* renamed from: c */
        public String mo3667c() {
            return Holder.this.m3925b();
        }

        @Override // javax.servlet.Registration
        /* renamed from: a */
        public boolean mo3675a(String str, String str2) {
            Holder.this.m3912n();
            if (str == null) {
                throw new IllegalArgumentException("init parameter name required");
            } else if (str2 == null) {
                throw new IllegalArgumentException("non-null value required for init parameter " + str);
            } else if (Holder.this.m3930a(str) != null) {
                return false;
            } else {
                Holder.this.m3929a(str, str2);
                return true;
            }
        }

        @Override // javax.servlet.Registration
        /* renamed from: a */
        public Set<String> mo3674a(Map<String, String> map) {
            Holder.this.m3912n();
            HashSet hashSet = null;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() == null) {
                    throw new IllegalArgumentException("init parameter name required");
                } else if (entry.getValue() == null) {
                    throw new IllegalArgumentException("non-null value required for init parameter " + entry.getKey());
                } else if (Holder.this.m3930a(entry.getKey()) != null) {
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(entry.getKey());
                }
            }
            if (hashSet != null) {
                return hashSet;
            }
            Holder.this.m3915j().putAll(map);
            return Collections.emptySet();
        }
    }
}
