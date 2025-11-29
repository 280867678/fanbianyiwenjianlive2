package tencent.p714w8;

import android.graphics.drawable.Drawable;
import com.google.android.material.textfield.TextInputLayout;

/* renamed from: tencent.w8.o */
/* loaded from: classes.dex */
public class NoEndIconDelegate extends EndIconDelegate {
    public NoEndIconDelegate(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    @Override // tencent.p714w8.EndIconDelegate
    /* renamed from: a */
    public void mo1804a() {
        this.f23631a.setEndIconOnClickListener(null);
        this.f23631a.setEndIconDrawable((Drawable) null);
        this.f23631a.setEndIconContentDescription((CharSequence) null);
    }
}
