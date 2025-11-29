package tencent.p488p;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;

/* renamed from: tencent.p.f */
/* loaded from: classes.dex */
public class AppCompatCompoundButtonHelper {

    /* renamed from: a */
    public final CompoundButton f16696a;

    /* renamed from: b */
    public ColorStateList f16697b = null;

    /* renamed from: c */
    public PorterDuff.Mode f16698c = null;

    /* renamed from: d */
    public boolean f16699d = false;

    /* renamed from: e */
    public boolean f16700e = false;

    /* renamed from: f */
    public boolean f16701f;

    public AppCompatCompoundButtonHelper(CompoundButton compoundButton) {
        this.f16696a = compoundButton;
    }

    /* renamed from: a */
    public void m5199a() {
        Drawable buttonDrawable = this.f16696a.getButtonDrawable();
        if (buttonDrawable == null) {
            return;
        }
        if (this.f16699d || this.f16700e) {
            Drawable mutate = buttonDrawable.mutate();
            if (this.f16699d) {
                mutate.setTintList(this.f16697b);
            }
            if (this.f16700e) {
                mutate.setTintMode(this.f16698c);
            }
            if (mutate.isStateful()) {
                mutate.setState(this.f16696a.getDrawableState());
            }
            this.f16696a.setButtonDrawable(mutate);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0059 A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:3:0x001c, B:5:0x0022, B:7:0x0028, B:10:0x0039, B:12:0x003f, B:14:0x0045, B:15:0x0052, B:17:0x0059, B:20:0x0065, B:22:0x006c), top: B:30:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006c A[Catch: all -> 0x0063, TRY_LEAVE, TryCatch #1 {all -> 0x0063, blocks: (B:3:0x001c, B:5:0x0022, B:7:0x0028, B:10:0x0039, B:12:0x003f, B:14:0x0045, B:15:0x0052, B:17:0x0059, B:20:0x0065, B:22:0x006c), top: B:30:0x001c }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m5198b(android.util.AttributeSet r10, int r11) {
        /*
            r9 = this;
            android.widget.CompoundButton r0 = r9.f16696a
            android.content.Context r0 = r0.getContext()
            int[] r3 = tencent.p271i.C2348b.f10452m
            r8 = 0
            tencent.p.k0 r0 = tencent.p488p.TintTypedArray.m5157r(r0, r10, r3, r11, r8)
            android.widget.CompoundButton r1 = r9.f16696a
            android.content.Context r2 = r1.getContext()
            android.content.res.TypedArray r5 = r0.f16731b
            r7 = 0
            r4 = r10
            r6 = r11
            tencent.p458o0.ViewCompat.m6523p(r1, r2, r3, r4, r5, r6, r7)
            r10 = 1
            boolean r11 = r0.m5159p(r10)     // Catch: java.lang.Throwable -> L63
            if (r11 == 0) goto L36
            int r11 = r0.m5162m(r10, r8)     // Catch: java.lang.Throwable -> L63
            if (r11 == 0) goto L36
            android.widget.CompoundButton r1 = r9.f16696a     // Catch: android.content.res.Resources.NotFoundException -> L36 java.lang.Throwable -> L63
            android.content.Context r2 = r1.getContext()     // Catch: android.content.res.Resources.NotFoundException -> L36 java.lang.Throwable -> L63
            android.graphics.drawable.Drawable r11 = tencent.p333k.AppCompatResources.m7561a(r2, r11)     // Catch: android.content.res.Resources.NotFoundException -> L36 java.lang.Throwable -> L63
            r1.setButtonDrawable(r11)     // Catch: android.content.res.Resources.NotFoundException -> L36 java.lang.Throwable -> L63
            goto L37
        L36:
            r10 = r8
        L37:
            if (r10 != 0) goto L52
            boolean r10 = r0.m5159p(r8)     // Catch: java.lang.Throwable -> L63
            if (r10 == 0) goto L52
            int r10 = r0.m5162m(r8, r8)     // Catch: java.lang.Throwable -> L63
            if (r10 == 0) goto L52
            android.widget.CompoundButton r11 = r9.f16696a     // Catch: java.lang.Throwable -> L63
            android.content.Context r1 = r11.getContext()     // Catch: java.lang.Throwable -> L63
            android.graphics.drawable.Drawable r10 = tencent.p333k.AppCompatResources.m7561a(r1, r10)     // Catch: java.lang.Throwable -> L63
            r11.setButtonDrawable(r10)     // Catch: java.lang.Throwable -> L63
        L52:
            r10 = 2
            boolean r11 = r0.m5159p(r10)     // Catch: java.lang.Throwable -> L63
            if (r11 == 0) goto L65
            android.widget.CompoundButton r11 = r9.f16696a     // Catch: java.lang.Throwable -> L63
            android.content.res.ColorStateList r10 = r0.m5172c(r10)     // Catch: java.lang.Throwable -> L63
            r11.setButtonTintList(r10)     // Catch: java.lang.Throwable -> L63
            goto L65
        L63:
            r10 = move-exception
            goto L81
        L65:
            r10 = 3
            boolean r11 = r0.m5159p(r10)     // Catch: java.lang.Throwable -> L63
            if (r11 == 0) goto L7b
            android.widget.CompoundButton r11 = r9.f16696a     // Catch: java.lang.Throwable -> L63
            r1 = -1
            int r10 = r0.m5165j(r10, r1)     // Catch: java.lang.Throwable -> L63
            r1 = 0
            android.graphics.PorterDuff$Mode r10 = tencent.p488p.DrawableUtils.m5081c(r10, r1)     // Catch: java.lang.Throwable -> L63
            r11.setButtonTintMode(r10)     // Catch: java.lang.Throwable -> L63
        L7b:
            android.content.res.TypedArray r10 = r0.f16731b
            r10.recycle()
            return
        L81:
            android.content.res.TypedArray r11 = r0.f16731b
            r11.recycle()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p488p.AppCompatCompoundButtonHelper.m5198b(android.util.AttributeSet, int):void");
    }
}
