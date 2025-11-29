package tencent.p713w7;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: tencent.w7.h */
/* loaded from: classes.dex */
public class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.AbstractC0108c<V> {

    /* renamed from: a */
    public ViewOffsetHelper f23597a;

    /* renamed from: b */
    public int f23598b = 0;

    public ViewOffsetBehavior() {
    }

    /* renamed from: B */
    public int m1834B() {
        ViewOffsetHelper iVar = this.f23597a;
        if (iVar != null) {
            return iVar.f23602d;
        }
        return 0;
    }

    /* renamed from: C */
    public void mo1833C(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.m12343w(v, i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: k */
    public boolean mo1832k(CoordinatorLayout coordinatorLayout, V v, int i) {
        mo1833C(coordinatorLayout, v, i);
        if (this.f23597a == null) {
            this.f23597a = new ViewOffsetHelper(v);
        }
        ViewOffsetHelper iVar = this.f23597a;
        iVar.f23600b = iVar.f23599a.getTop();
        iVar.f23601c = iVar.f23599a.getLeft();
        this.f23597a.m1831a();
        int i2 = this.f23598b;
        if (i2 == 0) {
            return true;
        }
        this.f23597a.m1830b(i2);
        this.f23598b = 0;
        return true;
    }

    public ViewOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
