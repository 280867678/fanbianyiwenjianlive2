package cd;

import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̙̖̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22397 {

    /* renamed from: ̖̙̙̙̗̗̗  reason: not valid java name and contains not printable characters */
    private int f68034;

    /* renamed from: ̙̙̙̙̖̗̗  reason: not valid java name and contains not printable characters */
    private String f68035;

    public String getHost() {
        return this.f68035;
    }

    public void setHost(String str) {
        this.f68035 = str;
    }

    /* renamed from: ̗̗̗̖̙̗  reason: not valid java name and contains not printable characters */
    public int m72721() {
        return this.f68034;
    }

    /* renamed from: ̗̖̖̖̗  reason: not valid java name and contains not printable characters */
    public void m72720(int i) {
        this.f68034 = i;
    }

    public String toString() {
        return String.format(CryptoBox.decrypt("1CBC72F9B572BA6195B65A226D7080E1"), this.f68035, Integer.valueOf(this.f68034));
    }
}
