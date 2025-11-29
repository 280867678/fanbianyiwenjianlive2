package com.google.android.gms.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.base.C2903R;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.C3162ad;
import com.google.android.gms.common.internal.SignInButtonImpl;
import com.google.android.gms.dynamic.RemoteCreator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class SignInButton extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    public static final int f20817a = 0;

    /* renamed from: b */
    public static final int f20818b = 1;

    /* renamed from: c */
    public static final int f20819c = 2;

    /* renamed from: d */
    public static final int f20820d = 0;

    /* renamed from: e */
    public static final int f20821e = 1;

    /* renamed from: f */
    public static final int f20822f = 2;

    /* renamed from: g */
    private int f20823g;

    /* renamed from: h */
    private int f20824h;

    /* renamed from: i */
    private View f20825i;

    /* renamed from: j */
    private View.OnClickListener f20826j;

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
        this.f20826j = null;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C2903R.styleable.SignInButton, 0, 0);
        try {
            this.f20823g = obtainStyledAttributes.getInt(C2903R.styleable.SignInButton_buttonSize, 0);
            this.f20824h = obtainStyledAttributes.getInt(C2903R.styleable.SignInButton_colorScheme, 2);
            obtainStyledAttributes.recycle();
            m22476a(this.f20823g, this.f20824h);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void setSize(int i) {
        m22476a(i, this.f20824h);
    }

    public final void setColorScheme(int i) {
        m22476a(this.f20823g, i);
    }

    @Deprecated
    public final void setScopes(Scope[] scopeArr) {
        m22476a(this.f20823g, this.f20824h);
    }

    /* renamed from: a */
    public final void m22476a(int i, int i2) {
        this.f20823g = i;
        this.f20824h = i2;
        Context context = getContext();
        View view = this.f20825i;
        if (view != null) {
            removeView(view);
        }
        try {
            this.f20825i = C3162ad.m21623a(context, this.f20823g, this.f20824h);
        } catch (RemoteCreator.RemoteCreatorException unused) {
            Log.w("SignInButton", "Sign in button not found, using placeholder instead");
            int i3 = this.f20823g;
            int i4 = this.f20824h;
            SignInButtonImpl signInButtonImpl = new SignInButtonImpl(context);
            signInButtonImpl.m21645a(context.getResources(), i3, i4);
            this.f20825i = signInButtonImpl;
        }
        addView(this.f20825i);
        this.f20825i.setEnabled(isEnabled());
        this.f20825i.setOnClickListener(this);
    }

    @Deprecated
    /* renamed from: a */
    public final void m22475a(int i, int i2, Scope[] scopeArr) {
        m22476a(i, i2);
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.f20826j = onClickListener;
        View view = this.f20825i;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    @Override // android.view.View
    public final void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f20825i.setEnabled(z);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener = this.f20826j;
        if (onClickListener != null && view == this.f20825i) {
            onClickListener.onClick(this);
        }
    }
}
