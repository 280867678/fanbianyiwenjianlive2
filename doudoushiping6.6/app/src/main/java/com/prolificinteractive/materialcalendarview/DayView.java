package com.prolificinteractive.materialcalendarview;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.AppCompatCheckedTextView;
import android.text.SpannableString;
import android.text.Spanned;
import com.prolificinteractive.materialcalendarview.C11347g;
import com.prolificinteractive.materialcalendarview.p314a.AbstractC11337e;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"ViewConstructor"})
/* loaded from: classes4.dex */
public class DayView extends AppCompatCheckedTextView {

    /* renamed from: a */
    private CalendarDay f38738a;

    /* renamed from: e */
    private Drawable f38742e;

    /* renamed from: f */
    private Drawable f38743f;

    /* renamed from: b */
    private int f38739b = -7829368;

    /* renamed from: d */
    private Drawable f38741d = null;

    /* renamed from: g */
    private AbstractC11337e f38744g = AbstractC11337e.f38848a;

    /* renamed from: h */
    private AbstractC11337e f38745h = this.f38744g;

    /* renamed from: i */
    private boolean f38746i = true;

    /* renamed from: j */
    private boolean f38747j = true;

    /* renamed from: k */
    private boolean f38748k = false;

    /* renamed from: l */
    private int f38749l = 4;

    /* renamed from: m */
    private final Rect f38750m = new Rect();

    /* renamed from: n */
    private final Rect f38751n = new Rect();

    /* renamed from: c */
    private final int f38740c = getResources().getInteger(17694720);

    public DayView(Context context, CalendarDay calendarDay) {
        super(context);
        m33927a(this.f38739b);
        setGravity(17);
        if (Build.VERSION.SDK_INT >= 17) {
            setTextAlignment(4);
        }
        m33921a(calendarDay);
    }

    /* renamed from: a */
    public void m33921a(CalendarDay calendarDay) {
        this.f38738a = calendarDay;
        setText(m33928a());
    }

    /* renamed from: a */
    public void m33920a(AbstractC11337e eVar) {
        AbstractC11337e eVar2 = this.f38745h;
        if (eVar2 == this.f38744g) {
            eVar2 = eVar;
        }
        this.f38745h = eVar2;
        if (eVar == null) {
            eVar = AbstractC11337e.f38848a;
        }
        this.f38744g = eVar;
        CharSequence text = getText();
        Object[] objArr = null;
        if (text instanceof Spanned) {
            objArr = ((Spanned) text).getSpans(0, text.length(), Object.class);
        }
        SpannableString spannableString = new SpannableString(m33928a());
        if (objArr != null) {
            for (Object obj : objArr) {
                spannableString.setSpan(obj, 0, spannableString.length(), 33);
            }
        }
        setText(spannableString);
    }

    /* renamed from: b */
    public void m33915b(AbstractC11337e eVar) {
        if (eVar == null) {
            eVar = this.f38744g;
        }
        this.f38745h = eVar;
        setContentDescription(m33918b());
    }

    @AbstractC0208af
    /* renamed from: a */
    public String m33928a() {
        return this.f38744g.mo33826a(this.f38738a);
    }

    @AbstractC0208af
    /* renamed from: b */
    public String m33918b() {
        AbstractC11337e eVar = this.f38745h;
        if (eVar == null) {
            eVar = this.f38744g;
        }
        return eVar.mo33826a(this.f38738a);
    }

    /* renamed from: a */
    public void m33927a(int i) {
        this.f38739b = i;
        m33912e();
    }

    /* renamed from: a */
    public void m33922a(Drawable drawable) {
        if (drawable == null) {
            this.f38742e = null;
        } else {
            this.f38742e = drawable.getConstantState().newDrawable(getResources());
        }
        m33912e();
    }

    /* renamed from: b */
    public void m33916b(Drawable drawable) {
        if (drawable == null) {
            this.f38741d = null;
        } else {
            this.f38741d = drawable.getConstantState().newDrawable(getResources());
        }
        invalidate();
    }

    /* renamed from: c */
    public CalendarDay m33914c() {
        return this.f38738a;
    }

