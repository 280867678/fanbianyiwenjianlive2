package com.slzhibo.library.p018ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.GiftWallEntity;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.p018ui.adapter.GiftWallAdapter;
import com.slzhibo.library.p018ui.adapter.GiftWallAnchorRankingAdapter;
import com.slzhibo.library.p018ui.view.dialog.GiftWallDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p018ui.view.divider.RVDividerLinear;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.widget.Html5WebView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.List;
import p481f.p482a.Observable;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.BiFunction;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.GiftWallDialog */
/* loaded from: classes2.dex */
public class GiftWallDialog extends BaseBottomDialogFragment {

    /* renamed from: f */
    public ImageView f6756f;

    /* renamed from: g */
    public ImageView f6757g;

    /* renamed from: h */
    public ImageView f6758h;

    /* renamed from: i */
    public TextView f6759i;

    /* renamed from: j */
    public TextView f6760j;

    /* renamed from: k */
    public TextView f6761k;

    /* renamed from: l */
    public TextView f6762l;

    /* renamed from: m */
    public TextView f6763m;

    /* renamed from: n */
    public TextView f6764n;

    /* renamed from: o */
    public TextView f6765o;

    /* renamed from: p */
    public LinearLayout f6766p;

    /* renamed from: q */
    public RecyclerView f6767q;

    /* renamed from: r */
    public RecyclerView f6768r;

    /* renamed from: s */
    public Html5WebView f6769s;

    /* renamed from: t */
    public GiftWallAdapter f6770t;

    /* renamed from: u */
    public GiftWallAnchorRankingAdapter f6771u;

    /* renamed from: w */
    public AnchorEntity f6773w;

    /* renamed from: x */
    public String f6774x;

    /* renamed from: y */
    public String f6775y;

    /* renamed from: v */
    public int f6772v = 1;

    /* renamed from: z */
    public boolean f6776z = false;

