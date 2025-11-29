package com.google.android.material.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.Filterable;
import android.widget.ListAdapter;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.C0266v;
import com.google.android.material.internal.C4830d;
import com.google.android.material.internal.C4859n;
import com.google.android.material.theme.p326a.C5011a;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;

/* loaded from: classes.dex */
public class MaterialAutoCompleteTextView extends AppCompatAutoCompleteTextView {

    /* renamed from: d */
    private final C0266v f19310d;

    /* renamed from: e */
    private final AccessibilityManager f19311e;

    /* renamed from: f */
    private final Rect f19312f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.MaterialAutoCompleteTextView$a */
    /* loaded from: classes.dex */
    public class C4965a implements AdapterView.OnItemClickListener {
        C4965a() {
            MaterialAutoCompleteTextView.this = r1;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            MaterialAutoCompleteTextView materialAutoCompleteTextView = MaterialAutoCompleteTextView.this;
            MaterialAutoCompleteTextView.this.m22244e(i < 0 ? materialAutoCompleteTextView.f19310d.mo1873u() : materialAutoCompleteTextView.getAdapter().getItem(i));
            AdapterView.OnItemClickListener onItemClickListener = MaterialAutoCompleteTextView.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i < 0) {
                    view = MaterialAutoCompleteTextView.this.f19310d.mo1876x();
                    i = MaterialAutoCompleteTextView.this.f19310d.mo1875w();
                    j = MaterialAutoCompleteTextView.this.f19310d.mo1874v();
                }
                onItemClickListener.onItemClick(MaterialAutoCompleteTextView.this.f19310d.mo562k(), view, i, j);
            }
            MaterialAutoCompleteTextView.this.f19310d.dismiss();
        }
    }

    public MaterialAutoCompleteTextView(Context context) {
        this(context, null);
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10890b);
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, 0), attributeSet, i);
        this.f19312f = new Rect();
        Context context2 = getContext();
        TypedArray m21717h = C4859n.m21717h(context2, attributeSet, C2541l.f11188B3, i, C2540k.f11153g, new int[0]);
        int i2 = C2541l.f11199C3;
        if (m21717h.hasValue(i2) && m21717h.getInt(i2, 0) == 0) {
            setKeyListener(null);
        }
        this.f19311e = (AccessibilityManager) context2.getSystemService("accessibility");
        C0266v c0266v = new C0266v(context2);
        this.f19310d = c0266v;
        c0266v.mo1858I(true);
        c0266v.mo1852C(this);
        c0266v.mo1857H(2);
        c0266v.mo1195o(getAdapter());
        c0266v.mo1860K(new C4965a());
        m21717h.recycle();
    }

    /* renamed from: c */
    private TextInputLayout m22242c() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* renamed from: d */
    private int m22243d() {
        ListAdapter adapter = getAdapter();
        TextInputLayout m22242c = m22242c();
        int i = 0;
        if (adapter == null || m22242c == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int min = Math.min(adapter.getCount(), Math.max(0, this.f19310d.mo1875w()) + 15);
        View view = null;
        int i2 = 0;
        for (int max = Math.max(0, min - 15); max < min; max++) {
            int itemViewType = adapter.getItemViewType(max);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = adapter.getView(max, view, m22242c);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i2 = Math.max(i2, view.getMeasuredWidth());
        }
        Drawable mo1868h = this.f19310d.mo1868h();
        if (mo1868h != null) {
            mo1868h.getPadding(this.f19312f);
            Rect rect = this.f19312f;
            i2 += rect.left + rect.right;
        }
        return i2 + m22242c.getEndIconView().getMeasuredWidth();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public <T extends ListAdapter & Filterable> void m22244e(Object obj) {
        if (Build.VERSION.SDK_INT >= 17) {
            setText(convertSelectionToString(obj), false);
            return;
        }
        ListAdapter adapter = getAdapter();
        setAdapter(null);
        setText(convertSelectionToString(obj));
        setAdapter(adapter);
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout m22242c = m22242c();
        return (m22242c == null || !m22242c.mo18080O()) ? super.getHint() : m22242c.getHint();
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout m22242c = m22242c();
        if (m22242c == null || !m22242c.mo18080O() || super.getHint() != null || !C4830d.m21622a()) {
            return;
        }
        setHint("");
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m22243d()), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t) {
        super.setAdapter(t);
        this.f19310d.mo1195o(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        AccessibilityManager accessibilityManager = this.f19311e;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            super.showDropDown();
        } else {
            this.f19310d.show();
        }
    }
}
