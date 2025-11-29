package com.wasai.apk.dialog;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ActorInfoBean;
import com.wasai.apk.bean.ChargeBean;
import com.wasai.apk.bean.CoverUrlBean;
import com.wasai.apk.bean.InfoRoomBean;
import com.wasai.apk.bean.LabelBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6042e;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import p054c.Call;

/* renamed from: com.wasai.apk.dialog.i */
/* loaded from: classes2.dex */
public class LookNumberDialog extends Dialog {

    /* renamed from: a */
    private int f22250a;

    /* renamed from: b */
    private int f22251b;

    /* renamed from: c */
    private ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean> f22252c;

    /* renamed from: d */
    private Activity f22253d;

    /* renamed from: e */
    private ProgressDialog f22254e;

    /* renamed from: f */
    private final int[] f22255f = {R.string.we_chat_num_des_one, R.string.phone_num_one, R.string.qq_num_one};

    public LookNumberDialog(Activity activity, ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean> actorInfoBean, int i, int i2) {
        super(activity, R.style.DialogStyle_Dark_Background);
        this.f22250a = i;
        this.f22252c = actorInfoBean;
        this.f22251b = i2;
        this.f22253d = activity;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_see_we_chat_number_layout);
        getWindow().getAttributes().width = -1;
        getWindow().getAttributes().horizontalMargin = C6042e.m3875a(getContext(), 20.0f);
        setCanceledOnTouchOutside(false);
        this.f22254e = new ProgressDialog(getContext());
        this.f22254e.setMessage("请稍候...");
        ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean> actorInfoBean = this.f22252c;
        ChargeBean chargeBean = (actorInfoBean == null || actorInfoBean.anchorSetup == null || this.f22252c.anchorSetup.size() <= 0) ? null : this.f22252c.anchorSetup.get(0);
        TextView textView = (TextView) findViewById(R.id.see_des_tv);
        if (chargeBean != null) {
            int i = this.f22250a;
            if (i == 0) {
                textView.setText(getContext().getString(R.string.see_we_chat_number_des) + chargeBean.t_weixin_gold + getContext().getString(R.string.gold));
            } else if (i == 1) {
                textView.setText(getContext().getString(R.string.see_we_phone_number_des) + chargeBean.t_phone_gold + getContext().getString(R.string.gold));
            } else {
                textView.setText(getContext().getString(R.string.see_qq_number_des) + chargeBean.t_qq_gold + getContext().getString(R.string.gold));
            }
        }
        ((TextView) findViewById(R.id.cancel_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.i.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LookNumberDialog.this.dismiss();
            }
        });
        ((TextView) findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.i.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LookNumberDialog iVar = LookNumberDialog.this;
                iVar.m4231a(iVar.f22250a);
            }
        });
    }

    @Override // android.app.Dialog
    public void show() {
        if (this.f22253d != null && this.f22252c != null) {
            if (!AppManager.m4489h().m4491f().isVipOrSVip()) {
                new VipDialog(this.f22253d, "SVIP用户才可查看联系方式").m4195a();
                return;
            }
            String str = null;
            boolean z = false;
            switch (this.f22250a) {
                case 0:
                    if (this.f22252c.isWeixin == 1) {
                        z = true;
                    }
                    str = this.f22252c.t_weixin;
                    break;
                case 1:
                    if (this.f22252c.isPhone == 1) {
                        z = true;
                    }
                    str = this.f22252c.t_phone;
                    break;
                case 2:
                    if (this.f22252c.isQQ == 1) {
                        z = true;
                    }
                    str = this.f22252c.t_qq;
                    break;
            }
            if (z) {
                m4229a(getContext(), this.f22250a, str);
            } else {
                super.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4231a(int i) {
        this.f22254e.show();
        String str = new String[]{ChatApi.f21769R, ChatApi.f21770S, ChatApi.f21771T}[i];
        HashMap hashMap = new HashMap();
        hashMap.put("userId", AppManager.m4489h().m4491f().t_id + "");
        hashMap.put("coverConsumeUserId", String.valueOf(this.f22251b));
        OkHttpUtils.m387e().m380a(str).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<String>>() { // from class: com.wasai.apk.dialog.i.3
            /* renamed from: a */
            public void onResponse(BaseResponse<String> baseResponse, int i2) {
                if (LookNumberDialog.this.isShowing()) {
                    if (LookNumberDialog.this.f22254e != null) {
                        LookNumberDialog.this.f22254e.dismiss();
                    }
                    if (baseResponse == null) {
                        ToastUtil.m3823a((int) R.string.system_error);
                    } else if (baseResponse.m_istatus == 1 || baseResponse.m_istatus == 2) {
                        String str2 = baseResponse.m_strMessage;
                        if (!TextUtils.isEmpty(str2)) {
                            ToastUtil.m3820a(str2);
                        } else if (baseResponse.m_istatus == 2) {
                            ToastUtil.m3823a((int) R.string.vip_free);
                        } else {
                            ToastUtil.m3823a((int) R.string.pay_success);
                        }
                        switch (LookNumberDialog.this.f22250a) {
                            case 0:
                                LookNumberDialog.this.f22252c.isWeixin = 1;
                                LookNumberDialog.this.f22252c.t_weixin = baseResponse.m_object;
                                break;
                            case 1:
                                LookNumberDialog.this.f22252c.isPhone = 1;
                                LookNumberDialog.this.f22252c.t_phone = baseResponse.m_object;
                                break;
                            case 2:
                                LookNumberDialog.this.f22252c.isQQ = 1;
                                LookNumberDialog.this.f22252c.t_qq = baseResponse.m_object;
                                break;
                        }
                        LookNumberDialog iVar = LookNumberDialog.this;
                        iVar.m4230a(iVar.f22250a, baseResponse.m_object);
                    } else if (baseResponse.m_istatus == -1) {
                        ToastUtil.m3820a("余额不足");
                    } else {
                        ToastUtil.m3823a((int) R.string.system_error);
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3823a((int) R.string.system_error);
                if (LookNumberDialog.this.f22254e != null) {
                    LookNumberDialog.this.f22254e.dismiss();
                }
            }
        });
    }

    /* renamed from: a */
    public void m4229a(Context context, int i, final String str) {
        new AlertDialog.Builder(context).setTitle(this.f22255f[i]).setMessage(str).setNegativeButton(R.string.copy, new DialogInterface.OnClickListener() { // from class: com.wasai.apk.dialog.i.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
                if (LookNumberDialog.this.m4225a(str)) {
                    ToastUtil.m3823a((int) R.string.copy_success);
                }
            }
        }).setPositiveButton(R.string.confirm, (DialogInterface.OnClickListener) null).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m4225a(String str) {
        try {
            ((ClipboardManager) AppManager.m4489h().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Label", str));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public void m4230a(int i, String str) {
        dismiss();
        m4229a(getContext(), i, str);
    }
}
