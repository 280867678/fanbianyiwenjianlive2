package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: a */
    private ViewOffsetHelper f23820a;

    /* renamed from: b */
    private int f23821b = 0;

    /* renamed from: c */
    private int f23822c = 0;

    public ViewOffsetBehavior() {
    }

    public ViewOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo6088a(CoordinatorLayout coordinatorLayout, V v, int i) {
        mo17981b(coordinatorLayout, (CoordinatorLayout) v, i);
        if (this.f23820a == null) {
            this.f23820a = new ViewOffsetHelper(v);
        }
        this.f23820a.m17978a();
        int i2 = this.f23821b;
        if (i2 != 0) {
            this.f23820a.m17977a(i2);
            this.f23821b = 0;
        }
        int i3 = this.f23822c;
        if (i3 == 0) {
            return true;
        }
        this.f23820a.m17975b(i3);
        this.f23822c = 0;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo17981b(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.m40415b(v, i);
    }

    /* renamed from: b */
    public boolean mo17982b(int i) {
        ViewOffsetHelper aVar = this.f23820a;
        if (aVar != null) {
            return aVar.m17977a(i);
        }
        this.f23821b = i;
        return false;
    }

    /* renamed from: a */
    public boolean mo17983a(int i) {
        ViewOffsetHelper aVar = this.f23820a;
        if (aVar != null) {
            return aVar.m17975b(i);
        }
        this.f23822c = i;
        return false;
    }

    /* renamed from: e */
    public int mo17979e() {
        ViewOffsetHelper aVar = this.f23820a;
        if (aVar != null) {
            return aVar.m17976b();
        }
        return 0;
    }

    /* renamed from: d */
    public int mo17980d() {
        ViewOffsetHelper aVar = this.f23820a;
        if (aVar != null) {
            return aVar.m17974c();
        }
        return 0;
    }
}
