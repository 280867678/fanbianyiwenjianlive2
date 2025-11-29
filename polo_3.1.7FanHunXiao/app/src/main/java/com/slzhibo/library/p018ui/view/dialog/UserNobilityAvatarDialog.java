package com.slzhibo.library.p018ui.view.dialog;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.DrawableRes;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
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
import com.slzhibo.library.p018ui.view.dialog.UserNobilityAvatarDialog;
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
import p067e.p099b.p100a.p102b.ConvertUtils;
import p067e.p304t.p305a.p316h.p325d.OnUserCardCallback;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog */
/* loaded from: classes2.dex */
public class UserNobilityAvatarDialog extends BaseDialogFragment {

    /* renamed from: A */
    public String f7463A;

    /* renamed from: B */
    public String f7464B;

    /* renamed from: C */
    public String f7465C;

    /* renamed from: D */
    public String f7466D;

    /* renamed from: E */
    public String f7467E;

    /* renamed from: F */
    public boolean f7468F;

    /* renamed from: G */
    public int f7469G;

    /* renamed from: H */
    public int f7470H;

    /* renamed from: L */
    public AnchorEntity f7474L;

    /* renamed from: O */
    public OnUserCardCallback f7477O;

    /* renamed from: b */
    public RelativeLayout f7478b;

    /* renamed from: c */
    public FrameLayout f7479c;

    /* renamed from: d */
    public ImageView f7480d;

    /* renamed from: e */
    public ImageView f7481e;

    /* renamed from: f */
    public ImageView f7482f;

    /* renamed from: g */
    public ImageView f7483g;

    /* renamed from: h */
    public ImageView f7484h;

    /* renamed from: i */
    public ImageView f7485i;

    /* renamed from: j */
    public TextView f7486j;

    /* renamed from: k */
    public TextView f7487k;

    /* renamed from: l */
    public LinearLayout f7488l;

    /* renamed from: m */
    public LinearLayout f7489m;

    /* renamed from: n */
    public LinearLayout f7490n;

    /* renamed from: o */
    public TextView f7491o;

    /* renamed from: p */
    public TextView f7492p;

    /* renamed from: q */
    public TextView f7493q;

    /* renamed from: r */
    public TextView f7494r;

    /* renamed from: s */
    public TextView f7495s;

    /* renamed from: t */
    public TextView f7496t;

    /* renamed from: u */
    public UserGradeView f7497u;

    /* renamed from: v */
    public UserCardFunctionView f7498v;

    /* renamed from: w */
    public String f7499w;

    /* renamed from: x */
    public String f7500x;

    /* renamed from: y */
    public String f7501y;

    /* renamed from: z */
    public String f7502z;

    /* renamed from: I */
    public boolean f7471I = false;

    /* renamed from: J */
    public boolean f7472J = false;

    /* renamed from: K */
    public int f7473K = 0;

    /* renamed from: M */
    public String f7475M = "0";

    /* renamed from: N */
    public int f7476N = 2;

    /* renamed from: com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog$a */
    /* loaded from: classes2.dex */
    public class C2731a implements UserCardFunctionView.AbstractC2387b {
        public C2731a() {
        }

        @Override // com.slzhibo.library.p018ui.view.custom.UserCardFunctionView.AbstractC2387b
        /* renamed from: a */
        public void mo14831a() {
            if (UserNobilityAvatarDialog.this.f7477O != null) {
                UserNobilityAvatarDialog.this.dismiss();
                UserNobilityAvatarDialog.this.f7477O.mo4229b(UserNobilityAvatarDialog.this.f7474L);
            }
        }

        @Override // com.slzhibo.library.p018ui.view.custom.UserCardFunctionView.AbstractC2387b
        /* renamed from: b */
        public void mo14830b() {
            if (UserNobilityAvatarDialog.this.f7477O != null) {
                UserNobilityAvatarDialog.this.f7477O.mo4236a();
            }
        }

        @Override // com.slzhibo.library.p018ui.view.custom.UserCardFunctionView.AbstractC2387b
        /* renamed from: c */
        public void mo14829c() {
            if (UserNobilityAvatarDialog.this.isRestrictionUser() && !AppUtils.isAnchorLiveType(UserNobilityAvatarDialog.this.f7476N)) {
                UserNobilityAvatarDialog.this.dismiss();
                Intent intent = new Intent(UserNobilityAvatarDialog.this.mContext, AnchorImpressionActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ITEM, AppUtils.getAnchorImpressionEntity(UserNobilityAvatarDialog.this.f7474L));
                UserNobilityAvatarDialog.this.mContext.startActivity(intent);
            }
        }

