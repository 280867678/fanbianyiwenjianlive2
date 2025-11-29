package p063c.p089d.p090a.p091j;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.basics.frame.bean.ImageModel;
import com.bumptech.glide.C3472k;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.load.C3520h;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.p275o.AbstractC3609j;
import com.bumptech.glide.load.p275o.C3633q;
import com.bumptech.glide.load.p281q.p282d.AbstractC3758f;
import com.bumptech.glide.load.p281q.p282d.C3761i;
import com.bumptech.glide.load.p281q.p282d.C3763k;
import com.bumptech.glide.p292r.AbstractC3893e;
import com.bumptech.glide.p292r.C3894f;
import com.bumptech.glide.p292r.p293j.AbstractC3908i;
import p063c.p089d.p090a.C1419d;
import p063c.p089d.p090a.p093l.C1436b0;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1464y;
import p418e.p419a.p420a.p421a.C7051b;
import p418e.p419a.p420a.p421a.C7052c;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: c.d.a.j.c */
/* loaded from: classes.dex */
public final class C1427c {

    /* renamed from: a */
    public static final C1428a f6839a = new C1428a(null);

    /* renamed from: c.d.a.j.c$a */
    /* loaded from: classes.dex */
    public static final class C1428a {

        /* renamed from: c.d.a.j.c$a$a */
        /* loaded from: classes.dex */
        public static final class C1429a implements AbstractC3893e<Drawable> {

            /* renamed from: a */
            final /* synthetic */ String f6840a;

            C1429a(String str) {
                this.f6840a = str;
            }

            @Override // com.bumptech.glide.p292r.AbstractC3893e
            /* renamed from: a */
            public boolean mo6747a(C3633q c3633q, Object obj, AbstractC3908i<Drawable> abstractC3908i, boolean z) {
                C7234l.m30617e(obj, "model");
                C7234l.m30617e(abstractC3908i, "target");
                C1441g.C1442a c1442a = C1441g.f6854a;
                StringBuilder sb = new StringBuilder();
                sb.append("缓存图片失败:");
                sb.append((Object) this.f6840a);
                sb.append((Object) (c3633q == null ? null : c3633q.getMessage()));
                c1442a.mo6766b("缓存图片", sb.toString());
                return false;
            }

            @Override // com.bumptech.glide.p292r.AbstractC3893e
            /* renamed from: c */
            public boolean mo6748b(Drawable drawable, Object obj, AbstractC3908i<Drawable> abstractC3908i, EnumC3477a enumC3477a, boolean z) {
                C7234l.m30617e(obj, "model");
                C7234l.m30617e(abstractC3908i, "target");
                C7234l.m30617e(enumC3477a, "dataSource");
                C1441g.f6854a.mo6766b("缓存图片", C7234l.m30623k("缓存图片成功:", this.f6840a));
                return false;
            }
        }

        private C1428a() {
        }

        public /* synthetic */ C1428a(C7229g c7229g) {
            this();
        }

        /* renamed from: h */
        private final void m7327h(ImageView imageView, String str, int i) {
            Context context;
            C3472k<Drawable> mo12931v;
            Context context2;
            C1441g.f6854a.mo6766b("Glides===", str);
            if (!TextUtils.isEmpty(str)) {
                C3520h c3520h = new C3520h(new C3761i(), new C7052c(i, 0));
                if (imageView == null || (context2 = imageView.getContext()) == null) {
                    return;
                }
                mo12931v = ComponentCallbacks2C3418c.m15647u(context2).mo12932w(new ImageModel(str)).mo12899a(C3894f.m17276o0(c3520h));
            } else if (imageView == null || (context = imageView.getContext()) == null) {
                return;
            } else {
                mo12931v = ComponentCallbacks2C3418c.m15647u(context).mo12931v(Integer.valueOf(C1419d.f6621b));
            }
            mo12931v.mo12907z0(imageView);
        }

