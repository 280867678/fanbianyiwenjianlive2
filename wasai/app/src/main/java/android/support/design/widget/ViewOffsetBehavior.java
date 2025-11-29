package android.support.design.widget;

import android.content.Context;
import android.support.design.widget.CoordinatorLayout;
import android.util.AttributeSet;
import android.view.View;

/* renamed from: android.support.design.widget.o */
/* loaded from: classes.dex */
class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.AbstractC0176b<V> {

    /* renamed from: a */
    private ViewOffsetHelper f1508a;

    /* renamed from: b */
    private int f1509b = 0;

    /* renamed from: c */
    private int f1510c = 0;

    public ViewOffsetBehavior() {
    }

    public ViewOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: a */
    public boolean mo24943a(CoordinatorLayout coordinatorLayout, V v, int i) {
        mo24941b(coordinatorLayout, (CoordinatorLayout) v, i);
        if (this.f1508a == null) {
            this.f1508a = new ViewOffsetHelper(v);
        }
        this.f1508a.m24940a();
        int i2 = this.f1509b;
        if (i2 != 0) {
            this.f1508a.m24939a(i2);
            this.f1509b = 0;
        }
        int i3 = this.f1510c;
        if (i3 == 0) {
            return true;
        }
        this.f1508a.m24937b(i3);
        this.f1510c = 0;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo24941b(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.m25307a(v, i);
    }

    /* renamed from: a */
    public boolean mo24944a(int i) {
        ViewOffsetHelper pVar = this.f1508a;
        if (pVar != null) {
            return pVar.m24939a(i);
        }
        this.f1509b = i;
        return false;
    }

    /* renamed from: b */
    public int mo24942b() {
        ViewOffsetHelper pVar = this.f1508a;
        if (pVar != null) {
            return pVar.m24938b();
        }
        return 0;
    }
}
