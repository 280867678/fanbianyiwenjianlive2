package com.one.cucumber.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentStatePagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.flyco.tablayout.p170a.AbstractC5152b;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.C8770a;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.ChannelAvStarNewBean;
import com.one.cucumber.entity.ChannelBean;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.entity.DayRecommendBean;
import com.one.cucumber.entity.GridItem;
import com.one.cucumber.entity.Marquee;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.PayMovieListBean;
import com.one.cucumber.entity.event.GirlMovChangeEvent;
import com.one.cucumber.entity.event.JumpEvent;
import com.one.cucumber.entity.event.RefreshAttentionEvent;
import com.one.cucumber.entity.event.RefreshAttentionRedPointEvent;
import com.one.cucumber.entity.event.RefreshUploadVideosEvent;
import com.one.cucumber.entity.main.MovBean;
import com.one.cucumber.entity.notification.FansBean;
import com.one.cucumber.entity.rank.RankBeans;
import com.one.cucumber.main.RankActivity;
import com.one.cucumber.main.SlidingTabLayout;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.p292ui.avstar.AvClassifyActivity;
import com.one.cucumber.p292ui.main.DayRecommendActivity;
import com.one.cucumber.p292ui.main.MovieListByClsIdActivity;
import com.one.cucumber.p292ui.main.PayMovieListActivity;
import com.one.cucumber.p292ui.main.TabActivity;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.pay.vip.VipRechargeActivity;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.CommunityDetailActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.rank.RanksFragment;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10709n;
import com.one.cucumber.utils.C10714r;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.CommonRvUtils;
import com.one.cucumber.widget.MarqueeView;
import com.one.cucumber.widget.adapter.AvStarAdapter;
import com.one.cucumber.widget.adapter.GoodColumnAdapter;
import com.one.cucumber.widget.adapter.PayMovieAdapter;
import com.one.cucumber.widget.adapter.PayMovieTabAdapter;
import com.one.cucumber.widget.adapter.SmallAdapter;
import com.one.cucumber.widget.adapter.SquareAdapter;
import com.one.cucumber.widget.adapter.TodayRecommendAdapter;
import com.one.cucumber.widget.banner.MZBannerView;
import com.one.cucumber.widget.component.AttentionStateButton;
import com.one.cucumber.widget.component.ChangeRefreshView;
import com.one.cucumber.widget.component.VideoTagView;
import com.one.cucumber.widget.rank.GalleryLayoutManager;
import com.one.cucumber.widget.rank.ViewPagerLayoutManager;
import com.xiaomi.mipush.sdk.C16737c;
import com.zhihu.matisse.internal.p455a.C17393g;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.List;
import jp.wasabeef.glide.transformations.C19105b;
import jp.wasabeef.p490a.C19070a;

/* loaded from: classes4.dex */
public class CommonRvUtils {

    /* renamed from: A */
    public static final int f37017A = 118;

    /* renamed from: B */
    public static final int f37018B = 119;

    /* renamed from: C */
    public static final int f37019C = 120;

    /* renamed from: D */
    public static final int f37020D = 121;

    /* renamed from: E */
    public static final int f37021E = 122;

    /* renamed from: F */
    public static int f37022F = 0;

    /* renamed from: G */
    private static int f37023G = 0;

    /* renamed from: H */
    private static int f37024H = 0;

    /* renamed from: I */
    private static int f37025I = 0;

    /* renamed from: J */
    private static int f37026J = 0;

    /* renamed from: K */
    private static int f37027K = 0;

    /* renamed from: L */
    private static int f37028L = 0;

    /* renamed from: M */
    private static float f37029M = C10714r.m36109b();

    /* renamed from: N */
    private static Fragment f37030N = null;

    /* renamed from: O */
    private static boolean f37031O = false;

    /* renamed from: a */
    public static final int f37032a = 0;

    /* renamed from: b */
    public static final int f37033b = 1;

    /* renamed from: c */
    public static final int f37034c = 2;

    /* renamed from: d */
    public static final int f37035d = 3;

    /* renamed from: e */
    public static final int f37036e = 4;

    /* renamed from: f */
    public static final int f37037f = 5;

    /* renamed from: g */
    public static final int f37038g = 6;

    /* renamed from: h */
    public static final int f37039h = 7;

    /* renamed from: i */
    public static final int f37040i = 8;

    /* renamed from: j */
    public static final int f37041j = 80;

    /* renamed from: k */
    public static final int f37042k = 9;

    /* renamed from: l */
    public static final int f37043l = 11;

    /* renamed from: m */
    public static final int f37044m = 14;

    /* renamed from: n */
    public static final int f37045n = 12;

    /* renamed from: o */
    public static final int f37046o = 13;

    /* renamed from: p */
    public static final int f37047p = 10;

    /* renamed from: q */
    public static final int f37048q = 15;

    /* renamed from: r */
    public static final int f37049r = 16;

    /* renamed from: s */
    public static final int f37050s = 110;

    /* renamed from: t */
    public static final int f37051t = 111;

    /* renamed from: u */
    public static final int f37052u = 112;

    /* renamed from: v */
    public static final int f37053v = 113;

    /* renamed from: w */
    public static final int f37054w = 114;

    /* renamed from: x */
    public static final int f37055x = 115;

    /* renamed from: y */
    public static final int f37056y = 116;

    /* renamed from: z */
    public static final int f37057z = 117;

    /* renamed from: com.one.cucumber.widget.CommonRvUtils$b */
    /* loaded from: classes4.dex */
    public interface AbstractC10883b {
        /* renamed from: a */
        void mo35512a(int i);

        /* renamed from: a */
        void mo35511a(int i, int i2);

        /* renamed from: a */
        void mo35510a(ADBean aDBean);

        /* renamed from: a */
        void mo35509a(MovBean movBean, int i);

        /* renamed from: b */
        void mo35508b(int i, int i2);

        /* renamed from: b */
        void mo35507b(ADBean aDBean);
    }

