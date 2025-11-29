package org.seamless.xhtml;

import com.tomatolive.library.utils.ConstantUtils;
import java.net.URI;

/* renamed from: org.seamless.xhtml.d */
/* loaded from: classes.dex */
public class C21498d {

    /* renamed from: a */
    private URI f66649a;

    public C21498d(URI uri) {
        this.f66649a = uri;
    }

    /* renamed from: a */
    public URI m1182a() {
        return this.f66649a;
    }

    /* renamed from: a */
    public static C21498d m1181a(String str) {
        if (str == null) {
            return null;
        }
        return new C21498d(URI.create(str.replaceAll(ConstantUtils.PLACEHOLDER_STR_ONE, "%20")));
    }

    public String toString() {
        return m1182a().toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f66649a.equals(((C21498d) obj).f66649a);
    }

    public int hashCode() {
        return this.f66649a.hashCode();
    }
}
