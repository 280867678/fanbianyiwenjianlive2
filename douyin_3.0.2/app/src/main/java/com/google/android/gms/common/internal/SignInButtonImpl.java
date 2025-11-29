package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;
import androidx.core.graphics.drawable.DrawableCompat;
import com.google.android.gms.base.C2540R;
import com.google.android.gms.common.util.C2962l;

/* loaded from: classes.dex */
public final class SignInButtonImpl extends Button {
    public SignInButtonImpl(Context context) {
        this(context, null);
    }

    public SignInButtonImpl(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 16842824);
    }

    /* renamed from: a */
    public final void m19059a(Resources resources, SignInButtonConfig signInButtonConfig) {
        m19060a(resources, signInButtonConfig.m19064a(), signInButtonConfig.m19063b());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public final void m19060a(Resources resources, int i, int i2) {
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(14.0f);
        int i3 = (int) ((resources.getDisplayMetrics().density * 48.0f) + 0.5f);
        setMinHeight(i3);
        setMinWidth(i3);
        int a = m19061a(i2, C2540R.C2541drawable.common_google_signin_btn_icon_dark, C2540R.C2541drawable.common_google_signin_btn_icon_light, C2540R.C2541drawable.common_google_signin_btn_icon_light);
        int a2 = m19061a(i2, C2540R.C2541drawable.common_google_signin_btn_text_dark, C2540R.C2541drawable.common_google_signin_btn_text_light, C2540R.C2541drawable.common_google_signin_btn_text_light);
        switch (i) {
            case 0:
            case 1:
                a = a2;
                break;
            case 2:
                break;
            default:
                StringBuilder sb = new StringBuilder(32);
                sb.append("Unknown button size: ");
                sb.append(i);
                throw new IllegalStateException(sb.toString());
        }
        Drawable g = DrawableCompat.m35677g(resources.getDrawable(a));
        DrawableCompat.m35688a(g, resources.getColorStateList(C2540R.color.common_google_signin_btn_tint));
        DrawableCompat.m35685a(g, PorterDuff.Mode.SRC_ATOP);
        setBackgroundDrawable(g);
        setTextColor((ColorStateList) C2793aa.m19050a(resources.getColorStateList(m19061a(i2, C2540R.color.common_google_signin_btn_text_dark, C2540R.color.common_google_signin_btn_text_light, C2540R.color.common_google_signin_btn_text_light))));
        switch (i) {
            case 0:
                setText(resources.getString(C2540R.string.common_signin_button_text));
                break;
            case 1:
                setText(resources.getString(C2540R.string.common_signin_button_text_long));
                break;
            case 2:
                setText((CharSequence) null);
                break;
            default:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Unknown button size: ");
                sb2.append(i);
                throw new IllegalStateException(sb2.toString());
        }
        setTransformationMethod(null);
        if (C2962l.m18440a(getContext())) {
            setGravity(19);
        }
    }

    /* renamed from: a */
    private static int m19061a(int i, int i2, int i3, int i4) {
        switch (i) {
            case 0:
                return i2;
            case 1:
                return i3;
            case 2:
                return i4;
            default:
                StringBuilder sb = new StringBuilder(33);
                sb.append("Unknown color scheme: ");
                sb.append(i);
                throw new IllegalStateException(sb.toString());
        }
    }
}
