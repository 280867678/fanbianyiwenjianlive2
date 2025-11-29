package co.tinode.tinodesdk.model;

import java.util.Date;

/* loaded from: classes3.dex */
public class MsgServerPres {
    public String act;
    public Integer clear;
    public Drafty content;
    public AccessChange dacs;
    public MsgDelRange[] delseq;
    public Date msgTime;
    public String orderId;
    public Integer seq;
    public String src;
    public String tgt;
    public String topic;
    public int type;

    /* renamed from: ua */
    public String f3990ua;
    public String userId;
    public String what;
    public String workOrderId;

    /* loaded from: classes2.dex */
    public enum What {
        ON,
        OFF,
        UPD,
        GONE,
        ACS,
        MSG,
        UA,
        RECV,
        READ,
        DEL,
        UNKNOWN,
        FRIENDREQUEST
    }

    public static What parseWhat(String str) {
        if (str == null) {
            return What.UNKNOWN;
        }
        if (str.equals("on")) {
            return What.ON;
        }
        if (str.equals("off")) {
            return What.OFF;
        }
        if (str.equals("upd")) {
            return What.UPD;
        }
        if (str.equals("acs")) {
            return What.ACS;
        }
        if (str.equals("gone")) {
            return What.GONE;
        }
        if (str.equals("msg")) {
            return What.MSG;
        }
        if (str.equals("ua")) {
            return What.UA;
        }
        if (str.equals("recv")) {
            return What.RECV;
        }
        if (str.equals("read")) {
            return What.READ;
        }
        if (str.equals(MsgGetMeta.DEL)) {
            return What.DEL;
        }
        if (str.equals("friend-request")) {
            return What.FRIENDREQUEST;
        }
        return What.UNKNOWN;
    }
}
