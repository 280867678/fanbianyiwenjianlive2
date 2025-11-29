package tencent.p187f8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.qq.ssw6.R;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.f8.c */
/* loaded from: classes.dex */
public final class CalendarStyle {

    /* renamed from: a */
    public final CalendarItemStyle f9059a;

    /* renamed from: b */
    public final CalendarItemStyle f9060b;

    /* renamed from: c */
    public final CalendarItemStyle f9061c;

    /* renamed from: d */
    public final CalendarItemStyle f9062d;

    /* renamed from: e */
    public final CalendarItemStyle f9063e;

    /* renamed from: f */
    public final CalendarItemStyle f9064f;

    /* renamed from: g */
    public final CalendarItemStyle f9065g;

    /* renamed from: h */
    public final Paint f9066h;

    public CalendarStyle(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(AnimatorSetCompat.m2325o0(context, R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), C5582a.f21211A);
        this.f9059a = CalendarItemStyle.m8648a(context, obtainStyledAttributes.getResourceId(3, 0));
        this.f9065g = CalendarItemStyle.m8648a(context, obtainStyledAttributes.getResourceId(1, 0));
        this.f9060b = CalendarItemStyle.m8648a(context, obtainStyledAttributes.getResourceId(2, 0));
        this.f9061c = CalendarItemStyle.m8648a(context, obtainStyledAttributes.getResourceId(4, 0));
        ColorStateList M = AnimatorSetCompat.m2368M(context, obtainStyledAttributes, 6);
        this.f9062d = CalendarItemStyle.m8648a(context, obtainStyledAttributes.getResourceId(8, 0));
        this.f9063e = CalendarItemStyle.m8648a(context, obtainStyledAttributes.getResourceId(7, 0));
        this.f9064f = CalendarItemStyle.m8648a(context, obtainStyledAttributes.getResourceId(9, 0));
        Paint paint = new Paint();
        this.f9066h = paint;
        paint.setColor(M.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
