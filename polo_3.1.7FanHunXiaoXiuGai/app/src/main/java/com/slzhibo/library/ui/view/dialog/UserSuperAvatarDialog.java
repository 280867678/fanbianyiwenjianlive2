package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.p001v4.content.ContextCompat;
import android.support.transition.Transition;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.UserCardEntity;
import com.slzhibo.library.ui.view.custom.UserNickNameGradeView;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.UserSuperAvatarDialog */
/* loaded from: classes2.dex */
public class UserSuperAvatarDialog extends BaseDialogFragment {

    /* renamed from: b */
    public ImageView f7540b;

    /* renamed from: c */
    public ImageView f7541c;

    /* renamed from: d */
    public UserNickNameGradeView f7542d;

    /* renamed from: e */
    public TextView f7543e;

    /* renamed from: f */
    public TextView f7544f;

    /* renamed from: g */
    public ImageView f7545g;

    /* renamed from: h */
    public String f7546h;

    /* renamed from: com.slzhibo.library.ui.view.dialog.UserSuperAvatarDialog$a */
    /* loaded from: classes2.dex */
    public class C2737a extends SimpleRxObserver<UserCardEntity> {
        public C2737a(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(UserCardEntity userCardEntity) {
            if (userCardEntity != null) {
                GlideUtils.loadAvatar(UserSuperAvatarDialog.this.getActivity(), UserSuperAvatarDialog.this.f7540b, userCardEntity.avatar, 6, ContextCompat.getColor(UserSuperAvatarDialog.this.mContext, R$color.fq_colorWhite));
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.UserSuperAvatarDialog$b */
    /* loaded from: classes2.dex */
    public class C2738b extends ServerResultFunction<UserCardEntity> {
        public C2738b(UserSuperAvatarDialog userSuperAvatarDialog) {
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f7546h = bundle.getString(Transition.MATCH_ID_STR);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_live_super_avatar;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f7540b = (ImageView) view.findViewById(R$id.iv_avatar);
        this.f7541c = (ImageView) view.findViewById(R$id.iv_avatar_bg);
        this.f7542d = (UserNickNameGradeView) view.findViewById(R$id.user_nickname);
        this.f7543e = (TextView) view.findViewById(R$id.tv_id);
        this.f7544f = (TextView) view.findViewById(R$id.tv_tips);
        this.f7545g = (ImageView) view.findViewById(R$id.iv_guard_type);
        this.f7543e.setText(getString(R$string.fq_live_room_id, getArgumentsString(Transition.MATCH_ID_STR)));
        this.f7544f.setText(R$string.fq_avatar_dialog_sign_tips);
        this.f7542d.m16057a(getArgumentsString("name"), R$color.fq_text_white_color, getArgumentsString("sex"), getArgumentsString("audienceExpGrade"));
        if (AppUtils.isGuardUser(getArgumentsInt("targetGuardType"))) {
            this.f7541c.setImageResource(AppUtils.isYearGuard(getArgumentsInt("targetGuardType")) ? R$drawable.fq_ic_guard_year_avatar_bg_big : R$drawable.fq_ic_guard_month_avatar_bg_big);
            this.f7545g.setImageResource(AppUtils.isYearGuard(getArgumentsInt("targetGuardType")) ? R$drawable.fq_ic_live_msg_year_guard : R$drawable.fq_ic_live_msg_mouth_guard);
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        m14823q();
    }

    /* renamed from: q */
    public final void m14823q() {
        ApiRetrofit.getInstance().getApiService().getUserCardService(new RequestParams().getUserCardParams(this.f7546h)).m484c(new C2738b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2737a(this.mContext));
    }

    /* renamed from: a */
    public static UserSuperAvatarDialog m14825a(String str, String str2, String str3, String str4, String str5, int i) {
        Bundle bundle = new Bundle();
        bundle.putString(Transition.MATCH_ID_STR, str);
        bundle.putString("name", str2);
        bundle.putString("sex", str3);
        bundle.putString("tips", str4);
        bundle.putString("audienceExpGrade", str5);
        bundle.putInt("targetGuardType", i);
        UserSuperAvatarDialog userSuperAvatarDialog = new UserSuperAvatarDialog();
        userSuperAvatarDialog.setArguments(bundle);
        return userSuperAvatarDialog;
    }
}
