package javax.servlet;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import javax.servlet.annotation.HttpMethodConstraint;
import javax.servlet.annotation.ServletSecurity;

/* loaded from: classes.dex */
public class ServletSecurityElement extends HttpConstraintElement {

    /* renamed from: a */
    private Collection<String> f59348a;

    /* renamed from: b */
    private Collection<HttpMethodConstraintElement> f59349b;

    public ServletSecurityElement() {
        this.f59349b = new HashSet();
        this.f59348a = Collections.emptySet();
    }

    public ServletSecurityElement(HttpConstraintElement httpConstraintElement) {
        super(httpConstraintElement.m14986a(), httpConstraintElement.m14985b(), httpConstraintElement.m14984c());
        this.f59349b = new HashSet();
        this.f59348a = Collections.emptySet();
    }

    public ServletSecurityElement(Collection<HttpMethodConstraintElement> collection) {
        this.f59349b = collection == null ? new HashSet<>() : collection;
        this.f59348a = m14949a(this.f59349b);
    }

    public ServletSecurityElement(HttpConstraintElement httpConstraintElement, Collection<HttpMethodConstraintElement> collection) {
        super(httpConstraintElement.m14986a(), httpConstraintElement.m14985b(), httpConstraintElement.m14984c());
        this.f59349b = collection == null ? new HashSet<>() : collection;
        this.f59348a = m14949a(this.f59349b);
    }

    public ServletSecurityElement(ServletSecurity servletSecurity) {
        super(servletSecurity.m14934a().m14945a(), servletSecurity.m14934a().m14944b(), servletSecurity.m14934a().m14943c());
        HttpMethodConstraint[] b;
        this.f59349b = new HashSet();
        for (HttpMethodConstraint httpMethodConstraint : servletSecurity.m14933b()) {
            this.f59349b.add(new HttpMethodConstraintElement(httpMethodConstraint.m14942a(), new HttpConstraintElement(httpMethodConstraint.m14941b(), httpMethodConstraint.m14940c(), httpMethodConstraint.m14939d())));
        }
        this.f59348a = m14949a(this.f59349b);
    }

    /* renamed from: d */
    public Collection<HttpMethodConstraintElement> m14948d() {
        return Collections.unmodifiableCollection(this.f59349b);
    }

    /* renamed from: e */
    public Collection<String> m14947e() {
        return Collections.unmodifiableCollection(this.f59348a);
    }

    /* renamed from: a */
    private Collection<String> m14949a(Collection<HttpMethodConstraintElement> collection) {
        HashSet hashSet = new HashSet();
        for (HttpMethodConstraintElement httpMethodConstraintElement : collection) {
            String d = httpMethodConstraintElement.m14983d();
            if (!hashSet.add(d)) {
                throw new IllegalArgumentException("Duplicate HTTP method name: " + d);
            }
        }
        return hashSet;
    }
}
