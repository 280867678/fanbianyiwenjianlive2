package org.eclipse.jetty.util.p573b;

import com.tomatolive.library.utils.ConstantUtils;
import java.io.FileWriter;
import org.eclipse.jetty.util.p573b.AbstractC20896h;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.util.b.g */
/* loaded from: classes.dex */
public class C20895g implements AbstractC20896h.AbstractC20897a {

    /* renamed from: a */
    AbstractC20904e f65071a = C20902d.m3444a(C20895g.class);

    /* renamed from: b */
    private final String f65072b;

    public C20895g(String str) {
        this.f65072b = str;
    }

    /* renamed from: a */
    private void m3454a(String str, AbstractC20896h hVar) {
        try {
            FileWriter fileWriter = new FileWriter(this.f65072b, true);
            fileWriter.append((CharSequence) str).append((CharSequence) ConstantUtils.PLACEHOLDER_STR_ONE).append((CharSequence) hVar.toString()).append((CharSequence) "\n");
            fileWriter.close();
        } catch (Exception e) {
            this.f65071a.mo3407a(e);
        }
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20896h.AbstractC20897a
    /* renamed from: b */
    public void mo3451b(AbstractC20896h hVar) {
        m3454a(AbstractC20884a.STARTING, hVar);
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20896h.AbstractC20897a
    /* renamed from: a */
    public void mo3453a(AbstractC20896h hVar) {
        m3454a(AbstractC20884a.STARTED, hVar);
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20896h.AbstractC20897a
    /* renamed from: a */
    public void mo3452a(AbstractC20896h hVar, Throwable th) {
        m3454a(AbstractC20884a.FAILED, hVar);
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20896h.AbstractC20897a
    /* renamed from: d */
    public void mo3449d(AbstractC20896h hVar) {
        m3454a(AbstractC20884a.STOPPING, hVar);
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20896h.AbstractC20897a
    /* renamed from: c */
    public void mo3450c(AbstractC20896h hVar) {
        m3454a(AbstractC20884a.STOPPED, hVar);
    }
}
