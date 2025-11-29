package tencent.p187f8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p458o0.ViewCompat;
import tencent.p559r8.AbsoluteCornerSize;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.f8.b */
/* loaded from: classes.dex */
public final class CalendarItemStyle {

    /* renamed from: a */
    public final Rect f9052a;

    /* renamed from: b */
    public final ColorStateList f9053b;

    /* renamed from: c */
    public final ColorStateList f9054c;

    /* renamed from: d */
    public final ColorStateList f9055d;

    /* renamed from: e */
    public final int f9056e;

    /* renamed from: f */
    public final ShapeAppearanceModel f9057f;

    public CalendarItemStyle(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, ShapeAppearanceModel lVar, Rect rect) {
        AppOpsManagerCompat.m9004d(rect.left);
        AppOpsManagerCompat.m9004d(rect.top);
        AppOpsManagerCompat.m9004d(rect.right);
        AppOpsManagerCompat.m9004d(rect.bottom);
        this.f9052a = rect;
        this.f9053b = colorStateList2;
        this.f9054c = colorStateList;
        this.f9055d = colorStateList3;
        this.f9056e = i;
        this.f9057f = lVar;
    }

    /* renamed from: a */
    public static CalendarItemStyle m8648a(Context context, int i) {
        if (i != 0) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, C5582a.f21212B);
            Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(0, 0), obtainStyledAttributes.getDimensionPixelOffset(2, 0), obtainStyledAttributes.getDimensionPixelOffset(1, 0), obtainStyledAttributes.getDimensionPixelOffset(3, 0));
            ColorStateList M = AnimatorSetCompat.m2368M(context, obtainStyledAttributes, 4);
            ColorStateList M2 = AnimatorSetCompat.m2368M(context, obtainStyledAttributes, 9);
            ColorStateList M3 = AnimatorSetCompat.m2368M(context, obtainStyledAttributes, 7);
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
            ShapeAppearanceModel a = ShapeAppearanceModel.m3849a(context, obtainStyledAttributes.getResourceId(5, 0), obtainStyledAttributes.getResourceId(6, 0), new AbsoluteCornerSize(0)).m3844a();
            obtainStyledAttributes.recycle();
            return new CalendarItemStyle(M, M2, M3, dimensionPixelSize, a, rect);
        }
        throw new IllegalArgumentException("Cannot create a CalendarItemStyle with a styleResId of 0");
    }

    /* renamed from: b */
    public void m8647b(TextView textView) {
        MaterialShapeDrawable hVar = new MaterialShapeDrawable();
        MaterialShapeDrawable hVar2 = new MaterialShapeDrawable();
        hVar.setShapeAppearanceModel(this.f9057f);
        hVar2.setShapeAppearanceModel(this.f9057f);
        hVar.m3862q(this.f9054c);
        hVar.m3856w(this.f9056e, this.f9055d);
        textView.setTextColor(this.f9053b);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f9053b.withAlpha(30), hVar, hVar2);
        Rect rect = this.f9052a;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        textView.setBackground(insetDrawable);
    }
}
