package com.wasai.apk.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.GiftBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import p054c.Call;

/* renamed from: com.wasai.apk.dialog.m */
/* loaded from: classes2.dex */
public class ProtectDialog extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    private GiftBean f22290a;

    /* renamed from: b */
    private int f22291b;

    /* renamed from: c */
    private boolean f22292c;

    /* renamed from: d */
    private Activity f22293d;

    /* renamed from: e */
    private ProgressDialog f22294e;

    public ProtectDialog(Activity activity, int i) {
        super(activity);
        this.f22291b = i;
        this.f22293d = activity;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_protect);
        this.f22294e = new ProgressDialog(getContext());
        this.f22294e.setMessage("请稍候...");
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        findViewById(R.id.dialog_left_button).setOnClickListener(this);
        findViewById(R.id.dialog_right_button).setOnClickListener(this);
        String format = String.format(getContext().getString(R.string.protect_dialog), Integer.valueOf(this.f22290a.t_gift_gold), 1);
        int length = (this.f22290a.t_gift_gold + "").length();
        SpannableString spannableString = new SpannableString(format);
        int i = length + 6;
        spannableString.setSpan(new ForegroundColorSpan(getContext().getResources().getColor(R.color.main)), 6, i, 33);
        int i2 = i + 5;
        spannableString.setSpan(new ForegroundColorSpan(getContext().getResources().getColor(R.color.main)), i2, i2 + 1, 33);
        ((TextView) findViewById(R.id.dialog_content_message)).setText(spannableString);
    }

    /* renamed from: a */
    private void m4205a(final View view, GiftBean giftBean) {
        this.f22294e.show();
        view.setClickable(false);
        HashMap hashMap = new HashMap();
        hashMap.put("userId", AppManager.m4489h().m4491f().t_id + "");
        hashMap.put("coverConsumeUserId", String.valueOf(this.f22291b));
        hashMap.put("giftId", String.valueOf(giftBean.t_gift_id));
        hashMap.put("giftNum", "1");
        OkHttpUtils.m387e().m380a(ChatApi.f21810af).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.dialog.m.1
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (ProtectDialog.this.f22293d == null || !ProtectDialog.this.f22293d.isFinishing()) {
                    ProtectDialog.this.f22294e.dismiss();
                    view.setClickable(true);
                    if (baseResponse == null) {
                        ToastUtil.m3823a((int) R.string.pay_fail);
                    } else if (baseResponse.m_istatus == 1) {
                        ProtectDialog.this.f22292c = true;
                        ToastUtil.m3823a((int) R.string.protect_success);
                        ProtectDialog.this.dismiss();
                    } else if (baseResponse.m_istatus == -1) {
                        ToastUtil.m3823a((int) R.string.gold_not_enough);
                    } else {
                        ToastUtil.m3823a((int) R.string.pay_fail);
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                if (ProtectDialog.this.f22293d == null || !ProtectDialog.this.f22293d.isFinishing()) {
                    ProtectDialog.this.f22294e.dismiss();
                    view.setClickable(true);
                }
            }
        });
    }

    @Override // android.app.Dialog
    public void show() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", AppManager.m4489h().m4491f().t_id + "");
        OkHttpUtils.m387e().m380a(ChatApi.f21895cK).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<GiftBean>>() { // from class: com.wasai.apk.dialog.m.2
            /* renamed from: a */
            public void onResponse(BaseResponse<GiftBean> baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_object == null) {
                    ToastUtil.m3820a("礼物获取失败");
                    return;
                }
                try {
                    ProtectDialog.this.f22290a = baseResponse.m_object;
                    ProtectDialog.super.show();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.dialog_left_button) {
            m4205a(view, this.f22290a);
        } else {
            dismiss();
        }
    }
}
