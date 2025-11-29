package javax.servlet;

import java.util.Collection;
import java.util.EnumSet;
import javax.servlet.Registration;

/* loaded from: classes.dex */
public interface FilterRegistration extends Registration {

    /* loaded from: classes.dex */
    public interface Dynamic extends FilterRegistration, Registration.Dynamic {
    }

    /* renamed from: a */
    Collection<String> mo3886a();

    /* renamed from: a */
    void mo3885a(EnumSet<DispatcherType> enumSet, boolean z, String... strArr);

    /* renamed from: b */
    Collection<String> mo3883b();

    /* renamed from: b */
    void mo3882b(EnumSet<DispatcherType> enumSet, boolean z, String... strArr);
}
