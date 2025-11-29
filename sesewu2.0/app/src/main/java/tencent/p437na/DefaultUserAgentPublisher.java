package tencent.p437na;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* renamed from: tencent.na.d */
/* loaded from: classes.dex */
public class DefaultUserAgentPublisher implements UserAgentPublisher {

    /* renamed from: a */
    public final String f14750a;

    /* renamed from: b */
    public final GlobalLibraryVersionRegistrar f14751b;

    public DefaultUserAgentPublisher(Set<LibraryVersion> set, GlobalLibraryVersionRegistrar eVar) {
        this.f14750a = m6790b(set);
        this.f14751b = eVar;
    }

    /* renamed from: b */
    public static String m6790b(Set<LibraryVersion> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<LibraryVersion> it = set.iterator();
        while (it.hasNext()) {
            LibraryVersion next = it.next();
            sb.append(next.mo6789a());
            sb.append('/');
            sb.append(next.mo6788b());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // tencent.p437na.UserAgentPublisher
    /* renamed from: a */
    public String mo6786a() {
        Set unmodifiableSet;
        Set unmodifiableSet2;
        GlobalLibraryVersionRegistrar eVar = this.f14751b;
        synchronized (eVar.f14753a) {
            unmodifiableSet = Collections.unmodifiableSet(eVar.f14753a);
        }
        if (unmodifiableSet.isEmpty()) {
            return this.f14750a;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f14750a);
        sb.append(' ');
        GlobalLibraryVersionRegistrar eVar2 = this.f14751b;
        synchronized (eVar2.f14753a) {
            unmodifiableSet2 = Collections.unmodifiableSet(eVar2.f14753a);
        }
        sb.append(m6790b(unmodifiableSet2));
        return sb.toString();
    }
}
