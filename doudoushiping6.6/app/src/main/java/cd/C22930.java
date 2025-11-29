package cd;

import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̙̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22930 implements AbstractC22864 {
    @Override // cd.AbstractC22864
    @AbstractC22905
    public <T extends AbstractC22824> T create(@AbstractC22905 Class<T> cls) {
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(CryptoBox.decrypt("72DC5085E6AB1368317D05419077EFD949C6991B1B8BF4EB46B65F77215F89C1") + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(CryptoBox.decrypt("72DC5085E6AB1368317D05419077EFD949C6991B1B8BF4EB46B65F77215F89C1") + cls, e2);
        }
    }
}
