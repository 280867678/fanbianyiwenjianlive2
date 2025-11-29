package com.slzhibo.library.p018ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.UserCardEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.p018ui.view.custom.UserCardFunctionView;
import com.slzhibo.library.p018ui.view.custom.UserGradeView;
import com.slzhibo.library.p018ui.view.dialog.UserGuardAvatarDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p316h.p325d.OnUserCardCallback;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.UserGuardAvatarDialog */
/* loaded from: classes2.dex */
public class UserGuardAvatarDialog extends BaseDialogFragment {

    /* renamed from: b */
    public RelativeLayout f7437b;

    /* renamed from: c */
    public ImageView f7438c;

    /* renamed from: d */
    public ImageView f7439d;

    /* renamed from: e */
    public ImageView f7440e;

    /* renamed from: f */
    public ImageView f7441f;

    /* renamed from: g */
    public TextView f7442g;

    /* renamed from: h */
    public TextView f7443h;

    /* renamed from: i */
    public TextView f7444i;

    /* renamed from: j */
    public UserGradeView f7445j;

    /* renamed from: k */
    public UserCardFunctionView f7446k;

    /* renamed from: l */
    public String f7447l;

    /* renamed from: m */
    public String f7448m;

    /* renamed from: n */
    public String f7449n;

    /* renamed from: o */
    public String f7450o;

    /* renamed from: p */
    public String f7451p;

    /* renamed from: q */
    public String f7452q;

    /* renamed from: r */
    public String f7453r;

    /* renamed from: s */
    public String f7454s;

    /* renamed from: t */
    public String f7455t;

    /* renamed from: u */
    public boolean f7456u;

    /* renamed from: v */
    public int f7457v;

    /* renamed from: w */
    public AnchorEntity f7458w;

    /* renamed from: x */
    public String f7459x = "0";

    /* renamed from: y */
    public OnUserCardCallback f7460y;

    /* renamed from: com.slzhibo.library.ui.view.dialog.UserGuardAvatarDialog$a */
    /* loaded from: classes2.dex */
    public class C2728a implements UserCardFunctionView.AbstractC2387b {
        public C2728a() {
        }

        @Override // com.slzhibo.library.p018ui.view.custom.UserCardFunctionView.AbstractC2387b
        /* renamed from: a */
        public void mo14831a() {
            if (UserGuardAvatarDialog.this.f7460y != null) {
                UserGuardAvatarDialog.this.dismiss();
                UserGuardAvatarDialog.this.f7460y.mo4229b(UserGuardAvatarDialog.this.f7458w);
            }
        }

        @Override // com.slzhibo.library.p018ui.view.custom.UserCardFunctionView.AbstractC2387b
        /* renamed from: b */
        public void mo14830b() {
        }

        @Override // com.slzhibo.library.p018ui.view.custom.UserCardFunctionView.AbstractC2387b
        /* renamed from: c */
        public void mo14829c() {
        }

