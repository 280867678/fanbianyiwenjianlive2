package com.slzhibo.library.p018ui.view.dialog;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.annotation.DrawableRes;
import android.support.annotation.LayoutRes;
import android.support.annotation.StringRes;
import android.support.p001v4.content.ContextCompat;
import android.support.p001v4.view.ViewPager;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.BackpackItemEntity;
import com.slzhibo.library.model.BaseGiftBackpackEntity;
import com.slzhibo.library.model.GiftBatchItemEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.p018ui.view.dialog.GiftBackpackDialog;
import com.slzhibo.library.p018ui.view.dialog.GiftNumPopDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.p018ui.view.widget.progress.AnimDownCountProgressButton;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import java.util.ArrayList;
import java.util.List;
import p067e.p099b.p100a.p102b.ConvertUtils;
import p067e.p304t.p305a.p312f.GiftDownLoadManager;
import p067e.p304t.p305a.p316h.p328f.p337d.p338g.BackpackPanelControl;
import p067e.p304t.p305a.p316h.p328f.p337d.p338g.GiftPanelControl;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGADrawable;
import p067e.p304t.p305a.p316h.p328f.p352k.p386r.p387a.RxAbstractPathAnimator;
import p067e.p304t.p305a.p316h.p328f.p352k.p386r.p387a.RxPathAnimator;
import p067e.p304t.p305a.p432i.LogManager;
import p067e.p304t.p305a.p432i.RxViewUtils;
import p067e.p304t.p305a.p432i.SystemUtils;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.GiftBackpackDialog */
/* loaded from: classes2.dex */
public class GiftBackpackDialog extends BaseBottomDialogFragment {

    /* renamed from: A */
    public View f6682A;

    /* renamed from: D */
    public GiftDownloadItemEntity f6685D;

    /* renamed from: E */
    public BackpackItemEntity f6686E;

    /* renamed from: F */
    public List<GiftDownloadItemEntity> f6687F;

    /* renamed from: G */
    public GiftPanelControl f6688G;

    /* renamed from: H */
    public BackpackPanelControl f6689H;

    /* renamed from: I */
    public AbstractC2451h f6690I;

    /* renamed from: J */
    public RelativeLayout f6691J;

    /* renamed from: K */
    public int[] f6692K;

    /* renamed from: L */
    public int[] f6693L;

    /* renamed from: M */
    public SVGAImageView f6694M;

    /* renamed from: N */
    public SVGAParser f6695N;

    /* renamed from: O */
    public View f6696O;

    /* renamed from: P */
    public View f6697P;

    /* renamed from: S */
    public volatile boolean f6700S;
    @LayoutRes

    /* renamed from: f */
    public int f6701f;

    /* renamed from: g */
    public AnimDownCountProgressButton f6702g;

    /* renamed from: h */
    public TextView f6703h;

    /* renamed from: i */
    public TextView f6704i;

    /* renamed from: j */
    public TextView f6705j;

    /* renamed from: k */
    public TextView f6706k;

    /* renamed from: l */
    public TextView f6707l;

    /* renamed from: m */
    public TextView f6708m;

    /* renamed from: n */
    public LinearLayout f6709n;

    /* renamed from: o */
    public LinearLayout f6710o;

    /* renamed from: p */
    public ViewPager f6711p;

    /* renamed from: q */
    public ViewPager f6712q;

    /* renamed from: r */
    public LinearLayout f6713r;

    /* renamed from: s */
    public LinearLayout f6714s;

    /* renamed from: t */
    public TextView f6715t;

    /* renamed from: u */
    public RelativeLayout f6716u;

    /* renamed from: v */
    public GiftNumPopDialog f6717v;

    /* renamed from: w */
    public TextView f6718w;

    /* renamed from: x */
    public TextView f6719x;

    /* renamed from: y */
    public View f6720y;

    /* renamed from: z */
    public ViewStub f6721z;

    /* renamed from: B */
    public int f6683B = 1;

    /* renamed from: C */
    public boolean f6684C = true;

    /* renamed from: Q */
    public double f6698Q = 0.0d;

