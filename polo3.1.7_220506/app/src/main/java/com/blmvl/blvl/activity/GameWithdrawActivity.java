package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.os.Bundle;
import android.support.p001v4.app.NotificationCompat;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.GameWithdrawActivity;
import com.blmvl.blvl.adapter.GameHintAdapter;
import com.blmvl.blvl.bean.GameHintBean;
import com.blmvl.blvl.bean.PreWithdrawInfoBean;
import com.comod.baselib.util.SpacesItemDecoration;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p130f.p131a.p135d.C4326m;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.ListUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p130f.p131a.p135d.WordUtil;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class GameWithdrawActivity extends AbsActivity implements TextWatcher {

    /* renamed from: b */
    public RecyclerView f509b;

    /* renamed from: c */
    public TextView f510c;

    /* renamed from: d */
    public GameHintAdapter f511d;

    /* renamed from: e */
    public TextView f512e;

    /* renamed from: f */
    public EditText f513f;

    /* renamed from: g */
    public FrameLayout f514g;

    /* renamed from: h */
    public EditText f515h;

    /* renamed from: i */
    public EditText f516i;

    /* renamed from: j */
    public TextView f517j;

    /* renamed from: k */
    public TextView f518k;

    /* renamed from: l */
    public double f519l;

    /* renamed from: com.blmvl.blvl.activity.GameWithdrawActivity$a */
    /* loaded from: classes.dex */
    public class C0625a extends HttpCallback {
        public C0625a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            GameWithdrawActivity.this.finish();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            GameWithdrawActivity.this.finish();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            GameWithdrawActivity.this.finish();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            GameWithdrawActivity.this.f514g.setVisibility(8);
            if (!TextUtils.isEmpty(str)) {
                PreWithdrawInfoBean preWithdrawInfoBean = (PreWithdrawInfoBean) JSON.parseObject(str, PreWithdrawInfoBean.class);
                if (ObjUtil.m9224a(preWithdrawInfoBean)) {
                    GameWithdrawActivity.this.f512e.setText(String.format("账户余额：%s元", WordUtil.m9084a(preWithdrawInfoBean.getBalance())));
                    GameWithdrawActivity.this.f519l = Double.parseDouble(preWithdrawInfoBean.getBalance());
                    if (ListUtil.m9075b(preWithdrawInfoBean.getRules())) {
                        GameWithdrawActivity.this.f510c.setVisibility(0);
                        GameWithdrawActivity.this.f509b.setVisibility(0);
                        List<String> rules = preWithdrawInfoBean.getRules();
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < rules.size(); i++) {
                            GameHintBean gameHintBean = new GameHintBean();
                            gameHintBean.setTips(rules.get(i));
                            arrayList.add(gameHintBean);
                        }
                        GameWithdrawActivity.this.f511d.refreshAddItems(arrayList);
                        return;
                    }
                    GameWithdrawActivity.this.f510c.setVisibility(8);
                    GameWithdrawActivity.this.f509b.setVisibility(8);
                }
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.GameWithdrawActivity$b */
    /* loaded from: classes.dex */
    public class C0626b extends HttpCallback {

        /* renamed from: a */
        public final /* synthetic */ Dialog f521a;

        public C0626b(Dialog dialog) {
            this.f521a = dialog;
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            C4326m.m9110a(this.f521a);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            C4326m.m9110a(this.f521a);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9104a(str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            C4326m.m9110a(this.f521a);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            C4326m.m9110a(this.f521a);
            if (!TextUtils.isEmpty(str)) {
                JSONObject parseObject = JSON.parseObject(str);
                if (parseObject.containsKey(NotificationCompat.CATEGORY_MESSAGE)) {
                    String string = parseObject.getString(NotificationCompat.CATEGORY_MESSAGE);
                    if (!TextUtils.isEmpty(string)) {
                        ToastUtil.m9104a(string);
                    } else {
                        ToastUtil.m9104a(WordUtil.m9085a((int) R.string.str_withdraw_apply_success));
                    }
                } else {
                    ToastUtil.m9104a(WordUtil.m9085a((int) R.string.str_withdraw_apply_success));
                }
            } else {
                ToastUtil.m9104a(WordUtil.m9085a((int) R.string.str_withdraw_apply_success));
            }
            GameWithdrawActivity.this.finish();
        }
    }

    /* renamed from: G */
    public final void m21121G() {
        this.f517j.setEnabled(!TextUtils.isEmpty(this.f513f.getText().toString().trim()) && !TextUtils.isEmpty(this.f515h.getText().toString().trim()) && !TextUtils.isEmpty(this.f516i.getText().toString().trim()));
    }

    /* renamed from: N */
    public final void m21120N() {
        String trim = this.f513f.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            this.f513f.setError(WordUtil.m9085a((int) R.string.str_input_withdraw_amount));
            this.f513f.requestFocus();
            return;
        }
        String trim2 = this.f515h.getText().toString().trim();
        if (TextUtils.isEmpty(trim2)) {
            this.f515h.setError(WordUtil.m9085a((int) R.string.str_input_bank_account));
            this.f515h.requestFocus();
            return;
        }
        String trim3 = this.f516i.getText().toString().trim();
        if (TextUtils.isEmpty(trim3)) {
            this.f516i.setError(WordUtil.m9085a((int) R.string.str_input_account_user_name));
            this.f516i.requestFocus();
            return;
        }
        m21114a(trim2, trim3, trim);
    }

    /* renamed from: Q */
    public final void m21119Q() {
        HttpUtil.m9670j(new C0625a());
    }

    /* renamed from: R */
    public final void m21118R() {
        this.f510c = (TextView) findViewById(R.id.tv_hint);
        this.f509b = (RecyclerView) findViewById(R.id.hintRecyclerView);
        this.f509b.setNestedScrollingEnabled(false);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.f509b.setLayoutManager(linearLayoutManager);
        this.f509b.addItemDecoration(new SpacesItemDecoration(DpUtil.m9101a(this, 12)));
        this.f511d = new GameHintAdapter();
        this.f509b.setAdapter(this.f511d);
        this.f510c.setVisibility(8);
        this.f509b.setVisibility(8);
        this.f512e = (TextView) findViewById(R.id.tv_balance);
        this.f514g = (FrameLayout) findViewById(R.id.layout_loading);
        this.f513f = (EditText) findViewById(R.id.et_withdraw_amount);
        this.f515h = (EditText) findViewById(R.id.et_bank_account);
        this.f516i = (EditText) findViewById(R.id.et_user_name);
        this.f513f.addTextChangedListener(this);
        this.f515h.addTextChangedListener(this);
        this.f516i.addTextChangedListener(this);
        this.f518k = (TextView) findViewById(R.id.tv_arrive_amount);
        this.f517j = (TextView) findViewById(R.id.btn_confirm);
        this.f517j.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameWithdrawActivity.this.m21117a(view);
            }
        });
        this.f518k.setText("暂无到账金额");
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        m21121G();
        try {
            String trim = this.f513f.getText().toString().trim();
            if (trim.length() > 0) {
                double parseDouble = Double.parseDouble(trim);
                if (parseDouble > this.f519l) {
                    parseDouble = this.f519l;
                    String valueOf = String.valueOf(parseDouble);
                    this.f513f.setText(valueOf);
                    this.f513f.setSelection(valueOf.length());
                } else if (parseDouble == 0.0d && trim.length() > 1) {
                    this.f513f.setText("0");
                    this.f513f.setSelection(1);
                }
                String format = String.format("到账合计：¥%s元", Double.valueOf(parseDouble));
                int indexOf = format.indexOf("：");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) format);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-833711), indexOf + 1, format.length() - 1, 33);
                this.f518k.setText(spannableStringBuilder);
                return;
            }
            this.f518k.setText("暂无到账金额");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void subTitleClick(View view) {
        super.subTitleClick(view);
        IntentUtil.m9081a(this, GameWithdrawRecordActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_game_withdraw;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(getString(R.string.str_withdraw));
        m21292c(getString(R.string.str_withdraw_record));
        m21118R();
        m21119Q();
    }

    /* renamed from: a */
    public /* synthetic */ void m21117a(View view) {
        m21120N();
    }

    /* renamed from: a */
    public final void m21114a(String str, String str2, String str3) {
        Dialog a = C4326m.m9109a(this);
        C4326m.m9108a(this, a);
        HttpUtil.m9726b(str, str2, str3, new C0626b(a));
    }
}
