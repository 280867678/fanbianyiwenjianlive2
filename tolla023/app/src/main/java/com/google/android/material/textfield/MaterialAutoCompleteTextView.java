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
import androidx.appcompat.widget.C0277v;
import com.google.android.material.internal.C4927d;
import com.google.android.material.internal.C4956n;
import com.google.android.material.theme.p330a.C5108a;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;

/* loaded from: classes.dex */
public class MaterialAutoCompleteTextView extends AppCompatAutoCompleteTextView {

    /* renamed from: d */
    private final C0277v f19496d;

    /* renamed from: e */
    private final AccessibilityManager f19497e;

    /* renamed from: f */
    private final Rect f19498f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.MaterialAutoCompleteTextView$a */
    /* loaded from: classes.dex */
    public class C5062a implements AdapterView.OnItemClickListener {
        C5062a() {
            MaterialAutoCompleteTextView.this = r1;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            MaterialAutoCompleteTextView materialAutoCompleteTextView = MaterialAutoCompleteTextView.this;
            MaterialAutoCompleteTextView.this.m9753e(i < 0 ? materialAutoCompleteTextView.f19496d.m26521u() : materialAutoCompleteTextView.getAdapter().getItem(i));
            AdapterView.OnItemClickListener onItemClickListener = MaterialAutoCompleteTextView.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i < 0) {
                    view = MaterialAutoCompleteTextView.this.f19496d.m26518x();
                    i = MaterialAutoCompleteTextView.this.f19496d.m26519w();
                    j = MaterialAutoCompleteTextView.this.f19496d.m26520v();
                }
                onItemClickListener.onItemClick(MaterialAutoCompleteTextView.this.f19496d.mo26529k(), view, i, j);
            }
            MaterialAutoCompleteTextView.this.f19496d.dismiss();
        }
    }

    public MaterialAutoCompleteTextView(Context context) {
        this(context, null);
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10924b);
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, 0), attributeSet, i);
        this.f19498f = new Rect();
        Context context2 = getContext();
        TypedArray m10214h = C4956n.m10214h(context2, attributeSet, C2583l.f11222B3, i, C2582k.f11187g, new int[0]);
        int i2 = C2583l.f11233C3;
        if (m10214h.hasValue(i2) && m10214h.getInt(i2, 0) == 0) {
            setKeyListener(null);
        }
        this.f19497e = (AccessibilityManager) context2.getSystemService("accessibility");
        C0277v c0277v = new C0277v(context2);
        this.f19496d = c0277v;
        c0277v.m26543I(true);
        c0277v.m26549C(this);
        c0277v.m26544H(2);
        c0277v.mo26527o(getAdapter());
        c0277v.m26541K(new C5062a());
        m10214h.recycle();
    }

    /* renamed from: c */
    private TextInputLayout m9755c() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* renamed from: d */
    private int m9754d() {
        ListAdapter adapter = getAdapter();
        TextInputLayout m9755c = m9755c();
        int i = 0;
        if (adapter == null || m9755c == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int min = Math.min(adapter.getCount(), Math.max(0, this.f19496d.m26519w()) + 15);
        View view = null;
        int i2 = 0;
        for (int max = Math.max(0, min - 15); max < min; max++) {
            int itemViewType = adapter.getItemViewType(max);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = adapter.getView(max, view, m9755c);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i2 = Math.max(i2, view.getMeasuredWidth());
        }
        Drawable m26531h = this.f19496d.m26531h();
        if (m26531h != null) {
            m26531h.getPadding(this.f19498f);
            Rect rect = this.f19498f;
            i2 += rect.left + rect.right;
        }
        return i2 + m9755c.getEndIconView().getMeasuredWidth();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public <T extends ListAdapter & Filterable> void m9753e(Object obj) {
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
        TextInputLayout m9755c = m9755c();
        return (m9755c == null || !m9755c.m9731O()) ? super.getHint() : m9755c.getHint();
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout m9755c = m9755c();
        if (m9755c == null || !m9755c.m9731O() || super.getHint() != null || !C4927d.m10308a()) {
            return;
        }
        setHint("");
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m9754d()), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t) {
        super.setAdapter(t);
        this.f19496d.mo26527o(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        AccessibilityManager accessibilityManager = this.f19497e;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            super.showDropDown();
        } else {
            this.f19496d.show();
        }
    }
}
