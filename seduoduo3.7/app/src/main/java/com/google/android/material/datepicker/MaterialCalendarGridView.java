package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.C3162R;
import com.google.android.material.internal.ViewUtils;
import java.util.Calendar;

/* loaded from: classes.dex */
public final class MaterialCalendarGridView extends GridView {

    /* renamed from: a */
    public final Calendar f22717a;

    /* renamed from: b */
    public final boolean f22718b;

    public MaterialCalendarGridView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m20986a(int i, Rect rect) {
        if (i == 33) {
            setSelection(getAdapter2().m20941b());
        } else if (i == 130) {
            setSelection(getAdapter2().m20948a());
        } else {
            super.onFocusChanged(true, i, rect);
        }
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter2().notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        MonthAdapter adapter = getAdapter2();
        DateSelector<?> dateSelector = adapter.f22754c;
        CalendarStyle calendarStyle = adapter.f22756e;
        Long item = adapter.getItem(adapter.m20948a());
        Long item2 = adapter.getItem(adapter.m20941b());
        for (Pair<Long, Long> pair : dateSelector.mo20911e()) {
            Long l = pair.f3516a;
            if (l != null) {
                if (pair.f3517b != null) {
                    long longValue = l.longValue();
                    long longValue2 = pair.f3517b.longValue();
                    if (!m20984a(item, item2, Long.valueOf(longValue), Long.valueOf(longValue2))) {
                        boolean e = ViewUtils.m20474e(this);
                        if (longValue < item.longValue()) {
                            i2 = adapter.m20948a();
                            if (adapter.m20940b(i2)) {
                                i = 0;
                            } else if (!e) {
                                i = materialCalendarGridView.getChildAt(i2 - 1).getRight();
                            } else {
                                i = materialCalendarGridView.getChildAt(i2 - 1).getLeft();
                            }
                        } else {
                            materialCalendarGridView.f22717a.setTimeInMillis(longValue);
                            i2 = adapter.m20947a(materialCalendarGridView.f22717a.get(5));
                            i = m20985a(materialCalendarGridView.getChildAt(i2));
                        }
                        if (longValue2 > item2.longValue()) {
                            i4 = Math.min(adapter.m20941b(), getChildCount() - 1);
                            if (adapter.m20939c(i4)) {
                                i3 = getWidth();
                            } else if (!e) {
                                i3 = materialCalendarGridView.getChildAt(i4).getRight();
                            } else {
                                i3 = materialCalendarGridView.getChildAt(i4).getLeft();
                            }
                        } else {
                            materialCalendarGridView.f22717a.setTimeInMillis(longValue2);
                            i4 = adapter.m20947a(materialCalendarGridView.f22717a.get(5));
                            i3 = m20985a(materialCalendarGridView.getChildAt(i4));
                        }
                        int itemId = (int) adapter.getItemId(i2);
                        int itemId2 = (int) adapter.getItemId(i4);
                        while (itemId <= itemId2) {
                            int numColumns = getNumColumns() * itemId;
                            int numColumns2 = (getNumColumns() + numColumns) - 1;
                            View childAt = materialCalendarGridView.getChildAt(numColumns);
                            int top = childAt.getTop() + calendarStyle.f22666a.m21035b();
                            int bottom = childAt.getBottom() - calendarStyle.f22666a.m21038a();
                            if (!e) {
                                i6 = numColumns > i2 ? 0 : i;
                                i5 = i4 > numColumns2 ? getWidth() : i3;
                            } else {
                                int i7 = i4 > numColumns2 ? 0 : i3;
                                int width = numColumns > i2 ? getWidth() : i;
                                i6 = i7;
                                i5 = width;
                            }
                            adapter = adapter;
                            canvas.drawRect(i6, top, i5, bottom, calendarStyle.f22673h);
                            itemId++;
                            materialCalendarGridView = this;
                        }
                    }
                }
            }
            materialCalendarGridView = this;
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        if (z) {
            m20986a(i, rect);
        } else {
            super.onFocusChanged(false, i, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter2().m20948a()) {
            return true;
        }
        if (19 != i) {
            return false;
        }
        setSelection(getAdapter2().m20948a());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f22718b) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
            getLayoutParams().height = getMeasuredHeight();
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i) {
        if (i < getAdapter2().m20948a()) {
            super.setSelection(getAdapter2().m20948a());
        } else {
            super.setSelection(i);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.GridView, android.widget.AbsListView
    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof MonthAdapter) {
            super.setAdapter(listAdapter);
            return;
        }
        throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), MonthAdapter.class.getCanonicalName()));
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22717a = UtcDates.m20882f();
        if (MaterialDatePicker.m20965g(getContext())) {
            setNextFocusLeftId(C3162R.C3166id.cancel_button);
            setNextFocusRightId(C3162R.C3166id.confirm_button);
        }
        this.f22718b = MaterialDatePicker.m20963h(getContext());
        ViewCompat.m39642a(this, new AccessibilityDelegateCompat() { // from class: com.google.android.material.datepicker.MaterialCalendarGridView.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* renamed from: a */
            public void mo19505a(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo19505a(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.m39418a((Object) null);
            }
        });
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    @NonNull
    /* renamed from: getAdapter */
    public ListAdapter getAdapter2() {
        return (MonthAdapter) super.getAdapter();
    }

    /* renamed from: a */
    public static boolean m20984a(@Nullable Long l, @Nullable Long l2, @Nullable Long l3, @Nullable Long l4) {
        return l == null || l2 == null || l3 == null || l4 == null || l3.longValue() > l2.longValue() || l4.longValue() < l.longValue();
    }

    /* renamed from: a */
    public static int m20985a(@NonNull View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }
}
