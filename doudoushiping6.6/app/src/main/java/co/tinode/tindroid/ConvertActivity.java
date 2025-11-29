package co.tinode.tindroid;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.support.p022v7.widget.Toolbar;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import co.tinode.tindroid.ConvertActivity;
import co.tinode.tindroid.bean.CurrencyBean;
import co.tinode.tindroid.bean.RateBean;
import co.tinode.tindroid.bean.WalletInfoBean;
import co.tinode.tindroid.presenter.ConvertPresenterImpl;
import co.tinode.tindroid.widgets.BottomListDialog;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.CashierInputFilter;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import java.util.Iterator;
import java.util.List;
import p477jc.mall.p487e.AbstractC18985b;
import p477jc.mall.p488f.AbstractC18996c;

/* loaded from: classes2.dex */
public class ConvertActivity extends JCCoreBasicActivity implements BottomListDialog.OnConfirmInterface, AbstractC18996c {

    /* renamed from: a */
    public Toolbar f3595a;

    /* renamed from: b */
    public TextView f3596b;

    /* renamed from: c */
    public BottomListDialog f3597c;

    /* renamed from: d */
    public View f3598d;

    /* renamed from: e */
    public View f3599e;

    /* renamed from: f */
    public View f3600f;

    /* renamed from: g */
    public TextView f3601g;

    /* renamed from: h */
    public TextView f3602h;

    /* renamed from: i */
    public TextView f3603i;

    /* renamed from: j */
    public TextView f3604j;

    /* renamed from: k */
    public TextView f3605k;

    /* renamed from: l */
    public TextView f3606l;

    /* renamed from: m */
    public TextView f3607m;

    /* renamed from: n */
    public EditText f3608n;

    /* renamed from: o */
    public EditText f3609o;

    /* renamed from: p */
    public int f3610p = 0;

    /* renamed from: q */
    public int f3611q = 0;

    /* renamed from: r */
    public AbstractC18985b f3612r;

