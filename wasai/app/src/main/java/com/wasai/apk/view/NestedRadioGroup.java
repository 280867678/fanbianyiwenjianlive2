package com.wasai.apk.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class NestedRadioGroup extends LinearLayout {

    /* renamed from: b */
    private CompoundButton.OnCheckedChangeListener f23288b;

    /* renamed from: d */
    private AbstractC6102c f23290d;

    /* renamed from: e */
    private ViewGroup$OnHierarchyChangeListenerC6103d f23291e;

    /* renamed from: a */
    private int f23287a = -1;

    /* renamed from: c */
    private boolean f23289c = false;

    /* renamed from: com.wasai.apk.view.NestedRadioGroup$c */
    /* loaded from: classes2.dex */
    public interface AbstractC6102c {
        void onCheckedChanged(NestedRadioGroup nestedRadioGroup, int i);
    }

    public NestedRadioGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m3644a();
    }

    /* renamed from: a */
    private void m3644a() {
        this.f23288b = new C6100a();
        this.f23291e = new ViewGroup$OnHierarchyChangeListenerC6103d();
        super.setOnHierarchyChangeListener(this.f23291e);
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f23291e.f23294b = onHierarchyChangeListener;
    }

    public void setCheckWithoutNotif(int i) {
        if (i == -1 || i != this.f23287a) {
            this.f23289c = true;
            int i2 = this.f23287a;
            if (i2 != -1) {
                m3643a(i2, false);
            }
            if (i != -1) {
                m3643a(i, true);
            }
            this.f23287a = i;
            this.f23289c = false;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        List<RadioButton> a = m3641a(view);
        if (a != null && a.size() > 0) {
            for (RadioButton radioButton : a) {
                if (radioButton.isChecked()) {
                    this.f23289c = true;
                    int i2 = this.f23287a;
                    if (i2 != -1) {
                        m3643a(i2, false);
                    }
                    this.f23289c = false;
                    setCheckedId(radioButton.getId());
                }
            }
        }
        super.addView(view, i, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public List<RadioButton> m3641a(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof RadioButton) {
            arrayList.add((RadioButton) view);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                arrayList.addAll(m3641a(viewGroup.getChildAt(i)));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedId(int i) {
        this.f23287a = i;
        AbstractC6102c cVar = this.f23290d;
        if (cVar != null) {
            cVar.onCheckedChanged(this, this.f23287a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3643a(int i, boolean z) {
        View findViewById = findViewById(i);
        if (findViewById != null && (findViewById instanceof RadioButton)) {
            ((RadioButton) findViewById).setChecked(z);
        }
    }

    public int getCheckedRadioButtonId() {
        return this.f23287a;
    }

    public void setOnCheckedChangeListener(AbstractC6102c cVar) {
        this.f23290d = cVar;
    }

    /* renamed from: a */
    public C6101b generateLayoutParams(AttributeSet attributeSet) {
        return new C6101b(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C6101b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new C6101b(-2, -2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(NestedRadioGroup.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(NestedRadioGroup.class.getName());
    }

    /* renamed from: com.wasai.apk.view.NestedRadioGroup$b */
    /* loaded from: classes2.dex */
    public static class C6101b extends LinearLayout.LayoutParams {
        public C6101b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C6101b(int i, int i2) {
            super(i, i2);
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
    /* renamed from: com.wasai.apk.view.NestedRadioGroup$a */
    /* loaded from: classes2.dex */
    public class C6100a implements CompoundButton.OnCheckedChangeListener {
        private C6100a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (!NestedRadioGroup.this.f23289c) {
                NestedRadioGroup.this.f23289c = true;
                if (NestedRadioGroup.this.f23287a != -1) {
                    NestedRadioGroup nestedRadioGroup = NestedRadioGroup.this;
                    nestedRadioGroup.m3643a(nestedRadioGroup.f23287a, false);
                }
                NestedRadioGroup.this.f23289c = false;
                NestedRadioGroup.this.setCheckedId(compoundButton.getId());
                NestedRadioGroup.this.requestLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.wasai.apk.view.NestedRadioGroup$d */
    /* loaded from: classes2.dex */
    public class ViewGroup$OnHierarchyChangeListenerC6103d implements ViewGroup.OnHierarchyChangeListener {

        /* renamed from: b */
        private ViewGroup.OnHierarchyChangeListener f23294b;

        private ViewGroup$OnHierarchyChangeListenerC6103d() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        @SuppressLint({"NewApi"})
        public void onChildViewAdded(View view, View view2) {
            List<RadioButton> a;
            NestedRadioGroup nestedRadioGroup = NestedRadioGroup.this;
            if (view == nestedRadioGroup && (a = nestedRadioGroup.m3641a(view2)) != null && a.size() > 0) {
                for (RadioButton radioButton : a) {
                    if (radioButton.getId() == -1 && Build.VERSION.SDK_INT >= 17) {
                        radioButton.setId(View.generateViewId());
                    }
                    radioButton.setOnCheckedChangeListener(NestedRadioGroup.this.f23288b);
                }
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f23294b;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            List<RadioButton> a;
            NestedRadioGroup nestedRadioGroup = NestedRadioGroup.this;
            if (view == nestedRadioGroup && (a = nestedRadioGroup.m3641a(view2)) != null && a.size() > 0) {
                for (RadioButton radioButton : a) {
                    radioButton.setOnCheckedChangeListener(null);
                }
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f23294b;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }
}