        @Override // com.slzhibo.library.p018ui.view.custom.UserCardFunctionView.AbstractC2387b
        /* renamed from: d */
        public void mo14828d() {
            if (UserGuardAvatarDialog.this.f7460y != null) {
                UserGuardAvatarDialog.this.dismiss();
                UserGuardAvatarDialog.this.f7460y.mo4231a(UserGuardAvatarDialog.this.m14919r(), UserGuardAvatarDialog.this.f7459x);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.UserGuardAvatarDialog$b */
    /* loaded from: classes2.dex */
    public class C2729b extends SimpleRxObserver<UserCardEntity> {
        public C2729b(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(UserCardEntity userCardEntity) {
            UserGuardAvatarDialog.this.f7446k.setVisibility(0);
            boolean isAnchor = AppUtils.isAnchor(UserGuardAvatarDialog.this.f7452q);
            UserGuardAvatarDialog.this.f7459x = userCardEntity == null ? "0" : userCardEntity.getAchievementTotalNum();
            String str = UserGuardAvatarDialog.this.f7453r;
            if (userCardEntity != null && !TextUtils.isEmpty(userCardEntity.getAnchorGrade())) {
                str = userCardEntity.getAnchorGrade();
                isAnchor = true;
            }
            UserGuardAvatarDialog.this.f7446k.m16071a(isAnchor, false, str, userCardEntity);
            if (userCardEntity != null) {
                UserGuardAvatarDialog.this.f7449n = userCardEntity.avatar;
                GlideUtils.loadAvatar(UserGuardAvatarDialog.this.mContext, UserGuardAvatarDialog.this.f7438c, UserGuardAvatarDialog.this.f7449n, R$drawable.fq_ic_placeholder_avatar);
                AppUtils.initUserCardDynamicMark(UserGuardAvatarDialog.this.mContext, UserGuardAvatarDialog.this.f7444i, UserGuardAvatarDialog.this.f7445j, UserGuardAvatarDialog.this.f7451p, UserGuardAvatarDialog.this.f7453r, UserGuardAvatarDialog.this.f7457v, UserGuardAvatarDialog.this.m14935b(userCardEntity.userMark), false);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            UserGuardAvatarDialog.this.f7446k.setVisibility(4);
            UserGuardAvatarDialog.this.f7459x = "0";
            AppUtils.initUserCardDynamicMark(UserGuardAvatarDialog.this.mContext, UserGuardAvatarDialog.this.f7444i, UserGuardAvatarDialog.this.f7445j, UserGuardAvatarDialog.this.f7451p, UserGuardAvatarDialog.this.f7453r, UserGuardAvatarDialog.this.f7457v, UserGuardAvatarDialog.this.m14935b((List<String>) null), false);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            UserGuardAvatarDialog.this.f7446k.setVisibility(4);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.UserGuardAvatarDialog$c */
    /* loaded from: classes2.dex */
    public class C2730c extends ServerResultFunction<UserCardEntity> {
        public C2730c(UserGuardAvatarDialog userGuardAvatarDialog) {
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f7458w = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.f7456u = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, true);
        AnchorEntity anchorEntity = this.f7458w;
        if (anchorEntity != null) {
            this.f7447l = anchorEntity.userId;
            this.f7448m = anchorEntity.nickname;
            this.f7449n = anchorEntity.avatar;
            this.f7450o = anchorEntity.sex;
            String str = anchorEntity.signature;
            this.f7451p = anchorEntity.role;
            this.f7452q = anchorEntity.userRole;
            this.f7453r = anchorEntity.expGrade;
            this.f7454s = anchorEntity.appId;
            this.f7455t = anchorEntity.openId;
            this.f7457v = NumberUtils.string2int(anchorEntity.guardType);
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_live_user_guard_avatar;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.73d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initListener(final View view) {
        super.initListener(view);
        this.f7440e.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.c3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserGuardAvatarDialog.this.m14944a(view, view2);
            }
        });
        this.f7443h.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.e3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserGuardAvatarDialog.this.m14945a(view2);
            }
        });
        view.findViewById(R$id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserGuardAvatarDialog.this.m14938b(view2);
            }
        });
        this.f7446k.setOnFunctionViewListener(new C2728a());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f7437b = (RelativeLayout) view.findViewById(R$id.rl_dialog_bg);
        this.f7438c = (ImageView) view.findViewById(R$id.iv_avatar);
        this.f7439d = (ImageView) view.findViewById(R$id.iv_avatar_bg);
        this.f7440e = (ImageView) view.findViewById(R$id.iv_manage);
        this.f7441f = (ImageView) view.findViewById(R$id.iv_gender);
        this.f7442g = (TextView) view.findViewById(R$id.tv_nick_name);
        this.f7443h = (TextView) view.findViewById(R$id.tv_homepage);
        this.f7446k = (UserCardFunctionView) view.findViewById(R$id.corner_user_grade);
        this.f7444i = (TextView) view.findViewById(R$id.tv_mark_content);
        this.f7445j = (UserGradeView) view.findViewById(R$id.user_grade_view);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        m14917v();
        m14918t();
    }

