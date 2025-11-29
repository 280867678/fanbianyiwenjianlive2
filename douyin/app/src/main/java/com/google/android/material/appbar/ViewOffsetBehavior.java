package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: a  reason: collision with root package name */
    private a f6790a;

    /* renamed from: b  reason: collision with root package name */
    private int f6791b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f6792c = 0;

    public ViewOffsetBehavior() {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean a(CoordinatorLayout coordinatorLayout, V v, int i) {
        b(coordinatorLayout, (CoordinatorLayout) v, i);
        if (this.f6790a == null) {
            this.f6790a = new a(v);
        }
        this.f6790a.e();
        int i2 = this.f6791b;
        if (i2 != 0) {
            this.f6790a.b(i2);
            this.f6791b = 0;
        }
        int i3 = this.f6792c;
        if (i3 == 0) {
            return true;
        }
        this.f6790a.a(i3);
        this.f6792c = 0;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.c(v, i);
    }

    public int c() {
        a aVar = this.f6790a;
        if (aVar != null) {
            return aVar.d();
        }
        return 0;
    }

    public boolean b(int i) {
        a aVar = this.f6790a;
        if (aVar != null) {
            return aVar.b(i);
        }
        this.f6791b = i;
        return false;
    }

    public ViewOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public int b() {
        a aVar = this.f6790a;
        if (aVar != null) {
            return aVar.c();
        }
        return 0;
    }

    public boolean a(int i) {
        a aVar = this.f6790a;
        if (aVar != null) {
            return aVar.a(i);
        }
        this.f6792c = i;
        return false;
    }
}
