package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: a */
    private ViewOffsetHelper f21794a;

    /* renamed from: b */
    private int f21795b = 0;

    /* renamed from: c */
    private int f21796c = 0;

    public ViewOffsetBehavior() {
    }

    public ViewOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo6159a(CoordinatorLayout coordinatorLayout, V v, int i) {
        mo15396b(coordinatorLayout, (CoordinatorLayout) v, i);
        if (this.f21794a == null) {
            this.f21794a = new ViewOffsetHelper(v);
        }
        this.f21794a.m15393a();
        int i2 = this.f21795b;
        if (i2 != 0) {
            this.f21794a.m15392a(i2);
            this.f21795b = 0;
        }
        int i3 = this.f21796c;
        if (i3 == 0) {
            return true;
        }
        this.f21794a.m15390b(i3);
        this.f21796c = 0;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo15396b(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.m36580b(v, i);
    }

    /* renamed from: b */
    public boolean mo15397b(int i) {
        ViewOffsetHelper aVar = this.f21794a;
        if (aVar != null) {
            return aVar.m15392a(i);
        }
        this.f21795b = i;
        return false;
    }

    /* renamed from: a */
    public boolean mo15398a(int i) {
        ViewOffsetHelper aVar = this.f21794a;
        if (aVar != null) {
            return aVar.m15390b(i);
        }
        this.f21796c = i;
        return false;
    }

    /* renamed from: e */
    public int mo15394e() {
        ViewOffsetHelper aVar = this.f21794a;
        if (aVar != null) {
            return aVar.m15391b();
        }
        return 0;
    }

    /* renamed from: d */
    public int mo15395d() {
        ViewOffsetHelper aVar = this.f21794a;
        if (aVar != null) {
            return aVar.m15389c();
        }
        return 0;
    }
}
