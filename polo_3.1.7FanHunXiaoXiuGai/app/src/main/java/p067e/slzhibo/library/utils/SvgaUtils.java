package p067e.slzhibo.library.utils;

import android.text.TextUtils;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.io.InputStream;
import p067e.slzhibo.library.download.ResHotLoadManager;
import p067e.slzhibo.library.ui.view.widget.p357b0.SVGACallback;
import p067e.slzhibo.library.ui.view.widget.p357b0.SVGADrawable;
import p067e.slzhibo.library.ui.view.widget.p357b0.SVGADynamicEntity;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: e.t.a.i.c0 */
/* loaded from: classes2.dex */
public class SvgaUtils {

    /* compiled from: SvgaUtils.java */
    /* renamed from: e.t.a.i.c0$a */
    /* loaded from: classes2.dex */
    public static class C5972a extends SimpleRxObserver<InputStream> {

        /* renamed from: b */
        public final /* synthetic */ SVGAParser f20038b;

        /* renamed from: c */
        public final /* synthetic */ String f20039c;

        /* renamed from: d */
        public final /* synthetic */ SVGAImageView f20040d;

        /* compiled from: SvgaUtils.java */
        /* renamed from: e.t.a.i.c0$a$a */
        /* loaded from: classes2.dex */
        public class C5973a implements SVGAParser.AbstractC3036c {
            public C5973a() {
            }

            @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
            /* renamed from: a */
            public void mo1607a() {
            }

            @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
            /* renamed from: a */
            public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
                C5972a.this.f20040d.setVisibility(0);
                C5972a.this.f20040d.setVideoItem(sVGAVideoEntity);
                C5972a.this.f20040d.m13368e();
            }
        }

        public C5972a(SVGAParser sVGAParser, String str, SVGAImageView sVGAImageView) {
            this.f20038b = sVGAParser;
            this.f20039c = str;
            this.f20040d = sVGAImageView;
        }

        /* renamed from: a */
        public void accept(InputStream inputStream) {
            if (inputStream != null) {
                this.f20038b.m13353a(inputStream, this.f20039c, new C5973a(), true);
            }
        }
    }

    /* compiled from: SvgaUtils.java */
    /* renamed from: e.t.a.i.c0$b */
    /* loaded from: classes2.dex */
    public static class C5974b extends SimpleRxObserver<InputStream> {

        /* renamed from: b */
        public final /* synthetic */ SVGAParser f20042b;

        /* renamed from: c */
        public final /* synthetic */ String f20043c;

        /* renamed from: d */
        public final /* synthetic */ SVGACallback f20044d;

        /* renamed from: e */
        public final /* synthetic */ SVGAImageView f20045e;

        public C5974b(SVGAParser sVGAParser, String str, SVGACallback bVar, SVGAImageView sVGAImageView) {
            this.f20042b = sVGAParser;
            this.f20043c = str;
            this.f20044d = bVar;
            this.f20045e = sVGAImageView;
        }

        /* renamed from: a */
        public void accept(InputStream inputStream) {
            if (inputStream != null) {
                this.f20042b.m13353a(inputStream, this.f20043c, new C5975a(), true);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            SVGACallback bVar = this.f20044d;
            if (bVar != null) {
                bVar.mo2833a();
            }
        }

        /* compiled from: SvgaUtils.java */
        /* renamed from: e.t.a.i.c0$b$a */
        /* loaded from: classes2.dex */
        public class C5975a implements SVGAParser.AbstractC3036c {
            public C5975a() {
            }

            @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
            /* renamed from: a */
            public void mo1607a() {
                SVGACallback bVar = C5974b.this.f20044d;
                if (bVar != null) {
                    bVar.mo2833a();
                }
            }

            @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
            /* renamed from: a */
            public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
                C5974b.this.f20045e.setVisibility(0);
                C5974b.this.f20045e.setVideoItem(sVGAVideoEntity);
                C5974b.this.f20045e.m13368e();
            }
        }
    }

    /* compiled from: SvgaUtils.java */
    /* renamed from: e.t.a.i.c0$c */
    /* loaded from: classes2.dex */
    public static class C5976c implements SVGAParser.AbstractC3036c {

        /* renamed from: a */
        public final /* synthetic */ SVGAImageView f20047a;

        public C5976c(SVGAImageView sVGAImageView) {
            this.f20047a = sVGAImageView;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1607a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
            this.f20047a.setVisibility(0);
            this.f20047a.setImageDrawable(new SVGADrawable(sVGAVideoEntity));
            this.f20047a.m13368e();
        }
    }

    /* compiled from: SvgaUtils.java */
    /* renamed from: e.t.a.i.c0$d */
    /* loaded from: classes2.dex */
    public static class C5977d implements SVGAParser.AbstractC3036c {

        /* renamed from: a */
        public final /* synthetic */ SVGAImageView f20048a;

        /* renamed from: b */
        public final /* synthetic */ SVGADynamicEntity f20049b;

        public C5977d(SVGAImageView sVGAImageView, SVGADynamicEntity eVar) {
            this.f20048a = sVGAImageView;
            this.f20049b = eVar;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1607a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
            this.f20048a.setVisibility(0);
            this.f20048a.setVideoItem(sVGAVideoEntity, this.f20049b);
            this.f20048a.m13368e();
        }
    }

    /* renamed from: b */
    public static void m1611b(final String str, SVGAImageView sVGAImageView, SVGAParser sVGAParser) {
        if (!TextUtils.isEmpty(str) && sVGAImageView != null && sVGAParser != null) {
            if (!C6014k.m1338h(str)) {
                ResHotLoadManager.m4344b().m4350a();
                return;
            }
            try {
                Observable.m503a(true).m484c(new Function() { // from class: e.t.a.i.c
                    @Override // p481f.p482a.p483a0.Function
                    public final Object apply(Object obj) {
                        InputStream g;
                        Boolean bool = (Boolean) obj;
                        g = C6014k.m1339g(str);
                        return g;
                    }
                }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5972a(sVGAParser, str, sVGAImageView));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m1614a(final String str, SVGAImageView sVGAImageView, SVGAParser sVGAParser, SVGACallback bVar) {
        if (TextUtils.isEmpty(str)) {
            if (bVar != null) {
                bVar.mo2833a();
            }
        } else if (sVGAImageView != null && sVGAParser != null) {
            if (!C6014k.m1338h(str)) {
                if (bVar != null) {
                    bVar.mo2833a();
                }
                ResHotLoadManager.m4344b().m4350a();
                return;
            }
            try {
                Observable.m503a(true).m484c(new Function() { // from class: e.t.a.i.d
                    @Override // p481f.p482a.p483a0.Function
                    public final Object apply(Object obj) {
                        InputStream g;
                        Boolean bool = (Boolean) obj;
                        g = C6014k.m1339g(str);
                        return g;
                    }
                }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5974b(sVGAParser, str, bVar, sVGAImageView));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m1615a(String str, SVGAImageView sVGAImageView, SVGAParser sVGAParser) {
        if (!TextUtils.isEmpty(str) && sVGAImageView != null && sVGAParser != null) {
            sVGAParser.m13346b(str, new C5976c(sVGAImageView));
        }
    }

    /* renamed from: a */
    public static void m1613a(String str, SVGAImageView sVGAImageView, SVGADynamicEntity eVar, SVGAParser sVGAParser) {
        if (!TextUtils.isEmpty(str) && sVGAImageView != null && sVGAParser != null) {
            sVGAParser.m13346b(str, new C5977d(sVGAImageView, eVar));
        }
    }
}
