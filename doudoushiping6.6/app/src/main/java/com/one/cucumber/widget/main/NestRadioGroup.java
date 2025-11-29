package com.one.cucumber.widget.main;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;

/* loaded from: classes4.dex */
public class NestRadioGroup extends LinearLayout {

    /* renamed from: b */
    private CompoundButton.OnCheckedChangeListener f37883b;

    /* renamed from: d */
    private AbstractC11073b f37885d;

    /* renamed from: e */
    private ViewGroup$OnHierarchyChangeListenerC11074c f37886e;

    /* renamed from: a */
    private int f37882a = -1;

    /* renamed from: c */
    private boolean f37884c = false;

    /* renamed from: com.one.cucumber.widget.main.NestRadioGroup$b */
    /* loaded from: classes4.dex */
    public interface AbstractC11073b {
        void onCheckedChanged(NestRadioGroup nestRadioGroup, int i);
    }

    public NestRadioGroup(Context context) {
        super(context);
        m34792b();
    }

    public NestRadioGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m34792b();
    }

    /* renamed from: b */
    private void m34792b() {
        this.f37882a = -1;
        setOrientation(0);
        this.f37883b = new C11072a();
        this.f37886e = new ViewGroup$OnHierarchyChangeListenerC11074c();
        super.setOnHierarchyChangeListener(this.f37886e);
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f37886e.f37889b = onHierarchyChangeListener;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i = this.f37882a;
        if (i != -1) {
            this.f37884c = true;
            m34799a(i, true);
            this.f37884c = false;
            setCheckedId(this.f37882a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static CompoundButton m34791b(View view) {
        if (view instanceof CompoundButton) {
            return (CompoundButton) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            CompoundButton b = m34791b(viewGroup.getChildAt(i));
            if (b != null) {
                return b;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        CompoundButton b = m34791b(view);
        if (b != null && b.isChecked()) {
            this.f37884c = true;
            int i2 = this.f37882a;
            if (i2 != -1) {
                m34799a(i2, false);
            }
            this.f37884c = false;
            setCheckedId(b.getId());
        }
        super.addView(view, i, layoutParams);
    }

    /* renamed from: a */
    public void m34800a(int i) {
        if (i == -1 || i != this.f37882a) {
            int i2 = this.f37882a;
            if (i2 != -1) {
                m34799a(i2, false);
            }
            if (i != -1) {
                m34799a(i, true);
            }
            setCheckedId(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedId(int i) {
        this.f37882a = i;
        AbstractC11073b bVar = this.f37885d;
        if (bVar != null) {
            bVar.onCheckedChanged(this, this.f37882a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m34799a(int i, boolean z) {
        View findViewById = findViewById(i);
        if (findViewById != null && (findViewById instanceof CompoundButton)) {
            ((CompoundButton) findViewById).setChecked(z);
        }
    }

    public int getCheckedRadioButtonId() {
        return this.f37882a;
    }

    /* renamed from: a */
    public void m34801a() {
        m34800a(-1);
    }

    public void setOnCheckedChangeListener(AbstractC11073b bVar) {
        this.f37885d = bVar;
    }

    /* renamed from: a */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    /* loaded from: classes4.dex */
    public static class LayoutParams extends LinearLayout.LayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(int i, int i2, float f) {
            super(i, i2, f);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        @Override // android.view.ViewGroup.LayoutParams
        protected void setBaseAttributes(TypedArray typedArray, int i, int i2) {
            if (typedArray.hasValue(i)) {
                this.width = typedArray.getLayoutDimension(i, "layout_width");
            } else {
                this.width = -2;
            }
            if (typedArray.hasValue(i2)) {
                this.height = typedArray.getLayoutDimension(i2, "layout_height");
            } else {
                this.height = -2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.widget.main.NestRadioGroup$a */
    /* loaded from: classes4.dex */
    public class C11072a implements CompoundButton.OnCheckedChangeListener {
        private C11072a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (!NestRadioGroup.this.f37884c) {
                NestRadioGroup.this.f37884c = true;
                if (NestRadioGroup.this.f37882a != -1) {
                    NestRadioGroup nestRadioGroup = NestRadioGroup.this;
                    nestRadioGroup.m34799a(nestRadioGroup.f37882a, false);
                }
                NestRadioGroup.this.f37884c = false;
                NestRadioGroup.this.setCheckedId(compoundButton.getId());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.widget.main.NestRadioGroup$c */
    /* loaded from: classes4.dex */
    public class ViewGroup$OnHierarchyChangeListenerC11074c implements ViewGroup.OnHierarchyChangeListener {

        /* renamed from: b */
        private ViewGroup.OnHierarchyChangeListener f37889b;

        private ViewGroup$OnHierarchyChangeListenerC11074c() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        @TargetApi(17)
        public void onChildViewAdded(View view, View view2) {
            CompoundButton b;
            if (view == NestRadioGroup.this && (b = NestRadioGroup.m34791b(view2)) != null) {
                if (b.getId() == -1 && Build.VERSION.SDK_INT >= 17) {
                    b.setId(View.generateViewId());
                }
                b.setOnCheckedChangeListener(NestRadioGroup.this.f37883b);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f37889b;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CompoundButton b;
            if (view == NestRadioGroup.this && (b = NestRadioGroup.m34791b(view2)) != null) {
                b.setOnCheckedChangeListener(null);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f37889b;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }
}
