package cd;

import android.widget.AutoCompleteTextView;
import java.lang.reflect.Method;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̙̗̗̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22606 {

    /* renamed from: ̖̖̖̙̖̖̙  reason: not valid java name and contains not printable characters */
    private Method f68472;

    /* renamed from: ̖̖̖̙̙̖̙  reason: not valid java name and contains not printable characters */
    private Method f68473;

    /* renamed from: ̙̙̖̖̙̙̗  reason: not valid java name and contains not printable characters */
    private Method f68474;

    /* renamed from: ̙̙̖̙̖̙̙  reason: not valid java name and contains not printable characters */
    private Method f68475;

    public C22606() {
        try {
            this.f68474 = AutoCompleteTextView.class.getDeclaredMethod(CryptoBox.decrypt("143BDBA414943DE47EC112A183C4AB1C1A3DE737498976CF"), new Class[0]);
            this.f68474.setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
        try {
            this.f68472 = AutoCompleteTextView.class.getDeclaredMethod(CryptoBox.decrypt("C768C5A1A5ABECA8470CADCE3B337C0698CE1FE6B1B87B81"), new Class[0]);
            this.f68472.setAccessible(true);
        } catch (NoSuchMethodException unused2) {
        }
        try {
            this.f68475 = AutoCompleteTextView.class.getMethod(CryptoBox.decrypt("84B072646C6BD121305E8B6AF3DBEBECA00836C5F47292FE"), Boolean.TYPE);
            this.f68475.setAccessible(true);
        } catch (NoSuchMethodException unused3) {
        }
    }

    /* renamed from: ̗ */
    public void m69301(AutoCompleteTextView autoCompleteTextView) {
        Method method = this.f68474;
        if (method != null) {
            try {
                method.invoke(autoCompleteTextView, new Object[0]);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: ̖ */
    public void m69302(AutoCompleteTextView autoCompleteTextView) {
        Method method = this.f68472;
        if (method != null) {
            try {
                method.invoke(autoCompleteTextView, new Object[0]);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: ̗ */
    public void m69300(AutoCompleteTextView autoCompleteTextView, boolean z) {
        Method method = this.f68475;
        if (method != null) {
            try {
                method.invoke(autoCompleteTextView, Boolean.valueOf(z));
            } catch (Exception unused) {
            }
        }
    }
}
