package com.faceunity.beautycontrolview;

import android.content.Context;
import android.support.annotation.IdRes;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.faceunity.beautycontrolview.BeautyBox;

/* loaded from: classes.dex */
public class BeautyBoxGroup extends LinearLayout {
    private BeautyBox.b b;
    private c d;
    private d e;
    private int a = -1;
    private boolean c = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b implements BeautyBox.b {
        private b() {
        }

        @Override // com.faceunity.beautycontrolview.BeautyBox.b
        public void a(BeautyBox beautyBox, boolean z) {
            if (!BeautyBoxGroup.this.c) {
                int id = beautyBox.getId();
                BeautyBoxGroup.this.c = true;
                if (!(BeautyBoxGroup.this.a == -1 || BeautyBoxGroup.this.a == id)) {
                    BeautyBoxGroup beautyBoxGroup = BeautyBoxGroup.this;
                    beautyBoxGroup.b(beautyBoxGroup.a, false);
                }
                BeautyBoxGroup.this.c = false;
                BeautyBoxGroup.this.a(id, z);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void onCheckedChanged(BeautyBoxGroup beautyBoxGroup, @IdRes int i, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d implements ViewGroup.OnHierarchyChangeListener {
        private ViewGroup.OnHierarchyChangeListener a;

        private d() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view == BeautyBoxGroup.this && (view2 instanceof BeautyBox)) {
                if (view2.getId() == -1) {
                    view2.setId(View.generateViewId());
                }
                ((BeautyBox) view2).setOnCheckedChangeListener(BeautyBoxGroup.this.b);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            if (view == BeautyBoxGroup.this && (view2 instanceof BeautyBox)) {
                ((BeautyBox) view2).setOnCheckedChangeListener(null);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public BeautyBoxGroup(Context context) {
        super(context);
        setOrientation(1);
        a();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof BeautyBox) {
            BeautyBox beautyBox = (BeautyBox) view;
            if (beautyBox.isChecked()) {
                this.c = true;
                int i2 = this.a;
                if (i2 != -1) {
                    b(i2, false);
                }
                this.c = false;
                a(beautyBox.getId(), false);
            }
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return BeautyBoxGroup.class.getName();
    }

    @IdRes
    public int getCheckedBeautyBoxId() {
        return this.a;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i = this.a;
        if (i != -1) {
            this.c = true;
            b(i, true);
            this.c = false;
            a(this.a, true);
        }
    }

    public void setOnCheckedChangeListener(c cVar) {
        this.d = cVar;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.e.a = onHierarchyChangeListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, boolean z) {
        View findViewById = findViewById(i);
        if (findViewById != null && (findViewById instanceof BeautyBox)) {
            BeautyBox beautyBox = (BeautyBox) findViewById;
            if (z) {
                beautyBox.setBackgroundImg(R$drawable.control_beauty_select);
                beautyBox.setSelect(true);
                return;
            }
            beautyBox.a();
            beautyBox.setSelect(false);
        }
    }

    private void a() {
        this.b = new b();
        this.e = new d();
        super.setOnHierarchyChangeListener(this.e);
    }

    public BeautyBoxGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public void a(@IdRes int i) {
        if (i == -1 || i != this.a) {
            int i2 = this.a;
            if (i2 != -1) {
                b(i2, false);
            }
            if (i != -1) {
                b(i, true);
            }
            a(i, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(@IdRes int i, boolean z) {
        this.a = i;
        b(this.a, true);
        c cVar = this.d;
        if (cVar != null) {
            cVar.onCheckedChanged(this, this.a, z);
        }
    }
}
