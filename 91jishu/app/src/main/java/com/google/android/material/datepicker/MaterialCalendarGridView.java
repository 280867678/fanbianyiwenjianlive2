package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.google.android.material.internal.C4889s;
import java.util.Calendar;
import p006b.p028g.p037k.C1077d;
import p006b.p028g.p038l.C1083a;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p063c.p118i.p119a.p166b.C2553f;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class MaterialCalendarGridView extends GridView {

    /* renamed from: a */
    private final Calendar f18525a;

    /* renamed from: b */
    private final boolean f18526b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.datepicker.MaterialCalendarGridView$a */
    /* loaded from: classes.dex */
    public class C4771a extends C1083a {
        C4771a() {
            MaterialCalendarGridView.this = r1;
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: g */
        public void mo8564g(View view, C1116c c1116c) {
            super.mo8564g(view, c1116c);
            c1116c.m21711e0(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f18525a = C4800p.m9670k();
        if (MaterialDatePicker.m9766X(getContext())) {
            setNextFocusLeftId(C2553f.f11042a);
            setNextFocusRightId(C2553f.f11046c);
        }
        this.f18526b = MaterialDatePicker.m9765Y(getContext());
        C1150w.m21529n0(this, new C4771a());
    }

    /* renamed from: a */
    private void m9785a(int i, Rect rect) {
        int m9706b;
        if (i == 33) {
            m9706b = getAdapter2().m9699i();
        } else if (i != 130) {
            super.onFocusChanged(true, i, rect);
            return;
        } else {
            m9706b = getAdapter2().m9706b();
        }
        setSelection(m9706b);
    }

    /* renamed from: c */
    private static int m9783c(View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    /* renamed from: d */
    private static boolean m9782d(Long l, Long l2, Long l3, Long l4) {
        return l == null || l2 == null || l3 == null || l4 == null || l3.longValue() > l2.longValue() || l4.longValue() < l.longValue();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* renamed from: b */
    public C4791j getAdapter2() {
        return (C4791j) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter2().notifyDataSetChanged();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        int m9707a;
        int m9783c;
        int m9707a2;
        int m9783c2;
        int width;
        int i;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        C4791j adapter2 = getAdapter2();
        AbstractC4783d<?> abstractC4783d = adapter2.f18596c;
        C4782c c4782c = adapter2.f18598e;
        Long item = adapter2.getItem(adapter2.m9706b());
        Long item2 = adapter2.getItem(adapter2.m9699i());
        for (C1077d<Long, Long> c1077d : abstractC4783d.m9738c()) {
            Long l = c1077d.f5640a;
            if (l != null) {
                if (c1077d.f5641b != null) {
                    long longValue = l.longValue();
                    long longValue2 = c1077d.f5641b.longValue();
                    if (!m9782d(item, item2, Long.valueOf(longValue), Long.valueOf(longValue2))) {
                        boolean m9287h = C4889s.m9287h(this);
                        if (longValue < item.longValue()) {
                            m9707a = adapter2.m9706b();
                            if (adapter2.m9702f(m9707a)) {
                                m9783c = 0;
                            } else {
                                View childAt = materialCalendarGridView.getChildAt(m9707a - 1);
                                m9783c = !m9287h ? childAt.getRight() : childAt.getLeft();
                            }
                        } else {
                            materialCalendarGridView.f18525a.setTimeInMillis(longValue);
                            m9707a = adapter2.m9707a(materialCalendarGridView.f18525a.get(5));
                            m9783c = m9783c(materialCalendarGridView.getChildAt(m9707a));
                        }
                        if (longValue2 > item2.longValue()) {
                            m9707a2 = Math.min(adapter2.m9699i(), getChildCount() - 1);
                            if (adapter2.m9701g(m9707a2)) {
                                m9783c2 = getWidth();
                            } else {
                                View childAt2 = materialCalendarGridView.getChildAt(m9707a2);
                                m9783c2 = !m9287h ? childAt2.getRight() : childAt2.getLeft();
                            }
                        } else {
                            materialCalendarGridView.f18525a.setTimeInMillis(longValue2);
                            m9707a2 = adapter2.m9707a(materialCalendarGridView.f18525a.get(5));
                            m9783c2 = m9783c(materialCalendarGridView.getChildAt(m9707a2));
                        }
                        int itemId = (int) adapter2.getItemId(m9707a);
                        int itemId2 = (int) adapter2.getItemId(m9707a2);
                        while (itemId <= itemId2) {
                            int numColumns = getNumColumns() * itemId;
                            int numColumns2 = (getNumColumns() + numColumns) - 1;
                            View childAt3 = materialCalendarGridView.getChildAt(numColumns);
                            int top = childAt3.getTop() + c4782c.f18574a.m9742c();
                            int bottom = childAt3.getBottom() - c4782c.f18574a.m9743b();
                            if (!m9287h) {
                                i = numColumns > m9707a ? 0 : m9783c;
                                width = m9707a2 > numColumns2 ? getWidth() : m9783c2;
                            } else {
                                int i2 = m9707a2 > numColumns2 ? 0 : m9783c2;
                                width = numColumns > m9707a ? getWidth() : m9783c;
                                i = i2;
                            }
                            canvas.drawRect(i, top, width, bottom, c4782c.f18581h);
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
            m9785a(i, rect);
        } else {
            super.onFocusChanged(false, i, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter2().m9706b()) {
            return true;
        }
        if (19 != i) {
            return false;
        }
        setSelection(getAdapter2().m9706b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.f18526b) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof C4791j) {
            super.setAdapter(listAdapter);
            return;
        }
        throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), C4791j.class.getCanonicalName()));
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i) {
        if (i < getAdapter2().m9706b()) {
            i = getAdapter2().m9706b();
        }
        super.setSelection(i);
    }
}
