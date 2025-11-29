package com.slzhibo.library.p018ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p001v4.widget.NestedScrollView;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.UserAchieveEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.p018ui.adapter.UserAchieveAdapter;
import com.slzhibo.library.p018ui.view.dialog.UserAchieveDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p018ui.view.headview.UserAchieveHeadView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.Collection;
import java.util.List;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.UserAchieveDialog */
/* loaded from: classes2.dex */
public class UserAchieveDialog extends BaseBottomDialogFragment {

    /* renamed from: g */
    public ImageView f7411g;

    /* renamed from: h */
    public ImageView f7412h;

    /* renamed from: i */
    public ImageView f7413i;

    /* renamed from: j */
    public ImageView f7414j;

    /* renamed from: k */
    public TextView f7415k;

    /* renamed from: l */
    public TextView f7416l;

    /* renamed from: m */
    public TextView f7417m;

    /* renamed from: n */
    public TextView f7418n;

    /* renamed from: o */
    public TextView f7419o;

    /* renamed from: p */
    public TextView f7420p;

    /* renamed from: q */
    public NestedScrollView f7421q;

    /* renamed from: r */
    public SmartRefreshLayout f7422r;

    /* renamed from: s */
    public RecyclerView f7423s;

    /* renamed from: t */
    public UserAchieveAdapter f7424t;

    /* renamed from: u */
    public UserAchieveHeadView f7425u;

    /* renamed from: v */
    public UserEntity f7426v;

    /* renamed from: w */
    public String f7427w;

    /* renamed from: x */
    public String f7428x;

    /* renamed from: f */
    public int f7410f = 1;

    /* renamed from: y */
    public String f7429y = "0";

    /* renamed from: z */
    public boolean f7430z = false;

    /* renamed from: com.slzhibo.library.ui.view.dialog.UserAchieveDialog$a */
    /* loaded from: classes2.dex */
    public class C2723a implements UserAchieveHeadView.AbstractC2821a {
        public C2723a() {
        }

        @Override // com.slzhibo.library.p018ui.view.headview.UserAchieveHeadView.AbstractC2821a
        /* renamed from: a */
        public void mo14463a() {
            UserAchieveDialog.this.f7428x = "1";
            UserAchieveDialog userAchieveDialog = UserAchieveDialog.this;
            userAchieveDialog.pageNum = 1;
            userAchieveDialog.m14956a(userAchieveDialog.f7428x, UserAchieveDialog.this.pageNum, false, true);
        }

