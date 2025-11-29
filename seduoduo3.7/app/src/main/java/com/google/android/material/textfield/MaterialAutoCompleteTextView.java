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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.ListPopupWindow;
import com.google.android.material.C3162R;
import com.google.android.material.internal.ManufacturerUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class MaterialAutoCompleteTextView extends AppCompatAutoCompleteTextView {
    @NonNull

    /* renamed from: d */
    public final ListPopupWindow f23781d;
    @Nullable

    /* renamed from: e */
    public final AccessibilityManager f23782e;
    @NonNull

    /* renamed from: f */
    public final Rect f23783f;

    public MaterialAutoCompleteTextView(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public final int m19627b() {
        ListAdapter adapter = getAdapter();
        TextInputLayout a = m19631a();
        int i = 0;
        if (adapter == null || a == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int min = Math.min(adapter.getCount(), Math.max(0, this.f23781d.m41847k()) + 15);
        View view = null;
        int i2 = 0;
        for (int max = Math.max(0, min - 15); max < min; max++) {
            int itemViewType = adapter.getItemViewType(max);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = adapter.getView(max, view, a);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i2 = Math.max(i2, view.getMeasuredWidth());
        }
        Drawable c = this.f23781d.m41863c();
        if (c != null) {
            c.getPadding(this.f23783f);
            Rect rect = this.f23783f;
            i2 += rect.left + rect.right;
        }
        return i2 + a.getEndIconView().getMeasuredWidth();
    }

    @Override // android.widget.TextView
    @Nullable
    public CharSequence getHint() {
        TextInputLayout a = m19631a();
        if (a == null || !a.m19542u()) {
            return super.getHint();
        }
        return a.getHint();
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout a = m19631a();
        if (a != null && a.m19542u() && super.getHint() == null && ManufacturerUtils.m20581c()) {
            setHint("");
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m19627b()), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(@Nullable T t) {
        super.setAdapter(t);
        this.f23781d.mo41868a(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        AccessibilityManager accessibilityManager = this.f23782e;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            super.showDropDown();
        } else {
            this.f23781d.show();
        }
    }

    public MaterialAutoCompleteTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.autoCompleteTextViewStyle);
    }

    public MaterialAutoCompleteTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, 0), attributeSet, i);
        this.f23783f = new Rect();
        Context context2 = getContext();
        TypedArray c = ThemeEnforcement.m20497c(context2, attributeSet, C3162R.styleable.MaterialAutoCompleteTextView, i, C3162R.C3169style.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        if (c.hasValue(C3162R.styleable.MaterialAutoCompleteTextView_android_inputType) && c.getInt(C3162R.styleable.MaterialAutoCompleteTextView_android_inputType, 0) == 0) {
            setKeyListener(null);
        }
        this.f23782e = (AccessibilityManager) context2.getSystemService("accessibility");
        this.f23781d = new ListPopupWindow(context2);
        this.f23781d.m41866a(true);
        this.f23781d.m41871a(this);
        this.f23781d.m41854g(2);
        this.f23781d.mo41868a(getAdapter());
        this.f23781d.m41869a(new AdapterView.OnItemClickListener() { // from class: com.google.android.material.textfield.MaterialAutoCompleteTextView.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                MaterialAutoCompleteTextView.this.m19628a(i2 < 0 ? MaterialAutoCompleteTextView.this.f23781d.m41851i() : MaterialAutoCompleteTextView.this.getAdapter().getItem(i2));
                AdapterView.OnItemClickListener onItemClickListener = MaterialAutoCompleteTextView.this.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i2 < 0) {
                        view = MaterialAutoCompleteTextView.this.f23781d.m41846l();
                        i2 = MaterialAutoCompleteTextView.this.f23781d.m41847k();
                        j = MaterialAutoCompleteTextView.this.f23781d.m41849j();
                    }
                    onItemClickListener.onItemClick(MaterialAutoCompleteTextView.this.f23781d.mo41859e(), view, i2, j);
                }
                MaterialAutoCompleteTextView.this.f23781d.dismiss();
            }
        });
        c.recycle();
    }

    @Nullable
    /* renamed from: a */
    public final TextInputLayout m19631a() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final <T extends ListAdapter & Filterable> void m19628a(Object obj) {
        if (Build.VERSION.SDK_INT >= 17) {
            setText(convertSelectionToString(obj), false);
            return;
        }
        ListAdapter adapter = getAdapter();
        setAdapter(null);
        setText(convertSelectionToString(obj));
        setAdapter(adapter);
    }
}
