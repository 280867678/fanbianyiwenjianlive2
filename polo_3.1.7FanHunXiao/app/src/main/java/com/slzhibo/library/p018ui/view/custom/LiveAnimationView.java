package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.CarDownloadEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.LeftAnimEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.p018ui.view.custom.LiveAnimationView;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import p067e.p304t.p305a.p312f.CarDownLoadManager;
import p067e.p304t.p305a.p312f.GiftDownLoadManager;
import p067e.p304t.p305a.p312f.NobilityDownLoadManager;
import p067e.p304t.p305a.p316h.p325d.p326q.SimpleSVGACallBack;
import p067e.p304t.p305a.p316h.p328f.p337d.CustomAnimImpl;
import p067e.p304t.p305a.p316h.p328f.p337d.GiftAnimManage;
import p067e.p304t.p305a.p316h.p328f.p337d.GiftAnimModel;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGADrawable;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGADynamicEntity;
import p067e.p304t.p305a.p432i.C6014k;
import p067e.p304t.p305a.p432i.p437k0.LeftAnimManager;
import p481f.p482a.Observable;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.Function;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.custom.LiveAnimationView */
/* loaded from: classes2.dex */
public class LiveAnimationView extends RelativeLayout {

    /* renamed from: b */
    public Context f6112b;

    /* renamed from: c */
    public LeftAnimManager f6113c;

    /* renamed from: d */
    public GiftAnimManage f6114d;

    /* renamed from: e */
    public SVGAImageView f6115e;

    /* renamed from: f */
    public SVGAImageView f6116f;

    /* renamed from: g */
    public SVGAImageView f6117g;

    /* renamed from: h */
    public SVGAParser f6118h;

    /* renamed from: i */
    public SimpleSVGACallBack f6119i;

    /* renamed from: j */
    public SimpleSVGACallBack f6120j;

    /* renamed from: k */
    public SimpleSVGACallBack f6121k;

    /* renamed from: l */
    public AbstractC2341i f6122l;

    /* renamed from: m */
    public Disposable f6123m;

