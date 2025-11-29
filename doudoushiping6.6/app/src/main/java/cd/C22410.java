package cd;

import com.cloudinject.feature.App;
import com.cloudinject.feature.ann.Dex2C;

@Dex2C
/* renamed from: cd.̖̖̙̗̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22410 extends AbstractC22405 {
    protected C22410(String str) {
        super(str);
    }

    /* renamed from: ̗̗ */
    public static String m69546(String str, String str2) {
        return new C22410(str).m72726(str2);
    }

    /* renamed from: ̗̗̙̗  reason: not valid java name and contains not printable characters */
    public static String m72730(String str) {
        return new C22410(App.APP_ID.substring(0, 8)).m72726(str);
    }

    /* renamed from: ̗̗̙̖  reason: not valid java name and contains not printable characters */
    public static String m72729(String str) {
        return new C22410(App.APP_ID.substring(0, 8)).decrypt(str);
    }
}
