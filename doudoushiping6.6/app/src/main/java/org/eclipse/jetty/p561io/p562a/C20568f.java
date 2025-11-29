package org.eclipse.jetty.p561io.p562a;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.List;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20605o;
import org.eclipse.jetty.p561io.p562a.AbstractC20573i;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.io.a.f */
/* loaded from: classes.dex */
public class C20568f extends C20570h {

    /* renamed from: h */
    private static final AbstractC20904e f63858h = C20902d.m3444a(C20568f.class);

    /* renamed from: i */
    private final List<AbstractC20605o> f63859i;

    public C20568f(SocketChannel socketChannel, AbstractC20573i.C20577c cVar, SelectionKey selectionKey, int i, List<AbstractC20605o> list) throws IOException {
        super(socketChannel, cVar, selectionKey, i);
        this.f63859i = list;
    }

    @Override // org.eclipse.jetty.p561io.p562a.C20570h, org.eclipse.jetty.p561io.p562a.C20564b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: a */
    public int mo4648a(AbstractC20592e eVar) throws IOException {
        int a = super.mo4648a(eVar);
        m5581a(eVar, a);
        return a;
    }

    @Override // org.eclipse.jetty.p561io.p562a.C20570h, org.eclipse.jetty.p561io.p562a.C20564b, org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: b */
    public int mo4953b(AbstractC20592e eVar) throws IOException {
        int j = eVar.mo5444j();
        int b = super.mo4953b(eVar);
        m5580a(eVar, j, b);
        return b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.p561io.p562a.C20564b
    /* renamed from: a */
    public int mo5579a(AbstractC20592e eVar, ByteBuffer byteBuffer, AbstractC20592e eVar2, ByteBuffer byteBuffer2) throws IOException {
        int j = eVar.mo5444j();
        int o = eVar.mo5441o();
        int j2 = eVar2.mo5444j();
        int a = super.mo5579a(eVar, byteBuffer, eVar2, byteBuffer2);
        m5580a(eVar, j, a > o ? o : a);
        m5580a(eVar2, j2, a > o ? a - o : 0);
        return a;
    }

    /* renamed from: A */
    public void m5583A() {
        List<AbstractC20605o> list = this.f63859i;
        if (!(list == null || list.isEmpty())) {
            for (AbstractC20605o oVar : this.f63859i) {
                try {
                    oVar.mo5377a(this.f63845c);
                } catch (Exception e) {
                    f63858h.mo3407a(e);
                }
            }
        }
    }

    /* renamed from: a */
    public void m5581a(AbstractC20592e eVar, int i) {
        List<AbstractC20605o> list = this.f63859i;
        if (!(list == null || list.isEmpty() || i <= 0)) {
            for (AbstractC20605o oVar : this.f63859i) {
                try {
                    oVar.mo5376a(this.f63845c, eVar.mo5451d());
                } catch (Exception e) {
                    f63858h.mo3407a(e);
                }
            }
        }
    }

    /* renamed from: a */
    public void m5580a(AbstractC20592e eVar, int i, int i2) {
        List<AbstractC20605o> list = this.f63859i;
        if (!(list == null || list.isEmpty() || i2 <= 0)) {
            for (AbstractC20605o oVar : this.f63859i) {
                try {
                    AbstractC20592e d = eVar.mo5451d();
                    d.mo5450d(i);
                    d.mo5447f(i + i2);
                    oVar.mo5374b(this.f63845c, d);
                } catch (Exception e) {
                    f63858h.mo3407a(e);
                }
            }
        }
    }

    /* renamed from: B */
    public void m5582B() {
        List<AbstractC20605o> list = this.f63859i;
        if (!(list == null || list.isEmpty())) {
            for (AbstractC20605o oVar : this.f63859i) {
                try {
                    oVar.mo5375b(this.f63845c);
                } catch (Exception e) {
                    f63858h.mo3407a(e);
                }
            }
        }
    }
}
