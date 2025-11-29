package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.a;
import androidx.core.widget.c;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AppCompatCompoundButtonHelper.java */
/* loaded from: classes.dex */
public class e {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CompoundButton f233a;

    /* renamed from: b  reason: collision with root package name */
    private ColorStateList f234b = null;

    /* renamed from: c  reason: collision with root package name */
    private PorterDuff.Mode f235c = null;

    /* renamed from: d  reason: collision with root package name */
    private boolean f236d = false;
    private boolean e = false;
    private boolean f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(@NonNull CompoundButton compoundButton) {
        this.f233a = compoundButton;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006a A[Catch: all -> 0x0092, TryCatch #0 {all -> 0x0092, blocks: (B:3:0x001f, B:5:0x0027, B:7:0x002f, B:11:0x0043, B:13:0x004b, B:15:0x0053, B:16:0x0062, B:18:0x006a, B:19:0x0075, B:21:0x007d), top: B:28:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007d A[Catch: all -> 0x0092, TRY_LEAVE, TryCatch #0 {all -> 0x0092, blocks: (B:3:0x001f, B:5:0x0027, B:7:0x002f, B:11:0x0043, B:13:0x004b, B:15:0x0053, B:16:0x0062, B:18:0x006a, B:19:0x0075, B:21:0x007d), top: B:28:0x001f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(@androidx.annotation.Nullable android.util.AttributeSet r11, int r12) {
        /*
            r10 = this;
            android.widget.CompoundButton r0 = r10.f233a
            android.content.Context r0 = r0.getContext()
            int[] r1 = androidx.appcompat.R.styleable.CompoundButton
            r2 = 0
            androidx.appcompat.widget.f0 r0 = androidx.appcompat.widget.f0.a(r0, r11, r1, r12, r2)
            android.widget.CompoundButton r3 = r10.f233a
            android.content.Context r4 = r3.getContext()
            int[] r5 = androidx.appcompat.R.styleable.CompoundButton
            android.content.res.TypedArray r7 = r0.e()
            r9 = 0
            r6 = r11
            r8 = r12
            androidx.core.view.ViewCompat.a(r3, r4, r5, r6, r7, r8, r9)
            int r11 = androidx.appcompat.R.styleable.CompoundButton_buttonCompat     // Catch: all -> 0x0092
            boolean r11 = r0.j(r11)     // Catch: all -> 0x0092
            if (r11 == 0) goto L_0x0040
            int r11 = androidx.appcompat.R.styleable.CompoundButton_buttonCompat     // Catch: all -> 0x0092
            int r11 = r0.g(r11, r2)     // Catch: all -> 0x0092
            if (r11 == 0) goto L_0x0040
            android.widget.CompoundButton r12 = r10.f233a     // Catch: NotFoundException -> 0x0040, all -> 0x0092
            android.widget.CompoundButton r1 = r10.f233a     // Catch: NotFoundException -> 0x0040, all -> 0x0092
            android.content.Context r1 = r1.getContext()     // Catch: NotFoundException -> 0x0040, all -> 0x0092
            android.graphics.drawable.Drawable r11 = androidx.appcompat.a.a.a.c(r1, r11)     // Catch: NotFoundException -> 0x0040, all -> 0x0092
            r12.setButtonDrawable(r11)     // Catch: NotFoundException -> 0x0040, all -> 0x0092
            r11 = 1
            goto L_0x0041
        L_0x0040:
            r11 = 0
        L_0x0041:
            if (r11 != 0) goto L_0x0062
            int r11 = androidx.appcompat.R.styleable.CompoundButton_android_button     // Catch: all -> 0x0092
            boolean r11 = r0.j(r11)     // Catch: all -> 0x0092
            if (r11 == 0) goto L_0x0062
            int r11 = androidx.appcompat.R.styleable.CompoundButton_android_button     // Catch: all -> 0x0092
            int r11 = r0.g(r11, r2)     // Catch: all -> 0x0092
            if (r11 == 0) goto L_0x0062
            android.widget.CompoundButton r12 = r10.f233a     // Catch: all -> 0x0092
            android.widget.CompoundButton r1 = r10.f233a     // Catch: all -> 0x0092
            android.content.Context r1 = r1.getContext()     // Catch: all -> 0x0092
            android.graphics.drawable.Drawable r11 = androidx.appcompat.a.a.a.c(r1, r11)     // Catch: all -> 0x0092
            r12.setButtonDrawable(r11)     // Catch: all -> 0x0092
        L_0x0062:
            int r11 = androidx.appcompat.R.styleable.CompoundButton_buttonTint     // Catch: all -> 0x0092
            boolean r11 = r0.j(r11)     // Catch: all -> 0x0092
            if (r11 == 0) goto L_0x0075
            android.widget.CompoundButton r11 = r10.f233a     // Catch: all -> 0x0092
            int r12 = androidx.appcompat.R.styleable.CompoundButton_buttonTint     // Catch: all -> 0x0092
            android.content.res.ColorStateList r12 = r0.a(r12)     // Catch: all -> 0x0092
            androidx.core.widget.c.a(r11, r12)     // Catch: all -> 0x0092
        L_0x0075:
            int r11 = androidx.appcompat.R.styleable.CompoundButton_buttonTintMode     // Catch: all -> 0x0092
            boolean r11 = r0.j(r11)     // Catch: all -> 0x0092
            if (r11 == 0) goto L_0x008e
            android.widget.CompoundButton r11 = r10.f233a     // Catch: all -> 0x0092
            int r12 = androidx.appcompat.R.styleable.CompoundButton_buttonTintMode     // Catch: all -> 0x0092
            r1 = -1
            int r12 = r0.d(r12, r1)     // Catch: all -> 0x0092
            r1 = 0
            android.graphics.PorterDuff$Mode r12 = androidx.appcompat.widget.p.a(r12, r1)     // Catch: all -> 0x0092
            androidx.core.widget.c.a(r11, r12)     // Catch: all -> 0x0092
        L_0x008e:
            r0.g()
            return
        L_0x0092:
            r11 = move-exception
            r0.g()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.e.a(android.util.AttributeSet, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList b() {
        return this.f234b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode c() {
        return this.f235c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d() {
        if (this.f) {
            this.f = false;
            return;
        }
        this.f = true;
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ColorStateList colorStateList) {
        this.f234b = colorStateList;
        this.f236d = true;
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@Nullable PorterDuff.Mode mode) {
        this.f235c = mode;
        this.e = true;
        a();
    }

    void a() {
        Drawable a2 = c.a(this.f233a);
        if (a2 == null) {
            return;
        }
        if (this.f236d || this.e) {
            Drawable mutate = a.i(a2).mutate();
            if (this.f236d) {
                a.a(mutate, this.f234b);
            }
            if (this.e) {
                a.a(mutate, this.f235c);
            }
            if (mutate.isStateful()) {
                mutate.setState(this.f233a.getDrawableState());
            }
            this.f233a.setButtonDrawable(mutate);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(int i) {
        Drawable a2;
        return (Build.VERSION.SDK_INT >= 17 || (a2 = c.a(this.f233a)) == null) ? i : i + a2.getIntrinsicWidth();
    }
}