        /* renamed from: i */
        private final void m7328i(ImageView imageView, String str, int i, AbstractC3758f abstractC3758f) {
            Context context;
            C3472k<Drawable> mo12931v;
            Context context2;
            C1441g.f6854a.mo6766b("Glides===", str);
            if (!TextUtils.isEmpty(str)) {
                C3520h c3520h = new C3520h(abstractC3758f, new C7052c(i, 0));
                if (imageView == null || (context2 = imageView.getContext()) == null) {
                    return;
                }
                mo12931v = ComponentCallbacks2C3418c.m15647u(context2).mo12932w(new ImageModel(str)).mo12899a(C3894f.m17276o0(c3520h));
            } else if (imageView == null || (context = imageView.getContext()) == null) {
                return;
            } else {
                mo12931v = ComponentCallbacks2C3418c.m15647u(context).mo12931v(Integer.valueOf(C1419d.f6621b));
            }
            mo12931v.mo12907z0(imageView);
        }

        /* renamed from: a */
        public final void mo6737a(Context context, String str, ImageView imageView, int i, int i2) {
            C7234l.m30617e(imageView, "imageView");
            C1441g.f6854a.mo6766b("Glides===", str);
            if (TextUtils.isEmpty(str) || context == null) {
                return;
            }
            ComponentCallbacks2C3418c.m15647u(context).mo12917m().mo12894E0(new ImageModel(str)).mo12899a(C3894f.m17276o0(new C7051b(i, i2))).mo12907z0(imageView);
        }

        /* renamed from: b */
        public final void mo6738b(String str, ImageView imageView, int i) {
            Cloneable mo13624f;
            C7234l.m30617e(imageView, "imageView");
            C1441g.f6854a.mo6766b("Glides===", str);
            if (!TextUtils.isEmpty(str)) {
                C3472k<Drawable> mo12899a = ComponentCallbacks2C3418c.m15647u(imageView.getContext()).mo12932w(new ImageModel(str)).mo12899a(C3894f.m17276o0(new C3763k()));
                AbstractC3609j abstractC3609j = AbstractC3609j.f14283d;
                mo13624f = mo12899a.mo13624f(abstractC3609j).mo13617a0(i).mo13624f(abstractC3609j);
            } else {
                mo13624f = ComponentCallbacks2C3418c.m15647u(imageView.getContext()).mo12931v(Integer.valueOf(i)).mo12899a(C3894f.m17276o0(new C3763k())).mo13617a0(i).mo13624f(AbstractC3609j.f14283d);
            }
            ((C3472k) mo13624f).mo12907z0(imageView);
        }

        /* renamed from: c */
        public final void mo6739c(ImageView imageView, String str, int i, AbstractC3758f abstractC3758f) {
            Context context;
            C1441g.f6854a.mo6766b("Glides===", str);
            if (!TextUtils.isEmpty(str)) {
                if (C1464y.m7456i(str)) {
                    mo6745k(imageView, str, C1436b0.m7349a(imageView == null ? null : imageView.getContext(), 0), abstractC3758f);
                } else {
                    m7328i(imageView, str, 0, abstractC3758f);
                }
            } else if (imageView == null || (context = imageView.getContext()) == null) {
            } else {
                ComponentCallbacks2C3418c.m15647u(context).mo12931v(Integer.valueOf(i)).mo13620c().mo12907z0(imageView);
            }
        }

        /* renamed from: d */
        public final void mo6740d(ImageView imageView, String str, AbstractC3758f abstractC3758f) {
            Context context;
            C1441g.f6854a.mo6766b("Glides===", str);
            if (!TextUtils.isEmpty(str)) {
                if (C1464y.m7456i(str)) {
                    mo6745k(imageView, str, C1436b0.m7349a(imageView == null ? null : imageView.getContext(), 0), abstractC3758f);
                } else {
                    m7328i(imageView, str, 0, abstractC3758f);
                }
            } else if (imageView == null || (context = imageView.getContext()) == null) {
            } else {
                ComponentCallbacks2C3418c.m15647u(context).mo12931v(Integer.valueOf(C1419d.f6620a)).mo13620c().mo12907z0(imageView);
            }
        }

