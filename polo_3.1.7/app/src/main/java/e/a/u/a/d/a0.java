package e.a.u.a.d;

/* compiled from: SSEResultBase.java */
/* loaded from: classes.dex */
public abstract class a0 implements c0 {
    public String sseAlgorithm;
    public String sseCustomerAlgorithm;
    public String sseCustomerKeyMD5;

    public final String getSSEAlgorithm() {
        return this.sseAlgorithm;
    }

    public final String getSSECustomerAlgorithm() {
        return this.sseCustomerAlgorithm;
    }

    public final String getSSECustomerKeyMd5() {
        return this.sseCustomerKeyMD5;
    }

    @Deprecated
    public final String getServerSideEncryption() {
        return this.sseAlgorithm;
    }

    @Override // e.a.u.a.d.c0
    public final void setSSEAlgorithm(String str) {
        this.sseAlgorithm = str;
    }

    @Override // e.a.u.a.d.c0
    public final void setSSECustomerAlgorithm(String str) {
        this.sseCustomerAlgorithm = str;
    }

    @Override // e.a.u.a.d.c0
    public final void setSSECustomerKeyMd5(String str) {
        this.sseCustomerKeyMD5 = str;
    }
}
