package org.eclipse.jetty.client;

import java.io.IOException;
import org.eclipse.jetty.p561io.AbstractC20591d;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.p561io.Buffers;
import org.eclipse.jetty.p561io.p562a.AbstractC20563a;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.client.c */
/* loaded from: classes.dex */
public class C20492c extends AbstractC20473a implements AbstractC20563a {

    /* renamed from: k */
    private static final AbstractC20904e f63091k = C20902d.m3444a(C20492c.class);

    /* renamed from: l */
    private boolean f63092l;

    /* renamed from: m */
    private AbstractC20592e f63093m;

    /* renamed from: n */
    private final AbstractC20591d f63094n;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20492c(Buffers buffers, Buffers buffers2, AbstractC20604n nVar) {
        super(buffers, buffers2, nVar);
        this.f63094n = (AbstractC20591d) nVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.client.AbstractC20473a
    /* renamed from: h */
    public void mo5964h() throws IOException {
        this.f63092l = false;
        super.mo5964h();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:16:0x0065
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @Override // org.eclipse.jetty.client.AbstractC20473a, org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: c */
    public org.eclipse.jetty.p561io.AbstractC20603m mo4533c() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 976
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.client.C20492c.mo4533c():org.eclipse.jetty.io.m");
    }

    @Override // org.eclipse.jetty.p561io.p562a.AbstractC20563a
    /* renamed from: o */
    public void mo4524o() throws IOException {
        if (this.f63046b.mo5754l()) {
            this.f63967j.mo4646c();
        }
    }

    @Override // org.eclipse.jetty.client.AbstractC20473a
    /* renamed from: a */
    public boolean mo5966a(C20504k kVar) throws IOException {
        boolean a = super.mo5966a(kVar);
        if (a) {
            this.f63094n.mo5468e();
        }
        return a;
    }
}
