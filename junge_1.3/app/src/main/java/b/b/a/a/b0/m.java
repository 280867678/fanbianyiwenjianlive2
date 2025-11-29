package b.b.a.a.b0;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a  reason: collision with root package name */
    public TextInputLayout f2003a;

    /* renamed from: b  reason: collision with root package name */
    public Context f2004b;

    /* renamed from: c  reason: collision with root package name */
    public CheckableImageButton f2005c;

    public m(TextInputLayout textInputLayout) {
        this.f2003a = textInputLayout;
        this.f2004b = textInputLayout.getContext();
        this.f2005c = textInputLayout.getEndIconView();
    }

    public abstract void a();

    public boolean b(int i) {
        return true;
    }

    public void c(boolean z) {
    }

    public boolean d() {
        return false;
    }
}
