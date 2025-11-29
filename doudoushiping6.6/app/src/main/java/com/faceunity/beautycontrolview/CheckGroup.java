package com.faceunity.beautycontrolview;

import android.content.Context;
import android.support.annotation.AbstractC0248v;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;

/* loaded from: classes4.dex */
public class CheckGroup extends LinearLayout {

    /* renamed from: a */
    private static final String f13668a = "CheckGroup";

    /* renamed from: c */
    private CompoundButton.OnCheckedChangeListener f13670c;

    /* renamed from: e */
    private AbstractC4694b f13672e;

    /* renamed from: f */
    private ViewGroup$OnHierarchyChangeListenerC4695c f13673f;

    /* renamed from: b */
    private int f13669b = -1;

    /* renamed from: d */
    private boolean f13671d = false;

    /* renamed from: com.faceunity.beautycontrolview.CheckGroup$b */
    /* loaded from: classes4.dex */
    public interface AbstractC4694b {
        void onCheckedChanged(CheckGroup checkGroup, @AbstractC0248v int i);
    }

    public CheckGroup(Context context) {
        super(context);
        setOrientation(1);
        m55093b();
    }

    public CheckGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m55093b();
    }

    /* renamed from: b */
    private void m55093b() {
        this.f13670c = new C4693a();
        this.f13673f = new ViewGroup$OnHierarchyChangeListenerC4695c();
        super.setOnHierarchyChangeListener(this.f13673f);
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f13673f.f13676b = onHierarchyChangeListener;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i = this.f13669b;
        if (i != -1) {
            this.f13671d = true;
            m55098a(i, true);
            this.f13671d = false;
            setCheckedId(this.f13669b);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) view;
            if (checkBox.isChecked()) {
                this.f13671d = true;
                int i2 = this.f13669b;
                if (i2 != -1) {
                    m55098a(i2, false);
                }
                this.f13671d = false;
                setCheckedId(checkBox.getId());
            }
        }
        super.addView(view, i, layoutParams);
    }

    /* renamed from: a */
    public void m55099a(@AbstractC0248v int i) {
        if (i == -1 || i != this.f13669b) {
            int i2 = this.f13669b;
            if (i2 != -1) {
                m55098a(i2, false);
            }
            if (i != -1) {
                m55098a(i, true);
            }
            setCheckedId(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedId(@AbstractC0248v int i) {
        this.f13669b = i;
        AbstractC4694b bVar = this.f13672e;
        if (bVar != null) {
            bVar.onCheckedChanged(this, this.f13669b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m55098a(int i, boolean z) {
        View findViewById = findViewById(i);
        if (findViewById != null && (findViewById instanceof CheckBox)) {
            ((CheckBox) findViewById).setChecked(z);
        }
    }

    @AbstractC0248v
    public int getCheckedCheckBoxId() {
        return this.f13669b;
    }

    /* renamed from: a */
    public void m55100a() {
        m55099a(-1);
    }

    public void setOnCheckedChangeListener(AbstractC4694b bVar) {
        this.f13672e = bVar;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return CheckGroup.class.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.faceunity.beautycontrolview.CheckGroup$a */
    /* loaded from: classes4.dex */
    public class C4693a implements CompoundButton.OnCheckedChangeListener {
        private C4693a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (!CheckGroup.this.f13671d) {
                int id = compoundButton.getId();
                CheckGroup.this.f13671d = true;
                if (!(CheckGroup.this.f13669b == -1 || CheckGroup.this.f13669b == id)) {
                    CheckGroup checkGroup = CheckGroup.this;
                    checkGroup.m55098a(checkGroup.f13669b, false);
                }
                CheckGroup.this.f13671d = false;
                CheckGroup checkGroup2 = CheckGroup.this;
                if (!z) {
                    id = -1;
                }
                checkGroup2.setCheckedId(id);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.faceunity.beautycontrolview.CheckGroup$c */
    /* loaded from: classes4.dex */
    public class ViewGroup$OnHierarchyChangeListenerC4695c implements ViewGroup.OnHierarchyChangeListener {

        /* renamed from: b */
        private ViewGroup.OnHierarchyChangeListener f13676b;

        private ViewGroup$OnHierarchyChangeListenerC4695c() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view == CheckGroup.this && (view2 instanceof CheckBox)) {
                if (view2.getId() == -1) {
                    view2.setId(View.generateViewId());
                }
                ((CheckBox) view2).setOnCheckedChangeListener(CheckGroup.this.f13670c);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f13676b;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            if (view == CheckGroup.this && (view2 instanceof CheckBox)) {
                ((CheckBox) view2).setOnCheckedChangeListener(null);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f13676b;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }
}
