package tencent.p714w8;

import com.google.android.material.textfield.TextInputLayout;

/* renamed from: tencent.w8.f */
/* loaded from: classes.dex */
public class CustomEndIconDelegate extends EndIconDelegate {
    public CustomEndIconDelegate(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    @Override // tencent.p714w8.EndIconDelegate
    /* renamed from: a */
    public void mo1804a() {
        this.f23631a.setEndIconOnClickListener(null);
        this.f23631a.setEndIconOnLongClickListener(null);
    }
}
