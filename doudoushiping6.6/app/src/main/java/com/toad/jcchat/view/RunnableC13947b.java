package com.toad.jcchat.view;

import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.p041db.MessageDb;
import co.tinode.tinodesdk.p041db.StoredMessage;

/* renamed from: com.toad.jcchat.view.b */
/* loaded from: classes5.dex */
class RunnableC13947b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ long f48304a;

    /* renamed from: b */
    final /* synthetic */ MessageActivity f48305b;

    RunnableC13947b(MessageActivity messageActivity, long j) {
        this.f48305b = messageActivity;
        this.f48304a = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        Topic d = this.f48305b.f48031f.mo25984d();
        if (d != null) {
            StoredMessage loadMessageById = MessageDb.loadMessageById(d, this.f48304a);
            this.f48305b.m25675a(d, loadMessageById);
            this.f48305b.m25670b(d, loadMessageById);
            this.f48305b.m25669b(loadMessageById);
            d.cleanSendingkey();
        }
    }
}
