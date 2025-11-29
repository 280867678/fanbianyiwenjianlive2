package com.slzhibo.library.ui.view.custom;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.support.annotation.DrawableRes;
import android.support.annotation.Nullable;
import android.support.p001v4.app.FragmentManager;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.ChatEntity;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.model.LiveItemEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.adapter.UserAvatarListAdapter;
import com.slzhibo.library.ui.view.dialog.DedicateTopDialog;
import com.slzhibo.library.ui.view.dialog.VipDialog;
import com.slzhibo.library.ui.view.headview.OnlineUserHeadView;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.p019ui.widget.DanmakuView;
import com.slzhibo.library.ui.view.widget.guideview.GuideBuilder;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p067e.blankj.utilcode.util.ConvertUtils;
import p067e.blankj.utilcode.util.SPUtils;
import p067e.blankj.utilcode.util.ScreenUtils;
import p067e.slzhibo.library.download.GiftDownLoadManager;
import p067e.slzhibo.library.ui.interfaces.OnLivePusherInfoCallback;
import p067e.slzhibo.library.ui.interfaces.impl.SimpleLiveFloatingWindowCallback;
import p067e.slzhibo.library.ui.view.custom.GuideRatingComponent;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHandler;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.IDanmakuView;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.DanmakuTimer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.AndroidDisplayer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.BaseCacheStuffer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.Danmakus;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.ViewCacheStuffer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.BaseDanmakuParser;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuTouchHelper;
import p067e.slzhibo.library.ui.view.widget.guideview.Component;
import p067e.slzhibo.library.ui.view.widget.guideview.Guide;
import p067e.slzhibo.library.utils.C5970b0;
import p067e.slzhibo.library.utils.RxViewUtils;
import p067e.slzhibo.library.utils.SwipeAnimationController;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: com.slzhibo.library.ui.view.custom.LivePusherInfoView */
/* loaded from: classes2.dex */
public class LivePusherInfoView extends LinearLayout {

    /* renamed from: A */
    public DedicateTopDialog f6198A;

    /* renamed from: B */
    public VipDialog f6199B;

    /* renamed from: C */
    public AnimatorSet f6200C;

    /* renamed from: D */
    public AnimatorSet f6201D;

    /* renamed from: E */
    public AnimatorSet f6202E;

    /* renamed from: F */
    public AnimatorSet f6203F;

    /* renamed from: G */
    public AnimatorSet f6204G;

    /* renamed from: H */
    public RelativeLayout f6205H;

    /* renamed from: I */
    public RelativeLayout f6206I;

    /* renamed from: J */
    public RelativeLayout f6207J;

    /* renamed from: K */
    public RelativeLayout f6208K;

    /* renamed from: L */
    public RelativeLayout f6209L;

    /* renamed from: M */
    public TextView f6210M;

    /* renamed from: N */
    public TextView f6211N;

    /* renamed from: O */
    public RelativeLayout f6212O;

    /* renamed from: P */
    public RelativeLayout f6213P;

    /* renamed from: Q */
    public RelativeLayout f6214Q;

    /* renamed from: R */
    public RelativeLayout f6215R;

    /* renamed from: S */
    public RelativeLayout f6216S;

    /* renamed from: T */
    public TextView f6217T;

    /* renamed from: U */
    public TextView f6218U;

    /* renamed from: V */
    public LiveGamePrizeView f6219V;

    /* renamed from: W */
    public View f6220W;

    /* renamed from: a0 */
    public GuardItemEntity f6221a0;

    /* renamed from: b */
    public Context f6222b;

    /* renamed from: b0 */
    public AnchorEntity f6223b0;

    /* renamed from: c */
    public TextView f6224c;

    /* renamed from: c0 */
    public int f6225c0;

    /* renamed from: d */
    public TextView f6226d;

    /* renamed from: e */
    public TextView f6228e;

    /* renamed from: f */
    public ImageView f6230f;

    /* renamed from: f0 */
    public String f6231f0;

    /* renamed from: g */
    public ImageView f6232g;

    /* renamed from: h */
    public RecyclerView f6234h;

    /* renamed from: h0 */
    public SwipeAnimationController f6235h0;

    /* renamed from: i */
    public TextView f6236i;

    /* renamed from: i0 */
    public Guide f6237i0;

    /* renamed from: j */
    public TextView f6238j;

    /* renamed from: k */
    public ImageView f6239k;

    /* renamed from: l */
    public ImageView f6240l;

    /* renamed from: m */
    public TextView f6241m;

    /* renamed from: n */
    public TextView f6242n;

    /* renamed from: o */
    public View f6243o;

    /* renamed from: p */
    public TextView f6244p;

    /* renamed from: q */
    public LiveAdBannerView f6245q;

    /* renamed from: r */
    public TextView f6246r;

    /* renamed from: s */
    public NobilityOpenTopNoticeView f6247s;

    /* renamed from: t */
    public TextView f6248t;

    /* renamed from: u */
    public DanmakuView f6249u;

    /* renamed from: v */
    public OnlineUserHeadView f6250v;

    /* renamed from: w */
    public DanmakuContext f6251w;

    /* renamed from: x */
    public FragmentManager f6252x;

    /* renamed from: y */
    public UserAvatarListAdapter f6253y;

    /* renamed from: z */
    public OnLivePusherInfoCallback f6254z;

    /* renamed from: d0 */
    public long f6227d0 = 0;

    /* renamed from: e0 */
    public long f6229e0 = 0;

    /* renamed from: g0 */
    public String f6233g0 = "translationX";

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePusherInfoView$a */
    /* loaded from: classes2.dex */
    public class C2353a implements Function<List<UserEntity>, List<UserEntity>> {
        public C2353a(LivePusherInfoView livePusherInfoView) {
        }

        /* renamed from: a */
        public List<UserEntity> m16216a(List<UserEntity> list) throws Exception {
            for (UserEntity userEntity : list) {
                if (userEntity != null) {
                    String str = userEntity.openId;
                    String str2 = userEntity.avatar;
                    String str3 = userEntity.name;
                    userEntity.openId = AppUtils.getCurrentOnlineUserXORField(str);
                    userEntity.avatar = AppUtils.getCurrentOnlineUserXORField(str2);
                    userEntity.name = AppUtils.getCurrentOnlineUserXORField(str3);
                }
            }
            return list;
        }

