package p063c.p089d.p090a.p091j;

import android.text.Editable;
import android.text.TextWatcher;
import com.umeng.analytics.pro.C6817am;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p441b.AbstractC7584r;
import p426f.p440x.p442c.C7603l;

/* renamed from: c.d.a.j.e */
/* loaded from: classes.dex */
public class C1460e implements TextWatcher {

    /* renamed from: a */
    private AbstractC7584r<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C7487r> f6846a;

    /* renamed from: b */
    private AbstractC7584r<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C7487r> f6847b;

    /* renamed from: c */
    private AbstractC7578l<? super Editable, C7487r> f6848c;

    /* renamed from: a */
    public final void m21735a(AbstractC7578l<? super Editable, C7487r> abstractC7578l) {
        C7603l.m1980e(abstractC7578l, "function");
        this.f6848c = abstractC7578l;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        C7603l.m1980e(editable, C6817am.f26892aB);
        AbstractC7578l<? super Editable, C7487r> abstractC7578l = this.f6848c;
        if (abstractC7578l == null) {
            return;
        }
        abstractC7578l.mo368a(editable);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C7603l.m1980e(charSequence, C6817am.f26892aB);
        AbstractC7584r<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C7487r> abstractC7584r = this.f6846a;
        if (abstractC7584r == null) {
            return;
        }
        abstractC7584r.m1997a(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C7603l.m1980e(charSequence, C6817am.f26892aB);
        AbstractC7584r<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C7487r> abstractC7584r = this.f6847b;
        if (abstractC7584r == null) {
            return;
        }
        abstractC7584r.m1997a(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }
}
