package co.tinode.tindroid.bean;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class WalletInfoBean implements Serializable {
    public String balance;
    public long currencyId;

    /* renamed from: id */
    public long f3872id;
    public String name;

    public String getBalance() {
        return this.balance;
    }

    public long getCurrencyId() {
        return this.currencyId;
    }

    public long getId() {
        return this.f3872id;
    }

    public String getName() {
        return this.name;
    }

    public void setBalance(String str) {
        this.balance = str;
    }

    public void setCurrencyId(long j) {
        this.currencyId = j;
    }

    public void setId(long j) {
        this.f3872id = j;
    }

    public void setName(String str) {
        this.name = str;
    }
}