        /* renamed from: e */
        public final void mo6741e(ImageView imageView, String str, AbstractC3758f abstractC3758f) {
            C1441g.f6854a.mo6766b("Glides===", str);
            if (!TextUtils.isEmpty(str)) {
                if (C1464y.m7456i(str)) {
                    mo6745k(imageView, str, C1436b0.m7349a(imageView == null ? null : imageView.getContext(), 0), abstractC3758f);
                } else {
                    m7328i(imageView, str, 0, abstractC3758f);
                }
            }
        }

        /* renamed from: f */
        public final void mo6742f(ImageView imageView, String str) {
            C1441g.f6854a.mo6766b("Glides===", str);
            Context context = null;
            if (C1464y.m7456i(str)) {
                if (imageView != null) {
                    context = imageView.getContext();
                }
                mo6744j(imageView, str, C1436b0.m7349a(context, 8));
                return;
            }
            if (imageView != null) {
                context = imageView.getContext();
            }
            m7327h(imageView, str, C1436b0.m7349a(context, 8));
        }

        /* renamed from: g */
        public final void mo6743g(ImageView imageView, String str, int i) {
            C1441g.f6854a.mo6766b("Glides===", str);
            Context context = null;
            if (C1464y.m7456i(str)) {
                if (imageView != null) {
                    context = imageView.getContext();
                }
                mo6744j(imageView, str, C1436b0.m7349a(context, i));
                return;
            }
            if (imageView != null) {
                context = imageView.getContext();
            }
            m7327h(imageView, str, C1436b0.m7349a(context, i));
        }

        /* renamed from: j */
        public final void mo6744j(ImageView imageView, String str, int i) {
            C1441g.f6854a.mo6766b("Glides===", str);
            C3520h c3520h = new C3520h(new C3761i(), new C7052c(i, 0));
            if (imageView == null) {
                return;
            }
            ComponentCallbacks2C3418c.m15648v(imageView).mo12932w(new ImageModel(str)).mo12899a(C3894f.m17276o0(c3520h)).mo13624f(AbstractC3609j.f14282c).mo12907z0(imageView);
        }

        /* renamed from: k */
        public final void mo6745k(ImageView imageView, String str, int i, AbstractC3758f abstractC3758f) {
            C1441g.f6854a.mo6766b("Glides===", str);
            C3520h c3520h = new C3520h(abstractC3758f, new C7052c(i, 0));
            if (imageView == null) {
                return;
            }
            ComponentCallbacks2C3418c.m15648v(imageView).mo12933x(str).mo12899a(C3894f.m17276o0(c3520h)).mo12907z0(imageView);
        }

        /* renamed from: l */
        public final void mo6746l(Context context, String str) {
            C1441g.C1442a c1442a = C1441g.f6854a;
            c1442a.mo6766b("Glides===", str);
            c1442a.mo6766b("缓存图片", C7234l.m30623k("开始:", str));
            if (context == null) {
                return;
            }
            ComponentCallbacks2C3418c.m15647u(context).mo12932w(new ImageModel(str)).mo13624f(AbstractC3609j.f14282c).mo12902o0(new C1429a(str)).mo12896I0();
        }
    }

    /* renamed from: a */
    public static final void m7324a(String str, ImageView imageView, int i) {
        f6839a.mo6738b(str, imageView, i);
    }

    /* renamed from: b */
    public static final void m7325b(ImageView imageView, String str, AbstractC3758f abstractC3758f) {
        f6839a.mo6740d(imageView, str, abstractC3758f);
    }

    /* renamed from: c */
    public static final void m7326c(ImageView imageView, String str) {
        f6839a.mo6742f(imageView, str);
    }
}
