package p063c.p089d.p090a.p091j;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.basics.frame.bean.ImageModel;
import com.bumptech.glide.C3563k;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.load.C3611h;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.p279o.AbstractC3700j;
import com.bumptech.glide.load.p279o.C3724q;
import com.bumptech.glide.load.p285q.p286d.AbstractC3849f;
import com.bumptech.glide.load.p285q.p286d.C3852i;
import com.bumptech.glide.load.p285q.p286d.C3854k;
import com.bumptech.glide.p296r.AbstractC3984e;
import com.bumptech.glide.p296r.C3985f;
import com.bumptech.glide.p296r.p297j.AbstractC3999i;
import p063c.p089d.p090a.C1446d;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1471d0;
import p063c.p089d.p090a.p093l.C1474g;
import p421e.p422a.p423a.p424a.C7420b;
import p421e.p422a.p423a.p424a.C7421c;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: c.d.a.j.d */
/* loaded from: classes.dex */
public final class C1457d {

    /* renamed from: a */
    public static final C1458a f6844a = new C1458a(null);

    /* renamed from: c.d.a.j.d$a */
    /* loaded from: classes.dex */
    public static final class C1458a {

        /* renamed from: c.d.a.j.d$a$a */
        /* loaded from: classes.dex */
        public static final class C1459a implements AbstractC3984e<Drawable> {

            /* renamed from: a */
            final /* synthetic */ String f6845a;

            C1459a(String str) {
                this.f6845a = str;
            }

            @Override // com.bumptech.glide.p296r.AbstractC3984e
            /* renamed from: a */
            public boolean mo13996a(C3724q c3724q, Object obj, AbstractC3999i<Drawable> abstractC3999i, boolean z) {
                C7603l.m1980e(obj, "model");
                C7603l.m1980e(abstractC3999i, "target");
                C1474g.C1475a c1475a = C1474g.f6864a;
                StringBuilder sb = new StringBuilder();
                sb.append("缓存图片失败:");
                sb.append((Object) this.f6845a);
                sb.append((Object) (c3724q == null ? null : c3724q.getMessage()));
                c1475a.m21703b("缓存图片", sb.toString());
                return false;
            }

            @Override // com.bumptech.glide.p296r.AbstractC3984e
            /* renamed from: c */
            public boolean mo13995b(Drawable drawable, Object obj, AbstractC3999i<Drawable> abstractC3999i, EnumC3568a enumC3568a, boolean z) {
                C7603l.m1980e(obj, "model");
                C7603l.m1980e(abstractC3999i, "target");
                C7603l.m1980e(enumC3568a, "dataSource");
                C1474g.f6864a.m21703b("缓存图片", C7603l.m1974k("缓存图片成功:", this.f6845a));
                return false;
            }
        }

        private C1458a() {
        }

        public /* synthetic */ C1458a(C7598g c7598g) {
            this();
        }

        /* renamed from: i */
        private final void m21742i(ImageView imageView, String str, int i) {
            Context context;
            C3563k<Drawable> mo8359v;
            Context context2;
            C1474g.f6864a.m21703b("Glides===", str);
            if (!TextUtils.isEmpty(str)) {
                C3611h c3611h = new C3611h(new C3852i(), new C7421c(i, 0));
                if (imageView == null || (context2 = imageView.getContext()) == null) {
                    return;
                }
                mo8359v = ComponentCallbacks2C3509c.m15083u(context2).mo8358w(new ImageModel(str)).mo8413a(C3985f.m13994q0(c3611h));
            } else if (imageView == null || (context = imageView.getContext()) == null) {
                return;
            } else {
                mo8359v = ComponentCallbacks2C3509c.m15083u(context).mo8359v(Integer.valueOf(C1446d.f6615c));
            }
            mo8359v.m14929B0(imageView);
        }

