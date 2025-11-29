package com.slzhibo.library.p018ui.view.custom;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.support.p001v4.widget.NestedScrollView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.p018ui.view.custom.LiveAdBannerBottomView;
import com.slzhibo.library.p018ui.view.custom.TaskBoxView;
import com.slzhibo.library.p018ui.view.widget.BannerWebView;
import com.slzhibo.library.p018ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.p018ui.view.widget.bgabanner.BGAViewPager;
import com.slzhibo.library.p018ui.view.widget.bgabanner.TopBannerUtils;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import io.agora.rtc.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import p067e.p099b.p100a.p102b.ConvertUtils;
import p067e.p099b.p100a.p102b.SPUtils;
import p067e.p304t.p305a.p316h.p325d.OnLiveFloatingWindowCallback;
import p067e.p304t.p305a.p316h.p328f.p351j.TaskBoxUtils;
import p067e.p304t.p305a.p432i.AnimUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView */
/* loaded from: classes2.dex */
public class LiveAdBannerBottomView extends LinearLayout {

    /* renamed from: A */
    public ObjectAnimator f6066A;

    /* renamed from: b */
    public Context f6067b;

    /* renamed from: c */
    public BGABanner f6068c;

    /* renamed from: d */
    public ImageView f6069d;

    /* renamed from: e */
    public ImageView f6070e;

    /* renamed from: f */
    public ImageView f6071f;

    /* renamed from: g */
    public ImageView f6072g;

    /* renamed from: h */
    public NestedScrollView f6073h;

    /* renamed from: i */
    public TaskBoxView f6074i;

    /* renamed from: j */
    public RelativeLayout f6075j;

    /* renamed from: k */
    public BGAViewPager f6076k;

    /* renamed from: l */
    public View f6077l;

    /* renamed from: m */
    public View f6078m;

    /* renamed from: n */
    public ImageView f6079n;

    /* renamed from: o */
    public ImageView f6080o;

    /* renamed from: p */
    public RelativeLayout f6081p;

    /* renamed from: q */
    public View f6082q;

    /* renamed from: r */
    public LinearLayout f6083r;

    /* renamed from: s */
    public YYLinkSmallWindow f6084s;

    /* renamed from: t */
    public HJProductWindowView f6085t;

    /* renamed from: u */
    public OnLiveFloatingWindowCallback f6086u;

    /* renamed from: v */
    public TopBannerUtils f6087v;

    /* renamed from: w */
    public List<QMInteractTaskEntity> f6088w = new ArrayList();

    /* renamed from: x */
    public YYLinkApplyEntity f6089x = null;

    /* renamed from: y */
    public HJProductEntity f6090y = null;

    /* renamed from: z */
    public int f6091z = 33;

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView$a */
    /* loaded from: classes2.dex */
    public class RunnableC2320a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ boolean f6092b;

