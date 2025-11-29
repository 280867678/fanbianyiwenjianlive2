package com.wasai.apk.activity;

import android.app.Dialog;
import android.graphics.Point;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONObject;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.BankBean;
import com.wasai.apk.layoutmanager.PickerLayoutManager;
import com.wasai.apk.p426a.BankListRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.p436j.VerifyUtils;
import com.zhy.p455a.p456a.OkHttpUtils;
import com.zhy.p455a.p456a.p458b.StringCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import p054c.Call;

/* loaded from: classes2.dex */
public class ApplyCPSActivity extends BaseActivity {
    @BindView
    EditText mAccountEt;
    @BindView
    EditText mActiveNumberEt;
    private List<BankBean> mBankList = new ArrayList();
    @BindView
    EditText mChannelNameEt;
    @BindView
    EditText mChannelWebEt;
    @BindView
    EditText mContactEt;
    private BankBean mFinalSelectBean;
    private BankBean mOptionSelectBean;
    @BindView
    TextView mPercentTv;
    @BindView
    EditText mRealNameEt;
    @BindView
    TextView mWithdrawWayTv;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_apply_cps_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.apply_cps);
        getTakeOutMode();
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.add_tv) {
            int parseInt = Integer.parseInt(this.mPercentTv.getText().toString().trim());
            if (parseInt < 25) {
                this.mPercentTv.setText(String.valueOf(parseInt + 1));
            }
        } else if (id == R.id.apply_tv) {
            apply();
        } else if (id == R.id.sub_tv) {
            int parseInt2 = Integer.parseInt(this.mPercentTv.getText().toString().trim());
            if (parseInt2 > 10) {
                this.mPercentTv.setText(String.valueOf(parseInt2 - 1));
            }
        } else if (id == R.id.withdraw_way_tv) {
            showOptionDialog();
        }
    }

    private void apply() {
        String trim = this.mChannelNameEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_channel_name);
            return;
        }
        String trim2 = this.mChannelWebEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim2)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_web_site);
            return;
        }
        String trim3 = this.mActiveNumberEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim3)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_active_user);
            return;
        }
        String trim4 = this.mRealNameEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim4)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_real_name_des);
        } else if (this.mFinalSelectBean == null) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_choose_withdraw_way);
        } else {
            String trim5 = this.mAccountEt.getText().toString().trim();
            if (TextUtils.isEmpty(trim5)) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_withdraw_account);
                return;
            }
            String trim6 = this.mContactEt.getText().toString().trim();
            if (TextUtils.isEmpty(trim6)) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_contact_way);
            } else if (!VerifyUtils.m3812a(trim6)) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.wrong_phone_number);
            } else {
                String trim7 = this.mPercentTv.getText().toString().trim();
                HashMap hashMap = new HashMap();
                hashMap.put("userId", getUserId());
                hashMap.put("cpsName", trim);
                hashMap.put("cpsUrl", trim2);
                hashMap.put("active", trim3);
                hashMap.put("proportions", trim7);
                hashMap.put("realName", trim4);
                hashMap.put("takeOutId", this.mFinalSelectBean.backKey);
                hashMap.put("accountNumber", trim5);
                hashMap.put("phone", trim6);
                OkHttpUtils.m387e().m380a(ChatApi.f21786aH).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.ApplyCPSActivity.1
                    /* renamed from: a */
                    public void onResponse(BaseResponse baseResponse, int i) {
                        if (baseResponse == null || baseResponse.m_istatus != 1) {
                            ToastUtil.m3822a(ApplyCPSActivity.this.getApplicationContext(), (int) R.string.apply_fail);
                            return;
                        }
                        ToastUtil.m3822a(ApplyCPSActivity.this.getApplicationContext(), (int) R.string.apply_success);
                        ApplyCPSActivity.this.finish();
                    }

                    @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                    public void onError(Call eVar, Exception exc, int i) {
                        super.onError(eVar, exc, i);
                        ToastUtil.m3822a(ApplyCPSActivity.this.getApplicationContext(), (int) R.string.system_error);
                    }
                });
            }
        }
    }

    private void getTakeOutMode() {
        OkHttpUtils.m387e().m380a(ChatApi.f21785aG).m378a().m350b(new StringCallback() { // from class: com.wasai.apk.activity.ApplyCPSActivity.2
            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
            }

            /* renamed from: a */
            public void onResponse(String str, int i) {
                JSONObject d;
                if (!TextUtils.isEmpty(str)) {
                    JSONObject b = JSON.m17434b(str);
                    if (b.m16961f("m_istatus").intValue() == 1 && (d = b.m16963d("m_object")) != null) {
                        Set<String> keySet = d.keySet();
                        if (keySet.size() > 0) {
                            for (String str2 : keySet) {
                                BankBean bankBean = new BankBean();
                                bankBean.backKey = str2;
                                bankBean.bankName = d.m16959h(str2);
                                ApplyCPSActivity.this.mBankList.add(bankBean);
                            }
                        }
                    }
                }
            }
        });
    }

    private void showOptionDialog() {
        Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_set_charge_layout, (ViewGroup) null);
        setDialogView(inflate, dialog);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(80);
            window.setWindowAnimations(R.style.BottomPopupAnimation);
        }
        dialog.setCanceledOnTouchOutside(false);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    private void setDialogView(View view, final Dialog dialog) {
        ((TextView) view.findViewById(R.id.cancel_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ApplyCPSActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.title_tv)).setText(getResources().getString(R.string.withdraw_way_one));
        BankListRecyclerAdapter fVar = new BankListRecyclerAdapter(this);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.content_rv);
        PickerLayoutManager pickerLayoutManager = new PickerLayoutManager(getApplicationContext(), recyclerView, 1, false, 5, 0.3f, true);
        recyclerView.setLayoutManager(pickerLayoutManager);
        recyclerView.setAdapter(fVar);
        List<BankBean> list = this.mBankList;
        if (list != null && list.size() > 0) {
            fVar.m4877a(this.mBankList);
        }
        pickerLayoutManager.m3690a(new PickerLayoutManager.AbstractC6078a() { // from class: com.wasai.apk.activity.ApplyCPSActivity.4
            @Override // com.wasai.apk.layoutmanager.PickerLayoutManager.AbstractC6078a
            /* renamed from: a */
            public void mo3688a(View view2, int i) {
                C6047k.m3851a("位置: " + i);
                ApplyCPSActivity applyCPSActivity = ApplyCPSActivity.this;
                applyCPSActivity.mOptionSelectBean = (BankBean) applyCPSActivity.mBankList.get(i);
            }
        });
        ((TextView) view.findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ApplyCPSActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (ApplyCPSActivity.this.mBankList != null && ApplyCPSActivity.this.mBankList.size() > 0) {
                    if (ApplyCPSActivity.this.mOptionSelectBean == null) {
                        ApplyCPSActivity applyCPSActivity = ApplyCPSActivity.this;
                        applyCPSActivity.mOptionSelectBean = (BankBean) applyCPSActivity.mBankList.get(0);
                    }
                    ApplyCPSActivity applyCPSActivity2 = ApplyCPSActivity.this;
                    applyCPSActivity2.mFinalSelectBean = applyCPSActivity2.mOptionSelectBean;
                    ApplyCPSActivity.this.mWithdrawWayTv.setText(ApplyCPSActivity.this.mOptionSelectBean.bankName);
                    ApplyCPSActivity.this.mOptionSelectBean = null;
                }
                dialog.dismiss();
            }
        });
    }
}
