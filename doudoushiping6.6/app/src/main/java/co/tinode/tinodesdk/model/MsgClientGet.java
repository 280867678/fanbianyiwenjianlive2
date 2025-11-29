package co.tinode.tinodesdk.model;

/* loaded from: classes3.dex */
public class MsgClientGet {
    public MetaGetData data;
    public MetaGetDesc desc;

    /* renamed from: id */
    public String f3975id;
    public String orderId;
    public MetaGetSub sub;
    public String topic;
    public String what;
    public String workOrderId;

    public MsgClientGet() {
    }

    public MsgClientGet(String str, String str2, MsgGetMeta msgGetMeta) {
        this.f3975id = str;
        this.topic = str2;
        this.what = msgGetMeta.what;
        this.desc = msgGetMeta.desc;
        this.sub = msgGetMeta.sub;
        this.data = msgGetMeta.data;
        this.orderId = msgGetMeta.orderId;
        this.workOrderId = msgGetMeta.workOrderId;
    }

    public MsgClientGet(String str, String str2, MetaGetDesc metaGetDesc, MetaGetSub metaGetSub, MetaGetData metaGetData) {
        this.f3975id = str;
        this.topic = str2;
        this.what = "";
        if (metaGetDesc != null) {
            this.what = MsgGetMeta.DESC;
            this.desc = metaGetDesc;
        }
        if (metaGetSub != null) {
            this.what += " sub";
            this.sub = metaGetSub;
        }
        if (metaGetData != null) {
            this.what += " data";
            this.data = metaGetData;
        }
        this.what = this.what.trim();
    }
}
