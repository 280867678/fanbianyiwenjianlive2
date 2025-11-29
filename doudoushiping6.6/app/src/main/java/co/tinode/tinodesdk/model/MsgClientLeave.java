package co.tinode.tinodesdk.model;

/* loaded from: classes3.dex */
public class MsgClientLeave {

    /* renamed from: id */
    public String f3978id;
    public String orderId;
    public String topic;
    public Boolean unsub;
    public String workorderId;

    public MsgClientLeave() {
    }

    public MsgClientLeave(String str, String str2, boolean z, String str3, String str4) {
        this.f3978id = str;
        this.topic = str2;
        this.unsub = z ? true : null;
        this.orderId = str3;
        this.workorderId = str4;
    }
}
