package p063c.p089d.p090a.p091j;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.basics.frame.bean.ImageModel;
import com.bumptech.glide.C3490k;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.load.C3538h;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.p274o.AbstractC3627j;
import com.bumptech.glide.load.p274o.C3651q;
import com.bumptech.glide.load.p280q.p281d.AbstractC3776f;
import com.bumptech.glide.load.p280q.p281d.C3779i;
import com.bumptech.glide.load.p280q.p281d.C3781k;
import com.bumptech.glide.p291r.AbstractC3911e;
import com.bumptech.glide.p291r.C3912f;
import com.bumptech.glide.p291r.p292j.AbstractC3926i;
import p063c.p089d.p090a.C1437d;
import p063c.p089d.p090a.p093l.C1454b0;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1482y;
import p416e.p417a.p418a.p419a.C7078b;
import p416e.p417a.p418a.p419a.C7079c;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: c.d.a.j.c */
/* loaded from: classes.dex */
public final class C1445c {

    /* renamed from: a */
    public static final C1446a f6845a = new C1446a(null);

    /* renamed from: c.d.a.j.c$a */
    /* loaded from: classes.dex */
    public static final class C1446a {

        /* renamed from: c.d.a.j.c$a$a */
        /* loaded from: classes.dex */
        public static final class C1447a implements AbstractC3911e<Drawable> {

            /* renamed from: a */
            final /* synthetic */ String f6846a;

            C1447a(String str) {
                this.f6846a = str;
            }

            @Override // com.bumptech.glide.p291r.AbstractC3911e
            /* renamed from: a */
            public boolean mo13085a(C3651q c3651q, Object obj, AbstractC3926i<Drawable> abstractC3926i, boolean z) {
                C7261l.m1863e(obj, "model");
                C7261l.m1863e(abstractC3926i, "target");
                C1459g.C1460a c1460a = C1459g.f6860a;
                StringBuilder sb = new StringBuilder();
                sb.append("缓存图片失败:");
                sb.append((Object) this.f6846a);
                sb.append((Object) (c3651q == null ? null : c3651q.getMessage()));
                c1460a.m20682b("缓存图片", sb.toString());
                return false;
            }

            @Override // com.bumptech.glide.p291r.AbstractC3911e
            /* renamed from: c */
            public boolean mo13084b(Drawable drawable, Object obj, AbstractC3926i<Drawable> abstractC3926i, EnumC3495a enumC3495a, boolean z) {
                C7261l.m1863e(obj, "model");
                C7261l.m1863e(abstractC3926i, "target");
                C7261l.m1863e(enumC3495a, "dataSource");
                C1459g.f6860a.m20682b("缓存图片", C7261l.m1857k("缓存图片成功:", this.f6846a));
                return false;
            }
        }

        private C1446a() {
        }

        public /* synthetic */ C1446a(C7256g c7256g) {
            this();
        }

        /* renamed from: h */
        private final void m20700h(ImageView imageView, String str, int i) {
            Context context;
            C3490k<Drawable> mo7550v;
            Context context2;
            C1459g.f6860a.m20682b("Glides===", str);
            if (!TextUtils.isEmpty(str)) {
                C3538h c3538h = new C3538h(new C3779i(), new C7079c(i, 0));
                if (imageView == null || (context2 = imageView.getContext()) == null) {
                    return;
                }
                mo7550v = ComponentCallbacks2C3436c.m14172u(context2).mo7549w(new ImageModel(str)).mo7597a(C3912f.m13083o0(c3538h));
            } else if (imageView == null || (context = imageView.getContext()) == null) {
                return;
            } else {
                mo7550v = ComponentCallbacks2C3436c.m14172u(context).mo7550v(Integer.valueOf(C1437d.f6627b));
            }
            mo7550v.m14006z0(imageView);
        }

        /* renamed from: i */
        private final void m20699i(ImageView imageView, String str, int i, AbstractC3776f abstractC3776f) {
            Context context;
            C3490k<Drawable> mo7550v;
            Context context2;
            C1459g.f6860a.m20682b("Glides===", str);
            if (!TextUtils.isEmpty(str)) {
                C3538h c3538h = new C3538h(abstractC3776f, new C7079c(i, 0));
                if (imageView == null || (context2 = imageView.getContext()) == null) {
                    return;
                }
                mo7550v = ComponentCallbacks2C3436c.m14172u(context2).mo7549w(new ImageModel(str)).mo7597a(C3912f.m13083o0(c3538h));
            } else if (imageView == null || (context = imageView.getContext()) == null) {
                return;
            } else {
                mo7550v = ComponentCallbacks2C3436c.m14172u(context).mo7550v(Integer.valueOf(C1437d.f6627b));
            }
            mo7550v.m14006z0(imageView);
        }

        /* renamed from: a */
        public final void m20707a(Context context, String str, ImageView imageView, int i, int i2) {
            C7261l.m1863e(imageView, "imageView");
            C1459g.f6860a.m20682b("Glides===", str);
            if (TextUtils.isEmpty(str) || context == null) {
                return;
            }
            ComponentCallbacks2C3436c.m14172u(context).mo7554m().mo7619E0(new ImageModel(str)).mo7597a(C3912f.m13083o0(new C7078b(i, i2))).m14006z0(imageView);
        }

