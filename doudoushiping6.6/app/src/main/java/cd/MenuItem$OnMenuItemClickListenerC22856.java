package cd;

import android.view.InflateException;
import android.view.MenuItem;
import java.lang.reflect.Method;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̗̗̙̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class MenuItem$OnMenuItemClickListenerC22856 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: ̗̙̖̖̖̖̗  reason: not valid java name and contains not printable characters */
    private static final Class<?>[] f69332 = {MenuItem.class};

    /* renamed from: ̗̙̙̖̖̗̖  reason: not valid java name and contains not printable characters */
    private Object f69333;

    /* renamed from: ̙̖̖  reason: not valid java name and contains not printable characters */
    private Method f69334;

    public MenuItem$OnMenuItemClickListenerC22856(Object obj, String str) {
        this.f69333 = obj;
        Class<?> cls = obj.getClass();
        try {
            this.f69334 = cls.getMethod(str, f69332);
        } catch (Exception e) {
            InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + CryptoBox.decrypt("29AEF0DB91782787205ACA3D93CEA3FE") + cls.getName());
            inflateException.initCause(e);
            throw inflateException;
        }
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        try {
            if (this.f69334.getReturnType() == Boolean.TYPE) {
                return ((Boolean) this.f69334.invoke(this.f69333, menuItem)).booleanValue();
            }
            this.f69334.invoke(this.f69333, menuItem);
            return true;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
