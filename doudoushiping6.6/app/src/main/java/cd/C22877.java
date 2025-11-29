package cd;

import android.app.Application;
import android.arch.lifecycle.AndroidViewModel;
import java.lang.reflect.InvocationTargetException;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̗̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22877 extends C22930 {

    /* renamed from: ̗̗̗̖  reason: not valid java name and contains not printable characters */
    private static C22877 f69475;

    /* renamed from: ̖̖̗  reason: not valid java name and contains not printable characters */
    private Application f69476;

    /* renamed from: ̗ */
    public static C22877 m68841(@AbstractC22905 Application application) {
        if (f69475 == null) {
            f69475 = new C22877(application);
        }
        return f69475;
    }

    public C22877(@AbstractC22905 Application application) {
        this.f69476 = application;
    }

    @Override // cd.C22930, cd.AbstractC22864
    @AbstractC22905
    public <T extends AbstractC22824> T create(@AbstractC22905 Class<T> cls) {
        if (!AndroidViewModel.class.isAssignableFrom(cls)) {
            return (T) super.create(cls);
        }
        try {
            return cls.getConstructor(Application.class).newInstance(this.f69476);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(CryptoBox.decrypt("72DC5085E6AB1368317D05419077EFD949C6991B1B8BF4EB46B65F77215F89C1") + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(CryptoBox.decrypt("72DC5085E6AB1368317D05419077EFD949C6991B1B8BF4EB46B65F77215F89C1") + cls, e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(CryptoBox.decrypt("72DC5085E6AB1368317D05419077EFD949C6991B1B8BF4EB46B65F77215F89C1") + cls, e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(CryptoBox.decrypt("72DC5085E6AB1368317D05419077EFD949C6991B1B8BF4EB46B65F77215F89C1") + cls, e4);
        }
    }
}
