package co.tinode.tinodesdk.model;

/* loaded from: classes3.dex */
public class MsgClientNote {
    public String orderId;
    public Integer seq;
    public String topic;
    public String what;
    public String workOrderId;

    public MsgClientNote(String str, String str2, String str3, String str4, int i) {
        this.topic = str;
        this.orderId = str2;
        this.workOrderId = str3;
        this.what = str4;
        this.seq = i > 0 ? Integer.valueOf(i) : null;
    }
}
