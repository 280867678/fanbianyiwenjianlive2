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

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.e */
/* loaded from: classes.dex */
public class AppCompatCompoundButtonHelper {
    @NonNull

    /* renamed from: a */
    private final CompoundButton f1570a;

    /* renamed from: b */
    private ColorStateList f1571b = null;

    /* renamed from: c */
    private PorterDuff.Mode f1572c = null;

    /* renamed from: d */
    private boolean f1573d = false;

    /* renamed from: e */
    private boolean f1574e = false;

    /* renamed from: f */
    private boolean f1575f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatCompoundButtonHelper(@NonNull CompoundButton compoundButton) {
        this.f1570a = compoundButton;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006a A[Catch: all -> 0x0092, TryCatch #0 {all -> 0x0092, blocks: (B:3:0x001f, B:5:0x0027, B:7:0x002f, B:11:0x0043, B:13:0x004b, B:15:0x0053, B:16:0x0062, B:18:0x006a, B:19:0x0075, B:21:0x007d), top: B:28:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007d A[Catch: all -> 0x0092, TRY_LEAVE, TryCatch #0 {all -> 0x0092, blocks: (B:3:0x001f, B:5:0x0027, B:7:0x002f, B:11:0x0043, B:13:0x004b, B:15:0x0053, B:16:0x0062, B:18:0x006a, B:19:0x0075, B:21:0x007d), top: B:28:0x001f }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m42616a(@androidx.annotation.Nullable android.util.AttributeSet r11, int r12) {
        /*
            r10 = this;
            android.widget.CompoundButton r0 = r10.f1570a
            android.content.Context r0 = r0.getContext()
            int[] r1 = androidx.appcompat.C0060R.styleable.CompoundButton
            r2 = 0
            androidx.appcompat.widget.af r0 = androidx.appcompat.widget.TintTypedArray.m42708a(r0, r11, r1, r12, r2)
            android.widget.CompoundButton r3 = r10.f1570a
            android.content.Context r4 = r3.getContext()
            int[] r5 = androidx.appcompat.C0060R.styleable.CompoundButton
            android.content.res.TypedArray r7 = r0.m42719a()
            r9 = 0
            r6 = r11
            r8 = r12
            androidx.core.view.ViewCompat.m39072a(r3, r4, r5, r6, r7, r8, r9)
            int r11 = androidx.appcompat.C0060R.styleable.CompoundButton_buttonCompat     // Catch: all -> 0x0092
            boolean r11 = r0.m42686j(r11)     // Catch: all -> 0x0092
            if (r11 == 0) goto L_0x0040
            int r11 = androidx.appcompat.C0060R.styleable.CompoundButton_buttonCompat     // Catch: all -> 0x0092
            int r11 = r0.m42689g(r11, r2)     // Catch: all -> 0x0092
            if (r11 == 0) goto L_0x0040
            android.widget.CompoundButton r12 = r10.f1570a     // Catch: NotFoundException -> 0x0040, all -> 0x0092
            android.widget.CompoundButton r1 = r10.f1570a     // Catch: NotFoundException -> 0x0040, all -> 0x0092
            android.content.Context r1 = r1.getContext()     // Catch: NotFoundException -> 0x0040, all -> 0x0092
            android.graphics.drawable.Drawable r11 = androidx.appcompat.p009a.p010a.AppCompatResources.m43834b(r1, r11)     // Catch: NotFoundException -> 0x0040, all -> 0x0092
            r12.setButtonDrawable(r11)     // Catch: NotFoundException -> 0x0040, all -> 0x0092
            r11 = 1
            goto L_0x0041
        L_0x0040:
            r11 = 0
        L_0x0041:
            if (r11 != 0) goto L_0x0062
            int r11 = androidx.appcompat.C0060R.styleable.CompoundButton_android_button     // Catch: all -> 0x0092
            boolean r11 = r0.m42686j(r11)     // Catch: all -> 0x0092
            if (r11 == 0) goto L_0x0062
            int r11 = androidx.appcompat.C0060R.styleable.CompoundButton_android_button     // Catch: all -> 0x0092
            int r11 = r0.m42689g(r11, r2)     // Catch: all -> 0x0092
            if (r11 == 0) goto L_0x0062
            android.widget.CompoundButton r12 = r10.f1570a     // Catch: all -> 0x0092
            android.widget.CompoundButton r1 = r10.f1570a     // Catch: all -> 0x0092
            android.content.Context r1 = r1.getContext()     // Catch: all -> 0x0092
            android.graphics.drawable.Drawable r11 = androidx.appcompat.p009a.p010a.AppCompatResources.m43834b(r1, r11)     // Catch: all -> 0x0092
            r12.setButtonDrawable(r11)     // Catch: all -> 0x0092
        L_0x0062:
            int r11 = androidx.appcompat.C0060R.styleable.CompoundButton_buttonTint     // Catch: all -> 0x0092
            boolean r11 = r0.m42686j(r11)     // Catch: all -> 0x0092
            if (r11 == 0) goto L_0x0075
            android.widget.CompoundButton r11 = r10.f1570a     // Catch: all -> 0x0092
            int r12 = androidx.appcompat.C0060R.styleable.CompoundButton_buttonTint     // Catch: all -> 0x0092
            android.content.res.ColorStateList r12 = r0.m42690g(r12)     // Catch: all -> 0x0092
            androidx.core.widget.CompoundButtonCompat.m38192a(r11, r12)     // Catch: all -> 0x0092
        L_0x0075:
            int r11 = androidx.appcompat.C0060R.styleable.CompoundButton_buttonTintMode     // Catch: all -> 0x0092
            boolean r11 = r0.m42686j(r11)     // Catch: all -> 0x0092
            if (r11 == 0) goto L_0x008e
            android.widget.CompoundButton r11 = r10.f1570a     // Catch: all -> 0x0092
            int r12 = androidx.appcompat.C0060R.styleable.CompoundButton_buttonTintMode     // Catch: all -> 0x0092
            r1 = -1
            int r12 = r0.m42716a(r12, r1)     // Catch: all -> 0x0092
            r1 = 0
            android.graphics.PorterDuff$Mode r12 = androidx.appcompat.widget.DrawableUtils.m42434a(r12, r1)     // Catch: all -> 0x0092
            androidx.core.widget.CompoundButtonCompat.m38191a(r11, r12)     // Catch: all -> 0x0092
        L_0x008e:
            r0.m42694f()
            return
        L_0x0092:
            r11 = move-exception
            r0.m42694f()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatCompoundButtonHelper.m42616a(android.util.AttributeSet, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42618a(ColorStateList colorStateList) {
        this.f1571b = colorStateList;
        this.f1573d = true;
        m42613d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ColorStateList m42620a() {
        return this.f1571b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42617a(@Nullable PorterDuff.Mode mode) {
        this.f1572c = mode;
        this.f1574e = true;
        m42613d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public PorterDuff.Mode m42615b() {
        return this.f1572c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m42614c() {
        if (this.f1575f) {
            this.f1575f = false;
            return;
        }
        this.f1575f = true;
        m42613d();
    }

    /* renamed from: d */
    void m42613d() {
        Drawable c = CompoundButtonCompat.m38189c(this.f1570a);
        if (c == null) {
            return;
        }
        if (this.f1573d || this.f1574e) {
            Drawable mutate = DrawableCompat.m39476g(c).mutate();
            if (this.f1573d) {
                DrawableCompat.m39487a(mutate, this.f1571b);
            }
            if (this.f1574e) {
                DrawableCompat.m39484a(mutate, this.f1572c);
            }
            if (mutate.isStateful()) {
                mutate.setState(this.f1570a.getDrawableState());
            }
            this.f1570a.setButtonDrawable(mutate);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m42619a(int i) {
        Drawable c;
        return (Build.VERSION.SDK_INT >= 17 || (c = CompoundButtonCompat.m38189c(this.f1570a)) == null) ? i : i + c.getIntrinsicWidth();
    }
}