    /* renamed from: d */
    private void m33913d() {
        int i = 0;
        boolean z = this.f38747j && this.f38746i && !this.f38748k;
        super.setEnabled(this.f38746i && !this.f38748k);
        boolean a = MaterialCalendarView.m33908a(this.f38749l);
        boolean z2 = MaterialCalendarView.m33892b(this.f38749l) || a;
        boolean c = MaterialCalendarView.m33884c(this.f38749l);
        if (!this.f38747j && a) {
            z = true;
        }
        if (!this.f38746i && z2) {
            z |= this.f38747j;
        }
        if (this.f38748k && c) {
            z |= this.f38747j && this.f38746i;
        }
        if (!this.f38747j && z) {
            setTextColor(getTextColors().getColorForState(new int[]{-16842910}, -7829368));
        }
        if (!z) {
            i = 4;
        }
        setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m33923a(int i, boolean z, boolean z2) {
        this.f38749l = i;
        this.f38747j = z2;
        this.f38746i = z;
        m33913d();
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    protected void onDraw(@AbstractC0208af Canvas canvas) {
        Drawable drawable = this.f38741d;
        if (drawable != null) {
            drawable.setBounds(this.f38750m);
            this.f38741d.setState(getDrawableState());
            this.f38741d.draw(canvas);
        }
        this.f38743f.setBounds(this.f38751n);
        super.onDraw(canvas);
    }

    /* renamed from: e */
    private void m33912e() {
        Drawable drawable = this.f38742e;
        if (drawable != null) {
            setBackgroundDrawable(drawable);
            return;
        }
        this.f38743f = m33925a(this.f38739b, this.f38740c, this.f38751n);
        setBackgroundDrawable(this.f38743f);
    }

    /* renamed from: a */
    private static Drawable m33925a(int i, int i2, Rect rect) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.setExitFadeDuration(i2);
        stateListDrawable.addState(new int[]{16842912}, m33917b(i));
        if (Build.VERSION.SDK_INT >= 21) {
            stateListDrawable.addState(new int[]{16842919}, m33924a(i, rect));
        } else {
            stateListDrawable.addState(new int[]{16842919}, m33917b(i));
        }
        stateListDrawable.addState(new int[0], m33917b(0));
        return stateListDrawable;
    }

    /* renamed from: b */
    private static Drawable m33917b(int i) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(i);
        return shapeDrawable;
    }

    @TargetApi(21)
    /* renamed from: a */
    private static Drawable m33924a(int i, Rect rect) {
        RippleDrawable rippleDrawable = new RippleDrawable(ColorStateList.valueOf(i), null, m33917b(-1));
        if (Build.VERSION.SDK_INT == 21) {
            rippleDrawable.setBounds(rect);
        }
        if (Build.VERSION.SDK_INT == 22) {
            int i2 = (rect.left + rect.right) / 2;
            rippleDrawable.setHotspotBounds(i2, rect.top, i2, rect.bottom);
        }
        return rippleDrawable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33919a(C11347g gVar) {
        this.f38748k = gVar.m33777f();
        m33913d();
        m33916b(gVar.m33779d());
        m33922a(gVar.m33780c());
        List<C11347g.C11348a> e = gVar.m33778e();
        if (!e.isEmpty()) {
            String a = m33928a();
            SpannableString spannableString = new SpannableString(m33928a());
            for (C11347g.C11348a aVar : e) {
                spannableString.setSpan(aVar.f38884a, 0, a.length(), 33);
            }
            setText(spannableString);
            return;
        }
        setText(m33928a());
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m33926a(i3 - i, i4 - i2);
        m33912e();
    }

    /* renamed from: a */
    private void m33926a(int i, int i2) {
        int min = Math.min(i2, i);
        int abs = Math.abs(i2 - i) / 2;
        int i3 = Build.VERSION.SDK_INT == 21 ? abs / 2 : abs;
        if (i >= i2) {
            this.f38750m.set(abs, 0, min + abs, i2);
            this.f38751n.set(i3, 0, min + i3, i2);
            return;
        }
        this.f38750m.set(0, abs, i, min + abs);
        this.f38751n.set(0, i3, i, min + i3);
    }
}
