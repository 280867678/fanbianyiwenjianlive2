package co.tinode.tinodesdk.model;

import java.util.List;

/* loaded from: classes3.dex */
public class MsgClientDel {
    private static final String STR_MSG = "msg";
    private static final String STR_SUB = "sub";
    private static final String STR_TOPIC = "topic";
    public MsgDelRange[] delseq;
    public Boolean hard;

    /* renamed from: id */
    public String f3974id;
    public String topic;
    public String user;
    public String what;

    public MsgClientDel() {
    }

    private MsgClientDel(String str, String str2, String str3, MsgDelRange[] msgDelRangeArr, String str4, boolean z) {
        this.f3974id = str;
        this.topic = str2;
        this.what = str3;
        Boolean bool = null;
        this.delseq = !str3.equals("msg") ? null : msgDelRangeArr;
        this.user = !str3.equals("sub") ? null : str4;
        this.hard = z ? true : bool;
    }

    public MsgClientDel(String str, String str2, List<Integer> list, boolean z) {
        this(str, str2, "msg", MsgDelRange.listToRanges(list), null, z);
    }

    public MsgClientDel(String str, String str2, int i, int i2, boolean z) {
        this(str, str2, "msg", new MsgDelRange[]{new MsgDelRange(i, i2)}, null, z);
    }

    public MsgClientDel(String str, String str2, int i, boolean z) {
        this(str, str2, "msg", new MsgDelRange[]{new MsgDelRange(i)}, null, z);
    }

    public MsgClientDel(String str, String str2) {
        this(str, str2, STR_TOPIC, null, null, false);
    }

    public MsgClientDel(String str, String str2, String str3) {
        this(str, str2, "sub", null, str3, false);
    }
}
