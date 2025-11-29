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
import com.qq.ssw6.R;
import java.util.Locale;
import tencent.p342k8.ThemeEnforcement;
import tencent.p488p.C4251y;
import tencent.p651u7.C5582a;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class MaterialAutoCompleteTextView extends AppCompatAutoCompleteTextView {

    /* renamed from: d */
    public final C4251y f2460d;

    /* renamed from: e */
    public final AccessibilityManager f2461e;

    /* renamed from: f */
    public final Rect f2462f;

    /* renamed from: com.google.android.material.textfield.MaterialAutoCompleteTextView$a */
    /* loaded from: classes.dex */
    public class C0434a implements AdapterView.OnItemClickListener {
        public C0434a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            Object obj;
            View view2 = null;
            if (i < 0) {
                C4251y yVar = MaterialAutoCompleteTextView.this.f2460d;
                if (!yVar.isShowing()) {
                    obj = null;
                } else {
                    obj = yVar.f16827c.getSelectedItem();
                }
            } else {
                obj = MaterialAutoCompleteTextView.this.getAdapter().getItem(i);
            }
            MaterialAutoCompleteTextView.m11696a(MaterialAutoCompleteTextView.this, obj);
            AdapterView.OnItemClickListener onItemClickListener = MaterialAutoCompleteTextView.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i < 0) {
                    C4251y yVar2 = MaterialAutoCompleteTextView.this.f2460d;
                    if (yVar2.isShowing()) {
                        view2 = yVar2.f16827c.getSelectedView();
                    }
                    view = view2;
                    C4251y yVar3 = MaterialAutoCompleteTextView.this.f2460d;
                    i = !yVar3.isShowing() ? -1 : yVar3.f16827c.getSelectedItemPosition();
                    C4251y yVar4 = MaterialAutoCompleteTextView.this.f2460d;
                    j = !yVar4.isShowing() ? Long.MIN_VALUE : yVar4.f16827c.getSelectedItemId();
                }
                onItemClickListener.onItemClick(MaterialAutoCompleteTextView.this.f2460d.f16827c, view, i, j);
            }
            MaterialAutoCompleteTextView.this.f2460d.dismiss();
        }
    }

    public MaterialAutoCompleteTextView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public static void m11696a(MaterialAutoCompleteTextView materialAutoCompleteTextView, Object obj) {
        materialAutoCompleteTextView.setText(materialAutoCompleteTextView.convertSelectionToString(obj), false);
    }

    /* renamed from: b */
    public final TextInputLayout m11695b() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout b = m11695b();
        if (b == null || !b.f2469C) {
            return super.getHint();
        }
        return b.getHint();
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout b = m11695b();
        if (b != null && b.f2469C && super.getHint() == null && Build.MANUFACTURER.toLowerCase(Locale.ENGLISH).equals("meizu")) {
            setHint("");
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            int measuredWidth = getMeasuredWidth();
            ListAdapter adapter = getAdapter();
            TextInputLayout b = m11695b();
            int i3 = 0;
            if (!(adapter == null || b == null)) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
                C4251y yVar = this.f2460d;
                int min = Math.min(adapter.getCount(), Math.max(0, !yVar.isShowing() ? -1 : yVar.f16827c.getSelectedItemPosition()) + 15);
                View view = null;
                int i4 = 0;
                for (int max = Math.max(0, min - 15); max < min; max++) {
                    int itemViewType = adapter.getItemViewType(max);
                    if (itemViewType != i3) {
                        view = null;
                        i3 = itemViewType;
                    }
                    view = adapter.getView(max, view, b);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    }
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 = Math.max(i4, view.getMeasuredWidth());
                }
                Drawable d = this.f2460d.m5071d();
                if (d != null) {
                    d.getPadding(this.f2462f);
                    Rect rect = this.f2462f;
                    i4 += rect.left + rect.right;
                }
                i3 = b.getEndIconView().getMeasuredWidth() + i4;
            }
            setMeasuredDimension(Math.min(Math.max(measuredWidth, i3), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t) {
        super.setAdapter(t);
        this.f2460d.mo5065n(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        AccessibilityManager accessibilityManager = this.f2461e;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            super.showDropDown();
        } else {
            this.f2460d.show();
        }
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 0), attributeSet, i);
        this.f2462f = new Rect();
        Context context2 = getContext();
        TypedArray d = ThemeEnforcement.m7401d(context2, attributeSet, C5582a.f21262x, i, 2131755649, new int[0]);
        if (d.hasValue(0) && d.getInt(0, 0) == 0) {
            setKeyListener(null);
        }
        this.f2461e = (AccessibilityManager) context2.getSystemService("accessibility");
        C4251y yVar = new C4251y(context2, null, R.attr.listPopupWindowStyle, 0);
        this.f2460d = yVar;
        yVar.m5062q(true);
        yVar.f16840p = this;
        yVar.f16850z.setInputMethodMode(2);
        yVar.mo5065n(getAdapter());
        yVar.f16841q = new C0434a();
        d.recycle();
    }
}
