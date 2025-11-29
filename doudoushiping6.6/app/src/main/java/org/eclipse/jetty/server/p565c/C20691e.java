package org.eclipse.jetty.server.p565c;

import java.io.IOException;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.eclipse.jetty.p561io.AbstractC20605o;
import org.eclipse.jetty.p561io.p562a.AbstractC20573i;
import org.eclipse.jetty.p561io.p562a.C20568f;
import org.eclipse.jetty.p561io.p562a.C20570h;

/* renamed from: org.eclipse.jetty.server.c.e */
/* loaded from: classes.dex */
public class C20691e extends C20692f {

    /* renamed from: f */
    private final List<AbstractC20605o> f64303f = new CopyOnWriteArrayList();

    /* renamed from: a */
    public void m4948a(AbstractC20605o oVar) {
        this.f64303f.add(oVar);
    }

    /* renamed from: b */
    public void m4947b(AbstractC20605o oVar) {
        this.f64303f.remove(oVar);
    }

    @Override // org.eclipse.jetty.server.p565c.C20692f
    /* renamed from: a */
    protected C20570h mo4946a(SocketChannel socketChannel, AbstractC20573i.C20577c cVar, SelectionKey selectionKey) throws IOException {
        C20568f fVar = new C20568f(socketChannel, cVar, selectionKey, this.f64188t_, this.f64303f);
        fVar.mo4228a(cVar.m5532b().mo4544a(socketChannel, fVar, selectionKey.attachment()));
        fVar.m5583A();
        return fVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.p565c.C20692f
    /* renamed from: a */
    public void mo4945a(C20570h hVar) {
        super.mo4945a(hVar);
        ((C20568f) hVar).m5582B();
    }
}
