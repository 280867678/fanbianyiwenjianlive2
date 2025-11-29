package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AppCompatBackgroundHelper.java */
/* loaded from: classes.dex */
public class d {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final View f225a;

    /* renamed from: d  reason: collision with root package name */
    private d0 f228d;
    private d0 e;
    private d0 f;

    /* renamed from: c  reason: collision with root package name */
    private int f227c = -1;

    /* renamed from: b  reason: collision with root package name */
    private final f f226b = f.b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(@NonNull View view) {
        this.f225a = view;
    }

    private boolean d() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f228d != null : i == 21;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@Nullable AttributeSet attributeSet, int i) {
        f0 a2 = f0.a(this.f225a.getContext(), attributeSet, R.styleable.ViewBackgroundHelper, i, 0);
        View view = this.f225a;
        ViewCompat.a(view, view.getContext(), R.styleable.ViewBackgroundHelper, attributeSet, a2.e(), i, 0);
        try {
            if (a2.j(R.styleable.ViewBackgroundHelper_android_background)) {
                this.f227c = a2.g(R.styleable.ViewBackgroundHelper_android_background, -1);
                ColorStateList b2 = this.f226b.b(this.f225a.getContext(), this.f227c);
                if (b2 != null) {
                    a(b2);
                }
            }
            if (a2.j(R.styleable.ViewBackgroundHelper_backgroundTint)) {
                ViewCompat.a(this.f225a, a2.a(R.styleable.ViewBackgroundHelper_backgroundTint));
            }
            if (a2.j(R.styleable.ViewBackgroundHelper_backgroundTintMode)) {
                ViewCompat.a(this.f225a, p.a(a2.d(R.styleable.ViewBackgroundHelper_backgroundTintMode, -1), null));
            }
        } finally {
            a2.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(ColorStateList colorStateList) {
        if (this.e == null) {
            this.e = new d0();
        }
        d0 d0Var = this.e;
        d0Var.f229a = colorStateList;
        d0Var.f232d = true;
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode c() {
        d0 d0Var = this.e;
        if (d0Var != null) {
            return d0Var.f230b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList b() {
        d0 d0Var = this.e;
        if (d0Var != null) {
            return d0Var.f229a;
        }
        return null;
    }

    private boolean b(@NonNull Drawable drawable) {
        if (this.f == null) {
            this.f = new d0();
        }
        d0 d0Var = this.f;
        d0Var.a();
        ColorStateList o = ViewCompat.o(this.f225a);
        if (o != null) {
            d0Var.f232d = true;
            d0Var.f229a = o;
        }
        PorterDuff.Mode p = ViewCompat.p(this.f225a);
        if (p != null) {
            d0Var.f231c = true;
            d0Var.f230b = p;
        }
        if (!d0Var.f232d && !d0Var.f231c) {
            return false;
        }
        f.a(drawable, d0Var, this.f225a.getDrawableState());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i) {
        this.f227c = i;
        f fVar = this.f226b;
        a(fVar != null ? fVar.b(this.f225a.getContext(), i) : null);
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Drawable drawable) {
        this.f227c = -1;
        a((ColorStateList) null);
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(PorterDuff.Mode mode) {
        if (this.e == null) {
            this.e = new d0();
        }
        d0 d0Var = this.e;
        d0Var.f230b = mode;
        d0Var.f231c = true;
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        Drawable background = this.f225a.getBackground();
        if (background == null) {
            return;
        }
        if (!d() || !b(background)) {
            d0 d0Var = this.e;
            if (d0Var != null) {
                f.a(background, d0Var, this.f225a.getDrawableState());
                return;
            }
            d0 d0Var2 = this.f228d;
            if (d0Var2 != null) {
                f.a(background, d0Var2, this.f225a.getDrawableState());
            }
        }
    }

    void a(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f228d == null) {
                this.f228d = new d0();
            }
            d0 d0Var = this.f228d;
            d0Var.f229a = colorStateList;
            d0Var.f232d = true;
        } else {
            this.f228d = null;
        }
        a();
    }
}
