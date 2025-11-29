package p067e.p068a.p089u.p090a.p091d;

/* renamed from: e.a.u.a.d.a0 */
/* loaded from: classes.dex */
public abstract class SSEResultBase implements ServerSideEncryptionResult {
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

    @Override // p067e.p068a.p089u.p090a.p091d.ServerSideEncryptionResult
    public final void setSSEAlgorithm(String str) {
        this.sseAlgorithm = str;
    }

    @Override // p067e.p068a.p089u.p090a.p091d.ServerSideEncryptionResult
    public final void setSSECustomerAlgorithm(String str) {
        this.sseCustomerAlgorithm = str;
    }

    @Override // p067e.p068a.p089u.p090a.p091d.ServerSideEncryptionResult
    public final void setSSECustomerKeyMd5(String str) {
        this.sseCustomerKeyMD5 = str;
    }
}
