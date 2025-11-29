package com.google.android.gms.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.base.C2540R;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.C2799ad;
import com.google.android.gms.common.internal.SignInButtonImpl;
import com.google.android.gms.dynamic.RemoteCreator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class SignInButton extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    public static final int f18791a = 0;

    /* renamed from: b */
    public static final int f18792b = 1;

    /* renamed from: c */
    public static final int f18793c = 2;

    /* renamed from: d */
    public static final int f18794d = 0;

    /* renamed from: e */
    public static final int f18795e = 1;

    /* renamed from: f */
    public static final int f18796f = 2;

    /* renamed from: g */
    private int f18797g;

    /* renamed from: h */
    private int f18798h;

    /* renamed from: i */
    private View f18799i;

    /* renamed from: j */
    private View.OnClickListener f18800j;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ButtonSize {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ColorScheme {
    }

    public SignInButton(Context context) {
        this(context, null);
    }

    public SignInButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Finally extract failed */
    public SignInButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f18800j = null;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C2540R.styleable.SignInButton, 0, 0);
        try {
            this.f18797g = obtainStyledAttributes.getInt(C2540R.styleable.SignInButton_buttonSize, 0);
            this.f18798h = obtainStyledAttributes.getInt(C2540R.styleable.SignInButton_colorScheme, 2);
            obtainStyledAttributes.recycle();
            m19891a(this.f18797g, this.f18798h);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void setSize(int i) {
        m19891a(i, this.f18798h);
    }

    public final void setColorScheme(int i) {
        m19891a(this.f18797g, i);
    }

    @Deprecated
    public final void setScopes(Scope[] scopeArr) {
        m19891a(this.f18797g, this.f18798h);
    }

    /* renamed from: a */
    public final void m19891a(int i, int i2) {
        this.f18797g = i;
        this.f18798h = i2;
        Context context = getContext();
        View view = this.f18799i;
        if (view != null) {
            removeView(view);
        }
        try {
            this.f18799i = C2799ad.m19038a(context, this.f18797g, this.f18798h);
        } catch (RemoteCreator.RemoteCreatorException unused) {
            Log.w("SignInButton", "Sign in button not found, using placeholder instead");
            int i3 = this.f18797g;
            int i4 = this.f18798h;
            SignInButtonImpl signInButtonImpl = new SignInButtonImpl(context);
            signInButtonImpl.m19060a(context.getResources(), i3, i4);
            this.f18799i = signInButtonImpl;
        }
        addView(this.f18799i);
        this.f18799i.setEnabled(isEnabled());
        this.f18799i.setOnClickListener(this);
    }

    @Deprecated
    /* renamed from: a */
    public final void m19890a(int i, int i2, Scope[] scopeArr) {
        m19891a(i, i2);
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.f18800j = onClickListener;
        View view = this.f18799i;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    @Override // android.view.View
    public final void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f18799i.setEnabled(z);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener = this.f18800j;
        if (onClickListener != null && view == this.f18799i) {
            onClickListener.onClick(this);
        }
    }
}
