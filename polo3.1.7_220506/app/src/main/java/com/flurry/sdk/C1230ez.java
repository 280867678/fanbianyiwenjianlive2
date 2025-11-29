package com.flurry.sdk;

import com.flurry.sdk.C1050be;
import com.flurry.sdk.C1222ex;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;

/* renamed from: com.flurry.sdk.ez */
/* loaded from: classes.dex */
public final class C1230ez extends C1232f implements AbstractC1398jr {

    /* renamed from: a */
    public PriorityQueue<String> f2797a;

    public C1230ez() {
        super("FrameLogTestHandler", C1222ex.m19477a(C1222ex.EnumC1224a.CORE));
        this.f2797a = null;
        this.f2797a = new PriorityQueue<>(4, new C1245fh());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m19465c() {
        C1150cy.m19601b("FrameLogTestHandler", " Starting processNextFile " + this.f2797a.size());
        if (this.f2797a.peek() == null) {
            C1150cy.m19601b("FrameLogTestHandler", "No file present to process.");
            return;
        }
        String poll = this.f2797a.poll();
        if (C1242ff.m19445b(poll)) {
            File file = new File(poll);
            File a = C1198dy.m19520a();
            boolean a2 = C1400jt.m19313a(file, new File(a.toString() + File.separator + "fCompletedInApp", String.format(Locale.US, "completedInApp-%d", Long.valueOf(System.currentTimeMillis()))));
            if (a2) {
                a2 = file.delete();
            }
            m19467a(poll, a2);
        }
    }

    @Override // com.flurry.sdk.AbstractC1398jr
    /* renamed from: a */
    public final void mo19318a() {
    }

    @Override // com.flurry.sdk.AbstractC1398jr
    /* renamed from: a */
    public final void mo19317a(final List<String> list) {
        if (list.size() == 0) {
            C1150cy.m19601b("FrameLogTestHandler", "File List is null or empty");
            return;
        }
        C1150cy.m19601b("FrameLogTestHandler", "Number of files being added:" + list.toString());
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.ez.1
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() throws Exception {
                C1230ez.this.f2797a.addAll(list);
                C1230ez.this.m19465c();
            }
        });
    }

    @Override // com.flurry.sdk.AbstractC1398jr
    /* renamed from: b */
    public final C1050be.C1053c mo19316b() {
        C1050be.C1053c cVar = new C1050be.C1053c();
        cVar.f2396a = this.f2797a.size();
        return cVar;
    }

    /* renamed from: a */
    private synchronized void m19467a(String str, boolean z) {
        C1150cy.m19601b("FrameLogTestHandler", "File move to test folder for file: " + str + " fileMoved:" + z);
        boolean a = C1242ff.m19447a(str);
        C1150cy.m19609a(2, "FrameLogTestHandler", "Deleting file " + str + " deleted " + a);
        m19465c();
    }
}
