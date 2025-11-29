package com.one.tomato.mvp.p080ui.login.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.p002v4.content.ContextCompat;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.ApprealBean;
import com.one.tomato.entity.HtmlConfig;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.login.view.AprealResultActivity;
import com.one.tomato.p083ui.webview.HtmlShowActivity;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DeviceInfoUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.one.tomato.widget.ClearEditText;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.HashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: com.one.tomato.mvp.ui.login.view.AccoutnAprealActivity */
/* compiled from: AccoutnAprealActivity.kt */
public final class AccoutnAprealActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    private HashMap _$_findViewCache;
    private int aprealType = 1;
    private String currentApprealType = "";
    private int typeChekOrLogin = 4;

    static {
        new Companion(null);
    }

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
        return R.layout.activity_accoutn_apreal;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* renamed from: com.one.tomato.mvp.ui.login.view.AccoutnAprealActivity$Companion */
    /* compiled from: AccoutnAprealActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        ((TextView) _$_findCachedViewById(R$id.tv_get_code)).setOnClickListener(new AccoutnAprealActivity$initView$1(this));
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.iv_back);
        if (imageView != null) {
            imageView.setOnClickListener(new AccoutnAprealActivity$initView$2(this));
        }
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_apreal_type_phone);
        if (textView != null) {
            textView.setOnClickListener(new AccoutnAprealActivity$initView$3(this));
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_apreal_type_email);
        if (textView2 != null) {
            textView2.setOnClickListener(new AccoutnAprealActivity$initView$4(this));
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R$id.tv_apreal_type_account);
        if (textView3 != null) {
            textView3.setOnClickListener(new AccoutnAprealActivity$initView$5(this));
        }
        TextView textView4 = (TextView) _$_findCachedViewById(R$id.tv_ok);
        if (textView4 != null) {
            textView4.setOnClickListener(new AccoutnAprealActivity$initView$6(this));
        }
        ((TextView) _$_findCachedViewById(R$id.tv_country_name)).setOnClickListener(new AccoutnAprealActivity$initView$7(this));
        ((ImageView) _$_findCachedViewById(R$id.iv_arrow_right)).setOnClickListener(new AccoutnAprealActivity$initView$8(this));
        ((ImageView) _$_findCachedViewById(R$id.iv_login_phone)).setOnClickListener(new AccoutnAprealActivity$initView$9(this));
        changeUI();
    }

    /* access modifiers changed from: private */
    public final void changeUI() {
        int i = this.typeChekOrLogin;
        if (i == 4) {
            RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.cl_input_verify);
            Intrinsics.checkExpressionValueIsNotNull(relativeLayout, "cl_input_verify");
            relativeLayout.setVisibility(0);
            ConstraintLayout constraintLayout = (ConstraintLayout) _$_findCachedViewById(R$id.cl_apreal_password);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout, "cl_apreal_password");
            constraintLayout.setVisibility(8);
        } else if (i == 5) {
            RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.cl_input_verify);
            Intrinsics.checkExpressionValueIsNotNull(relativeLayout2, "cl_input_verify");
            relativeLayout2.setVisibility(8);
            ConstraintLayout constraintLayout2 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_apreal_password);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout2, "cl_apreal_password");
            constraintLayout2.setVisibility(0);
        }
        int i2 = this.aprealType;
        if (i2 == 1) {
            TextView textView = (TextView) _$_findCachedViewById(R$id.tv_apreal_type_phone);
            Context mContext = getMContext();
            if (mContext != null) {
                textView.setTextColor(ContextCompat.getColor(mContext, R.color.colorAccent));
                TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_apreal_type_email);
                Context mContext2 = getMContext();
                if (mContext2 != null) {
                    textView2.setTextColor(ContextCompat.getColor(mContext2, R.color.text_dark));
                    TextView textView3 = (TextView) _$_findCachedViewById(R$id.tv_apreal_type_account);
                    Context mContext3 = getMContext();
                    if (mContext3 != null) {
                        textView3.setTextColor(ContextCompat.getColor(mContext3, R.color.text_dark));
                        View _$_findCachedViewById = _$_findCachedViewById(R$id.cl_login_phone);
                        Intrinsics.checkExpressionValueIsNotNull(_$_findCachedViewById, "cl_login_phone");
                        _$_findCachedViewById.setVisibility(0);
                        RelativeLayout relativeLayout3 = (RelativeLayout) _$_findCachedViewById(R$id.relate_register_email);
                        Intrinsics.checkExpressionValueIsNotNull(relativeLayout3, "relate_register_email");
                        relativeLayout3.setVisibility(8);
                        ConstraintLayout constraintLayout3 = (ConstraintLayout) _$_findCachedViewById(R$id.con_register_phone);
                        Intrinsics.checkExpressionValueIsNotNull(constraintLayout3, "con_register_phone");
                        constraintLayout3.setVisibility(0);
                        ConstraintLayout constraintLayout4 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_login_account);
                        Intrinsics.checkExpressionValueIsNotNull(constraintLayout4, "cl_login_account");
                        constraintLayout4.setVisibility(8);
                        return;
                    }
                    Intrinsics.throwNpe();
                    throw null;
                }
                Intrinsics.throwNpe();
                throw null;
            }
            Intrinsics.throwNpe();
            throw null;
        } else if (i2 == 2) {
            TextView textView4 = (TextView) _$_findCachedViewById(R$id.tv_apreal_type_phone);
            Context mContext4 = getMContext();
            if (mContext4 != null) {
                textView4.setTextColor(ContextCompat.getColor(mContext4, R.color.text_dark));
                TextView textView5 = (TextView) _$_findCachedViewById(R$id.tv_apreal_type_email);
                Context mContext5 = getMContext();
                if (mContext5 != null) {
                    textView5.setTextColor(ContextCompat.getColor(mContext5, R.color.colorAccent));
                    TextView textView6 = (TextView) _$_findCachedViewById(R$id.tv_apreal_type_account);
                    Context mContext6 = getMContext();
                    if (mContext6 != null) {
                        textView6.setTextColor(ContextCompat.getColor(mContext6, R.color.text_dark));
                        View _$_findCachedViewById2 = _$_findCachedViewById(R$id.cl_login_phone);
                        Intrinsics.checkExpressionValueIsNotNull(_$_findCachedViewById2, "cl_login_phone");
                        _$_findCachedViewById2.setVisibility(0);
                        RelativeLayout relativeLayout4 = (RelativeLayout) _$_findCachedViewById(R$id.relate_register_email);
                        Intrinsics.checkExpressionValueIsNotNull(relativeLayout4, "relate_register_email");
                        relativeLayout4.setVisibility(0);
                        ConstraintLayout constraintLayout5 = (ConstraintLayout) _$_findCachedViewById(R$id.con_register_phone);
                        Intrinsics.checkExpressionValueIsNotNull(constraintLayout5, "con_register_phone");
                        constraintLayout5.setVisibility(8);
                        ConstraintLayout constraintLayout6 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_login_account);
                        Intrinsics.checkExpressionValueIsNotNull(constraintLayout6, "cl_login_account");
                        constraintLayout6.setVisibility(8);
                        return;
                    }
                    Intrinsics.throwNpe();
                    throw null;
                }
                Intrinsics.throwNpe();
                throw null;
            }
            Intrinsics.throwNpe();
            throw null;
        } else if (i2 == 3) {
            TextView textView7 = (TextView) _$_findCachedViewById(R$id.tv_apreal_type_phone);
            Context mContext7 = getMContext();
            if (mContext7 != null) {
                textView7.setTextColor(ContextCompat.getColor(mContext7, R.color.text_dark));
                TextView textView8 = (TextView) _$_findCachedViewById(R$id.tv_apreal_type_email);
                Context mContext8 = getMContext();
                if (mContext8 != null) {
                    textView8.setTextColor(ContextCompat.getColor(mContext8, R.color.text_dark));
                    TextView textView9 = (TextView) _$_findCachedViewById(R$id.tv_apreal_type_account);
                    Context mContext9 = getMContext();
                    if (mContext9 != null) {
                        textView9.setTextColor(ContextCompat.getColor(mContext9, R.color.colorAccent));
                        View _$_findCachedViewById3 = _$_findCachedViewById(R$id.cl_login_phone);
                        Intrinsics.checkExpressionValueIsNotNull(_$_findCachedViewById3, "cl_login_phone");
                        _$_findCachedViewById3.setVisibility(8);
                        ConstraintLayout constraintLayout7 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_login_account);
                        Intrinsics.checkExpressionValueIsNotNull(constraintLayout7, "cl_login_account");
                        constraintLayout7.setVisibility(0);
                        return;
                    }
                    Intrinsics.throwNpe();
                    throw null;
                }
                Intrinsics.throwNpe();
                throw null;
            }
            Intrinsics.throwNpe();
            throw null;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0038, code lost:
        if (r0 != null) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0068, code lost:
        if (r2 != null) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x009f, code lost:
        if (r1 != null) goto L_0x00a9;
     */
    public final void clickOk() {
        String str;
        Editable text;
        String obj;
        String str2;
        String str3;
        Editable text2;
        String obj2;
        EditText editText;
        Editable text3;
        String obj3;
        int i = this.typeChekOrLogin;
        if (i == 4) {
            checkInputIsNull();
            String str4 = this.currentApprealType;
            if (str4 == null) {
                str4 = "";
            }
            ClearEditText clearEditText = (ClearEditText) _$_findCachedViewById(R$id.et_input_code);
            if (!(clearEditText == null || (text = clearEditText.getText()) == null || (obj = text.toString()) == null)) {
                if (obj != null) {
                    str = StringsKt__StringsKt.trim(obj).toString();
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                }
            }
            str = "";
            checkAccount(str4, str);
        } else if (i == 5) {
            checkInputIsNull();
            if (!(this.aprealType != 1 || (editText = (EditText) _$_findCachedViewById(R$id.et_country_code)) == null || (text3 = editText.getText()) == null || (obj3 = text3.toString()) == null)) {
                if (obj3 != null) {
                    str2 = StringsKt__StringsKt.trim(obj3).toString();
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                }
            }
            str2 = "";
            String str5 = this.currentApprealType;
            if (str5 == null) {
                str5 = "";
            }
            ClearEditText clearEditText2 = (ClearEditText) _$_findCachedViewById(R$id.et_password);
            if (!(clearEditText2 == null || (text2 = clearEditText2.getText()) == null || (obj2 = text2.toString()) == null)) {
                if (obj2 != null) {
                    str3 = StringsKt__StringsKt.trim(obj2).toString();
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                }
            }
            str3 = "";
            checkPassWrod(str5, str3, str2);
        }
    }

    private final void checkInputIsNull() {
        Editable text;
        String obj;
        Editable text2;
        String obj2;
        String str;
        String str2;
        String str3;
        Editable text3;
        String obj3;
        Editable text4;
        String obj4;
        Editable text5;
        String obj5;
        String str4;
        String str5;
        Editable text6;
        String obj6;
        Editable text7;
        String obj7;
        String str6;
        String str7;
        Editable text8;
        String obj8;
        Editable text9;
        String obj9;
        int i = this.aprealType;
        String str8 = null;
        if (i == 1) {
            ClearEditText clearEditText = (ClearEditText) _$_findCachedViewById(R$id.et_phone);
            if (clearEditText == null || (text5 = clearEditText.getText()) == null || (obj5 = text5.toString()) == null) {
                str = null;
            } else if (obj5 != null) {
                str = StringsKt__StringsKt.trim(obj5).toString();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            if (TextUtils.isEmpty(str)) {
                ToastUtil.showCenterToast(AppUtil.getString(R.string.account_bind_phone_hint));
                return;
            }
            EditText editText = (EditText) _$_findCachedViewById(R$id.et_country_code);
            if (editText == null || (text4 = editText.getText()) == null || (obj4 = text4.toString()) == null) {
                str2 = null;
            } else if (obj4 != null) {
                str2 = StringsKt__StringsKt.trim(obj4).toString();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            if (TextUtils.isEmpty(str2)) {
                ToastUtil.showCenterToast(AppUtil.getString(R.string.country_code_title));
                return;
            }
            ClearEditText clearEditText2 = (ClearEditText) _$_findCachedViewById(R$id.et_phone);
            if (clearEditText2 == null || (text3 = clearEditText2.getText()) == null || (obj3 = text3.toString()) == null) {
                str3 = null;
            } else if (obj3 != null) {
                str3 = StringsKt__StringsKt.trim(obj3).toString();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            this.currentApprealType = str3;
        } else if (i == 2) {
            ClearEditText clearEditText3 = (ClearEditText) _$_findCachedViewById(R$id.et_input_email);
            if (clearEditText3 == null || (text7 = clearEditText3.getText()) == null || (obj7 = text7.toString()) == null) {
                str4 = null;
            } else if (obj7 != null) {
                str4 = StringsKt__StringsKt.trim(obj7).toString();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            if (TextUtils.isEmpty(str4)) {
                ToastUtil.showCenterToast(AppUtil.getString(R.string.register_email));
                return;
            }
            ClearEditText clearEditText4 = (ClearEditText) _$_findCachedViewById(R$id.et_input_email);
            if (clearEditText4 == null || (text6 = clearEditText4.getText()) == null || (obj6 = text6.toString()) == null) {
                str5 = null;
            } else if (obj6 != null) {
                str5 = StringsKt__StringsKt.trim(obj6).toString();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            this.currentApprealType = str5;
        } else if (i == 3) {
            ClearEditText clearEditText5 = (ClearEditText) _$_findCachedViewById(R$id.et_account);
            if (clearEditText5 == null || (text9 = clearEditText5.getText()) == null || (obj9 = text9.toString()) == null) {
                str6 = null;
            } else if (obj9 != null) {
                str6 = StringsKt__StringsKt.trim(obj9).toString();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            if (TextUtils.isEmpty(str6)) {
                ToastUtil.showCenterToast(AppUtil.getString(R.string.login_input_account));
                return;
            }
            ClearEditText clearEditText6 = (ClearEditText) _$_findCachedViewById(R$id.et_account);
            if (clearEditText6 == null || (text8 = clearEditText6.getText()) == null || (obj8 = text8.toString()) == null) {
                str7 = null;
            } else if (obj8 != null) {
                str7 = StringsKt__StringsKt.trim(obj8).toString();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            this.currentApprealType = str7;
        }
        if (this.typeChekOrLogin == 5) {
            ClearEditText clearEditText7 = (ClearEditText) _$_findCachedViewById(R$id.et_password);
            if (!(clearEditText7 == null || (text2 = clearEditText7.getText()) == null || (obj2 = text2.toString()) == null)) {
                if (obj2 != null) {
                    str8 = StringsKt__StringsKt.trim(obj2).toString();
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                }
            }
            if (TextUtils.isEmpty(str8)) {
                ToastUtil.showCenterToast(AppUtil.getString(R.string.login_input_password));
                return;
            }
            return;
        }
        ClearEditText clearEditText8 = (ClearEditText) _$_findCachedViewById(R$id.et_input_code);
        if (!(clearEditText8 == null || (text = clearEditText8.getText()) == null || (obj = text.toString()) == null)) {
            if (obj != null) {
                str8 = StringsKt__StringsKt.trim(obj).toString();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
        }
        if (TextUtils.isEmpty(str8)) {
            ToastUtil.showCenterToast(AppUtil.getString(R.string.register_input_code));
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        getVerify();
    }

    /* access modifiers changed from: private */
    public final void checkAccountSucess() {
        this.typeChekOrLogin = 5;
        changeUI();
    }

    /* access modifiers changed from: private */
    public final void checkPassWordSucess(ApprealBean apprealBean) {
        if (apprealBean == null) {
            return;
        }
        if (apprealBean.getStatus() == 0) {
            HtmlConfig htmlConfig = new HtmlConfig();
            htmlConfig.setTitle(AppUtil.getString(R.string.login_apreal_account));
            StringBuilder sb = new StringBuilder();
            DomainServer instance = DomainServer.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
            sb.append(instance.getH5Url());
            sb.append("/h5/AccountAppeal");
            sb.append("?isAndroid=1&account=");
            sb.append(this.currentApprealType);
            sb.append("&memberId=");
            sb.append(apprealBean.getMemberId());
            htmlConfig.setUrl(sb.toString());
            HtmlShowActivity.startActivity(getMContext(), htmlConfig);
            return;
        }
        AprealResultActivity.Companion companion = AprealResultActivity.Companion;
        Context mContext = getMContext();
        if (mContext != null) {
            companion.startAct(mContext, apprealBean, this.currentApprealType);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.FragmentActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 != -1) {
            return;
        }
        if (i == 1) {
            finish();
        } else if (i == 111) {
            if (intent != null) {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    ((TextView) _$_findCachedViewById(R$id.tv_country_name)).setText(extras.getString("country_name", AppUtil.getString(R.string.location_country_china)));
                    Bundle extras2 = intent.getExtras();
                    if (extras2 != null) {
                        String string = extras2.getString("country_code", AppUtil.getString(R.string.country_code_china));
                        ((EditText) _$_findCachedViewById(R$id.et_country_code)).setText(string);
                        ((EditText) _$_findCachedViewById(R$id.et_country_code)).setSelection(string.length());
                        return;
                    }
                    Intrinsics.throwNpe();
                    throw null;
                }
                Intrinsics.throwNpe();
                throw null;
            }
            Intrinsics.throwNpe();
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public final void getVerify() {
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.iv_image);
        Context mContext = getMContext();
        if (mContext != null) {
            imageView.setImageDrawable(mContext.getResources().getDrawable(R.drawable.default_imag_white));
            DomainServer instance = DomainServer.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
            ImageLoaderUtil.loadVerifySecImage(getMContext(), (ImageView) _$_findCachedViewById(R$id.iv_image), instance.getServerUrl(), new ImageBean("/app/verify/_s3/loginCaptcha.jpg?deviceNo=" + DeviceInfoUtil.getUniqueDeviceID() + "&time=" + System.currentTimeMillis()), ImageLoaderUtil.getCenterInsideImageOptionWhite((ImageView) _$_findCachedViewById(R$id.iv_image)));
            return;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    private final void checkAccount(String str, String str2) {
        ApiImplService.Companion.getApiImplService().apprealCheckAccount(str, str2).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).doOnSubscribe(new AccoutnAprealActivity$checkAccount$1(this)).subscribe(new AccoutnAprealActivity$checkAccount$2(this));
    }

    private final void checkPassWrod(String str, String str2, String str3) {
        ApiImplService.Companion.getApiImplService().apprealCheckPassWord(str, str2, str3).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).doOnSubscribe(new AccoutnAprealActivity$checkPassWrod$1(this)).subscribe(new AccoutnAprealActivity$checkPassWrod$2(this));
    }
}
