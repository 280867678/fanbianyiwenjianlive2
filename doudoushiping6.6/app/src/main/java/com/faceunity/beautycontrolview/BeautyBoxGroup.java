package com.faceunity.beautycontrolview;

import android.content.Context;
import android.support.annotation.AbstractC0248v;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.faceunity.beautycontrolview.BeautyBox;

/* loaded from: classes4.dex */
public class BeautyBoxGroup extends LinearLayout {

    /* renamed from: a */
    private static final String f13659a = "BeautyBoxGroup";

    /* renamed from: c */
    private BeautyBox.AbstractC4687a f13661c;

    /* renamed from: e */
    private AbstractC4690b f13663e;

    /* renamed from: f */
    private ViewGroup$OnHierarchyChangeListenerC4691c f13664f;

    /* renamed from: b */
    private int f13660b = -1;

    /* renamed from: d */
    private boolean f13662d = false;

    /* renamed from: com.faceunity.beautycontrolview.BeautyBoxGroup$b */
    /* loaded from: classes4.dex */
    public interface AbstractC4690b {
        void onCheckedChanged(BeautyBoxGroup beautyBoxGroup, @AbstractC0248v int i, boolean z);
    }

    public BeautyBoxGroup(Context context) {
        super(context);
        setOrientation(1);
        m55107b();
    }

    public BeautyBoxGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m55107b();
    }

    /* renamed from: b */
    private void m55107b() {
        this.f13661c = new C4689a();
        this.f13664f = new ViewGroup$OnHierarchyChangeListenerC4691c();
        super.setOnHierarchyChangeListener(this.f13664f);
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f13664f.f13667b = onHierarchyChangeListener;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i = this.f13660b;
        if (i != -1) {
            this.f13662d = true;
            m55106b(i, true);
            this.f13662d = false;
            m55111a(this.f13660b, true);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof BeautyBox) {
            BeautyBox beautyBox = (BeautyBox) view;
            if (beautyBox.isChecked()) {
                this.f13662d = true;
                int i2 = this.f13660b;
                if (i2 != -1) {
                    m55106b(i2, false);
                }
                this.f13662d = false;
                m55111a(beautyBox.getId(), false);
            }
        }
        super.addView(view, i, layoutParams);
    }

    /* renamed from: a */
    public void m55112a(@AbstractC0248v int i) {
        if (i == -1 || i != this.f13660b) {
            int i2 = this.f13660b;
            if (i2 != -1) {
                m55106b(i2, false);
            }
            if (i != -1) {
                m55106b(i, true);
            }
            m55111a(i, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m55111a(@AbstractC0248v int i, boolean z) {
        this.f13660b = i;
        m55106b(this.f13660b, true);
        AbstractC4690b bVar = this.f13663e;
        if (bVar != null) {
            bVar.onCheckedChanged(this, this.f13660b, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m55106b(int i, boolean z) {
        View findViewById = findViewById(i);
        if (findViewById != null && (findViewById instanceof BeautyBox)) {
            BeautyBox beautyBox = (BeautyBox) findViewById;
            if (z) {
                beautyBox.setBackgroundImg(C4696R.C4698drawable.control_beauty_select);
                beautyBox.setSelect(true);
                return;
            }
            beautyBox.m55114a();
            beautyBox.setSelect(false);
        }
    }

    @AbstractC0248v
    public int getCheckedBeautyBoxId() {
        return this.f13660b;
    }

    /* renamed from: a */
    public void m55113a() {
        m55112a(-1);
    }

    public void setOnCheckedChangeListener(AbstractC4690b bVar) {
        this.f13663e = bVar;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return BeautyBoxGroup.class.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.faceunity.beautycontrolview.BeautyBoxGroup$a */
    /* loaded from: classes4.dex */
    public class C4689a implements BeautyBox.AbstractC4687a {
        private C4689a() {
        }

        @Override // com.faceunity.beautycontrolview.BeautyBox.AbstractC4687a
        /* renamed from: a */
        public void mo55102a(BeautyBox beautyBox, boolean z) {
            if (!BeautyBoxGroup.this.f13662d) {
                int id = beautyBox.getId();
                BeautyBoxGroup.this.f13662d = true;
                if (!(BeautyBoxGroup.this.f13660b == -1 || BeautyBoxGroup.this.f13660b == id)) {
                    BeautyBoxGroup beautyBoxGroup = BeautyBoxGroup.this;
                    beautyBoxGroup.m55106b(beautyBoxGroup.f13660b, false);
                }
                BeautyBoxGroup.this.f13662d = false;
                BeautyBoxGroup.this.m55111a(id, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.faceunity.beautycontrolview.BeautyBoxGroup$c */
    /* loaded from: classes4.dex */
    public class ViewGroup$OnHierarchyChangeListenerC4691c implements ViewGroup.OnHierarchyChangeListener {

        /* renamed from: b */
        private ViewGroup.OnHierarchyChangeListener f13667b;

        private ViewGroup$OnHierarchyChangeListenerC4691c() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view == BeautyBoxGroup.this && (view2 instanceof BeautyBox)) {
                if (view2.getId() == -1) {
                    view2.setId(View.generateViewId());
                }
                ((BeautyBox) view2).setOnCheckedChangeListener(BeautyBoxGroup.this.f13661c);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f13667b;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            if (view == BeautyBoxGroup.this && (view2 instanceof BeautyBox)) {
                ((BeautyBox) view2).setOnCheckedChangeListener(null);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f13667b;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }
}