    /* renamed from: A */
    public List<GiftWallEntity.GiftWallGiftItemEntity> f6755A = null;

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftWallDialog$a */
    /* loaded from: classes2.dex */
    public class C2462a extends ServerResultFunction<List<GiftWallEntity.GiftWallGiftItemEntity>> {
        public C2462a(GiftWallDialog giftWallDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftWallDialog$b */
    /* loaded from: classes2.dex */
    public class C2463b extends ServerResultFunction<GiftWallEntity> {
        public C2463b(GiftWallDialog giftWallDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftWallDialog$c */
    /* loaded from: classes2.dex */
    public class C2464c extends SimpleRxObserver<GiftWallEntity> {
        public C2464c(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(GiftWallEntity giftWallEntity) {
            if (giftWallEntity != null) {
                GlideUtils.loadAvatar(GiftWallDialog.this.mContext, GiftWallDialog.this.f6758h, giftWallEntity.avatar);
                GiftWallDialog.this.f6762l.setText(giftWallEntity.name);
                GiftWallDialog.this.f6764n.setText(GiftWallDialog.this.getString(R$string.fq_achieve_ranking_num, giftWallEntity.getRankStr()));
                GiftWallDialog.this.f6763m.setText(Html.fromHtml(GiftWallDialog.this.getString(R$string.fq_achieve_gift_wall_light_color, String.valueOf(giftWallEntity.getGiftLightCount()))));
                GiftWallDialog.this.f6770t.setNewData(giftWallEntity.giftList);
                GiftWallDialog.this.m15710A();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            GiftWallDialog.this.m15709D();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            GiftWallDialog.this.m15701b(1);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftWallDialog$d */
    /* loaded from: classes2.dex */
    public class C2465d implements BiFunction<List<GiftWallEntity.GiftWallGiftItemEntity>, GiftWallEntity, GiftWallEntity> {
        public C2465d() {
        }

        /* renamed from: a */
        public GiftWallEntity apply(List<GiftWallEntity.GiftWallGiftItemEntity> list, GiftWallEntity giftWallEntity) throws Exception {
            return GiftWallDialog.this.m15702a(list, giftWallEntity);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftWallDialog$e */
    /* loaded from: classes2.dex */
    public class C2466e extends SimpleRxObserver<List<GiftWallEntity>> {
        public C2466e(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            GiftWallDialog.this.m15709D();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            GiftWallDialog.this.m15701b(2);
        }

        public void accept(List<GiftWallEntity> list) {
            if (list != null && !list.isEmpty()) {
                GiftWallDialog.this.f6771u.setNewData(list);
                GiftWallDialog.this.m15710A();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftWallDialog$f */
    /* loaded from: classes2.dex */
    public class C2467f extends ServerResultFunction<List<GiftWallEntity>> {
        public C2467f(GiftWallDialog giftWallDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftWallDialog$g */
    /* loaded from: classes2.dex */
    public class C2468g extends SimpleRxObserver<H5WebDataEntity> {
        public C2468g() {
        }

        /* renamed from: a */
        public void accept(H5WebDataEntity h5WebDataEntity) {
            if (h5WebDataEntity != null) {
                GiftWallDialog.this.m15710A();
                GiftWallDialog.this.f6769s.m14372a(h5WebDataEntity.value);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            GiftWallDialog.this.m15709D();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            GiftWallDialog.this.m15701b(3);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftWallDialog$h */
    /* loaded from: classes2.dex */
    public class C2469h extends ServerResultFunction<H5WebDataEntity> {
        public C2469h(GiftWallDialog giftWallDialog) {
        }
    }

    /* renamed from: A */
    public final void m15710A() {
        int i = 4;
        this.f6759i.setVisibility(4);
        this.f6760j.setVisibility(4);
        this.f6766p.setVisibility(this.f6772v == 1 ? 0 : 4);
        this.f6768r.setVisibility(this.f6772v == 2 ? 0 : 4);
        this.f6769s.setVisibility(this.f6772v == 3 ? 0 : 4);
        this.f6756f.setImageResource(this.f6772v == 1 ? R$drawable.fq_ic_achieve_close_black : R$drawable.fq_ic_achieve_back_black);
        this.f6761k.setText(m15708a(this.f6772v));
        ImageView imageView = this.f6757g;
        if (this.f6772v == 1) {
            i = 0;
        }
        imageView.setVisibility(i);
    }

    /* renamed from: D */
    public final void m15709D() {
        this.f6760j.setVisibility(0);
        this.f6759i.setVisibility(4);
        this.f6766p.setVisibility(4);
        this.f6768r.setVisibility(4);
        this.f6769s.setVisibility(4);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f6773w = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.f6776z = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        if (this.f6776z) {
            return super.getDimAmount();
        }
        return 0.0f;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.6d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_achieve_gift_wall_view;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f6756f.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GiftWallDialog.this.m15707a(view2);
            }
        });
        this.f6765o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GiftWallDialog.this.m15700b(view2);
            }
        });
        this.f6757g.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GiftWallDialog.this.m15696c(view2);
            }
        });
        this.f6760j.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GiftWallDialog.this.m15694d(view2);
            }
        });
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f6756f = (ImageView) view.findViewById(R$id.iv_close);
        this.f6757g = (ImageView) view.findViewById(R$id.iv_help);
        this.f6758h = (ImageView) view.findViewById(R$id.iv_avatar);
        this.f6759i = (TextView) view.findViewById(R$id.tv_loading);
        this.f6760j = (TextView) view.findViewById(R$id.tv_loading_fail);
        this.f6761k = (TextView) view.findViewById(R$id.tv_dialog_title);
        this.f6762l = (TextView) view.findViewById(R$id.tv_anchor_nickname);
        this.f6763m = (TextView) view.findViewById(R$id.tv_light_count);
        this.f6764n = (TextView) view.findViewById(R$id.tv_ranking);
        this.f6765o = (TextView) view.findViewById(R$id.tv_ranking_top);
        this.f6766p = (LinearLayout) view.findViewById(R$id.ll_gift_wall_bg);
        this.f6767q = (RecyclerView) view.findViewById(R$id.recycler_view_gift);
        this.f6768r = (RecyclerView) view.findViewById(R$id.recycler_view_ranking);
        this.f6769s = (Html5WebView) view.findViewById(R$id.web_view);
        this.f6769s.getSettings().setLoadWithOverviewMode(false);
        this.f6769s.getSettings().setUseWideViewPort(false);
        m15686r();
        m15685t();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        m15682x();
    }

    /* renamed from: r */
    public final void m15686r() {
        this.f6770t = new GiftWallAdapter(R$layout.fq_item_grid_achieve_gift_wall_view);
        this.f6767q.setLayoutManager(new GridLayoutManager(this.mContext, 4));
        this.f6767q.setHasFixedSize(true);
        this.f6767q.setAdapter(this.f6770t);
        this.f6770t.bindToRecyclerView(this.f6767q);
    }

    /* renamed from: t */
    public final void m15685t() {
        this.f6771u = new GiftWallAnchorRankingAdapter(R$layout.fq_item_list_achieve_anchor_ranking_view);
        this.f6768r.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f6768r.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_color_transparent, 16.0f));
        this.f6768r.setHasFixedSize(true);
        this.f6768r.setAdapter(this.f6771u);
        this.f6771u.bindToRecyclerView(this.f6768r);
        this.f6770t.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 100));
    }

    /* renamed from: v */
    public final void m15684v() {
        ApiRetrofit.getInstance().getApiService().getGiftWallAnchorListService(new RequestParams().getAppIdParams(this.f6775y)).m484c(new C2467f(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2466e(this.mContext));
    }

    /* renamed from: w */
    public final void m15683w() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_GIFT_WALL_RULE)).m484c(new C2469h(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2468g());
    }

