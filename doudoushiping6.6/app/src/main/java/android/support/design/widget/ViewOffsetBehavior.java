package android.support.design.widget;

import android.content.Context;
import android.support.design.widget.CoordinatorLayout;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: a */
    private C0452m f1470a;

    /* renamed from: b */
    private int f1471b = 0;

    /* renamed from: c */
    private int f1472c = 0;

    public ViewOffsetBehavior() {
    }

    public ViewOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo35614a(CoordinatorLayout coordinatorLayout, V v, int i) {
        mo71283b(coordinatorLayout, (CoordinatorLayout) v, i);
        if (this.f1470a == null) {
            this.f1470a = new C0452m(v);
        }
        this.f1470a.m71141a();
        int i2 = this.f1471b;
        if (i2 != 0) {
            this.f1470a.m71140a(i2);
            this.f1471b = 0;
        }
        int i3 = this.f1472c;
        if (i3 == 0) {
            return true;
        }
        this.f1470a.m71138b(i3);
        this.f1472c = 0;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo71283b(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.m71495a(v, i);
    }

    /* renamed from: b */
    public boolean mo71284b(int i) {
        C0452m mVar = this.f1470a;
        if (mVar != null) {
            return mVar.m71140a(i);
        }
        this.f1471b = i;
        return false;
    }

    /* renamed from: a */
    public boolean mo71285a(int i) {
        C0452m mVar = this.f1470a;
        if (mVar != null) {
            return mVar.m71138b(i);
        }
        this.f1472c = i;
        return false;
    }

    /* renamed from: d */
    public int mo71281d() {
        C0452m mVar = this.f1470a;
        if (mVar != null) {
            return mVar.m71139b();
        }
        return 0;
    }

    /* renamed from: c */
    public int mo71282c() {
        C0452m mVar = this.f1470a;
        if (mVar != null) {
            return mVar.m71137c();
        }
        return 0;
    }
}
