package co.tinode.tinodesdk.account;

import java.util.Date;

/* loaded from: classes2.dex */
public class TinodeAccount {
    private String Name;
    private String Uid;
    private boolean mDeleted;
    private Date mSyncState;
    private boolean mUpdated;

    public TinodeAccount(String str, String str2) {
        this.Uid = str;
        this.Name = str2;
    }

    public String getDisplayName() {
        return this.Name;
    }

    public String getName() {
        return this.Uid;
    }

    public String getUid() {
        return this.Uid;
    }

    public void setDeleted() {
        this.mDeleted = true;
    }

    public void setUpdated() {
        this.mUpdated = true;
    }

    public boolean isDeleted() {
        return this.mDeleted;
    }

    public boolean isUpdated() {
        return this.mUpdated;
    }

    public Date getSyncState() {
        return this.mSyncState;
    }

    public void setSyncState(Date date) {
        this.mSyncState = date;
    }
}
