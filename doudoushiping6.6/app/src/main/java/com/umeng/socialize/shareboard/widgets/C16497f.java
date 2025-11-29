package com.umeng.socialize.shareboard.widgets;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.os.Build;
import android.view.WindowInsets;

/* renamed from: com.umeng.socialize.shareboard.widgets.f */
/* loaded from: classes5.dex */
class C16497f {

    /* renamed from: a */
    private static final AbstractC16501d f51697a;

    /* renamed from: b */
    private final Object f51698b;

    /* renamed from: com.umeng.socialize.shareboard.widgets.f$d */
    /* loaded from: classes5.dex */
    private interface AbstractC16501d {
        /* renamed from: a */
        C16497f mo22618a(Object obj);

        /* renamed from: a */
        C16497f mo22617a(Object obj, int i, int i2, int i3, int i4);

        /* renamed from: a */
        C16497f mo22616a(Object obj, Rect rect);

        /* renamed from: b */
        int mo22615b(Object obj);

        /* renamed from: c */
        int mo22614c(Object obj);

        /* renamed from: d */
        int mo22613d(Object obj);

        /* renamed from: e */
        int mo22612e(Object obj);

        /* renamed from: f */
        boolean mo22611f(Object obj);

        /* renamed from: g */
        boolean mo22610g(Object obj);

        /* renamed from: h */
        boolean mo22609h(Object obj);

        /* renamed from: i */
        Object mo22608i(Object obj);

        /* renamed from: j */
        C16497f mo22607j(Object obj);

        /* renamed from: k */
        int mo22606k(Object obj);

        /* renamed from: l */
        int mo22605l(Object obj);

        /* renamed from: m */
        int mo22604m(Object obj);

        /* renamed from: n */
        int mo22603n(Object obj);

        /* renamed from: o */
        boolean mo22602o(Object obj);

        /* renamed from: p */
        boolean mo22601p(Object obj);
    }