    /* renamed from: a */
    public void m68587a() {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.ConvertActivity.8
            @Override // java.lang.Runnable
            public void run() {
                ConvertActivity convertActivity = ConvertActivity.this;
                convertActivity.f3597c.setDataList(((ConvertPresenterImpl) convertActivity.f3612r).f3880c);
                ConvertActivity.this.f3597c.showDialog();
            }
        });
    }

    /* renamed from: a */
    public void m68586a(final int i) {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.ConvertActivity.7
            @Override // java.lang.Runnable
            public void run() {
                int i2 = i;
                if (i2 == 0) {
                    ConvertActivity.this.f3598d.setVisibility(8);
                    ConvertActivity.this.f3599e.setVisibility(8);
                    ConvertActivity.this.f3600f.setVisibility(0);
                    return;
                }
                if (i2 == 1) {
                    ConvertActivity.this.f3598d.setVisibility(0);
                    ConvertActivity.this.f3599e.setVisibility(8);
                } else if (i2 == 2) {
                    ConvertActivity.this.f3598d.setVisibility(8);
                    ConvertActivity.this.f3599e.setVisibility(0);
                } else {
                    return;
                }
                ConvertActivity.this.f3600f.setVisibility(8);
            }
        });
    }

    @Override // android.app.Activity
    public void finish() {
        hideSoftInput();
        super.finish();
    }

    @Override // co.tinode.tindroid.widgets.BottomListDialog.OnConfirmInterface
    public void onConfirm(CurrencyBean currencyBean) {
        double d;
        ConvertPresenterImpl convertPresenterImpl = (ConvertPresenterImpl) this.f3612r;
        Iterator<RateBean> it2 = convertPresenterImpl.f3881d.iterator();
        while (true) {
            if (!it2.hasNext()) {
                d = 0.0d;
                break;
            }
            RateBean next = it2.next();
            if (convertPresenterImpl.f3879b.getCurrencyId() != next.getSourceId() || currencyBean.getId() != next.getTargetId()) {
                if (convertPresenterImpl.f3879b.getCurrencyId() == next.getTargetId() && currencyBean.getId() == next.getSourceId()) {
                    d = JCCoreInterface.bigDecimalFormat(1.0d / Double.parseDouble(next.getRate()), 2, 1);
                    break;
                }
            } else {
                d = JCCoreInterface.bigDecimalFormat(Double.parseDouble(next.getRate()), 2, 1);
                break;
            }
        }
        Log.e("兑换比例", "" + d);
        if (d > 0.0d) {
            convertPresenterImpl.f3883f = d;
            convertPresenterImpl.f3882e = currencyBean;
            AbstractC18996c cVar = convertPresenterImpl.f3878a;
            String name = currencyBean.getName();
            ConvertActivity convertActivity = (ConvertActivity) cVar;
            convertActivity.f3603i.setText("" + name);
            String trim = convertActivity.f3608n.getText().toString().trim();
            if (!JCCoreHttpInterface.isNull(trim)) {
                ((ConvertPresenterImpl) convertActivity.f3612r).m68513a(trim);
                return;
            }
            return;
        }
        JCCoreApplication.showJcToast("暂未配置汇率");
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setTheme(JCUITemplateUtil.getInstance().getTheme());
        setContentView(C1528R.C1532layout.ui_activity_convert);
        Toolbar toolbar = (Toolbar) findViewById(C1528R.C1531id.toolbar);
        this.f3595a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("转换");
        WalletInfoBean walletInfoBean = (WalletInfoBean) getIntent().getSerializableExtra("data");
        if (walletInfoBean == null) {
            finish();
        }
        this.f3612r = new ConvertPresenterImpl(walletInfoBean, this);
        findViewById(C1528R.C1531id.jccore_layout_empty);
        this.f3598d = findViewById(C1528R.C1531id.jccore_layout_progressBar);
        this.f3599e = findViewById(C1528R.C1531id.jccore_layout_error);
        this.f3600f = findViewById(C1528R.C1531id.layout_content);
        TextView textView = (TextView) findViewById(C1528R.C1531id.tv_retry);
        this.f3601g = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.ConvertActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((ConvertPresenterImpl) ConvertActivity.this.f3612r).m68514a();
            }
        });
        TextView textView2 = (TextView) findViewById(C1528R.C1531id.tv_changepassword);
        this.f3596b = textView2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.ConvertActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ConvertActivity.this.startActivity(new Intent(ConvertActivity.this, PwdActivity.class));
            }
        });
        this.f3597c = new BottomListDialog(this, this);
        TextView textView3 = (TextView) findViewById(C1528R.C1531id.tv_currency);
        this.f3603i = textView3;
        textView3.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.ConvertActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ConvertActivity convertActivity = ConvertActivity.this;
                List<CurrencyBean> list = ((ConvertPresenterImpl) convertActivity.f3612r).f3880c;
                convertActivity.m68587a();
            }
        });
        TextView textView4 = (TextView) findViewById(C1528R.C1531id.tv_currency_title);
        this.f3607m = textView4;
        textView4.setText(JCUIInterface.getInstance().richTextViewStar("兑换币种*：", Color.parseColor("#FF5224")));
        TextView textView5 = (TextView) findViewById(C1528R.C1531id.tv_amoun_title);
        this.f3602h = textView5;
        textView5.setText(JCUIInterface.getInstance().richTextViewStar("转换金额*：", Color.parseColor("#FF5224")));
        this.f3608n = (EditText) findViewById(C1528R.C1531id.et_amount);
        this.f3603i = (TextView) findViewById(C1528R.C1531id.tv_currency);
        this.f3604j = (TextView) findViewById(C1528R.C1531id.tv_amountTarget);
        TextView textView6 = (TextView) findViewById(C1528R.C1531id.tv_password_title);
        this.f3605k = textView6;
        textView6.setText(JCUIInterface.getInstance().richTextViewStar("交易密码*：", Color.parseColor("#FF5224")));
        this.f3609o = (EditText) findViewById(C1528R.C1531id.et_password);
        this.f3606l = (TextView) findViewById(C1528R.C1531id.tv_submitData);
        this.f3608n.setFilters(new InputFilter[]{new CashierInputFilter()});
        this.f3608n.addTextChangedListener(new TextWatcher() { // from class: co.tinode.tindroid.ConvertActivity.4
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                boolean z;
                TextView textView7;
                ConvertActivity.this.f3611q = charSequence.length();
                ConvertActivity convertActivity = ConvertActivity.this;
                if (convertActivity.f3611q <= 0 || convertActivity.f3610p <= 8) {
                    textView7 = ConvertActivity.this.f3606l;
                    z = false;
                } else {
                    textView7 = convertActivity.f3606l;
                    z = true;
                }
                textView7.setEnabled(z);
                ((ConvertPresenterImpl) ConvertActivity.this.f3612r).m68513a(charSequence);
            }
        });
        this.f3609o.addTextChangedListener(new TextWatcher() { // from class: co.tinode.tindroid.ConvertActivity.5
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                boolean z;
                TextView textView7;
                ConvertActivity.this.f3610p = charSequence.length();
                ConvertActivity convertActivity = ConvertActivity.this;
                if (convertActivity.f3610p <= 8 || convertActivity.f3611q <= 0) {
                    textView7 = ConvertActivity.this.f3606l;
                    z = false;
                } else {
                    textView7 = convertActivity.f3606l;
                    z = true;
                }
                textView7.setEnabled(z);
            }
        });
        this.f3606l.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.ConvertActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ConvertActivity convertActivity = ConvertActivity.this;
                String trim = convertActivity.f3609o.getText().toString().trim();
                String trim2 = convertActivity.f3608n.getText().toString().trim();
                final ConvertPresenterImpl convertPresenterImpl = (ConvertPresenterImpl) convertActivity.f3612r;
                if (convertPresenterImpl.f3882e != null) {
                    double parseDouble = Double.parseDouble("" + trim2);
                    long longValue = new Double(parseDouble * 100.0d).longValue();
                    long longValue2 = new Double(parseDouble * convertPresenterImpl.f3883f * 100.0d).longValue();
                    JCUIInterface.getInstance().jcBillAdd(convertPresenterImpl.f3879b.getId(), 2, trim, convertPresenterImpl.f3879b.getName(), "" + longValue, convertPresenterImpl.f3882e.getId(), convertPresenterImpl.f3882e.getName(), "" + longValue2, null, new RequestCallback() { // from class: co.tinode.tindroid.presenter.ConvertPresenterImpl.2
                        @Override // co.tinode.tinodesdk.http.RequestCallback
                        public void onFailure(int i, String str, ResponseBean responseBean) {
                            String str2;
                            if (111111 == i) {
                                str2 = "密码错误";
                            } else if (444444 == i) {
                                str2 = "余额不足";
                            } else if (222222 == i) {
                                str2 = "没有代理上线";
                            } else {
                                JCCoreApplication.showJcToast(str);
                                ((ConvertActivity) ConvertPresenterImpl.this.f3878a).hideWwatDialog();
                            }
                            JCCoreApplication.showJcToast(str2);
                            ((ConvertActivity) ConvertPresenterImpl.this.f3878a).hideWwatDialog();
                        }

                        @Override // co.tinode.tinodesdk.http.RequestCallback
                        public void onSuccess(ResponseBean responseBean) {
                            ((ConvertActivity) ConvertPresenterImpl.this.f3878a).hideWwatDialog();
                            ConvertActivity convertActivity2 = (ConvertActivity) ConvertPresenterImpl.this.f3878a;
                            if (convertActivity2 != null) {
                                JCCoreApplication.showJcToast("提交成功");
                                convertActivity2.finish();
                                return;
                            }
                            throw null;
                        }
                    });
                }
            }
        });
        ((ConvertPresenterImpl) this.f3612r).m68514a();
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
