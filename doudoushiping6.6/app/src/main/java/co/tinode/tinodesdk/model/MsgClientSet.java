package co.tinode.tinodesdk.model;

/* loaded from: classes3.dex */
public class MsgClientSet<Pu, Pr> {
    public MetaSetDesc<Pu, Pr> desc;

    /* renamed from: id */
    public String f3981id;
    public MetaSetSub sub;
    public String topic;

    public MsgClientSet() {
    }

    public MsgClientSet(String str, String str2, MsgSetMeta<Pu, Pr> msgSetMeta) {
        this(str, str2, msgSetMeta.desc, msgSetMeta.sub);
    }

    public MsgClientSet(String str, String str2, MetaSetDesc<Pu, Pr> metaSetDesc, MetaSetSub metaSetSub) {
        this.f3981id = str;
        this.topic = str2;
        this.desc = metaSetDesc;
        this.sub = metaSetSub;
    }
}
