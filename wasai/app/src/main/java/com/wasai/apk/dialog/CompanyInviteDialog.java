package com.wasai.apk.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.CompanyInviteBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import p054c.Call;

/* renamed from: com.wasai.apk.dialog.f */
/* loaded from: classes2.dex */
public class CompanyInviteDialog extends Dialog {

    /* renamed from: a */
    private String f22200a;

    /* renamed from: b */
    private int f22201b;

    public CompanyInviteDialog(Context context, String str, int i) {
        super(context, R.style.DialogStyle_Dark_Background);
        this.f22200a = str;
        this.f22201b = i;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_join_company_layout);
        m4257a(this, this.f22200a, this.f22201b);
    }

    /* renamed from: a */
    private void m4257a(final Dialog dialog, String str, final int i) {
        TextView textView = (TextView) findViewById(R.id.des_tv);
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        }
        ((ImageView) findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.f.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        ((TextView) findViewById(R.id.reject_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.f.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CompanyInviteDialog.this.m4259a(i, 0);
                dialog.dismiss();
            }
        });
        ((TextView) findViewById(R.id.accept_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.f.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CompanyInviteDialog.this.m4259a(i, 1);
                dialog.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4259a(int i, int i2) {
        HashMap hashMap = new HashMap();
        hashMap.put("guildId", String.valueOf(i));
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("isApply", String.valueOf(i2));
        OkHttpUtils.m387e().m380a(ChatApi.f21781aC).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.dialog.f.4
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i3) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(CompanyInviteDialog.this.getContext(), (int) R.string.operate_fail);
                } else {
                    ToastUtil.m3822a(CompanyInviteDialog.this.getContext(), (int) R.string.operate_success);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i3) {
                super.onError(eVar, exc, i3);
                ToastUtil.m3822a(CompanyInviteDialog.this.getContext(), (int) R.string.operate_fail);
            }
        });
    }

    /* renamed from: a */
    public static void m4258a(final Activity activity) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21779aA).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<CompanyInviteBean>>() { // from class: com.wasai.apk.dialog.f.5
            /* renamed from: a */
            public void onResponse(BaseResponse<CompanyInviteBean> baseResponse, int i) {
                CompanyInviteBean companyInviteBean;
                if (!activity.isFinishing() && baseResponse != null && baseResponse.m_istatus == 1 && (companyInviteBean = baseResponse.m_object) != null && companyInviteBean.t_id > 0) {
                    new CompanyInviteDialog(activity, companyInviteBean.t_admin_name + activity.getResources().getString(R.string.invite_you) + companyInviteBean.t_guild_name + activity.getResources().getString(R.string.company), companyInviteBean.t_id).show();
                }
            }
        });
    }
}
