package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.CompoundButtonCompat;

/* loaded from: classes.dex */
public class AppCompatCompoundButtonHelper {
    @NonNull

    /* renamed from: a */
    public final CompoundButton f955a;

    /* renamed from: b */
    public ColorStateList f956b = null;

    /* renamed from: c */
    public PorterDuff.Mode f957c = null;

    /* renamed from: d */
    public boolean f958d = false;

    /* renamed from: e */
    public boolean f959e = false;

    /* renamed from: f */
    public boolean f960f;

    public AppCompatCompoundButtonHelper(@NonNull CompoundButton compoundButton) {
        this.f955a = compoundButton;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006a A[Catch: all -> 0x0092, TryCatch #0 {all -> 0x0092, blocks: (B:3:0x001f, B:5:0x0027, B:7:0x002f, B:11:0x0043, B:13:0x004b, B:15:0x0053, B:16:0x0062, B:18:0x006a, B:19:0x0075, B:21:0x007d), top: B:28:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007d A[Catch: all -> 0x0092, TRY_LEAVE, TryCatch #0 {all -> 0x0092, blocks: (B:3:0x001f, B:5:0x0027, B:7:0x002f, B:11:0x0043, B:13:0x004b, B:15:0x0053, B:16:0x0062, B:18:0x006a, B:19:0x0075, B:21:0x007d), top: B:28:0x001f }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m42065a(@androidx.annotation.Nullable android.util.AttributeSet r11, int r12) {
        /*
            r10 = this;
            android.widget.CompoundButton r0 = r10.f955a
            android.content.Context r0 = r0.getContext()
            int[] r1 = androidx.appcompat.C0072R.styleable.CompoundButton
            r2 = 0
            androidx.appcompat.widget.TintTypedArray r0 = androidx.appcompat.widget.TintTypedArray.m41679a(r0, r11, r1, r12, r2)
            android.widget.CompoundButton r3 = r10.f955a
            android.content.Context r4 = r3.getContext()
            int[] r5 = androidx.appcompat.C0072R.styleable.CompoundButton
            android.content.res.TypedArray r7 = r0.m41687a()
            r9 = 0
            r6 = r11
            r8 = r12
            androidx.core.view.ViewCompat.m39649a(r3, r4, r5, r6, r7, r8, r9)
            int r11 = androidx.appcompat.C0072R.styleable.CompoundButton_buttonCompat     // Catch: java.lang.Throwable -> L92
            boolean r11 = r0.m41666g(r11)     // Catch: java.lang.Throwable -> L92
            if (r11 == 0) goto L40
            int r11 = androidx.appcompat.C0072R.styleable.CompoundButton_buttonCompat     // Catch: java.lang.Throwable -> L92
            int r11 = r0.m41665g(r11, r2)     // Catch: java.lang.Throwable -> L92
            if (r11 == 0) goto L40
            android.widget.CompoundButton r12 = r10.f955a     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Throwable -> L92
            android.widget.CompoundButton r1 = r10.f955a     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Throwable -> L92
            android.content.Context r1 = r1.getContext()     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Throwable -> L92
            android.graphics.drawable.Drawable r11 = androidx.appcompat.content.res.AppCompatResources.m42475c(r1, r11)     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Throwable -> L92
            r12.setButtonDrawable(r11)     // Catch: android.content.res.Resources.NotFoundException -> L40 java.lang.Throwable -> L92
            r11 = 1
            goto L41
        L40:
            r11 = 0
        L41:
            if (r11 != 0) goto L62
            int r11 = androidx.appcompat.C0072R.styleable.CompoundButton_android_button     // Catch: java.lang.Throwable -> L92
            boolean r11 = r0.m41666g(r11)     // Catch: java.lang.Throwable -> L92
            if (r11 == 0) goto L62
            int r11 = androidx.appcompat.C0072R.styleable.CompoundButton_android_button     // Catch: java.lang.Throwable -> L92
            int r11 = r0.m41665g(r11, r2)     // Catch: java.lang.Throwable -> L92
            if (r11 == 0) goto L62
            android.widget.CompoundButton r12 = r10.f955a     // Catch: java.lang.Throwable -> L92
            android.widget.CompoundButton r1 = r10.f955a     // Catch: java.lang.Throwable -> L92
            android.content.Context r1 = r1.getContext()     // Catch: java.lang.Throwable -> L92
            android.graphics.drawable.Drawable r11 = androidx.appcompat.content.res.AppCompatResources.m42475c(r1, r11)     // Catch: java.lang.Throwable -> L92
            r12.setButtonDrawable(r11)     // Catch: java.lang.Throwable -> L92
        L62:
            int r11 = androidx.appcompat.C0072R.styleable.CompoundButton_buttonTint     // Catch: java.lang.Throwable -> L92
            boolean r11 = r0.m41666g(r11)     // Catch: java.lang.Throwable -> L92
            if (r11 == 0) goto L75
            android.widget.CompoundButton r11 = r10.f955a     // Catch: java.lang.Throwable -> L92
            int r12 = androidx.appcompat.C0072R.styleable.CompoundButton_buttonTint     // Catch: java.lang.Throwable -> L92
            android.content.res.ColorStateList r12 = r0.m41686a(r12)     // Catch: java.lang.Throwable -> L92
            androidx.core.widget.CompoundButtonCompat.m39264a(r11, r12)     // Catch: java.lang.Throwable -> L92
        L75:
            int r11 = androidx.appcompat.C0072R.styleable.CompoundButton_buttonTintMode     // Catch: java.lang.Throwable -> L92
            boolean r11 = r0.m41666g(r11)     // Catch: java.lang.Throwable -> L92
            if (r11 == 0) goto L8e
            android.widget.CompoundButton r11 = r10.f955a     // Catch: java.lang.Throwable -> L92
            int r12 = androidx.appcompat.C0072R.styleable.CompoundButton_buttonTintMode     // Catch: java.lang.Throwable -> L92
            r1 = -1
            int r12 = r0.m41671d(r12, r1)     // Catch: java.lang.Throwable -> L92
            r1 = 0
            android.graphics.PorterDuff$Mode r12 = androidx.appcompat.widget.DrawableUtils.m41920a(r12, r1)     // Catch: java.lang.Throwable -> L92
            androidx.core.widget.CompoundButtonCompat.m39263a(r11, r12)     // Catch: java.lang.Throwable -> L92
        L8e:
            r0.m41678b()
            return
        L92:
            r11 = move-exception
            r0.m41678b()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatCompoundButtonHelper.m42065a(android.util.AttributeSet, int):void");
    }

    /* renamed from: b */
    public ColorStateList m42064b() {
        return this.f956b;
    }

    /* renamed from: c */
    public PorterDuff.Mode m42063c() {
        return this.f957c;
    }

    /* renamed from: d */
    public void m42062d() {
        if (this.f960f) {
            this.f960f = false;
            return;
        }
        this.f960f = true;
        m42069a();
    }

    /* renamed from: a */
    public void m42067a(ColorStateList colorStateList) {
        this.f956b = colorStateList;
        this.f958d = true;
        m42069a();
    }

    /* renamed from: a */
    public void m42066a(@Nullable PorterDuff.Mode mode) {
        this.f957c = mode;
        this.f959e = true;
        m42069a();
    }

    /* renamed from: a */
    public void m42069a() {
        Drawable a = CompoundButtonCompat.m39265a(this.f955a);
        if (a == null) {
            return;
        }
        if (this.f958d || this.f959e) {
            Drawable mutate = DrawableCompat.m39953i(a).mutate();
            if (this.f958d) {
                DrawableCompat.m39966a(mutate, this.f956b);
            }
            if (this.f959e) {
                DrawableCompat.m39963a(mutate, this.f957c);
            }
            if (mutate.isStateful()) {
                mutate.setState(this.f955a.getDrawableState());
            }
            this.f955a.setButtonDrawable(mutate);
        }
    }

    /* renamed from: a */
    public int m42068a(int i) {
        Drawable a;
        return (Build.VERSION.SDK_INT >= 17 || (a = CompoundButtonCompat.m39265a(this.f955a)) == null) ? i : i + a.getIntrinsicWidth();
    }
}
