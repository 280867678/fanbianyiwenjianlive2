package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.google.android.material.internal.C4865s;
import java.util.Calendar;
import p006b.p028g.p037k.C1059d;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p063c.p118i.p119a.p166b.C2535f;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class MaterialCalendarGridView extends GridView {

    /* renamed from: a */
    private final Calendar f18512a;

    /* renamed from: b */
    private final boolean f18513b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.datepicker.MaterialCalendarGridView$a */
    /* loaded from: classes.dex */
    public class C4748a extends C1065a {
        C4748a() {
            MaterialCalendarGridView.this = r1;
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: g */
        public void mo2823g(View view, C1098c c1098c) {
            super.mo2823g(view, c1098c);
            c1098c.mo6021e0(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f18512a = C4777p.m21291k();
        if (MaterialDatePicker.m21189X(getContext())) {
            setNextFocusLeftId(C2535f.f11036a);
            setNextFocusRightId(C2535f.f11040c);
        }
        this.f18513b = MaterialDatePicker.m21190Y(getContext());
        C1132w.m6319n0(this, new C4748a());
    }

    /* renamed from: a */
    private void m21171a(int i, Rect rect) {
        int mo17135b;
        if (i == 33) {
            mo17135b = getAdapter2().mo17145i();
        } else if (i != 130) {
            super.onFocusChanged(true, i, rect);
            return;
        } else {
            mo17135b = getAdapter2().mo17135b();
        }
        setSelection(mo17135b);
    }

    /* renamed from: c */
    private static int m21172c(View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    /* renamed from: d */
    private static boolean m21173d(Long l, Long l2, Long l3, Long l4) {
        return l == null || l2 == null || l3 == null || l4 == null || l3.longValue() > l2.longValue() || l4.longValue() < l.longValue();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* renamed from: b */
    public C4768j getAdapter2() {
        return (C4768j) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter2().notifyDataSetChanged();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        int mo17134a;
        int m21172c;
        int mo17134a2;
        int m21172c2;
        int width;
        int i;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        C4768j adapter2 = getAdapter2();
        AbstractC4760d<?> abstractC4760d = adapter2.f18583c;
        C4759c c4759c = adapter2.f18585e;
        Long item = adapter2.getItem(adapter2.mo17135b());
        Long item2 = adapter2.getItem(adapter2.mo17145i());
        for (C1059d<Long, Long> c1059d : abstractC4760d.mo17097c()) {
            Long l = c1059d.f5634a;
            if (l != null) {
                if (c1059d.f5635b != null) {
                    long longValue = l.longValue();
                    long longValue2 = c1059d.f5635b.longValue();
                    if (!m21173d(item, item2, Long.valueOf(longValue), Long.valueOf(longValue2))) {
                        boolean m21738h = C4865s.m21738h(this);
                        if (longValue < item.longValue()) {
                            mo17134a = adapter2.mo17135b();
                            if (adapter2.mo17138f(mo17134a)) {
                                m21172c = 0;
                            } else {
                                View childAt = materialCalendarGridView.getChildAt(mo17134a - 1);
                                m21172c = !m21738h ? childAt.getRight() : childAt.getLeft();
                            }
                        } else {
                            materialCalendarGridView.f18512a.setTimeInMillis(longValue);
                            mo17134a = adapter2.mo17134a(materialCalendarGridView.f18512a.get(5));
                            m21172c = m21172c(materialCalendarGridView.getChildAt(mo17134a));
                        }
                        if (longValue2 > item2.longValue()) {
                            mo17134a2 = Math.min(adapter2.mo17145i(), getChildCount() - 1);
                            if (adapter2.mo17139g(mo17134a2)) {
                                m21172c2 = getWidth();
                            } else {
                                View childAt2 = materialCalendarGridView.getChildAt(mo17134a2);
                                m21172c2 = !m21738h ? childAt2.getRight() : childAt2.getLeft();
                            }
                        } else {
                            materialCalendarGridView.f18512a.setTimeInMillis(longValue2);
                            mo17134a2 = adapter2.mo17134a(materialCalendarGridView.f18512a.get(5));
                            m21172c2 = m21172c(materialCalendarGridView.getChildAt(mo17134a2));
                        }
                        int itemId = (int) adapter2.getItemId(mo17134a);
                        int itemId2 = (int) adapter2.getItemId(mo17134a2);
                        while (itemId <= itemId2) {
                            int numColumns = getNumColumns() * itemId;
                            int numColumns2 = (getNumColumns() + numColumns) - 1;
                            View childAt3 = materialCalendarGridView.getChildAt(numColumns);
                            int top = childAt3.getTop() + c4759c.f18561a.mo17093c();
                            int bottom = childAt3.getBottom() - c4759c.f18561a.mo17092b();
                            if (!m21738h) {
                                i = numColumns > mo17134a ? 0 : m21172c;
                                width = mo17134a2 > numColumns2 ? getWidth() : m21172c2;
                            } else {
                                int i2 = mo17134a2 > numColumns2 ? 0 : m21172c2;
                                width = numColumns > mo17134a ? getWidth() : m21172c;
                                i = i2;
                            }
                            canvas.drawRect(i, top, width, bottom, c4759c.f18568h);
                            itemId++;
                            materialCalendarGridView = this;
                            adapter2 = adapter2;
                        }
                    }
                }
            }
            materialCalendarGridView = this;
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        if (z) {
            m21171a(i, rect);
        } else {
            super.onFocusChanged(false, i, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter2().mo17135b()) {
            return true;
        }
        if (19 != i) {
            return false;
        }
        setSelection(getAdapter2().mo17135b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.f18513b) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof C4768j) {
            super.setAdapter(listAdapter);
            return;
        }
        throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), C4768j.class.getCanonicalName()));
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i) {
        if (i < getAdapter2().mo17135b()) {
            i = getAdapter2().mo17135b();
        }
        super.setSelection(i);
    }
}
