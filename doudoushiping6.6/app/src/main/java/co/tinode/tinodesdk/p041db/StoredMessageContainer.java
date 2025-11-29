package co.tinode.tinodesdk.p041db;

import java.io.Serializable;
import java.util.List;

/* renamed from: co.tinode.tinodesdk.db.StoredMessageContainer */
/* loaded from: classes3.dex */
public class StoredMessageContainer implements Serializable {
    List<StoredMessage> list;
    int messageCount = 0;

    public List<StoredMessage> getList() {
        return this.list;
    }

    public void setList(List<StoredMessage> list) {
        this.list = list;
    }

    public int getMessageCount() {
        return this.messageCount;
    }

    public void setMessageCount(int i) {
        this.messageCount = i;
    }
}
