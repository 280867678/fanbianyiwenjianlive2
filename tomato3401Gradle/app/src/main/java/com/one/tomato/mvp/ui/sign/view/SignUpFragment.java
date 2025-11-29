package com.one.tomato.mvp.ui.sign.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.entity.LocalMedia;
import com.one.tomato.R$id;
import com.one.tomato.dialog.PublishPostDialog;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.PublishInfo;
import com.one.tomato.entity.SignUpRecord;
import com.one.tomato.entity.db.SignUpConfig;
import com.one.tomato.entity.db.UserInfo;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseFragment;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.up.view.UpHomeActivity;
import com.one.tomato.ui.publish.PublishActivity;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.FormatUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SignUpFragment.kt */
/* loaded from: classes3.dex */
public final class SignUpFragment extends MvpBaseFragment<IBaseView, MvpBasePresenter<IBaseView>> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private PublishPostDialog publishPostDialog;
    private SignUpConfig signUpConfig;
    private SignUpRecord signUpRecord;
    private int status;
    private UserInfo userInfo;

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public int createLayoutID() {
        return R.layout.fragment_sign_up;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public static final /* synthetic */ SignUpConfig access$getSignUpConfig$p(SignUpFragment signUpFragment) {
        SignUpConfig signUpConfig = signUpFragment.signUpConfig;
        if (signUpConfig != null) {
            return signUpConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("signUpConfig");
        throw null;
    }

    public static final /* synthetic */ UserInfo access$getUserInfo$p(SignUpFragment signUpFragment) {
        UserInfo userInfo = signUpFragment.userInfo;
        if (userInfo != null) {
            return userInfo;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userInfo");
        throw null;
    }

    /* compiled from: SignUpFragment.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SignUpFragment getInstance(boolean z) {
            SignUpFragment signUpFragment = new SignUpFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("visible", z);
            signUpFragment.setArguments(bundle);
            return signUpFragment;
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void initView() {
        ((ImageView) _$_findCachedViewById(R$id.iv_circle_bg)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.sign.view.SignUpFragment$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i;
                SignUpRecord signUpRecord;
                i = SignUpFragment.this.status;
                if (i == 2) {
                    signUpRecord = SignUpFragment.this.signUpRecord;
                    if (signUpRecord != null) {
                        SignUpFragment.this.requestSignUpReward();
                    }
                }
            }
        });
        ((TextView) _$_findCachedViewById(R$id.tv_action)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.sign.view.SignUpFragment$initView$2

            /* compiled from: SignUpFragment.kt */
            /* renamed from: com.one.tomato.mvp.ui.sign.view.SignUpFragment$initView$2$1  reason: invalid class name */
            /* loaded from: classes3.dex */
            static final class AnonymousClass1 extends Lambda implements Function1<PublishInfo, Unit> {
                AnonymousClass1() {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PublishInfo publishInfo) {
                    invoke2(publishInfo);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(PublishInfo publishInfo) {
                    Context mContext;
                    PublishPostDialog publishPostDialog;
                    mContext = SignUpFragment.this.getMContext();
                    PublishActivity.startActivity(mContext, publishInfo);
                    publishPostDialog = SignUpFragment.this.publishPostDialog;
                    if (publishPostDialog != null) {
                        publishPostDialog.dismiss();
                    }
                }
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i;
                int i2;
                int i3;
                Context mContext;
                PublishPostDialog publishPostDialog;
                PublishPostDialog publishPostDialog2;
                PublishPostDialog publishPostDialog3;
                Context mContext2;
                i = SignUpFragment.this.status;
                if (i != 5) {
                    i2 = SignUpFragment.this.status;
                    if (i2 != 6) {
                        i3 = SignUpFragment.this.status;
                        if (i3 == 4 && SignUpFragment.access$getUserInfo$p(SignUpFragment.this).getUpLevel() == 0) {
                            UpHomeActivity.Companion companion = UpHomeActivity.Companion;
                            mContext2 = SignUpFragment.this.getMContext();
                            companion.startAct(mContext2, 1);
                            return;
                        }
                        SignUpFragment signUpFragment = SignUpFragment.this;
                        mContext = signUpFragment.getMContext();
                        if (mContext != null) {
                            signUpFragment.publishPostDialog = new PublishPostDialog(mContext);
                            publishPostDialog = SignUpFragment.this.publishPostDialog;
                            if (publishPostDialog != null) {
                                publishPostDialog.setOwnerActivity(SignUpFragment.this.getActivity());
                            }
                            publishPostDialog2 = SignUpFragment.this.publishPostDialog;
                            if (publishPostDialog2 != null) {
                                publishPostDialog2.setCallBackChooseType(new AnonymousClass1());
                            }
                            publishPostDialog3 = SignUpFragment.this.publishPostDialog;
                            if (publishPostDialog3 != null) {
                                publishPostDialog3.show();
                                return;
                            }
                            return;
                        }
                        Intrinsics.throwNpe();
                        throw null;
                    }
                }
            }
        });
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void inintData() {
        SignUpConfig signUpConfig = DBUtil.getSignUpConfig();
        Intrinsics.checkExpressionValueIsNotNull(signUpConfig, "DBUtil.getSignUpConfig()");
        this.signUpConfig = signUpConfig;
        UserInfo userInfo = DBUtil.getUserInfo();
        Intrinsics.checkExpressionValueIsNotNull(userInfo, "DBUtil.getUserInfo()");
        this.userInfo = userInfo;
        Context mContext = getMContext();
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.iv_ad);
        SignUpConfig signUpConfig2 = this.signUpConfig;
        if (signUpConfig2 != null) {
            ImageLoaderUtil.loadRoundImage(mContext, imageView, new ImageBean(signUpConfig2.activityPicUrl));
            TextView textView = (TextView) _$_findCachedViewById(R$id.tv_rule_content);
            SignUpConfig signUpConfig3 = this.signUpConfig;
            if (signUpConfig3 != null) {
                textView.setText(signUpConfig3.ruleDes);
                Bundle arguments = getArguments();
                Boolean valueOf = arguments != null ? Boolean.valueOf(arguments.getBoolean("visible")) : null;
                if (valueOf == null) {
                    Intrinsics.throwNpe();
                    throw null;
                } else if (valueOf.booleanValue()) {
                    setUserVisibleHint(true);
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("signUpConfig");
                throw null;
            }
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("signUpConfig");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        requestSignUpRecord();
    }

    private final void requestSignUpRecord() {
        showWaitingDialog();
        ApiImplService.Companion.getApiImplService().requestSignUpRecord(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<SignUpRecord>() { // from class: com.one.tomato.mvp.ui.sign.view.SignUpFragment$requestSignUpRecord$1
            public void onResult(SignUpRecord bean) {
                Intrinsics.checkParameterIsNotNull(bean, "bean");
                SignUpFragment.this.hideWaitingDialog();
                SignUpFragment.this.signUpRecord = bean;
                SignUpFragment.this.responseSignUpRecord();
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable e) {
                Intrinsics.checkParameterIsNotNull(e, "e");
                SignUpFragment.this.hideWaitingDialog();
                SignUpFragment.this.responseSignUpRecord();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
        if (r0 > (r1.fansEnd * com.tomatolive.library.utils.ConstantUtils.MAX_ITEM_NUM)) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void responseSignUpRecord() {
        SignUpRecord.Record record;
        SignUpRecord.Record record2;
        UserInfo userInfo = this.userInfo;
        String str = null;
        if (userInfo != null) {
            int userFansCount = userInfo.getUserFansCount();
            UserInfo userInfo2 = this.userInfo;
            if (userInfo2 != null) {
                if (userInfo2.getUpLevel() != 0) {
                    SignUpConfig signUpConfig = this.signUpConfig;
                    if (signUpConfig != null) {
                        if (!signUpConfig.alreadyMark) {
                            if (signUpConfig == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("signUpConfig");
                                throw null;
                            } else if (userFansCount >= signUpConfig.fansBeg * ConstantUtils.MAX_ITEM_NUM) {
                                if (signUpConfig == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("signUpConfig");
                                    throw null;
                                }
                            }
                        }
                        if (this.status != 4) {
                            updateSignView();
                            return;
                        }
                        SignUpConfig signUpConfig2 = this.signUpConfig;
                        if (signUpConfig2 != null) {
                            String str2 = signUpConfig2.begDayTime;
                            Intrinsics.checkExpressionValueIsNotNull(str2, "signUpConfig.begDayTime");
                            String formatTime = FormatUtil.formatTime("yyyy-MM-dd", new Date());
                            Intrinsics.checkExpressionValueIsNotNull(formatTime, "FormatUtil.formatTime(FormatUtil.DATE_YMD, Date())");
                            Date beginDate = FormatUtil.formatTimeToDate("yyyy-MM-dd", str2);
                            Date curDate = FormatUtil.formatTimeToDate("yyyy-MM-dd", formatTime);
                            Intrinsics.checkExpressionValueIsNotNull(curDate, "curDate");
                            long time = curDate.getTime();
                            Intrinsics.checkExpressionValueIsNotNull(beginDate, "beginDate");
                            int day = FormatUtil.getDay(time, beginDate.getTime());
                            SignUpConfig signUpConfig3 = this.signUpConfig;
                            if (signUpConfig3 != null) {
                                if (day > signUpConfig3.activityDays) {
                                    this.status = 5;
                                }
                                if (this.status == 5) {
                                    updateSignView();
                                    return;
                                }
                                if (formatTime.compareTo(str2) < 0) {
                                    this.status = 6;
                                }
                                if (this.status == 6) {
                                    updateSignView();
                                    return;
                                }
                                SignUpRecord signUpRecord = this.signUpRecord;
                                if (!(signUpRecord == null || (record2 = signUpRecord.markRecord) == null)) {
                                    str = record2.reachDayTime;
                                }
                                if (TextUtils.isEmpty(str)) {
                                    this.status = 1;
                                } else {
                                    SignUpRecord signUpRecord2 = this.signUpRecord;
                                    this.status = (signUpRecord2 == null || (record = signUpRecord2.markRecord) == null || record.giftFlag != 1) ? 2 : 3;
                                }
                                updateSignView();
                                return;
                            }
                            Intrinsics.throwUninitializedPropertyAccessException("signUpConfig");
                            throw null;
                        }
                        Intrinsics.throwUninitializedPropertyAccessException("signUpConfig");
                        throw null;
                    }
                    Intrinsics.throwUninitializedPropertyAccessException("signUpConfig");
                    throw null;
                }
                this.status = 4;
                if (this.status != 4) {
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("userInfo");
                throw null;
            }
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("userInfo");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSignView() {
        SignUpRecord.Record record;
        SignUpRecord.Record record2;
        SignUpRecord.Record record3;
        SignUpRecord.Record record4;
        TextView tv_sign_days_label = (TextView) _$_findCachedViewById(R$id.tv_sign_days_label);
        Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_label, "tv_sign_days_label");
        tv_sign_days_label.setVisibility(8);
        TextView tv_sign_days_num_done = (TextView) _$_findCachedViewById(R$id.tv_sign_days_num_done);
        Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_num_done, "tv_sign_days_num_done");
        tv_sign_days_num_done.setVisibility(8);
        TextView tv_sign_days_unit = (TextView) _$_findCachedViewById(R$id.tv_sign_days_unit);
        Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_unit, "tv_sign_days_unit");
        tv_sign_days_unit.setVisibility(8);
        TextView tv_sign_days_num_again = (TextView) _$_findCachedViewById(R$id.tv_sign_days_num_again);
        Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_num_again, "tv_sign_days_num_again");
        tv_sign_days_num_again.setVisibility(8);
        TextView tv_sign_receive_reward = (TextView) _$_findCachedViewById(R$id.tv_sign_receive_reward);
        Intrinsics.checkExpressionValueIsNotNull(tv_sign_receive_reward, "tv_sign_receive_reward");
        tv_sign_receive_reward.setVisibility(8);
        TextView tv_sign_incompatible = (TextView) _$_findCachedViewById(R$id.tv_sign_incompatible);
        Intrinsics.checkExpressionValueIsNotNull(tv_sign_incompatible, "tv_sign_incompatible");
        tv_sign_incompatible.setVisibility(8);
        TextView tv_sign_incompatible_reason = (TextView) _$_findCachedViewById(R$id.tv_sign_incompatible_reason);
        Intrinsics.checkExpressionValueIsNotNull(tv_sign_incompatible_reason, "tv_sign_incompatible_reason");
        tv_sign_incompatible_reason.setVisibility(8);
        Integer num = null;
        switch (this.status) {
            case 1:
                ((ImageView) _$_findCachedViewById(R$id.iv_circle_bg)).setImageResource(R.drawable.sign_up_circle_ao);
                TextView tv_sign_days_label2 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_label);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_label2, "tv_sign_days_label");
                tv_sign_days_label2.setVisibility(0);
                TextView tv_sign_days_num_done2 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_num_done);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_num_done2, "tv_sign_days_num_done");
                tv_sign_days_num_done2.setVisibility(0);
                TextView tv_sign_days_unit2 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_unit);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_unit2, "tv_sign_days_unit");
                tv_sign_days_unit2.setVisibility(0);
                TextView tv_sign_days_num_again2 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_num_again);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_num_again2, "tv_sign_days_num_again");
                tv_sign_days_num_again2.setVisibility(0);
                ((TextView) _$_findCachedViewById(R$id.tv_action)).setText(R.string.sign_up_publish_and_sign);
                ((TextView) _$_findCachedViewById(R$id.tv_action)).setBackgroundResource(R.drawable.common_shape_solid_corner5_coloraccent);
                TextView textView = (TextView) _$_findCachedViewById(R$id.tv_sign_days_num_done);
                SignUpRecord signUpRecord = this.signUpRecord;
                textView.setText(String.valueOf((signUpRecord == null || (record2 = signUpRecord.markRecord) == null) ? null : Integer.valueOf(record2.markDays)));
                TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_num_again);
                Object[] objArr = new Object[1];
                SignUpConfig signUpConfig = this.signUpConfig;
                if (signUpConfig != null) {
                    int i = signUpConfig.reachDays;
                    SignUpRecord signUpRecord2 = this.signUpRecord;
                    Integer valueOf = (signUpRecord2 == null || (record = signUpRecord2.markRecord) == null) ? null : Integer.valueOf(record.markDays);
                    if (valueOf != null) {
                        objArr[0] = Integer.valueOf(i - valueOf.intValue());
                        textView2.setText(AppUtil.getString(R.string.sign_up_days_jixu, objArr));
                        return;
                    }
                    Intrinsics.throwNpe();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("signUpConfig");
                throw null;
            case 2:
                ((ImageView) _$_findCachedViewById(R$id.iv_circle_bg)).setImageResource(R.drawable.sign_up_circle_tu);
                TextView tv_sign_receive_reward2 = (TextView) _$_findCachedViewById(R$id.tv_sign_receive_reward);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_receive_reward2, "tv_sign_receive_reward");
                tv_sign_receive_reward2.setVisibility(0);
                ((TextView) _$_findCachedViewById(R$id.tv_action)).setText(R.string.sign_up_publish_and_sign);
                ((TextView) _$_findCachedViewById(R$id.tv_action)).setBackgroundResource(R.drawable.common_shape_solid_corner5_coloraccent);
                return;
            case 3:
                ((ImageView) _$_findCachedViewById(R$id.iv_circle_bg)).setImageResource(R.drawable.sign_up_circle_tu);
                TextView tv_sign_days_label3 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_label);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_label3, "tv_sign_days_label");
                tv_sign_days_label3.setVisibility(0);
                TextView tv_sign_days_num_done3 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_num_done);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_num_done3, "tv_sign_days_num_done");
                tv_sign_days_num_done3.setVisibility(0);
                TextView tv_sign_days_unit3 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_unit);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_unit3, "tv_sign_days_unit");
                tv_sign_days_unit3.setVisibility(0);
                TextView tv_sign_days_num_again3 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_num_again);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_num_again3, "tv_sign_days_num_again");
                tv_sign_days_num_again3.setVisibility(0);
                ((TextView) _$_findCachedViewById(R$id.tv_action)).setText(R.string.sign_up_publish_and_sign);
                ((TextView) _$_findCachedViewById(R$id.tv_action)).setBackgroundResource(R.drawable.common_shape_solid_corner5_coloraccent);
                TextView textView3 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_num_done);
                SignUpRecord signUpRecord3 = this.signUpRecord;
                if (!(signUpRecord3 == null || (record3 = signUpRecord3.markRecord) == null)) {
                    num = Integer.valueOf(record3.markDays);
                }
                textView3.setText(String.valueOf(num));
                ((TextView) _$_findCachedViewById(R$id.tv_sign_days_num_again)).setText(R.string.sign_up_receive_reward_end);
                return;
            case 4:
                ((ImageView) _$_findCachedViewById(R$id.iv_circle_bg)).setImageResource(R.drawable.sign_up_circle_ao);
                TextView tv_sign_incompatible2 = (TextView) _$_findCachedViewById(R$id.tv_sign_incompatible);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_incompatible2, "tv_sign_incompatible");
                tv_sign_incompatible2.setVisibility(0);
                TextView tv_sign_incompatible_reason2 = (TextView) _$_findCachedViewById(R$id.tv_sign_incompatible_reason);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_incompatible_reason2, "tv_sign_incompatible_reason");
                tv_sign_incompatible_reason2.setVisibility(0);
                UserInfo userInfo = this.userInfo;
                if (userInfo != null) {
                    if (userInfo.getUpLevel() == 0) {
                        ((TextView) _$_findCachedViewById(R$id.tv_sign_incompatible_reason)).setText(R.string.sign_up_apply_up_tip);
                        ((TextView) _$_findCachedViewById(R$id.tv_action)).setText(R.string.sign_up_apply_up_action);
                    } else {
                        TextView textView4 = (TextView) _$_findCachedViewById(R$id.tv_sign_incompatible_reason);
                        Object[] objArr2 = new Object[2];
                        SignUpConfig signUpConfig2 = this.signUpConfig;
                        if (signUpConfig2 != null) {
                            objArr2[0] = Integer.valueOf(signUpConfig2.fansBeg);
                            SignUpConfig signUpConfig3 = this.signUpConfig;
                            if (signUpConfig3 != null) {
                                objArr2[1] = Integer.valueOf(signUpConfig3.fansEnd);
                                textView4.setText(AppUtil.getString(R.string.sign_up_fans_need, objArr2));
                                ((TextView) _$_findCachedViewById(R$id.tv_action)).setText(R.string.sign_up_go_to_publish);
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("signUpConfig");
                                throw null;
                            }
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("signUpConfig");
                            throw null;
                        }
                    }
                    ((TextView) _$_findCachedViewById(R$id.tv_action)).setBackgroundResource(R.drawable.common_shape_solid_corner5_coloraccent);
                    return;
                }
                Intrinsics.throwUninitializedPropertyAccessException("userInfo");
                throw null;
            case 5:
                ((ImageView) _$_findCachedViewById(R$id.iv_circle_bg)).setImageResource(R.drawable.sign_up_circle_ao);
                TextView tv_sign_days_label4 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_label);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_label4, "tv_sign_days_label");
                tv_sign_days_label4.setVisibility(0);
                TextView tv_sign_days_num_done4 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_num_done);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_num_done4, "tv_sign_days_num_done");
                tv_sign_days_num_done4.setVisibility(0);
                TextView tv_sign_days_unit4 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_unit);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_unit4, "tv_sign_days_unit");
                tv_sign_days_unit4.setVisibility(0);
                TextView tv_sign_days_num_again4 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_num_again);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_num_again4, "tv_sign_days_num_again");
                tv_sign_days_num_again4.setVisibility(0);
                ((TextView) _$_findCachedViewById(R$id.tv_action)).setText(R.string.sign_up_activity_end);
                ((TextView) _$_findCachedViewById(R$id.tv_action)).setBackgroundResource(R.drawable.common_shape_solid_corner5_coloraccent_disable);
                TextView textView5 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_num_done);
                SignUpRecord signUpRecord4 = this.signUpRecord;
                if (!(signUpRecord4 == null || (record4 = signUpRecord4.markRecord) == null)) {
                    num = Integer.valueOf(record4.markDays);
                }
                textView5.setText(String.valueOf(num));
                ((TextView) _$_findCachedViewById(R$id.tv_sign_days_num_again)).setText(R.string.sign_up_activity_end);
                return;
            case 6:
                ((ImageView) _$_findCachedViewById(R$id.iv_circle_bg)).setImageResource(R.drawable.sign_up_circle_tu);
                TextView tv_sign_days_label5 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_label);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_label5, "tv_sign_days_label");
                tv_sign_days_label5.setVisibility(0);
                TextView tv_sign_days_num_done5 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_num_done);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_num_done5, "tv_sign_days_num_done");
                tv_sign_days_num_done5.setVisibility(0);
                TextView tv_sign_days_unit5 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_unit);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_unit5, "tv_sign_days_unit");
                tv_sign_days_unit5.setVisibility(0);
                TextView tv_sign_days_num_again5 = (TextView) _$_findCachedViewById(R$id.tv_sign_days_num_again);
                Intrinsics.checkExpressionValueIsNotNull(tv_sign_days_num_again5, "tv_sign_days_num_again");
                tv_sign_days_num_again5.setVisibility(0);
                ((TextView) _$_findCachedViewById(R$id.tv_action)).setText(R.string.sign_up_activity_not_start_tip);
                ((TextView) _$_findCachedViewById(R$id.tv_action)).setBackgroundResource(R.drawable.common_shape_solid_corner5_coloraccent_disable);
                ((TextView) _$_findCachedViewById(R$id.tv_sign_days_num_again)).setText(R.string.sign_up_activity_not_start);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestSignUpReward() {
        showWaitingDialog();
        ApiImplService.Companion.getApiImplService().requestSignUpReward(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).subscribe(new SignUpFragment$requestSignUpReward$1(this));
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        PublishPostDialog publishPostDialog;
        super.onActivityResult(i, i2, intent);
        if (i == 188) {
            ArrayList<LocalMedia> arrayList = new ArrayList<>();
            arrayList.addAll(PictureSelector.obtainMultipleResult(intent));
            if (arrayList.size() > 0 && (publishPostDialog = this.publishPostDialog) != null) {
                publishPostDialog.setSelectData(arrayList);
            }
        }
    }
}
