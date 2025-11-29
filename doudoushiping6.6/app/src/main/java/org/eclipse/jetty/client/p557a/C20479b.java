package org.eclipse.jetty.client.p557a;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import org.eclipse.jetty.client.C20504k;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.C20599j;
import org.eclipse.jetty.util.C20919e;
import org.eclipse.jetty.util.C20975u;

/* renamed from: org.eclipse.jetty.client.a.b */
/* loaded from: classes.dex */
public class C20479b implements AbstractC20478a {

    /* renamed from: a */
    private AbstractC20592e f63061a;

    public C20479b(AbstractC20483f fVar) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("Basic ");
        sb.append(C20919e.m3370a(fVar.m5983b() + C16737c.f52579I + fVar.m5982c(), C20975u.f65395d));
        this.f63061a = new C20599j(sb.toString());
    }

    @Override // org.eclipse.jetty.client.p557a.AbstractC20478a
    /* renamed from: a */
    public void mo5985a(C20504k kVar) throws IOException {
        kVar.setRequestHeader(C20552k.f63550bS, this.f63061a);
    }
}
