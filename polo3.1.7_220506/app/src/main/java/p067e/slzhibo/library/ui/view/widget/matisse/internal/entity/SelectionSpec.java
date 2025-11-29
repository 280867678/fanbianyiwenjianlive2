package p067e.slzhibo.library.ui.view.widget.matisse.internal.entity;

import android.support.annotation.StyleRes;
import com.slzhibo.library.R$style;
import com.slzhibo.library.ui.view.widget.matisse.MimeType;
import java.util.List;
import java.util.Set;
import p067e.slzhibo.library.ui.view.widget.matisse.engine.ImageEngine;
import p067e.slzhibo.library.ui.view.widget.matisse.engine.impl.GlideEngine;
import p067e.slzhibo.library.ui.view.widget.matisse.filter.Filter;
import p067e.slzhibo.library.ui.view.widget.matisse.listener.OnCheckedListener;
import p067e.slzhibo.library.ui.view.widget.matisse.listener.OnSelectedListener;

/* renamed from: e.t.a.h.f.k.w.e.a.c */
/* loaded from: classes2.dex */
public final class SelectionSpec {

    /* renamed from: a */
    public Set<MimeType> f19706a;

    /* renamed from: b */
    public boolean f19707b;

    /* renamed from: c */
    public boolean f19708c;
    @StyleRes

    /* renamed from: d */
    public int f19709d;

    /* renamed from: e */
    public int f19710e;

    /* renamed from: f */
    public boolean f19711f;

    /* renamed from: g */
    public int f19712g;

    /* renamed from: h */
    public int f19713h;

    /* renamed from: i */
    public int f19714i;

    /* renamed from: j */
    public List<Filter> f19715j;

    /* renamed from: k */
    public boolean f19716k;

    /* renamed from: l */
    public CaptureStrategy f19717l;

    /* renamed from: m */
    public int f19718m;

    /* renamed from: n */
    public int f19719n;

    /* renamed from: o */
    public float f19720o;

    /* renamed from: p */
    public ImageEngine f19721p;

    /* renamed from: q */
    public boolean f19722q;

    /* renamed from: r */
    public OnSelectedListener f19723r;

    /* renamed from: s */
    public boolean f19724s;

    /* renamed from: t */
    public boolean f19725t;

    /* renamed from: u */
    public int f19726u;

    /* renamed from: v */
    public OnCheckedListener f19727v;

    /* compiled from: SelectionSpec.java */
    /* renamed from: e.t.a.h.f.k.w.e.a.c$b */
    /* loaded from: classes2.dex */
    public static final class C5916b {

        /* renamed from: a */
        public static final SelectionSpec f19728a = new SelectionSpec();
    }

    /* renamed from: f */
    public static SelectionSpec m2025f() {
        SelectionSpec g = m2024g();
        g.m2027d();
        return g;
    }

    /* renamed from: g */
    public static SelectionSpec m2024g() {
        return C5916b.f19728a;
    }

    /* renamed from: a */
    public boolean m2030a() {
        return this.f19710e != -1;
    }

    /* renamed from: b */
    public boolean m2029b() {
        return this.f19708c && MimeType.ofImage().containsAll(this.f19706a);
    }

    /* renamed from: c */
    public boolean m2028c() {
        return this.f19708c && MimeType.ofVideo().containsAll(this.f19706a);
    }

    /* renamed from: d */
    public final void m2027d() {
        this.f19706a = null;
        this.f19707b = true;
        this.f19708c = false;
        this.f19709d = R$style.Matisse_Zhihu;
        this.f19710e = 0;
        this.f19711f = false;
        this.f19712g = 1;
        this.f19713h = 0;
        this.f19714i = 0;
        this.f19715j = null;
        this.f19716k = false;
        this.f19717l = null;
        this.f19718m = 3;
        this.f19719n = 0;
        this.f19720o = 0.5f;
        this.f19721p = new GlideEngine();
        this.f19722q = true;
        this.f19724s = false;
        this.f19725t = false;
        this.f19726u = Integer.MAX_VALUE;
    }

    /* renamed from: e */
    public boolean m2026e() {
        if (!this.f19711f) {
            if (this.f19712g == 1) {
                return true;
            }
            if (this.f19713h == 1 && this.f19714i == 1) {
                return true;
            }
        }
        return false;
    }

    public SelectionSpec() {
    }
}
