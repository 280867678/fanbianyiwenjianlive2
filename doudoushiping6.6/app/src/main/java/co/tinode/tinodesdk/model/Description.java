package co.tinode.tinodesdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Date;

/* loaded from: classes3.dex */
public class Description<DP, DR> implements Serializable {
    public Acs acs;
    public int clear;
    public Object content;
    public long contentSeq = -1;
    public Date created;
    public Defacs defacs;
    public Date msgTime;
    @JsonProperty(m54883a = "private")
    public DR priv;
    @JsonProperty(m54883a = "public")
    public DP pub;
    public int read;
    public int recv;
    public int seq;
    public Date touched;
    public Date updated;

    public boolean merge(Description<DP, DR> description) {
        int i;
        Date date;
        Date date2;
        Date date3;
        Date date4;
        if (description == null) {
            return false;
        }
        if (this.created != null || (date4 = description.created) == null) {
            i = 0;
        } else {
            this.created = date4;
            i = 1;
        }
        Date date5 = description.updated;
        if (date5 != null && ((date3 = this.updated) == null || date3.before(date5))) {
            this.updated = description.updated;
            i++;
        }
        Date date6 = description.touched;
        if (date6 != null && ((date2 = this.touched) == null || date2.before(date6))) {
            this.touched = description.touched;
            i++;
        }
        Date date7 = description.msgTime;
        if (date7 != null && ((date = this.msgTime) == null || date.before(date7))) {
            this.msgTime = description.msgTime;
        }
        Defacs defacs = description.defacs;
        if (defacs != null) {
            Defacs defacs2 = this.defacs;
            if (defacs2 == null) {
                this.defacs = defacs;
                i++;
            } else {
                i += defacs2.merge(defacs) ? 1 : 0;
            }
        }
        Acs acs = description.acs;
        if (acs != null) {
            Acs acs2 = this.acs;
            if (acs2 == null) {
                this.acs = acs;
                i++;
            } else {
                i += acs2.merge(acs) ? 1 : 0;
            }
        }
        int i2 = description.seq;
        if (i2 > this.seq) {
            this.seq = i2;
            i++;
        }
        int i3 = description.read;
        if (i3 > this.read) {
            this.read = i3;
            i++;
        }
        int i4 = description.recv;
        if (i4 > this.recv) {
            this.recv = i4;
            i++;
        }
        int i5 = description.clear;
        if (i5 > this.clear) {
            this.clear = i5;
            i++;
        }
        DP dp = description.pub;
        if (dp != null) {
            this.pub = dp;
        }
        DR dr = description.priv;
        if (dr != null) {
            this.priv = dr;
        }
        return i > 0;
    }

    /* JADX WARN: Type inference failed for: r3v8, types: [DP, SP] */
    /* JADX WARN: Type inference failed for: r9v1, types: [DR, SR] */
    public <SP, SR> boolean merge(Subscription<SP, SR> subscription) {
        int i;
        Date date;
        if (this.updated == null || (subscription.updated != null && this.updated.before(subscription.updated))) {
            this.updated = subscription.updated;
            i = 1;
        } else {
            i = 0;
        }
        if (subscription.msgTime != null && ((date = this.msgTime) == null || date.before(subscription.msgTime))) {
            this.msgTime = subscription.msgTime;
        }
        if (subscription.content != null && (this.content == null || this.contentSeq < subscription.seq)) {
            this.content = subscription.content;
            this.contentSeq = subscription.seq;
        }
        if (subscription.seq > this.seq) {
            this.seq = subscription.seq;
            i++;
        }
        if (subscription.read > this.read) {
            this.read = subscription.read;
            i++;
        }
        if (subscription.recv > this.recv) {
            this.recv = subscription.recv;
            i++;
        }
        if (subscription.clear > this.clear) {
            this.clear = subscription.clear;
            i++;
        }
        if (subscription.pub != null) {
            this.pub = subscription.pub;
            i++;
        }
        if (subscription.priv != null) {
            try {
                this.priv = subscription.priv;
                i++;
            } catch (ClassCastException unused) {
            }
        }
        return i > 0;
    }

    public boolean merge(MetaSetDesc<DP, DR> metaSetDesc) {
        int i;
        if (metaSetDesc.defacs != null) {
            Defacs defacs = this.defacs;
            if (defacs == null) {
                this.defacs = metaSetDesc.defacs;
                i = 1;
            } else {
                i = (defacs.merge(metaSetDesc.defacs) ? 1 : 0) + 0;
            }
        } else {
            i = 0;
        }
        if (metaSetDesc.pub != null) {
            this.pub = metaSetDesc.pub;
        }
        if (metaSetDesc.priv != null) {
            this.priv = metaSetDesc.priv;
        }
        return i > 0;
    }
}
