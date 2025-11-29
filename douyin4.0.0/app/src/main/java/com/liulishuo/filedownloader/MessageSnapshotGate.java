package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.af */
/* loaded from: classes2.dex */
public class MessageSnapshotGate implements MessageSnapshotFlow.AbstractC4840b {
    /* renamed from: a */
    private boolean m14137a(List<BaseDownloadTask.AbstractC4767b> list, MessageSnapshot messageSnapshot) {
        boolean a;
        if (list.size() > 1 && messageSnapshot.mo13624b() == -3) {
            for (BaseDownloadTask.AbstractC4767b bVar : list) {
                synchronized (bVar.mo13917Z()) {
                    if (bVar.mo13926Q().mo13852c(messageSnapshot)) {
                        FileDownloadLog.m13737c(this, "updateMoreLikelyCompleted", new Object[0]);
                        return true;
                    }
                }
            }
        }
        for (BaseDownloadTask.AbstractC4767b bVar2 : list) {
            synchronized (bVar2.mo13917Z()) {
                if (bVar2.mo13926Q().mo13854b(messageSnapshot)) {
                    FileDownloadLog.m13737c(this, "updateKeepFlow", new Object[0]);
                    return true;
                }
            }
        }
        if (-4 == messageSnapshot.mo13624b()) {
            for (BaseDownloadTask.AbstractC4767b bVar3 : list) {
                synchronized (bVar3.mo13917Z()) {
                    if (bVar3.mo13926Q().mo13850d(messageSnapshot)) {
                        FileDownloadLog.m13737c(this, "updateSampleFilePathTaskRunning", new Object[0]);
                        return true;
                    }
                }
            }
        }
        if (list.size() != 1) {
            return false;
        }
        BaseDownloadTask.AbstractC4767b bVar4 = list.get(0);
        synchronized (bVar4.mo13917Z()) {
            FileDownloadLog.m13737c(this, "updateKeepAhead", new Object[0]);
            a = bVar4.mo13926Q().mo13856a(messageSnapshot);
        }
        return a;
    }

    @Override // com.liulishuo.filedownloader.message.MessageSnapshotFlow.AbstractC4840b
    /* renamed from: a */
    public void mo13468a(MessageSnapshot messageSnapshot) {
        synchronized (Integer.toString(messageSnapshot.mo13623c()).intern()) {
            List<BaseDownloadTask.AbstractC4767b> c = FileDownloadList.m13655a().m13644c(messageSnapshot.mo13623c());
            if (c.size() > 0) {
                BaseDownloadTask P = c.get(0).mo13927P();
                if (FileDownloadLog.f27424a) {
                    FileDownloadLog.m13737c(this, "~~~callback %s old[%s] new[%s] %d", Integer.valueOf(messageSnapshot.mo13623c()), Byte.valueOf(P.mo13941B()), Byte.valueOf(messageSnapshot.mo13624b()), Integer.valueOf(c.size()));
                }
                if (!m14137a(c, messageSnapshot)) {
                    StringBuilder sb = new StringBuilder("The event isn't consumed, id:" + messageSnapshot.mo13623c() + " status:" + ((int) messageSnapshot.mo13624b()) + " task-count:" + c.size());
                    for (BaseDownloadTask.AbstractC4767b bVar : c) {
                        sb.append(" | ");
                        sb.append((int) bVar.mo13927P().mo13941B());
                    }
                    FileDownloadLog.m13738b(this, sb.toString(), new Object[0]);
                }
            } else {
                FileDownloadLog.m13738b(this, "Receive the event %d, but there isn't any running task in the upper layer", Byte.valueOf(messageSnapshot.mo13624b()));
            }
        }
    }
}
