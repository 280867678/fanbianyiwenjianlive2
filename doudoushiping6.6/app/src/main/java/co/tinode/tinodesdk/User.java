package co.tinode.tinodesdk;

import co.tinode.tinodesdk.LocalData;
import co.tinode.tinodesdk.model.Description;
import co.tinode.tinodesdk.model.Subscription;
import java.util.Date;

/* loaded from: classes3.dex */
public class User<P> implements LocalData {
    private LocalData.Payload mLocal = null;
    public P pub;
    public String uid;
    public Date updated;

    public User() {
    }

    public User(String str) {
        this.uid = str;
    }

    public User(Subscription<P, ?> subscription) {
        if (subscription.user == null || subscription.user.length() <= 0) {
            throw new IllegalArgumentException();
        }
        this.uid = subscription.user;
        this.updated = subscription.updated;
        this.pub = subscription.pub;
    }

    public User(String str, Description<P, ?> description) {
        this.uid = str;
        this.updated = description.updated;
        try {
            this.pub = description.pub;
        } catch (ClassCastException unused) {
        }
    }

    public boolean merge(User<P> user) {
        P p;
        Date date = user.updated;
        if (date != null) {
            this.updated = date;
            P p2 = user.pub;
            if (p2 == null) {
                return true;
            }
            this.pub = p2;
            return true;
        } else if (this.pub != null || (p = user.pub) == null) {
            return false;
        } else {
            this.pub = p;
            return true;
        }
    }

    public boolean merge(Subscription<P, ?> subscription) {
        if (subscription.updated != null) {
            this.updated = subscription.updated;
            if (subscription.pub == null) {
                return true;
            }
            this.pub = subscription.pub;
            return true;
        } else if (this.pub != null || subscription.pub == null) {
            return false;
        } else {
            this.pub = subscription.pub;
            return true;
        }
    }

    public boolean merge(Description<P, ?> description) {
        try {
            if (description.updated != null) {
                if (description.pub != null) {
                    this.pub = description.pub;
                }
                this.updated = description.updated;
            } else if (this.pub != null || description.pub == null) {
                return false;
            } else {
                this.pub = description.pub;
            }
            return true;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // co.tinode.tinodesdk.LocalData
    public void setLocal(LocalData.Payload payload) {
        this.mLocal = payload;
    }

    @Override // co.tinode.tinodesdk.LocalData
    public LocalData.Payload getLocal() {
        return this.mLocal;
    }
}
