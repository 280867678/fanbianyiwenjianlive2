package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.CompoundButtonCompat;

/* renamed from: androidx.appcompat.widget.e */
/* loaded from: classes.dex */
class AppCompatCompoundButtonHelper {

    /* renamed from: a */
    private final CompoundButton f1576a;

    /* renamed from: b */
    private ColorStateList f1577b = null;

    /* renamed from: c */
    private PorterDuff.Mode f1578c = null;

    /* renamed from: d */
    private boolean f1579d = false;

    /* renamed from: e */
    private boolean f1580e = false;

    /* renamed from: f */
    private boolean f1581f;

    /* compiled from: AppCompatCompoundButtonHelper.java */
    /* renamed from: androidx.appcompat.widget.e$a */
    /* loaded from: classes.dex */
    interface AbstractC0250a {
        /* renamed from: a */
        void m37692a(Drawable drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatCompoundButtonHelper(CompoundButton compoundButton) {
        this.f1576a = compoundButton;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058 A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:3:0x000d, B:5:0x0015, B:7:0x001d, B:11:0x0031, B:13:0x0039, B:15:0x0041, B:16:0x0050, B:18:0x0058, B:19:0x0063, B:21:0x006b), top: B:28:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006b A[Catch: all -> 0x0080, TRY_LEAVE, TryCatch #0 {all -> 0x0080, blocks: (B:3:0x000d, B:5:0x0015, B:7:0x001d, B:11:0x0031, B:13:0x0039, B:15:0x0041, B:16:0x0050, B:18:0x0058, B:19:0x0063, B:21:0x006b), top: B:28:0x000d }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m37696a(android.util.AttributeSet r4, int r5) {
        /*
            r3 = this;
            android.widget.CompoundButton r0 = r3.f1576a
            android.content.Context r0 = r0.getContext()
            int[] r1 = androidx.appcompat.C0060R.styleable.CompoundButton
            r2 = 0
            android.content.res.TypedArray r4 = r0.obtainStyledAttributes(r4, r1, r5, r2)
            int r5 = androidx.appcompat.C0060R.styleable.CompoundButton_buttonCompat     // Catch: all -> 0x0080
            boolean r5 = r4.hasValue(r5)     // Catch: all -> 0x0080
            if (r5 == 0) goto L_0x002e
            int r5 = androidx.appcompat.C0060R.styleable.CompoundButton_buttonCompat     // Catch: all -> 0x0080
            int r5 = r4.getResourceId(r5, r2)     // Catch: all -> 0x0080
            if (r5 == 0) goto L_0x002e
            android.widget.CompoundButton r0 = r3.f1576a     // Catch: NotFoundException -> 0x002e, all -> 0x0080
            android.widget.CompoundButton r1 = r3.f1576a     // Catch: NotFoundException -> 0x002e, all -> 0x0080
            android.content.Context r1 = r1.getContext()     // Catch: NotFoundException -> 0x002e, all -> 0x0080
            android.graphics.drawable.Drawable r5 = androidx.appcompat.p009a.p010a.AppCompatResources.m38901b(r1, r5)     // Catch: NotFoundException -> 0x002e, all -> 0x0080
            r0.setButtonDrawable(r5)     // Catch: NotFoundException -> 0x002e, all -> 0x0080
            r5 = 1
            goto L_0x002f
        L_0x002e:
            r5 = 0
        L_0x002f:
            if (r5 != 0) goto L_0x0050
            int r5 = androidx.appcompat.C0060R.styleable.CompoundButton_android_button     // Catch: all -> 0x0080
            boolean r5 = r4.hasValue(r5)     // Catch: all -> 0x0080
            if (r5 == 0) goto L_0x0050
            int r5 = androidx.appcompat.C0060R.styleable.CompoundButton_android_button     // Catch: all -> 0x0080
            int r5 = r4.getResourceId(r5, r2)     // Catch: all -> 0x0080
            if (r5 == 0) goto L_0x0050
            android.widget.CompoundButton r0 = r3.f1576a     // Catch: all -> 0x0080
            android.widget.CompoundButton r1 = r3.f1576a     // Catch: all -> 0x0080
            android.content.Context r1 = r1.getContext()     // Catch: all -> 0x0080
            android.graphics.drawable.Drawable r5 = androidx.appcompat.p009a.p010a.AppCompatResources.m38901b(r1, r5)     // Catch: all -> 0x0080
            r0.setButtonDrawable(r5)     // Catch: all -> 0x0080
        L_0x0050:
            int r5 = androidx.appcompat.C0060R.styleable.CompoundButton_buttonTint     // Catch: all -> 0x0080
            boolean r5 = r4.hasValue(r5)     // Catch: all -> 0x0080
            if (r5 == 0) goto L_0x0063
            android.widget.CompoundButton r5 = r3.f1576a     // Catch: all -> 0x0080
            int r0 = androidx.appcompat.C0060R.styleable.CompoundButton_buttonTint     // Catch: all -> 0x0080
            android.content.res.ColorStateList r0 = r4.getColorStateList(r0)     // Catch: all -> 0x0080
            androidx.core.widget.CompoundButtonCompat.m34488a(r5, r0)     // Catch: all -> 0x0080
        L_0x0063:
            int r5 = androidx.appcompat.C0060R.styleable.CompoundButton_buttonTintMode     // Catch: all -> 0x0080
            boolean r5 = r4.hasValue(r5)     // Catch: all -> 0x0080
            if (r5 == 0) goto L_0x007c
            android.widget.CompoundButton r5 = r3.f1576a     // Catch: all -> 0x0080
            int r0 = androidx.appcompat.C0060R.styleable.CompoundButton_buttonTintMode     // Catch: all -> 0x0080
            r1 = -1
            int r0 = r4.getInt(r0, r1)     // Catch: all -> 0x0080
            r1 = 0
            android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.DrawableUtils.m37514a(r0, r1)     // Catch: all -> 0x0080
            androidx.core.widget.CompoundButtonCompat.m34487a(r5, r0)     // Catch: all -> 0x0080
        L_0x007c:
            r4.recycle()
            return
        L_0x0080:
            r5 = move-exception
            r4.recycle()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatCompoundButtonHelper.m37696a(android.util.AttributeSet, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37698a(ColorStateList colorStateList) {
        this.f1577b = colorStateList;
        this.f1579d = true;
        m37693d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ColorStateList m37700a() {
        return this.f1577b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37697a(@Nullable PorterDuff.Mode mode) {
        this.f1578c = mode;
        this.f1580e = true;
        m37693d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public PorterDuff.Mode m37695b() {
        return this.f1578c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m37694c() {
        if (this.f1581f) {
            this.f1581f = false;
            return;
        }
        this.f1581f = true;
        m37693d();
    }

    /* renamed from: d */
    void m37693d() {
        Drawable c = CompoundButtonCompat.m34485c(this.f1576a);
        if (c == null) {
            return;
        }
        if (this.f1579d || this.f1580e) {
            Drawable mutate = DrawableCompat.m35677g(c).mutate();
            if (this.f1579d) {
                DrawableCompat.m35688a(mutate, this.f1577b);
            }
            if (this.f1580e) {
                DrawableCompat.m35685a(mutate, this.f1578c);
            }
            if (mutate.isStateful()) {
                mutate.setState(this.f1576a.getDrawableState());
            }
            this.f1576a.setButtonDrawable(mutate);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m37699a(int i) {
        Drawable c;
        return (Build.VERSION.SDK_INT >= 17 || (c = CompoundButtonCompat.m34485c(this.f1576a)) == null) ? i : i + c.getIntrinsicWidth();
    }
}
