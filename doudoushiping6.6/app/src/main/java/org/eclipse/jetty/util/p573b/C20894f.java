package org.eclipse.jetty.util.p573b;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.eclipse.jetty.util.C20950k;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p576e.AbstractC20925e;

/* renamed from: org.eclipse.jetty.util.b.f */
/* loaded from: classes.dex */
public class C20894f implements AbstractC20892d {

    /* renamed from: b */
    private static final AbstractC20904e f65069b = C20902d.m3444a(C20894f.class);

    /* renamed from: a */
    final List<File> f65070a = new ArrayList();

    public C20894f() {
    }

    public C20894f(String str) throws IOException {
        this.f65070a.add(AbstractC20925e.m3345c(str).mo3323e());
    }

    public C20894f(File file) {
        this.f65070a.add(file);
    }

    /* renamed from: a */
    public void m3459a(String str) throws IOException {
        this.f65070a.add(AbstractC20925e.m3345c(str).mo3323e());
    }

    /* renamed from: a */
    public void m3460a(File file) {
        this.f65070a.add(file);
    }

    /* renamed from: a */
    public void m3458a(Collection<File> collection) {
        this.f65070a.addAll(collection);
    }

    /* renamed from: b */
    public void m3456b(String str) throws IOException {
        this.f65070a.remove(AbstractC20925e.m3345c(str).mo3323e());
    }

    /* renamed from: b */
    public void m3457b(File file) {
        this.f65070a.remove(file);
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20892d, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: q */
    public void mo3455q() {
        for (File file : this.f65070a) {
            if (file.exists()) {
                f65069b.mo3394c("Destroy {}", file);
                C20950k.m3097a(file);
            }
        }
    }
}
