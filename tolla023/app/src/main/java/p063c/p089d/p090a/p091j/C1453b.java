package p063c.p089d.p090a.p091j;

import android.text.TextWatcher;
import android.widget.EditText;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.C7603l;

/* renamed from: c.d.a.j.b */
/* loaded from: classes.dex */
public final class C1453b {
    /* renamed from: a */
    public static final TextWatcher m21755a(EditText editText, AbstractC7578l<? super C1460e, C7487r> abstractC7578l) {
        C7603l.m1980e(editText, "<this>");
        C7603l.m1980e(abstractC7578l, "init");
        C1460e c1460e = new C1460e();
        abstractC7578l.mo368a(c1460e);
        editText.addTextChangedListener(c1460e);
        return c1460e;
    }
}
