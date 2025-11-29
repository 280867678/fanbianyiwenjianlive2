package co.tinode.tinodesdk.model;

import co.tinode.tinodesdk.LocalData;
import com.fasterxml.jackson.annotation.AbstractC4752n;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Date;

/* loaded from: classes3.dex */
public class Subscription<SP, SR> implements LocalData, Serializable {
    public Acs acs;
    public int clear;
    public Drafty content;
    public Date deleted;
    @AbstractC4752n
    private LocalData.Payload mLocal;
    public Date msgTime;
    public Boolean online;
    public String orderId;
    @JsonProperty(m54883a = "private")
    public SR priv;
    @JsonProperty(m54883a = "public")
    public SP pub;
    public int read;
    public int recv;
    public LastSeen seen;
    public int seq;
    public String topic;
    public Date touched;
    public int type;
    public Date updated;
    public String user;
    public String userId;
    public String workOrderId;

    public boolean merge(Subscription<SP, SR> subscription) {
        int i;
        String str;
        String str2;
        String str3;
        int i2;
        String str4;
        Date date;
        SP sp;
        Date date2;
        Date date3;
        String str5;
        if (this.user != null || (str5 = subscription.user) == null || str5.equals("")) {
            i = 0;
        } else {
            this.user = subscription.user;
            i = 1;
        }
        Date date4 = subscription.msgTime;
        if (date4 != null && ((date3 = this.msgTime) == null || date3.before(date4))) {
            this.msgTime = subscription.msgTime;
        }
        Date date5 = subscription.updated;
        if (date5 != null && ((date2 = this.updated) == null || date2.before(date5))) {
            this.updated = subscription.updated;
            SP sp2 = subscription.pub;
            if (sp2 != null) {
                this.pub = sp2;
            }
            i++;
        } else if (this.pub == null && (sp = subscription.pub) != null) {
            this.pub = sp;
        }
        Date date6 = subscription.touched;
        if (date6 != null && ((date = this.touched) == null || date.before(date6))) {
            this.touched = subscription.touched;
        }
        Acs acs = subscription.acs;
        if (acs != null) {
            Acs acs2 = this.acs;
            if (acs2 == null) {
                this.acs = new Acs(acs);
                i++;
            } else {
                i += acs2.merge(acs) ? 1 : 0;
            }
        }
        int i3 = subscription.read;
        if (i3 > this.read) {
            this.read = i3;
            i++;
        }
        int i4 = subscription.recv;
        if (i4 > this.recv) {
            this.recv = i4;
            i++;
        }
        int i5 = subscription.clear;
        if (i5 > this.clear) {
            this.clear = i5;
            i++;
        }
        SR sr = subscription.priv;
        if (sr != null) {
            this.priv = sr;
        }
        this.online = subscription.online;
        String str6 = this.topic;
        if ((str6 == null || str6.equals("")) && (str4 = subscription.topic) != null && !str4.equals("")) {
            this.topic = subscription.topic;
            i++;
        }
        int i6 = subscription.seq;
        if (i6 > this.seq) {
            this.seq = i6;
            i++;
        }
        LastSeen lastSeen = subscription.seen;
        if (lastSeen != null) {
            LastSeen lastSeen2 = this.seen;
            if (lastSeen2 == null) {
                this.seen = lastSeen;
                i++;
            } else {
                i += lastSeen2.merge(lastSeen) ? 1 : 0;
            }
        }
        if (this.type == 0 && (i2 = subscription.type) != 0) {
            this.type = i2;
        }
        if (this.userId == null && (str3 = subscription.userId) != null && !str3.equals("")) {
            this.userId = subscription.userId;
        }
        if (this.orderId == null && (str2 = subscription.orderId) != null && !str2.equals("")) {
            this.orderId = subscription.orderId;
        }
        if (this.workOrderId == null && (str = subscription.workOrderId) != null && !str.equals("")) {
            this.workOrderId = subscription.workOrderId;
        }
        Drafty drafty = subscription.content;
        if (drafty != null && !drafty.equals("")) {
            this.content = subscription.content;
        }
        return i > 0;
    }

    public boolean merge(MetaSetSub metaSetSub) {
        int i;
        int i2;
        if (metaSetSub.mode != null && this.acs == null) {
            this.acs = new Acs();
        }
        if (metaSetSub.user != null && !metaSetSub.user.equals("")) {
            if (this.user == null) {
                this.user = metaSetSub.user;
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (metaSetSub.mode != null) {
                this.acs.setGiven(metaSetSub.mode);
                i = i2 + 1;
            } else {
                i = i2;
            }
        } else if (metaSetSub.mode != null) {
            this.acs.setWant(metaSetSub.mode);
            i = 1;
        } else {
            i = 0;
        }
        return i > 0;
    }

    public void updateAccessMode(AccessChange accessChange) {
        if (this.acs == null) {
            this.acs = new Acs();
        }
        this.acs.update(accessChange);
    }

    @Override // co.tinode.tinodesdk.LocalData
    @AbstractC4752n
    public void setLocal(LocalData.Payload payload) {
        this.mLocal = payload;
    }

    @Override // co.tinode.tinodesdk.LocalData
    @AbstractC4752n
    public LocalData.Payload getLocal() {
        return this.mLocal;
    }
}