        public RunnableC2320a(boolean z) {
            this.f6092b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup.LayoutParams layoutParams = LiveAdBannerBottomView.this.f6073h.getLayoutParams();
            if (this.f6092b) {
                layoutParams.height = ConvertUtils.m10356a(130.0f);
            } else {
                layoutParams.height = ConvertUtils.m10356a(115.0f);
            }
            LiveAdBannerBottomView.this.f6073h.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2321b implements View.OnClickListener {
        public View$OnClickListenerC2321b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LiveAdBannerBottomView.this.f6086u != null) {
                LiveAdBannerBottomView.this.f6086u.mo4258a(LiveAdBannerBottomView.this.f6089x);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView$c */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2322c implements View.OnClickListener {
        public View$OnClickListenerC2322c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LiveAdBannerBottomView.this.f6086u != null) {
                LiveAdBannerBottomView.this.f6086u.mo4257a(true, LiveAdBannerBottomView.this.f6090y);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView$d */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2323d implements View.OnClickListener {
        public View$OnClickListenerC2323d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LiveAdBannerBottomView.this.f6085t.setVisibility(8);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView$e */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2324e implements View.OnClickListener {
        public View$OnClickListenerC2324e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LiveAdBannerBottomView.this.f6077l.setVisibility(8);
            LiveAdBannerBottomView.this.m16392u();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView$f */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2325f implements View.OnClickListener {
        public View$OnClickListenerC2325f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LiveAdBannerBottomView.this.f6086u != null) {
                LiveAdBannerBottomView.this.f6086u.mo4257a(false, LiveAdBannerBottomView.this.f6090y);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView$g */
    /* loaded from: classes2.dex */
    public class C2326g implements NestedScrollView.OnScrollChangeListener {
        public C2326g() {
        }

        @Override // android.support.p001v4.widget.NestedScrollView.OnScrollChangeListener
        public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
            if (i2 == 0) {
                LiveAdBannerBottomView.this.f6079n.setImageResource(R$drawable.fq_icon_arrow_up_white);
                LiveAdBannerBottomView.this.f6091z = 33;
            } else if (i2 == nestedScrollView.getChildAt(0).getMeasuredHeight() - nestedScrollView.getMeasuredHeight()) {
                LiveAdBannerBottomView.this.f6079n.setImageResource(R$drawable.fq_icon_arrow_down_white);
                LiveAdBannerBottomView.this.f6091z = Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED;
            } else {
                LiveAdBannerBottomView.this.f6079n.setImageResource(R$drawable.fq_icon_arrow_up_white);
                LiveAdBannerBottomView.this.f6091z = 33;
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView$h */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2327h implements View.OnClickListener {
        public View$OnClickListenerC2327h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LiveAdBannerBottomView.this.f6091z == 33) {
                LiveAdBannerBottomView.this.f6073h.fullScroll(Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED);
            } else {
                LiveAdBannerBottomView.this.f6073h.fullScroll(33);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView$i */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2328i implements View.OnClickListener {
        public View$OnClickListenerC2328i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LiveAdBannerBottomView.this.f6082q.setVisibility(8);
            LiveAdBannerBottomView.this.m16392u();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView$j */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2329j implements View.OnClickListener {
        public View$OnClickListenerC2329j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LiveAdBannerBottomView.this.f6086u != null) {
                LiveAdBannerBottomView.this.f6086u.mo4259a();
            }
        }
    }

    public LiveAdBannerBottomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6067b = context;
        m16410g();
        m16412f();
    }

    private void setChargeProgress(int i) {
        this.f6087v.m14190a(i);
    }

    public QMInteractTaskEntity getCurTaskEntity() {
        return this.f6087v.m14184b();
    }

    public int getTaskListSize() {
        return this.f6088w.size();
    }

    /* renamed from: k */
    public void m16402k() {
        BGABanner bGABanner = this.f6068c;
        if (bGABanner != null) {
            bGABanner.m14207c();
        }
    }

    /* renamed from: l */
    public void m16401l() {
        this.f6087v.m14176h();
    }

    /* renamed from: m */
    public void m16400m() {
        m16422c();
        setTaskBoxVisibility(8);
        m16396q();
        m16398o();
        this.f6077l.setVisibility(8);
        this.f6085t.setVisibility(8);
        this.f6082q.setVisibility(8);
        ObjectAnimator objectAnimator = this.f6066A;
        if (objectAnimator != null) {
            AnimUtils.m1594a(objectAnimator, this.f6082q);
            this.f6066A = null;
        }
    }

    /* renamed from: n */
    public void m16399n() {
        this.f6087v.m14174j();
    }

    /* renamed from: o */
    public void m16398o() {
        m16429b();
    }

    /* renamed from: p */
    public void m16397p() {
        TaskBoxView taskBoxView = this.f6074i;
        if (taskBoxView != null) {
            taskBoxView.m16088d();
        }
    }

    /* renamed from: q */
    public void m16396q() {
        TaskBoxView taskBoxView = this.f6074i;
        if (taskBoxView != null) {
            taskBoxView.m16087e();
        }
        TaskBoxUtils.m2842e().m2849a();
    }

    /* renamed from: r */
    public void m16395r() {
        this.f6087v.m14171m();
    }

    /* renamed from: s */
    public void m16394s() {
        this.f6084s.m15969b();
    }

    public void setOnAdBannerClickListener(OnLiveFloatingWindowCallback gVar) {
        this.f6086u = gVar;
    }

    public void setOnInteractWindowClickListener(TopBannerUtils.AbstractC2878d dVar) {
        this.f6087v.m14187a(dVar);
    }

    public void setOnRefreshTaskListener(TaskBoxView.AbstractC2385b bVar) {
        TaskBoxView taskBoxView = this.f6074i;
        if (taskBoxView != null) {
            taskBoxView.setOnRefreshTaskListener(bVar);
        }
    }

    public void setTaskBoxVisibility(int i) {
        TaskBoxView taskBoxView = this.f6074i;
        if (taskBoxView != null) {
            taskBoxView.setVisibility(i);
            m16392u();
        }
    }

    /* renamed from: t */
    public void m16393t() {
        this.f6084s.m15968c();
    }

    /* renamed from: u */
    public final void m16392u() {
        ArrayList<Boolean> arrayList = new ArrayList();
        arrayList.add(Boolean.valueOf(m16453a(this.f6077l)));
        arrayList.add(Boolean.valueOf(m16453a(this.f6075j)));
        arrayList.add(Boolean.valueOf(m16453a(this.f6074i)));
        arrayList.add(Boolean.valueOf(m16453a(this.f6082q)));
        int i = 0;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        for (Boolean bool : arrayList) {
            if (bool.booleanValue()) {
                atomicInteger.incrementAndGet();
            }
        }
        boolean z = atomicInteger.get() >= 3;
        View view = this.f6078m;
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        this.f6073h.post(new RunnableC2320a(z));
    }

    /* renamed from: b */
    public /* synthetic */ void m16428b(View view) {
        this.f6083r.setVisibility(8);
    }

    /* renamed from: c */
    public /* synthetic */ void m16421c(View view) {
        SPUtils.m10252a().m10238b(ConstantUtils.IS_CLOSE_QM_WINDOW, true);
        m16429b();
    }

    /* renamed from: d */
    public final void m16415d(boolean z) {
        int i = 0;
        this.f6075j.setVisibility(0);
        ImageView imageView = this.f6069d;
        if (z) {
            i = 4;
        }
        imageView.setVisibility(i);
        m16392u();
    }

    /* renamed from: e */
    public void m16414e() {
        this.f6087v.m14180d();
    }

    /* renamed from: f */
    public final void m16412f() {
        this.f6070e.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.a.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveAdBannerBottomView.this.m16428b(view);
            }
        });
        this.f6069d.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.a.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveAdBannerBottomView.this.m16421c(view);
            }
        });
        this.f6084s.setOnClickListener(new View$OnClickListenerC2321b());
        this.f6085t.setOnClickListener(new View$OnClickListenerC2322c());
        this.f6085t.setProductWindowCloseListener(new View$OnClickListenerC2323d());
        this.f6071f.setOnClickListener(new View$OnClickListenerC2324e());
        this.f6077l.setOnClickListener(new View$OnClickListenerC2325f());
        this.f6073h.setOnScrollChangeListener(new C2326g());
        this.f6078m.setOnClickListener(new View$OnClickListenerC2327h());
        this.f6072g.setOnClickListener(new View$OnClickListenerC2328i());
        this.f6082q.setOnClickListener(new View$OnClickListenerC2329j());
    }

    /* renamed from: g */
    public final void m16410g() {
        setOrientation(1);
        LinearLayout.inflate(this.f6067b, R$layout.fq_layout_live_banner_bottom_view, this);
        this.f6068c = (BGABanner) findViewById(R$id.banner_bottom);
        this.f6070e = (ImageView) findViewById(R$id.iv_banner_close);
        this.f6071f = (ImageView) findViewById(R$id.iv_product_close);
        this.f6083r = (LinearLayout) findViewById(R$id.rl_banner_bottom_bg);
        this.f6074i = (TaskBoxView) findViewById(R$id.task_view);
        this.f6075j = (RelativeLayout) findViewById(R$id.rl_banner_top_bg);
        this.f6069d = (ImageView) findViewById(R$id.iv_banner_top_close);
        this.f6076k = (BGAViewPager) findViewById(R$id.vp_top);
        this.f6084s = (YYLinkSmallWindow) findViewById(R$id.yy_link_small_window);
        this.f6085t = (HJProductWindowView) findViewById(R$id.hj_product_window);
        this.f6077l = findViewById(R$id.rl_product_bg);
        this.f6073h = (NestedScrollView) findViewById(R$id.sv_scroll_view);
        this.f6078m = findViewById(R$id.rl_arrow_bg);
        this.f6079n = (ImageView) findViewById(R$id.iv_sv_arrow);
        this.f6080o = (ImageView) findViewById(R$id.iv_banner_arrow);
        this.f6081p = (RelativeLayout) findViewById(R$id.rl_bottom_window_bg);
        this.f6072g = (ImageView) findViewById(R$id.iv_bluetooth_close);
        this.f6082q = findViewById(R$id.rl_bluetooth_bg);
        this.f6087v = new TopBannerUtils(this.f6076k, this.f6067b);
        m16454a(1);
    }

    /* renamed from: h */
    public boolean m16408h() {
        List<QMInteractTaskEntity> list = this.f6088w;
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (QMInteractTaskEntity qMInteractTaskEntity : this.f6088w) {
            if (TextUtils.equals(qMInteractTaskEntity.putUserId, UserInfoManager.getInstance().getUserId())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public void m16406i() {
        this.f6087v.m14177g();
        if (this.f6087v.m14178f()) {
            m16429b();
        }
    }

    /* renamed from: j */
    public final void m16404j() {
        this.f6087v.m14173k();
        if (this.f6087v.m14178f()) {
            m16429b();
        }
    }

    /* renamed from: a */
    public void m16448a(YYLinkApplyEntity yYLinkApplyEntity, String str) {
        this.f6089x = yYLinkApplyEntity;
        m16439a(yYLinkApplyEntity.userAvatar, yYLinkApplyEntity.userName, yYLinkApplyEntity.isMuteStatus(), str);
    }

    /* renamed from: b */
    public void m16423b(boolean z) {
        this.f6084s.m15970a(z);
        if (z) {
            m16393t();
        }
    }

    /* renamed from: c */
    public void m16422c() {
        this.f6089x = null;
        m16393t();
        this.f6084s.setVisibility(8);
        this.f6083r.setVisibility(0);
    }

    /* renamed from: a */
    public void m16439a(String str, String str2, boolean z, String str3) {
        m16454a(2);
        this.f6084s.m15971a(str, str2, str3);
        m16423b(z);
    }

    /* renamed from: b */
    public void m16425b(String str) {
        YYLinkApplyEntity yYLinkApplyEntity = this.f6089x;
        if (yYLinkApplyEntity != null) {
            yYLinkApplyEntity.isQuiet = str;
            m16423b(TextUtils.equals(str, "1"));
        }
    }

    /* renamed from: d */
    public boolean m16417d() {
        return this.f6087v.m14182c();
    }

    /* renamed from: a */
    public void m16433a(boolean z, String str, long j) {
        if (!SPUtils.m10252a().m10251a(ConstantUtils.IS_CLOSE_QM_WINDOW)) {
            m16415d(z);
            this.f6087v.m14185a(z, str, j);
        }
    }

    /* renamed from: b */
    public final void m16429b() {
        this.f6075j.setVisibility(8);
        this.f6069d.setVisibility(8);
        this.f6087v.m14175i();
        this.f6088w.clear();
        m16392u();
    }

    /* renamed from: c */
    public final QMInteractTaskEntity m16420c(SocketMessageEvent.ResultData resultData) {
        QMInteractTaskEntity qMInteractTaskEntity = new QMInteractTaskEntity();
        String str = resultData.taskId;
        qMInteractTaskEntity.f4645id = str;
        qMInteractTaskEntity.taskId = str;
        qMInteractTaskEntity.taskType = resultData.taskType;
        qMInteractTaskEntity.taskName = resultData.taskName;
        qMInteractTaskEntity.putName = resultData.putName;
        qMInteractTaskEntity.giftMarkId = resultData.giftMarkId;
        qMInteractTaskEntity.giftNum = resultData.giftNum;
        qMInteractTaskEntity.chargeGiftNum = resultData.chargeGiftNum;
        qMInteractTaskEntity.giftUrl = resultData.giftUrl;
        qMInteractTaskEntity.putUserId = resultData.putUserId;
        qMInteractTaskEntity.createTime = resultData.createTime;
        return qMInteractTaskEntity;
    }

    /* renamed from: a */
    public void m16440a(final String str, final String str2, List<BannerEntity> list) {
        if (this.f6068c != null) {
            List<BannerEntity> imgBannerItem = AppUtils.getImgBannerItem(list);
            if (imgBannerItem == null || imgBannerItem.isEmpty()) {
                this.f6083r.setVisibility(8);
                return;
            }
            int i = 4;
            boolean z = false;
            this.f6080o.setVisibility(imgBannerItem.size() > 1 ? 0 : 4);
            ImageView imageView = this.f6070e;
            if (m16424b(list)) {
                i = 0;
            }
            imageView.setVisibility(i);
            this.f6068c.setAdapter(new BGABanner.AbstractC2868b() { // from class: e.t.a.h.f.a.j
                @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.BGABanner.AbstractC2868b
                /* renamed from: a */
                public final void mo3191a(BGABanner bGABanner, View view, Object obj, int i2) {
                    LiveAdBannerBottomView.this.m16442a(str, str2, bGABanner, view, (BannerEntity) obj, i2);
                }
            });
            BGABanner bGABanner = this.f6068c;
            if (imgBannerItem.size() > 1) {
                z = true;
            }
            bGABanner.setAutoPlayAble(z);
            this.f6068c.setDataWithWebView(m16438a(imgBannerItem), imgBannerItem);
            this.f6068c.setDelegate(new BGABanner.AbstractC2870d() { // from class: e.t.a.h.f.a.k
                @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.BGABanner.AbstractC2870d
                /* renamed from: a */
                public final void mo3192a(BGABanner bGABanner2, View view, Object obj, int i2) {
                    LiveAdBannerBottomView.this.m16445a(bGABanner2, view, (BannerEntity) obj, i2);
                }
            });
        }
    }

    /* renamed from: b */
    public final boolean m16424b(List<BannerEntity> list) {
        boolean z = true;
        for (BannerEntity bannerEntity : list) {
            if (bannerEntity.isAllowClose()) {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: b */
    public void m16427b(SocketMessageEvent.ResultData resultData) {
        List<QMInteractTaskEntity> list = resultData.intimateTaskChargeList;
        synchronized (LiveAdBannerBottomView.class) {
            for (QMInteractTaskEntity qMInteractTaskEntity : this.f6088w) {
                for (QMInteractTaskEntity qMInteractTaskEntity2 : list) {
                    if (TextUtils.equals(qMInteractTaskEntity.taskId, qMInteractTaskEntity2.taskId)) {
                        qMInteractTaskEntity.giftMarkId = qMInteractTaskEntity2.giftMarkId;
                        qMInteractTaskEntity.giftNum = qMInteractTaskEntity2.giftNum;
                        qMInteractTaskEntity.chargeGiftNum = qMInteractTaskEntity2.chargeGiftNum;
                    }
                }
            }
        }
        QMInteractTaskEntity curTaskEntity = getCurTaskEntity();
        if (curTaskEntity != null) {
            for (QMInteractTaskEntity qMInteractTaskEntity3 : list) {
                if (TextUtils.equals(qMInteractTaskEntity3.taskId, curTaskEntity.taskId)) {
                    setChargeProgress(NumberUtils.string2int(qMInteractTaskEntity3.chargeGiftNum));
                }
            }
        }
    }

    /* renamed from: c */
    public void m16418c(boolean z) {
        if (z) {
            this.f6066A = AnimUtils.m1592a(this.f6082q, 10.0f, 1200L);
            this.f6082q.setVisibility(0);
            ObjectAnimator objectAnimator = this.f6066A;
            if (objectAnimator != null) {
                objectAnimator.start();
            }
        } else {
            AnimUtils.m1594a(this.f6066A, this.f6082q);
            this.f6082q.setVisibility(8);
        }
        m16392u();
    }

    /* renamed from: a */
    public /* synthetic */ void m16442a(String str, String str2, BGABanner bGABanner, View view, BannerEntity bannerEntity, int i) {
        if (view instanceof ImageView) {
            m16443a(bannerEntity.img, (ImageView) view);
        }
        if (view instanceof BannerWebView) {
            BannerWebView bannerWebView = (BannerWebView) view;
            if (!bannerWebView.m14378b()) {
                bannerWebView.m14379a(m16441a(bannerEntity.img, str, str2));
            }
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m16445a(BGABanner bGABanner, View view, BannerEntity bannerEntity, int i) {
        m16452a(bannerEntity);
    }

    /* renamed from: a */
    public final List<View> m16438a(List<BannerEntity> list) {
        ArrayList arrayList = new ArrayList();
        for (BannerEntity bannerEntity : list) {
            if (bannerEntity.isWebH5View()) {
                arrayList.add(new BannerWebView(getContext()));
            } else {
                ImageView imageView = new ImageView(getContext());
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                arrayList.add(imageView);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m16452a(BannerEntity bannerEntity) {
        AppUtils.onAdvChannelHitsListener(this.f6067b, bannerEntity.f4626id, "2");
        OnLiveFloatingWindowCallback gVar = this.f6086u;
        if (gVar != null) {
            gVar.mo4286a(bannerEntity);
        }
    }

    /* renamed from: a */
    public final void m16443a(String str, ImageView imageView) {
        GlideUtils.loadAdBannerImageForRoundView(this.f6067b, imageView, str, R$drawable.fq_shape_default_banner_cover_bg);
    }

    /* renamed from: a */
    public final String m16441a(String str, String str2, String str3) {
        return str + "?appId=" + str2 + "&openId=" + str3;
    }

    /* renamed from: a */
    public void m16437a(boolean z) {
        TaskBoxView taskBoxView = this.f6074i;
        if (taskBoxView != null) {
            taskBoxView.m16093a(z);
        }
    }

    /* renamed from: a */
    public void m16455a() {
        TaskBoxView taskBoxView = this.f6074i;
        if (taskBoxView != null) {
            taskBoxView.m16101a();
        }
    }

    /* renamed from: a */
    public void m16432a(boolean z, List<QMInteractTaskEntity> list) {
        this.f6088w.clear();
        this.f6088w.addAll(list);
        m16430a(z, true, this.f6088w.get(0));
        if (this.f6088w.size() > 1) {
            for (QMInteractTaskEntity qMInteractTaskEntity : this.f6088w) {
                if (!TextUtils.equals(qMInteractTaskEntity.putUserId, UserInfoManager.getInstance().getUserId())) {
                    m16395r();
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public void m16434a(boolean z, SocketMessageEvent.ResultData resultData) {
        QMInteractTaskEntity c = m16420c(resultData);
        if (resultData.isDisPlayWindow()) {
            if (m16450a(c)) {
                this.f6088w.add(c);
            }
            if (!m16417d()) {
                m16430a(z, true, this.f6088w.get(0));
                return;
            }
            return;
        }
        m16444a(c.taskId);
        m16430a(z, false, c);
    }

    /* renamed from: a */
    public void m16430a(boolean z, boolean z2, QMInteractTaskEntity qMInteractTaskEntity) {
        if (!z2) {
            QMInteractTaskEntity curTaskEntity = getCurTaskEntity();
            if (curTaskEntity != null && TextUtils.equals(qMInteractTaskEntity.taskId, curTaskEntity.taskId)) {
                if (this.f6088w.isEmpty()) {
                    m16404j();
                } else {
                    m16435a(z, this.f6088w.get(0));
                }
            }
        } else {
            m16435a(z, qMInteractTaskEntity);
        }
    }

    /* renamed from: a */
    public void m16449a(SocketMessageEvent.ResultData resultData) {
        synchronized (LiveAdBannerBottomView.class) {
            for (QMInteractTaskEntity qMInteractTaskEntity : this.f6088w) {
                if (TextUtils.equals(resultData.taskId, qMInteractTaskEntity.taskId)) {
                    qMInteractTaskEntity.chargeGiftNum = qMInteractTaskEntity.giftNum;
                }
            }
        }
        QMInteractTaskEntity curTaskEntity = getCurTaskEntity();
        if (curTaskEntity != null && TextUtils.equals(resultData.taskId, curTaskEntity.taskId)) {
            setChargeProgress(NumberUtils.string2int(curTaskEntity.giftNum));
        }
    }

    /* renamed from: a */
    public final void m16444a(String str) {
        synchronized (LiveAdBannerBottomView.class) {
            Iterator<QMInteractTaskEntity> it = this.f6088w.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                QMInteractTaskEntity next = it.next();
                if (TextUtils.equals(str, next.taskId)) {
                    this.f6088w.remove(next);
                    break;
                }
            }
        }
    }

    /* renamed from: a */
    public final void m16435a(boolean z, QMInteractTaskEntity qMInteractTaskEntity) {
        if (!SPUtils.m10252a().m10251a(ConstantUtils.IS_CLOSE_QM_WINDOW)) {
            m16415d(z);
            this.f6087v.m14188a(qMInteractTaskEntity);
        }
    }

    /* renamed from: a */
    public final boolean m16450a(QMInteractTaskEntity qMInteractTaskEntity) {
        for (QMInteractTaskEntity qMInteractTaskEntity2 : this.f6088w) {
            if (TextUtils.equals(qMInteractTaskEntity.taskId, qMInteractTaskEntity2.taskId)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public final boolean m16453a(View view) {
        return view.getVisibility() == 0;
    }

    /* renamed from: a */
    public final void m16454a(int i) {
        if (i == 1) {
            this.f6083r.setVisibility(0);
            this.f6084s.setVisibility(8);
        } else if (i == 2) {
            this.f6083r.setVisibility(8);
            this.f6084s.setVisibility(0);
            this.f6081p.bringChildToFront(this.f6084s);
        } else if (i == 3) {
            this.f6085t.setVisibility(0);
            this.f6081p.bringChildToFront(this.f6085t);
        }
    }

    /* renamed from: a */
    public void m16436a(boolean z, HJProductEntity hJProductEntity) {
        if (hJProductEntity != null) {
            m16431a(z, !TextUtils.isEmpty(hJProductEntity.shelfId));
            m16451a(hJProductEntity);
        }
    }

    /* renamed from: a */
    public void m16431a(boolean z, boolean z2) {
        int i = 8;
        if (z2) {
            ImageView imageView = this.f6071f;
            if (!z) {
                i = 0;
            }
            imageView.setVisibility(i);
            this.f6077l.setVisibility(0);
        } else {
            this.f6071f.setVisibility(8);
            this.f6077l.setVisibility(8);
        }
        m16392u();
    }

    /* renamed from: a */
    public void m16451a(HJProductEntity hJProductEntity) {
        if (hJProductEntity == null) {
            this.f6085t.setVisibility(8);
            return;
        }
        this.f6090y = hJProductEntity;
        if (hJProductEntity.isHotFlag()) {
            m16454a(3);
            this.f6085t.m16515a(hJProductEntity);
        }
    }
}
