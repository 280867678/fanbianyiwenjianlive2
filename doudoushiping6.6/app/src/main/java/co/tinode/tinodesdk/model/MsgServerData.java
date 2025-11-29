package co.tinode.tinodesdk.model;

import com.fasterxml.jackson.annotation.AbstractC4752n;
import java.util.Date;
import java.util.Map;

/* loaded from: classes3.dex */
public class MsgServerData {
    public Drafty content;
    public String from;
    public Map<String, Object> head;

    /* renamed from: id */
    public String f3986id;
    public long msgId = -1;
    public int msgType;
    public String orderId;
    public Sender sender;
    public int seq;
    public String topic;

    /* renamed from: ts */
    public Date f3987ts;
    public int type;
    public String userId;
    public String workOrderId;

    @AbstractC4752n
    public Object getHeader(String str) {
        Map<String, Object> map = this.head;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }
}
