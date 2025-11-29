package com.kwai.filedownloader;

import com.kwai.filedownloader.a;
import com.kwai.filedownloader.message.MessageSnapshot;
import com.kwai.filedownloader.message.e;
import java.util.List;

/* loaded from: classes6.dex */
public final class aa implements e.b {
    private static boolean a(List<a.AbstractC0326a> list, MessageSnapshot messageSnapshot) {
        if (list.size() > 1 && messageSnapshot.b() == -3) {
            for (a.AbstractC0326a abstractC0326a : list) {
                if (abstractC0326a.G().c(messageSnapshot)) {
                    return true;
                }
            }
        }
        for (a.AbstractC0326a abstractC0326a2 : list) {
            if (abstractC0326a2.G().b(messageSnapshot)) {
                return true;
            }
        }
        if (-4 == messageSnapshot.b()) {
            for (a.AbstractC0326a abstractC0326a3 : list) {
                if (abstractC0326a3.G().d(messageSnapshot)) {
                    return true;
                }
            }
        }
        if (list.size() == 1) {
            return list.get(0).G().a(messageSnapshot);
        }
        return false;
    }

    @Override // com.kwai.filedownloader.message.e.b
    public final void a(MessageSnapshot messageSnapshot) {
        synchronized (Integer.toString(messageSnapshot.m()).intern()) {
            List<a.AbstractC0326a> b2 = h.a().b(messageSnapshot.m());
            if (b2.size() > 0) {
                a F = b2.get(0).F();
                if (com.kwai.filedownloader.e.d.f3885a) {
                    com.kwai.filedownloader.e.d.c(this, "~~~callback %s old[%s] new[%s] %d", Integer.valueOf(messageSnapshot.m()), Byte.valueOf(F.v()), Byte.valueOf(messageSnapshot.b()), Integer.valueOf(b2.size()));
                }
                if (!a(b2, messageSnapshot)) {
                    StringBuilder sb = new StringBuilder("The event isn't consumed, id:" + messageSnapshot.m() + " status:" + ((int) messageSnapshot.b()) + " task-count:" + b2.size());
                    for (a.AbstractC0326a abstractC0326a : b2) {
                        sb.append(" | ");
                        sb.append((int) abstractC0326a.F().v());
                    }
                    com.kwai.filedownloader.e.d.b(this, sb.toString(), new Object[0]);
                }
            } else {
                com.kwai.filedownloader.e.d.b(this, "Receive the event %d, but there isn't any running task in the upper layer", Byte.valueOf(messageSnapshot.b()));
            }
        }
    }
}
