package com.toad.jcchat.view;

import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.p041db.MessageDb;
import co.tinode.tinodesdk.p041db.StoredMessage;
import java.util.Queue;

/* renamed from: com.toad.jcchat.view.a */
/* loaded from: classes5.dex */
class RunnableC13946a implements Runnable {

    /* renamed from: a */
    final /* synthetic */ MessageActivity f48303a;

    RunnableC13946a(MessageActivity messageActivity) {
        this.f48303a = messageActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        Topic d = this.f48303a.f48031f.mo25984d();
        if (d != null) {
            Queue<Long> sendQueueSuccess = this.f48303a.f48031f.mo25984d().getSendQueueSuccess();
            while (true) {
                Long poll = sendQueueSuccess.poll();
                if (poll != null) {
                    StoredMessage loadMessageById = MessageDb.loadMessageById(d, poll.longValue());
                    this.f48303a.m25675a(d, loadMessageById);
                    this.f48303a.m25670b(d, loadMessageById);
                    this.f48303a.m25669b(loadMessageById);
                } else {
                    d.cleanSendingkey();
                    return;
                }
            }
        }
    }
}
