package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.AbstractC0141m;
import androidx.appcompat.view.menu.AbstractC0143n;
import java.util.ArrayList;

/* renamed from: androidx.appcompat.view.menu.b */
/* loaded from: classes.dex */
public abstract class AbstractC0115b implements AbstractC0141m {

    /* renamed from: a */
    protected Context f469a;

    /* renamed from: b */
    protected Context f470b;

    /* renamed from: c */
    protected C0126g f471c;

    /* renamed from: d */
    protected LayoutInflater f472d;

    /* renamed from: e */
    protected LayoutInflater f473e;

    /* renamed from: f */
    private AbstractC0141m.AbstractC0142a f474f;

    /* renamed from: g */
    private int f475g;

    /* renamed from: h */
    private int f476h;

    /* renamed from: i */
    protected AbstractC0143n f477i;

    /* renamed from: j */
    private int f478j;

    public AbstractC0115b(Context context, int i, int i2) {
        this.f469a = context;
        this.f472d = LayoutInflater.from(context);
        this.f475g = i;
        this.f476h = i2;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: b */
    public void mo10294b(C0126g c0126g, boolean z) {
        AbstractC0141m.AbstractC0142a abstractC0142a = this.f474f;
        if (abstractC0142a != null) {
            abstractC0142a.mo26798b(c0126g, z);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: c */
    public void mo10293c(boolean z) {
        ViewGroup viewGroup = (ViewGroup) this.f477i;
        if (viewGroup == null) {
            return;
        }
        C0126g c0126g = this.f471c;
        int i = 0;
        if (c0126g != null) {
            c0126g.m27185t();
            ArrayList<C0130i> m27223G = this.f471c.m27223G();
            int size = m27223G.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                C0130i c0130i = m27223G.get(i3);
                if (mo26808u(i2, c0130i)) {
                    View childAt = viewGroup.getChildAt(i2);
                    C0130i itemData = childAt instanceof AbstractC0143n.AbstractC0144a ? ((AbstractC0143n.AbstractC0144a) childAt).getItemData() : null;
                    View mo26810r = mo26810r(c0130i, childAt, viewGroup);
                    if (c0130i != itemData) {
                        mo26810r.setPressed(false);
                        mo26810r.jumpDrawablesToCurrentState();
                    }
                    if (mo26810r != childAt) {
                        m27255k(mo26810r, i2);
                    }
                    i2++;
                }
            }
            i = i2;
        }
        while (i < viewGroup.getChildCount()) {
            if (!mo26811p(viewGroup, i)) {
                i++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: d */
    public int mo10292d() {
        return this.f478j;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: f */
    public boolean mo10290f(C0126g c0126g, C0130i c0130i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: g */
    public boolean mo10289g(C0126g c0126g, C0130i c0130i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: h */
    public void mo27129h(AbstractC0141m.AbstractC0142a abstractC0142a) {
        this.f474f = abstractC0142a;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: i */
    public void mo10288i(Context context, C0126g c0126g) {
        this.f470b = context;
        this.f473e = LayoutInflater.from(context);
        this.f471c = c0126g;
    }

    /* renamed from: k */
    protected void m27255k(View view, int i) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f477i).addView(view, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.g] */
    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: l */
    public boolean mo10285l(SubMenuC0150r subMenuC0150r) {
        AbstractC0141m.AbstractC0142a abstractC0142a = this.f474f;
        SubMenuC0150r subMenuC0150r2 = subMenuC0150r;
        if (abstractC0142a != null) {
            if (subMenuC0150r == null) {
                subMenuC0150r2 = this.f471c;
            }
            return abstractC0142a.mo26797c(subMenuC0150r2);
        }
        return false;
    }

    /* renamed from: n */
    public abstract void mo26812n(C0130i c0130i, AbstractC0143n.AbstractC0144a abstractC0144a);

    /* renamed from: o */
    public AbstractC0143n.AbstractC0144a m27254o(ViewGroup viewGroup) {
        return (AbstractC0143n.AbstractC0144a) this.f472d.inflate(this.f476h, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public boolean mo26811p(ViewGroup viewGroup, int i) {
        viewGroup.removeViewAt(i);
        return true;
    }

    /* renamed from: q */
    public AbstractC0141m.AbstractC0142a m27253q() {
        return this.f474f;
    }

    /* renamed from: r */
    public View mo26810r(C0130i c0130i, View view, ViewGroup viewGroup) {
        AbstractC0143n.AbstractC0144a m27254o = view instanceof AbstractC0143n.AbstractC0144a ? (AbstractC0143n.AbstractC0144a) view : m27254o(viewGroup);
        mo26812n(c0130i, m27254o);
        return (View) m27254o;
    }

    /* renamed from: s */
    public AbstractC0143n mo26809s(ViewGroup viewGroup) {
        if (this.f477i == null) {
            AbstractC0143n abstractC0143n = (AbstractC0143n) this.f472d.inflate(this.f475g, viewGroup, false);
            this.f477i = abstractC0143n;
            abstractC0143n.mo10379b(this.f471c);
            mo10293c(true);
        }
        return this.f477i;
    }

    /* renamed from: t */
    public void m27252t(int i) {
        this.f478j = i;
    }

    /* renamed from: u */
    public abstract boolean mo26808u(int i, C0130i c0130i);
}
