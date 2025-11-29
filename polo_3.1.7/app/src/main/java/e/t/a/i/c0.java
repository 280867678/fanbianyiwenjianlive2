package e.t.a.i;

import android.text.TextUtils;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.f.o;
import e.t.a.h.f.k.b0.e;
import f.a.a0.h;
import f.a.m;
import f.a.r;
import java.io.InputStream;

/* compiled from: SvgaUtils.java */
/* loaded from: classes2.dex */
public class c0 {

    /* compiled from: SvgaUtils.java */
    /* loaded from: classes2.dex */
    public static class a extends SimpleRxObserver<InputStream> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SVGAParser f13837b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f13838c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ SVGAImageView f13839d;

        /* compiled from: SvgaUtils.java */
        /* renamed from: e.t.a.i.c0$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0163a implements SVGAParser.c {
            public C0163a() {
            }

            @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
            public void a() {
            }

            @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
            public void a(SVGAVideoEntity sVGAVideoEntity) {
                a.this.f13839d.setVisibility(0);
                a.this.f13839d.setVideoItem(sVGAVideoEntity);
                a.this.f13839d.e();
            }
        }

        public a(SVGAParser sVGAParser, String str, SVGAImageView sVGAImageView) {
            this.f13837b = sVGAParser;
            this.f13838c = str;
            this.f13839d = sVGAImageView;
        }

        /* renamed from: a */
        public void accept(InputStream inputStream) {
            if (inputStream != null) {
                this.f13837b.a(inputStream, this.f13838c, new C0163a(), true);
            }
        }
    }

    /* compiled from: SvgaUtils.java */
    /* loaded from: classes2.dex */
    public static class b extends SimpleRxObserver<InputStream> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SVGAParser f13841b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f13842c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ e.t.a.h.f.k.b0.b f13843d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ SVGAImageView f13844e;

        public b(SVGAParser sVGAParser, String str, e.t.a.h.f.k.b0.b bVar, SVGAImageView sVGAImageView) {
            this.f13841b = sVGAParser;
            this.f13842c = str;
            this.f13843d = bVar;
            this.f13844e = sVGAImageView;
        }

        /* renamed from: a */
        public void accept(InputStream inputStream) {
            if (inputStream != null) {
                this.f13841b.a(inputStream, this.f13842c, new a(), true);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            e.t.a.h.f.k.b0.b bVar = this.f13843d;
            if (bVar != null) {
                bVar.a();
            }
        }

        /* compiled from: SvgaUtils.java */
        /* loaded from: classes2.dex */
        public class a implements SVGAParser.c {
            public a() {
            }

            @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
            public void a() {
                e.t.a.h.f.k.b0.b bVar = b.this.f13843d;
                if (bVar != null) {
                    bVar.a();
                }
            }

            @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
            public void a(SVGAVideoEntity sVGAVideoEntity) {
                b.this.f13844e.setVisibility(0);
                b.this.f13844e.setVideoItem(sVGAVideoEntity);
                b.this.f13844e.e();
            }
        }
    }

    /* compiled from: SvgaUtils.java */
    /* loaded from: classes2.dex */
    public static class c implements SVGAParser.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SVGAImageView f13846a;

        public c(SVGAImageView sVGAImageView) {
            this.f13846a = sVGAImageView;
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a(SVGAVideoEntity sVGAVideoEntity) {
            this.f13846a.setVisibility(0);
            this.f13846a.setImageDrawable(new e.t.a.h.f.k.b0.d(sVGAVideoEntity));
            this.f13846a.e();
        }
    }

    /* compiled from: SvgaUtils.java */
    /* loaded from: classes2.dex */
    public static class d implements SVGAParser.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SVGAImageView f13847a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ e f13848b;

        public d(SVGAImageView sVGAImageView, e eVar) {
            this.f13847a = sVGAImageView;
            this.f13848b = eVar;
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a(SVGAVideoEntity sVGAVideoEntity) {
            this.f13847a.setVisibility(0);
            this.f13847a.setVideoItem(sVGAVideoEntity, this.f13848b);
            this.f13847a.e();
        }
    }

    public static void b(final String str, SVGAImageView sVGAImageView, SVGAParser sVGAParser) {
        if (!TextUtils.isEmpty(str) && sVGAImageView != null && sVGAParser != null) {
            if (!k.h(str)) {
                o.b().a();
                return;
            }
            try {
                m.a(true).c(new h() { // from class: e.t.a.i.c
                    @Override // f.a.a0.h
                    public final Object apply(Object obj) {
                        InputStream g2;
                        Boolean bool = (Boolean) obj;
                        g2 = k.g(str);
                        return g2;
                    }
                }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new a(sVGAParser, str, sVGAImageView));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void a(final String str, SVGAImageView sVGAImageView, SVGAParser sVGAParser, e.t.a.h.f.k.b0.b bVar) {
        if (TextUtils.isEmpty(str)) {
            if (bVar != null) {
                bVar.a();
            }
        } else if (sVGAImageView != null && sVGAParser != null) {
            if (!k.h(str)) {
                if (bVar != null) {
                    bVar.a();
                }
                o.b().a();
                return;
            }
            try {
                m.a(true).c(new h() { // from class: e.t.a.i.d
                    @Override // f.a.a0.h
                    public final Object apply(Object obj) {
                        InputStream g2;
                        Boolean bool = (Boolean) obj;
                        g2 = k.g(str);
                        return g2;
                    }
                }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new b(sVGAParser, str, bVar, sVGAImageView));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void a(String str, SVGAImageView sVGAImageView, SVGAParser sVGAParser) {
        if (!TextUtils.isEmpty(str) && sVGAImageView != null && sVGAParser != null) {
            sVGAParser.b(str, new c(sVGAImageView));
        }
    }

    public static void a(String str, SVGAImageView sVGAImageView, e eVar, SVGAParser sVGAParser) {
        if (!TextUtils.isEmpty(str) && sVGAImageView != null && sVGAParser != null) {
            sVGAParser.b(str, new d(sVGAImageView, eVar));
        }
    }
}
