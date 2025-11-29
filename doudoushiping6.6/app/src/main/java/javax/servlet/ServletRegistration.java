package javax.servlet;

import java.util.Collection;
import java.util.Set;
import javax.servlet.Registration;

/* loaded from: classes.dex */
public interface ServletRegistration extends Registration {

    /* loaded from: classes.dex */
    public interface Dynamic extends Registration.Dynamic, ServletRegistration {
        /* renamed from: a */
        Set<String> mo3672a(ServletSecurityElement servletSecurityElement);

        /* renamed from: a */
        void mo3677a(int i);

        /* renamed from: a */
        void mo3673a(MultipartConfigElement multipartConfigElement);

        /* renamed from: b */
        void mo3668b(String str);
    }

    /* renamed from: a */
    Collection<String> mo3678a();

    /* renamed from: a */
    Set<String> mo3670a(String... strArr);

    /* renamed from: b */
    String mo3669b();
}
