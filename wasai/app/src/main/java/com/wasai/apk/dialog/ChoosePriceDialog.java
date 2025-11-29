package com.wasai.apk.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.layoutmanager.PickerLayoutManager;
import com.wasai.apk.p426a.SetChargeRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.wasai.apk.dialog.d */
/* loaded from: classes2.dex */
public class ChoosePriceDialog extends Dialog {

    /* renamed from: a */
    private Activity f22186a;

    /* renamed from: b */
    private boolean f22187b;

    /* renamed from: c */
    private String[] f22188c;

    /* renamed from: d */
    private String f22189d;

    /* renamed from: a */
    public void mo4269a(String str) {
    }

    public ChoosePriceDialog(Activity activity, boolean z) {
        super(activity, R.style.DialogStyle_Dark_Background);
        this.f22186a = activity;
        this.f22187b = z;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.f22186a.isFinishing()) {
            dismiss();
        }
        setContentView(R.layout.dialog_set_charge_layout);
        setCanceledOnTouchOutside(true);
        getWindow().setGravity(80);
        getWindow().getAttributes().width = -1;
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().getDecorView().setPadding(0, 0, 0, 0);
        ((TextView) findViewById(R.id.cancel_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.d.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ChoosePriceDialog.this.dismiss();
            }
        });
        TextView textView = (TextView) findViewById(R.id.title_tv);
        textView.setText(getContext().getString(this.f22187b ? R.string.private_video : R.string.private_image));
        textView.append(getContext().getString(R.string.gold_des));
        final List<String> asList = Arrays.asList(this.f22188c);
        SetChargeRecyclerAdapter atVar = new SetChargeRecyclerAdapter(getContext());
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.content_rv);
        PickerLayoutManager pickerLayoutManager = new PickerLayoutManager(getContext(), recyclerView, 1, false, asList.size(), 0.4f, true);
        recyclerView.setLayoutManager(pickerLayoutManager);
        recyclerView.setAdapter(atVar);
        atVar.m4957a(asList);
        pickerLayoutManager.m3690a(new PickerLayoutManager.AbstractC6078a() { // from class: com.wasai.apk.dialog.d.2
            @Override // com.wasai.apk.layoutmanager.PickerLayoutManager.AbstractC6078a
            /* renamed from: a */
            public void mo3688a(View view, int i) {
                if (i < asList.size()) {
                    ChoosePriceDialog.this.f22189d = (String) asList.get(i);
                }
            }
        });
        ((TextView) findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.d.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TextUtils.isEmpty(ChoosePriceDialog.this.f22189d)) {
                    ChoosePriceDialog dVar = ChoosePriceDialog.this;
                    dVar.f22189d = dVar.f22188c[0];
                }
                ChoosePriceDialog.this.dismiss();
                ChoosePriceDialog dVar2 = ChoosePriceDialog.this;
                dVar2.mo4269a(dVar2.f22189d);
            }
        });
    }

    @Override // android.app.Dialog
    public void show() {
        m4268b();
    }

    /* renamed from: a */
    private String m4273a() {
        return AppManager.m4489h().m4491f().t_id + "";
    }

    /* renamed from: b */
    private void m4268b() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", m4273a());
        OkHttpUtils.m387e().m380a(this.f22187b ? ChatApi.f21873bp : ChatApi.f21874bq).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<String>>() { // from class: com.wasai.apk.dialog.d.4
            /* renamed from: a */
            public void onResponse(BaseResponse<String> baseResponse, int i) {
                if (!ChoosePriceDialog.this.f22186a.isFinishing()) {
                    boolean z = false;
                    if (baseResponse != null && baseResponse.m_istatus == 1) {
                        String str = baseResponse.m_object;
                        if (!TextUtils.isEmpty(str)) {
                            ChoosePriceDialog.this.f22188c = str.split(",");
                            ChoosePriceDialog.super.show();
                            z = true;
                        }
                    }
                    if (!z) {
                        ChoosePriceDialog.this.m4266c();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m4266c() {
        ToastUtil.m3822a(this.f22186a, (int) R.string.data_get_error);
        dismiss();
    }
}
