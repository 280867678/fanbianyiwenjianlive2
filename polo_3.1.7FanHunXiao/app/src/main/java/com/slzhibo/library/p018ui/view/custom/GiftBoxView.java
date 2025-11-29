package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.support.p001v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.p017db.GiftBoxEntity;
import com.slzhibo.library.p018ui.view.custom.GiftBoxView;
import com.slzhibo.library.p018ui.view.widget.badgeView.QBadgeView;
import com.slzhibo.library.p018ui.view.widget.progress.AnimDownloadProgressButton;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p067e.p304t.p305a.p432i.C5991i;
import p067e.p304t.p305a.p432i.DBUtils;
import p067e.p304t.p305a.p432i.RxViewUtils;
import p481f.p482a.Observable;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.Consumer;
import p481f.p482a.p483a0.Function;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.custom.GiftBoxView */
/* loaded from: classes2.dex */
public class GiftBoxView extends RelativeLayout {

    /* renamed from: b */
    public ImageView f5972b;

    /* renamed from: c */
    public QBadgeView f5973c;

    /* renamed from: d */
    public List<GiftBoxEntity> f5974d;

    /* renamed from: e */
    public TextView f5975e;

    /* renamed from: f */
    public AnimDownloadProgressButton f5976f;

    /* renamed from: g */
    public Disposable f5977g;

    /* renamed from: h */
    public State f5978h;

    /* renamed from: i */
    public Disposable f5979i;

    /* renamed from: j */
    public Disposable f5980j;

    /* renamed from: k */
    public RelativeLayout f5981k;

    /* renamed from: l */
    public AbstractC2297d f5982l;

    /* renamed from: com.slzhibo.library.ui.view.custom.GiftBoxView$State */
    /* loaded from: classes2.dex */
    public enum State {
        INIT,
        WAITING,
        OPENING,
        LOADING,
        EXPIRED
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.GiftBoxView$a */
    /* loaded from: classes2.dex */
    public class C2294a extends SimpleRxObserver<Long> {

        /* renamed from: b */
        public final /* synthetic */ long f5983b;

        public C2294a(long j) {
            this.f5983b = j;
        }

