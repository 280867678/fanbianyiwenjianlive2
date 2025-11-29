package com.google.firebase.platforminfo;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.Dependency;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes2.dex */
public class DefaultUserAgentPublisher implements UserAgentPublisher {

    /* renamed from: a */
    public final String f27615a;

    /* renamed from: b */
    public final GlobalLibraryVersionRegistrar f27616b;

    public DefaultUserAgentPublisher(Set<LibraryVersion> set, GlobalLibraryVersionRegistrar globalLibraryVersionRegistrar) {
        this.f27615a = m15470a(set);
        this.f27616b = globalLibraryVersionRegistrar;
    }

    /* renamed from: a */
    public static String m15470a(Set<LibraryVersion> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<LibraryVersion> it = set.iterator();
        while (it.hasNext()) {
            LibraryVersion next = it.next();
            sb.append(next.mo15464a());
            sb.append('/');
            sb.append(next.mo15462b());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // com.google.firebase.platforminfo.UserAgentPublisher
    public String getUserAgent() {
        if (this.f27616b.m15466b().isEmpty()) {
            return this.f27615a;
        }
        return this.f27615a + ' ' + m15470a(this.f27616b.m15466b());
    }

    /* renamed from: a */
    public static Component<UserAgentPublisher> m15472a() {
        return Component.m16630a(UserAgentPublisher.class).m16610a(Dependency.m16575c(LibraryVersion.class)).m16611a(DefaultUserAgentPublisher$$Lambda$1.m15469a()).m16614a();
    }

    /* renamed from: a */
    public static /* synthetic */ UserAgentPublisher m15471a(ComponentContainer componentContainer) {
        return new DefaultUserAgentPublisher(componentContainer.mo16562c(LibraryVersion.class), GlobalLibraryVersionRegistrar.m15467a());
    }
}
