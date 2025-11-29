package com.one.cucumber.p292ui.main;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Message;
import android.support.constraint.ConstraintLayout;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import com.bigkoo.pickerview.p111b.C3503a;
import com.bigkoo.pickerview.p113d.AbstractC3510e;
import com.bigkoo.pickerview.p115f.View$OnClickListenerC3523b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8834b;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.JsonBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.UpdatePayBeanEvent;
import com.one.cucumber.entity.main.BankBean;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.entity.main.PayBean;
import com.one.cucumber.p292ui.login.BindPhoneActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10728z;
import com.tomatolive.library.utils.ConstantUtils;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.main.BindBankActivity */
/* loaded from: classes4.dex */
public class BindBankActivity extends BaseActivity {

    /* renamed from: A */
    private static boolean f32174A = false;

    /* renamed from: w */
    private static final int f32175w = 1;

    /* renamed from: x */
    private static final int f32176x = 2;

    /* renamed from: y */
    private static final int f32177y = 3;

    /* renamed from: a */
    private ConstraintLayout f32179a;

    /* renamed from: b */
    private TextView f32180b;

    /* renamed from: c */
    private EditText f32181c;

    /* renamed from: d */
    private TextView f32182d;

    /* renamed from: e */
    private ConstraintLayout f32183e;

    /* renamed from: f */
    private EditText f32184f;

    /* renamed from: g */
    private TextView f32185g;

    /* renamed from: h */
    private EditText f32186h;

    /* renamed from: i */
    private TextView f32187i;

    /* renamed from: j */
    private TextView f32188j;

    /* renamed from: k */
    private int f32189k;

    /* renamed from: l */
    private boolean f32190l;

    /* renamed from: m */
    private UserInfoBean f32191m;

    /* renamed from: n */
    private String f32192n;

    /* renamed from: o */
    private CountDownTimerC9653a f32193o;

    /* renamed from: p */
    private TextView f32194p;

    /* renamed from: q */
    private EditText f32195q;

    /* renamed from: r */
    private BankBean f32196r;

    /* renamed from: s */
    private EditText f32197s;

    /* renamed from: z */
    private Thread f32201z;

    /* renamed from: t */
    private List<JsonBean> f32198t = new ArrayList();

    /* renamed from: u */
    private ArrayList<ArrayList<String>> f32199u = new ArrayList<>();

    /* renamed from: v */
    private ArrayList<ArrayList<ArrayList<String>>> f32200v = new ArrayList<>();
    @SuppressLint({"HandlerLeak"})