        /* renamed from: a */
        public void accept(Long l) {
            if (AppUtils.isConsumptionPermissionUser()) {
                GiftBoxView.this.f5975e.setText(C5991i.m1475e(l.longValue()));
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onComplete() {
            GiftBoxView.this.m16529m();
            GiftBoxView.this.m16556a(this.f5983b);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            GiftBoxView.this.f5979i = bVar;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.GiftBoxView$b */
    /* loaded from: classes2.dex */
    public class C2295b extends SimpleRxObserver<Long> {
        public C2295b() {
        }

        /* renamed from: a */
        public void accept(Long l) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onComplete() {
            GiftBoxEntity giftBoxEntity = (GiftBoxEntity) GiftBoxView.this.f5974d.remove(0);
            GiftBoxView.this.setBadgeCount();
            if (GiftBoxView.this.f5974d.size() == 0) {
                GiftBoxView.this.m16532j();
            } else {
                GiftBoxView.this.m16531k();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            GiftBoxView.this.f5980j = bVar;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.GiftBoxView$c */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C2296c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5986a = new int[State.values().length];

        static {
            try {
                f5986a[State.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5986a[State.EXPIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5986a[State.OPENING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5986a[State.LOADING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5986a[State.WAITING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.GiftBoxView$d */
    /* loaded from: classes2.dex */
    public interface AbstractC2297d {
        /* renamed from: a */
        void mo16525a(GiftBoxEntity giftBoxEntity);

        /* renamed from: b */
        void mo16524b(GiftBoxEntity giftBoxEntity);
    }

    public GiftBoxView(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public void m16537e() {
        this.f5981k.setVisibility(8);
        this.f5974d.clear();
        this.f5978h = State.INIT;
        m16541c();
        m16544b();
        m16557a();
        m16539d();
    }

    /* renamed from: f */
    public final void m16536f() {
        RxViewUtils.m1121a().m1120a(this.f5981k, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.g
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                GiftBoxView.this.m16546a(obj);
            }
        });
    }

    /* renamed from: g */
    public /* synthetic */ void m16535g() {
        this.f5976f.setVisibility(8);
        this.f5976f.setProgress(0.0f);
        m16530l();
    }

    /* renamed from: h */
    public void m16534h() {
        m16537e();
    }

    /* renamed from: i */
    public final void m16533i() {
        this.f5978h = State.LOADING;
        this.f5981k.setVisibility(0);
        this.f5976f.setVisibility(8);
        this.f5976f.setProgress(0.0f);
        m16530l();
    }

    /* renamed from: j */
    public final void m16532j() {
        this.f5978h = State.INIT;
        m16557a();
        this.f5981k.setVisibility(8);
    }

    /* renamed from: k */
    public void m16531k() {
        this.f5978h = State.LOADING;
        this.f5972b.setImageResource(R$drawable.fq_imgs_box_close);
        this.f5975e.setVisibility(4);
        this.f5976f.setVisibility(0);
        this.f5976f.setLoadingEndListener(new AnimDownloadProgressButton.AbstractC2975d() { // from class: e.t.a.h.f.a.h
            @Override // com.slzhibo.library.p018ui.view.widget.progress.AnimDownloadProgressButton.AbstractC2975d
            /* renamed from: a */
            public final void mo3519a() {
                GiftBoxView.this.m16535g();
            }
        });
        this.f5976f.setProgressText("loading...", 100.0f);
    }

    /* renamed from: l */
    public void m16530l() {
        if (this.f5974d.size() > 0) {
            GiftBoxEntity giftBoxEntity = this.f5974d.get(0);
            long j = giftBoxEntity.incrementTime;
            long j2 = giftBoxEntity.openTime;
            long j3 = giftBoxEntity.expirationTime;
            if (j < j2) {
                this.f5978h = State.WAITING;
                this.f5972b.setImageResource(R$drawable.fq_imgs_box_close);
                m16555a(j, j2, j3);
                return;
            }
            if (j >= j2) {
                long j4 = j - j2;
                if (j4 < j3) {
                    m16529m();
                    m16556a(j3 - j4);
                    return;
                }
            }
            if (j >= j2 + j3) {
                this.f5978h = State.EXPIRED;
                this.f5972b.setImageResource(R$drawable.fq_imgs_box_open);
                this.f5975e.setVisibility(0);
                this.f5975e.setText(AppUtils.isConsumptionPermissionUser() ? R$string.fq_receive_box : R$string.fq_receive_task_box);
                this.f5974d.remove(0);
                setBadgeCount();
                this.f5976f.setVisibility(8);
                this.f5976f.setProgress(0.0f);
                m16530l();
                return;
            }
            return;
        }
        m16532j();
    }

    /* renamed from: m */
    public final void m16529m() {
        this.f5978h = State.OPENING;
        this.f5972b.setImageResource(R$drawable.fq_imgs_box_open);
        this.f5975e.setVisibility(0);
        this.f5975e.setText(AppUtils.isConsumptionPermissionUser() ? R$string.fq_receive_box : R$string.fq_receive_task_box);
    }

    /* renamed from: n */
    public void m16528n() {
        this.f5977g = Observable.m480d(1L, TimeUnit.SECONDS).m489b(Schedulers.m549b()).m507a(Schedulers.m549b()).m494b(new Consumer() { // from class: e.t.a.h.f.a.d
            @Override // p481f.p482a.p483a0.Consumer
            public final void accept(Object obj) {
                GiftBoxView.this.m16547a((Long) obj);
            }
        });
    }

    public void setBadgeCount() {
        int size = this.f5974d.size();
        if (size == 1) {
            size = 0;
        }
        this.f5973c.m14227d(size);
    }

    public void setOnSendGiftBoxMsgListener(AbstractC2297d dVar) {
        this.f5982l = dVar;
    }

    public GiftBoxView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public void m16541c() {
        Disposable bVar = this.f5980j;
        if (bVar != null && !bVar.isDisposed()) {
            this.f5980j.dispose();
            this.f5980j = null;
        }
    }

    /* renamed from: d */
    public void m16539d() {
        AnimDownloadProgressButton animDownloadProgressButton = this.f5976f;
        if (animDownloadProgressButton != null) {
            animDownloadProgressButton.m13442a();
        }
    }

    public GiftBoxView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f5978h = State.INIT;
        m16552a(context);
    }

    /* renamed from: b */
    public void m16544b() {
        Disposable bVar = this.f5979i;
        if (bVar != null && !bVar.isDisposed()) {
            this.f5979i.dispose();
            this.f5979i = null;
        }
    }

    /* renamed from: a */
    public final void m16552a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_giftbox_layout, this);
        this.f5972b = (ImageView) findViewById(R$id.iv_box);
        this.f5981k = (RelativeLayout) findViewById(R$id.rl_box_root);
        this.f5975e = (TextView) findViewById(R$id.tv_show_tip);
        this.f5976f = (AnimDownloadProgressButton) findViewById(R$id.fq_loading_btn);
        this.f5981k.setVisibility(8);
        this.f5973c = new QBadgeView(context);
        this.f5973c.m14235a(this.f5981k).mo2723a(-1).mo2724a(1.0f, true).mo2719b(8388661).mo2718c(ContextCompat.getColor(getContext(), R$color.fq_colorRed)).mo2720b(8.0f, true).mo2722a(-1, 1.0f, true);
        this.f5976f.setVisibility(4);
        this.f5974d = new ArrayList();
        m16536f();
    }

    /* renamed from: a */
    public /* synthetic */ void m16546a(Object obj) {
        int i;
        AbstractC2297d dVar;
        if (AppUtils.isConsumptionPermissionUser(getContext()) && (i = C2296c.f5986a[this.f5978h.ordinal()]) != 1 && i != 2) {
            if (i == 3) {
                m16541c();
                GiftBoxEntity remove = this.f5974d.remove(0);
                DBUtils.m1571a(remove);
                AbstractC2297d dVar2 = this.f5982l;
                if (dVar2 != null) {
                    dVar2.mo16525a(remove);
                }
                if (this.f5974d.size() == 0) {
                    m16532j();
                    return;
                }
                setBadgeCount();
                m16531k();
            } else if ((i == 4 || i == 5) && (dVar = this.f5982l) != null) {
                dVar.mo16524b(this.f5974d.get(0));
            }
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m16547a(Long l) throws Exception {
        synchronized (GiftBoxView.class) {
            for (int size = this.f5974d.size() - 1; size >= 0; size--) {
                this.f5974d.get(size).incrementTime++;
            }
        }
    }

    /* renamed from: a */
    public void m16557a() {
        Disposable bVar = this.f5977g;
        if (bVar != null && !bVar.isDisposed()) {
            this.f5977g.dispose();
            this.f5977g = null;
        }
    }

    /* renamed from: a */
    public void m16545a(List<GiftBoxEntity> list, String str) {
        if (list == null || list.size() == 0) {
            DBUtils.m1538c(str);
            this.f5981k.setVisibility(8);
            return;
        }
        this.f5974d.clear();
        List<String> g = DBUtils.m1524g(str);
        ArrayList arrayList = new ArrayList();
        for (GiftBoxEntity giftBoxEntity : list) {
            if (!g.contains(giftBoxEntity.giftBoxUniqueCode)) {
                giftBoxEntity.liveId = str;
                giftBoxEntity.userId = UserInfoManager.getInstance().getUserId();
                arrayList.add(giftBoxEntity);
            }
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            GiftBoxEntity giftBoxEntity2 = (GiftBoxEntity) arrayList.get(size);
            if (giftBoxEntity2.openTime == 0 && giftBoxEntity2.expirationTime == 0) {
                arrayList.remove(size);
            }
        }
        if (arrayList.size() == 0) {
            this.f5981k.setVisibility(8);
            return;
        }
        this.f5974d.addAll(arrayList);
        m16528n();
        setBadgeCount();
        this.f5981k.setVisibility(0);
        m16531k();
    }

    /* renamed from: a */
    public void m16551a(GiftBoxEntity giftBoxEntity) {
        this.f5974d.add(giftBoxEntity);
        setBadgeCount();
        if (this.f5978h == State.INIT) {
            m16528n();
            m16533i();
        }
    }

    /* renamed from: a */
    public final void m16555a(final long j, final long j2, long j3) {
        this.f5975e.setVisibility(0);
        this.f5975e.setText(AppUtils.isConsumptionPermissionUser() ? C5991i.m1475e(j2 - j) : getContext().getString(R$string.fq_receive_task_box));
        Observable.m480d(1L, TimeUnit.SECONDS).m481d((j2 - j) + 1).m484c(new Function() { // from class: e.t.a.h.f.a.e
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                Long valueOf;
                valueOf = Long.valueOf(((j2 - j) - 1) - ((Long) obj).longValue());
                return valueOf;
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2294a(j3));
    }

    /* renamed from: a */
    public final void m16556a(final long j) {
        Observable.m480d(1L, TimeUnit.SECONDS).m481d(1 + j).m484c(new Function() { // from class: e.t.a.h.f.a.f
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                Long valueOf;
                valueOf = Long.valueOf(j - ((Long) obj).longValue());
                return valueOf;
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2295b());
    }
}
