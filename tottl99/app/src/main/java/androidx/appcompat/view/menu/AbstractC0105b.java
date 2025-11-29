package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.AbstractC0131m;
import androidx.appcompat.view.menu.AbstractC0133n;
import java.util.ArrayList;

/* renamed from: androidx.appcompat.view.menu.b */
/* loaded from: classes.dex */
public abstract class AbstractC0105b implements AbstractC0131m {

    /* renamed from: a */
    protected Context f469a;

    /* renamed from: b */
    protected Context f470b;

    /* renamed from: c */
    protected C0116g f471c;

    /* renamed from: d */
    protected LayoutInflater f472d;

    /* renamed from: e */
    protected LayoutInflater f473e;

    /* renamed from: f */
    private AbstractC0131m.AbstractC0132a f474f;

    /* renamed from: g */
    private int f475g;

    /* renamed from: h */
    private int f476h;

    /* renamed from: i */
    protected AbstractC0133n f477i;

    /* renamed from: j */
    private int f478j;

    public AbstractC0105b(Context context, int i, int i2) {
        this.f469a = context;
        this.f472d = LayoutInflater.from(context);
        this.f475g = i;
        this.f476h = i2;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: b */
    public void mo536b(C0116g c0116g, boolean z) {
        AbstractC0131m.AbstractC0132a abstractC0132a = this.f474f;
        if (abstractC0132a != null) {
            abstractC0132a.mo339b(c0116g, z);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: c */
    public void mo537c(boolean z) {
        ViewGroup viewGroup = (ViewGroup) this.f477i;
        if (viewGroup == null) {
            return;
        }
        C0116g c0116g = this.f471c;
        int i = 0;
        if (c0116g != null) {
            c0116g.mo673t();
            ArrayList<C0120i> mo609G = this.f471c.mo609G();
            int size = mo609G.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                C0120i c0120i = mo609G.get(i3);
                if (mo552u(i2, c0120i)) {
                    View childAt = viewGroup.getChildAt(i2);
                    C0120i itemData = childAt instanceof AbstractC0133n.AbstractC0134a ? ((AbstractC0133n.AbstractC0134a) childAt).getItemData() : null;
                    View mo549r = mo549r(c0120i, childAt, viewGroup);
                    if (c0120i != itemData) {
                        mo549r.setPressed(false);
                        mo549r.jumpDrawablesToCurrentState();
                    }
                    if (mo549r != childAt) {
                        mo543k(mo549r, i2);
                    }
                    i2++;
                }
            }
            i = i2;
        }
        while (i < viewGroup.getChildCount()) {
            if (!mo547p(viewGroup, i)) {
                i++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: d */
    public int mo538d() {
        return this.f478j;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: f */
    public boolean mo539f(C0116g c0116g, C0120i c0120i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: g */
    public boolean mo540g(C0116g c0116g, C0120i c0120i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: h */
    public void mo541h(AbstractC0131m.AbstractC0132a abstractC0132a) {
        this.f474f = abstractC0132a;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: i */
    public void mo542i(Context context, C0116g c0116g) {
        this.f470b = context;
        this.f473e = LayoutInflater.from(context);
        this.f471c = c0116g;
    }

    /* renamed from: k */
    protected void mo543k(View view, int i) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f477i).addView(view, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.g] */
    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: l */
    public boolean mo544l(SubMenuC0140r subMenuC0140r) {
        AbstractC0131m.AbstractC0132a abstractC0132a = this.f474f;
        SubMenuC0140r subMenuC0140r2 = subMenuC0140r;
        if (abstractC0132a != null) {
            if (subMenuC0140r == null) {
                subMenuC0140r2 = this.f471c;
            }
            return abstractC0132a.mo340c(subMenuC0140r2);
        }
        return false;
    }

    /* renamed from: n */
    public abstract void mo545n(C0120i c0120i, AbstractC0133n.AbstractC0134a abstractC0134a);

    /* renamed from: o */
    public AbstractC0133n.AbstractC0134a mo546o(ViewGroup viewGroup) {
        return (AbstractC0133n.AbstractC0134a) this.f472d.inflate(this.f476h, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public boolean mo547p(ViewGroup viewGroup, int i) {
        viewGroup.removeViewAt(i);
        return true;
    }

    /* renamed from: q */
    public AbstractC0131m.AbstractC0132a mo548q() {
        return this.f474f;
    }

    /* renamed from: r */
    public View mo549r(C0120i c0120i, View view, ViewGroup viewGroup) {
        AbstractC0133n.AbstractC0134a mo546o = view instanceof AbstractC0133n.AbstractC0134a ? (AbstractC0133n.AbstractC0134a) view : mo546o(viewGroup);
        mo545n(c0120i, mo546o);
        return (View) mo546o;
    }

    /* renamed from: s */
    public AbstractC0133n mo550s(ViewGroup viewGroup) {
        if (this.f477i == null) {
            AbstractC0133n abstractC0133n = (AbstractC0133n) this.f472d.inflate(this.f475g, viewGroup, false);
            this.f477i = abstractC0133n;
            abstractC0133n.mo463b(this.f471c);
            mo537c(true);
        }
        return this.f477i;
    }

    /* renamed from: t */
    public void mo551t(int i) {
        this.f478j = i;
    }

    /* renamed from: u */
    public abstract boolean mo552u(int i, C0120i c0120i);
}
