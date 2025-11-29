package cd;

import android.arch.lifecycle.Lifecycle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̙̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C23048 {

    /* renamed from: ̙̖̖  reason: not valid java name and contains not printable characters */
    final Method f69770;

    /* renamed from: ̙̗̙  reason: not valid java name and contains not printable characters */
    final int f69771;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C23048(int i, Method method) {
        this.f69771 = i;
        this.f69770 = method;
        this.f69770.setAccessible(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖ */
    public void m68661(AbstractC23050 r5, Lifecycle.Event event, Object obj) {
        try {
            switch (this.f69771) {
                case 0:
                    this.f69770.invoke(obj, new Object[0]);
                    return;
                case 1:
                    this.f69770.invoke(obj, r5);
                    return;
                case 2:
                    this.f69770.invoke(obj, r5, event);
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e2) {
            throw new RuntimeException(CryptoBox.decrypt("D458B7B6F779CA2F8568A6B34689763D2D5600E5FAF26F2DE4680040DCEBF5FB"), e2.getCause());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C23048 r5 = (C23048) obj;
        return this.f69771 == r5.f69771 && this.f69770.getName().equals(r5.f69770.getName());
    }

    public int hashCode() {
        return (this.f69771 * 31) + this.f69770.getName().hashCode();
    }
}
