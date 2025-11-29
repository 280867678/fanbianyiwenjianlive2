package b.b.a.a.d;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: classes.dex */
public class h<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a  reason: collision with root package name */
    public i f2075a;

    /* renamed from: b  reason: collision with root package name */
    public int f2076b = 0;

    public h() {
    }

    public h(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public int B() {
        i iVar = this.f2075a;
        if (iVar != null) {
            return iVar.f2080d;
        }
        return 0;
    }

    public void C(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.r(v, i);
    }

    public boolean D(int i) {
        i iVar = this.f2075a;
        if (iVar == null) {
            this.f2076b = i;
            return false;
        } else if (iVar.f2080d == i) {
            return false;
        } else {
            iVar.f2080d = i;
            iVar.a();
            return true;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v, int i) {
        C(coordinatorLayout, v, i);
        if (this.f2075a == null) {
            this.f2075a = new i(v);
        }
        i iVar = this.f2075a;
        iVar.f2078b = iVar.f2077a.getTop();
        iVar.f2079c = iVar.f2077a.getLeft();
        this.f2075a.a();
        int i2 = this.f2076b;
        if (i2 == 0) {
            return true;
        }
        i iVar2 = this.f2075a;
        if (iVar2.f2080d != i2) {
            iVar2.f2080d = i2;
            iVar2.a();
        }
        this.f2076b = 0;
        return true;
    }
}