    /* renamed from: R */
    public double f6699R = 0.0d;

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftBackpackDialog$a */
    /* loaded from: classes2.dex */
    public class C2444a extends BasePopupWindow.AbstractC2952f {
        public C2444a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            GiftBackpackDialog.this.m15805a(R$drawable.fq_icon_arrow_up);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftBackpackDialog$c */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2446c implements View.OnClickListener {
        public View$OnClickListenerC2446c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GiftBackpackDialog.this.dismiss();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftBackpackDialog$e */
    /* loaded from: classes2.dex */
    public class C2448e implements Observer<HttpResultPageModel<BackpackItemEntity>> {
        public C2448e() {
        }

        /* renamed from: a */
        public void onNext(HttpResultPageModel<BackpackItemEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                GiftBackpackDialog.this.f6689H.m3224b(httpResultPageModel.dataList);
            }
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            int i = 8;
            if (GiftBackpackDialog.this.f6684C) {
                GiftBackpackDialog.this.f6708m.setVisibility(8);
                GiftBackpackDialog.this.f6707l.setVisibility(8);
                GiftBackpackDialog.this.f6712q.setVisibility(8);
                return;
            }
            GiftBackpackDialog.this.f6708m.setVisibility(8);
            GiftBackpackDialog.this.f6707l.setVisibility(!GiftBackpackDialog.this.f6689H.m3223c() ? 0 : 8);
            ViewPager viewPager = GiftBackpackDialog.this.f6712q;
            if (GiftBackpackDialog.this.f6689H.m3223c()) {
                i = 0;
            }
            viewPager.setVisibility(i);
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            GiftBackpackDialog.this.f6708m.setVisibility(8);
            GiftBackpackDialog.this.f6707l.setVisibility(0);
            GiftBackpackDialog.this.f6712q.setVisibility(8);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            GiftBackpackDialog.this.f6708m.setVisibility(0);
            GiftBackpackDialog.this.f6707l.setVisibility(8);
            GiftBackpackDialog.this.f6712q.setVisibility(8);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftBackpackDialog$f */
    /* loaded from: classes2.dex */
    public class C2449f extends ServerResultFunction<HttpResultPageModel<BackpackItemEntity>> {
        public C2449f(GiftBackpackDialog giftBackpackDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftBackpackDialog$g */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2450g implements View.OnClickListener {
        public View$OnClickListenerC2450g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SysConfigInfoManager.getInstance().setEnableShakeGiftGuide(true);
            GiftBackpackDialog.this.f6682A.setVisibility(8);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftBackpackDialog$h */
    /* loaded from: classes2.dex */
    public interface AbstractC2451h {
        /* renamed from: a */
        void mo15757a();

        /* renamed from: a */
        void mo15756a(View view);

        /* renamed from: a */
        void mo15755a(GiftDownloadItemEntity giftDownloadItemEntity);

        /* renamed from: a */
        void mo15754a(boolean z, boolean z2, BaseGiftBackpackEntity baseGiftBackpackEntity);

        /* renamed from: b */
        void mo15753b();

        /* renamed from: b */
        void mo15752b(View view);

        /* renamed from: c */
        void mo15751c();

        /* renamed from: d */
        void mo15750d();
    }

    /* renamed from: A */
    public void m15809A() {
        List<GiftDownloadItemEntity> list = this.f6687F;
        if (list != null) {
            list.clear();
            this.f6687F = null;
        }
        SVGAImageView sVGAImageView = this.f6694M;
        if (sVGAImageView != null) {
            sVGAImageView.clearAnimation();
            this.f6694M = null;
        }
        if (this.f6695N != null) {
            this.f6695N = null;
        }
        GiftPanelControl dVar = this.f6688G;
        if (dVar != null) {
            dVar.m3200c();
        }
        BackpackPanelControl cVar = this.f6689H;
        if (cVar != null) {
            cVar.m3220e();
        }
        m15801a((AbstractC2451h) null);
    }

    /* renamed from: D */
    public final void m15808D() {
        if (this.f6685D != null) {
            this.f6720y.setVisibility(0);
            this.f6718w.setVisibility(8);
            this.f6719x.setText(this.f6685D.caption);
            if (!TextUtils.isEmpty(this.f6685D.caption)) {
                this.f6719x.setSelected(true);
            }
            if (this.f6685D.isLastWeekStarGift()) {
                TextView textView = this.f6719x;
                int i = R$string.fq_last_week_star_tip;
                GiftDownloadItemEntity giftDownloadItemEntity = this.f6685D;
                textView.setText(Html.fromHtml(getString(i, giftDownloadItemEntity.anchorName, giftDownloadItemEntity.userName)));
                this.f6719x.setSelected(true);
            }
            if (this.f6685D.isCurWeekStarGift() && AppUtils.isEnableWeekStar()) {
                this.f6718w.setVisibility(0);
                this.f6718w.setText(R$string.fq_goto_week_star_list);
                this.f6718w.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_colorRed));
                Drawable drawable = ContextCompat.getDrawable(this.mContext, R$drawable.fq_icon_arrow_r);
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                this.f6718w.setCompoundDrawables(null, null, drawable, null);
            }
            if (this.f6685D.isShakeGiftFlag() && this.f6700S) {
                this.f6718w.setVisibility(0);
                this.f6718w.setText(R$string.fq_ly_play_desc);
                this.f6718w.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_colorWhite));
                Drawable drawable2 = ContextCompat.getDrawable(this.mContext, R$drawable.fq_ic_arrow_right);
                drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
                this.f6718w.setCompoundDrawables(null, null, drawable2, null);
                if (TextUtils.isEmpty(this.f6685D.caption)) {
                    this.f6685D.caption = getString(R$string.fq_ly_send_gift_device_tips);
                }
                this.f6719x.setText(Html.fromHtml(getString(R$string.fq_ly_shake_gift_tips, this.f6685D.caption)));
                this.f6719x.setSelected(true);
            }
        }
    }

    /* renamed from: E */
    public void m15807E() {
        m15780d(false);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        this.f6701f = R$layout.fq_dialog_gift_backpack;
        return this.f6701f;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.rl_gift_anim_bg).setOnClickListener(new View$OnClickListenerC2446c());
        this.f6688G.m3211a(new C2447d());
        this.f6689H.m3232a(new BackpackPanelControl.AbstractC5764b() { // from class: e.t.a.h.f.b.s
            @Override // p067e.p304t.p305a.p316h.p328f.p337d.p338g.BackpackPanelControl.AbstractC5764b
            /* renamed from: a */
            public final void mo3218a(int[] iArr, BackpackItemEntity backpackItemEntity) {
                GiftBackpackDialog.this.m15793a(iArr, backpackItemEntity);
            }
        });
        this.f6702g.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GiftBackpackDialog.this.m15804a(view2);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f6703h, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.b.t
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                GiftBackpackDialog.this.m15796a(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f6704i, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.b.p
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                GiftBackpackDialog.this.m15788b(obj);
            }
        });
        this.f6709n.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GiftBackpackDialog.this.m15790b(view2);
            }
        });
        this.f6710o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GiftBackpackDialog.this.m15785c(view2);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f6715t, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.b.x
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                GiftBackpackDialog.this.m15783c(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f6718w, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.b.u
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                GiftBackpackDialog.this.m15781d(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f6694M, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.b.y
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                GiftBackpackDialog.this.m15778e(obj);
            }
        });
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f6691J = (RelativeLayout) view.findViewById(R$id.rl_dialog_root);
        this.f6709n = (LinearLayout) view.findViewById(R$id.ll_gift_view);
        this.f6716u = (RelativeLayout) view.findViewById(R$id.rl_tip_root);
        this.f6710o = (LinearLayout) view.findViewById(R$id.ll_backpack_view);
        this.f6705j = (TextView) view.findViewById(R$id.tv_gift);
        this.f6694M = (SVGAImageView) view.findViewById(R$id.open_svga);
        this.f6706k = (TextView) view.findViewById(R$id.tv_backpack);
        this.f6703h = (TextView) view.findViewById(R$id.tv_price);
        this.f6704i = (TextView) view.findViewById(R$id.tv_score);
        this.f6707l = (TextView) view.findViewById(R$id.tv_empty_view);
        this.f6708m = (TextView) view.findViewById(R$id.tv_loading_view);
        this.f6702g = (AnimDownCountProgressButton) view.findViewById(R$id.tv_gift_send);
        this.f6715t = (TextView) view.findViewById(R$id.tv_gift_num_choose);
        this.f6711p = (ViewPager) view.findViewById(R$id.view_pager_gift);
        this.f6712q = (ViewPager) view.findViewById(R$id.view_pager_backpack);
        this.f6713r = (LinearLayout) view.findViewById(R$id.dots_gift);
        this.f6714s = (LinearLayout) view.findViewById(R$id.dots_backpack);
        this.f6688G = new GiftPanelControl(this.mContext, this.f6711p, this.f6713r, this.f6687F, this.f6700S);
        this.f6689H = new BackpackPanelControl(this.mContext, this.f6712q, this.f6714s);
        this.f6718w = (TextView) view.findViewById(R$id.tv_goto_week_star);
        this.f6719x = (TextView) view.findViewById(R$id.tv_gift_tip);
        this.f6720y = view.findViewById(R$id.ll_root_tip);
        this.f6696O = view.findViewById(R$id.gift_line);
        this.f6697P = view.findViewById(R$id.backpack_line);
        this.f6721z = (ViewStub) view.findViewById(R$id.gift_guide_view);
        int i = 0;
        this.f6702g.setEnabled(false);
        this.f6696O.setVisibility(0);
        this.f6697P.setVisibility(4);
        this.f6717v = new GiftNumPopDialog(this);
        this.f6717v.m15727a(new GiftNumPopDialog.AbstractC2457a() { // from class: e.t.a.h.f.b.r
            @Override // com.slzhibo.library.p018ui.view.dialog.GiftNumPopDialog.AbstractC2457a
            /* renamed from: a */
            public final void mo3437a(GiftBatchItemEntity giftBatchItemEntity) {
                GiftBackpackDialog.this.m15802a(giftBatchItemEntity);
            }
        }).m13568b(new C2444a()).m13560d(0).m13528q(48).m13535m(-20);
        TextView textView = this.f6704i;
        if (!AppUtils.isEnableScore()) {
            i = 4;
        }
        textView.setVisibility(i);
        m15803a(this.f6703h, R$drawable.fq_ic_placeholder_gold);
        m15803a(this.f6704i, R$drawable.fq_ic_score_star);
        this.f6695N = new SVGAParser(this.mContext);
        m15780d(true);
        m15760w();
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment, com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f6701f = bundle.getInt("bottom_layout_res");
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (!(!AppUtils.isEnableNobility() || this.f6695N == null || this.f6694M == null)) {
            LogManager.m1149a("openSvga>>startAnimation");
            this.f6694M.m13368e();
        }
        TextView textView = this.f6703h;
        if (textView != null) {
            textView.setText(AppUtils.formatDisplayPrice(this.f6698Q, true));
        }
        TextView textView2 = this.f6704i;
        if (textView2 != null) {
            textView2.setText(m15806a(this.f6699R));
        }
        m15759x();
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("bottom_layout_res", this.f6701f);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onStop() {
        super.onStop();
        SVGAImageView sVGAImageView = this.f6694M;
        if (sVGAImageView != null && sVGAImageView.m13371c()) {
            this.f6694M.m13367f();
        }
    }

    /* renamed from: r */
    public int m15763r() {
        return this.f6683B;
    }

    /* renamed from: t */
    public final boolean m15762t() {
        if (this.f6684C) {
            if (this.f6685D != null) {
                return true;
            }
        } else if (this.f6686E != null) {
            return true;
        }
        return false;
    }

    /* renamed from: v */
    public final void m15761v() {
        GiftDownloadItemEntity giftDownloadItemEntity = this.f6685D;
        if (giftDownloadItemEntity == null || !giftDownloadItemEntity.isBatchGiftFlag()) {
            this.f6715t.setVisibility(4);
            this.f6702g.setFullCorner(true);
            return;
        }
        this.f6715t.setVisibility(0);
        this.f6702g.setFullCorner(false);
    }

    /* renamed from: w */
    public final void m15760w() {
        if (this.f6694M != null) {
            if (!AppUtils.isEnableNobility()) {
                this.f6694M.setVisibility(4);
                return;
            }
            this.f6694M.setVisibility(0);
            if (this.f6695N == null) {
                this.f6695N = new SVGAParser(this.mContext);
            }
            this.f6695N.m13346b(ConstantUtils.GIFT_GIFT_DIALOG_OPEN_ANIM_PATH, new C2445b());
        }
    }

    /* renamed from: x */
    public final void m15759x() {
        if (this.f6721z != null) {
            boolean isEnableShakeGiftGuide = SysConfigInfoManager.getInstance().isEnableShakeGiftGuide();
            GiftDownloadItemEntity e = GiftDownLoadManager.m4388g().m4392e();
            if (!isEnableShakeGiftGuide && this.f6700S && e != null) {
                if (this.f6682A == null) {
                    this.f6682A = this.f6721z.inflate();
                }
                this.f6682A.findViewById(R$id.iv_guide_know).setOnClickListener(new View$OnClickListenerC2450g());
            }
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m15788b(Object obj) {
        if (isRestrictionUser() && this.f6690I != null) {
            dismiss();
            this.f6690I.mo15752b(this.f6704i);
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m15785c(View view) {
        m15780d(false);
    }

    /* renamed from: d */
    public /* synthetic */ void m15781d(Object obj) {
        dismiss();
        GiftDownloadItemEntity giftDownloadItemEntity = this.f6685D;
        if (giftDownloadItemEntity == null || !giftDownloadItemEntity.isShakeGiftFlag()) {
            AbstractC2451h hVar = this.f6690I;
            if (hVar != null) {
                hVar.mo15753b();
                return;
            }
            return;
        }
        AbstractC2451h hVar2 = this.f6690I;
        if (hVar2 != null) {
            hVar2.mo15751c();
        }
    }

    /* renamed from: e */
    public /* synthetic */ void m15778e(Object obj) {
        AbstractC2451h hVar;
        if (isRestrictionUser() && (hVar = this.f6690I) != null) {
            hVar.mo15750d();
        }
    }

    /* renamed from: f */
    public final void m15775f(List<GiftDownloadItemEntity> list) {
        this.f6687F = m15787b(list);
    }

    /* renamed from: g */
    public void m15772g(boolean z) {
        this.f6700S = z;
        GiftPanelControl dVar = this.f6688G;
        if (dVar != null) {
            dVar.m3204a(this.f6700S);
        }
    }

    /* renamed from: h */
    public void m15770h(boolean z) {
        if (this.f6702g.isEnabled()) {
            this.f6702g.m13458a(50);
        }
        RxPathAnimator cVar = new RxPathAnimator(RxAbstractPathAnimator.C5894a.m2126a((int) ((this.f6684C ? this.f6692K[0] : this.f6693L[0]) + SystemUtils.m1600a(10.0f)), this.f6684C ? this.f6692K[1] : this.f6693L[1]));
        ImageView imageView = new ImageView(getContext());
        GlideUtils.loadImage(getContext(), imageView, this.f6684C ? this.f6685D.imgurl : this.f6686E.coverUrl, R$drawable.fq_ic_gift_default);
        cVar.m2123a(z, imageView, this.f6691J);
    }

    /* renamed from: c */
    public /* synthetic */ void m15783c(Object obj) {
        m15805a(R$drawable.fq_icon_arrow_down);
        GiftNumPopDialog giftNumPopDialog = this.f6717v;
        if (giftNumPopDialog != null) {
            giftNumPopDialog.m13558d(this.f6715t);
        }
    }

    /* renamed from: a */
    public static GiftBackpackDialog m15794a(boolean z, List<GiftDownloadItemEntity> list, AbstractC2451h hVar) {
        GiftBackpackDialog giftBackpackDialog = new GiftBackpackDialog();
        giftBackpackDialog.m15775f(list);
        giftBackpackDialog.m15772g(z);
        giftBackpackDialog.m15801a(hVar);
        return giftBackpackDialog;
    }

    /* renamed from: e */
    public final void m15777e(boolean z) {
        if (!z) {
            if (!AppUtils.isConsumptionPermissionUser()) {
                this.f6707l.setVisibility(0);
                this.f6712q.setVisibility(8);
                return;
            }
            this.f6702g.setEnabled(false);
            ApiRetrofit.getInstance().getApiService().getUserPropsListService(new RequestParams().getUserIdParams()).m484c(new C2449f(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindUntilEvent(FragmentEvent.DESTROY)).mo118a((Observer) new C2448e());
        }
    }

    /* renamed from: g */
    public void m15773g(List<GiftDownloadItemEntity> list) {
        m15775f(list);
        GiftPanelControl dVar = this.f6688G;
        if (dVar != null) {
            dVar.m3205a(list, this.f6700S);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftBackpackDialog$b */
    /* loaded from: classes2.dex */
    public class C2445b implements SVGAParser.AbstractC3036c {
        public C2445b() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
            if (GiftBackpackDialog.this.f6694M != null) {
                GiftBackpackDialog.this.f6694M.setClearsAfterDetached(false);
                GiftBackpackDialog.this.f6694M.setVisibility(0);
                GiftBackpackDialog.this.f6694M.setImageDrawable(new SVGADrawable(sVGAVideoEntity));
                GiftBackpackDialog.this.f6694M.m13368e();
            }
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1607a() {
            if (GiftBackpackDialog.this.f6694M != null) {
                LogManager.m1149a("openSvga>>onError");
                GiftBackpackDialog.this.f6694M.setVisibility(4);
            }
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m15790b(View view) {
        m15780d(true);
    }

    /* renamed from: c */
    public void m15786c(double d) {
        this.f6699R = d;
        TextView textView = this.f6704i;
        if (textView != null) {
            textView.setText(m15806a(d));
        }
    }

    /* renamed from: b */
    public void m15791b(@StringRes int i) {
        TextView textView = this.f6703h;
        if (textView != null) {
            textView.setText(i);
        }
        TextView textView2 = this.f6704i;
        if (textView2 != null) {
            textView2.setText("-");
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftBackpackDialog$d */
    /* loaded from: classes2.dex */
    public class C2447d implements GiftPanelControl.AbstractC5769d {
        public C2447d() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p337d.p338g.GiftPanelControl.AbstractC5769d
        /* renamed from: a */
        public void mo3193a(int[] iArr, GiftDownloadItemEntity giftDownloadItemEntity) {
            if (giftDownloadItemEntity != null) {
                GiftBackpackDialog.this.f6685D = giftDownloadItemEntity;
                GiftBackpackDialog.this.f6717v.m15725a(giftDownloadItemEntity.giftBatchItemList);
                GiftBackpackDialog.this.f6715t.setText("1");
                GiftBackpackDialog.this.m15808D();
                GiftBackpackDialog.this.f6702g.setEnabled(GiftBackpackDialog.this.f6684C && GiftBackpackDialog.this.f6685D != null);
                GiftBackpackDialog.this.f6702g.setCurrentText(R$string.fq_text_send);
                GiftBackpackDialog.this.m15761v();
                GiftBackpackDialog.this.f6692K = iArr;
            }
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p337d.p338g.GiftPanelControl.AbstractC5769d
        /* renamed from: a */
        public void mo3194a(GiftDownloadItemEntity giftDownloadItemEntity) {
            if (GiftBackpackDialog.this.f6690I != null) {
                GiftBackpackDialog.this.f6690I.mo15755a(giftDownloadItemEntity);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p337d.p338g.GiftPanelControl.AbstractC5769d
        /* renamed from: a */
        public void mo3195a() {
            if (GiftBackpackDialog.this.f6690I != null) {
                GiftBackpackDialog.this.f6690I.mo15757a();
            }
        }
    }

    /* renamed from: d */
    public void m15780d(boolean z) {
        if (this.f6716u != null) {
            int i = 0;
            this.f6696O.setVisibility(z ? 0 : 4);
            this.f6697P.setVisibility(z ? 4 : 0);
            this.f6684C = z;
            this.f6716u.bringChildToFront(z ? this.f6709n : this.f6710o);
            this.f6709n.setSelected(z);
            this.f6705j.setSelected(z);
            this.f6710o.setSelected(!z);
            this.f6706k.setSelected(!z);
            this.f6711p.setVisibility(z ? 0 : 4);
            this.f6713r.setVisibility(z ? 0 : 4);
            this.f6712q.setVisibility((z || !this.f6689H.m3223c()) ? 8 : 0);
            LinearLayout linearLayout = this.f6714s;
            if (z) {
                i = 8;
            }
            linearLayout.setVisibility(i);
            this.f6702g.setCurrentText(R$string.fq_text_send);
            this.f6702g.setEnabled(m15762t());
            this.f6707l.setVisibility(8);
            if (z) {
                m15761v();
                m15808D();
            } else {
                this.f6720y.setVisibility(4);
                this.f6715t.setVisibility(8);
                this.f6702g.setFullCorner(true);
            }
            m15777e(z);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m15802a(GiftBatchItemEntity giftBatchItemEntity) {
        this.f6715t.setText(String.valueOf(giftBatchItemEntity.num));
    }

    /* renamed from: a */
    public /* synthetic */ void m15793a(int[] iArr, BackpackItemEntity backpackItemEntity) {
        if (backpackItemEntity == null) {
            this.f6702g.setCurrentText(R$string.fq_text_send);
            this.f6702g.setEnabled(false);
            return;
        }
        this.f6686E = backpackItemEntity;
        BackpackItemEntity backpackItemEntity2 = this.f6686E;
        if (backpackItemEntity2 == null) {
            this.f6702g.setEnabled(false);
            this.f6702g.setCurrentText(R$string.fq_text_send);
        } else if (backpackItemEntity2.isNobilityTrumpetBoolean()) {
            this.f6702g.setCurrentText(R$string.fq_matisse_button_apply_default);
            this.f6702g.setEnabled(!this.f6686E.isFreeze());
        } else if (this.f6686E.isPropFragmentBoolean()) {
            this.f6702g.setCurrentText(R$string.fq_matisse_button_apply_default);
            this.f6702g.setEnabled(true);
        } else {
            this.f6702g.setEnabled(true);
            this.f6702g.setCurrentText(R$string.fq_text_send);
            this.f6693L = iArr;
        }
    }

    /* renamed from: b */
    public void m15792b(double d) {
        this.f6698Q = d;
        TextView textView = this.f6703h;
        if (textView != null) {
            textView.setText(AppUtils.formatDisplayPrice(d, true));
        }
    }

    /* renamed from: b */
    public final List<GiftDownloadItemEntity> m15787b(List<GiftDownloadItemEntity> list) {
        ArrayList arrayList = new ArrayList(list);
        int i = 0;
        if (arrayList.isEmpty()) {
            while (i < 8) {
                arrayList.add(new GiftDownloadItemEntity(SystemUtils.m1599a(R$string.fq_come_soon), "0", true));
                i++;
            }
            return arrayList;
        }
        int size = arrayList.size() % 8;
        if (size <= 0) {
            return arrayList;
        }
        int i2 = 8 - size;
        while (i < i2) {
            arrayList.add(new GiftDownloadItemEntity(SystemUtils.m1599a(R$string.fq_come_soon), "0", true));
            i++;
        }
        return arrayList;
    }

    /* renamed from: a */
    public /* synthetic */ void m15804a(View view) {
        boolean z;
        if (this.f6690I != null && isRestrictionUser()) {
            this.f6683B = 1;
            if (this.f6684C && this.f6715t.getVisibility() == 0) {
                String charSequence = this.f6715t.getText().toString();
                this.f6683B = NumberUtils.string2int(charSequence);
                this.f6685D.giftNum = charSequence;
            }
            if (!this.f6684C) {
                z = this.f6689H.m3219f();
                if (this.f6689H.m3221d()) {
                    this.f6707l.setVisibility(0);
                    this.f6712q.setVisibility(8);
                }
            } else {
                z = false;
            }
            AbstractC2451h hVar = this.f6690I;
            boolean z2 = this.f6684C;
            hVar.mo15754a(z, z2, z2 ? this.f6685D : this.f6686E);
            GiftDownloadItemEntity giftDownloadItemEntity = this.f6685D;
            if (giftDownloadItemEntity != null && giftDownloadItemEntity.isLuckyGift()) {
                SLLiveSDK.getSingleton().statisticsReport("Gift_quantity_lucky");
            }
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m15796a(Object obj) {
        if (isRestrictionUser() && this.f6690I != null) {
            dismiss();
            this.f6690I.mo15756a(this.f6703h);
        }
    }

    /* renamed from: a */
    public final void m15805a(int i) {
        Drawable drawable = getResources().getDrawable(i);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        this.f6715t.setCompoundDrawables(null, null, drawable, null);
    }

    /* renamed from: a */
    public final void m15801a(AbstractC2451h hVar) {
        this.f6690I = hVar;
    }

    /* renamed from: a */
    public final String m15806a(double d) {
        return NumberUtils.formatThreeNumStr(d);
    }

    /* renamed from: a */
    public void m15795a(String str, boolean z) {
        GiftPanelControl dVar = this.f6688G;
        if (dVar != null) {
            dVar.m3206a(str, z);
        }
    }

    /* renamed from: a */
    public final void m15803a(TextView textView, @DrawableRes int i) {
        Drawable drawable = ContextCompat.getDrawable(this.mContext, i);
        drawable.setBounds(0, 0, ConvertUtils.m10356a(20.0f), ConvertUtils.m10356a(20.0f));
        Drawable drawable2 = ContextCompat.getDrawable(this.mContext, R$drawable.fq_ic_arrow_right);
        drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
        textView.setCompoundDrawables(drawable, null, drawable2, null);
    }
}
