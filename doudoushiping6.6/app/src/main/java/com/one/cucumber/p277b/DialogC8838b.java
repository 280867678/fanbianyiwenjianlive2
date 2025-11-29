package com.one.cucumber.p277b;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0220ap;
import android.view.Window;
import android.view.WindowManager;
import com.one.cucumber.C8607R;

/* renamed from: com.one.cucumber.b.b */
/* loaded from: classes4.dex */
public class DialogC8838b extends Dialog {

    /* renamed from: a */
    public static final float f28739a = 0.2f;

    /* renamed from: b */
    public static final int f28740b = C8607R.style.Anim_Alpha;

    /* renamed from: c */
    private float f28741c;

    /* renamed from: d */
    private int f28742d;

    /* renamed from: a */
    protected int mo41554a() {
        return 17;
    }

    /* renamed from: b */
    protected int m41557b() {
        return -1;
    }

    /* renamed from: c */
    protected int m41556c() {
        return -2;
    }

    public DialogC8838b(@AbstractC0208af Context context) {
        this(context, 0.2f, f28740b);
    }

    public DialogC8838b(@AbstractC0208af Context context, float f) {
        this(context, f, f28740b);
    }

    public DialogC8838b(@AbstractC0208af Context context, float f, int i) {
        super(context, 0);
        this.f28741c = f;
        this.f28742d = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams(m41557b(), m41556c());
            } else {
                attributes.width = m41557b();
                attributes.height = m41556c();
            }
            attributes.horizontalMargin = 0.0f;
            attributes.verticalMargin = 0.0f;
            attributes.dimAmount = this.f28741c;
            attributes.windowAnimations = this.f28742d;
            attributes.gravity = mo41554a();
            window.setAttributes(attributes);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    /* renamed from: d */
    public String m41555d(@AbstractC0220ap int i) {
        return getContext().getString(i);
    }

    /* renamed from: a */
    public String m41558a(@AbstractC0220ap int i, Object... objArr) {
        return getContext().getString(i, objArr);
    }
}