        @Override // com.slzhibo.library.p018ui.view.custom.UserCardFunctionView.AbstractC2387b
        /* renamed from: d */
        public void mo14828d() {
            if (UserNobilityAvatarDialog.this.f7477O != null) {
                UserNobilityAvatarDialog.this.dismiss();
                UserNobilityAvatarDialog.this.f7477O.mo4231a(UserNobilityAvatarDialog.this.m14874t(), UserNobilityAvatarDialog.this.f7475M);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog$b */
    /* loaded from: classes2.dex */
    public class C2732b extends SimpleRxObserver<UserCardEntity> {
        public C2732b(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(UserCardEntity userCardEntity) {
            boolean z;
            UserNobilityAvatarDialog.this.f7498v.setVisibility(0);
            boolean isAnchor = AppUtils.isAnchor(UserNobilityAvatarDialog.this.f7464B);
            boolean z2 = isAnchor && UserNobilityAvatarDialog.this.f7471I;
            UserNobilityAvatarDialog.this.f7475M = userCardEntity == null ? "0" : userCardEntity.getAchievementTotalNum();
            String str = UserNobilityAvatarDialog.this.f7465C;
            if (userCardEntity == null || TextUtils.isEmpty(userCardEntity.getAnchorGrade())) {
                z = isAnchor;
            } else {
                str = userCardEntity.getAnchorGrade();
                z = true;
            }
            UserNobilityAvatarDialog.this.f7498v.m16072a(z, z2, str, UserNobilityAvatarDialog.this.f7470H, userCardEntity);
            if (userCardEntity != null) {
                UserNobilityAvatarDialog.this.f7501y = userCardEntity.avatar;
                GlideUtils.loadAvatar(UserNobilityAvatarDialog.this.mContext, UserNobilityAvatarDialog.this.f7482f, UserNobilityAvatarDialog.this.f7501y, R$drawable.fq_ic_placeholder_avatar);
                AppUtils.initUserCardDynamicMark(UserNobilityAvatarDialog.this.mContext, UserNobilityAvatarDialog.this.f7496t, UserNobilityAvatarDialog.this.f7497u, UserNobilityAvatarDialog.this.f7463A, UserNobilityAvatarDialog.this.f7465C, UserNobilityAvatarDialog.this.f7469G, UserNobilityAvatarDialog.this.m14900b(userCardEntity.userMark), true);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            UserNobilityAvatarDialog.this.f7498v.setVisibility(4);
            UserNobilityAvatarDialog.this.f7475M = "0";
            AppUtils.initUserCardDynamicMark(UserNobilityAvatarDialog.this.mContext, UserNobilityAvatarDialog.this.f7496t, UserNobilityAvatarDialog.this.f7497u, UserNobilityAvatarDialog.this.f7463A, UserNobilityAvatarDialog.this.f7465C, UserNobilityAvatarDialog.this.f7469G, UserNobilityAvatarDialog.this.m14900b((List<String>) null), true);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            UserNobilityAvatarDialog.this.f7498v.setVisibility(4);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog$c */
    /* loaded from: classes2.dex */
    public class C2733c extends ServerResultFunction<UserCardEntity> {
        public C2733c(UserNobilityAvatarDialog userNobilityAvatarDialog) {
        }
    }

    /* renamed from: a */
    public final int m14915a(int i) {
        switch (i) {
            case 1:
                return 12;
            case 2:
            case 3:
                return 25;
            case 4:
                return 20;
            case 5:
                return 25;
            case 6:
                return 35;
            case 7:
                return 30;
            default:
                return 12;
        }
    }

    /* renamed from: c */
    public final int m14899c(int i) {
        if (i == 1 || i == 2) {
            return 10;
        }
        return (i == 4 || i == 5 || i == 6 || i == 7) ? 12 : 15;
    }

    /* renamed from: d */
    public final int m14895d(int i) {
        if (i == 1 || i == 2) {
            return 8;
        }
        if (i != 4) {
            return (i == 5 || i == 7) ? 12 : 15;
        }
        return 10;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f7474L = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.f7468F = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, true);
        this.f7472J = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
        this.f7471I = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
        this.f7476N = bundle.getInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
        AnchorEntity anchorEntity = this.f7474L;
        if (anchorEntity != null) {
            this.f7499w = anchorEntity.userId;
            this.f7500x = anchorEntity.nickname;
            this.f7501y = anchorEntity.avatar;
            this.f7502z = anchorEntity.sex;
            String str = anchorEntity.signature;
            this.f7463A = anchorEntity.role;
            this.f7464B = anchorEntity.userRole;
            this.f7465C = anchorEntity.expGrade;
            this.f7466D = anchorEntity.appId;
            this.f7467E = anchorEntity.openId;
            this.f7469G = NumberUtils.string2int(anchorEntity.guardType);
            this.f7470H = this.f7474L.nobilityType;
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_live_nobility_avatar;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.83d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f7495s.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.g3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserNobilityAvatarDialog.this.m14914a(view2);
            }
        });
        this.f7494r.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.j3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserNobilityAvatarDialog.this.m14904b(view2);
            }
        });
        view.findViewById(R$id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.f3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserNobilityAvatarDialog.this.m14898c(view2);
            }
        });
        this.f7491o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.h3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserNobilityAvatarDialog.this.m14894d(view2);
            }
        });
        this.f7493q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.i3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserNobilityAvatarDialog.this.m14892e(view2);
            }
        });
        this.f7498v.setOnFunctionViewListener(new C2731a());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f7478b = (RelativeLayout) view.findViewById(R$id.rl_content_bg);
        this.f7479c = (FrameLayout) view.findViewById(R$id.fl_avatar_bg);
        this.f7480d = (ImageView) view.findViewById(R$id.iv_card_bg);
        this.f7481e = (ImageView) view.findViewById(R$id.iv_card_frame);
        this.f7482f = (ImageView) view.findViewById(R$id.iv_avatar);
        this.f7483g = (ImageView) view.findViewById(R$id.iv_badge);
        this.f7484h = (ImageView) view.findViewById(R$id.iv_gender);
        this.f7485i = (ImageView) view.findViewById(R$id.iv_close);
        this.f7486j = (TextView) view.findViewById(R$id.tv_nick_name);
        this.f7487k = (TextView) view.findViewById(R$id.tv_room_number);
        this.f7488l = (LinearLayout) view.findViewById(R$id.ll_attention_bg);
        this.f7489m = (LinearLayout) view.findViewById(R$id.ll_attention_fans_bg);
        this.f7490n = (LinearLayout) view.findViewById(R$id.ll_user_icon_bg);
        this.f7495s = (TextView) view.findViewById(R$id.tv_manage);
        this.f7494r = (TextView) view.findViewById(R$id.tv_know);
        this.f7491o = (TextView) view.findViewById(R$id.tv_attention);
        this.f7493q = (TextView) view.findViewById(R$id.tv_homepage);
        this.f7492p = (TextView) view.findViewById(R$id.tv_fans_num);
        this.f7498v = (UserCardFunctionView) view.findViewById(R$id.corner_user_grade);
        this.f7496t = (TextView) view.findViewById(R$id.tv_mark_content);
        this.f7497u = (UserGradeView) view.findViewById(R$id.user_grade_view);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        m14870w();
        m14871v();
    }

    /* renamed from: v */
    public final void m14871v() {
        ApiRetrofit.getInstance().getApiService().getUserCardService(new RequestParams().getUserCardParams(this.f7499w)).m484c(new C2733c(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2732b(this.mContext));
    }

    /* renamed from: w */
    public final void m14870w() {
        boolean isAnchor = AppUtils.isAnchor(this.f7464B);
        boolean z = SysConfigInfoManager.getInstance().isEnableUserHomepage() && !TextUtils.isEmpty(this.f7467E) && !TextUtils.isEmpty(this.f7466D);
        int i = 4;
        this.f7494r.setVisibility(AppUtils.isEnableNobility() ? 0 : 4);
        this.f7493q.setVisibility(SysConfigInfoManager.getInstance().isEnableAnchorHomepage() ? 0 : 8);
        m14903b(this.f7478b, this.f7470H);
        m14897c(this.f7480d, ConvertUtils.m10356a(m14915a(this.f7470H)));
        m14897c(this.f7495s, ConvertUtils.m10356a(m14895d(this.f7470H)));
        m14897c(this.f7485i, ConvertUtils.m10356a(m14899c(this.f7470H)));
        this.f7479c.setBackgroundResource(AppUtils.getNobilityAvatarBgDrawableRes(this.f7470H));
        this.f7480d.setImageResource(AppUtils.getNobilityCardBgDrawableRes(this.f7470H));
        this.f7483g.setImageResource(AppUtils.getNobilityBadgeDrawableRes(this.f7470H));
        this.f7481e.setImageResource(m14905b(this.f7470H));
        TextView textView = this.f7495s;
        if (this.f7468F) {
            i = 0;
        }
        textView.setVisibility(i);
        this.f7486j.setText(this.f7500x);
        if (AppUtils.getGenderRes(this.f7502z) != -1) {
            this.f7484h.setImageResource(AppUtils.getGenderRes(this.f7502z));
        }
        AnchorEntity anchorEntity = this.f7474L;
        if (anchorEntity == null || !isAnchor) {
            this.f7490n.setVisibility(0);
            this.f7489m.setVisibility(8);
            if (z) {
                this.f7488l.setVisibility(0);
                this.f7491o.setVisibility(8);
                this.f7493q.setVisibility(0);
            } else {
                this.f7488l.setVisibility(8);
            }
        } else {
            this.f7500x = anchorEntity.nickname;
            this.f7502z = anchorEntity.sex;
            this.f7465C = anchorEntity.expGrade;
            this.f7490n.setVisibility(8);
            this.f7488l.setVisibility(0);
            this.f7489m.setVisibility(0);
            this.f7487k.setText(getString(R$string.fq_room_id, this.f7474L.liveId));
            this.f7495s.setText(this.f7472J ? R$string.fq_report : R$string.fq_manage);
            if (this.f7472J) {
                this.f7495s.setVisibility((TextUtils.equals(this.f7474L.userId, UserInfoManager.getInstance().getUserId()) || !SysConfigInfoManager.getInstance().isEnableReport()) ? 8 : 0);
            } else {
                this.f7495s.setVisibility((!this.f7468F || TextUtils.equals(this.f7474L.userId, UserInfoManager.getInstance().getUserId())) ? 8 : 0);
            }
            this.f7473K = NumberUtils.string2int(this.f7474L.followerCount, 0);
            this.f7492p.setText(m14879q());
            this.f7491o.setText(this.f7474L.isAttention() ? R$string.fq_home_btn_attention_yes : R$string.fq_home_btn_attention);
            this.f7491o.setVisibility(TextUtils.equals(this.f7474L.userId, UserInfoManager.getInstance().getUserId()) ? 8 : 0);
            this.f7491o.setSelected(this.f7474L.isAttention());
            this.f7493q.setVisibility(z ? 0 : 8);
            if (AppUtils.isAnchorLiveType(this.f7476N)) {
                this.f7495s.setVisibility(8);
                this.f7488l.setVisibility(8);
            } else {
                if (TextUtils.isEmpty(this.f7474L.liveId)) {
                    this.f7490n.setVisibility(0);
                    this.f7489m.setVisibility(8);
                }
                if (z) {
                    this.f7488l.setVisibility(0);
                    this.f7491o.setVisibility(8);
                    this.f7493q.setVisibility(0);
                } else {
                    this.f7488l.setVisibility(8);
                }
            }
        }
        if (this.f7490n.getVisibility() == 0) {
            this.f7496t.setText("");
            this.f7497u.m16060a(this.f7465C, true);
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m14898c(View view) {
        dismiss();
    }

    /* renamed from: d */
    public /* synthetic */ void m14894d(View view) {
        if (this.f7477O != null && isRestrictionUser() && this.f7474L != null && AppUtils.isAttentionUser(getContext(), this.f7474L.userId)) {
            this.f7477O.mo4228c(view);
            boolean isSelected = view.isSelected();
            int i = this.f7473K;
            this.f7473K = isSelected ? i + 1 : i - 1;
            if (this.f7473K < 0) {
                this.f7473K = 0;
            }
            this.f7491o.setSelected(isSelected);
            this.f7491o.setText(!isSelected ? R$string.fq_home_btn_attention : R$string.fq_home_btn_attention_yes);
            this.f7492p.setText(m14879q());
        }
    }

    /* renamed from: e */
    public /* synthetic */ void m14892e(View view) {
        if (isRestrictionUser()) {
            dismiss();
            if (AppUtils.isAnchor(this.f7464B)) {
                AppUtils.onUserHomepageListener(this.mContext, this.f7474L);
                return;
            }
            AppUtils.onUserHomepageListener(this.mContext, AppUtils.formatUserEntity(this.f7474L));
        }
    }

    /* renamed from: q */
    public final String m14879q() {
        return getString(R$string.fq_fans) + ConstantUtils.PLACEHOLDER_STR_ONE + AppUtils.formatTenThousandUnit(String.valueOf(this.f7473K));
    }

    /* renamed from: r */
    public String m14877r() {
        return this.f7499w;
    }

    /* renamed from: t */
    public final UserEntity m14874t() {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(this.f7499w);
        userEntity.setAvatar(this.f7501y);
        userEntity.setName(this.f7500x);
        userEntity.setRole(this.f7463A);
        userEntity.setUserRole(this.f7464B);
        userEntity.setAppId(this.f7466D);
        userEntity.setOpenId(this.f7467E);
        return userEntity;
    }

    /* renamed from: b */
    public /* synthetic */ void m14904b(View view) {
        if (isRestrictionUser() && !AppUtils.isAnchorLiveType(this.f7476N)) {
            dismiss();
            OnUserCardCallback mVar = this.f7477O;
            if (mVar != null) {
                mVar.mo4235a(view);
            }
        }
    }

    /* renamed from: c */
    public final void m14897c(View view, int i) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    public static UserNobilityAvatarDialog m14910a(UserEntity userEntity, boolean z, OnUserCardCallback mVar) {
        AnchorEntity formatAnchorEntity = AppUtils.formatAnchorEntity(userEntity);
        if (AppUtils.isAnchor(userEntity.getUserRole())) {
            return m14912a(formatAnchorEntity, 2, z, false, false, mVar);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z);
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
        bundle.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, formatAnchorEntity);
        UserNobilityAvatarDialog userNobilityAvatarDialog = new UserNobilityAvatarDialog();
        userNobilityAvatarDialog.setArguments(bundle);
        userNobilityAvatarDialog.m14906a(mVar);
        return userNobilityAvatarDialog;
    }

    /* renamed from: b */
    public final List<String> m14900b(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (AppUtils.isAnchor(this.f7463A) || AppUtils.isHouseManager(this.f7463A)) {
            arrayList.add(ConstantUtils.ROLE_ICON_KEY);
        }
        if (AppUtils.isGuardUser(this.f7469G)) {
            arrayList.add(ConstantUtils.GUARD_TYPE_ICON_KEY);
        }
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        arrayList.add(ConstantUtils.EXP_GRADE_ICON_KEY);
        return arrayList;
    }

    /* renamed from: a */
    public static UserNobilityAvatarDialog m14911a(AnchorEntity anchorEntity, OnUserCardCallback mVar) {
        return m14913a(anchorEntity, 2, mVar);
    }

    /* renamed from: b */
    public final void m14903b(View view, int i) {
        int a = ConvertUtils.m10356a((i == 1 || i == 2) ? 10 : 13);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.leftMargin = a;
        layoutParams.rightMargin = a;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    public static UserNobilityAvatarDialog m14913a(AnchorEntity anchorEntity, int i, OnUserCardCallback mVar) {
        return m14912a(anchorEntity, i, true, true, true, mVar);
    }

    /* renamed from: a */
    public static UserNobilityAvatarDialog m14912a(AnchorEntity anchorEntity, int i, boolean z, boolean z2, boolean z3, OnUserCardCallback mVar) {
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
        UserNobilityAvatarDialog userNobilityAvatarDialog = new UserNobilityAvatarDialog();
        userNobilityAvatarDialog.setArguments(bundle);
        userNobilityAvatarDialog.m14906a(mVar);
        return userNobilityAvatarDialog;
    }

    @DrawableRes
    /* renamed from: b */
    public final int m14905b(int i) {
        switch (i) {
            case 1:
                return R$drawable.fq_ic_nobility_card_frame_1;
            case 2:
                return R$drawable.fq_ic_nobility_card_frame_2;
            case 3:
                return R$drawable.fq_ic_nobility_card_frame_3;
            case 4:
                return R$drawable.fq_ic_nobility_card_frame_4;
            case 5:
                return R$drawable.fq_ic_nobility_card_frame_5;
            case 6:
                return R$drawable.fq_ic_nobility_card_frame_6;
            case 7:
                return R$drawable.fq_ic_nobility_card_frame_7;
            default:
                return R$drawable.fq_ic_nobility_card_frame_1;
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m14914a(View view) {
        if (this.f7477O != null && isRestrictionUser()) {
            this.f7477O.mo4230b(view);
        }
    }

    /* renamed from: a */
    public void m14906a(OnUserCardCallback mVar) {
        this.f7477O = mVar;
    }
}
