package org.eclipse.jetty.client.p557a;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.eclipse.jetty.client.C20500h;

/* renamed from: org.eclipse.jetty.client.a.d */
/* loaded from: classes.dex */
public class C20481d implements AbstractC20484g {

    /* renamed from: a */
    private Map<String, AbstractC20483f> f63065a;

    /* renamed from: a */
    public void m5986a(AbstractC20483f fVar) {
        if (this.f63065a == null) {
            this.f63065a = new HashMap();
        }
        this.f63065a.put(fVar.m5984a(), fVar);
    }

    @Override // org.eclipse.jetty.client.p557a.AbstractC20484g
    /* renamed from: a */
    public AbstractC20483f mo5979a(String str, C20500h hVar, String str2) throws IOException {
        return this.f63065a.get(str);
    }
}
