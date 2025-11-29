package com.slzhibo.library.p018ui.view.dialog;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.UserCardEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.p018ui.activity.live.AnchorImpressionActivity;
import com.slzhibo.library.p018ui.view.custom.UserCardFunctionView;
import com.slzhibo.library.p018ui.view.custom.UserGradeView;
import com.slzhibo.library.p018ui.view.dialog.UserNormalAvatarDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p316h.p325d.OnUserCardCallback;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog */
/* loaded from: classes2.dex */
public class UserNormalAvatarDialog extends BaseDialogFragment {

    /* renamed from: A */
    public String f7505A;

    /* renamed from: B */
    public String f7506B;

    /* renamed from: C */
    public boolean f7507C;

    /* renamed from: G */
    public AnchorEntity f7511G;

    /* renamed from: H */
    public OnUserCardCallback f7512H;

    /* renamed from: b */
    public ImageView f7513b;

    /* renamed from: c */
    public ImageView f7514c;

    /* renamed from: d */
    public TextView f7515d;

    /* renamed from: e */
    public TextView f7516e;

    /* renamed from: f */
    public LinearLayout f7517f;

    /* renamed from: g */
    public LinearLayout f7518g;

    /* renamed from: h */
    public LinearLayout f7519h;

    /* renamed from: i */
    public ImageView f7520i;

    /* renamed from: j */
    public TextView f7521j;

    /* renamed from: k */
    public TextView f7522k;

    /* renamed from: l */
    public FrameLayout f7523l;

    /* renamed from: m */
    public TextView f7524m;

    /* renamed from: n */
    public TextView f7525n;

    /* renamed from: o */
    public TextView f7526o;

    /* renamed from: p */
    public UserGradeView f7527p;

    /* renamed from: q */
    public UserCardFunctionView f7528q;

    /* renamed from: t */
    public String f7531t;

    /* renamed from: u */
    public String f7532u;

    /* renamed from: v */
    public String f7533v;

    /* renamed from: w */
    public String f7534w;

    /* renamed from: x */
    public String f7535x;

    /* renamed from: y */
    public String f7536y;

    /* renamed from: z */
    public String f7537z;

    /* renamed from: r */
    public int f7529r = 2;

    /* renamed from: s */
    public String f7530s = "0";

    /* renamed from: D */
    public boolean f7508D = false;

    /* renamed from: E */
    public boolean f7509E = false;

    /* renamed from: F */
    public int f7510F = 0;

    /* renamed from: com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog$a */
    /* loaded from: classes2.dex */
    public class C2734a implements UserCardFunctionView.AbstractC2387b {
        public C2734a() {
        }

        @Override // com.slzhibo.library.p018ui.view.custom.UserCardFunctionView.AbstractC2387b
        /* renamed from: a */
        public void mo14831a() {
            if (UserNormalAvatarDialog.this.f7512H != null) {
                UserNormalAvatarDialog.this.dismiss();
                UserNormalAvatarDialog.this.f7512H.mo4229b(UserNormalAvatarDialog.this.f7511G);
            }
        }

        @Override // com.slzhibo.library.p018ui.view.custom.UserCardFunctionView.AbstractC2387b
        /* renamed from: b */
        public void mo14830b() {
            if (UserNormalAvatarDialog.this.f7512H != null) {
                UserNormalAvatarDialog.this.f7512H.mo4236a();
            }
        }

        @Override // com.slzhibo.library.p018ui.view.custom.UserCardFunctionView.AbstractC2387b
        /* renamed from: c */
        public void mo14829c() {
            if (UserNormalAvatarDialog.this.isRestrictionUser() && !AppUtils.isAnchorLiveType(UserNormalAvatarDialog.this.f7529r)) {
                UserNormalAvatarDialog.this.dismiss();
                Intent intent = new Intent(UserNormalAvatarDialog.this.mContext, AnchorImpressionActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ITEM, AppUtils.getAnchorImpressionEntity(UserNormalAvatarDialog.this.f7511G));
                UserNormalAvatarDialog.this.mContext.startActivity(intent);
            }
        }