        @Override // p481f.p482a.p483a0.Function
        public /* bridge */ /* synthetic */ List<UserEntity> apply(List<UserEntity> list) throws Exception {
            List<UserEntity> list2 = list;
            m16216a(list2);
            return list2;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePusherInfoView$c */
    /* loaded from: classes2.dex */
    public class C2355c implements DrawHandler.AbstractC5847d {
        public C2355c() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawHandler.AbstractC5847d
        /* renamed from: a */
        public void mo2527a(BaseDanmaku dVar) {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawHandler.AbstractC5847d
        /* renamed from: a */
        public void mo2526a(DanmakuTimer fVar) {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawHandler.AbstractC5847d
        /* renamed from: d */
        public void mo2525d() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DrawHandler.AbstractC5847d
        /* renamed from: e */
        public void mo2524e() {
            LivePusherInfoView.this.f6249u.m14087s();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePusherInfoView$d */
    /* loaded from: classes2.dex */
    public class C2356d extends BaseDanmakuParser {
        public C2356d(LivePusherInfoView livePusherInfoView) {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p377b.BaseDanmakuParser
        /* renamed from: e */
        public IDanmakus mo2279e() {
            return new Danmakus();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePusherInfoView$e */
    /* loaded from: classes2.dex */
    public class C2357e implements IDanmakuView.AbstractC5855a {
        public C2357e() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuView.AbstractC5855a
        /* renamed from: a */
        public boolean mo2504a(IDanmakuView fVar) {
            return false;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuView.AbstractC5855a
        /* renamed from: a */
        public boolean mo2503a(IDanmakus lVar) {
            return false;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuView.AbstractC5855a
        /* renamed from: b */
        public boolean mo2502b(IDanmakus lVar) {
            if (!(lVar.mo2329c().f19326e instanceof ChatEntity)) {
                return false;
            }
            ChatEntity chatEntity = (ChatEntity) lVar.mo2329c().f19326e;
            if (LivePusherInfoView.this.f6254z == null) {
                return false;
            }
            LivePusherInfoView.this.f6254z.mo4282a(AppUtils.formatUserEntity(chatEntity));
            return false;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePusherInfoView$f */
    /* loaded from: classes2.dex */
    public class C2358f implements GuideBuilder.AbstractC2898b {
        public C2358f(LivePusherInfoView livePusherInfoView) {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.guideview.GuideBuilder.AbstractC2898b
        public void onDismiss() {
            SysConfigInfoManager.getInstance().setEnableRatingGuide(false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.guideview.GuideBuilder.AbstractC2898b
        public void onShown() {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePusherInfoView$g */
    /* loaded from: classes2.dex */
    public class C2359g implements RxViewUtils.AbstractC6055c {
        public C2359g() {
        }

        @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
        /* renamed from: a */
        public void mo1118a(Object obj) {
            if (LivePusherInfoView.this.f6252x != null) {
                LivePusherInfoView livePusherInfoView = LivePusherInfoView.this;
                livePusherInfoView.f6198A = DedicateTopDialog.m15830a(livePusherInfoView.f6225c0, LivePusherInfoView.this.f6223b0, LivePusherInfoView.this.f6254z);
                LivePusherInfoView.this.f6198A.show(LivePusherInfoView.this.f6252x);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePusherInfoView$h */
    /* loaded from: classes2.dex */
    public class C2360h extends SimpleLiveFloatingWindowCallback {
        public C2360h() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnLiveFloatingWindowCallback
        /* renamed from: a */
        public void mo4286a(BannerEntity bannerEntity) {
            if (LivePusherInfoView.this.f6254z != null) {
                LivePusherInfoView.this.f6254z.mo4283a(bannerEntity);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePusherInfoView$i */
    /* loaded from: classes2.dex */
    public class C2361i extends SimpleRxObserver<List<UserEntity>> {
        public C2361i() {
        }

        public void accept(List<UserEntity> list) {
            LivePusherInfoView.this.f6253y.replaceData(list);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePusherInfoView$j */
    /* loaded from: classes2.dex */
    public class C2362j implements Function<List<UserEntity>, List<UserEntity>> {

        /* renamed from: b */
        public final /* synthetic */ UserEntity f6261b;

        public C2362j(LivePusherInfoView livePusherInfoView, UserEntity userEntity) {
            this.f6261b = userEntity;
        }

        /* renamed from: a */
        public List<UserEntity> apply(List<UserEntity> list) throws Exception {
            boolean z = true;
            for (UserEntity userEntity : list) {
                if (TextUtils.equals(userEntity.getUserId(), this.f6261b.getUserId())) {
                    z = false;
                }
            }
            if (z) {
                list.add(this.f6261b);
            }
            Collections.sort(list);
            return null;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePusherInfoView$k */
    /* loaded from: classes2.dex */
    public class C2363k extends SimpleRxObserver<List<UserEntity>> {
        public C2363k() {
        }

        public void accept(List<UserEntity> list) {
            LivePusherInfoView.this.f6253y.replaceData(list);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePusherInfoView$l */
    /* loaded from: classes2.dex */
    public class C2364l implements Function<List<UserEntity>, List<UserEntity>> {

        /* renamed from: b */
        public final /* synthetic */ String f6263b;

        /* renamed from: c */
        public final /* synthetic */ String f6264c;

        /* renamed from: d */
        public final /* synthetic */ String f6265d;

        /* renamed from: e */
        public final /* synthetic */ String f6266e;

        /* renamed from: f */
        public final /* synthetic */ int f6267f;

        public C2364l(LivePusherInfoView livePusherInfoView, String str, String str2, String str3, String str4, int i) {
            this.f6263b = str;
            this.f6264c = str2;
            this.f6265d = str3;
            this.f6266e = str4;
            this.f6267f = i;
        }

        /* renamed from: a */
        public List<UserEntity> m16211a(List<UserEntity> list) throws Exception {
            Iterator<UserEntity> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                UserEntity next = it.next();
                if (TextUtils.equals(next.getUserId(), this.f6263b)) {
                    if (!TextUtils.isEmpty(this.f6264c)) {
                        next.setGuardType(NumberUtils.string2int(this.f6264c));
                    }
                    if (!TextUtils.isEmpty(this.f6265d)) {
                        next.setExpGrade(this.f6265d);
                    }
                    if (!TextUtils.isEmpty(this.f6266e)) {
                        next.setRole(this.f6266e);
                    }
                    int i = this.f6267f;
                    if (i > -1) {
                        next.setNobilityType(i);
                    }
                }
            }
            Collections.sort(list);
            return list;
        }

        @Override // p481f.p482a.p483a0.Function
        public /* bridge */ /* synthetic */ List<UserEntity> apply(List<UserEntity> list) throws Exception {
            List<UserEntity> list2 = list;
            m16211a(list2);
            return list2;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePusherInfoView$m */
    /* loaded from: classes2.dex */
    public class C2365m extends SimpleRxObserver<List<UserEntity>> {
        public C2365m() {
        }

        public void accept(List<UserEntity> list) {
            LivePusherInfoView.this.f6253y.replaceData(list);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePusherInfoView$o */
    /* loaded from: classes2.dex */
    public class C2367o extends AbstractC2366n {

        /* renamed from: b */
        public TextView f6269b;

        /* renamed from: c */
        public ImageView f6270c;

        /* renamed from: d */
        public ImageView f6271d;

        public /* synthetic */ C2367o(LivePusherInfoView livePusherInfoView, View view, p067e.slzhibo.library.ui.view.custom.LivePusherInfoView w1Var) {
            this(livePusherInfoView, view);
        }

        public C2367o(LivePusherInfoView livePusherInfoView, View view) {
            super(livePusherInfoView, view);
            this.f6269b = (TextView) view.findViewById(R$id.tv_msg_content);
            this.f6270c = (ImageView) view.findViewById(R$id.iv_avatar);
            this.f6271d = (ImageView) view.findViewById(R$id.iv_avatar_bg);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePusherInfoView$p */
    /* loaded from: classes2.dex */
    public class C2368p extends AbstractC2366n {

        /* renamed from: b */
        public TextView f6272b;

        /* renamed from: c */
        public FrameLayout f6273c;

        /* renamed from: d */
        public ImageView f6274d;

        /* renamed from: e */
        public ImageView f6275e;

        /* renamed from: f */
        public ImageView f6276f;

        /* renamed from: g */
        public ImageView f6277g;

        public C2368p(LivePusherInfoView livePusherInfoView, View view) {
            super(livePusherInfoView, view);
            this.f6272b = (TextView) view.findViewById(R$id.tv_title);
            this.f6273c = (FrameLayout) view.findViewById(R$id.fl_avatar_bg);
            this.f6274d = (ImageView) view.findViewById(R$id.iv_avatar);
            this.f6275e = (ImageView) view.findViewById(R$id.iv_badge);
            this.f6276f = (ImageView) view.findViewById(R$id.iv_badge_left);
            this.f6277g = (ImageView) view.findViewById(R$id.iv_badge_right);
        }

        @DrawableRes
        /* renamed from: a */
        public final int m16207a(int i) {
            switch (i) {
                case 1:
                    return R$drawable.fq_ic_nobility_dm_roll_1_left;
                case 2:
                    return R$drawable.fq_ic_nobility_dm_roll_2_left;
                case 3:
                    return R$drawable.fq_ic_nobility_dm_roll_3_left;
                case 4:
                    return R$drawable.fq_ic_nobility_dm_roll_4_left;
                case 5:
                    return R$drawable.fq_ic_nobility_dm_roll_5_left;
                case 6:
                    return R$drawable.fq_ic_nobility_dm_roll_6_left;
                case 7:
                    return R$drawable.fq_ic_nobility_dm_roll_7_left;
                default:
                    return R$drawable.fq_ic_nobility_dm_roll_1_left;
            }
        }

        @DrawableRes
        /* renamed from: b */
        public final int m16204b(int i) {
            switch (i) {
                case 1:
                    return R$drawable.fq_ic_nobility_dm_roll_1_right;
                case 2:
                    return R$drawable.fq_ic_nobility_dm_roll_2_right;
                case 3:
                    return R$drawable.fq_ic_nobility_dm_roll_3_right;
                case 4:
                    return R$drawable.fq_ic_nobility_dm_roll_4_right;
                case 5:
                    return R$drawable.fq_ic_nobility_dm_roll_5_right;
                case 6:
                    return R$drawable.fq_ic_nobility_dm_roll_6_right;
                case 7:
                    return R$drawable.fq_ic_nobility_dm_roll_7_right;
                default:
                    return R$drawable.fq_ic_nobility_dm_roll_1_right;
            }
        }

        @DrawableRes
        /* renamed from: c */
        public final int m16201c(int i) {
            switch (i) {
                case 1:
                    return R$drawable.fq_shape_danmu_nobility_bg_1;
                case 2:
                    return R$drawable.fq_shape_danmu_nobility_bg_2;
                case 3:
                    return R$drawable.fq_shape_danmu_nobility_bg_3;
                case 4:
                    return R$drawable.fq_shape_danmu_nobility_bg_4;
                case 5:
                    return R$drawable.fq_shape_danmu_nobility_bg_5;
                case 6:
                    return R$drawable.fq_shape_danmu_nobility_bg_6;
                case 7:
                    return R$drawable.fq_shape_danmu_nobility_bg_7;
                default:
                    return R$drawable.fq_shape_danmu_nobility_bg_1;
            }
        }
    }

    public LivePusherInfoView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6222b = context;
        m16223k();
    }

    /* renamed from: a */
    public final long m16271a(long j) {
        long j2 = j - 3000;
        if (j2 < 0) {
            return 6000L;
        }
        return j2;
    }

    /* renamed from: a */
    public final long m16270a(long j, long j2) {
        long j3 = j - j2;
        if (j3 < 0) {
            return 6000L;
        }
        return j3;
    }

    public int getContributionViewTopMarginHeight() {
        int[] iArr = new int[2];
        this.f6228e.getLocationInWindow(iArr);
        return iArr[1] + this.f6228e.getHeight() + ConvertUtils.m10356a(12.0f);
    }

    public String getLinkNoticeContent() {
        return this.f6231f0;
    }

    /* renamed from: i */
    public final void m16227i() {
        RxViewUtils.m1121a().m1120a(this.f6228e, 500, new C2359g());
        RxViewUtils.m1121a().m1120a(this.f6250v, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.n0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                LivePusherInfoView.this.m16257a(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.rl_vip_number), 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.h0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                LivePusherInfoView.this.m16248b(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f6230f, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.j0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                LivePusherInfoView.this.m16237e(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f6205H, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.i0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                LivePusherInfoView.this.m16234f(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f6206I, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.o0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                LivePusherInfoView.this.m16231g(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f6207J, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.k0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                LivePusherInfoView.this.m16228h(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f6208K, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.q0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                LivePusherInfoView.this.m16226i(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f6219V, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.t0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                LivePusherInfoView.this.m16224j(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f6220W, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.l0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                LivePusherInfoView.this.m16222k(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f6232g, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.m0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                LivePusherInfoView.this.m16220l(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f6242n, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.p0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                LivePusherInfoView.this.m16243c(obj);
            }
        });
        this.f6245q.setOnAdBannerClickListener(new C2360h());
        RxViewUtils.m1121a().m1120a(this.f6244p, 500, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.f.a.s0
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                LivePusherInfoView.this.m16240d(obj);
            }
        });
    }

    /* renamed from: j */
    public /* synthetic */ void m16224j(Object obj) {
        OnLivePusherInfoCallback hVar = this.f6254z;
        if (hVar != null) {
            hVar.mo4277g(this.f6219V);
        }
    }

    /* renamed from: k */
    public final void m16223k() {
        setOrientation(1);
        LinearLayout.inflate(this.f6222b, R$layout.fq_include_live_pusher_info, this);
        this.f6224c = (TextView) findViewById(R$id.tv_name);
        this.f6226d = (TextView) findViewById(R$id.tv_member);
        this.f6230f = (ImageView) findViewById(R$id.iv_avatar);
        this.f6232g = (ImageView) findViewById(R$id.iv_follow);
        this.f6228e = (TextView) findViewById(R$id.tv_money);
        this.f6236i = (TextView) findViewById(R$id.tv_top_notice);
        this.f6242n = (TextView) findViewById(R$id.tv_charge_type);
        this.f6210M = (TextView) findViewById(R$id.tv_top_charm_notice);
        this.f6211N = (TextView) findViewById(R$id.tv_anchor_open_notice);
        this.f6234h = (RecyclerView) findViewById(R$id.recycle_user_avatar);
        this.f6239k = (ImageView) findViewById(R$id.iv_gift_img);
        this.f6205H = (RelativeLayout) findViewById(R$id.rl_top_notice_bg);
        this.f6206I = (RelativeLayout) findViewById(R$id.rl_top_charm_bg);
        this.f6212O = (RelativeLayout) findViewById(R$id.rl_trumpet_notice_bg);
        this.f6213P = (RelativeLayout) findViewById(R$id.rl_nobility_open_notice_bg);
        this.f6214Q = (RelativeLayout) findViewById(R$id.rl_recommend_hot_notice_bg);
        this.f6245q = (LiveAdBannerView) findViewById(R$id.live_banner_view);
        this.f6218U = (TextView) findViewById(R$id.tv_sys_notice);
        this.f6238j = (TextView) findViewById(R$id.tv_nobility_trumpet);
        this.f6207J = (RelativeLayout) findViewById(R$id.rl_sys_notice_bg);
        this.f6246r = (TextView) findViewById(R$id.tv_vip_count);
        this.f6248t = (TextView) findViewById(R$id.tv_recommend_hot_tips);
        this.f6247s = (NobilityOpenTopNoticeView) findViewById(R$id.nobility_open_notice_view);
        this.f6240l = (ImageView) findViewById(R$id.iv_luck_gift_icon);
        this.f6241m = (TextView) findViewById(R$id.tv_luck_tips);
        this.f6208K = (RelativeLayout) findViewById(R$id.rl_luck_notice_bg);
        this.f6209L = (RelativeLayout) findViewById(R$id.rl_game_notice_bg);
        this.f6219V = (LiveGamePrizeView) findViewById(R$id.game_prize_view);
        this.f6220W = this.f6219V.findViewById(R$id.iv_game_close);
        this.f6215R = (RelativeLayout) findViewById(R$id.rl_pk_assist_king_bg);
        this.f6217T = (TextView) findViewById(R$id.tv_pk_assist_king);
        this.f6243o = findViewById(R$id.ll_notice_bg);
        this.f6244p = (TextView) findViewById(R$id.tv_notice);
        this.f6216S = (RelativeLayout) findViewById(R$id.rl_sys_notice_text_bg);
        this.f6250v = new OnlineUserHeadView(this.f6222b);
        m16230h();
        m16225j();
        m16227i();
    }

    /* renamed from: l */
    public /* synthetic */ void m16220l(Object obj) {
        OnLivePusherInfoCallback hVar = this.f6254z;
        if (hVar != null) {
            hVar.mo4276i(this.f6232g);
        }
    }

    /* renamed from: m */
    public void m16219m() {
        DanmakuView danmakuView = this.f6249u;
        if (danmakuView != null && danmakuView.m14095j()) {
            this.f6249u.m14092m();
        }
    }

    /* renamed from: n */
    public void m16218n() {
        m16269a(this.f6200C, this.f6205H);
        this.f6200C = null;
        m16269a(this.f6201D, this.f6206I);
        this.f6201D = null;
        m16269a(this.f6202E, this.f6207J);
        this.f6202E = null;
        m16269a(this.f6203F, this.f6208K);
        this.f6203F = null;
        m16269a(this.f6204G, this.f6209L);
        this.f6204G = null;
        DanmakuView danmakuView = this.f6249u;
        if (danmakuView != null) {
            danmakuView.m14099f();
        }
        UserAvatarListAdapter userAvatarListAdapter = this.f6253y;
        if (!(userAvatarListAdapter == null || userAvatarListAdapter.getData() == null)) {
            this.f6253y.getData().clear();
            this.f6253y.notifyDataSetChanged();
        }
        setLiveAdBannerViewVisibility(true);
        this.f6243o.setVisibility(4);
        m16273a(ConvertUtils.m10356a(50.0f));
        this.f6231f0 = "";
    }

    /* renamed from: o */
    public void m16217o() {
        DanmakuView danmakuView = this.f6249u;
        if (danmakuView != null && danmakuView.m14095j() && this.f6249u.m14096i()) {
            this.f6249u.m14088r();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void setAdBannerViewVisibility(int i) {
        this.f6245q.setVisibility(i);
    }

    public void setAnchorContribution(String str) {
        long j = this.f6227d0;
        if (j == -1) {
            this.f6228e.setText(this.f6222b.getString(R$string.fq_top_contribution));
            return;
        }
        this.f6227d0 = j + NumberUtils.string2long(str);
        if (this.f6227d0 < 0) {
            this.f6227d0 = 0L;
        }
        this.f6228e.setText(NumberUtils.formatThreeNumStr(this.f6227d0));
    }

    public void setAnchorOpenNoticeAnim(SocketMessageEvent.ResultData resultData, long j) {
        this.f6206I.setVisibility(0);
        this.f6210M.setVisibility(8);
        this.f6211N.setVisibility(0);
        String formatUserNickNameByNotice = AppUtils.formatUserNickNameByNotice(resultData.anchorName);
        String string = this.f6222b.getString(R$string.fq_achieve_anchor_open_notice, formatUserNickNameByNotice);
        if (!TextUtils.isEmpty(resultData.content) && resultData.content.contains("${}$")) {
            string = resultData.content.replace("${}$", formatUserNickNameByNotice);
        }
        this.f6211N.setText(Html.fromHtml(string));
        AnimatorSet animatorSet = this.f6201D;
        if (animatorSet != null) {
            animatorSet.setDuration(m16271a(j));
            this.f6201D.start();
        }
    }

    public void setChargeTypeTips(boolean z, String str) {
        long string2long = NumberUtils.string2long(str);
        if (!z || TextUtils.isEmpty(str) || string2long <= 0) {
            this.f6242n.setVisibility(4);
            return;
        }
        Context context = this.f6222b;
        String string = context.getString(R$string.fq_pay_ticket_price, AppUtils.formatMoneyUnitStr(context, str, false));
        this.f6242n.setVisibility(0);
        this.f6242n.setText(this.f6222b.getString(R$string.fq_pay_charge_type_top_tips, string));
        this.f6242n.setSelected(true);
    }

    public void setCharmAnimListener(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int c = ScreenUtils.m10230c();
            this.f6201D = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f6206I, this.f6233g0, c, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f6206I, this.f6233g0, 0.0f, -c);
            ofFloat2.setStartDelay(3000L);
            this.f6201D.play(ofFloat).before(ofFloat2);
            this.f6201D.addListener(animatorListener);
        }
    }

    public void setCharmNoticeAnim(String str, String str2, long j) {
        this.f6206I.setVisibility(0);
        this.f6211N.setVisibility(8);
        this.f6210M.setVisibility(0);
        this.f6210M.setText(Html.fromHtml(this.f6222b.getString(R$string.fq_text_top_charm_up, AppUtils.formatUserNickNameByNotice(str), str2)));
        AnimatorSet animatorSet = this.f6201D;
        if (animatorSet != null) {
            animatorSet.setDuration(m16271a(j));
            this.f6201D.start();
        }
    }

    public void setFollowed(boolean z) {
        this.f6232g.setSelected(z);
    }

    public void setGameNoticeAnim(SocketMessageEvent.ResultData resultData, long j) {
        this.f6209L.setVisibility(0);
        this.f6215R.setVisibility(4);
        this.f6219V.setVisibility(0);
        this.f6219V.m16305a(resultData);
        AnimatorSet animatorSet = this.f6204G;
        if (animatorSet != null) {
            animatorSet.setDuration(m16270a(10000L, 5000L));
            this.f6204G.start();
        }
    }

    public void setGameNoticeAnimListener(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int c = ScreenUtils.m10230c();
            this.f6204G = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f6209L, this.f6233g0, c, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f6209L, this.f6233g0, 0.0f, -c);
            ofFloat2.setStartDelay(5000L);
            this.f6204G.play(ofFloat).before(ofFloat2);
            this.f6204G.addListener(animatorListener);
        }
    }

    public void setGiftAnimListener(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int c = ScreenUtils.m10230c();
            this.f6200C = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f6205H, this.f6233g0, c, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f6205H, this.f6233g0, 0.0f, -c);
            ofFloat2.setStartDelay(3000L);
            this.f6200C.play(ofFloat).before(ofFloat2);
            this.f6200C.addListener(animatorListener);
        }
    }

    public void setGiftNoticeAnim(String str, String str2, String str3, String str4, String str5, long j) {
        this.f6205H.setVisibility(0);
        this.f6236i.setText(Html.fromHtml(this.f6222b.getString(R$string.fq_text_live_gift_notice_tips, AppUtils.formatUserNickNameByNotice(str), AppUtils.formatUserNickNameByNotice(str2), str3, str4)));
        String c = GiftDownLoadManager.m4388g().m4397c(str5);
        if (!TextUtils.isEmpty(c)) {
            GlideUtils.loadImage(this.f6222b, this.f6239k, c);
        }
        AnimatorSet animatorSet = this.f6200C;
        if (animatorSet != null) {
            animatorSet.setDuration(m16271a(j));
            this.f6200C.start();
        }
    }

    public void setLinkNoticeContent(boolean z, String str) {
        this.f6231f0 = str;
        this.f6243o.setVisibility(z ? 0 : 4);
        if (TextUtils.isEmpty(str)) {
            this.f6244p.setText(R$string.fq_yy_room_bulletin);
            return;
        }
        this.f6244p.setText(str);
        this.f6244p.setSelected(true);
    }

    public void setLiveAdBannerViewVisibility(boolean z) {
        this.f6245q.setVisibility(z ? 0 : 4);
    }

    public void setLivePopularityCount(long j) {
        this.f6226d.setText(AppUtils.formatLivePopularityCount(j));
    }

    public void setLuckNoticeAnim(SocketMessageEvent.ResultData resultData, String str, long j) {
        GlideUtils.loadImage(this.f6222b, this.f6240l, resultData.propUrl);
        this.f6208K.setVisibility(0);
        this.f6241m.setText(Html.fromHtml(this.f6222b.getString(R$string.fq_msg_luck_notice_tips_1, AppUtils.formatUserNickNameByNotice(resultData.userName), resultData.drawWay, resultData.propName, resultData.propCount)));
        AnimatorSet animatorSet = this.f6203F;
        if (animatorSet != null) {
            animatorSet.setDuration(m16271a(j));
            this.f6203F.start();
        }
    }

    public void setLuckNoticeAnimListener(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int c = ScreenUtils.m10230c();
            this.f6203F = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f6208K, this.f6233g0, c, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f6208K, this.f6233g0, 0.0f, -c);
            ofFloat2.setStartDelay(3000L);
            this.f6203F.play(ofFloat).before(ofFloat2);
            this.f6203F.addListener(animatorListener);
        }
    }

    public void setPkAssistNoticeAnim(SocketMessageEvent.ResultData resultData, long j) {
        this.f6209L.setVisibility(0);
        this.f6215R.setVisibility(0);
        this.f6219V.setVisibility(4);
        this.f6217T.setText(Html.fromHtml(this.f6222b.getString(R$string.fq_pk_assist_king_tips, AppUtils.formatUserNickNameByNotice(resultData.userName), resultData.f4647fp)));
        AnimatorSet animatorSet = this.f6204G;
        if (animatorSet != null) {
            animatorSet.setDuration(m16270a(10000L, 5000L));
            this.f6204G.start();
        }
    }

    public void setRootView(View view, final SwipeAnimationController d0Var) {
        this.f6235h0 = d0Var;
        view.setOnTouchListener(new View.OnTouchListener() { // from class: e.t.a.h.f.a.u0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                boolean a;
                a = SwipeAnimationController.this.m1604a(motionEvent);
                return a;
            }
        });
        m16260a(d0Var);
    }

    public void setSysNobilityOpenAnim(SocketMessageEvent.ResultData resultData, String str, long j) {
        this.f6207J.setVisibility(0);
        this.f6213P.setVisibility(0);
        this.f6216S.setVisibility(8);
        this.f6212O.setVisibility(8);
        this.f6214Q.setVisibility(8);
        this.f6247s.m16164a(resultData, str);
        AnimatorSet animatorSet = this.f6202E;
        if (animatorSet != null) {
            animatorSet.setDuration(m16271a(j));
            this.f6202E.start();
        }
    }

    public void setSysNobilityRecommendHotAnim(SocketMessageEvent.ResultData resultData, long j) {
        this.f6207J.setVisibility(0);
        this.f6214Q.setVisibility(0);
        this.f6212O.setVisibility(8);
        this.f6216S.setVisibility(8);
        this.f6213P.setVisibility(8);
        String formatUserNickName = AppUtils.formatUserNickName(resultData.fromUserName);
        String formatUserNickName2 = AppUtils.formatUserNickName(resultData.targetUserName);
        if (resultData.isAnonymousRecommendBoolean()) {
            this.f6248t.setText(Html.fromHtml(this.f6222b.getString(R$string.fq_text_nobility_recommend_hot_tips, formatUserNickName2)));
        } else {
            this.f6248t.setText(Html.fromHtml(this.f6222b.getString(R$string.fq_text_nobility_recommend_hot_tips_2, formatUserNickName, formatUserNickName2)));
        }
        AnimatorSet animatorSet = this.f6202E;
        if (animatorSet != null) {
            animatorSet.setDuration(m16271a(j));
            this.f6202E.start();
        }
    }

    public void setSysNobilityTrumpetAnim(SocketMessageEvent.ResultData resultData, long j) {
        this.f6207J.setVisibility(0);
        this.f6212O.setVisibility(0);
        this.f6216S.setVisibility(8);
        this.f6213P.setVisibility(8);
        this.f6214Q.setVisibility(8);
        this.f6238j.setText(Html.fromHtml(this.f6222b.getString(R$string.fq_text_live_trumpet_notice_tips, AppUtils.formatUserNickNameByNotice(resultData.userName), resultData.content, AppUtils.formatUserNickNameByNotice(resultData.anchorName))));
        AnimatorSet animatorSet = this.f6202E;
        if (animatorSet != null) {
            animatorSet.setDuration(m16271a(j));
            this.f6202E.start();
        }
    }

    public void setSysNoticeAnim(String str, long j) {
        this.f6207J.setVisibility(0);
        this.f6216S.setVisibility(0);
        this.f6212O.setVisibility(8);
        this.f6213P.setVisibility(8);
        this.f6214Q.setVisibility(8);
        this.f6218U.setText(str);
        AnimatorSet animatorSet = this.f6202E;
        if (animatorSet != null) {
            animatorSet.setDuration(m16271a(j));
            this.f6202E.start();
        }
    }

    public void setSysNoticeAnimListener(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int c = ScreenUtils.m10230c();
            this.f6202E = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f6207J, this.f6233g0, c, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f6207J, this.f6233g0, 0.0f, -c);
            ofFloat2.setStartDelay(3000L);
            this.f6202E.play(ofFloat).before(ofFloat2);
            this.f6202E.addListener(animatorListener);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePusherInfoView$b */
    /* loaded from: classes2.dex */
    public class C2354b extends ViewCacheStuffer<AbstractC2366n> {
        public C2354b() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r.ViewCacheStuffer
        /* renamed from: a */
        public AbstractC2366n mo2307a(int i) {
            if (i == 1) {
                LivePusherInfoView livePusherInfoView = LivePusherInfoView.this;
                return new C2367o(livePusherInfoView, View.inflate(livePusherInfoView.f6222b, R$layout.fq_layout_live_msg_danmu_view, null), null);
            }
            LivePusherInfoView livePusherInfoView2 = LivePusherInfoView.this;
            return new C2368p(livePusherInfoView2, View.inflate(livePusherInfoView2.f6222b, R$layout.fq_layout_live_msg_danmu_nobitity_view, null));
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r.ViewCacheStuffer
        /* renamed from: a */
        public int mo2306a(int i, BaseDanmaku dVar) {
            if (dVar == null) {
                return super.mo2306a(i, dVar);
            }
            Object obj = dVar.f19326e;
            if (obj == null) {
                return super.mo2306a(i, dVar);
            }
            if (obj instanceof ChatEntity) {
                return ((ChatEntity) obj).getDanmuType();
            }
            return super.mo2306a(i, dVar);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo2305a(int i, AbstractC2366n nVar, BaseDanmaku dVar, AndroidDisplayer.C5867a aVar, TextPaint textPaint) {
            Object obj;
            if (dVar != null && (obj = dVar.f19326e) != null && (obj instanceof ChatEntity)) {
                final ChatEntity chatEntity = (ChatEntity) obj;
                if (nVar instanceof C2367o) {
                    final C2367o oVar = (C2367o) nVar;
                    oVar.f6269b.setText(chatEntity.getMsgText());
                    oVar.f6269b.setBackground(ContextCompat.getDrawable(LivePusherInfoView.this.f6222b, chatEntity.getGuardType() == NumberUtils.string2int("3") ? R$drawable.fq_shape_danmu_guard_year_text_bg : R$drawable.fq_shape_danmu_guard_month_text_bg));
                    oVar.f6271d.setImageResource(chatEntity.getGuardType() == NumberUtils.string2int("3") ? R$drawable.fq_ic_guard_year_avatar_bg : R$drawable.fq_ic_guard_month_avatar_bg);
                    if (LivePusherInfoView.this.f6222b instanceof Activity) {
                        ((Activity) LivePusherInfoView.this.f6222b).runOnUiThread(new Runnable() { // from class: e.t.a.h.f.a.g0
                            @Override // java.lang.Runnable
                            public final void run() {
                                LivePusherInfoView.C2354b.this.m16214a(oVar, chatEntity);
                            }
                        });
                    }
                }
                if (nVar instanceof C2368p) {
                    final C2368p pVar = (C2368p) nVar;
                    pVar.f6272b.setTextColor(ContextCompat.getColor(LivePusherInfoView.this.f6222b, chatEntity.getNobilityType() == 7 ? R$color.fq_nobility_badge_7_open_tips : R$color.fq_text_white_color));
                    pVar.f6272b.setText(chatEntity.getMsgText());
                    pVar.f6273c.setBackgroundResource(AppUtils.getNobilityAvatarBgDrawableRes(chatEntity.getNobilityType()));
                    pVar.f6275e.setImageResource(AppUtils.getNobilityBadgeDrawableRes(chatEntity.getNobilityType()));
                    pVar.f6272b.setBackgroundResource(pVar.m16201c(chatEntity.getNobilityType()));
                    pVar.f6276f.setImageResource(pVar.m16207a(chatEntity.getNobilityType()));
                    pVar.f6277g.setImageResource(pVar.m16204b(chatEntity.getNobilityType()));
                    if (LivePusherInfoView.this.f6222b instanceof Activity) {
                        ((Activity) LivePusherInfoView.this.f6222b).runOnUiThread(new Runnable() { // from class: e.t.a.h.f.a.f0
                            @Override // java.lang.Runnable
                            public final void run() {
                                LivePusherInfoView.C2354b.this.m16213a(pVar, chatEntity);
                            }
                        });
                    }
                }
            }
        }

        /* renamed from: a */
        public /* synthetic */ void m16214a(C2367o oVar, ChatEntity chatEntity) {
            GlideUtils.loadAvatar(LivePusherInfoView.this.f6222b, oVar.f6270c, chatEntity.getUserAvatar(), R$drawable.fq_ic_placeholder_avatar);
        }

        /* renamed from: a */
        public /* synthetic */ void m16213a(C2368p pVar, ChatEntity chatEntity) {
            GlideUtils.loadAvatar(LivePusherInfoView.this.f6222b, pVar.f6274d, chatEntity.getUserAvatar(), R$drawable.fq_ic_placeholder_avatar);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r.ViewCacheStuffer, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r.BaseCacheStuffer
        /* renamed from: a */
        public void mo2304a(BaseDanmaku dVar) {
            super.mo2304a(dVar);
            if (dVar != null) {
                dVar.m2470a((Object) null);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LivePusherInfoView$n */
    /* loaded from: classes2.dex */
    public abstract class AbstractC2366n extends ViewCacheStuffer.AbstractC5869a {
        public AbstractC2366n(LivePusherInfoView livePusherInfoView, View view) {
            super(view);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r.ViewCacheStuffer.AbstractC5869a
        /* renamed from: a */
        public void mo2300a(int i, int i2) {
            try {
                super.mo2300a(i, i2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r.ViewCacheStuffer.AbstractC5869a
        /* renamed from: a */
        public void mo2299a(int i, int i2, int i3, int i4) {
            try {
                super.mo2299a(i, i2, i3, i4);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m16248b(Object obj) {
        this.f6199B = VipDialog.m14821a(this.f6223b0, this.f6229e0, this.f6225c0, this.f6254z);
        this.f6199B.show(this.f6252x);
    }

    /* renamed from: c */
    public /* synthetic */ void m16243c(Object obj) {
        OnLivePusherInfoCallback hVar = this.f6254z;
        if (hVar != null) {
            hVar.mo4255b(this.f6242n);
        }
    }

    /* renamed from: d */
    public /* synthetic */ void m16240d(Object obj) {
        OnLivePusherInfoCallback hVar = this.f6254z;
        if (hVar != null) {
            hVar.mo4254h(this.f6244p);
        }
    }

    /* renamed from: e */
    public /* synthetic */ void m16237e(Object obj) {
        OnLivePusherInfoCallback hVar = this.f6254z;
        if (hVar != null) {
            hVar.mo4284a(this.f6230f);
        }
    }

    /* renamed from: f */
    public /* synthetic */ void m16234f(Object obj) {
        OnLivePusherInfoCallback hVar = this.f6254z;
        if (hVar != null) {
            hVar.mo4278f(this.f6205H);
        }
    }

    /* renamed from: g */
    public /* synthetic */ void m16231g(Object obj) {
        OnLivePusherInfoCallback hVar = this.f6254z;
        if (hVar != null) {
            hVar.mo4281c(this.f6206I);
        }
    }

    /* renamed from: h */
    public /* synthetic */ void m16228h(Object obj) {
        OnLivePusherInfoCallback hVar = this.f6254z;
        if (hVar != null) {
            hVar.mo4280d(this.f6207J);
        }
    }

    /* renamed from: a */
    public final Guide m16261a(Component cVar, GuideBuilder.AbstractC2898b bVar) {
        GuideBuilder guideBuilder = new GuideBuilder();
        guideBuilder.m13908a(this.f6242n);
        guideBuilder.m13906a(cVar);
        guideBuilder.m13909a(BitmapFactory.decodeResource(getResources(), R$drawable.fq_ic_guide_frame));
        guideBuilder.m13905b(2);
        guideBuilder.m13910a(150);
        guideBuilder.m13907a(bVar);
        return guideBuilder.m13911a();
    }

    /* renamed from: j */
    public final void m16225j() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f6222b);
        linearLayoutManager.setOrientation(0);
        this.f6253y = new UserAvatarListAdapter(R$layout.fq_recycle_item_user_avatar);
        this.f6234h.setAdapter(this.f6253y);
        this.f6234h.setLayoutManager(linearLayoutManager);
        this.f6253y.bindToRecyclerView(this.f6234h);
        if (AppUtils.isEnableGuard()) {
            this.f6253y.addHeaderView(this.f6250v, -1, 0);
        }
        this.f6253y.setHeaderAndEmpty(true);
        this.f6253y.m16888a(new UserAvatarListAdapter.AbstractC2250b() { // from class: e.t.a.h.f.a.r0
            @Override // com.slzhibo.library.p018ui.adapter.UserAvatarListAdapter.AbstractC2250b
            /* renamed from: a */
            public final void mo3518a(UserEntity userEntity) {
                LivePusherInfoView.this.m16250b(userEntity);
            }
        });
    }

    /* renamed from: l */
    public void m16221l() {
        m16218n();
        DanmakuView danmakuView = this.f6249u;
        if (danmakuView != null) {
            danmakuView.setCallback(null);
            this.f6249u.mo14082p();
            this.f6249u = null;
        }
        if (this.f6254z != null) {
            this.f6254z = null;
        }
        SwipeAnimationController d0Var = this.f6235h0;
        if (d0Var != null) {
            d0Var.m1605a();
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m16250b(UserEntity userEntity) {
        OnLivePusherInfoCallback hVar = this.f6254z;
        if (hVar != null) {
            hVar.mo4282a(userEntity);
        }
    }

    /* renamed from: c */
    public void m16245c() {
        this.f6206I.setVisibility(8);
    }

    /* renamed from: d */
    public void m16242d() {
        this.f6209L.setVisibility(8);
        this.f6219V.setVisibility(4);
        this.f6215R.setVisibility(4);
    }

    /* renamed from: e */
    public void m16239e() {
        this.f6205H.setVisibility(8);
    }

    /* renamed from: f */
    public void m16236f() {
        this.f6208K.setVisibility(8);
    }

    /* renamed from: g */
    public void m16233g() {
        this.f6207J.setVisibility(8);
    }

    /* renamed from: h */
    public final void m16230h() {
        HashMap hashMap = new HashMap();
        hashMap.put(1, 3);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(1, true);
        hashMap2.put(5, true);
        this.f6249u = (DanmakuView) findViewById(R$id.sv_danmaku);
        this.f6251w = DanmakuContext.m14112h();
        this.f6251w.m14123a(true);
        DanmakuContext danmakuContext = this.f6251w;
        danmakuContext.m14119b(false);
        danmakuContext.m14117c(2.2f);
        danmakuContext.m14121b(1.2f);
        danmakuContext.m14126a(new C2354b(), (BaseCacheStuffer.AbstractC5868a) null);
        danmakuContext.m14120b(hashMap);
        danmakuContext.m14124a(hashMap2);
        this.f6249u.setCallback(new C2355c());
        this.f6249u.mo14083a(new C2356d(this), this.f6251w);
        this.f6249u.m14101b(false);
        this.f6249u.m14104a(false);
        this.f6249u.setOnDanmakuClickListener(new C2357e());
    }

    /* renamed from: b */
    public void m16252b() {
        DedicateTopDialog dedicateTopDialog = this.f6198A;
        if (dedicateTopDialog != null && dedicateTopDialog.isAdded()) {
            this.f6198A.dismiss();
        }
        VipDialog vipDialog = this.f6199B;
        if (vipDialog != null && vipDialog.isAdded()) {
            this.f6199B.dismiss();
        }
    }

    /* renamed from: b */
    public void m16251b(long j) {
        this.f6229e0 = j;
        this.f6246r.setText(AppUtils.formatLiveVipCount(this.f6229e0));
    }

    /* renamed from: a */
    public void m16268a(Activity activity) {
        this.f6237i0 = m16261a(new GuideRatingComponent(), new C2358f(this));
        this.f6237i0.m2140a(activity);
    }

    /* renamed from: b */
    public void m16246b(String str, String str2, List<BannerEntity> list) {
        this.f6245q.m16380b(str, str2, list);
    }

    /* renamed from: a */
    public void m16274a() {
        Guide eVar = this.f6237i0;
        if (eVar != null) {
            eVar.m2141a();
        }
    }

    /* renamed from: b */
    public void m16247b(String str) {
        GuardItemEntity guardItemEntity = this.f6221a0;
        if (guardItemEntity != null) {
            guardItemEntity.expGrade = str;
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m16257a(Object obj) {
        OnLivePusherInfoCallback hVar = this.f6254z;
        if (hVar != null) {
            hVar.mo4256a(this.f6221a0);
        }
    }

    /* renamed from: i */
    public /* synthetic */ void m16226i(Object obj) {
        OnLivePusherInfoCallback hVar = this.f6254z;
        if (hVar != null) {
            hVar.mo4279e(this.f6208K);
        }
    }

    /* renamed from: a */
    public void m16272a(int i, FragmentManager fragmentManager, OnLivePusherInfoCallback hVar) {
        this.f6225c0 = i;
        this.f6252x = fragmentManager;
        this.f6232g.setVisibility(AppUtils.isAudienceLiveType(this.f6225c0) ? 0 : 8);
        this.f6254z = hVar;
    }

    /* renamed from: a */
    public void m16265a(LiveItemEntity liveItemEntity, AnchorEntity anchorEntity, GuardItemEntity guardItemEntity) {
        if (liveItemEntity == null) {
            this.f6228e.setText(this.f6222b.getString(R$string.fq_top_contribution));
            return;
        }
        this.f6221a0 = guardItemEntity;
        this.f6223b0 = anchorEntity;
        this.f6227d0 = NumberUtils.string2long(liveItemEntity.anchorContribution);
        GuardItemEntity guardItemEntity2 = this.f6221a0;
        String str = anchorEntity.userId;
        guardItemEntity2.anchorId = str;
        guardItemEntity2.anchorGuardCount = liveItemEntity.anchorGuardCount;
        setFollowed(AppUtils.isAttentionAnchor(str));
        this.f6250v.m14489a(liveItemEntity.anchorGuardCount);
        GlideUtils.loadAvatar(this.f6222b, this.f6230f, anchorEntity.avatar);
        this.f6224c.setText(C5970b0.m1622a(anchorEntity.nickname, 6));
        m16251b(NumberUtils.string2long(liveItemEntity.vipCount));
        long j = this.f6227d0;
        if (j == -1) {
            this.f6228e.setText(this.f6222b.getString(R$string.fq_top_contribution));
            return;
        }
        if (j < 0) {
            this.f6227d0 = 0L;
        }
        this.f6228e.setText(NumberUtils.formatThreeNumStr(this.f6227d0));
    }

    /* renamed from: a */
    public void m16264a(UserEntity userEntity) {
        if (NumberUtils.string2int(userEntity.getExpGrade()) >= NumberUtils.string2int(SysConfigInfoManager.getInstance().getOnlineUserLevelFilter())) {
            Observable.m503a(this.f6253y.getData()).m484c(new C2362j(this, userEntity)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2361i());
        }
    }

    /* renamed from: k */
    public /* synthetic */ void m16222k(Object obj) {
        this.f6219V.setVisibility(4);
        SPUtils.m10252a().m10238b(ConstantUtils.NOTICE_GAME_KEY, false);
    }

    /* renamed from: a */
    public void m16255a(String str, String str2, String str3, int i, String str4) {
        Observable.m503a(this.f6253y.getData()).m484c(new C2364l(this, str, str2, str3, str4, i)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2363k());
    }

    /* renamed from: a */
    public void m16253a(List<UserEntity> list) {
        Observable.m503a(list).m484c(new C2353a(this)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2365m());
    }

    /* renamed from: a */
    public void m16254a(String str, String str2, List<BannerEntity> list) {
        this.f6245q.m16383a(str, str2, list);
    }

    /* renamed from: a */
    public void m16267a(ChatEntity chatEntity) {
        BaseDanmaku a;
        DanmakuContext danmakuContext = this.f6251w;
        if (danmakuContext != null && (a = danmakuContext.f8466o.m2351a(1)) != null && this.f6249u != null) {
            a.m2470a(chatEntity);
            a.f19335n = (byte) 1;
            a.m2465c(this.f6249u.getCurrentTime() + 1200);
            a.f19330i = 0;
            this.f6249u.m14102b(a);
        }
    }

    /* renamed from: a */
    public void m16273a(int i) {
        DanmakuView danmakuView = this.f6249u;
        if (danmakuView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) danmakuView.getLayoutParams();
            layoutParams.topMargin = i;
            this.f6249u.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    public final void m16269a(AnimatorSet animatorSet, RelativeLayout relativeLayout) {
        if (animatorSet != null) {
            animatorSet.cancel();
            animatorSet.removeAllListeners();
            relativeLayout.setVisibility(8);
        }
    }

    /* renamed from: a */
    public void m16266a(GuardItemEntity guardItemEntity) {
        GuardItemEntity guardItemEntity2;
        if (guardItemEntity != null && (guardItemEntity2 = this.f6221a0) != null) {
            String str = guardItemEntity.guardType;
            guardItemEntity2.userGuardType = str;
            guardItemEntity2.userGuardExpireTime = guardItemEntity.endTime;
            if (NumberUtils.string2int(str) == NumberUtils.string2int("1")) {
                this.f6221a0.isOpenWeekGuard = "1";
            }
        }
    }

    /* renamed from: a */
    public void m16256a(String str) {
        if (this.f6221a0 != null && !TextUtils.isEmpty(str)) {
            GuardItemEntity guardItemEntity = this.f6221a0;
            guardItemEntity.anchorGuardCount = str;
            this.f6250v.m14489a(guardItemEntity.anchorGuardCount);
        }
    }

    /* renamed from: a */
    public final void m16260a(final SwipeAnimationController d0Var) {
        final DanmakuTouchHelper a = DanmakuTouchHelper.m2231a(this.f6249u);
        this.f6249u.setOnTouchListener(new View.OnTouchListener() { // from class: e.t.a.h.f.a.v0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return LivePusherInfoView.m16258a(SwipeAnimationController.this, a, view, motionEvent);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m16258a(SwipeAnimationController d0Var, DanmakuTouchHelper aVar, View view, MotionEvent motionEvent) {
        boolean a = d0Var.m1604a(motionEvent);
        boolean a2 = aVar != null ? aVar.m2232a(motionEvent) : false;
        if (a || a2) {
        }
        return true;
    }
}