        @Override // com.slzhibo.library.p018ui.view.headview.UserAchieveHeadView.AbstractC2821a
        /* renamed from: b */
        public void mo14462b() {
            UserAchieveDialog.this.f7428x = "2";
            UserAchieveDialog userAchieveDialog = UserAchieveDialog.this;
            userAchieveDialog.pageNum = 1;
            userAchieveDialog.m14956a(userAchieveDialog.f7428x, UserAchieveDialog.this.pageNum, false, true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.UserAchieveDialog$b */
    /* loaded from: classes2.dex */
    public class C2724b implements BaseQuickAdapter.OnItemClickListener {
        public C2724b() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            UserAchieveEntity userAchieveEntity = (UserAchieveEntity) baseQuickAdapter.getItem(i);
            if (userAchieveEntity != null) {
                UserAchieveDialog.this.m14966a(2);
                UserAchieveDialog.this.m14964a(userAchieveEntity);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.UserAchieveDialog$c */
    /* loaded from: classes2.dex */
    public class C2725c implements OnLoadMoreListener {
        public C2725c() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            UserAchieveDialog userAchieveDialog = UserAchieveDialog.this;
            userAchieveDialog.pageNum++;
            userAchieveDialog.m14956a(userAchieveDialog.f7428x, UserAchieveDialog.this.pageNum, false, false);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.UserAchieveDialog$d */
    /* loaded from: classes2.dex */
    public class C2726d extends SimpleRxObserver<HttpResultPageModel<UserAchieveEntity>> {

        /* renamed from: b */
        public final /* synthetic */ boolean f7434b;

        /* renamed from: c */
        public final /* synthetic */ boolean f7435c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2726d(Context context, boolean z, boolean z2) {
            super(context);
            this.f7434b = z;
            this.f7435c = z2;
        }

        /* renamed from: a */
        public void accept(HttpResultPageModel<UserAchieveEntity> httpResultPageModel) {
            List<UserAchieveEntity> list;
            if (httpResultPageModel != null && (list = httpResultPageModel.dataList) != null) {
                if (this.f7435c) {
                    UserAchieveDialog.this.f7424t.setNewData(list);
                } else {
                    UserAchieveDialog.this.f7424t.addData((Collection) list);
                }
                AppUtils.updateRefreshLayoutFinishStatus(UserAchieveDialog.this.f7422r, httpResultPageModel.isMorePage(), this.f7435c);
                UserAchieveDialog.this.m14966a(1);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            UserAchieveDialog.this.m14948t();
            if (!this.f7435c) {
                UserAchieveDialog.this.f7422r.finishLoadMore();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            if (this.f7434b) {
                UserAchieveDialog.this.m14947v();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.UserAchieveDialog$e */
    /* loaded from: classes2.dex */
    public class C2727e extends ServerResultFunction<HttpResultPageModel<UserAchieveEntity>> {
        public C2727e(UserAchieveDialog userAchieveDialog) {
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f7429y = bundle.getString(ConstantUtils.RESULT_COUNT, "0");
        this.f7430z = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
        this.f7426v = (UserEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        UserEntity userEntity = this.f7426v;
        String str = "";
        this.f7427w = userEntity == null ? str : userEntity.getUserId();
        UserEntity userEntity2 = this.f7426v;
        if (userEntity2 != null) {
            str = TextUtils.isEmpty(userEntity2.getUserRole()) ? this.f7426v.getRole() : this.f7426v.getUserRole();
        }
        this.f7428x = str;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        if (this.f7430z) {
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
        return R$layout.fq_dialog_achieve_ta_achieve_view;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f7411g.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.a3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserAchieveDialog.this.m14965a(view2);
            }
        });
        this.f7425u.setOnAchieveTagClickListener(new C2723a());
        this.f7424t.setOnItemClickListener(new C2724b());
        this.f7412h.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.b3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserAchieveDialog.this.m14955b(view2);
            }
        });
        this.f7422r.setOnLoadMoreListener(new C2725c());
        this.f7420p.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.z2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserAchieveDialog.this.m14953c(view2);
            }
        });
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f7411g = (ImageView) view.findViewById(R$id.iv_close);
        this.f7412h = (ImageView) view.findViewById(R$id.iv_help);
        this.f7413i = (ImageView) view.findViewById(R$id.iv_detail_achieve);
        this.f7414j = (ImageView) view.findViewById(R$id.iv_star_bg);
        this.f7415k = (TextView) view.findViewById(R$id.tv_dialog_title);
        this.f7416l = (TextView) view.findViewById(R$id.tv_achieve_title);
        this.f7417m = (TextView) view.findViewById(R$id.tv_activity_title);
        this.f7418n = (TextView) view.findViewById(R$id.tv_activity_time);
        this.f7419o = (TextView) view.findViewById(R$id.tv_loading);
        this.f7420p = (TextView) view.findViewById(R$id.tv_loading_fail);
        this.f7421q = (NestedScrollView) view.findViewById(R$id.rl_achieve_detail_bg);
        this.f7422r = (SmartRefreshLayout) view.findViewById(R$id.record_refreshLayout);
        this.f7423s = (RecyclerView) view.findViewById(R$id.recycler_view_record);
        m14949r();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        UserAchieveHeadView userAchieveHeadView;
        super.onResume();
        if (!(this.f7426v == null || (userAchieveHeadView = this.f7425u) == null)) {
            userAchieveHeadView.m14465a(AppUtils.isAnchor(this.f7428x), this.f7426v.getName(), this.f7426v.getAvatar(), this.f7429y);
        }
        this.pageNum = 1;
        m14956a(this.f7428x, this.pageNum, true, true);
    }

    /* renamed from: r */
    public final void m14949r() {
        UserAchieveHeadView userAchieveHeadView;
        this.f7425u = new UserAchieveHeadView(this.mContext);
        this.f7424t = new UserAchieveAdapter(R$layout.fq_item_grid_achieve_ta_achieve_view);
        this.f7423s.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.f7423s.setHasFixedSize(true);
        this.f7423s.setAdapter(this.f7424t);
        this.f7424t.bindToRecyclerView(this.f7423s);
        this.f7424t.addHeaderView(this.f7425u);
        if (this.f7426v != null && (userAchieveHeadView = this.f7425u) != null) {
            userAchieveHeadView.m14465a(AppUtils.isAnchor(this.f7428x), this.f7426v.getName(), this.f7426v.getAvatar(), this.f7429y);
        }
    }

    /* renamed from: t */
    public final void m14948t() {
        this.f7420p.setVisibility(0);
        this.f7419o.setVisibility(4);
        this.f7422r.setVisibility(4);
        this.f7421q.setVisibility(4);
    }

    /* renamed from: v */
    public final void m14947v() {
        this.f7419o.setVisibility(0);
        this.f7420p.setVisibility(4);
        this.f7422r.setVisibility(4);
        this.f7421q.setVisibility(4);
    }

    /* renamed from: b */
    public /* synthetic */ void m14955b(View view) {
        CommonRuleTipsDialog.m15852a(ConstantUtils.APP_PARAM_ACHIEVEMENT_DESC, getString(R$string.fq_achieve_rule_tips), true, 0.46d).show(getChildFragmentManager());
    }

    /* renamed from: c */
    public /* synthetic */ void m14953c(View view) {
        this.pageNum = 1;
        m14956a(this.f7428x, this.pageNum, true, true);
    }

    /* renamed from: a */
    public static UserAchieveDialog m14963a(UserEntity userEntity, String str) {
        UserAchieveDialog userAchieveDialog = new UserAchieveDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_COUNT, str);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, userEntity);
        userAchieveDialog.setArguments(bundle);
        return userAchieveDialog;
    }

    /* renamed from: a */
    public static UserAchieveDialog m14962a(UserEntity userEntity, String str, boolean z) {
        UserAchieveDialog userAchieveDialog = new UserAchieveDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_COUNT, str);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, userEntity);
        userAchieveDialog.setArguments(bundle);
        return userAchieveDialog;
    }

