package co.tinode.tinodesdk.model;

import java.io.Serializable;

/* loaded from: classes3.dex */
public class ClientMessage<Pu, Pr> implements Serializable {
    public MsgClientAcc<Pu, Pr> acc;
    public MsgClientDel del;
    public MsgClientGet get;

    /* renamed from: hi */
    public MsgClientHi f3956hi;
    public MsgClientLeave leave;
    public MsgClientLogin login;
    public MsgClientNote note;
    public MsgClientPub pub;
    public MsgClientSet set;
    public MsgClientSub sub;

    public ClientMessage() {
    }

    public ClientMessage(MsgClientHi msgClientHi) {
        this.f3956hi = msgClientHi;
    }

    public ClientMessage(MsgClientAcc<Pu, Pr> msgClientAcc) {
        this.acc = msgClientAcc;
    }

    public ClientMessage(MsgClientLogin msgClientLogin) {
        this.login = msgClientLogin;
    }

    public ClientMessage(MsgClientSub msgClientSub) {
        this.sub = msgClientSub;
    }

    public ClientMessage(MsgClientLeave msgClientLeave) {
        this.leave = msgClientLeave;
    }

    public ClientMessage(MsgClientPub msgClientPub) {
        this.pub = msgClientPub;
    }

    public ClientMessage(MsgClientGet msgClientGet) {
        this.get = msgClientGet;
    }

    public ClientMessage(MsgClientSet msgClientSet) {
        this.set = msgClientSet;
    }

    public ClientMessage(MsgClientDel msgClientDel) {
        this.del = msgClientDel;
    }

    public ClientMessage(MsgClientNote msgClientNote) {
        this.note = msgClientNote;
    }
}