    /* renamed from: x */
    public final void m15682x() {
        Observable mVar;
        AnchorEntity anchorEntity = this.f6773w;
        String str = "";
        this.f6774x = anchorEntity == null ? str : anchorEntity.userId;
        AnchorEntity anchorEntity2 = this.f6773w;
        if (anchorEntity2 != null) {
            str = anchorEntity2.appId;
        }
        this.f6775y = str;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        List<GiftWallEntity.GiftWallGiftItemEntity> list = this.f6755A;
        if (list == null) {
            mVar = apiService.getGiftWallListService(new RequestParams().getAppIdParams()).m484c(new C2462a(this)).m479d(new HttpResultFunction());
        } else {
            mVar = Observable.m503a(list);
        }
        Observable.m490b(mVar, apiService.getGiftWallService(new RequestParams().getAnchorIdParams(this.f6774x)).m484c(new C2463b(this)).m479d(new HttpResultFunction()), new C2465d()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2464c(this.mContext));
    }

    /* renamed from: b */
    public static GiftWallDialog m15699b(AnchorEntity anchorEntity) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        GiftWallDialog giftWallDialog = new GiftWallDialog();
        giftWallDialog.setArguments(bundle);
        return giftWallDialog;
    }

    /* renamed from: c */
    public /* synthetic */ void m15696c(View view) {
        m15683w();
    }

    /* renamed from: d */
    public /* synthetic */ void m15694d(View view) {
        int i = this.f6772v;
        if (i == 1) {
            m15682x();
        } else if (i == 2) {
            m15684v();
        } else if (i == 3) {
            m15683w();
        }
    }

    /* renamed from: a */
    public static GiftWallDialog m15706a(AnchorEntity anchorEntity, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        GiftWallDialog giftWallDialog = new GiftWallDialog();
        giftWallDialog.setArguments(bundle);
        return giftWallDialog;
    }

    /* renamed from: b */
    public /* synthetic */ void m15700b(View view) {
        m15684v();
    }

    /* renamed from: b */
    public final void m15701b(int i) {
        this.f6772v = i;
        int i2 = 0;
        this.f6759i.setVisibility(0);
        this.f6760j.setVisibility(4);
        this.f6766p.setVisibility(4);
        this.f6768r.setVisibility(4);
        this.f6769s.setVisibility(4);
        this.f6756f.setImageResource(i == 1 ? R$drawable.fq_ic_achieve_close_black : R$drawable.fq_ic_achieve_back_black);
        this.f6761k.setText(m15708a(i));
        ImageView imageView = this.f6757g;
        if (i != 1) {
            i2 = 4;
        }
        imageView.setVisibility(i2);
    }

    /* renamed from: a */
    public /* synthetic */ void m15707a(View view) {
        if (this.f6772v == 1) {
            dismiss();
            return;
        }
        this.f6772v = 1;
        m15710A();
    }

