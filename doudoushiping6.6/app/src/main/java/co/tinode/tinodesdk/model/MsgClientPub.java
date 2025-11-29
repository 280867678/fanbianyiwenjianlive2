package co.tinode.tinodesdk.model;

import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.Tinode;
import com.fasterxml.jackson.annotation.AbstractC4752n;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class MsgClientPub {
    public Integer Type;
    public Object content;
    public String fastId;
    public String from;
    public Map<String, Object> head;

    /* renamed from: id */
    public String f3980id;
    public Boolean noecho;
    public String orderId;
    public String topic;
    public String workOrderId;

    public MsgClientPub() {
        this.Type = 1;
    }

    public MsgClientPub(String str, String str2, Boolean bool, Object obj) {
        this.Type = 1;
        this.f3980id = str;
        this.topic = str2;
        if (!JCCoreHttpInterface.isNull(JCCoreInterface.getTopic())) {
            this.from = JCCoreInterface.getTopic();
        }
        this.noecho = bool.booleanValue() ? true : null;
        this.content = obj;
        if (obj instanceof Drafty) {
            Drafty drafty = (Drafty) obj;
            setHeader("mime", Drafty.MIME_TYPE);
            if (drafty.getEntReferences() != null) {
                setHeader("attachments", drafty.getEntReferences());
            }
            if (drafty.getType().intValue() == 0) {
                this.Type = null;
            } else {
                this.Type = drafty.getType();
            }
            this.orderId = drafty.getOrderId();
            this.workOrderId = drafty.getWorkOrderId();
            this.fastId = drafty.getFastId();
        }
    }

    public MsgClientPub(String str, String str2, Boolean bool, Object obj, boolean z) {
        this.Type = 1;
        this.f3980id = str;
        this.topic = str2;
        if (!JCCoreHttpInterface.isNull(JCCoreInterface.getInstance().getJcCoreUserData().getTinodeIdEncode())) {
            this.from = Tinode.TOPIC_USR_PREFIX + JCCoreInterface.getInstance().getJcCoreUserData().getTinodeIdEncode();
        }
        this.noecho = bool.booleanValue() ? true : null;
        if (obj instanceof Drafty) {
            Drafty drafty = (Drafty) obj;
            setHeader("mime", Drafty.MIME_TYPE);
            if (drafty.getEntReferences() != null) {
                setHeader("attachments", drafty.getEntReferences());
            }
            if (drafty.getType().intValue() == 0) {
                this.Type = null;
            } else {
                this.Type = drafty.getType();
            }
            this.orderId = drafty.getOrderId();
            this.workOrderId = drafty.getWorkOrderId();
            this.fastId = drafty.getFastId();
            drafty.setType(null);
            drafty.setOrderId(null);
            drafty.setWorkOrderId(null);
            drafty.setFastId(null);
        }
        this.content = obj;
    }

    @AbstractC4752n
    public Object setHeader(String str, Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.head == null) {
            this.head = new HashMap();
        }
        return this.head.put(str, obj);
    }
}