    /* renamed from: B */
    private Handler f32178B = new Handler() { // from class: com.one.cucumber.ui.main.BindBankActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i != 1) {
                if (i == 2) {
                    boolean unused = BindBankActivity.f32174A = true;
                    BindBankActivity.this.m39666h();
                }
            } else if (BindBankActivity.this.f32201z == null) {
                BindBankActivity.this.f32201z = new Thread(new Runnable() { // from class: com.one.cucumber.ui.main.BindBankActivity.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        BindBankActivity.this.m39664i();
                    }
                });
                BindBankActivity.this.f32201z.start();
            }
        }
    };

    /* renamed from: d */
    static /* synthetic */ int m39673d(BindBankActivity bindBankActivity) {
        int i = bindBankActivity.f32189k + 1;
        bindBankActivity.f32189k = i;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f32188j.setVisibility(0);
        this.f32191m = C10633an.m36595a().m36558l();
        UserInfoBean userInfoBean = this.f32191m;
        if (userInfoBean == null) {
            finish();
        } else if (TextUtils.isEmpty(userInfoBean.getPhone())) {
            startActivity(new Intent(this, BindPhoneActivity.class));
            finish();
        } else {
            this.f32192n = this.f32191m.getCountryCode();
            if (TextUtils.isEmpty(this.f32192n)) {
                this.f32192n = "+86";
            }
            m39670f();
            this.f32193o = new CountDownTimerC9653a(60000L, 1000L);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_bind_bank;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32183e = (ConstraintLayout) findViewById(C8607R.C8610id.cl_new);
        this.f32179a = (ConstraintLayout) findViewById(C8607R.C8610id.cl_code);
        this.f32180b = (TextView) findViewById(C8607R.C8610id.tv_phone);
        this.f32181c = (EditText) findViewById(C8607R.C8610id.et_code);
        this.f32184f = (EditText) findViewById(C8607R.C8610id.et_name);
        this.f32185g = (TextView) findViewById(C8607R.C8610id.tv_bank);
        this.f32186h = (EditText) findViewById(C8607R.C8610id.et_bank_number);
        this.f32187i = (TextView) findViewById(C8607R.C8610id.tv_submit);
        this.f32188j = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f32182d = (TextView) findViewById(C8607R.C8610id.tv_get_code);
        this.f32194p = (TextView) findViewById(C8607R.C8610id.tv_area);
        this.f32195q = (EditText) findViewById(C8607R.C8610id.et_open_where);
        this.f32197s = (EditText) findViewById(C8607R.C8610id.et_phone);
        m39687a(this.f32186h);
        m39687a(this.f32184f);
        m39687a(this.f32195q);
        m39687a(this.f32185g);
        m39687a(this.f32194p);
        m39687a(this.f32197s);
        m39662j();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.tv_submit, C8607R.C8610id.tv_bank, C8607R.C8610id.tv_area, C8607R.C8610id.tv_get_code);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        int id = view.getId();
        if (id == C8607R.C8610id.iv_back) {
            finish();
        } else if (id == C8607R.C8610id.tv_submit) {
            int i = this.f32189k;
            if (i == 0) {
                m39678b();
            } else if (i == 1) {
                m39676c();
            }
        } else if (id == C8607R.C8610id.tv_bank) {
            m39690a();
        } else if (id == C8607R.C8610id.tv_area) {
            if (f32174A) {
                m39666h();
            } else {
                this.f32178B.sendEmptyMessage(1);
            }
        } else if (id == C8607R.C8610id.tv_get_code) {
            m39668g();
        }
    }

    /* renamed from: a */
    private void m39690a() {
        C9314l.m40425a(this.mContext, C8915i.f29320dd, new TypeToken<HttpResult<ArrayList<BankBean>>>() { // from class: com.one.cucumber.ui.main.BindBankActivity.7
        }.getType(), (Map<String, Object>) null, true, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<BankBean>>() { // from class: com.one.cucumber.ui.main.BindBankActivity.6
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<BankBean>> httpResult) {
                BindBankActivity.this.m39686a(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                C10650ay.m36467a(responseThrowable.getMessage());
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<BankBean>> httpResult) {
                BindBankActivity.this.m39686a(httpResult);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39686a(HttpResult<ArrayList<BankBean>> httpResult) {
        if (httpResult.data != null && httpResult.data.size() != 0) {
            m39681a(httpResult.data);
        }
    }

    /* renamed from: b */
    private void m39678b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("phone", this.f32191m.getPhone());
            jSONObject.put("smsCode", this.f32181c.getText().toString());
            jSONObject.put("countryCode", this.f32192n);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        C9314l.m40419a(this.mContext, C8915i.f29160ac, new TypeToken<HttpResult<Object>>() { // from class: com.one.cucumber.ui.main.BindBankActivity.9
        }.getType(), false, true, jSONObject, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<Object>() { // from class: com.one.cucumber.ui.main.BindBankActivity.8
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<Object> httpResult) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<Object> httpResult) {
                BindBankActivity.m39673d(BindBankActivity.this);
                BindBankActivity.this.m39670f();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                C10650ay.m36467a(responseThrowable.message);
            }
        });
    }

    /* renamed from: c */
    private void m39676c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C8911g.f28996F, this.f32184f.getText().toString());
            jSONObject.put("bankName", this.f32185g.getText().toString());
            jSONObject.put("bankCode", this.f32196r.getBankCode());
            jSONObject.put("cardNo", this.f32186h.getText().toString());
            jSONObject.put("phone", this.f32197s.getText().toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        C9314l.m40419a(this.mContext, C8915i.f29321de, new TypeToken<HttpResult<List<C8834b>>>() { // from class: com.one.cucumber.ui.main.BindBankActivity.11
        }.getType(), false, true, jSONObject, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<List<C8834b>>() { // from class: com.one.cucumber.ui.main.BindBankActivity.10
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<List<C8834b>> httpResult) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<List<C8834b>> httpResult) {
                List<C8834b> list = httpResult.data;
                if (list != null && list.size() != 0) {
                    PayBean payBean = new PayBean();
                    payBean.setAccountNo("尾号" + BindBankActivity.this.f32186h.getText().toString().substring(BindBankActivity.this.f32186h.getText().toString().length() - 4));
                    payBean.setAccountName(BindBankActivity.this.f32185g.getText().toString());
                    payBean.setAccountId(list.get(0).m41576a());
                    payBean.setPayType(2);
                    payBean.setUserName(BindBankActivity.this.f32184f.getText().toString());
                    EventBus.getDefault().post(new UpdatePayBeanEvent(payBean));
                    C10650ay.m36467a(BindBankActivity.this.getResources().getString(C8607R.string.txt_bind_success));
                    BindBankActivity.this.finish();
                }
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                C10650ay.m36467a(responseThrowable.message);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m39674d() {
        if (!TextUtils.isEmpty(this.f32184f.getText().toString().trim()) && !TextUtils.isEmpty(this.f32185g.getText().toString().trim()) && !TextUtils.isEmpty(this.f32186h.getText().toString().trim()) && !TextUtils.isEmpty(this.f32197s.getText().toString().trim())) {
            this.f32187i.setEnabled(true);
            this.f32187i.setClickable(true);
            return;
        }
        this.f32187i.setEnabled(false);
        this.f32187i.setClickable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m39672e() {
        if (!TextUtils.isEmpty(this.f32181c.getText().toString().trim())) {
            this.f32187i.setEnabled(true);
        } else {
            this.f32187i.setEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m39670f() {
        hideKeyBoard(this);
        int i = this.f32189k;
        if (i == 0) {
            this.f32188j.setText(getString(C8607R.string.txt_code_title));
            this.f32179a.setVisibility(0);
            this.f32183e.setVisibility(8);
            TextView textView = this.f32180b;
            textView.setText(this.f32192n + ConstantUtils.PLACEHOLDER_STR_TWO + this.f32191m.getPhone());
            m39668g();
        } else if (i == 1) {
            this.f32188j.setText(getString(C8607R.string.txt_bank_bind));
            this.f32179a.setVisibility(8);
            this.f32183e.setVisibility(0);
            m39674d();
        }
    }

    /* renamed from: a */
    private void m39681a(final ArrayList<BankBean> arrayList) {
        if (!this.f32190l) {
            final Dialog dialog = new Dialog(this.mContext, C8607R.style.ActionSheetDialogStyle);
            View inflate = View.inflate(this.mContext, C8607R.C8611layout.dialog_bank_list, null);
            RecyclerView recyclerView = (RecyclerView) inflate.findViewById(C8607R.C8610id.recyclerView);
            recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 1));
            ((TextView) inflate.findViewById(C8607R.C8610id.tv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.main.-$$Lambda$BindBankActivity$8NsGu9QJDUo_hbkkxWwKfPc08J4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    dialog.dismiss();
                }
            });
            BaseQuickAdapter<BankBean, BaseViewHolder> baseQuickAdapter = new BaseQuickAdapter<BankBean, BaseViewHolder>(C8607R.C8611layout.item_bank_list, arrayList) { // from class: com.one.cucumber.ui.main.BindBankActivity.12
                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a */
                public void convert(BaseViewHolder baseViewHolder, BankBean bankBean) {
                    baseViewHolder.setText(C8607R.C8610id.tv_name, bankBean.getName());
                }
            };
            baseQuickAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.main.-$$Lambda$BindBankActivity$NaITl9c3IaFJ0y_uK92b9V11j_s
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter2, View view, int i) {
                    BindBankActivity.this.m39680a(arrayList, dialog, baseQuickAdapter2, view, i);
                }
            });
            recyclerView.setAdapter(baseQuickAdapter);
            dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.one.cucumber.ui.main.-$$Lambda$BindBankActivity$OxScO7mqqAyCtCfAVz4VgWCFofs
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    BindBankActivity.this.m39688a(dialogInterface);
                }
            });
            inflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            dialog.setContentView(inflate);
            Window window = dialog.getWindow();
            window.setGravity(80);
            window.getDecorView().setPadding(0, 300, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setGravity(80);
            window.setWindowAnimations(C8607R.style.dialogWindowAnim);
            dialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39680a(ArrayList arrayList, Dialog dialog, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        this.f32196r = (BankBean) arrayList.get(i);
        this.f32185g.setText(this.f32196r.getName());
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39688a(DialogInterface dialogInterface) {
        this.f32190l = false;
    }

    /* renamed from: g */
    private void m39668g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("phone", this.f32191m.getPhone());
            jSONObject.put("type", "bindPhone");
            jSONObject.put("countryCode", this.f32192n);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        C9314l.m40419a(this.mContext, C8915i.f29159ab, new TypeToken<HttpResult<ArrayList<Object>>>() { // from class: com.one.cucumber.ui.main.BindBankActivity.2
        }.getType(), false, true, jSONObject, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<Object>>() { // from class: com.one.cucumber.ui.main.BindBankActivity.13
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<Object>> httpResult) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<Object>> httpResult) {
                BindBankActivity.this.f32193o.start();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                C10650ay.m36467a(responseThrowable.message);
            }
        });
    }

    /* renamed from: com.one.cucumber.ui.main.BindBankActivity$a */
    /* loaded from: classes4.dex */
    class CountDownTimerC9653a extends CountDownTimer {
        public CountDownTimerC9653a(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            BindBankActivity.this.f32182d.setClickable(false);
            TextView textView = BindBankActivity.this.f32182d;
            textView.setText("已发送（" + (j / 1000) + "S)");
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            BindBankActivity.this.f32182d.setClickable(true);
            BindBankActivity.this.f32182d.setText("重新获取");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m39666h() {
        hideKeyBoard(this);
        View$OnClickListenerC3523b a = new C3503a(this, new AbstractC3510e() { // from class: com.one.cucumber.ui.main.BindBankActivity.3
            @Override // com.bigkoo.pickerview.p113d.AbstractC3510e
            public void onOptionsSelect(int i, int i2, int i3, View view) {
                String str = "";
                String pickerViewText = BindBankActivity.this.f32198t.size() > 0 ? ((JsonBean) BindBankActivity.this.f32198t.get(i)).getPickerViewText() : str;
                String str2 = (BindBankActivity.this.f32199u.size() <= 0 || ((ArrayList) BindBankActivity.this.f32199u.get(i)).size() <= 0) ? str : (String) ((ArrayList) BindBankActivity.this.f32199u.get(i)).get(i2);
                if (BindBankActivity.this.f32199u.size() > 0 && ((ArrayList) BindBankActivity.this.f32200v.get(i)).size() > 0 && ((ArrayList) ((ArrayList) BindBankActivity.this.f32200v.get(i)).get(i2)).size() > 0) {
                    str = (String) ((ArrayList) ((ArrayList) BindBankActivity.this.f32200v.get(i)).get(i2)).get(i3);
                }
                BindBankActivity.this.f32194p.setText(pickerViewText + str2 + str);
            }
        }).m60292c(getString(C8607R.string.txt_open_area)).m60301a(getString(C8607R.string.pay_txt_confirm)).m60295b(getString(C8607R.string.cancel)).m60281k(-7829368).m60280l(-16777216).m60282j(20).m60312a();
        a.m60177a(this.f32198t, this.f32199u, this.f32200v);
        a.m60195d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m39664i() {
        ArrayList<JsonBean> a = m39682a(new C10728z().m35976a(this, "province.json"));
        this.f32198t = a;
        for (int i = 0; i < a.size(); i++) {
            ArrayList<String> arrayList = new ArrayList<>();
            ArrayList<ArrayList<String>> arrayList2 = new ArrayList<>();
            for (int i2 = 0; i2 < a.get(i).getCityList().size(); i2++) {
                arrayList.add(a.get(i).getCityList().get(i2).getName());
                ArrayList<String> arrayList3 = new ArrayList<>();
                arrayList3.addAll(a.get(i).getCityList().get(i2).getArea());
                arrayList2.add(arrayList3);
            }
            this.f32199u.add(arrayList);
            this.f32200v.add(arrayList2);
        }
        this.f32178B.sendEmptyMessage(2);
    }

    /* renamed from: a */
    public ArrayList<JsonBean> m39682a(String str) {
        ArrayList<JsonBean> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArray = new JSONArray(str);
            Gson gson = new Gson();
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add((JsonBean) gson.fromJson(jSONArray.optJSONObject(i).toString(), (Class<Object>) JsonBean.class));
            }
        } catch (Exception e) {
            e.printStackTrace();
            this.f32178B.sendEmptyMessage(3);
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m39687a(TextView textView) {
        textView.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.main.BindBankActivity.4
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                BindBankActivity.this.m39674d();
            }
        });
    }

    /* renamed from: j */
    private void m39662j() {
        this.f32181c.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.main.BindBankActivity.5
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                BindBankActivity.this.m39672e();
            }
        });
    }
}