    /* renamed from: a */
    public final GiftWallEntity m15702a(List<GiftWallEntity.GiftWallGiftItemEntity> list, GiftWallEntity giftWallEntity) {
        this.f6755A = list;
        if (giftWallEntity == null) {
            GiftWallEntity giftWallEntity2 = new GiftWallEntity();
            AnchorEntity anchorEntity = this.f6773w;
            giftWallEntity2.avatar = anchorEntity == null ? "" : anchorEntity.avatar;
            AnchorEntity anchorEntity2 = this.f6773w;
            giftWallEntity2.name = anchorEntity2 == null ? "" : anchorEntity2.nickname;
            giftWallEntity2.markIds = "";
            giftWallEntity2.rank = 0;
            giftWallEntity2.num = "0";
            giftWallEntity2.giftList = m15697b(list);
            return giftWallEntity2;
        } else if (TextUtils.isEmpty(giftWallEntity.markIds)) {
            GiftWallEntity giftWallEntity3 = new GiftWallEntity();
            AnchorEntity anchorEntity3 = this.f6773w;
            giftWallEntity3.avatar = anchorEntity3 == null ? "" : anchorEntity3.avatar;
            AnchorEntity anchorEntity4 = this.f6773w;
            giftWallEntity3.name = anchorEntity4 == null ? "" : anchorEntity4.nickname;
            giftWallEntity3.markIds = "";
            giftWallEntity3.num = "0";
            giftWallEntity3.rank = giftWallEntity.rank;
            giftWallEntity3.giftList = m15697b(list);
            return giftWallEntity3;
        } else {
            GiftWallEntity giftWallEntity4 = new GiftWallEntity();
            AnchorEntity anchorEntity5 = this.f6773w;
            giftWallEntity4.avatar = anchorEntity5 == null ? giftWallEntity.avatar : anchorEntity5.avatar;
            AnchorEntity anchorEntity6 = this.f6773w;
            giftWallEntity4.name = anchorEntity6 == null ? giftWallEntity.name : anchorEntity6.nickname;
            giftWallEntity4.markIds = giftWallEntity.markIds;
            giftWallEntity4.rank = giftWallEntity.rank;
            giftWallEntity4.num = giftWallEntity.num;
            if (list == null || list.isEmpty()) {
                giftWallEntity4.giftList = new ArrayList();
                return giftWallEntity4;
            }
            String str = giftWallEntity4.markIds;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (GiftWallEntity.GiftWallGiftItemEntity giftWallGiftItemEntity : list) {
                String str2 = giftWallGiftItemEntity.markId;
                boolean z = true;
                if (str.contains(giftWallEntity4.getUnitCommaStr())) {
                    boolean z2 = false;
                    for (String str3 : TextUtils.split(str, giftWallEntity4.getUnitCommaStr())) {
                        if (TextUtils.equals(str3, str2)) {
                            z2 = true;
                        }
                    }
                    z = z2;
                } else if (!TextUtils.equals(str, str2)) {
                    z = false;
                }
                giftWallGiftItemEntity.isLight = z;
            }
            for (GiftWallEntity.GiftWallGiftItemEntity giftWallGiftItemEntity2 : list) {
                if (giftWallGiftItemEntity2.isLight) {
                    arrayList.add(giftWallGiftItemEntity2);
                } else {
                    arrayList2.add(giftWallGiftItemEntity2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            giftWallEntity4.giftList = arrayList3;
            return giftWallEntity4;
        }
    }

    /* renamed from: b */
    public final List<GiftWallEntity.GiftWallGiftItemEntity> m15697b(List<GiftWallEntity.GiftWallGiftItemEntity> list) {
        if (list == null) {
            return new ArrayList();
        }
        for (GiftWallEntity.GiftWallGiftItemEntity giftWallGiftItemEntity : list) {
            giftWallGiftItemEntity.isLight = false;
        }
        return list;
    }

    /* renamed from: a */
    public final String m15708a(int i) {
        if (i == 2) {
            return getString(R$string.fq_achieve_top_50);
        }
        if (i != 3) {
            return getString(R$string.fq_achieve_he_gift_wall);
        }
        return getString(R$string.fq_achieve_gift_wall_desc);
    }
}
