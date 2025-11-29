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
import com.google.android.material.internal.C4854d;
import com.google.android.material.internal.C4883n;
import com.google.android.material.theme.p325a.C5035a;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;

/* loaded from: classes.dex */
public class MaterialAutoCompleteTextView extends AppCompatAutoCompleteTextView {

    /* renamed from: d */
    private final C0277v f19323d;

    /* renamed from: e */
    private final AccessibilityManager f19324e;

    /* renamed from: f */
    private final Rect f19325f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.MaterialAutoCompleteTextView$a */
    /* loaded from: classes.dex */
    public class C4989a implements AdapterView.OnItemClickListener {
        C4989a() {
            MaterialAutoCompleteTextView.this = r1;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            MaterialAutoCompleteTextView materialAutoCompleteTextView = MaterialAutoCompleteTextView.this;
            MaterialAutoCompleteTextView.this.m8843e(i < 0 ? materialAutoCompleteTextView.f19323d.m25486u() : materialAutoCompleteTextView.getAdapter().getItem(i));
            AdapterView.OnItemClickListener onItemClickListener = MaterialAutoCompleteTextView.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i < 0) {
                    view = MaterialAutoCompleteTextView.this.f19323d.m25483x();
                    i = MaterialAutoCompleteTextView.this.f19323d.m25484w();
                    j = MaterialAutoCompleteTextView.this.f19323d.m25485v();
                }
                onItemClickListener.onItemClick(MaterialAutoCompleteTextView.this.f19323d.mo25494k(), view, i, j);
            }
            MaterialAutoCompleteTextView.this.f19323d.dismiss();
        }
    }

    public MaterialAutoCompleteTextView(Context context) {
        this(context, null);
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10896b);
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, 0), attributeSet, i);
        this.f19325f = new Rect();
        Context context2 = getContext();
        TypedArray m9304h = C4883n.m9304h(context2, attributeSet, C2559l.f11194B3, i, C2558k.f11159g, new int[0]);
        int i2 = C2559l.f11205C3;
        if (m9304h.hasValue(i2) && m9304h.getInt(i2, 0) == 0) {
            setKeyListener(null);
        }
        this.f19324e = (AccessibilityManager) context2.getSystemService("accessibility");
        C0277v c0277v = new C0277v(context2);
        this.f19323d = c0277v;
        c0277v.m25508I(true);
        c0277v.m25514C(this);
        c0277v.m25509H(2);
        c0277v.mo25492o(getAdapter());
        c0277v.m25506K(new C4989a());
        m9304h.recycle();
    }

    /* renamed from: c */
    private TextInputLayout m8845c() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* renamed from: d */
    private int m8844d() {
        ListAdapter adapter = getAdapter();
        TextInputLayout m8845c = m8845c();
        int i = 0;
        if (adapter == null || m8845c == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int min = Math.min(adapter.getCount(), Math.max(0, this.f19323d.m25484w()) + 15);
        View view = null;
        int i2 = 0;
        for (int max = Math.max(0, min - 15); max < min; max++) {
            int itemViewType = adapter.getItemViewType(max);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = adapter.getView(max, view, m8845c);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i2 = Math.max(i2, view.getMeasuredWidth());
        }
        Drawable m25496h = this.f19323d.m25496h();
        if (m25496h != null) {
            m25496h.getPadding(this.f19325f);
            Rect rect = this.f19325f;
            i2 += rect.left + rect.right;
        }
        return i2 + m8845c.getEndIconView().getMeasuredWidth();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public <T extends ListAdapter & Filterable> void m8843e(Object obj) {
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
        TextInputLayout m8845c = m8845c();
        return (m8845c == null || !m8845c.m8821O()) ? super.getHint() : m8845c.getHint();
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout m8845c = m8845c();
        if (m8845c == null || !m8845c.m8821O() || super.getHint() != null || !C4854d.m9398a()) {
            return;
        }
        setHint("");
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m8844d()), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t) {
        super.setAdapter(t);
        this.f19323d.mo25492o(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        AccessibilityManager accessibilityManager = this.f19324e;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            super.showDropDown();
        } else {
            this.f19323d.show();
        }
    }
}
