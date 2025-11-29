package co.tinode.tinodesdk.model;

import java.util.Date;

/* loaded from: classes3.dex */
public class MsgServerMeta<DP, DR, SP, SR> {
    public DelValues del;
    public Description<DP, DR> desc;
    public String fastId;

    /* renamed from: id */
    public String f3988id;
    public String orderId;
    public Subscription<SP, SR>[] ordersubs;
    public Subscription<SP, SR>[] sub;
    public String[] tags;
    public String topic;
    public String topicName;

    /* renamed from: ts */
    public Date f3989ts;
    public int type;
    public String userId;
    public String workOrderId;
    public Subscription<SP, SR>[] workordersubs;
}
