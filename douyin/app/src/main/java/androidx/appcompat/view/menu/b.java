package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;

/* compiled from: BaseMenuPresenter.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public abstract class b implements m {
    protected Context o0;
    protected Context p0;
    protected f q0;
    protected LayoutInflater r0;
    protected LayoutInflater s0;
    private m.a t0;
    private int u0;
    private int v0;
    protected n w0;
    private int x0;

    public b(Context context, int i, int i2) {
        this.o0 = context;
        this.r0 = LayoutInflater.from(context);
        this.u0 = i;
        this.v0 = i2;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(Context context, f fVar) {
        this.p0 = context;
        this.s0 = LayoutInflater.from(this.p0);
        this.q0 = fVar;
    }

    public abstract void a(i iVar, n.a aVar);

    public boolean a(int i, i iVar) {
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean a(f fVar, i iVar) {
        return false;
    }

    public m.a b() {
        return this.t0;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean b(f fVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean d() {
        return false;
    }

    public n.a b(ViewGroup viewGroup) {
        return (n.a) this.r0.inflate(this.v0, viewGroup, false);
    }

    @Override // androidx.appcompat.view.menu.m
    public n a(ViewGroup viewGroup) {
        if (this.w0 == null) {
            this.w0 = (n) this.r0.inflate(this.u0, viewGroup, false);
            this.w0.a(this.q0);
            a(true);
        }
        return this.w0;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(boolean z) {
        ViewGroup viewGroup = (ViewGroup) this.w0;
        if (viewGroup != null) {
            f fVar = this.q0;
            int i = 0;
            if (fVar != null) {
                fVar.c();
                ArrayList<i> o = this.q0.o();
                int size = o.size();
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    i iVar = o.get(i3);
                    if (a(i2, iVar)) {
                        View childAt = viewGroup.getChildAt(i2);
                        i itemData = childAt instanceof n.a ? ((n.a) childAt).getItemData() : null;
                        View a2 = a(iVar, childAt, viewGroup);
                        if (iVar != itemData) {
                            a2.setPressed(false);
                            a2.jumpDrawablesToCurrentState();
                        }
                        if (a2 != childAt) {
                            a(a2, i2);
                        }
                        i2++;
                    }
                }
                i = i2;
            }
            while (i < viewGroup.getChildCount()) {
                if (!a(viewGroup, i)) {
                    i++;
                }
            }
        }
    }

    protected void a(View view, int i) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.w0).addView(view, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a(ViewGroup viewGroup, int i) {
        viewGroup.removeViewAt(i);
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(m.a aVar) {
        this.t0 = aVar;
    }

    public View a(i iVar, View view, ViewGroup viewGroup) {
        n.a aVar;
        if (view instanceof n.a) {
            aVar = (n.a) view;
        } else {
            aVar = b(viewGroup);
        }
        a(iVar, aVar);
        return (View) aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(f fVar, boolean z) {
        m.a aVar = this.t0;
        if (aVar != null) {
            aVar.a(fVar, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.f] */
    @Override // androidx.appcompat.view.menu.m
    public boolean a(r rVar) {
        m.a aVar = this.t0;
        r rVar2 = rVar;
        if (aVar == null) {
            return false;
        }
        if (rVar == null) {
            rVar2 = this.q0;
        }
        return aVar.a(rVar2);
    }

    @Override // androidx.appcompat.view.menu.m
    public int a() {
        return this.x0;
    }

    public void a(int i) {
        this.x0 = i;
    }
}
