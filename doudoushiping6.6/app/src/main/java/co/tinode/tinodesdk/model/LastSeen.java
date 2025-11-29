package co.tinode.tinodesdk.model;

import java.io.Serializable;
import java.util.Date;

/* loaded from: classes2.dex */
public class LastSeen implements Serializable {

    /* renamed from: ua */
    public String f3972ua;
    public Date when;

    public LastSeen() {
    }

    public LastSeen(Date date) {
        this.when = date;
    }

    public LastSeen(Date date, String str) {
        this.when = date;
        this.f3972ua = str;
    }

    public boolean merge(LastSeen lastSeen) {
        Date date;
        Date date2;
        if (lastSeen == null || (date = lastSeen.when) == null || ((date2 = this.when) != null && !date2.before(date))) {
            return false;
        }
        this.when = lastSeen.when;
        this.f3972ua = lastSeen.f3972ua;
        return true;
    }
}
