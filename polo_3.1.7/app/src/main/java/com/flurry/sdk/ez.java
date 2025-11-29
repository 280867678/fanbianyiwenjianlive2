package com.flurry.sdk;

import com.flurry.sdk.be;
import com.flurry.sdk.ex;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;

/* loaded from: classes.dex */
public final class ez extends f implements jr {

    /* renamed from: a  reason: collision with root package name */
    public PriorityQueue<String> f1995a;

    public ez() {
        super("FrameLogTestHandler", ex.a(ex.a.CORE));
        this.f1995a = null;
        this.f1995a = new PriorityQueue<>(4, new fh());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        cy.b("FrameLogTestHandler", " Starting processNextFile " + this.f1995a.size());
        if (this.f1995a.peek() == null) {
            cy.b("FrameLogTestHandler", "No file present to process.");
            return;
        }
        String poll = this.f1995a.poll();
        if (ff.b(poll)) {
            File file = new File(poll);
            File a2 = dy.a();
            boolean a3 = jt.a(file, new File(a2.toString() + File.separator + "fCompletedInApp", String.format(Locale.US, "completedInApp-%d", Long.valueOf(System.currentTimeMillis()))));
            if (a3) {
                a3 = file.delete();
            }
            a(poll, a3);
        }
    }

    @Override // com.flurry.sdk.jr
    public final void a() {
    }

    @Override // com.flurry.sdk.jr
    public final void a(final List<String> list) {
        if (list.size() == 0) {
            cy.b("FrameLogTestHandler", "File List is null or empty");
            return;
        }
        cy.b("FrameLogTestHandler", "Number of files being added:" + list.toString());
        runAsync(new eb() { // from class: com.flurry.sdk.ez.1
            @Override // com.flurry.sdk.eb
            public final void a() throws Exception {
                ez.this.f1995a.addAll(list);
                ez.this.c();
            }
        });
    }

    @Override // com.flurry.sdk.jr
    public final be.c b() {
        be.c cVar = new be.c();
        cVar.f1624a = this.f1995a.size();
        return cVar;
    }

    private synchronized void a(String str, boolean z) {
        cy.b("FrameLogTestHandler", "File move to test folder for file: " + str + " fileMoved:" + z);
        boolean a2 = ff.a(str);
        cy.a(2, "FrameLogTestHandler", "Deleting file " + str + " deleted " + a2);
        c();
    }
}