        /* renamed from: j */
        private final void m21741j(ImageView imageView, String str, int i, AbstractC3849f abstractC3849f) {
            Context context;
            C3563k<Drawable> mo8359v;
            Context context2;
            C1474g.f6864a.m21703b("Glides===", str);
            if (!TextUtils.isEmpty(str)) {
                C3611h c3611h = new C3611h(abstractC3849f, new C7421c(i, 0));
                if (imageView == null || (context2 = imageView.getContext()) == null) {
                    return;
                }
                mo8359v = ComponentCallbacks2C3509c.m15083u(context2).mo8358w(new ImageModel(str)).mo8413a(C3985f.m13994q0(c3611h));
            } else if (imageView == null || (context = imageView.getContext()) == null) {
                return;
            } else {
                mo8359v = ComponentCallbacks2C3509c.m15083u(context).mo8359v(Integer.valueOf(C1446d.f6615c));
            }
            mo8359v.m14929B0(imageView);
        }

        /* renamed from: a */
        public final void m21750a(Context context, String str, ImageView imageView, int i, int i2) {
            C7603l.m1980e(imageView, "imageView");
            C1474g.f6864a.m21703b("Glides===", str);
            if (TextUtils.isEmpty(str) || context == null) {
                return;
            }
            ComponentCallbacks2C3509c.m15083u(context).mo8363m().mo8432G0(new ImageModel(str)).mo8413a(C3985f.m13994q0(new C7420b(i, i2))).m14929B0(imageView);
        }

        /* renamed from: b */
        public final void m21749b(String str, ImageView imageView, int i) {
            Cloneable mo8399g;
            C7603l.m1980e(imageView, "imageView");
            C1474g.f6864a.m21703b("Glides===", str);
            if (!TextUtils.isEmpty(str)) {
                C3563k<Drawable> mo8413a = ComponentCallbacks2C3509c.m15083u(imageView.getContext()).mo8358w(new ImageModel(str)).mo8413a(C3985f.m13994q0(new C3854k()));
                AbstractC3700j abstractC3700j = AbstractC3700j.f14462d;
                mo8399g = mo8413a.mo8399g(abstractC3700j).mo8408c0(i).mo8399g(abstractC3700j);
            } else {
                mo8399g = ComponentCallbacks2C3509c.m15083u(imageView.getContext()).mo8359v(Integer.valueOf(i)).mo8413a(C3985f.m13994q0(new C3854k())).mo8408c0(i).mo8399g(AbstractC3700j.f14462d);
            }
            ((C3563k) mo8399g).m14929B0(imageView);
        }

        /* renamed from: c */
        public final void m21748c(ImageView imageView, String str, int i, AbstractC3849f abstractC3849f) {
            Context context;
            C1474g.f6864a.m21703b("Glides===", str);
            if (!TextUtils.isEmpty(str)) {
                if (C1465a0.m21721j(str)) {
                    m21739l(imageView, str, C1471d0.m21710a(imageView == null ? null : imageView.getContext(), 0), abstractC3849f);
                } else {
                    m21741j(imageView, str, 0, abstractC3849f);
                }
            } else if (imageView == null || (context = imageView.getContext()) == null) {
            } else {
                ComponentCallbacks2C3509c.m15083u(context).mo8359v(Integer.valueOf(i)).mo8409c().m14929B0(imageView);
            }
        }

        /* renamed from: d */
        public final void m21747d(ImageView imageView, String str, AbstractC3849f abstractC3849f) {
            Context context;
            C1474g.f6864a.m21703b("Glides===", str);
            if (!TextUtils.isEmpty(str)) {
                if (C1465a0.m21721j(str)) {
                    m21739l(imageView, str, C1471d0.m21710a(imageView == null ? null : imageView.getContext(), 0), abstractC3849f);
                } else {
                    m21741j(imageView, str, 0, abstractC3849f);
                }
            } else if (imageView == null || (context = imageView.getContext()) == null) {
            } else {
                ComponentCallbacks2C3509c.m15083u(context).mo8359v(Integer.valueOf(C1446d.f6614b)).mo8409c().m14929B0(imageView);
            }
        }

        /* renamed from: e */
        public final void m21746e(ImageView imageView, String str, AbstractC3849f abstractC3849f) {
            C1474g.f6864a.m21703b("Glides===", str);
            if (!TextUtils.isEmpty(str)) {
                if (C1465a0.m21721j(str)) {
                    m21739l(imageView, str, C1471d0.m21710a(imageView == null ? null : imageView.getContext(), 0), abstractC3849f);
                } else {
                    m21741j(imageView, str, 0, abstractC3849f);
                }
            }
        }