    /* renamed from: a */
    public /* synthetic */ void m14965a(View view) {
        if (this.f7410f == 1) {
            dismiss();
        } else {
            m14966a(1);
        }
    }

    /* renamed from: a */
    public final void m14956a(String str, int i, boolean z, boolean z2) {
        ApiRetrofit.getInstance().getApiService().getAchieveWallService(new RequestParams().getAchievementWallParams(this.f7427w, str, i)).m484c(new C2727e(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2726d(this.mContext, z, z2));
    }

    /* renamed from: a */
    public final void m14966a(int i) {
        this.f7410f = i;
        int i2 = 4;
        this.f7419o.setVisibility(4);
        this.f7420p.setVisibility(4);
        this.f7415k.setVisibility(i == 1 ? 0 : 4);
        this.f7422r.setVisibility(i == 1 ? 0 : 4);
        NestedScrollView nestedScrollView = this.f7421q;
        if (i == 2) {
            i2 = 0;
        }
        nestedScrollView.setVisibility(i2);
        this.f7411g.setImageResource(i == 1 ? R$drawable.fq_ic_achieve_close_white : R$drawable.fq_ic_achieve_back_white);
        this.f7414j.setImageResource(i == 1 ? R$drawable.fq_ic_achieve_star_bg : R$drawable.fq_ic_achieve_star_bg_2);
    }

    /* renamed from: a */
    public final void m14964a(UserAchieveEntity userAchieveEntity) {
        GlideUtils.loadImage(this.mContext, this.f7413i, userAchieveEntity.url);
        this.f7416l.setText(userAchieveEntity.name);
        this.f7417m.setText(userAchieveEntity.remark);
        if (userAchieveEntity.isForeverValid()) {
            this.f7418n.setText(this.mContext.getString(R$string.fq_achieve_get_achieve_time_desc, userAchieveEntity.getCreateTime(), getString(R$string.fq_achieve_get_achieve_forever_valid)));
        } else {
            this.f7418n.setText(this.mContext.getString(R$string.fq_achieve_get_achieve_time_desc, userAchieveEntity.getCreateTime(), getString(R$string.fq_achieve_get_achieve_valid_days, userAchieveEntity.getDays())));
        }
    }
}
