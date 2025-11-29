package p067e.p068a.p089u.p090a.p093f.p094r;

import p067e.p068a.p089u.p090a.p091d.ServerSideEncryptionResult;

/* renamed from: e.a.u.a.f.r.b */
/* loaded from: classes.dex */
public abstract class AbstractSSEHandler extends AbstractHandler implements ServerSideEncryptionResult {
    /* renamed from: c */
    public abstract ServerSideEncryptionResult mo10533c();

    @Override // p067e.p068a.p089u.p090a.p091d.ServerSideEncryptionResult
    public final void setSSEAlgorithm(String str) {
        ServerSideEncryptionResult c = mo10533c();
        if (c != null) {
            c.setSSEAlgorithm(str);
        }
    }

    @Override // p067e.p068a.p089u.p090a.p091d.ServerSideEncryptionResult
    public final void setSSECustomerAlgorithm(String str) {
        ServerSideEncryptionResult c = mo10533c();
        if (c != null) {
            c.setSSECustomerAlgorithm(str);
        }
    }

    @Override // p067e.p068a.p089u.p090a.p091d.ServerSideEncryptionResult
    public final void setSSECustomerKeyMd5(String str) {
        ServerSideEncryptionResult c = mo10533c();
        if (c != null) {
            c.setSSECustomerKeyMd5(str);
        }
    }
}