        @Override // com.slzhibo.library.p018ui.view.custom.UserCardFunctionView.AbstractC2387b
        /* renamed from: d */
        public void mo14828d() {
            if (UserNormalAvatarDialog.this.f7512H != null) {
                UserNormalAvatarDialog.this.dismiss();
                UserNormalAvatarDialog.this.f7512H.mo4231a(UserNormalAvatarDialog.this.m14834t(), UserNormalAvatarDialog.this.f7530s);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog$b */
    /* loaded from: classes2.dex */
    public class C2735b extends SimpleRxObserver<UserCardEntity> {
        public C2735b(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(UserCardEntity userCardEntity) {
            boolean z = false;
            UserNormalAvatarDialog.this.f7528q.setVisibility(0);
            boolean isAnchor = AppUtils.isAnchor(UserNormalAvatarDialog.this.f7536y);
            if (isAnchor && UserNormalAvatarDialog.this.f7508D) {
                z = true;
            }
            UserNormalAvatarDialog.this.f7530s = userCardEntity == null ? "0" : userCardEntity.getAchievementTotalNum();
            String str = UserNormalAvatarDialog.this.f7537z;
            if (userCardEntity != null && !TextUtils.isEmpty(userCardEntity.getAnchorGrade())) {
                str = userCardEntity.getAnchorGrade();
                isAnchor = true;
            }
            UserNormalAvatarDialog.this.f7528q.m16071a(isAnchor, z, str, userCardEntity);
            if (userCardEntity != null) {
                UserNormalAvatarDialog.this.f7533v = userCardEntity.avatar;
                GlideUtils.loadAvatar(UserNormalAvatarDialog.this.mContext, UserNormalAvatarDialog.this.f7513b, UserNormalAvatarDialog.this.f7533v, R$drawable.fq_ic_placeholder_avatar);
                AppUtils.initUserCardDynamicMark(UserNormalAvatarDialog.this.mContext, UserNormalAvatarDialog.this.f7526o, UserNormalAvatarDialog.this.f7527p, UserNormalAvatarDialog.this.f7535x, UserNormalAvatarDialog.this.f7537z, 0, UserNormalAvatarDialog.this.m14856b(userCardEntity.userMark), false);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            th.printStackTrace();
            UserNormalAvatarDialog.this.f7528q.setVisibility(4);
            UserNormalAvatarDialog.this.f7530s = "0";
            AppUtils.initUserCardDynamicMark(UserNormalAvatarDialog.this.mContext, UserNormalAvatarDialog.this.f7526o, UserNormalAvatarDialog.this.f7527p, UserNormalAvatarDialog.this.f7535x, UserNormalAvatarDialog.this.f7537z, 0, UserNormalAvatarDialog.this.m14856b((List<String>) null), false);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            UserNormalAvatarDialog.this.f7528q.setVisibility(4);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog$c */
    /* loaded from: classes2.dex */
    public class C2736c extends ServerResultFunction<UserCardEntity> {
        public C2736c(UserNormalAvatarDialog userNormalAvatarDialog) {
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f7511G = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.f7507C = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, true);
        this.f7509E = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
        this.f7508D = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
        this.f7529r = bundle.getInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
        AnchorEntity anchorEntity = this.f7511G;
        if (anchorEntity != null) {
            this.f7531t = anchorEntity.userId;
            this.f7532u = anchorEntity.nickname;
            this.f7533v = anchorEntity.avatar;
            this.f7534w = anchorEntity.sex;
            String str = anchorEntity.signature;
            this.f7535x = anchorEntity.role;
            this.f7536y = anchorEntity.userRole;
            this.f7537z = anchorEntity.expGrade;
            this.f7505A = anchorEntity.appId;
            this.f7506B = anchorEntity.openId;
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_live_user_normal_avatar;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.73d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.m3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserNormalAvatarDialog.this.m14868a(view2);
            }
        });
        this.f7522k.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.k3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserNormalAvatarDialog.this.m14859b(view2);
            }
        });
        this.f7523l.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.n3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserNormalAvatarDialog.this.m14855c(view2);
            }
        });
        this.f7524m.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.l3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserNormalAvatarDialog.this.m14853d(view2);
            }
        });
        this.f7528q.setOnFunctionViewListener(new C2734a());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f7513b = (ImageView) view.findViewById(R$id.iv_avatar);
        this.f7514c = (ImageView) view.findViewById(R$id.iv_gender);
        this.f7515d = (TextView) view.findViewById(R$id.tv_nick_name);
        this.f7516e = (TextView) view.findViewById(R$id.tv_room_number);
        this.f7517f = (LinearLayout) view.findViewById(R$id.ll_bottom_bg);
        this.f7518g = (LinearLayout) view.findViewById(R$id.ll_attention_fans_bg);
        this.f7519h = (LinearLayout) view.findViewById(R$id.ll_user_icon_bg);
        this.f7520i = (ImageView) view.findViewById(R$id.iv_more);
        this.f7528q = (UserCardFunctionView) view.findViewById(R$id.corner_user_grade);
        this.f7525n = (TextView) view.findViewById(R$id.tv_report);
        this.f7521j = (TextView) view.findViewById(R$id.tv_fans_num);
        this.f7522k = (TextView) view.findViewById(R$id.tv_manage);
        this.f7523l = (FrameLayout) view.findViewById(R$id.rl_manage_btn);
        this.f7524m = (TextView) view.findViewById(R$id.tv_homepage);
        this.f7526o = (TextView) view.findViewById(R$id.tv_mark_content);
        this.f7527p = (UserGradeView) view.findViewById(R$id.user_grade_view);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        m14832w();
        m14833v();
    }

    /* renamed from: t */
    public final UserEntity m14834t() {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(this.f7531t);
        userEntity.setAvatar(this.f7533v);
        userEntity.setName(this.f7532u);
        userEntity.setRole(this.f7535x);
        userEntity.setUserRole(this.f7536y);
        userEntity.setAppId(this.f7505A);
        userEntity.setOpenId(this.f7506B);
        return userEntity;
    }

    /* renamed from: v */
    public final void m14833v() {
        ApiRetrofit.getInstance().getApiService().getUserCardService(new RequestParams().getUserCardParams(this.f7531t)).m484c(new C2736c(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2735b(this.mContext));
    }

    /* renamed from: w */
    public final void m14832w() {
        boolean isAnchor = AppUtils.isAnchor(this.f7536y);
        boolean z = SysConfigInfoManager.getInstance().isEnableUserHomepage() && !TextUtils.isEmpty(this.f7506B) && !TextUtils.isEmpty(this.f7505A);
        this.f7523l.setVisibility(this.f7507C ? 0 : 4);
        this.f7524m.setVisibility(SysConfigInfoManager.getInstance().isEnableAnchorHomepage() ? 0 : 8);
        this.f7515d.setText(this.f7532u);
        if (AppUtils.getGenderRes(this.f7534w) != -1) {
            this.f7514c.setImageResource(AppUtils.getGenderRes(this.f7534w));
        }
        AnchorEntity anchorEntity = this.f7511G;
        if (anchorEntity == null || !isAnchor) {
            this.f7519h.setVisibility(0);
            this.f7518g.setVisibility(8);
            this.f7525n.setVisibility(4);
            this.f7520i.setVisibility(0);
            if (z) {
                this.f7517f.setVisibility(0);
                this.f7522k.setVisibility(8);
                this.f7524m.setVisibility(0);
            } else {
                this.f7517f.setVisibility(8);
            }
        } else {
            this.f7532u = anchorEntity.nickname;
            this.f7534w = anchorEntity.sex;
            this.f7537z = anchorEntity.expGrade;
            this.f7519h.setVisibility(8);
            this.f7517f.setVisibility(0);
            this.f7518g.setVisibility(0);
            this.f7510F = NumberUtils.string2int(this.f7511G.followerCount, 0);
            this.f7516e.setText(getString(R$string.fq_room_id, this.f7511G.liveId));
            this.f7521j.setText(m14839q());
            this.f7522k.setText(this.f7511G.isAttention() ? R$string.fq_home_btn_attention_yes : R$string.fq_home_btn_attention);
            this.f7522k.setVisibility(TextUtils.equals(this.f7511G.userId, UserInfoManager.getInstance().getUserId()) ? 8 : 0);
            this.f7522k.setSelected(this.f7511G.isAttention());
            this.f7524m.setVisibility(z ? 0 : 8);
            if (this.f7509E) {
                this.f7520i.setVisibility(4);
                this.f7525n.setVisibility((TextUtils.equals(this.f7511G.userId, UserInfoManager.getInstance().getUserId()) || !SysConfigInfoManager.getInstance().isEnableReport()) ? 8 : 0);
            } else {
                this.f7520i.setVisibility(0);
                this.f7525n.setVisibility(4);
            }
            if (AppUtils.isAnchorLiveType(this.f7529r)) {
                this.f7523l.setVisibility(8);
                this.f7517f.setVisibility(8);
            } else if (TextUtils.isEmpty(this.f7511G.liveId)) {
                this.f7519h.setVisibility(0);
                this.f7518g.setVisibility(8);
                this.f7525n.setVisibility(4);
                this.f7520i.setVisibility(0);
                if (z) {
                    this.f7522k.setVisibility(8);
                    this.f7524m.setVisibility(0);
                } else {
                    this.f7517f.setVisibility(8);
                }
            }
        }
        if (this.f7519h.getVisibility() == 0) {
            this.f7526o.setText("");
            this.f7527p.m16061a(this.f7537z);
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m14855c(View view) {
        if (this.f7512H != null && isRestrictionUser()) {
            this.f7512H.mo4230b(view);
        }
    }

    /* renamed from: d */
    public /* synthetic */ void m14853d(View view) {
        if (isRestrictionUser()) {
            dismiss();
            AppUtils.onUserHomepageListener(this.mContext, this.f7511G);
        }
    }

    /* renamed from: q */
    public final String m14839q() {
        return getString(R$string.fq_fans) + ConstantUtils.PLACEHOLDER_STR_ONE + AppUtils.formatTenThousandUnit(String.valueOf(this.f7510F));
    }

    /* renamed from: r */
    public String m14837r() {
        return this.f7531t;
    }

    /* renamed from: b */
    public /* synthetic */ void m14859b(View view) {
        if (this.f7512H == null) {
            return;
        }
        if (AppUtils.isAnchorLiveType(this.f7529r)) {
            this.f7512H.mo4228c(view);
        } else if (isRestrictionUser() && this.f7511G != null && AppUtils.isAttentionUser(getContext(), this.f7511G.userId)) {
            this.f7512H.mo4228c(view);
            boolean isSelected = view.isSelected();
            int i = this.f7510F;
            this.f7510F = isSelected ? i + 1 : i - 1;
            if (this.f7510F < 0) {
                this.f7510F = 0;
            }
            this.f7522k.setSelected(isSelected);
            this.f7522k.setText(!isSelected ? R$string.fq_home_btn_attention : R$string.fq_home_btn_attention_yes);
            this.f7521j.setText(m14839q());
        }
    }

    /* renamed from: a */
    public static UserNormalAvatarDialog m14864a(UserEntity userEntity, boolean z, OnUserCardCallback mVar) {
        AnchorEntity formatAnchorEntity = AppUtils.formatAnchorEntity(userEntity);
        if (AppUtils.isAnchor(userEntity.getUserRole())) {
            return m14866a(formatAnchorEntity, 2, z, false, false, mVar);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z);
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
        bundle.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, formatAnchorEntity);
        UserNormalAvatarDialog userNormalAvatarDialog = new UserNormalAvatarDialog();
        userNormalAvatarDialog.setArguments(bundle);
        userNormalAvatarDialog.m14860a(mVar);
        return userNormalAvatarDialog;
    }

    /* renamed from: a */
    public static UserNormalAvatarDialog m14865a(AnchorEntity anchorEntity, OnUserCardCallback mVar) {
        return m14867a(anchorEntity, 2, mVar);
    }

    /* renamed from: a */
    public static UserNormalAvatarDialog m14867a(AnchorEntity anchorEntity, int i, OnUserCardCallback mVar) {
        return m14866a(anchorEntity, i, true, true, true, mVar);
    }

    /* renamed from: a */
    public static UserNormalAvatarDialog m14866a(AnchorEntity anchorEntity, int i, boolean z, boolean z2, boolean z3, OnUserCardCallback mVar) {
        Bundle bundle = new Bundle();
        if (AppUtils.isAnchorLiveType(i)) {
            String str = "1";
            anchorEntity.userRole = str;
            if (!TextUtils.isEmpty(anchorEntity.role)) {
                str = anchorEntity.role;
            }
            anchorEntity.role = str;
        }
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z);
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, z2);
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, z3);
        bundle.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, i);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        UserNormalAvatarDialog userNormalAvatarDialog = new UserNormalAvatarDialog();
        userNormalAvatarDialog.setArguments(bundle);
        userNormalAvatarDialog.m14860a(mVar);
        return userNormalAvatarDialog;
    }

    /* renamed from: b */
    public final List<String> m14856b(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (AppUtils.isAnchor(this.f7535x) || AppUtils.isHouseManager(this.f7535x)) {
            arrayList.add(ConstantUtils.ROLE_ICON_KEY);
        }
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        arrayList.add(ConstantUtils.EXP_GRADE_ICON_KEY);
        return arrayList;
    }

    /* renamed from: a */
    public /* synthetic */ void m14868a(View view) {
        dismiss();
    }

    /* renamed from: a */
    public void m14860a(OnUserCardCallback mVar) {
        this.f7512H = mVar;
    }
}