    /* renamed from: q */
    public String m14920q() {
        return this.f7447l;
    }

    /* renamed from: r */
    public final UserEntity m14919r() {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(this.f7447l);
        userEntity.setAvatar(this.f7449n);
        userEntity.setName(this.f7448m);
        userEntity.setRole(this.f7451p);
        userEntity.setUserRole(this.f7452q);
        userEntity.setAppId(this.f7454s);
        userEntity.setOpenId(this.f7455t);
        return userEntity;
    }

    /* renamed from: t */
    public final void m14918t() {
        ApiRetrofit.getInstance().getApiService().getUserCardService(new RequestParams().getUserCardParams(this.f7447l)).m484c(new C2730c(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2729b(this.mContext));
    }

    /* renamed from: v */
    public final void m14917v() {
        AppUtils.isAnchor(this.f7452q);
        int i = 0;
        this.f7443h.setVisibility(SysConfigInfoManager.getInstance().isEnableUserHomepage() && !TextUtils.isEmpty(this.f7455t) && !TextUtils.isEmpty(this.f7454s) ? 0 : 8);
        this.f7442g.setText(this.f7448m);
        if (AppUtils.getGenderRes(this.f7450o) != -1) {
            this.f7441f.setImageResource(AppUtils.getGenderRes(this.f7450o));
        }
        ImageView imageView = this.f7440e;
        if (!this.f7456u) {
            i = 4;
        }
        imageView.setVisibility(i);
        this.f7437b.setBackgroundResource(AppUtils.isYearGuard(this.f7457v) ? R$drawable.fq_ic_dialog_bg_guard_year : R$drawable.fq_ic_dialog_bg_guard_month);
        this.f7439d.setImageResource(AppUtils.isYearGuard(this.f7457v) ? R$drawable.fq_ic_guard_year_avatar_bg_big : R$drawable.fq_ic_guard_month_avatar_bg_big);
    }

    /* renamed from: b */
    public /* synthetic */ void m14938b(View view) {
        dismiss();
    }

    /* renamed from: a */
    public static UserGuardAvatarDialog m14943a(UserEntity userEntity, boolean z, OnUserCardCallback mVar) {
        AnchorEntity formatAnchorEntity = AppUtils.formatAnchorEntity(userEntity);
        Bundle bundle = new Bundle();
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, formatAnchorEntity);
        UserGuardAvatarDialog userGuardAvatarDialog = new UserGuardAvatarDialog();
        userGuardAvatarDialog.setArguments(bundle);
        userGuardAvatarDialog.m14939a(mVar);
        return userGuardAvatarDialog;
    }

    /* renamed from: b */
    public final List<String> m14935b(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (AppUtils.isAnchor(this.f7451p) || AppUtils.isHouseManager(this.f7451p)) {
            arrayList.add(ConstantUtils.ROLE_ICON_KEY);
        }
        if (AppUtils.isGuardUser(this.f7457v)) {
            arrayList.add(ConstantUtils.GUARD_TYPE_ICON_KEY);
        }
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        arrayList.add(ConstantUtils.EXP_GRADE_ICON_KEY);
        return arrayList;
    }

    /* renamed from: a */
    public /* synthetic */ void m14944a(View view, View view2) {
        if (this.f7460y != null && isRestrictionUser()) {
            this.f7460y.mo4230b(view);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m14945a(View view) {
        if (isRestrictionUser()) {
            dismiss();
            UserEntity userEntity = new UserEntity();
            userEntity.setUserId(this.f7447l);
            userEntity.setAvatar(this.f7449n);
            userEntity.setName(this.f7448m);
            userEntity.setSex(this.f7450o);
            userEntity.setExpGrade(this.f7453r);
            userEntity.setRole(this.f7451p);
            userEntity.setAppId(this.f7454s);
            userEntity.setOpenId(this.f7455t);
            AppUtils.onUserHomepageListener(this.mContext, userEntity);
        }
    }

    /* renamed from: a */
    public void m14939a(OnUserCardCallback mVar) {
        this.f7460y = mVar;
    }
}