        /* renamed from: b */
        public final void m20706b(String str, ImageView imageView, int i) {
            Cloneable mo7586f;
            C7261l.m1863e(imageView, "imageView");
            C1459g.f6860a.m20682b("Glides===", str);
            if (!TextUtils.isEmpty(str)) {
                C3490k<Drawable> mo7597a = ComponentCallbacks2C3436c.m14172u(imageView.getContext()).mo7549w(new ImageModel(str)).mo7597a(C3912f.m13083o0(new C3781k()));
                AbstractC3627j abstractC3627j = AbstractC3627j.f14289d;
                mo7586f = mo7597a.mo7586f(abstractC3627j).mo7596a0(i).mo7586f(abstractC3627j);
            } else {
                mo7586f = ComponentCallbacks2C3436c.m14172u(imageView.getContext()).mo7550v(Integer.valueOf(i)).mo7597a(C3912f.m13083o0(new C3781k())).mo7596a0(i).mo7586f(AbstractC3627j.f14289d);
            }
            ((C3490k) mo7586f).m14006z0(imageView);
        }

        /* renamed from: c */
        public final void m20705c(ImageView imageView, String str, int i, AbstractC3776f abstractC3776f) {
            Context context;
            C1459g.f6860a.m20682b("Glides===", str);
            if (!TextUtils.isEmpty(str)) {
                if (C1482y.m20589i(str)) {
                    m20697k(imageView, str, C1454b0.m20689a(imageView == null ? null : imageView.getContext(), 0), abstractC3776f);
                } else {
                    m20699i(imageView, str, 0, abstractC3776f);
                }
            } else if (imageView == null || (context = imageView.getContext()) == null) {
            } else {
                ComponentCallbacks2C3436c.m14172u(context).mo7550v(Integer.valueOf(i)).mo7592c().m14006z0(imageView);
            }
        }

        /* renamed from: d */
        public final void m20704d(ImageView imageView, String str, AbstractC3776f abstractC3776f) {
            Context context;
            C1459g.f6860a.m20682b("Glides===", str);
            if (!TextUtils.isEmpty(str)) {
                if (C1482y.m20589i(str)) {
                    m20697k(imageView, str, C1454b0.m20689a(imageView == null ? null : imageView.getContext(), 0), abstractC3776f);
                } else {
                    m20699i(imageView, str, 0, abstractC3776f);
                }
            } else if (imageView == null || (context = imageView.getContext()) == null) {
            } else {
                ComponentCallbacks2C3436c.m14172u(context).mo7550v(Integer.valueOf(C1437d.f6626a)).mo7592c().m14006z0(imageView);
            }
        }

        /* renamed from: e */
        public final void m20703e(ImageView imageView, String str, AbstractC3776f abstractC3776f) {
            C1459g.f6860a.m20682b("Glides===", str);
            if (!TextUtils.isEmpty(str)) {
                if (C1482y.m20589i(str)) {
                    m20697k(imageView, str, C1454b0.m20689a(imageView == null ? null : imageView.getContext(), 0), abstractC3776f);
                } else {
                    m20699i(imageView, str, 0, abstractC3776f);
                }
            }
        }

        /* renamed from: f */
        public final void m20702f(ImageView imageView, String str) {
            C1459g.f6860a.m20682b("Glides===", str);
            Context context = null;
            if (C1482y.m20589i(str)) {
                if (imageView != null) {
                    context = imageView.getContext();
                }
                m20698j(imageView, str, C1454b0.m20689a(context, 8));
                return;
            }
            if (imageView != null) {
                context = imageView.getContext();
            }
            m20700h(imageView, str, C1454b0.m20689a(context, 8));
        }

        /* renamed from: g */
        public final void m20701g(ImageView imageView, String str, int i) {
            C1459g.f6860a.m20682b("Glides===", str);
            Context context = null;
            if (C1482y.m20589i(str)) {
                if (imageView != null) {
                    context = imageView.getContext();
                }
                m20698j(imageView, str, C1454b0.m20689a(context, i));
                return;
            }
            if (imageView != null) {
                context = imageView.getContext();
            }
            m20700h(imageView, str, C1454b0.m20689a(context, i));
        }

        /* renamed from: j */
        public final void m20698j(ImageView imageView, String str, int i) {
            C1459g.f6860a.m20682b("Glides===", str);
            C3538h c3538h = new C3538h(new C3779i(), new C7079c(i, 0));
            if (imageView == null) {
                return;
            }
            ComponentCallbacks2C3436c.m14171v(imageView).mo7549w(new ImageModel(str)).mo7597a(C3912f.m13083o0(c3538h)).mo7586f(AbstractC3627j.f14288c).m14006z0(imageView);
        }

        /* renamed from: k */
        public final void m20697k(ImageView imageView, String str, int i, AbstractC3776f abstractC3776f) {
            C1459g.f6860a.m20682b("Glides===", str);
            C3538h c3538h = new C3538h(abstractC3776f, new C7079c(i, 0));
            if (imageView == null) {
                return;
            }
            ComponentCallbacks2C3436c.m14171v(imageView).mo7548x(str).mo7597a(C3912f.m13083o0(c3538h)).m14006z0(imageView);
        }

        /* renamed from: l */
        public final void m20696l(Context context, String str) {
            C1459g.C1460a c1460a = C1459g.f6860a;
            c1460a.m20682b("Glides===", str);
            c1460a.m20682b("缓存图片", C7261l.m1857k("开始:", str));
            if (context == null) {
                return;
            }
            ComponentCallbacks2C3436c.m14172u(context).mo7549w(new ImageModel(str)).mo7586f(AbstractC3627j.f14288c).mo7569o0(new C1447a(str)).m14016I0();
        }
    }

    /* renamed from: a */
    public static final void m20710a(String str, ImageView imageView, int i) {
        f6845a.m20706b(str, imageView, i);
    }

    /* renamed from: b */
    public static final void m20709b(ImageView imageView, String str, AbstractC3776f abstractC3776f) {
        f6845a.m20704d(imageView, str, abstractC3776f);
    }

    /* renamed from: c */
    public static final void m20708c(ImageView imageView, String str) {
        f6845a.m20702f(imageView, str);
    }
}
