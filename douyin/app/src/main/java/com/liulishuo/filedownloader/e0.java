package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.a;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.c;
import com.liulishuo.filedownloader.n0.e;
import java.util.List;

/* compiled from: MessageSnapshotGate.java */
/* loaded from: classes2.dex */
public class e0 implements c.b {
    private boolean a(List<a.b> list, MessageSnapshot messageSnapshot) {
        boolean b2;
        if (list.size() > 1 && messageSnapshot.U() == -3) {
            for (a.b bVar : list) {
                synchronized (bVar.M()) {
                    if (bVar.v().c(messageSnapshot)) {
                        e.a(this, "updateMoreLikelyCompleted", new Object[0]);
                        return true;
                    }
                }
            }
        }
        for (a.b bVar2 : list) {
            synchronized (bVar2.M()) {
                if (bVar2.v().d(messageSnapshot)) {
                    e.a(this, "updateKeepFlow", new Object[0]);
                    return true;
                }
            }
        }
        if (-4 == messageSnapshot.U()) {
            for (a.b bVar3 : list) {
                synchronized (bVar3.M()) {
                    if (bVar3.v().a(messageSnapshot)) {
                        e.a(this, "updateSampleFilePathTaskRunning", new Object[0]);
                        return true;
                    }
                }
            }
        }
        if (list.size() != 1) {
            return false;
        }
        a.b bVar4 = list.get(0);
        synchronized (bVar4.M()) {
            e.a(this, "updateKeepAhead", new Object[0]);
            b2 = bVar4.v().b(messageSnapshot);
        }
        return b2;
    }

    @Override // com.liulishuo.filedownloader.message.c.b
    public void a(MessageSnapshot messageSnapshot) {
        synchronized (Integer.toString(messageSnapshot.a()).intern()) {
            List<a.b> d2 = k.d().d(messageSnapshot.a());
            if (d2.size() > 0) {
                a T = d2.get(0).T();
                if (e.f7971a) {
                    e.a(this, "~~~callback %s old[%s] new[%s] %d", Integer.valueOf(messageSnapshot.a()), Byte.valueOf(T.U()), Byte.valueOf(messageSnapshot.U()), Integer.valueOf(d2.size()));
                }
                if (!a(d2, messageSnapshot)) {
                    StringBuilder sb = new StringBuilder("The event isn't consumed, id:" + messageSnapshot.a() + " status:" + ((int) messageSnapshot.U()) + " task-count:" + d2.size());
                    for (a.b bVar : d2) {
                        sb.append(" | ");
                        sb.append((int) bVar.T().U());
                    }
                    e.c(this, sb.toString(), new Object[0]);
                }
            } else {
                e.c(this, "Receive the event %d, but there isn't any running task in the upper layer", Byte.valueOf(messageSnapshot.U()));
            }
        }
    }
}
