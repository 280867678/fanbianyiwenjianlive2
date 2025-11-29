package com.wasai.apk.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseBean;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class FreeImDialog extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    Activity f22127a;

    /* renamed from: b */
    FreeImBean f22128b;

    public FreeImDialog(Activity activity) {
        super(activity);
        this.f22127a = activity;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_free_im);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -2;
        attributes.height = -2;
        window.setGravity(17);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        ((TextView) findViewById(R.id.info_tv)).setText("私信条数+" + this.f22128b.number);
        findViewById(R.id.confirm_tv).setOnClickListener(this);
    }

    @Override // android.app.Dialog
    public void show() {
        if (AppManager.m4489h().m4491f().isNotVipSVipUser()) {
            HashMap hashMap = new HashMap();
            hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
            OkHttpUtils.m387e().m380a(ChatApi.f21896cL).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<FreeImBean>>() { // from class: com.wasai.apk.dialog.FreeImDialog.1
                /* renamed from: a */
                public void onResponse(BaseResponse<FreeImBean> baseResponse, int i) {
                    if (FreeImDialog.this.f22127a != null && !FreeImDialog.this.f22127a.isFinishing() && baseResponse != null && baseResponse.m_object != null) {
                        FreeImDialog.this.f22128b = baseResponse.m_object;
                        if (FreeImDialog.this.f22128b.isCase) {
                            FreeImDialog.super.show();
                        }
                    }
                }
            });
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class FreeImBean extends BaseBean {
        public boolean isCase;
        public String number;

        private FreeImBean() {
        }
    }
}