    /* renamed from: com.umeng.socialize.shareboard.widgets.f$c */
    /* loaded from: classes5.dex */
    private static class C16500c implements AbstractC16501d {
        @Override // com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: a */
        public C16497f mo22618a(Object obj) {
            return null;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: a */
        public C16497f mo22617a(Object obj, int i, int i2, int i3, int i4) {
            return null;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: a */
        public C16497f mo22616a(Object obj, Rect rect) {
            return null;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: b */
        public int mo22615b(Object obj) {
            return 0;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: c */
        public int mo22614c(Object obj) {
            return 0;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: d */
        public int mo22613d(Object obj) {
            return 0;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: e */
        public int mo22612e(Object obj) {
            return 0;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: f */
        public boolean mo22611f(Object obj) {
            return false;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: g */
        public boolean mo22610g(Object obj) {
            return false;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: h */
        public boolean mo22609h(Object obj) {
            return false;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: i */
        public Object mo22608i(Object obj) {
            return null;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: j */
        public C16497f mo22607j(Object obj) {
            return null;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: k */
        public int mo22606k(Object obj) {
            return 0;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: l */
        public int mo22605l(Object obj) {
            return 0;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: m */
        public int mo22604m(Object obj) {
            return 0;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: n */
        public int mo22603n(Object obj) {
            return 0;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: o */
        public boolean mo22602o(Object obj) {
            return false;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: p */
        public boolean mo22601p(Object obj) {
            return false;
        }

        C16500c() {
        }
    }

    @TargetApi(20)
    /* renamed from: com.umeng.socialize.shareboard.widgets.f$a */
    /* loaded from: classes5.dex */
    private static class C16498a extends C16500c {
        C16498a() {
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.C16500c, com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: a */
        public C16497f mo22618a(Object obj) {
            return new C16497f(((WindowInsets) obj).consumeSystemWindowInsets());
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.C16500c, com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: b */
        public int mo22615b(Object obj) {
            return ((WindowInsets) obj).getSystemWindowInsetBottom();
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.C16500c, com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: c */
        public int mo22614c(Object obj) {
            return ((WindowInsets) obj).getSystemWindowInsetLeft();
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.C16500c, com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: d */
        public int mo22613d(Object obj) {
            return ((WindowInsets) obj).getSystemWindowInsetRight();
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.C16500c, com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: e */
        public int mo22612e(Object obj) {
            return ((WindowInsets) obj).getSystemWindowInsetTop();
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.C16500c, com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: f */
        public boolean mo22611f(Object obj) {
            return ((WindowInsets) obj).hasInsets();
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.C16500c, com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: g */
        public boolean mo22610g(Object obj) {
            return ((WindowInsets) obj).hasSystemWindowInsets();
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.C16500c, com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: h */
        public boolean mo22609h(Object obj) {
            return ((WindowInsets) obj).isRound();
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.C16500c, com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: a */
        public C16497f mo22617a(Object obj, int i, int i2, int i3, int i4) {
            return new C16497f(((WindowInsets) obj).replaceSystemWindowInsets(i, i2, i3, i4));
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.C16500c, com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: i */
        public Object mo22608i(Object obj) {
            return new WindowInsets((WindowInsets) obj);
        }
    }

    @TargetApi(21)
    /* renamed from: com.umeng.socialize.shareboard.widgets.f$b */
    /* loaded from: classes5.dex */
    private static class C16499b extends C16498a {
        C16499b() {
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.C16500c, com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: j */
        public C16497f mo22607j(Object obj) {
            return new C16497f(((WindowInsets) obj).consumeStableInsets());
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.C16500c, com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: k */
        public int mo22606k(Object obj) {
            return ((WindowInsets) obj).getStableInsetBottom();
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.C16500c, com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: l */
        public int mo22605l(Object obj) {
            return ((WindowInsets) obj).getStableInsetLeft();
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.C16500c, com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: m */
        public int mo22604m(Object obj) {
            return ((WindowInsets) obj).getStableInsetRight();
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.C16500c, com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: n */
        public int mo22603n(Object obj) {
            return ((WindowInsets) obj).getStableInsetTop();
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.C16500c, com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: o */
        public boolean mo22602o(Object obj) {
            return ((WindowInsets) obj).hasStableInsets();
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.C16500c, com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: p */
        public boolean mo22601p(Object obj) {
            return ((WindowInsets) obj).isConsumed();
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16497f.C16500c, com.umeng.socialize.shareboard.widgets.C16497f.AbstractC16501d
        /* renamed from: a */
        public C16497f mo22616a(Object obj, Rect rect) {
            return new C16497f(((WindowInsets) obj).replaceSystemWindowInsets(rect));
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            f51697a = new C16499b();
        } else if (i >= 20) {
            f51697a = new C16498a();
        } else {
            f51697a = new C16500c();
        }
    }

    C16497f(Object obj) {
        this.f51698b = obj;
    }

    public C16497f(C16497f fVar) {
        this.f51698b = fVar == null ? null : f51697a.mo22608i(fVar.f51698b);
    }

    /* renamed from: a */
    public int m22637a() {
        return f51697a.mo22614c(this.f51698b);
    }

    /* renamed from: b */
    public int m22632b() {
        return f51697a.mo22612e(this.f51698b);
    }

    /* renamed from: c */
    public int m22631c() {
        return f51697a.mo22613d(this.f51698b);
    }

    /* renamed from: d */
    public int m22630d() {
        return f51697a.mo22615b(this.f51698b);
    }

    /* renamed from: e */
    public boolean m22629e() {
        return f51697a.mo22610g(this.f51698b);
    }

    /* renamed from: f */
    public boolean m22628f() {
        return f51697a.mo22611f(this.f51698b);
    }

    /* renamed from: g */
    public boolean m22627g() {
        return f51697a.mo22601p(this.f51698b);
    }

    /* renamed from: h */
    public boolean m22626h() {
        return f51697a.mo22609h(this.f51698b);
    }

    /* renamed from: i */
    public C16497f m22625i() {
        return f51697a.mo22618a(this.f51698b);
    }

    /* renamed from: a */
    public C16497f m22636a(int i, int i2, int i3, int i4) {
        return f51697a.mo22617a(this.f51698b, i, i2, i3, i4);
    }

    /* renamed from: a */
    public C16497f m22635a(Rect rect) {
        return f51697a.mo22616a(this.f51698b, rect);
    }

    /* renamed from: j */
    public int m22624j() {
        return f51697a.mo22603n(this.f51698b);
    }

    /* renamed from: k */
    public int m22623k() {
        return f51697a.mo22605l(this.f51698b);
    }

    /* renamed from: l */
    public int m22622l() {
        return f51697a.mo22604m(this.f51698b);
    }

    /* renamed from: m */
    public int m22621m() {
        return f51697a.mo22606k(this.f51698b);
    }

    /* renamed from: n */
    public boolean m22620n() {
        return f51697a.mo22602o(this.f51698b);
    }

    /* renamed from: o */
    public C16497f m22619o() {
        return f51697a.mo22607j(this.f51698b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C16497f fVar = (C16497f) obj;
        Object obj2 = this.f51698b;
        return obj2 == null ? fVar.f51698b == null : obj2.equals(fVar.f51698b);
    }

    public int hashCode() {
        Object obj = this.f51698b;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C16497f m22633a(Object obj) {
        if (obj == null) {
            return null;
        }
        return new C16497f(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Object m22634a(C16497f fVar) {
        if (fVar == null) {
            return null;
        }
        return fVar.f51698b;
    }
}
