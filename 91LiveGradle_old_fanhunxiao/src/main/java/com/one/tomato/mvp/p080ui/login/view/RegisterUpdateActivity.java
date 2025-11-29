package com.one.tomato.mvp.p080ui.login.view;

import android.content.Context;
import android.content.Intent;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.permissions.RxPermissions;
import com.one.tomato.R$id;
import com.one.tomato.entity.p079db.UserInfo;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.p080ui.login.impl.IRegisterUpdateContact$IRegisterUpdateView;
import com.one.tomato.mvp.p080ui.login.presenter.RegisterUpdatePresenter;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.thirdpart.pictureselector.SelectPicTypeUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.TTUtil;
import com.one.tomato.widget.ClearEditText;
import com.slzhibo.library.SLLiveSDK;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: com.one.tomato.mvp.ui.login.view.RegisterUpdateActivity */
/* compiled from: RegisterUpdateActivity.kt */
public final class RegisterUpdateActivity extends MvpBaseActivity<IRegisterUpdateContact$IRegisterUpdateView, RegisterUpdatePresenter> implements IRegisterUpdateContact$IRegisterUpdateView {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private List<? extends LocalMedia> selectList = new ArrayList();
    private SelectPicTypeUtil selectPicTypeUtil;
    private String tempLocalImg;
    private TTUtil ttUtil;
    public UserInfo userInfo;

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_register_update;
    }

    /* renamed from: com.one.tomato.mvp.ui.login.view.RegisterUpdateActivity$Companion */
    /* compiled from: RegisterUpdateActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent();
            intent.setClass(context, RegisterUpdateActivity.class);
            context.startActivity(intent);
        }
    }

    public final UserInfo getUserInfo() {
        UserInfo userInfo2 = this.userInfo;
        if (userInfo2 != null) {
            return userInfo2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userInfo");
        throw null;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public RegisterUpdatePresenter createPresenter() {
        return new RegisterUpdatePresenter();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        addListener();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        UserInfo userInfo2 = DBUtil.getUserInfo();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "DBUtil.getUserInfo()");
        this.userInfo = userInfo2;
        this.selectPicTypeUtil = new SelectPicTypeUtil(this);
    }

    private final void addListener() {
        ((ImageView) _$_findCachedViewById(R$id.iv_back)).setOnClickListener(new RegisterUpdateActivity$addListener$1(this));
        ((ConstraintLayout) _$_findCachedViewById(R$id.cl_male)).setOnClickListener(new RegisterUpdateActivity$addListener$2(this));
        ((ConstraintLayout) _$_findCachedViewById(R$id.cl_female)).setOnClickListener(new RegisterUpdateActivity$addListener$3(this));
        ((ImageView) _$_findCachedViewById(R$id.iv_head)).setOnClickListener(new RegisterUpdateActivity$addListener$4(this));
        ((TextView) _$_findCachedViewById(R$id.tv_finish)).setOnClickListener(new RegisterUpdateActivity$addListener$5(this));
    }

    /* access modifiers changed from: private */
    public final void changeUi(String str) {
        ConstraintLayout constraintLayout = (ConstraintLayout) _$_findCachedViewById(R$id.cl_sex);
        Intrinsics.checkExpressionValueIsNotNull(constraintLayout, "cl_sex");
        constraintLayout.setVisibility(8);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_head);
        Intrinsics.checkExpressionValueIsNotNull(constraintLayout2, "cl_head");
        constraintLayout2.setVisibility(0);
        UserInfo userInfo2 = this.userInfo;
        if (userInfo2 != null) {
            userInfo2.setSex(str);
            int hashCode = str.hashCode();
            if (hashCode != 49) {
                if (hashCode == 50 && str.equals("2")) {
                    ((ImageView) _$_findCachedViewById(R$id.iv_head)).setImageResource(R.drawable.default_head_female);
                }
            } else if (str.equals("1")) {
                ((ImageView) _$_findCachedViewById(R$id.iv_head)).setImageResource(R.drawable.default_head_male);
            }
            ClearEditText clearEditText = (ClearEditText) _$_findCachedViewById(R$id.et_nick);
            UserInfo userInfo3 = this.userInfo;
            if (userInfo3 != null) {
                clearEditText.setHint(userInfo3.getName());
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("userInfo");
                throw null;
            }
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("userInfo");
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public final void openPhoto() {
        new RxPermissions(this).request("android.permission.CAMERA").subscribe(new RegisterUpdateActivity$openPhoto$1(this));
    }

    /* access modifiers changed from: private */
    public final void updateUserInfo() {
        showWaitingDialog();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, Integer.valueOf(DBUtil.getMemberId()));
        UserInfo userInfo2 = this.userInfo;
        if (userInfo2 != null) {
            linkedHashMap.put("sex", userInfo2.getSex());
            if (!TextUtils.isEmpty(this.tempLocalImg)) {
                UserInfo userInfo3 = this.userInfo;
                if (userInfo3 != null) {
                    linkedHashMap.put("avatar", userInfo3.getAvatar());
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("userInfo");
                    throw null;
                }
            }
            ClearEditText clearEditText = (ClearEditText) _$_findCachedViewById(R$id.et_nick);
            Intrinsics.checkExpressionValueIsNotNull(clearEditText, "et_nick");
            String obj = clearEditText.getText().toString();
            if (obj != null) {
                String obj2 = StringsKt__StringsKt.trim(obj).toString();
                if (!TextUtils.isEmpty(obj2)) {
                    UserInfo userInfo4 = this.userInfo;
                    if (userInfo4 != null) {
                        userInfo4.setName(obj2);
                        linkedHashMap.put("name", obj2);
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("userInfo");
                        throw null;
                    }
                }
                RegisterUpdatePresenter registerUpdatePresenter = (RegisterUpdatePresenter) getMPresenter();
                if (registerUpdatePresenter != null) {
                    registerUpdatePresenter.requestUpdateUserInfo(linkedHashMap);
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        Intrinsics.throwUninitializedPropertyAccessException("userInfo");
        throw null;
    }

    @Override // com.one.tomato.mvp.p080ui.login.impl.IRegisterUpdateContact$IRegisterUpdateView
    public void handleUpdateUserInfo() {
        hideWaitingDialog();
        UserInfo userInfo2 = this.userInfo;
        if (userInfo2 != null) {
            DBUtil.saveUserInfo(userInfo2);
            StringBuilder sb = new StringBuilder();
            DomainServer instance = DomainServer.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
            sb.append(instance.getTtViewPicture());
            UserInfo userInfo3 = this.userInfo;
            if (userInfo3 != null) {
                sb.append(userInfo3.getAvatar());
                SLLiveSDK.getSingleton().onUpdateUserAvatar(this, sb.toString());
                SLLiveSDK singleton = SLLiveSDK.getSingleton();
                UserInfo userInfo4 = this.userInfo;
                if (userInfo4 != null) {
                    singleton.onUpdateUserNickName(this, userInfo4.getName());
                    SLLiveSDK singleton2 = SLLiveSDK.getSingleton();
                    UserInfo userInfo5 = this.userInfo;
                    if (userInfo5 != null) {
                        singleton2.onUpdateUserSex(this, userInfo5.getSex());
                        finish();
                        return;
                    }
                    Intrinsics.throwUninitializedPropertyAccessException("userInfo");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("userInfo");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("userInfo");
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userInfo");
        throw null;
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.FragmentActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 188) {
            List<LocalMedia> obtainMultipleResult = PictureSelector.obtainMultipleResult(intent);
            Intrinsics.checkExpressionValueIsNotNull(obtainMultipleResult, "PictureSelector.obtainMultipleResult(data)");
            this.selectList = obtainMultipleResult;
            for (LocalMedia localMedia : this.selectList) {
                Log.i("图片-----》", localMedia.getPath());
            }
            uploadAvatar();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: com.one.tomato.utils.TTUtil */
    /* JADX WARN: Multi-variable type inference failed */
    private final void uploadAvatar() {
        this.ttUtil = new TTUtil(2, new RegisterUpdateActivity$uploadAvatar$1(this));
        TTUtil tTUtil = this.ttUtil;
        if (tTUtil != 0) {
            tTUtil.getStsToken(this.selectList);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
