package com.one.tomato.mvp.p080ui.login.view;

import android.text.TextUtils;
import android.widget.EditText;
import android.widget.ImageView;
import com.one.tomato.R$id;
import com.one.tomato.entity.p079db.OpenInstallChannelBean;
import com.one.tomato.mvp.p080ui.login.presenter.RegisterPresenter;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.widget.ClearEditText;
import com.totfq.liverr.R;
import java.util.LinkedHashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.login.view.RegisterActivity$registerVer$1 */
/* compiled from: RegisterActivity.kt */
public final class RegisterActivity$registerVer$1 implements Runnable {
    final /* synthetic */ String $validate;
    final /* synthetic */ RegisterActivity this$0;

    RegisterActivity$registerVer$1(RegisterActivity registerActivity, String str) {
        this.this$0 = registerActivity;
        this.$validate = str;
    }

    public final void run() {
        ImageView imageView = (ImageView) this.this$0._$_findCachedViewById(R$id.iv_select_protocol);
        Intrinsics.checkExpressionValueIsNotNull(imageView, "iv_select_protocol");
        if (!imageView.isSelected()) {
            ToastUtil.showCenterToast((int) R.string.register_protocol_select_tip);
            return;
        }
        this.this$0.showWaitingDialog();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ClearEditText clearEditText = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_verify_code);
        Intrinsics.checkExpressionValueIsNotNull(clearEditText, "et_verify_code");
        String obj = clearEditText.getText().toString();
        if (obj != null) {
            linkedHashMap.put("verifyCode", StringsKt__StringsKt.trim(obj).toString());
            ClearEditText clearEditText2 = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_invite_code);
            Intrinsics.checkExpressionValueIsNotNull(clearEditText2, "et_invite_code");
            String obj2 = clearEditText2.getText().toString();
            if (obj2 != null) {
                String obj3 = StringsKt__StringsKt.trim(obj2).toString();
                String str = "";
                if (TextUtils.isEmpty(obj3) || obj3.length() > 6) {
                    OpenInstallChannelBean openChannelBean = DBUtil.getOpenChannelBean();
                    Intrinsics.checkExpressionValueIsNotNull(openChannelBean, "DBUtil.getOpenChannelBean()");
                    if (!TextUtils.isEmpty(openChannelBean.getOpenInstallVcode())) {
                        OpenInstallChannelBean openChannelBean2 = DBUtil.getOpenChannelBean();
                        Intrinsics.checkExpressionValueIsNotNull(openChannelBean2, "DBUtil.getOpenChannelBean()");
                        if (openChannelBean2.getOpenInstallVcode().length() <= 6) {
                            OpenInstallChannelBean openChannelBean3 = DBUtil.getOpenChannelBean();
                            Intrinsics.checkExpressionValueIsNotNull(openChannelBean3, "DBUtil.getOpenChannelBean()");
                            obj3 = openChannelBean3.getOpenInstallVcode();
                        }
                    }
                    if (TextUtils.isEmpty(AppUtil.getClipData()) || AppUtil.getClipData().length() > 6) {
                        obj3 = str;
                    } else {
                        obj3 = AppUtil.getClipData();
                    }
                }
                linkedHashMap.put("parentInviteCode", obj3);
                linkedHashMap.put("versionNo", AppUtil.getVersionCodeStr());
                String str2 = this.$validate;
                if (str2 == null) {
                    str2 = str;
                }
                linkedHashMap.put("validate", str2);
                linkedHashMap.put("regId", this.this$0.getRegId());
                int i = this.this$0.type;
                if (i == 1) {
                    EditText editText = (EditText) this.this$0._$_findCachedViewById(R$id.et_country_code);
                    Intrinsics.checkExpressionValueIsNotNull(editText, "et_country_code");
                    String obj4 = editText.getText().toString();
                    if (obj4 != null) {
                        linkedHashMap.put("countryCode", StringsKt__StringsKt.trim(obj4).toString());
                        ClearEditText clearEditText3 = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_phone);
                        Intrinsics.checkExpressionValueIsNotNull(clearEditText3, "et_phone");
                        String obj5 = clearEditText3.getText().toString();
                        if (obj5 != null) {
                            linkedHashMap.put("phone", StringsKt__StringsKt.trim(obj5).toString());
                            StringBuilder sb = new StringBuilder();
                            DomainServer instance = DomainServer.getInstance();
                            Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
                            sb.append(instance.getServerUrl());
                            sb.append("/app/memberInfo/register");
                            str = sb.toString();
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                } else if (i == 2) {
                    ClearEditText clearEditText4 = (ClearEditText) this.this$0._$_findCachedViewById(R$id.et_input_email);
                    Intrinsics.checkExpressionValueIsNotNull(clearEditText4, "et_input_email");
                    String obj6 = clearEditText4.getText().toString();
                    if (obj6 != null) {
                        linkedHashMap.put("mail", StringsKt__StringsKt.trim(obj6).toString());
                        StringBuilder sb2 = new StringBuilder();
                        DomainServer instance2 = DomainServer.getInstance();
                        Intrinsics.checkExpressionValueIsNotNull(instance2, "DomainServer.getInstance()");
                        sb2.append(instance2.getServerUrl());
                        sb2.append("/app/email/mailRegister");
                        str = sb2.toString();
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                }
                RegisterPresenter access$getMPresenter$p = RegisterActivity.access$getMPresenter$p(this.this$0);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.requestLogin(str, linkedHashMap, false);
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
    }
}