    /* renamed from: n */
    public Disposable f6124n;

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAnimationView$a */
    /* loaded from: classes2.dex */
    public class C2330a implements GiftAnimManage.AbstractC5760b {
        public C2330a() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p337d.GiftAnimManage.AbstractC5760b
        /* renamed from: a */
        public void mo3295a(GiftAnimModel dVar) {
            if (LiveAnimationView.this.f6122l != null) {
                LiveAnimationView.this.f6122l.mo16337a(dVar);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p337d.GiftAnimManage.AbstractC5760b
        /* renamed from: b */
        public void mo3294b(GiftAnimModel dVar) {
            if (LiveAnimationView.this.f6122l != null) {
                LiveAnimationView.this.f6122l.mo16336b(dVar);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAnimationView$b */
    /* loaded from: classes2.dex */
    public class C2331b implements Observer<InputStream> {

        /* renamed from: b */
        public final /* synthetic */ GiftItemEntity f6126b;

        /* renamed from: com.slzhibo.library.ui.view.custom.LiveAnimationView$b$a */
        /* loaded from: classes2.dex */
        public class C2332a implements SVGAParser.AbstractC3036c {
            public C2332a() {
            }

            @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
            /* renamed from: a */
            public void mo1607a() {
                C2331b bVar = C2331b.this;
                LiveAnimationView.this.m16353c(bVar.f6126b);
            }

            @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
            /* renamed from: a */
            public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
                LiveAnimationView.this.f6115e.setVisibility(0);
                LiveAnimationView.this.f6115e.setVideoItem(sVGAVideoEntity);
                LiveAnimationView.this.f6115e.m13368e();
            }
        }

        public C2331b(GiftItemEntity giftItemEntity) {
            this.f6126b = giftItemEntity;
        }

        /* renamed from: a */
        public void onNext(InputStream inputStream) {
            if (inputStream == null) {
                LiveAnimationView liveAnimationView = LiveAnimationView.this;
                liveAnimationView.m16367a(liveAnimationView.f6119i);
                return;
            }
            if (LiveAnimationView.this.f6118h == null) {
                LiveAnimationView liveAnimationView2 = LiveAnimationView.this;
                liveAnimationView2.f6118h = new SVGAParser(liveAnimationView2.f6112b);
            }
            LiveAnimationView.this.f6118h.m13353a(inputStream, this.f6126b.giftDirPath, new C2332a(), true);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            LiveAnimationView.this.m16353c(this.f6126b);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            LiveAnimationView.this.f6123m = bVar;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAnimationView$d */
    /* loaded from: classes2.dex */
    public class C2334d implements Observer<InputStream> {

        /* renamed from: b */
        public final /* synthetic */ String f6130b;

        /* renamed from: com.slzhibo.library.ui.view.custom.LiveAnimationView$d$a */
        /* loaded from: classes2.dex */
        public class C2335a implements SVGAParser.AbstractC3036c {
            public C2335a() {
            }

            @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
            /* renamed from: a */
            public void mo1607a() {
                LiveAnimationView liveAnimationView = LiveAnimationView.this;
                liveAnimationView.m16367a(liveAnimationView.f6120j);
            }

            @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
            /* renamed from: a */
            public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
                LiveAnimationView.this.f6117g.setVisibility(0);
                LiveAnimationView.this.f6117g.setVideoItem(sVGAVideoEntity);
                LiveAnimationView.this.f6117g.m13368e();
            }
        }

        public C2334d(String str) {
            this.f6130b = str;
        }

        /* renamed from: a */
        public void onNext(InputStream inputStream) {
            if (inputStream == null) {
                LiveAnimationView liveAnimationView = LiveAnimationView.this;
                liveAnimationView.m16367a(liveAnimationView.f6120j);
                return;
            }
            if (LiveAnimationView.this.f6118h == null) {
                LiveAnimationView liveAnimationView2 = LiveAnimationView.this;
                liveAnimationView2.f6118h = new SVGAParser(liveAnimationView2.f6112b);
            }
            LiveAnimationView.this.f6118h.m13353a(inputStream, this.f6130b, new C2335a(), true);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            LiveAnimationView liveAnimationView = LiveAnimationView.this;
            liveAnimationView.m16367a(liveAnimationView.f6120j);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            LiveAnimationView.this.f6124n = bVar;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAnimationView$h */
    /* loaded from: classes2.dex */
    public class C2339h implements Observer<InputStream> {

        /* renamed from: b */
        public final /* synthetic */ String f6139b;

        /* renamed from: c */
        public final /* synthetic */ String f6140c;

        /* renamed from: d */
        public final /* synthetic */ int f6141d;

        /* renamed from: com.slzhibo.library.ui.view.custom.LiveAnimationView$h$a */
        /* loaded from: classes2.dex */
        public class C2340a implements SVGAParser.AbstractC3036c {

            /* renamed from: a */
            public final /* synthetic */ SVGADynamicEntity f6143a;

            public C2340a(SVGADynamicEntity eVar) {
                this.f6143a = eVar;
            }

            @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
            /* renamed from: a */
            public void mo1607a() {
                LiveAnimationView liveAnimationView = LiveAnimationView.this;
                liveAnimationView.m16367a(liveAnimationView.f6119i);
            }

            @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
            /* renamed from: a */
            public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
                LiveAnimationView.this.f6115e.setVisibility(0);
                LiveAnimationView.this.f6115e.setVideoItem(sVGAVideoEntity, this.f6143a);
                LiveAnimationView.this.f6115e.m13368e();
            }
        }

        public C2339h(String str, String str2, int i) {
            this.f6139b = str;
            this.f6140c = str2;
            this.f6141d = i;
        }

        /* renamed from: a */
        public void onNext(InputStream inputStream) {
            if (inputStream == null) {
                LiveAnimationView liveAnimationView = LiveAnimationView.this;
                liveAnimationView.m16367a(liveAnimationView.f6119i);
                return;
            }
            SVGADynamicEntity nobilitySVGADynamicEntity = GlideUtils.getNobilitySVGADynamicEntity(LiveAnimationView.this.f6112b, this.f6139b, this.f6140c, this.f6141d);
            if (LiveAnimationView.this.f6118h == null) {
                LiveAnimationView liveAnimationView2 = LiveAnimationView.this;
                liveAnimationView2.f6118h = new SVGAParser(liveAnimationView2.f6112b);
            }
            LiveAnimationView.this.f6118h.m13353a(inputStream, String.valueOf(this.f6141d), new C2340a(nobilitySVGADynamicEntity), true);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            LiveAnimationView liveAnimationView = LiveAnimationView.this;
            liveAnimationView.m16367a(liveAnimationView.f6119i);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            LiveAnimationView.this.f6123m = bVar;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAnimationView$i */
    /* loaded from: classes2.dex */
    public interface AbstractC2341i {
        /* renamed from: a */
        void mo16337a(GiftAnimModel dVar);

        /* renamed from: b */
        void mo16336b(GiftAnimModel dVar);
    }

    public LiveAnimationView(Context context) {
        super(context);
        m16376a(context);
    }

    public void setAnimationCallback(SimpleSVGACallBack jVar, SimpleSVGACallBack jVar2, AbstractC2341i iVar, SimpleSVGACallBack jVar3) {
        this.f6119i = jVar;
        this.f6121k = jVar2;
        this.f6122l = iVar;
        this.f6120j = jVar3;
        m16354c();
    }

    public void setGiftAnimViewVisibility(int i) {
        this.f6115e.setVisibility(i);
    }

    public void setGuardEnterAnimViewVisibility(int i) {
        this.f6116f.setVisibility(i);
    }

    /* renamed from: c */
    public final void m16354c() {
        SimpleSVGACallBack jVar = this.f6119i;
        if (jVar != null) {
            this.f6115e.setCallback(jVar);
        }
        SimpleSVGACallBack jVar2 = this.f6121k;
        if (jVar2 != null) {
            this.f6116f.setCallback(jVar2);
        }
        SimpleSVGACallBack jVar3 = this.f6120j;
        if (jVar3 != null) {
            this.f6117g.setCallback(jVar3);
        }
    }

    /* renamed from: d */
    public boolean m16349d() {
        return this.f6115e.m13371c();
    }

    /* renamed from: e */
    public void m16347e() {
        GiftAnimManage cVar = this.f6114d;
        if (cVar != null) {
            cVar.m3314a();
        }
        LeftAnimManager iVar = this.f6113c;
        if (iVar != null) {
            iVar.m1330a();
        }
        SVGAImageView sVGAImageView = this.f6115e;
        if (sVGAImageView != null) {
            sVGAImageView.setVisibility(4);
            this.f6115e.m13375a(true);
            this.f6115e.clearAnimation();
        }
        SVGAImageView sVGAImageView2 = this.f6116f;
        if (sVGAImageView2 != null) {
            sVGAImageView2.setVisibility(4);
            this.f6116f.m13375a(true);
            this.f6116f.clearAnimation();
        }
        SVGAImageView sVGAImageView3 = this.f6117g;
        if (sVGAImageView3 != null) {
            sVGAImageView3.setVisibility(4);
            this.f6117g.m13375a(true);
            this.f6117g.clearAnimation();
        }
        Disposable bVar = this.f6123m;
        if (bVar != null && !bVar.isDisposed()) {
            this.f6123m.dispose();
            this.f6123m = null;
        }
        Disposable bVar2 = this.f6124n;
        if (bVar2 != null && !bVar2.isDisposed()) {
            this.f6124n.dispose();
            this.f6124n = null;
        }
        if (this.f6118h != null) {
            this.f6118h = null;
        }
    }

    /* renamed from: f */
    public void m16345f() {
        this.f6115e.m13375a(true);
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAnimationView$c */
    /* loaded from: classes2.dex */
    public class C2333c implements SVGAParser.AbstractC3036c {
        public C2333c() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
            LiveAnimationView.this.f6115e.setVisibility(0);
            LiveAnimationView.this.f6115e.setVideoItem(sVGAVideoEntity);
            LiveAnimationView.this.f6115e.m13368e();
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1607a() {
            LiveAnimationView liveAnimationView = LiveAnimationView.this;
            liveAnimationView.m16367a(liveAnimationView.f6119i);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAnimationView$g */
    /* loaded from: classes2.dex */
    public class C2338g implements SVGAParser.AbstractC3036c {
        public C2338g() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
            LiveAnimationView.this.f6115e.setVisibility(0);
            LiveAnimationView.this.f6115e.setVideoItem(sVGAVideoEntity);
            LiveAnimationView.this.f6115e.m13368e();
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1607a() {
            LiveAnimationView liveAnimationView = LiveAnimationView.this;
            liveAnimationView.m16367a(liveAnimationView.f6119i);
        }
    }

    public LiveAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m16376a(context);
    }

    /* renamed from: b */
    public final void m16362b() {
        this.f6113c = new LeftAnimManager(this.f6112b);
        this.f6113c.m1329a((LinearLayout) findViewById(R$id.ll_left_anim));
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAnimationView$e */
    /* loaded from: classes2.dex */
    public class C2336e implements SVGAParser.AbstractC3036c {

        /* renamed from: a */
        public final /* synthetic */ SVGADynamicEntity f6133a;

        public C2336e(SVGADynamicEntity eVar) {
            this.f6133a = eVar;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
            LiveAnimationView.this.f6116f.setVisibility(0);
            LiveAnimationView.this.f6116f.setImageDrawable(new SVGADrawable(sVGAVideoEntity, this.f6133a));
            LiveAnimationView.this.f6116f.m13368e();
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1607a() {
            LiveAnimationView liveAnimationView = LiveAnimationView.this;
            liveAnimationView.m16367a(liveAnimationView.f6121k);
        }
    }

    /* renamed from: a */
    public final void m16376a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_layout_live_animation_view, this);
        this.f6112b = context;
        this.f6115e = (SVGAImageView) findViewById(R$id.sv_anim_big_gift);
        this.f6116f = (SVGAImageView) findViewById(R$id.sv_anim_enter);
        this.f6117g = (SVGAImageView) findViewById(R$id.sv_anim_car);
        m16378a();
        m16362b();
    }

    /* renamed from: b */
    public void m16356b(GiftAnimModel dVar, GiftItemEntity giftItemEntity) {
        if (giftItemEntity.isUpdateGiftAnimRes()) {
            GiftDownLoadManager.m4388g().m4402b(giftItemEntity);
        }
        this.f6114d.m3298c(dVar);
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAnimationView$f */
    /* loaded from: classes2.dex */
    public class C2337f implements SVGAParser.AbstractC3036c {

        /* renamed from: a */
        public final /* synthetic */ boolean f6135a;

        /* renamed from: b */
        public final /* synthetic */ SocketMessageEvent.ResultData f6136b;

        public C2337f(boolean z, SocketMessageEvent.ResultData resultData) {
            this.f6135a = z;
            this.f6136b = resultData;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
            LiveAnimationView.this.f6117g.setVisibility(0);
            LiveAnimationView.this.f6117g.setVideoItem(sVGAVideoEntity);
            LiveAnimationView.this.f6117g.m13368e();
            if (this.f6135a) {
                Context context = LiveAnimationView.this.f6112b;
                SocketMessageEvent.ResultData resultData = this.f6136b;
                LiveAnimationView.this.m16364a("0", GlideUtils.getCarSVGADynamicEntity(context, resultData.avatar, resultData.userName, AppUtils.formatExpGrade(resultData.expGrade), this.f6136b.carName));
            }
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1607a() {
            LiveAnimationView liveAnimationView = LiveAnimationView.this;
            liveAnimationView.m16367a(liveAnimationView.f6120j);
            if (this.f6135a) {
                LiveAnimationView liveAnimationView2 = LiveAnimationView.this;
                liveAnimationView2.m16367a(liveAnimationView2.f6121k);
            }
        }
    }

    /* renamed from: b */
    public final void m16355b(final String str) {
        if (TextUtils.isEmpty(str) || this.f6117g == null) {
            m16367a(this.f6120j);
            return;
        }
        try {
            Observable.m503a(true).m484c(new Function() { // from class: e.t.a.h.f.a.s
                @Override // p481f.p482a.p483a0.Function
                public final Object apply(Object obj) {
                    InputStream carSVGAFileInputStream;
                    Boolean bool = (Boolean) obj;
                    carSVGAFileInputStream = AppUtils.getCarSVGAFileInputStream(str);
                    return carSVGAFileInputStream;
                }
            }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2334d(str));
        } catch (Exception e) {
            e.printStackTrace();
            m16367a(this.f6120j);
        }
    }

    /* renamed from: c */
    public void m16353c(GiftItemEntity giftItemEntity) {
        GiftDownLoadManager.m4388g().m4402b(giftItemEntity);
        m16350c(giftItemEntity.animalUrl);
    }

    /* renamed from: c */
    public void m16350c(String str) {
        if (TextUtils.isEmpty(str) || this.f6115e == null) {
            m16367a(this.f6119i);
            return;
        }
        try {
            if (this.f6118h == null) {
                this.f6118h = new SVGAParser(this.f6112b);
            }
            this.f6118h.m13350a(new URL(GlideUtils.formatDownUrl(str)), new C2333c());
        } catch (Exception e) {
            e.printStackTrace();
            m16367a(this.f6119i);
        }
    }

    /* renamed from: a */
    public final void m16378a() {
        this.f6114d = new GiftAnimManage(this.f6112b);
        GiftAnimManage cVar = this.f6114d;
        cVar.m3313a((LinearLayout) findViewById(R$id.ll_left_anim_gift), 2);
        cVar.m3304a(false);
        cVar.m3305a(new CustomAnimImpl());
        cVar.m3310a(new C2330a());
    }

    /* renamed from: a */
    public void m16366a(GiftAnimModel dVar, GiftItemEntity giftItemEntity) {
        if (giftItemEntity.isUpdateGiftAnimRes()) {
            GiftDownLoadManager.m4388g().m4402b(giftItemEntity);
        }
        this.f6114d.m3301b(dVar);
    }

    /* renamed from: b */
    public void m16360b(SocketMessageEvent.ResultData resultData) {
        LeftAnimEntity leftAnimEntity = new LeftAnimEntity();
        leftAnimEntity.userName = resultData.userName;
        leftAnimEntity.userId = resultData.userId;
        leftAnimEntity.avatar = resultData.avatar;
        leftAnimEntity.nobilityType = resultData.nobilityType;
        leftAnimEntity.leftAnimType = ConstantUtils.LEFT_ANIM_ENTER_NOBILITY_TYPE;
        this.f6113c.m1328a(leftAnimEntity);
    }

    /* renamed from: c */
    public void m16352c(SocketMessageEvent.ResultData resultData) {
        LeftAnimEntity leftAnimEntity = new LeftAnimEntity();
        leftAnimEntity.userName = resultData.userName;
        leftAnimEntity.userId = resultData.userId;
        leftAnimEntity.avatar = resultData.avatar;
        leftAnimEntity.nobilityType = resultData.nobilityType;
        leftAnimEntity.leftAnimType = ConstantUtils.LEFT_ANIM_OPEN_NOBILITY_TYPE;
        this.f6113c.m1328a(leftAnimEntity);
    }

    /* renamed from: a */
    public final void m16367a(SimpleSVGACallBack jVar) {
        if (jVar != null) {
            jVar.mo2833a();
        }
    }

    /* renamed from: a */
    public void m16375a(final GiftItemEntity giftItemEntity) {
        if (TextUtils.isEmpty(giftItemEntity.giftDirPath) || this.f6115e == null) {
            m16367a(this.f6119i);
            return;
        }
        try {
            Observable.m503a(true).m484c(new Function() { // from class: e.t.a.h.f.a.r
                @Override // p481f.p482a.p483a0.Function
                public final Object apply(Object obj) {
                    return LiveAnimationView.this.m16374a(giftItemEntity, (Boolean) obj);
                }
            }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2331b(giftItemEntity));
        } catch (Exception e) {
            e.printStackTrace();
            m16367a(this.f6119i);
        }
    }

    /* renamed from: b */
    public final void m16359b(SocketMessageEvent.ResultData resultData, boolean z) {
        CarDownloadEntity carDownloadEntity = new CarDownloadEntity();
        carDownloadEntity.imgUrl = resultData.carIcon;
        carDownloadEntity.f4631id = resultData.carId;
        carDownloadEntity.name = resultData.carName;
        carDownloadEntity.animalUrl = resultData.carOnlineUrl;
        if (TextUtils.isEmpty(carDownloadEntity.animalUrl)) {
            CarDownLoadManager.m4420c().m4422b();
            m16367a(this.f6120j);
            if (z) {
                m16367a(this.f6121k);
                return;
            }
            return;
        }
        CarDownLoadManager.m4420c().m4425a(carDownloadEntity);
        if (this.f6118h == null) {
            this.f6118h = new SVGAParser(this.f6112b);
        }
        try {
            this.f6118h.m13350a(new URL(carDownloadEntity.getAnimalUrl()), new C2337f(z, resultData));
        } catch (MalformedURLException e) {
            e.printStackTrace();
            m16367a(this.f6120j);
            if (z) {
                m16367a(this.f6121k);
            }
        }
    }

    /* renamed from: a */
    public /* synthetic */ InputStream m16374a(GiftItemEntity giftItemEntity, Boolean bool) throws Exception {
        return m16365a(giftItemEntity.giftDirPath);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public void m16364a(String str, SVGADynamicEntity eVar) {
        char c;
        String str2;
        switch (str.hashCode()) {
            case 48:
                if (str.equals("0")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 49:
                if (str.equals("1")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (str.equals("2")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (str.equals("3")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            str2 = ConstantUtils.YEAR_GUARD_ENTER_ANIM_PATH;
        } else if (c == 1 || c == 2) {
            str2 = ConstantUtils.MONTH_GUARD_ENTER_ANIM_PATH;
        } else if (c == 3) {
            str2 = ConstantUtils.CAR_ENTER_ANIM_PATH;
        } else {
            return;
        }
        if (this.f6118h == null) {
            this.f6118h = new SVGAParser(this.f6112b);
        }
        this.f6118h.m13346b(str2, new C2336e(eVar));
    }

    /* renamed from: a */
    public void m16373a(SocketMessageEvent.ResultData resultData) {
        LeftAnimEntity leftAnimEntity = new LeftAnimEntity();
        leftAnimEntity.userName = resultData.userName;
        leftAnimEntity.userId = resultData.userId;
        leftAnimEntity.avatar = resultData.avatar;
        leftAnimEntity.guardType = resultData.guardType;
        leftAnimEntity.leftAnimType = ConstantUtils.LEFT_ANIM_OPEN_GUARD_TYPE;
        this.f6113c.m1328a(leftAnimEntity);
    }

    /* renamed from: b */
    public void m16361b(GiftItemEntity giftItemEntity) {
        String str = giftItemEntity.name;
        String str2 = giftItemEntity.avatar;
        int i = giftItemEntity.nobilityType;
        String b = NobilityDownLoadManager.m4362b().m4361b(i);
        if (!C6014k.m1336j(b)) {
            NobilityDownLoadManager.m4362b().m4356e(i);
            return;
        }
        try {
            Observable.m503a(new FileInputStream(new File(b))).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2339h(str2, str, i));
        } catch (Exception e) {
            e.printStackTrace();
            m16367a(this.f6119i);
        }
    }

    /* renamed from: a */
    public void m16372a(SocketMessageEvent.ResultData resultData, boolean z) {
        CarDownloadEntity a = CarDownLoadManager.m4420c().m4423a(resultData.carId);
        if (a == null) {
            m16359b(resultData, z);
            return;
        }
        if (z) {
            m16364a("0", GlideUtils.getCarSVGADynamicEntity(this.f6112b, resultData.avatar, resultData.userName, AppUtils.formatExpGrade(resultData.expGrade), a.name));
        }
        m16355b(a.f4631id);
    }

    /* renamed from: a */
    public void m16377a(int i) {
        String str = i == NumberUtils.string2int("3") ? ConstantUtils.YEAR_GUARD_OPEN_ANIM_PATH : ConstantUtils.MONTH_GUARD_OPEN_ANIM_PATH;
        if (this.f6118h == null) {
            this.f6118h = new SVGAParser(this.f6112b);
        }
        this.f6118h.m13346b(str, new C2338g());
    }

    /* renamed from: a */
    public final InputStream m16365a(String str) throws Exception {
        File file = new File(AppUtils.getLocalGiftFilePath(str));
        if (!C6014k.m1344d(file)) {
            return null;
        }
        return new FileInputStream(file);
    }
}
