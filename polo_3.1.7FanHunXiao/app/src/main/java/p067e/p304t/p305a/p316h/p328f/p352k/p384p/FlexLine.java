package p067e.p304t.p305a.p316h.p328f.p352k.p384p;

import android.view.View;
import com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem;
import java.util.ArrayList;
import java.util.List;

/* renamed from: e.t.a.h.f.k.p.b */
/* loaded from: classes2.dex */
public class FlexLine {

    /* renamed from: e */
    public int f19594e;

    /* renamed from: f */
    public int f19595f;

    /* renamed from: g */
    public int f19596g;

    /* renamed from: h */
    public int f19597h;

    /* renamed from: i */
    public int f19598i;

    /* renamed from: j */
    public float f19599j;

    /* renamed from: k */
    public float f19600k;

    /* renamed from: l */
    public int f19601l;

    /* renamed from: m */
    public int f19602m;

    /* renamed from: o */
    public int f19604o;

    /* renamed from: p */
    public int f19605p;

    /* renamed from: a */
    public int f19590a = Integer.MAX_VALUE;

    /* renamed from: b */
    public int f19591b = Integer.MAX_VALUE;

    /* renamed from: c */
    public int f19592c = Integer.MIN_VALUE;

    /* renamed from: d */
    public int f19593d = Integer.MIN_VALUE;

    /* renamed from: n */
    public List<Integer> f19603n = new ArrayList();

    /* renamed from: a */
    public int m2206a() {
        return this.f19596g;
    }

    /* renamed from: b */
    public int m2204b() {
        return this.f19597h;
    }

    /* renamed from: c */
    public int m2203c() {
        return this.f19597h - this.f19598i;
    }

    /* renamed from: a */
    public void m2205a(View view, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.f19590a = Math.min(this.f19590a, (view.getLeft() - flexItem.mo13970e()) - i);
        this.f19591b = Math.min(this.f19591b, (view.getTop() - flexItem.mo13969f()) - i2);
        this.f19592c = Math.max(this.f19592c, view.getRight() + flexItem.mo13966i() + i3);
        this.f19593d = Math.max(this.f19593d, view.getBottom() + flexItem.mo13971d() + i4);
    }
}
