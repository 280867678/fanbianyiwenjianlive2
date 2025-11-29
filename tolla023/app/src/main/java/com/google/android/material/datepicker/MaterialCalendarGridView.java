package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.google.android.material.internal.C4962s;
import java.util.Calendar;
import p006b.p028g.p037k.C1085d;
import p006b.p028g.p038l.C1091a;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p063c.p120j.p121a.p168b.C2577f;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class MaterialCalendarGridView extends GridView {

    /* renamed from: a */
    private final Calendar f18698a;

    /* renamed from: b */
    private final boolean f18699b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.datepicker.MaterialCalendarGridView$a */
    /* loaded from: classes.dex */
    public class C4844a extends C1091a {
        C4844a() {
            MaterialCalendarGridView.this = r1;
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: g */
        public void mo9474g(View view, C1124c c1124c) {
            super.mo9474g(view, c1124c);
            c1124c.m22756e0(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f18698a = C4873p.m10580k();
        if (MaterialDatePicker.m10676c0(getContext())) {
            setNextFocusLeftId(C2577f.f11070a);
            setNextFocusRightId(C2577f.f11074c);
        }
        this.f18699b = MaterialDatePicker.m10675d0(getContext());
        C1158w.m22574n0(this, new C4844a());
    }

    /* renamed from: a */
    private void m10695a(int i, Rect rect) {
        int m10616b;
        if (i == 33) {
            m10616b = getAdapter2().m10609i();
        } else if (i != 130) {
            super.onFocusChanged(true, i, rect);
            return;
        } else {
            m10616b = getAdapter2().m10616b();
        }
        setSelection(m10616b);
    }

    /* renamed from: c */
    private static int m10693c(View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    /* renamed from: d */
    private static boolean m10692d(Long l, Long l2, Long l3, Long l4) {
        return l == null || l2 == null || l3 == null || l4 == null || l3.longValue() > l2.longValue() || l4.longValue() < l.longValue();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* renamed from: b */
    public C4864j getAdapter2() {
        return (C4864j) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter2().notifyDataSetChanged();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        int m10617a;
        int m10693c;
        int m10617a2;
        int m10693c2;
        int width;
        int i;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        C4864j adapter2 = getAdapter2();
        AbstractC4856d<?> abstractC4856d = adapter2.f18769c;
        C4855c c4855c = adapter2.f18771e;
        Long item = adapter2.getItem(adapter2.m10616b());
        Long item2 = adapter2.getItem(adapter2.m10609i());
        for (C1085d<Long, Long> c1085d : abstractC4856d.m10648c()) {
            Long l = c1085d.f5625a;
            if (l != null) {
                if (c1085d.f5626b != null) {
                    long longValue = l.longValue();
                    long longValue2 = c1085d.f5626b.longValue();
                    if (!m10692d(item, item2, Long.valueOf(longValue), Long.valueOf(longValue2))) {
                        boolean m10197h = C4962s.m10197h(this);
                        if (longValue < item.longValue()) {
                            m10617a = adapter2.m10616b();
                            if (adapter2.m10612f(m10617a)) {
                                m10693c = 0;
                            } else {
                                View childAt = materialCalendarGridView.getChildAt(m10617a - 1);
                                m10693c = !m10197h ? childAt.getRight() : childAt.getLeft();
                            }
                        } else {
                            materialCalendarGridView.f18698a.setTimeInMillis(longValue);
                            m10617a = adapter2.m10617a(materialCalendarGridView.f18698a.get(5));
                            m10693c = m10693c(materialCalendarGridView.getChildAt(m10617a));
                        }
                        if (longValue2 > item2.longValue()) {
                            m10617a2 = Math.min(adapter2.m10609i(), getChildCount() - 1);
                            if (adapter2.m10611g(m10617a2)) {
                                m10693c2 = getWidth();
                            } else {
                                View childAt2 = materialCalendarGridView.getChildAt(m10617a2);
                                m10693c2 = !m10197h ? childAt2.getRight() : childAt2.getLeft();
                            }
                        } else {
                            materialCalendarGridView.f18698a.setTimeInMillis(longValue2);
                            m10617a2 = adapter2.m10617a(materialCalendarGridView.f18698a.get(5));
                            m10693c2 = m10693c(materialCalendarGridView.getChildAt(m10617a2));
                        }
                        int itemId = (int) adapter2.getItemId(m10617a);
                        int itemId2 = (int) adapter2.getItemId(m10617a2);
                        while (itemId <= itemId2) {
                            int numColumns = getNumColumns() * itemId;
                            int numColumns2 = (getNumColumns() + numColumns) - 1;
                            View childAt3 = materialCalendarGridView.getChildAt(numColumns);
                            int top = childAt3.getTop() + c4855c.f18747a.m10652c();
                            int bottom = childAt3.getBottom() - c4855c.f18747a.m10653b();
                            if (!m10197h) {
                                i = numColumns > m10617a ? 0 : m10693c;
                                width = m10617a2 > numColumns2 ? getWidth() : m10693c2;
                            } else {
                                int i2 = m10617a2 > numColumns2 ? 0 : m10693c2;
                                width = numColumns > m10617a ? getWidth() : m10693c;
                                i = i2;
                            }
                            canvas.drawRect(i, top, width, bottom, c4855c.f18754h);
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
            m10695a(i, rect);
        } else {
            super.onFocusChanged(false, i, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter2().m10616b()) {
            return true;
        }
        if (19 != i) {
            return false;
        }
        setSelection(getAdapter2().m10616b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.f18699b) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof C4864j) {
            super.setAdapter(listAdapter);
            return;
        }
        throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), C4864j.class.getCanonicalName()));
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i) {
        if (i < getAdapter2().m10616b()) {
            i = getAdapter2().m10616b();
        }
        super.setSelection(i);
    }
}
