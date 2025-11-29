package tencent.p488p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import tencent.p271i.C2348b;
import tencent.p333k.AppCompatResources;
import tencent.p458o0.ViewCompat;

/* renamed from: tencent.p.h */
/* loaded from: classes.dex */
public class AppCompatImageHelper {

    /* renamed from: a */
    public final ImageView f16718a;

    /* renamed from: b */
    public TintInfo f16719b;

    public AppCompatImageHelper(ImageView imageView) {
        this.f16718a = imageView;
    }

    /* renamed from: a */
    public void m5182a() {
        TintInfo i0Var;
        Drawable drawable = this.f16718a.getDrawable();
        if (drawable != null) {
            int[] iArr = DrawableUtils.f16796a;
        }
        if (drawable != null && (i0Var = this.f16719b) != null) {
            AppCompatDrawableManager.m5188f(drawable, i0Var, this.f16718a.getDrawableState());
        }
    }

    /* renamed from: b */
    public void m5181b(AttributeSet attributeSet, int i) {
        int m;
        Context context = this.f16718a.getContext();
        int[] iArr = C2348b.f10446g;
        TintTypedArray r = TintTypedArray.m5157r(context, attributeSet, iArr, i, 0);
        ImageView imageView = this.f16718a;
        ViewCompat.m6523p(imageView, imageView.getContext(), iArr, attributeSet, r.f16731b, i, 0);
        try {
            Drawable drawable = this.f16718a.getDrawable();
            if (!(drawable != null || (m = r.m5162m(1, -1)) == -1 || (drawable = AppCompatResources.m7561a(this.f16718a.getContext(), m)) == null)) {
                this.f16718a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                int[] iArr2 = DrawableUtils.f16796a;
            }
            if (r.m5159p(2)) {
                this.f16718a.setImageTintList(r.m5172c(2));
            }
            if (r.m5159p(3)) {
                this.f16718a.setImageTintMode(DrawableUtils.m5081c(r.m5165j(3, -1), null));
            }
            r.f16731b.recycle();
        } catch (Throwable th) {
            r.f16731b.recycle();
            throw th;
        }
    }

    /* renamed from: c */
    public void m5180c(int i) {
        if (i != 0) {
            Drawable a = AppCompatResources.m7561a(this.f16718a.getContext(), i);
            if (a != null) {
                int[] iArr = DrawableUtils.f16796a;
            }
            this.f16718a.setImageDrawable(a);
        } else {
            this.f16718a.setImageDrawable(null);
        }
        m5182a();
    }

    /* renamed from: d */
    public void m5179d(ColorStateList colorStateList) {
        if (this.f16719b == null) {
            this.f16719b = new TintInfo();
        }
        TintInfo i0Var = this.f16719b;
        i0Var.f16722a = colorStateList;
        i0Var.f16725d = true;
        m5182a();
    }

    /* renamed from: e */
    public void m5178e(PorterDuff.Mode mode) {
        if (this.f16719b == null) {
            this.f16719b = new TintInfo();
        }
        TintInfo i0Var = this.f16719b;
        i0Var.f16723b = mode;
        i0Var.f16724c = true;
        m5182a();
    }
}
