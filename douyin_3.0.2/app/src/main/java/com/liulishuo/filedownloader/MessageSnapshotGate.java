package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.af */
/* loaded from: classes2.dex */
public class MessageSnapshotGate implements MessageSnapshotFlow.AbstractC4451b {
    /* renamed from: a */
    private boolean m11735a(List<BaseDownloadTask.AbstractC4378b> list, MessageSnapshot messageSnapshot) {
        boolean a;
        if (list.size() > 1 && messageSnapshot.mo11222b() == -3) {
            for (BaseDownloadTask.AbstractC4378b bVar : list) {
                synchronized (bVar.mo11515Z()) {
                    if (bVar.mo11524Q().mo11450c(messageSnapshot)) {
                        FileDownloadLog.m11335c(this, "updateMoreLikelyCompleted", new Object[0]);
                        return true;
                    }
                }
            }
        }
        for (BaseDownloadTask.AbstractC4378b bVar2 : list) {
            synchronized (bVar2.mo11515Z()) {
                if (bVar2.mo11524Q().mo11452b(messageSnapshot)) {
                    FileDownloadLog.m11335c(this, "updateKeepFlow", new Object[0]);
                    return true;
                }
            }
        }
        if (-4 == messageSnapshot.mo11222b()) {
            for (BaseDownloadTask.AbstractC4378b bVar3 : list) {
                synchronized (bVar3.mo11515Z()) {
                    if (bVar3.mo11524Q().mo11448d(messageSnapshot)) {
                        FileDownloadLog.m11335c(this, "updateSampleFilePathTaskRunning", new Object[0]);
                        return true;
                    }
                }
            }
        }
        if (list.size() != 1) {
            return false;
        }
        BaseDownloadTask.AbstractC4378b bVar4 = list.get(0);
        synchronized (bVar4.mo11515Z()) {
            FileDownloadLog.m11335c(this, "updateKeepAhead", new Object[0]);
            a = bVar4.mo11524Q().mo11454a(messageSnapshot);
        }
        return a;
    }

    @Override // com.liulishuo.filedownloader.message.MessageSnapshotFlow.AbstractC4451b
    /* renamed from: a */
    public void mo11066a(MessageSnapshot messageSnapshot) {
        synchronized (Integer.toString(messageSnapshot.mo11221c()).intern()) {
            List<BaseDownloadTask.AbstractC4378b> c = FileDownloadList.m11253a().m11242c(messageSnapshot.mo11221c());
            if (c.size() > 0) {
                BaseDownloadTask P = c.get(0).mo11525P();
                if (FileDownloadLog.f25240a) {
                    FileDownloadLog.m11335c(this, "~~~callback %s old[%s] new[%s] %d", Integer.valueOf(messageSnapshot.mo11221c()), Byte.valueOf(P.mo11539B()), Byte.valueOf(messageSnapshot.mo11222b()), Integer.valueOf(c.size()));
                }
                if (!m11735a(c, messageSnapshot)) {
                    StringBuilder sb = new StringBuilder("The event isn't consumed, id:" + messageSnapshot.mo11221c() + " status:" + ((int) messageSnapshot.mo11222b()) + " task-count:" + c.size());
                    for (BaseDownloadTask.AbstractC4378b bVar : c) {
                        sb.append(" | ");
                        sb.append((int) bVar.mo11525P().mo11539B());
                    }
                    FileDownloadLog.m11336b(this, sb.toString(), new Object[0]);
                }
            } else {
                FileDownloadLog.m11336b(this, "Receive the event %d, but there isn't any running task in the upper layer", Byte.valueOf(messageSnapshot.mo11222b()));
            }
        }
    }
}
