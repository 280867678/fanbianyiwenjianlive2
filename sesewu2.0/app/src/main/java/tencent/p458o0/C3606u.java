package tencent.p458o0;

import android.text.TextUtils;
import android.view.View;
import tencent.p458o0.ViewCompat;

/* compiled from: ViewCompat.java */
/* renamed from: tencent.o0.u */
/* loaded from: classes.dex */
public class C3606u extends ViewCompat.AbstractC3601b<CharSequence> {
    public C3606u(int i, Class cls, int i2, int i3) {
        super(i, cls, i2, i3);
    }

    @Override // tencent.p458o0.ViewCompat.AbstractC3601b
    /* renamed from: f */
    public boolean mo6508f(CharSequence charSequence, CharSequence charSequence2) {
        return !TextUtils.equals(charSequence, charSequence2);
    }

    /* renamed from: g */
    public CharSequence mo6510b(View view) {
        return view.getStateDescription();
    }

    /* renamed from: h */
    public void mo6509c(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }
}
