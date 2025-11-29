package co.tinode.tinodesdk.model;

import java.util.List;

/* loaded from: classes3.dex */
public class MsgSetMeta<Pu, Pr> {
    public MetaSetDesc<Pu, Pr> desc;
    public MetaSetSub sub;
    public String[] tags;

    public MsgSetMeta() {
    }

    public MsgSetMeta(MetaSetDesc<Pu, Pr> metaSetDesc, MetaSetSub metaSetSub, List<String> list) {
        this.desc = metaSetDesc;
        this.sub = metaSetSub;
        if (list != null) {
            this.tags = (String[]) list.toArray(new String[0]);
        }
    }

    public MsgSetMeta(MetaSetDesc<Pu, Pr> metaSetDesc) {
        this(metaSetDesc, null, null);
    }

    public MsgSetMeta(MetaSetSub metaSetSub) {
        this(null, metaSetSub, null);
    }

    public MsgSetMeta(List<String> list) {
        this(null, null, list);
    }
}
