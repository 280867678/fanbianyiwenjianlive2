package co.tinode.tinodesdk.model;

/* loaded from: classes3.dex */
public class MsgClientSub<Pu, Pr, T> {
    public String fastId;
    public MsgGetMeta get;

    /* renamed from: id */
    public String f3982id;
    public Integer limit;
    public String orderId;
    public MsgSetMeta<Pu, Pr> set;
    public String topic;
    public Integer viewday;
    public String workOrderId;

    public MsgClientSub() {
    }

    public MsgClientSub(String str, String str2, MsgSetMeta<Pu, Pr> msgSetMeta, MsgGetMeta msgGetMeta) {
        this.f3982id = str;
        this.topic = str2;
        this.set = msgSetMeta;
        this.get = msgGetMeta;
    }
}
