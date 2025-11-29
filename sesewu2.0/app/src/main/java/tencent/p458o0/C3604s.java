package tencent.p458o0;

import android.view.View;
import tencent.p458o0.ViewCompat;

/* compiled from: ViewCompat.java */
/* renamed from: tencent.o0.s */
/* loaded from: classes.dex */
public class C3604s extends ViewCompat.AbstractC3601b<Boolean> {
    public C3604s(int i, Class cls, int i2) {
        super(i, cls, i2);
    }

    @Override // tencent.p458o0.ViewCompat.AbstractC3601b
    /* renamed from: b */
    public Boolean mo6510b(View view) {
        return Boolean.valueOf(view.isScreenReaderFocusable());
    }

    @Override // tencent.p458o0.ViewCompat.AbstractC3601b
    /* renamed from: c */
    public void mo6509c(View view, Boolean bool) {
        view.setScreenReaderFocusable(bool.booleanValue());
    }

    @Override // tencent.p458o0.ViewCompat.AbstractC3601b
    /* renamed from: f */
    public boolean mo6508f(Boolean bool, Boolean bool2) {
        return !m6518a(bool, bool2);
    }
}
