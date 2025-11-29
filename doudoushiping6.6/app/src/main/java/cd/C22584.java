package cd;

import android.graphics.Rect;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.support.p019v4.view.ViewCompat;
import android.util.Log;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import rxc.internal.operators.CryptoBox;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̖̙̖̙̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22584 {
    private static final String TAG = "ViewUtils";

    /* renamed from: ̖̖̖̖̖̙̗  reason: not valid java name and contains not printable characters */
    private static Method f68457;

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            try {
                f68457 = View.class.getDeclaredMethod(CryptoBox.decrypt("BAA91B625D62664CB7D861E92D14C352FF9447CA6B0D27EB"), Rect.class, Rect.class);
                if (!f68457.isAccessible()) {
                    f68457.setAccessible(true);
                }
            } catch (NoSuchMethodException unused) {
                Log.d(CryptoBox.decrypt("A871ECB952C0EDE3576301F6F236469E"), CryptoBox.decrypt("20E1F00375A66CF3AFA08899880F641C1B619DB09611E83B8BB9443FC86ECDB4F2FEA5029E4680D1211F05C4454346CED041FA6F6EF63A9F"));
            }
        }
    }

    private C22584() {
    }

    /* renamed from: ̙̙̗  reason: not valid java name and contains not printable characters */
    public static boolean m72963(View view) {
        return ViewCompat.getLayoutDirection(view) == 1;
    }

    /* renamed from: ̗ */
    public static void m69304(View view, Rect rect, Rect rect2) {
        Method method = f68457;
        if (method != null) {
            try {
                method.invoke(view, rect, rect2);
            } catch (Exception e) {
                Log.d(CryptoBox.decrypt("A871ECB952C0EDE3576301F6F236469E"), CryptoBox.decrypt("20E1F00375A66CF330BEC7F4B08FE51857ABE9B717515903CDC873B2ECE0DC8EAE1816710CA2237CF827D26EEFB00476"), e);
            }
        }
    }

    /* renamed from: ̙̗̙  reason: not valid java name and contains not printable characters */
    public static void m72962(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            try {
                Method method = view.getClass().getMethod(CryptoBox.decrypt("A4A5A0A5F438B59DDFA3E0941CA0C7889B87801433F24A3642A7FD8C165F92E3"), new Class[0]);
                if (!method.isAccessible()) {
                    method.setAccessible(true);
                }
                method.invoke(view, new Object[0]);
            } catch (IllegalAccessException e) {
                Log.d(CryptoBox.decrypt("A871ECB952C0EDE3576301F6F236469E"), CryptoBox.decrypt("20E1F00375A66CF330BEC7F4B08FE518557FD9E5DA73438E2F3DA4F020FBB3740D09628A0182E99BFC68D1D9C56533A6"), e);
            } catch (NoSuchMethodException unused) {
                Log.d(CryptoBox.decrypt("A871ECB952C0EDE3576301F6F236469E"), CryptoBox.decrypt("20E1F00375A66CF3AFA08899880F641C7061157B52957E22E42E7F79B2C6DFFBEF223AEDBDD198B21E4633B5AB55E9439670CE81020CF5FBAF21CFFC5C2168B1"));
            } catch (InvocationTargetException e2) {
                Log.d(CryptoBox.decrypt("A871ECB952C0EDE3576301F6F236469E"), CryptoBox.decrypt("20E1F00375A66CF330BEC7F4B08FE518557FD9E5DA73438E2F3DA4F020FBB3740D09628A0182E99BFC68D1D9C56533A6"), e2);
            }
        }
    }
}
