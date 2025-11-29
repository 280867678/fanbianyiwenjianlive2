package com.wasai.apk.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.bean.PayOptionBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p429d.PayHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.view.recycle.AbsRecycleAdapter;
import com.wasai.apk.view.recycle.ViewHolder;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p054c.Call;

/* renamed from: com.wasai.apk.dialog.l */
/* loaded from: classes2.dex */
public class PayChooserDialog extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    List<PayOptionBean> f22281a;

    /* renamed from: b */
    PayOptionBean f22282b;

    /* renamed from: c */
    Activity f22283c;

    /* renamed from: d */
    int f22284d;

    public PayChooserDialog(Activity activity, int i) {
        super(activity);
        this.f22283c = activity;
        this.f22284d = i;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.dialog_pay_chooser, (ViewGroup) null));
        setCanceledOnTouchOutside(true);
        getWindow().getAttributes().width = -1;
        getWindow().setGravity(17);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rv);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        AbsRecycleAdapter aVar = new AbsRecycleAdapter(new AbsRecycleAdapter.C6129a(R.layout.item_pay_option_layout, PayOptionBean.class)) { // from class: com.wasai.apk.dialog.l.1
            @Override // com.wasai.apk.view.recycle.AbsRecycleAdapter
            /* renamed from: a */
            public void mo3501a(ViewHolder hVar, Object obj) {
                PayOptionBean payOptionBean = (PayOptionBean) obj;
                ImageLoadHelper.m4396a(PayChooserDialog.this.getContext(), payOptionBean.payIcon, (ImageView) hVar.m3470a(R.id.icon_iv));
                ((TextView) hVar.m3470a(R.id.name_tv)).setText(payOptionBean.payName);
                ((ImageView) hVar.m3470a(R.id.check_iv)).setSelected(payOptionBean.isSelected);
            }

            @Override // com.wasai.apk.view.recycle.AbsRecycleAdapter
            /* renamed from: a */
            public void mo3503a(final ViewHolder hVar) {
                hVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.l.1.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        PayOptionBean payOptionBean = (PayOptionBean) m3507a().get(hVar.m3471a());
                        if (!(PayChooserDialog.this.f22282b == null || PayChooserDialog.this.f22282b == payOptionBean)) {
                            PayChooserDialog.this.f22282b.isSelected = false;
                        }
                        payOptionBean.isSelected = true;
                        PayChooserDialog.this.f22282b = payOptionBean;
                        notifyDataSetChanged();
                    }
                });
            }
        };
        recyclerView.setAdapter(aVar);
        aVar.m3497c(this.f22281a);
        findViewById(R.id.go_pay_tv).setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f22282b == null) {
            ToastUtil.m3820a("请选择支付方式");
            return;
        }
        dismiss();
        PayHelper.m4369b(this.f22283c, this.f22284d, this.f22282b.payType, this.f22282b.t_id);
    }

    @Override // android.app.Dialog
    public void show() {
        m4208a();
    }

    /* renamed from: a */
    private void m4208a() {
        final ProgressDialog progressDialog = new ProgressDialog(getContext());
        progressDialog.setMessage("请稍候...");
        progressDialog.setCancelable(false);
        progressDialog.show();
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21923cm).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<PayOptionBean>>() { // from class: com.wasai.apk.dialog.l.2
            /* renamed from: a */
            public void onResponse(BaseListResponse<PayOptionBean> baseListResponse, int i) {
                if (!PayChooserDialog.this.f22283c.isFinishing()) {
                    progressDialog.dismiss();
                    if (baseListResponse == null || baseListResponse.m_istatus != 1 || baseListResponse.m_object == null || baseListResponse.m_object.size() <= 0) {
                        ToastUtil.m3820a("空数据");
                        return;
                    }
                    Iterator<PayOptionBean> it2 = baseListResponse.m_object.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        PayOptionBean next = it2.next();
                        if (next.isdefault == 1) {
                            next.isSelected = true;
                            PayChooserDialog.this.f22282b = next;
                            break;
                        }
                    }
                    PayChooserDialog.this.f22281a = baseListResponse.m_object;
                    PayChooserDialog.super.show();
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                if (!PayChooserDialog.this.f22283c.isFinishing()) {
                    progressDialog.dismiss();
                    ToastUtil.m3820a("支付方式获取失败");
                }
            }
        });
    }
}
