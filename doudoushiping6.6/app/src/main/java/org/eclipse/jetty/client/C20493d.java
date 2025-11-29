package org.eclipse.jetty.client;

import java.io.IOException;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.p561io.Buffers;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.client.d */
/* loaded from: classes.dex */
public class C20493d extends AbstractC20473a {

    /* renamed from: k */
    private static final AbstractC20904e f63095k = C20902d.m3444a(C20493d.class);

    /* renamed from: l */
    private boolean f63096l;

    /* renamed from: m */
    private AbstractC20592e f63097m;

    /* renamed from: n */
    private boolean f63098n = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20493d(Buffers buffers, Buffers buffers2, AbstractC20604n nVar) {
        super(buffers, buffers2, nVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.client.AbstractC20473a
    /* renamed from: h */
    public void mo5964h() throws IOException {
        this.f63096l = false;
        this.f63098n = false;
        super.mo5964h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.client.AbstractC20473a
    /* renamed from: b */
    public void mo5965b(C20504k kVar) {
        synchronized (this) {
            super.mo5965b(kVar);
            this.f63098n = true;
            notifyAll();
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20590c, org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: a */
    public void mo4539a(long j) {
        try {
            f63095k.mo3394c("onIdleExpired {}ms {} {}", Long.valueOf(j), this, this.f63967j);
            this.f63098n = true;
            this.f63967j.mo4644j();
        } catch (IOException e) {
            f63095k.mo3390d(e);
            try {
                this.f63967j.mo4644j();
            } catch (IOException e2) {
                f63095k.mo3390d(e2);
            }
        }
        synchronized (this) {
            notifyAll();
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:113:0x01e4
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @Override // org.eclipse.jetty.client.AbstractC20473a, org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: c */
    public org.eclipse.jetty.p561io.AbstractC20603m mo4533c() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 916
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.client.C20493d.mo4533c():org.eclipse.jetty.io.m");
    }

    @Override // org.eclipse.jetty.client.AbstractC20473a
    /* renamed from: a */
    public boolean mo5966a(C20504k kVar) throws IOException {
        boolean a = super.mo5966a(kVar);
        if (a) {
            synchronized (this) {
                notifyAll();
            }
        }
        return a;
    }
}