        /* renamed from: f */
        public final void m21745f(ImageView imageView, String str) {
            C1474g.f6864a.m21703b("Glides===", str);
            Context context = null;
            if (C1465a0.m21721j(str)) {
                if (imageView != null) {
                    context = imageView.getContext();
                }
                m21740k(imageView, str, C1471d0.m21710a(context, 8));
                return;
            }
            if (imageView != null) {
                context = imageView.getContext();
            }
            m21742i(imageView, str, C1471d0.m21710a(context, 8));
        }

        /* renamed from: g */
        public final void m21744g(ImageView imageView, String str, int i) {
            C1474g.f6864a.m21703b("Glides===", str);
            Context context = null;
            if (C1465a0.m21721j(str)) {
                if (imageView != null) {
                    context = imageView.getContext();
                }
                m21740k(imageView, str, C1471d0.m21710a(context, i));
                return;
            }
            if (imageView != null) {
                context = imageView.getContext();
            }
            m21742i(imageView, str, C1471d0.m21710a(context, i));
        }

        /* renamed from: h */
        public final void m21743h(ImageView imageView, String str) {
            C1474g.f6864a.m21703b("Glides===", str);
            if (imageView == null) {
                return;
            }
            ComponentCallbacks2C3509c.m15082v(imageView).mo8357x(str).mo8399g(AbstractC3700j.f14462d).m14929B0(imageView);
        }

        /* renamed from: k */
        public final void m21740k(ImageView imageView, String str, int i) {
            C1474g.f6864a.m21703b("Glides===", str);
            C3611h c3611h = new C3611h(new C3852i(), new C7421c(i, 0));
            if (imageView == null) {
                return;
            }
            ComponentCallbacks2C3509c.m15082v(imageView).mo8358w(new ImageModel(str)).mo8413a(C3985f.m13994q0(c3611h)).mo8399g(AbstractC3700j.f14461c).m14929B0(imageView);
        }

        /* renamed from: l */
        public final void m21739l(ImageView imageView, String str, int i, AbstractC3849f abstractC3849f) {
            C1474g.f6864a.m21703b("Glides===", str);
            C3611h c3611h = new C3611h(abstractC3849f, new C7421c(i, 0));
            if (imageView == null) {
                return;
            }
            ComponentCallbacks2C3509c.m15082v(imageView).mo8357x(str).mo8413a(C3985f.m13994q0(c3611h)).m14929B0(imageView);
        }

        /* renamed from: m */
        public final void m21738m(String str, ImageView imageView) {
            C7603l.m1980e(str, "path");
            C7603l.m1980e(imageView, "imageView");
            C1474g.f6864a.m21703b("Glides===", str);
            C3563k<Drawable> mo8357x = ComponentCallbacks2C3509c.m15083u(imageView.getContext()).mo8377C(new C3985f().mo8442l(1000000L).mo8409c()).mo8357x(str);
            int i = C1446d.f6613a;
            mo8357x.mo8408c0(i).mo8391j(i).m14929B0(imageView);
        }

        /* renamed from: n */
        public final void m21737n(Context context, String str) {
            C1474g.C1475a c1475a = C1474g.f6864a;
            c1475a.m21703b("Glides===", str);
            c1475a.m21703b("缓存图片", C7603l.m1974k("开始:", str));
            if (context == null) {
                return;
            }
            ComponentCallbacks2C3509c.m15083u(context).mo8358w(new ImageModel(str)).mo8399g(AbstractC3700j.f14461c).mo8380q0(new C1459a(str)).m14925K0();
        }
    }

    /* renamed from: a */
    public static final void m21753a(String str, ImageView imageView, int i) {
        f6844a.m21749b(str, imageView, i);
    }

    /* renamed from: b */
    public static final void m21752b(ImageView imageView, String str, AbstractC3849f abstractC3849f) {
        f6844a.m21747d(imageView, str, abstractC3849f);
    }

    /* renamed from: c */
    public static final void m21751c(ImageView imageView, String str) {
        f6844a.m21745f(imageView, str);
    }
}