    static {
        float f = f37029M;
        f37026J = (int) f;
        double d = f37026J;
        Double.isNaN(d);
        f37023G = (int) (d / 1.5d);
        f37027K = (int) (f / 2.0f);
        double d2 = f37027K;
        Double.isNaN(d2);
        f37024H = (int) (d2 * 0.67d);
        f37028L = (int) (f / 3.0f);
        double d3 = f37028L;
        Double.isNaN(d3);
        f37025I = (int) (d3 * 1.3d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m35554b(RecyclerView recyclerView, C11030d dVar) {
        int p = dVar.m34922p();
        if (!(p == 8 || p == 80)) {
            switch (p) {
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    m35553c(recyclerView, dVar);
                    return;
            }
        }
        m35555b(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m35555b(RecyclerView recyclerView) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        linearLayoutManager.setOrientation(0);
        recyclerView.setLayoutManager(linearLayoutManager);
    }

    /* renamed from: c */
    private static void m35553c(RecyclerView recyclerView, final C11030d dVar) {
        int p = dVar.m34922p();
        int i = 3;
        if (p != 0) {
            if (p != 1) {
                if (p != 2) {
                    if (p != 3) {
                        i = 1;
                    }
                }
            }
            GridLayoutManager gridLayoutManager = new GridLayoutManager(recyclerView.getContext(), i);
            recyclerView.setLayoutManager(gridLayoutManager);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.one.cucumber.widget.CommonRvUtils.1
                @Override // android.support.p022v7.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i2) {
                    int p2 = C11030d.this.m34922p();
                    return p2 != 0 ? (p2 == 1 && i2 == 0) ? 3 : 1 : i2 == 0 ? 2 : 1;
                }
            });
        }
        i = 2;
        GridLayoutManager gridLayoutManager2 = new GridLayoutManager(recyclerView.getContext(), i);
        recyclerView.setLayoutManager(gridLayoutManager2);
        gridLayoutManager2.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.one.cucumber.widget.CommonRvUtils.1
            @Override // android.support.p022v7.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i2) {
                int p2 = C11030d.this.m34922p();
                return p2 != 0 ? (p2 == 1 && i2 == 0) ? 3 : 1 : i2 == 0 ? 2 : 1;
            }
        });
    }

    /* renamed from: a */
    public static BaseQuickAdapter m35566a(Context context, RecyclerView recyclerView, List<C11030d> list) {
        return m35565a(context, recyclerView, list, (AbstractC10883b) null);
    }

    /* renamed from: a */
    public static MultipleItemQuickAdapter m35565a(Context context, RecyclerView recyclerView, List<C11030d> list, AbstractC10883b bVar) {
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        MultipleItemQuickAdapter multipleItemQuickAdapter = new MultipleItemQuickAdapter(list, bVar);
        recyclerView.setAdapter(multipleItemQuickAdapter);
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.widget.CommonRvUtils.2
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                super.onScrollStateChanged(recyclerView2, i);
                if (i == 0) {
                    if (CommonRvUtils.f37031O) {
                        try {
                            boolean unused = CommonRvUtils.f37031O = false;
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } else if (!CommonRvUtils.f37031O) {
                    boolean unused2 = CommonRvUtils.f37031O = true;
                }
            }
        });
        m35563a(recyclerView.getContext(), multipleItemQuickAdapter);
        return multipleItemQuickAdapter;
    }

    /* renamed from: a */
    public static MultipleItemQuickAdapter m35562a(Fragment fragment, RecyclerView recyclerView, List<C11030d> list, AbstractC10883b bVar) {
        f37030N = fragment;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        MultipleItemQuickAdapter multipleItemQuickAdapter = new MultipleItemQuickAdapter(list, bVar);
        recyclerView.setAdapter(multipleItemQuickAdapter);
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.widget.CommonRvUtils.3
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                super.onScrollStateChanged(recyclerView2, i);
                if (i == 0) {
                    if (CommonRvUtils.f37031O) {
                        try {
                            boolean unused = CommonRvUtils.f37031O = false;
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } else if (!CommonRvUtils.f37031O) {
                    boolean unused2 = CommonRvUtils.f37031O = true;
                }
            }
        });
        m35563a(recyclerView.getContext(), multipleItemQuickAdapter);
        return multipleItemQuickAdapter;
    }

    /* renamed from: a */
    private static void m35563a(final Context context, final MultipleItemQuickAdapter multipleItemQuickAdapter) {
        multipleItemQuickAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$A9gBriHF6He_MPezfDUC83FkS_c
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                CommonRvUtils.m35559a(CommonRvUtils.MultipleItemQuickAdapter.this, context, baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m35559a(MultipleItemQuickAdapter multipleItemQuickAdapter, Context context, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C11030d dVar = (C11030d) multipleItemQuickAdapter.getData().get(i);
        int id = view.getId();
        if (id == C8607R.C8610id.tv_more || id == C8607R.C8610id.iv_more) {
            switch (dVar.m34931h()) {
                case 112:
                    MovieListByClsIdActivity.m39382a(context, -1, dVar.m34925m());
                    break;
                case 113:
                    C8967c.m41225a(C8987b.C8990b.C8992b.C8993a.C8994a.f29668b);
                    RankActivity.m40920a(context, f37022F);
                    break;
                case 114:
                    TabActivity.m39238a(context, dVar.m34933g(), dVar.m34925m());
                    break;
                case 115:
                    if (dVar.m34942d() <= 0) {
                        NavActivity.m40358a(context, dVar.m34933g(), 1, dVar.m34925m(), 1);
                        break;
                    } else {
                        NavActivity.m40360a(context, dVar.m34933g(), dVar.m34942d(), 2, dVar.m34925m(), 1);
                        break;
                    }
                case 116:
                    C8967c.m41225a(C8987b.C8990b.C8992b.C8993a.C8994a.f29670d);
                    GridItem gridItem = new GridItem();
                    gridItem.setFilter(1);
                    gridItem.setNavid(0);
                    gridItem.setMovid(0);
                    gridItem.setNavCls(0);
                    gridItem.setClassId(0);
                    AvClassifyActivity.m40205a(context, gridItem);
                    break;
                case 117:
                    context.startActivity(new Intent(context, DayRecommendActivity.class));
                    break;
                case 118:
                    JumpEvent jumpEvent = new JumpEvent();
                    jumpEvent.type = 1;
                    EventBus.getDefault().post(jumpEvent);
                    break;
                case 119:
                    C8967c.m41225a(C8987b.C8990b.C8992b.C8993a.C8994a.f29669c);
                    context.startActivity(new Intent(context, PayMovieListActivity.class));
                    break;
                case 120:
                    C8967c.m41225a(C8987b.C8990b.C8992b.C8993a.C8994a.f29667a);
                    JumpEvent jumpEvent2 = new JumpEvent();
                    jumpEvent2.type = 1;
                    EventBus.getDefault().post(jumpEvent2);
                    break;
            }
            C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9089w.C9098i.f30053b, dVar.m34925m());
            C8967c.m41225a(C8987b.C8990b.f29659a + dVar.m34925m());
            if (multipleItemQuickAdapter.f37059a != null) {
                multipleItemQuickAdapter.f37059a.mo35511a(i, dVar.m34931h());
            }
        } else if (id == C8607R.C8610id.change_refresh_view) {
            if (multipleItemQuickAdapter.f37059a != null) {
                C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9089w.C9098i.f30054c, dVar.m34925m());
                multipleItemQuickAdapter.f37059a.mo35508b(i, dVar.m34931h());
                if (view instanceof ChangeRefreshView) {
                    ((ChangeRefreshView) view).m34993a();
                }
            }
        } else if (id == C8607R.C8610id.tv_change) {
            if (multipleItemQuickAdapter.f37059a != null) {
                C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9089w.C9098i.f30054c, dVar.m34925m());
                multipleItemQuickAdapter.f37059a.mo35508b(i, dVar.m34931h());
            }
        } else if (id == C8607R.C8610id.tv_vip) {
            VipRechargeActivity.m38389a(context);
        }
    }

    /* loaded from: classes4.dex */
    public static class MultipleItemQuickAdapter extends BaseMultiItemQuickAdapter<C11030d, BaseViewHolder> {

        /* renamed from: a */
        private AbstractC10883b f37059a;

        /* renamed from: b */
        private ArrayList<Fragment> f37060b;

        /* renamed from: c */
        private PayMovieAdapter f37061c;

        /* renamed from: d */
        private int f37062d;

        /* renamed from: e */
        private MZBannerView f37063e;

        /* renamed from: a */
        public void m35552a() {
            MZBannerView mZBannerView = this.f37063e;
            if (mZBannerView != null) {
                mZBannerView.m35046a();
            }
        }

        /* renamed from: b */
        public void m35535b() {
            MZBannerView mZBannerView = this.f37063e;
            if (mZBannerView != null) {
                mZBannerView.m35039b();
            }
        }

        /* renamed from: c */
        public void m35529c() {
            this.f37061c = null;
        }

        public MultipleItemQuickAdapter(List list, AbstractC10883b bVar) {
            super(list);
            this.f37059a = bVar;
            addItemType(14, C8607R.C8611layout.fragment_custom_recycler_view);
            addItemType(13, C8607R.C8611layout.fragment_custom_recycler_view);
            addItemType(12, C8607R.C8611layout.fragment_rank_recycler_view);
            addItemType(11, C8607R.C8611layout.fragment_custom_recycler_view);
            addItemType(8, C8607R.C8611layout.fragment_pay_recycler_view);
            addItemType(80, C8607R.C8611layout.fragment_pay_tab_recycler_view);
            addItemType(9, C8607R.C8611layout.fragment_avstar_recycler_view);
            addItemType(4, C8607R.C8611layout.fragment_custom_recycler_view);
            addItemType(5, C8607R.C8611layout.fragment_small_recycler_view);
            addItemType(6, C8607R.C8611layout.main_ad_layout);
            addItemType(7, C8607R.C8611layout.layout_banner);
            addItemType(10, C8607R.C8611layout.layout_image);
            addItemType(15, C8607R.C8611layout.layout_announcement);
            addItemType(16, C8607R.C8611layout.layout_banner_bottom);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(final BaseViewHolder baseViewHolder, final C11030d dVar) {
            PayMovieListBean payMovieListBean;
            final List o = dVar.m34923o();
            ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img);
            int itemViewType = baseViewHolder.getItemViewType();
            if (itemViewType != 80) {
                switch (itemViewType) {
                    case 4:
                    case 5:
                    case 8:
                    case 9:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                        break;
                    case 6:
                        final ADBean aDBean = (ADBean) dVar.m34923o().get(0);
                        baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$1G5zfFAlLYZwhHNV86We2EL_Ybs
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                CommonRvUtils.MultipleItemQuickAdapter.this.m35533b(aDBean, view);
                            }
                        });
                        C8930b.m41340a((ImageView) baseViewHolder.itemView.findViewById(C8607R.C8610id.ad_image), aDBean.getThumbnail(), C8930b.m41352a((int) C10714r.m36114a(4.0f)));
                        ((TextView) baseViewHolder.itemView.findViewById(C8607R.C8610id.ad_text)).setText(aDBean.getAdName());
                        ((TextView) baseViewHolder.itemView.findViewById(C8607R.C8610id.tv_des)).setText(aDBean.getAdDesc());
                        if (!TextUtils.isEmpty(aDBean.getTag())) {
                            String[] split = aDBean.getTag().split(C16737c.f52602r);
                            if (aDBean.getTag() == null || split.length == 0) {
                                baseViewHolder.setText(C8607R.C8610id.tv_tag1, "");
                                baseViewHolder.setText(C8607R.C8610id.tv_tag2, "");
                                baseViewHolder.setText(C8607R.C8610id.tv_tag3, "");
                                baseViewHolder.setVisible(C8607R.C8610id.tv_tag1, false);
                                baseViewHolder.setVisible(C8607R.C8610id.tv_tag2, false);
                                baseViewHolder.setVisible(C8607R.C8610id.tv_tag3, false);
                                return;
                            } else if (split.length == 1) {
                                baseViewHolder.setText(C8607R.C8610id.tv_tag1, split[0]);
                                baseViewHolder.setVisible(C8607R.C8610id.tv_tag1, true);
                                return;
                            } else if (split.length == 2) {
                                baseViewHolder.setText(C8607R.C8610id.tv_tag1, split[0]);
                                baseViewHolder.setText(C8607R.C8610id.tv_tag2, split[1]);
                                baseViewHolder.setVisible(C8607R.C8610id.tv_tag1, true);
                                baseViewHolder.setVisible(C8607R.C8610id.tv_tag2, true);
                                return;
                            } else {
                                baseViewHolder.setText(C8607R.C8610id.tv_tag1, split[0]);
                                baseViewHolder.setText(C8607R.C8610id.tv_tag2, split[1]);
                                baseViewHolder.setText(C8607R.C8610id.tv_tag3, split[2]);
                                baseViewHolder.setVisible(C8607R.C8610id.tv_tag1, true);
                                baseViewHolder.setVisible(C8607R.C8610id.tv_tag2, true);
                                baseViewHolder.setVisible(C8607R.C8610id.tv_tag3, true);
                                return;
                            }
                        } else {
                            return;
                        }
                    case 7:
                        MZBannerView mZBannerView = (MZBannerView) baseViewHolder.itemView.findViewById(C8607R.C8610id.banner_normal);
                        this.f37063e = mZBannerView;
                        final TextView textView = (TextView) baseViewHolder.itemView.findViewById(C8607R.C8610id.tv_name);
                        boolean q = dVar.m34921q();
                        textView.setVisibility(q ? 8 : 0);
                        mZBannerView.setBannerPageClickListener(new MZBannerView.AbstractC11016a() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$bSO44U90n5Z2eSozXtL4NQ-MIHc
                            @Override // com.one.cucumber.widget.banner.MZBannerView.AbstractC11016a
                            public final void onPageClick(View view, int i) {
                                CommonRvUtils.MultipleItemQuickAdapter.this.m35541a(dVar, view, i);
                            }
                        });
                        mZBannerView.setIndicatorAlign(q ? MZBannerView.IndicatorAlign.CENTER : MZBannerView.IndicatorAlign.RIGHT);
                        mZBannerView.setIndicatorPadding(0, 0, 60, 0);
                        mZBannerView.setIndicatorRes(C8607R.C8609drawable.shape_indicator_unselected, C8607R.C8609drawable.shape_indicator_selected);
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < o.size(); i++) {
                            arrayList.add(((ADBean) o.get(i)).getThumbnail());
                        }
                        if (arrayList.size() == 0) {
                            mZBannerView.setVisibility(8);
                            return;
                        }
                        mZBannerView.setVisibility(0);
                        mZBannerView.setPages(arrayList, C10841xf0c1ec9c.INSTANCE);
                        mZBannerView.m35046a();
                        textView.setAlpha(1.0f);
                        textView.setText(((ADBean) o.get(0)).getAdName());
                        mZBannerView.addPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.widget.CommonRvUtils.MultipleItemQuickAdapter.7
                            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                            public void onPageScrollStateChanged(int i2) {
                            }

                            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                            public void onPageSelected(int i2) {
                            }

                            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                            public void onPageScrolled(int i2, float f, int i3) {
                                if (i2 == MultipleItemQuickAdapter.this.f37062d) {
                                    textView.setAlpha(1.0f - f);
                                } else {
                                    textView.setAlpha(1.0f);
                                    textView.setText(((ADBean) o.get(i2)).getAdName());
                                }
                                MultipleItemQuickAdapter.this.f37062d = i2;
                            }
                        });
                        return;
                    case 10:
                        ImageView imageView2 = (ImageView) baseViewHolder.itemView.findViewById(C8607R.C8610id.iv_img);
                        if (dVar.m34923o() == null) {
                            imageView2.setImageResource(C8607R.C8609drawable.img_home_promote);
                            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$yZ5ch0Xp3kRt73HOH5lWIJ7nZm4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    CommonRvUtils.MultipleItemQuickAdapter.this.m35551a(view);
                                }
                            });
                            return;
                        }
                        final ADBean b = C10606a.m36722b((ArrayList) dVar.m34923o());
                        if (b != null) {
                            C8930b.m41340a(imageView2, b.getThumbnail(), C8930b.m41352a(10));
                            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$Uz4BZ-epluO6dC-7wLIVaDVcWz4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    CommonRvUtils.MultipleItemQuickAdapter.this.m35545a(b, view);
                                }
                            });
                            return;
                        }
                        return;
                    case 15:
                        MarqueeView marqueeView = (MarqueeView) baseViewHolder.itemView.findViewById(C8607R.C8610id.marqueeView1);
                        ((ImageView) baseViewHolder.itemView.findViewById(C8607R.C8610id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$LmRssreRfM70I-LE34DVLRqzXZc
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                CommonRvUtils.MultipleItemQuickAdapter.this.m35547a(baseViewHolder, view);
                            }
                        });
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < o.size(); i2++) {
                            arrayList2.add((Marquee) o.get(i2));
                        }
                        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
                        linearLayoutManager.setOrientation(0);
                        marqueeView.setLayoutManager(linearLayoutManager);
                        marqueeView.setAdapter(new MarqueeView.InnerAdapter(this.mContext, arrayList2));
                        return;
                    case 16:
                        ImageView imageView3 = (ImageView) baseViewHolder.itemView.findViewById(C8607R.C8610id.iv_banner_bottom);
                        if (imageView3 != null) {
                            if (dVar.m34933g() == -1) {
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView3.getLayoutParams();
                                marginLayoutParams.topMargin = (int) C17393g.m18468a(this.mContext, 10.0f);
                                imageView3.setLayoutParams(marginLayoutParams);
                            }
                            final ADBean aDBean2 = (ADBean) dVar.m34923o().get(0);
                            C8930b.m41340a(imageView3, aDBean2.getThumbnail(), C8930b.m41352a(10));
                            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.CommonRvUtils.MultipleItemQuickAdapter.8
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    C10606a.m36735a(view.getContext(), aDBean2);
                                }
                            });
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
            baseViewHolder.setGone(C8607R.C8610id.layout_header, dVar.m34928j());
            baseViewHolder.setGone(C8607R.C8610id.layout_footer, dVar.m34927k());
            baseViewHolder.setGone(C8607R.C8610id.iv_more, dVar.m34926l());
            baseViewHolder.setGone(C8607R.C8610id.tv_more, dVar.m34926l());
            baseViewHolder.addOnClickListener(C8607R.C8610id.tv_more);
            baseViewHolder.addOnClickListener(C8607R.C8610id.iv_more);
            baseViewHolder.addOnClickListener(C8607R.C8610id.change_refresh_view);
            baseViewHolder.addOnClickListener(C8607R.C8610id.tv_change);
            baseViewHolder.addOnClickListener(C8607R.C8610id.tv_vip);
            baseViewHolder.setText(C8607R.C8610id.tv_title, dVar.m34925m());
            baseViewHolder.setText(C8607R.C8610id.tv_more, dVar.m34950b());
            final RecyclerView recyclerView = (RecyclerView) baseViewHolder.itemView.findViewById(C8607R.C8610id.recyclerview);
            int itemViewType2 = baseViewHolder.getItemViewType();
            if (itemViewType2 == 4) {
                for (int i3 = 0; i3 < o.size(); i3++) {
                    MovBean movBean = (MovBean) o.get(i3);
                    if (movBean.getItemType() != 111) {
                        movBean.setItemType(110);
                    }
                }
                if (dVar.m34922p() == 12 || dVar.m34922p() == 13) {
                    o.add(new MovBean(111));
                }
                BaseQuickAdapter baseQuickAdapter = recyclerView.getAdapter() != null ? (BaseQuickAdapter) recyclerView.getAdapter() : null;
                if (recyclerView.getAdapter() == null) {
                    C10882a aVar = new C10882a(o, this.f37059a, dVar.m34922p());
                    recyclerView.setAdapter(aVar);
                    aVar.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$rNRhImJfsHcfxQ5uvbNNhFgumME
                        @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                        public final void onItemClick(BaseQuickAdapter baseQuickAdapter2, View view, int i4) {
                            CommonRvUtils.MultipleItemQuickAdapter.this.m35530b(dVar, baseViewHolder, baseQuickAdapter2, view, i4);
                        }
                    });
                } else {
                    baseQuickAdapter.setNewData(o);
                }
                CommonRvUtils.m35554b(recyclerView, dVar);
            } else if (itemViewType2 == 5) {
                for (int i4 = 0; i4 < o.size(); i4++) {
                    MovBean movBean2 = (MovBean) o.get(i4);
                    if (movBean2.getItemType() != 111) {
                        movBean2.setItemType(110);
                    }
                }
                BaseQuickAdapter baseQuickAdapter2 = recyclerView.getAdapter() != null ? (BaseQuickAdapter) recyclerView.getAdapter() : null;
                if (recyclerView.getAdapter() == null) {
                    SmallAdapter smallAdapter = new SmallAdapter(o);
                    recyclerView.setAdapter(smallAdapter);
                    smallAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$onrSnRJwvYm-tzMCH4abReUZMmc
                        @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                        public final void onItemClick(BaseQuickAdapter baseQuickAdapter3, View view, int i5) {
                            CommonRvUtils.MultipleItemQuickAdapter.this.m35539a(dVar, baseViewHolder, baseQuickAdapter3, view, i5);
                        }
                    });
                } else {
                    baseQuickAdapter2.setNewData(o);
                }
                CommonRvUtils.m35554b(recyclerView, dVar);
            } else if (itemViewType2 == 8) {
                for (int i5 = 0; i5 < o.size(); i5++) {
                    PayMovieListBean payMovieListBean2 = (PayMovieListBean) o.get(i5);
                    if (payMovieListBean2.getItemType() != 111) {
                        payMovieListBean2.setItemType(110);
                    }
                }
                PayMovieAdapter payMovieAdapter = this.f37061c;
                if (payMovieAdapter == null) {
                    this.f37061c = new PayMovieAdapter(o);
                    final int[] iArr = {-1};
                    this.f37061c.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$-9yeOsHykhs75GNfOrMpFSnKcDc
                        @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                        public final void onItemClick(BaseQuickAdapter baseQuickAdapter3, View view, int i6) {
                            CommonRvUtils.MultipleItemQuickAdapter.this.m35527c(dVar, baseQuickAdapter3, view, i6);
                        }
                    });
                    GalleryLayoutManager galleryLayoutManager = new GalleryLayoutManager(this.mContext, (int) C17393g.m18468a(this.mContext, 10.0f));
                    galleryLayoutManager.m34677a(new ViewPagerLayoutManager.AbstractC11102b() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$mnsbqb5dKc2DowgkjYukOes7NEw
                        @Override // com.one.cucumber.widget.rank.ViewPagerLayoutManager.AbstractC11102b
                        public final void onScroll(int i6, float f) {
                            CommonRvUtils.MultipleItemQuickAdapter.this.m35537a(iArr, baseViewHolder, o, recyclerView, i6, f);
                        }
                    });
                    recyclerView.setLayoutManager(galleryLayoutManager);
                    recyclerView.setAdapter(this.f37061c);
                    if (o.size() > 0 && (payMovieListBean = (PayMovieListBean) o.get(0)) != null) {
                        baseViewHolder.setText(C8607R.C8610id.tv_username, payMovieListBean.getNickName());
                        int i6 = C8607R.C8610id.tv_fans;
                        baseViewHolder.setText(i6, C10709n.m36136a(C10709n.f36361c, payMovieListBean.getFansNum() + "", this.mContext.getString(C8607R.string.fans_number)));
                        m35550a(baseViewHolder.getView(C8607R.C8610id.tv_attention), payMovieListBean.isHasAtten());
                        C8930b.m41335b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), payMovieListBean.getCover(), new RequestOptions().transform(new CenterCrop()).transform(new C19105b()));
                        ((UserBadgeView) baseViewHolder.getView(C8607R.C8610id.view_badge)).m35142a(payMovieListBean);
                    }
                } else {
                    payMovieAdapter.setNewData(o);
                }
            } else if (itemViewType2 == 9) {
                AvStarAdapter avStarAdapter = new AvStarAdapter(o);
                recyclerView.setAdapter(avStarAdapter);
                recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
                avStarAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$sg7TT4xFI9XssfIRUGwt19q8Q-Q
                    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                    public final void onItemClick(BaseQuickAdapter baseQuickAdapter3, View view, int i7) {
                        CommonRvUtils.MultipleItemQuickAdapter.this.m35538a(o, baseQuickAdapter3, view, i7);
                    }
                });
            } else if (itemViewType2 != 80) {
                switch (itemViewType2) {
                    case 11:
                        for (int i7 = 0; i7 < o.size(); i7++) {
                            DayRecommendBean dayRecommendBean = (DayRecommendBean) o.get(i7);
                            if (dayRecommendBean.getItemType() != 111) {
                                dayRecommendBean.setItemType(110);
                            }
                        }
                        if (((DayRecommendBean) o.get(o.size() - 1)).getItemType() != 111) {
                            DayRecommendBean dayRecommendBean2 = new DayRecommendBean();
                            dayRecommendBean2.setItemType(111);
                            o.add(dayRecommendBean2);
                        }
                        TodayRecommendAdapter todayRecommendAdapter = new TodayRecommendAdapter(o);
                        recyclerView.setAdapter(todayRecommendAdapter);
                        todayRecommendAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$vp_UhQH2xhU5u3rovMMTrgZqoZo
                            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                            public final void onItemClick(BaseQuickAdapter baseQuickAdapter3, View view, int i8) {
                                CommonRvUtils.MultipleItemQuickAdapter.this.m35524d(dVar, baseQuickAdapter3, view, i8);
                            }
                        });
                        CommonRvUtils.m35555b(recyclerView);
                        break;
                    case 12:
                        if (this.f37060b == null) {
                            this.f37060b = new ArrayList<>();
                            RankBeans rankBeans = (RankBeans) o.get(0);
                            this.f37060b.add(RanksFragment.m40637a(rankBeans.getViewResult(), 2));
                            this.f37060b.add(RanksFragment.m40637a(rankBeans.getHotsearchResult(), 3));
                            this.f37060b.add(RanksFragment.m40637a(rankBeans.getActorsResult(), 5));
                            final ArrayList arrayList3 = new ArrayList();
                            arrayList3.add("观影榜");
                            arrayList3.add("热搜榜");
                            arrayList3.add("女优榜");
                            SlidingTabLayout slidingTabLayout = (SlidingTabLayout) baseViewHolder.itemView.findViewById(C8607R.C8610id.st_tab);
                            ViewPager viewPager = (ViewPager) baseViewHolder.itemView.findViewById(C8607R.C8610id.vp_content);
                            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.widget.CommonRvUtils.MultipleItemQuickAdapter.1
                                @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
                                public void onScrollStateChanged(RecyclerView recyclerView2, int i8) {
                                    super.onScrollStateChanged(recyclerView2, i8);
                                }
                            });
                            viewPager.setAdapter(new FragmentStatePagerAdapter(CommonRvUtils.f37030N.getChildFragmentManager()) { // from class: com.one.cucumber.widget.CommonRvUtils.MultipleItemQuickAdapter.2
                                @Override // android.support.p019v4.app.FragmentStatePagerAdapter
                                public Fragment getItem(int i8) {
                                    return (Fragment) MultipleItemQuickAdapter.this.f37060b.get(i8);
                                }

                                @Override // android.support.p019v4.view.PagerAdapter
                                public int getCount() {
                                    return MultipleItemQuickAdapter.this.f37060b.size();
                                }

                                @Override // android.support.p019v4.view.PagerAdapter
                                @AbstractC0209ag
                                public CharSequence getPageTitle(int i8) {
                                    return (CharSequence) arrayList3.get(i8);
                                }
                            });
                            slidingTabLayout.setViewPager(viewPager);
                            slidingTabLayout.setOnTabSelectListener(new AbstractC5152b() { // from class: com.one.cucumber.widget.CommonRvUtils.MultipleItemQuickAdapter.3
                                @Override // com.flyco.tablayout.p170a.AbstractC5152b
                                /* renamed from: a */
                                public void mo35517a(int i8) {
                                    CommonRvUtils.f37022F = i8;
                                }

                                @Override // com.flyco.tablayout.p170a.AbstractC5152b
                                /* renamed from: b */
                                public void mo35516b(int i8) {
                                    CommonRvUtils.f37022F = i8;
                                }
                            });
                            viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.widget.CommonRvUtils.MultipleItemQuickAdapter.4
                                @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                                public void onPageScrollStateChanged(int i8) {
                                }

                                @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                                public void onPageScrolled(int i8, float f, int i9) {
                                }

                                @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                                public void onPageSelected(int i8) {
                                    CommonRvUtils.f37022F = i8;
                                }
                            });
                            viewPager.setOffscreenPageLimit(this.f37060b.size());
                            slidingTabLayout.setCurrentTab(0);
                            break;
                        }
                        break;
                    case 13:
                        for (int i8 = 0; i8 < o.size(); i8++) {
                            ChannelBean channelBean = (ChannelBean) o.get(i8);
                            if (channelBean.getItemType() != 111) {
                                channelBean.setItemType(110);
                            }
                        }
                        if (((ChannelBean) o.get(o.size() - 1)).getItemType() != 111) {
                            ChannelBean channelBean2 = new ChannelBean();
                            channelBean2.setItemType(111);
                            o.add(channelBean2);
                        }
                        GoodColumnAdapter goodColumnAdapter = new GoodColumnAdapter(o);
                        recyclerView.setAdapter(goodColumnAdapter);
                        goodColumnAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$YFviEel4etAmbTWhYMp-yCLgP_4
                            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                            public final void onItemClick(BaseQuickAdapter baseQuickAdapter3, View view, int i9) {
                                CommonRvUtils.MultipleItemQuickAdapter.this.m35522e(dVar, baseQuickAdapter3, view, i9);
                            }
                        });
                        CommonRvUtils.m35555b(recyclerView);
                        break;
                    case 14:
                        for (int i9 = 0; i9 < o.size(); i9++) {
                            CommunityBean communityBean = (CommunityBean) o.get(i9);
                            if (communityBean.getItemType() != 111) {
                                communityBean.setItemType(110);
                            }
                        }
                        SquareAdapter squareAdapter = (SquareAdapter) recyclerView.getAdapter();
                        if (squareAdapter == null) {
                            SquareAdapter squareAdapter2 = new SquareAdapter(o);
                            squareAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$y7nbVTDEPnXDKdiZBYa-nUloVLk
                                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                                public final void onItemClick(BaseQuickAdapter baseQuickAdapter3, View view, int i10) {
                                    CommonRvUtils.MultipleItemQuickAdapter.this.m35540a(dVar, baseQuickAdapter3, view, i10);
                                }
                            });
                            squareAdapter2.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$GSN-rZasfy-cUf-nhymW1cd-y0w
                                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
                                public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter3, View view, int i10) {
                                    CommonRvUtils.MultipleItemQuickAdapter.this.m35548a(baseQuickAdapter3, view, i10);
                                }
                            });
                            recyclerView.setAdapter(squareAdapter2);
                            CommonRvUtils.m35555b(recyclerView);
                            break;
                        } else {
                            squareAdapter.setNewData(o);
                            break;
                        }
                }
            } else {
                for (int i10 = 0; i10 < o.size(); i10++) {
                    MovBean movBean3 = (MovBean) o.get(i10);
                    if (movBean3.getItemType() != 111) {
                        movBean3.setItemType(110);
                    }
                }
                PayMovieTabAdapter payMovieTabAdapter = (PayMovieTabAdapter) recyclerView.getAdapter();
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (payMovieTabAdapter == null) {
                    final PayMovieTabAdapter payMovieTabAdapter2 = new PayMovieTabAdapter(o);
                    recyclerView.setAdapter(payMovieTabAdapter2);
                    final int[] iArr2 = {-1};
                    payMovieTabAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$22tmBzOVe6OJqKya4RA6EmAoVXo
                        @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                        public final void onItemClick(BaseQuickAdapter baseQuickAdapter3, View view, int i11) {
                            CommonRvUtils.MultipleItemQuickAdapter.this.m35531b(dVar, baseQuickAdapter3, view, i11);
                        }
                    });
                    GalleryLayoutManager galleryLayoutManager2 = new GalleryLayoutManager(this.mContext, (int) C17393g.m18468a(this.mContext, 10.0f));
                    galleryLayoutManager2.m34677a(new ViewPagerLayoutManager.AbstractC11102b() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$cDRqb1m0J9RpyHWss8L3jK7ev9s
                        @Override // com.one.cucumber.widget.rank.ViewPagerLayoutManager.AbstractC11102b
                        public final void onScroll(int i11, float f) {
                            CommonRvUtils.MultipleItemQuickAdapter.this.m35536a(iArr2, baseViewHolder, o, payMovieTabAdapter2, recyclerView, i11, f);
                        }
                    });
                    recyclerView.setLayoutManager(galleryLayoutManager2);
                } else {
                    payMovieTabAdapter.setNewData(o);
                }
                if (o != null && o.size() > 0) {
                    if (layoutManager instanceof GalleryLayoutManager) {
                        layoutManager.scrollToPosition(0);
                    }
                    MovBean movBean4 = (MovBean) o.get(0);
                    if (movBean4 != null) {
                        C8930b.m41335b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), movBean4.getCover(), new RequestOptions().transform(new CenterCrop()).transform(new C19105b()));
                    }
                }
            }
            recyclerView.setFocusableInTouchMode(false);
            recyclerView.requestFocus();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m35538a(List list, BaseQuickAdapter baseQuickAdapter, View view, int i) {
            C8967c.m41225a(C8987b.C8990b.C8992b.C8993a.C8994a.f29670d);
            ChannelAvStarNewBean.ActorsBean actorsBean = (ChannelAvStarNewBean.ActorsBean) list.get(i);
            UserSpaceActivity.m38662a(this.mContext, actorsBean.getMyInviteCode());
            C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9035af.f29794a, actorsBean.getId() + actorsBean.getNameCn());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ void m35530b(C11030d dVar, BaseViewHolder baseViewHolder, BaseQuickAdapter baseQuickAdapter, View view, int i) {
            MovBean movBean = (MovBean) baseQuickAdapter.getData().get(i);
            if (movBean.getItemType() == 110) {
                C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9089w.C9098i.f30056e, dVar.m34925m(), movBean.getId() + C10724x.m35987d(movBean.getName()));
                C8967c.m41225a(C8987b.C8990b.f29659a + dVar.m34925m());
                VideoPlayActivity.m37181a(this.mContext, movBean.getId(), movBean.getMovName(), movBean.getAddress());
                AbstractC10883b bVar = this.f37059a;
                if (bVar != null) {
                    bVar.mo35509a(movBean, baseViewHolder.getAdapterPosition());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public /* synthetic */ void m35522e(C11030d dVar, BaseQuickAdapter baseQuickAdapter, View view, int i) {
            ChannelBean channelBean = (ChannelBean) dVar.m34923o().get(i);
            int itemType = channelBean.getItemType();
            if (itemType == 110) {
                C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9089w.C9098i.f30056e, dVar.m34925m(), channelBean.getId() + C10724x.m35987d(channelBean.getName()));
                C8967c.m41225a(C8987b.C8990b.f29659a + dVar.m34925m());
                ArrayList arrayList = new ArrayList();
                arrayList.add(channelBean.getCover());
                CommunityDetailActivity.m37706a(this.mContext, channelBean.getId(), 2, arrayList);
            } else if (itemType == 111) {
                JumpEvent jumpEvent = new JumpEvent();
                jumpEvent.type = 1;
                EventBus.getDefault().post(jumpEvent);
                C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9089w.C9098i.f30053b, dVar.m34925m());
                C8967c.m41225a(C8987b.C8990b.f29659a + dVar.m34925m());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public /* synthetic */ void m35524d(C11030d dVar, BaseQuickAdapter baseQuickAdapter, View view, int i) {
            DayRecommendBean dayRecommendBean = (DayRecommendBean) dVar.m34923o().get(i);
            int itemType = dayRecommendBean.getItemType();
            if (itemType == 110) {
                C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9089w.C9098i.f30056e, dVar.m34925m(), dayRecommendBean.getId() + C10724x.m35987d(dayRecommendBean.getMovName()));
                C8967c.m41225a(C8987b.C8990b.f29659a + dVar.m34925m());
                VideoPlayActivity.m37181a(this.mContext, dayRecommendBean.getMovId(), dayRecommendBean.getMovName(), dayRecommendBean.getAddress());
            } else if (itemType == 111) {
                this.mContext.startActivity(new Intent(this.mContext, DayRecommendActivity.class));
                C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9089w.C9098i.f30053b, dVar.m34925m());
                C8967c.m41225a(C8987b.C8990b.f29659a + dVar.m34925m());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public /* synthetic */ void m35527c(C11030d dVar, BaseQuickAdapter baseQuickAdapter, View view, int i) {
            PayMovieListBean payMovieListBean = (PayMovieListBean) dVar.m34923o().get(i);
            int itemType = payMovieListBean.getItemType();
            if (itemType == 110) {
                C8967c.m41225a(C8987b.C8990b.C8992b.C8993a.C8994a.f29669c);
                C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9089w.C9098i.f30056e, dVar.m34925m(), payMovieListBean.getMovId() + C10724x.m35987d(payMovieListBean.getMovName()));
                if (payMovieListBean.getMovType() == 1) {
                    VideoPlayActivity.m37181a(this.mContext, payMovieListBean.getMovId(), payMovieListBean.getMovName(), payMovieListBean.getAddress());
                    return;
                }
                ArrayList arrayList = new ArrayList();
                MyVideoBean myVideoBean = new MyVideoBean();
                myVideoBean.setUploadIcon(payMovieListBean.getIcon());
                myVideoBean.setUploadInviteCode(payMovieListBean.getMyInviteCode());
                myVideoBean.setUploadName(payMovieListBean.getNickName());
                myVideoBean.setState(payMovieListBean.isHasAtten() ? 1 : 0);
                myVideoBean.setAddress(payMovieListBean.getAddress());
                myVideoBean.setMovName(payMovieListBean.getMovName());
                myVideoBean.setCover(payMovieListBean.getCover());
                myVideoBean.setFavorCnt(payMovieListBean.getFansNum());
                myVideoBean.setHasFavor(payMovieListBean.isHasFavor());
                myVideoBean.setCommentCnt(0);
                myVideoBean.setMovDesc(payMovieListBean.getMovName());
                myVideoBean.setMovId(payMovieListBean.getMovId());
                myVideoBean.setTag(payMovieListBean.getTag());
                arrayList.add(myVideoBean);
                ShortVideoSecondLevelActivity.m37396a(this.mContext, payMovieListBean.getMyInviteCode(), arrayList, 0, false, 1, myVideoBean);
            } else if (itemType == 111) {
                C8967c.m41225a(C8987b.C8990b.C8992b.C8993a.C8994a.f29669c);
                C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9089w.C9098i.f30053b, dVar.m34925m());
                this.mContext.startActivity(new Intent(this.mContext, PayMovieListActivity.class));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m35537a(int[] iArr, BaseViewHolder baseViewHolder, List list, RecyclerView recyclerView, int i, float f) {
            if (i == iArr[0]) {
                baseViewHolder.setAlpha(C8607R.C8610id.layout_pay_item, f);
                return;
            }
            iArr[0] = i;
            final PayMovieListBean payMovieListBean = (PayMovieListBean) list.get(i);
            C8930b.m41342a((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_head), payMovieListBean.getIcon());
            baseViewHolder.setText(C8607R.C8610id.tv_name, payMovieListBean.getMovName());
            baseViewHolder.setText(C8607R.C8610id.tv_username, payMovieListBean.getNickName());
            int i2 = C8607R.C8610id.tv_fans;
            baseViewHolder.setText(i2, C10709n.m36136a(C10709n.f36361c, payMovieListBean.getFansNum() + "", this.mContext.getString(C8607R.string.fans_number)));
            final ImageView imageView = (ImageView) this.f37061c.getViewByPosition(recyclerView, i, C8607R.C8610id.iv_img);
            final ImageView imageView2 = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img);
            baseViewHolder.getView(C8607R.C8610id.iv_img).postDelayed(new Runnable() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$dwkVI47KlIDwZs6tmJacRfebULM
                @Override // java.lang.Runnable
                public final void run() {
                    CommonRvUtils.MultipleItemQuickAdapter.this.m35534b(imageView, imageView2);
                }
            }, 100L);
            m35550a(baseViewHolder.getView(C8607R.C8610id.tv_attention), payMovieListBean.isHasAtten());
            baseViewHolder.getView(C8607R.C8610id.tv_attention).setOnClickListener(new View$OnClickListenerC108785(payMovieListBean, baseViewHolder));
            baseViewHolder.getView(C8607R.C8610id.iv_head).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.CommonRvUtils.MultipleItemQuickAdapter.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9029ab.f29756f, C9025c.C9029ab.f29757g, payMovieListBean.getMovId() + payMovieListBean.getNickName());
                    UserSpaceActivity.m38661a(MultipleItemQuickAdapter.this.mContext, payMovieListBean.getMyInviteCode(), C9025c.C9029ab.f29751a);
                }
            });
            ((UserBadgeView) baseViewHolder.getView(C8607R.C8610id.view_badge)).m35142a(payMovieListBean);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ void m35534b(ImageView imageView, ImageView imageView2) {
            C19070a.m14647a(this.mContext).m14636a(imageView).m14625a(imageView2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.one.cucumber.widget.CommonRvUtils$MultipleItemQuickAdapter$5 */
        /* loaded from: classes4.dex */
        public class View$OnClickListenerC108785 implements View.OnClickListener {

            /* renamed from: a */
            final /* synthetic */ PayMovieListBean f37069a;

            /* renamed from: b */
            final /* synthetic */ BaseViewHolder f37070b;

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public static /* synthetic */ void m35514a(Object obj) {
            }

            View$OnClickListenerC108785(PayMovieListBean payMovieListBean, BaseViewHolder baseViewHolder) {
                this.f37069a = payMovieListBean;
                this.f37070b = baseViewHolder;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C10537c.m36867b(MultipleItemQuickAdapter.this.mContext)) {
                    if (this.f37069a.isHasAtten()) {
                        Activity activity = (Activity) MultipleItemQuickAdapter.this.mContext;
                        final PayMovieListBean payMovieListBean = this.f37069a;
                        final BaseViewHolder baseViewHolder = this.f37070b;
                        C11042g.m34867a(activity, new AbstractC10556h() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$5$LwJMKHLiYQcT3wvkAxFe5QDLQxs
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public final void refreshAction(Object obj) {
                                CommonRvUtils.MultipleItemQuickAdapter.View$OnClickListenerC108785.this.m35515a(payMovieListBean, baseViewHolder, obj);
                            }
                        }, C10839x6c90fac6.INSTANCE, null, MultipleItemQuickAdapter.this.mContext.getResources().getString(C8607R.string.cancel_attention), "", MultipleItemQuickAdapter.this.mContext.getResources().getString(C8607R.string.pay_txt_confirm), MultipleItemQuickAdapter.this.mContext.getResources().getString(C8607R.string.cancel), false);
                        return;
                    }
                    FansBean fansBean = new FansBean();
                    fansBean.setMyInviteCode(this.f37069a.getMyInviteCode());
                    fansBean.setIcon(this.f37069a.getIcon());
                    fansBean.setName(this.f37069a.getNickName());
                    fansBean.setType(2);
                    EventBus.getDefault().post(new RefreshAttentionRedPointEvent(true));
                    EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean, -1));
                    EventBus.getDefault().post(new RefreshAttentionEvent(fansBean.getMyInviteCode(), 1));
                    PayMovieListBean payMovieListBean2 = this.f37069a;
                    payMovieListBean2.setHasAtten(!payMovieListBean2.isHasAtten());
                    MultipleItemQuickAdapter.this.m35550a(this.f37070b.getView(C8607R.C8610id.tv_attention), this.f37069a.isHasAtten());
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public /* synthetic */ void m35515a(PayMovieListBean payMovieListBean, BaseViewHolder baseViewHolder, Object obj) {
                FansBean fansBean = new FansBean();
                fansBean.setMyInviteCode(payMovieListBean.getMyInviteCode());
                fansBean.setIcon(payMovieListBean.getIcon());
                fansBean.setName(payMovieListBean.getNickName());
                fansBean.setType(0);
                EventBus.getDefault().post(new RefreshAttentionRedPointEvent(true));
                EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean, -1));
                EventBus.getDefault().post(new RefreshAttentionEvent(fansBean.getMyInviteCode(), 0));
                payMovieListBean.setHasAtten(!payMovieListBean.isHasAtten());
                MultipleItemQuickAdapter.this.m35550a(baseViewHolder.getView(C8607R.C8610id.tv_attention), payMovieListBean.isHasAtten());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ void m35531b(C11030d dVar, BaseQuickAdapter baseQuickAdapter, View view, int i) {
            MovBean movBean = (MovBean) dVar.m34923o().get(i);
            int itemType = movBean.getItemType();
            if (itemType == 110) {
                C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9089w.C9098i.f30056e, dVar.m34925m(), movBean.getMovId() + C10724x.m35987d(movBean.getMovName()));
                C8967c.m41225a(C8987b.C8990b.f29659a + dVar.m34925m());
                VideoPlayActivity.m37181a(this.mContext, movBean.getMovId(), movBean.getMovName(), movBean.getAddress());
            } else if (itemType == 111) {
                C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9089w.C9098i.f30053b, dVar.m34925m());
                C8967c.m41225a(C8987b.C8990b.f29659a + dVar.m34925m());
                this.mContext.startActivity(new Intent(this.mContext, PayMovieListActivity.class));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m35536a(int[] iArr, BaseViewHolder baseViewHolder, List list, PayMovieTabAdapter payMovieTabAdapter, RecyclerView recyclerView, int i, float f) {
            if (i == iArr[0]) {
                baseViewHolder.setAlpha(C8607R.C8610id.tv_name, f);
                return;
            }
            iArr[0] = i;
            MovBean movBean = (MovBean) list.get(i);
            C8930b.m41342a((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_head), movBean.getIcon());
            baseViewHolder.setText(C8607R.C8610id.tv_name, movBean.getMovName());
            final ImageView imageView = (ImageView) payMovieTabAdapter.getViewByPosition(recyclerView, i, C8607R.C8610id.iv_img);
            final ImageView imageView2 = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img);
            baseViewHolder.getView(C8607R.C8610id.iv_img).postDelayed(new Runnable() { // from class: com.one.cucumber.widget.-$$Lambda$CommonRvUtils$MultipleItemQuickAdapter$xkmj3ynY3NNVZcr9E1SyWOWx2Bg
                @Override // java.lang.Runnable
                public final void run() {
                    CommonRvUtils.MultipleItemQuickAdapter.this.m35549a(imageView, imageView2);
                }
            }, 100L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m35549a(ImageView imageView, ImageView imageView2) {
            C19070a.m14647a(this.mContext).m14636a(imageView).m14625a(imageView2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m35540a(C11030d dVar, BaseQuickAdapter baseQuickAdapter, View view, int i) {
            CommunityBean communityBean = (CommunityBean) dVar.m34923o().get(i);
            if (communityBean != null && communityBean.getItemType() == 110) {
                C8967c.m41225a(C8987b.C8990b.C8992b.C8993a.C8994a.f29667a);
                CommunityDetailActivity.m37705a(this.mContext, communityBean);
                EventBus.getDefault().post(new GirlMovChangeEvent(communityBean.getId(), communityBean.getAddress()));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m35548a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            CommunityBean communityBean = (CommunityBean) baseQuickAdapter.getData().get(i);
            if (communityBean != null) {
                UserSpaceActivity.m38661a(this.mContext, communityBean.getMyInviteCode(), C9025c.C9029ab.f29751a);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m35539a(C11030d dVar, BaseViewHolder baseViewHolder, BaseQuickAdapter baseQuickAdapter, View view, int i) {
            MovBean movBean = (MovBean) baseQuickAdapter.getData().get(i);
            if (movBean.getItemType() == 110) {
                C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9089w.C9098i.f30056e, dVar.m34925m(), movBean.getId() + C10724x.m35987d(movBean.getName()));
                C8967c.m41225a(C8987b.C8990b.f29659a + dVar.m34925m());
                VideoPlayActivity.m37181a(this.mContext, movBean.getId(), movBean.getMovName(), movBean.getAddress());
                AbstractC10883b bVar = this.f37059a;
                if (bVar != null) {
                    bVar.mo35509a(movBean, baseViewHolder.getAdapterPosition());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ void m35533b(ADBean aDBean, View view) {
            AbstractC10883b bVar = this.f37059a;
            if (bVar != null) {
                bVar.mo35510a(aDBean);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m35551a(View view) {
            AbstractC10883b bVar = this.f37059a;
            if (bVar != null) {
                bVar.mo35507b(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m35545a(ADBean aDBean, View view) {
            AbstractC10883b bVar = this.f37059a;
            if (bVar != null) {
                bVar.mo35507b(aDBean);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m35541a(C11030d dVar, View view, int i) {
            AbstractC10883b bVar = this.f37059a;
            if (bVar != null) {
                bVar.mo35510a((ADBean) dVar.m34923o().get(i));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public static /* synthetic */ C8770a m35526d() {
            return new C8770a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m35547a(BaseViewHolder baseViewHolder, View view) {
            AbstractC10883b bVar = this.f37059a;
            if (bVar != null) {
                bVar.mo35512a(baseViewHolder.getAdapterPosition());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m35550a(View view, boolean z) {
            if (view instanceof AttentionStateButton) {
                ((AttentionStateButton) view).setAttentionState(z ? AttentionStateButton.AttentionState.FOLLOWED : AttentionStateButton.AttentionState.FOLLOW);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.widget.CommonRvUtils$a */
    /* loaded from: classes4.dex */
    public static class C10882a extends BaseMultiItemQuickAdapter<MovBean, BaseViewHolder> {

        /* renamed from: a */
        AbstractC10883b f37079a;

        /* renamed from: b */
        int f37080b;

        public C10882a(List list, AbstractC10883b bVar, int i) {
            super(list);
            this.f37079a = bVar;
            this.f37080b = i;
            addItemType(110, C8607R.C8611layout.layout_movie_item);
            addItemType(111, C8607R.C8611layout.layout_mov_more_item);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, MovBean movBean) {
            ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img);
            int itemType = movBean.getItemType();
            if (itemType == 110) {
                baseViewHolder.setText(C8607R.C8610id.tv_name, movBean.getMovName());
                TextView textView = (TextView) baseViewHolder.getView(C8607R.C8610id.tv_name);
                VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
                if (videoTagView != null) {
                    videoTagView.m34956a(movBean);
                }
                CommonRvUtils.m35556b(this.mContext, baseViewHolder, movBean, imageView, textView, this.f37080b);
            } else if (itemType == 111) {
                int i = this.f37080b;
                if (i == 12) {
                    imageView.getLayoutParams().height = (int) C17393g.m18468a(this.mContext, 161.0f);
                    imageView.getLayoutParams().width = (int) C17393g.m18468a(this.mContext, 115.0f);
                } else if (i == 13) {
                    imageView.getLayoutParams().height = (int) C17393g.m18468a(this.mContext, 140.0f);
                    imageView.getLayoutParams().width = (int) C17393g.m18468a(this.mContext, 100.0f);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m35556b(Context context, BaseViewHolder baseViewHolder, MovBean movBean, ImageView imageView, TextView textView, int i) {
        if (i == 0) {
            if (baseViewHolder.getAdapterPosition() == 0) {
                imageView.getLayoutParams().width = f37026J;
                imageView.getLayoutParams().height = f37023G;
                if (movBean.getAllCovers() == null || TextUtils.isEmpty(movBean.getAllCovers().getHorizontal_large())) {
                    C8930b.m41335b(imageView, movBean.getCover(), C8930b.m41352a(10));
                } else {
                    C8930b.m41335b(imageView, movBean.getAllCovers().getHorizontal_large(), C8930b.m41352a(10));
                }
            } else {
                imageView.getLayoutParams().height = f37024H;
                if (movBean.getAllCovers() == null || TextUtils.isEmpty(movBean.getAllCovers().getHorizontal_small())) {
                    C8930b.m41335b(imageView, movBean.getCover(), C8930b.m41352a(10));
                } else {
                    C8930b.m41335b(imageView, movBean.getAllCovers().getHorizontal_small(), C8930b.m41352a(10));
                }
                textView.setGravity(3);
            }
            textView.setGravity(3);
            baseViewHolder.setText(C8607R.C8610id.tv_score, movBean.getMins());
            baseViewHolder.setText(C8607R.C8610id.tv_length, C10724x.m35985e(movBean.getMins()));
        } else if (i != 1) {
            if (i == 2) {
                if (movBean.getAllCovers() == null || TextUtils.isEmpty(movBean.getAllCovers().getHorizontal_small())) {
                    C8930b.m41335b(imageView, movBean.getCover(), C8930b.m41352a(10));
                } else {
                    C8930b.m41335b(imageView, movBean.getAllCovers().getHorizontal_small(), C8930b.m41352a(10));
                }
                textView.setGravity(3);
                baseViewHolder.setText(C8607R.C8610id.tv_score, movBean.getMins());
                baseViewHolder.setText(C8607R.C8610id.tv_length, C10724x.m35985e(movBean.getMins()));
            } else if (i == 3) {
                imageView.getLayoutParams().height = f37025I;
                if (movBean.getAllCovers() == null || TextUtils.isEmpty(movBean.getAllCovers().getVertical_small())) {
                    C8930b.m41335b(imageView, movBean.getCover(), C8930b.m41352a(10));
                } else {
                    C8930b.m41335b(imageView, movBean.getAllCovers().getVertical_small(), C8930b.m41352a(10));
                }
                baseViewHolder.setText(C8607R.C8610id.tv_score, C10724x.m35985e(movBean.getMins()));
            }
        } else if (baseViewHolder.getAdapterPosition() == 0) {
            imageView.getLayoutParams().width = f37026J;
            imageView.getLayoutParams().height = f37023G;
            if (movBean.getAllCovers() == null || TextUtils.isEmpty(movBean.getAllCovers().getHorizontal_large())) {
                C8930b.m41335b(imageView, movBean.getCover(), C8930b.m41352a(10));
            } else {
                C8930b.m41335b(imageView, movBean.getAllCovers().getHorizontal_large(), C8930b.m41352a(10));
            }
            textView.setGravity(3);
            baseViewHolder.setText(C8607R.C8610id.tv_score, movBean.getMins());
            baseViewHolder.setText(C8607R.C8610id.tv_length, C10724x.m35985e(movBean.getMins()));
        } else {
            imageView.getLayoutParams().height = f37025I;
            if (movBean.getAllCovers() == null || TextUtils.isEmpty(movBean.getAllCovers().getVertical_small())) {
                C8930b.m41335b(imageView, movBean.getCover(), C8930b.m41352a(10));
            } else {
                C8930b.m41335b(imageView, movBean.getAllCovers().getVertical_small(), C8930b.m41352a(10));
            }
            baseViewHolder.setText(C8607R.C8610id.tv_score, C10724x.m35985e(movBean.getMins()));
        }
    }

    /* renamed from: a */
    public static int m35567a(int i) {
        if (i == 0) {
            return C8607R.C8609drawable.ranked_no1_label;
        }
        if (i == 1) {
            return C8607R.C8609drawable.ranked_no2_label;
        }
        if (i == 2) {
            return C8607R.C8609drawable.ranked_no3_label;
        }
        return C8607R.C8609drawable.ranked_default_label;
    }
}
