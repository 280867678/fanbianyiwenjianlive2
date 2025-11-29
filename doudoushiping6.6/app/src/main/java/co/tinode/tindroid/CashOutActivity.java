package co.tinode.tindroid;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.app.ActivityCompat;
import android.support.p019v4.app.FragmentActivity;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.Toolbar;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tindroid.CashOutActivity;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.bean.CurrencyBean;
import co.tinode.tindroid.bean.WalletInfoBean;
import co.tinode.tindroid.presenter.CashOutPresenterImpl;
import co.tinode.tindroid.widgets.BottomDialog;
import co.tinode.tindroid.widgets.BottomListDialog;
import co.tinode.tinodesdk.C1908R;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.PathUtils;
import co.tinode.tinodesdk.basic.CashierInputFilter;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.tomatolive.library.utils.LogConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import p477jc.glide.Glide;
import p477jc.glide.request.RequestOptions;
import p477jc.mall.p487e.AbstractC18984a;
import p477jc.mall.p488f.AbstractC18995b;
import p477jc.photopicker.activity.BGAPhotoPickerActivity;
import p477jc.photopicker.util.BGAPhotoHelper;
import p477jc.photopicker.util.BGAPhotoPickerUtil;

/* loaded from: classes2.dex */
public class CashOutActivity extends JCCoreBasicActivity implements BottomListDialog.OnConfirmInterface, AbstractC18995b {

    /* renamed from: B */
    public AbstractC18984a f3550B;

    /* renamed from: C */
    public BottomListDialog f3551C;

    /* renamed from: D */
    public LinearLayout f3552D;

    /* renamed from: E */
    public EditText f3553E;

    /* renamed from: F */
    public EditText f3554F;

    /* renamed from: G */
    public EditText f3555G;

    /* renamed from: H */
    public LinearLayout f3556H;

    /* renamed from: I */
    public EditText f3557I;

    /* renamed from: J */
    public EditText f3558J;

    /* renamed from: K */
    public ImageView f3559K;

    /* renamed from: L */
    public ImageView f3560L;

    /* renamed from: M */
    public LinearLayout f3561M;

    /* renamed from: N */
    public EditText f3562N;

    /* renamed from: O */
    public EditText f3563O;

    /* renamed from: P */
    public ImageView f3564P;

    /* renamed from: Q */
    public ImageView f3565Q;

    /* renamed from: R */
    public ArrayList<String> f3566R;

    /* renamed from: S */
    public BottomDialog f3567S;

    /* renamed from: b */
    public BGAPhotoHelper f3570b;

    /* renamed from: c */
    public Toolbar f3571c;

    /* renamed from: d */
    public View f3572d;

    /* renamed from: e */
    public View f3573e;

    /* renamed from: f */
    public View f3574f;

    /* renamed from: g */
    public TextView f3575g;

    /* renamed from: h */
    public TextView f3576h;

    /* renamed from: i */
    public TextView f3577i;

    /* renamed from: j */
    public TextView f3578j;

    /* renamed from: k */
    public TextView f3579k;

    /* renamed from: l */
    public TextView f3580l;

    /* renamed from: m */
    public TextView f3581m;

    /* renamed from: n */
    public TextView f3582n;

    /* renamed from: o */
    public TextView f3583o;

    /* renamed from: p */
    public TextView f3584p;

    /* renamed from: q */
    public TextView f3585q;

    /* renamed from: r */
    public TextView f3586r;

    /* renamed from: s */
    public TextView f3587s;

    /* renamed from: t */
    public TextView f3588t;

    /* renamed from: u */
    public TextView f3589u;

    /* renamed from: v */
    public TextView f3590v;

    /* renamed from: w */
    public TextView f3591w;

    /* renamed from: x */
    public EditText f3592x;

    /* renamed from: y */
    public EditText f3593y;

    /* renamed from: a */
    public int f3569a = 5;

    /* renamed from: z */
    public int f3594z = 0;

    /* renamed from: A */
    public int f3549A = 0;

    /* renamed from: T */
    public TextWatcher f3568T = new TextWatcher() { // from class: co.tinode.tindroid.CashOutActivity.11
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            CashOutActivity.this.m68589c();
        }
    };

    /* renamed from: co.tinode.tindroid.CashOutActivity$10 */
    /* loaded from: classes2.dex */
    public class C118810 implements BottomDialog.OnBottonItemClickListener {
        public C118810() {
        }

        @Override // co.tinode.tindroid.widgets.BottomDialog.OnBottonItemClickListener
        public void itemclick(BottomDialog.ITEM item, int i, Map<String, Object> map) {
            if (BottomDialog.ITEM.ITEM1 == item) {
                CashOutActivity cashOutActivity = CashOutActivity.this;
                if (cashOutActivity == null) {
                    throw null;
                } else if (ContextCompat.checkSelfPermission(cashOutActivity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    ActivityCompat.requestPermissions(cashOutActivity, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 101);
                } else {
                    cashOutActivity.startActivityForResult(new BGAPhotoPickerActivity.IntentBuilder(cashOutActivity).maxChooseCount(cashOutActivity.f3569a).selectedPhotos(cashOutActivity.f3566R).pauseOnScroll(false).build(), 101);
                }
            } else if (BottomDialog.ITEM.ITEM2 == item) {
                CashOutActivity.this.m68592a(103);
            }
        }
    }

    /* renamed from: a */
    public void m68593a() {
        JCCoreApplication.showJcToast("提交成功");
        finish();
    }

    /* renamed from: a */
    public void m68592a(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"}, i);
            return;
        }
        BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
        this.f3570b = bGAPhotoHelper;
        try {
            startActivityForResult(bGAPhotoHelper.getTakePhotoIntent(), i);
        } catch (Exception unused) {
            BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
        }
    }

    /* renamed from: b */
    public void m68591b() {
        ImageView imageView;
        m68589c();
        ArrayList<String> arrayList = this.f3566R;
        if (arrayList != null && arrayList.size() >= 1) {
            String trim = this.f3591w.getText().toString().trim();
            if ("支付宝".equals(trim)) {
                Glide.with((FragmentActivity) this).load(new File(this.f3566R.get(0))).apply(new RequestOptions()).into(this.f3559K);
                this.f3559K.setVisibility(0);
                imageView = this.f3560L;
            } else if ("微信".equals(trim)) {
                Glide.with((FragmentActivity) this).load(new File(this.f3566R.get(0))).apply(new RequestOptions()).into(this.f3564P);
                this.f3564P.setVisibility(0);
                imageView = this.f3565Q;
            } else {
                return;
            }
            imageView.setVisibility(8);
        }
    }

    /* renamed from: b */
    public void m68590b(final int i) {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.CashOutActivity.9
            @Override // java.lang.Runnable
            public void run() {
                int i2 = i;
                if (i2 == 0) {
                    CashOutActivity.this.f3572d.setVisibility(8);
                    CashOutActivity.this.f3573e.setVisibility(8);
                    CashOutActivity.this.f3574f.setVisibility(0);
                    return;
                }
                if (i2 == 1) {
                    CashOutActivity.this.f3572d.setVisibility(0);
                    CashOutActivity.this.f3573e.setVisibility(8);
                } else if (i2 == 2) {
                    CashOutActivity.this.f3572d.setVisibility(8);
                    CashOutActivity.this.f3573e.setVisibility(0);
                } else {
                    return;
                }
                CashOutActivity.this.f3574f.setVisibility(8);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00a6, code lost:
        if (co.tinode.tinodesdk.JCCoreHttpInterface.isNull(r5) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0101, code lost:
        if (co.tinode.tinodesdk.JCCoreHttpInterface.isNull(r4) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x015a, code lost:
        if (co.tinode.tinodesdk.JCCoreHttpInterface.isNull(r4) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x015c, code lost:
        r8.f3579k.setEnabled(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:?, code lost:
        return;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m68589c() {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.CashOutActivity.m68589c():void");
    }

    /* renamed from: c */
    public void m68588c(int i) {
        if (i == 1) {
            showWaitDialog();
        } else {
            hideWwatDialog();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        hideSoftInput();
        super.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 101) {
                this.f3566R = BGAPhotoPickerActivity.getSelectedPhotos(intent);
            } else if (i == 103) {
                ArrayList arrayList = new ArrayList(Arrays.asList(this.f3570b.getCameraFilePath()));
                if (arrayList.size() >= 1) {
                    if (this.f3566R == null) {
                        this.f3566R = new ArrayList<>();
                    }
                    this.f3566R.add(arrayList.get(0));
                } else {
                    return;
                }
            }
            m68591b();
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // co.tinode.tindroid.widgets.BottomListDialog.OnConfirmInterface
    public void onConfirm(CurrencyBean currencyBean) {
        ImageView imageView;
        CashOutPresenterImpl cashOutPresenterImpl = (CashOutPresenterImpl) this.f3550B;
        cashOutPresenterImpl.f3877e = currencyBean;
        if (currencyBean != null) {
            AbstractC18995b bVar = cashOutPresenterImpl.f3876d;
            String name = currencyBean.getName();
            CashOutActivity cashOutActivity = (CashOutActivity) bVar;
            TextView textView = cashOutActivity.f3591w;
            textView.setText("" + name);
            String trim = cashOutActivity.f3591w.getText().toString().trim();
            if ("银行卡".equals(trim)) {
                cashOutActivity.f3552D.setVisibility(0);
                cashOutActivity.f3556H.setVisibility(8);
                cashOutActivity.f3561M.setVisibility(8);
                cashOutActivity.f3553E.setText("");
                cashOutActivity.f3554F.setText("");
                cashOutActivity.f3555G.setText("");
            } else {
                if ("支付宝".equals(trim)) {
                    cashOutActivity.f3552D.setVisibility(8);
                    cashOutActivity.f3556H.setVisibility(0);
                    cashOutActivity.f3561M.setVisibility(8);
                    cashOutActivity.f3557I.setText("");
                    cashOutActivity.f3558J.setText("");
                    cashOutActivity.f3559K.setImageDrawable(null);
                    cashOutActivity.f3559K.setVisibility(8);
                    imageView = cashOutActivity.f3560L;
                } else if ("微信".equals(trim)) {
                    cashOutActivity.f3552D.setVisibility(8);
                    cashOutActivity.f3556H.setVisibility(8);
                    cashOutActivity.f3561M.setVisibility(0);
                    cashOutActivity.f3562N.setText("");
                    cashOutActivity.f3563O.setText("");
                    cashOutActivity.f3564P.setImageDrawable(null);
                    cashOutActivity.f3564P.setVisibility(8);
                    imageView = cashOutActivity.f3565Q;
                } else {
                    cashOutActivity.f3552D.setVisibility(8);
                    cashOutActivity.f3556H.setVisibility(8);
                    cashOutActivity.f3561M.setVisibility(8);
                }
                imageView.setVisibility(0);
            }
            cashOutActivity.m68589c();
        }
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setTheme(JCUITemplateUtil.getInstance().getTheme());
        setContentView(C1528R.C1532layout.ui_activity_cashout);
        Toolbar toolbar = (Toolbar) findViewById(C1528R.C1531id.toolbar);
        this.f3571c = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("提现");
        WalletInfoBean walletInfoBean = (WalletInfoBean) getIntent().getSerializableExtra("data");
        if (walletInfoBean == null) {
            finish();
        }
        this.f3550B = new CashOutPresenterImpl(walletInfoBean, this);
        findViewById(C1528R.C1531id.jccore_layout_empty);
        this.f3572d = findViewById(C1528R.C1531id.jccore_layout_progressBar);
        this.f3573e = findViewById(C1528R.C1531id.jccore_layout_error);
        this.f3574f = findViewById(C1528R.C1531id.layout_content);
        TextView textView = (TextView) findViewById(C1528R.C1531id.tv_retry);
        this.f3575g = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.CashOutActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((CashOutPresenterImpl) CashOutActivity.this.f3550B).m68515a();
            }
        });
        this.f3552D = (LinearLayout) findViewById(C1528R.C1531id.layout_bank);
        this.f3553E = (EditText) findViewById(C1528R.C1531id.et_bankName);
        this.f3554F = (EditText) findViewById(C1528R.C1531id.et_bankAccount);
        this.f3555G = (EditText) findViewById(C1528R.C1531id.et_bankFullname);
        this.f3556H = (LinearLayout) findViewById(C1528R.C1531id.layout_alipay);
        this.f3557I = (EditText) findViewById(C1528R.C1531id.et_alipayAccount);
        this.f3558J = (EditText) findViewById(C1528R.C1531id.et_alipayFullname);
        this.f3559K = (ImageView) findViewById(C1528R.C1531id.iv_alipaySource);
        ImageView imageView = (ImageView) findViewById(C1528R.C1531id.iv_alipayAdd);
        this.f3560L = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.CashOutActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CashOutActivity cashOutActivity = CashOutActivity.this;
                if (cashOutActivity != null) {
                    BottomDialog bottomDialog = new BottomDialog(cashOutActivity, 0, new C118810(), null);
                    cashOutActivity.f3567S = bottomDialog;
                    bottomDialog.showDialog();
                    return;
                }
                throw null;
            }
        });
        this.f3561M = (LinearLayout) findViewById(C1528R.C1531id.layout_wechat);
        this.f3562N = (EditText) findViewById(C1528R.C1531id.et_wechatyAccount);
        this.f3563O = (EditText) findViewById(C1528R.C1531id.et_wechatFullname);
        this.f3564P = (ImageView) findViewById(C1528R.C1531id.iv_wechatSource);
        ImageView imageView2 = (ImageView) findViewById(C1528R.C1531id.iv_wechatAdd);
        this.f3565Q = imageView2;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.CashOutActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CashOutActivity cashOutActivity = CashOutActivity.this;
                if (cashOutActivity != null) {
                    BottomDialog bottomDialog = new BottomDialog(cashOutActivity, 0, new C118810(), null);
                    cashOutActivity.f3567S = bottomDialog;
                    bottomDialog.showDialog();
                    return;
                }
                throw null;
            }
        });
        TextView textView2 = (TextView) findViewById(C1528R.C1531id.tv_changepassword);
        this.f3590v = textView2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.CashOutActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CashOutActivity.this.startActivity(new Intent(CashOutActivity.this, PwdActivity.class));
            }
        });
        TextView textView3 = (TextView) findViewById(C1528R.C1531id.tv_bankNameTitle);
        this.f3580l = textView3;
        textView3.setText(JCUIInterface.getInstance().richTextViewStar("开户行*：", Color.parseColor("#FF5224")));
        TextView textView4 = (TextView) findViewById(C1528R.C1531id.tv_bankAccountTitle);
        this.f3581m = textView4;
        textView4.setText(JCUIInterface.getInstance().richTextViewStar("收款账号*：", Color.parseColor("#FF5224")));
        TextView textView5 = (TextView) findViewById(C1528R.C1531id.tv_bankFullnameTitle);
        this.f3582n = textView5;
        textView5.setText(JCUIInterface.getInstance().richTextViewStar("姓名*：", Color.parseColor("#FF5224")));
        TextView textView6 = (TextView) findViewById(C1528R.C1531id.tv_alipayAccountTitle);
        this.f3583o = textView6;
        textView6.setText(JCUIInterface.getInstance().richTextViewStar("收款账号*：：", Color.parseColor("#FF5224")));
        TextView textView7 = (TextView) findViewById(C1528R.C1531id.tv_alipayFullnameTitle);
        this.f3584p = textView7;
        textView7.setText(JCUIInterface.getInstance().richTextViewStar("姓名*：", Color.parseColor("#FF5224")));
        TextView textView8 = (TextView) findViewById(C1528R.C1531id.tv_alipaySourceTitle);
        this.f3585q = textView8;
        textView8.setText(JCUIInterface.getInstance().richTextViewStar("收款二维码*：", Color.parseColor("#FF5224")));
        TextView textView9 = (TextView) findViewById(C1528R.C1531id.tv_wechatyAccountTitle);
        this.f3586r = textView9;
        textView9.setText(JCUIInterface.getInstance().richTextViewStar("收款账号*：", Color.parseColor("#FF5224")));
        TextView textView10 = (TextView) findViewById(C1528R.C1531id.tv_wechatFullnameTitle);
        this.f3587s = textView10;
        textView10.setText(JCUIInterface.getInstance().richTextViewStar("姓名*：", Color.parseColor("#FF5224")));
        TextView textView11 = (TextView) findViewById(C1528R.C1531id.tv_wechatSourceTitle);
        this.f3588t = textView11;
        textView11.setText(JCUIInterface.getInstance().richTextViewStar("收款二维码*：", Color.parseColor("#FF5224")));
        TextView textView12 = (TextView) findViewById(C1528R.C1531id.tv_collectMoneyTypeTitle);
        this.f3589u = textView12;
        textView12.setText(JCUIInterface.getInstance().richTextViewStar("收款方式*：", Color.parseColor("#FF5224")));
        TextView textView13 = (TextView) findViewById(C1528R.C1531id.tv_amoun_title);
        this.f3576h = textView13;
        textView13.setText(JCUIInterface.getInstance().richTextViewStar("提现金额*：", Color.parseColor("#FF5224")));
        this.f3592x = (EditText) findViewById(C1528R.C1531id.et_amount);
        TextView textView14 = (TextView) findViewById(C1528R.C1531id.tv_currency);
        this.f3577i = (TextView) findViewById(C1528R.C1531id.tv_amountTarget);
        this.f3551C = new BottomListDialog(this, this);
        TextView textView15 = (TextView) findViewById(C1528R.C1531id.tv_collectMoneyType);
        this.f3591w = textView15;
        textView15.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.CashOutActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new CurrencyBean(1L, "银行卡"));
                arrayList.add(new CurrencyBean(2L, "支付宝"));
                arrayList.add(new CurrencyBean(3L, "微信"));
                CashOutActivity.this.f3551C.setDataList(arrayList);
                CashOutActivity.this.f3551C.showDialog();
            }
        });
        TextView textView16 = (TextView) findViewById(C1528R.C1531id.tv_password_title);
        this.f3578j = textView16;
        textView16.setText(JCUIInterface.getInstance().richTextViewStar("交易密码*：", Color.parseColor("#FF5224")));
        this.f3593y = (EditText) findViewById(C1528R.C1531id.et_password);
        this.f3579k = (TextView) findViewById(C1528R.C1531id.tv_submitData);
        this.f3592x.setFilters(new InputFilter[]{new CashierInputFilter()});
        this.f3592x.addTextChangedListener(new TextWatcher() { // from class: co.tinode.tindroid.CashOutActivity.6
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                CashOutActivity.this.f3549A = charSequence.length();
                CashOutActivity.this.m68589c();
                CashOutPresenterImpl cashOutPresenterImpl = (CashOutPresenterImpl) CashOutActivity.this.f3550B;
                if (cashOutPresenterImpl == null) {
                    throw null;
                } else if (charSequence.length() < 1) {
                    TextView textView17 = ((CashOutActivity) cashOutPresenterImpl.f3876d).f3577i;
                    textView17.setText("0.00");
                } else {
                    AbstractC18995b bVar = cashOutPresenterImpl.f3876d;
                    StringBuilder sb = new StringBuilder();
                    sb.append("");
                    sb.append(JCCoreInterface.doubleFormat2(Double.parseDouble("" + ((Object) charSequence)) * cashOutPresenterImpl.f3874b));
                    String sb2 = sb.toString();
                    TextView textView18 = ((CashOutActivity) bVar).f3577i;
                    textView18.setText("" + sb2);
                }
            }
        });
        this.f3593y.addTextChangedListener(new TextWatcher() { // from class: co.tinode.tindroid.CashOutActivity.7
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                CashOutActivity.this.f3594z = charSequence.length();
                CashOutActivity.this.m68589c();
            }
        });
        this.f3553E.addTextChangedListener(this.f3568T);
        this.f3554F.addTextChangedListener(this.f3568T);
        this.f3555G.addTextChangedListener(this.f3568T);
        this.f3557I.addTextChangedListener(this.f3568T);
        this.f3558J.addTextChangedListener(this.f3568T);
        this.f3562N.addTextChangedListener(this.f3568T);
        this.f3563O.addTextChangedListener(this.f3568T);
        this.f3579k.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.CashOutActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String str;
                CashOutActivity cashOutActivity = CashOutActivity.this;
                String trim = cashOutActivity.f3591w.getText().toString().trim();
                String trim2 = cashOutActivity.f3592x.getText().toString().trim();
                if (JCCoreHttpInterface.isNull(trim2)) {
                    str = "提现金额不能为空！";
                } else {
                    final String trim3 = cashOutActivity.f3593y.getText().toString().trim();
                    if (JCCoreHttpInterface.isNull(trim3)) {
                        str = "密码不能为空！";
                    } else if ("银行卡".equals(trim)) {
                        String trim4 = cashOutActivity.f3553E.getText().toString().trim();
                        if (JCCoreHttpInterface.isNull(trim4)) {
                            str = "开户行不能为空！";
                        } else {
                            String trim5 = cashOutActivity.f3554F.getText().toString().trim();
                            if (!JCCoreHttpInterface.isNull(trim5)) {
                                if (!JCCoreInterface.checkBankCard(trim5)) {
                                    str = "收款账号不合法！";
                                } else {
                                    String trim6 = cashOutActivity.f3555G.getText().toString().trim();
                                    if (!JCCoreHttpInterface.isNull(trim6)) {
                                        final CashOutPresenterImpl cashOutPresenterImpl = (CashOutPresenterImpl) cashOutActivity.f3550B;
                                        if (cashOutPresenterImpl == null) {
                                            throw null;
                                        } else if (trim2.length() >= 1) {
                                            double parseDouble = Double.parseDouble("" + trim2);
                                            long longValue = new Double(parseDouble * 100.0d).longValue();
                                            long longValue2 = new Double(parseDouble * cashOutPresenterImpl.f3874b * 100.0d).longValue();
                                            ((CashOutActivity) cashOutPresenterImpl.f3876d).m68588c(1);
                                            HashMap<String, Object> hashMap = new HashMap<>();
                                            hashMap.put("payWay", 3);
                                            hashMap.put("bank", trim4);
                                            hashMap.put(LogConstants.ACCOUNT, trim5);
                                            hashMap.put("accountName", trim6);
                                            JCUIInterface.getInstance().jcBillAdd(cashOutPresenterImpl.f3873a.getId(), 1, trim3, cashOutPresenterImpl.f3873a.getName(), "" + longValue, Long.parseLong(cashOutPresenterImpl.f3875c), "CNY", "" + longValue2, hashMap, new RequestCallback() { // from class: co.tinode.tindroid.presenter.CashOutPresenterImpl.2
                                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                                public void onFailure(int i, String str2, ResponseBean responseBean) {
                                                    String str3;
                                                    if (111111 == i) {
                                                        str3 = "密码错误";
                                                    } else if (444444 == i) {
                                                        str3 = "余额不足";
                                                    } else if (222222 == i) {
                                                        str3 = "没有代理上线";
                                                    } else {
                                                        JCCoreApplication.showJcToast(str2);
                                                        ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68588c(0);
                                                    }
                                                    JCCoreApplication.showJcToast(str3);
                                                    ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68588c(0);
                                                }

                                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                                public void onSuccess(ResponseBean responseBean) {
                                                    ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68588c(0);
                                                    ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68593a();
                                                }
                                            });
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                    JCCoreApplication.showJcToast("姓名不能为空！");
                                    return;
                                }
                            }
                            str = "收款账号不能为空！";
                        }
                    } else if ("支付宝".equals(trim)) {
                        String trim7 = cashOutActivity.f3557I.getText().toString().trim();
                        String trim8 = cashOutActivity.f3558J.getText().toString().trim();
                        ArrayList<String> arrayList = cashOutActivity.f3566R;
                        String str2 = (arrayList == null || arrayList.size() <= 0) ? null : cashOutActivity.f3566R.get(0);
                        if (!JCCoreHttpInterface.isNull(trim7)) {
                            if (!JCCoreHttpInterface.isNull(trim8)) {
                                final CashOutPresenterImpl cashOutPresenterImpl2 = (CashOutPresenterImpl) cashOutActivity.f3550B;
                                if (cashOutPresenterImpl2 == null) {
                                    throw null;
                                } else if (trim2.length() >= 1) {
                                    double parseDouble2 = Double.parseDouble("" + trim2);
                                    final long longValue3 = new Double(parseDouble2 * 100.0d).longValue();
                                    final long longValue4 = new Double(parseDouble2 * cashOutPresenterImpl2.f3874b * 100.0d).longValue();
                                    ((CashOutActivity) cashOutPresenterImpl2.f3876d).m68588c(1);
                                    final HashMap<String, Object> hashMap2 = new HashMap<>();
                                    hashMap2.put("payWay", 2);
                                    if (!JCCoreHttpInterface.isNull(trim7)) {
                                        hashMap2.put("mobile", trim7);
                                    }
                                    if (!JCCoreHttpInterface.isNull(trim8)) {
                                        hashMap2.put("payNickname", trim8);
                                    }
                                    if (JCCoreHttpInterface.isNull(str2)) {
                                        JCUIInterface.getInstance().jcBillAdd(cashOutPresenterImpl2.f3873a.getId(), 1, trim3, cashOutPresenterImpl2.f3873a.getName(), "" + longValue3, Long.parseLong(cashOutPresenterImpl2.f3875c), "CNY", "" + longValue4, hashMap2, new RequestCallback() { // from class: co.tinode.tindroid.presenter.CashOutPresenterImpl.3
                                            @Override // co.tinode.tinodesdk.http.RequestCallback
                                            public void onFailure(int i, String str3, ResponseBean responseBean) {
                                                String str4;
                                                if (111111 == i) {
                                                    str4 = "密码错误";
                                                } else if (444444 == i) {
                                                    str4 = "余额不足";
                                                } else if (222222 == i) {
                                                    str4 = "没有代理上线";
                                                } else {
                                                    JCCoreApplication.showJcToast(str3);
                                                    ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68588c(0);
                                                }
                                                JCCoreApplication.showJcToast(str4);
                                                ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68588c(0);
                                            }

                                            @Override // co.tinode.tinodesdk.http.RequestCallback
                                            public void onSuccess(ResponseBean responseBean) {
                                                ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68588c(0);
                                                ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68593a();
                                            }
                                        });
                                        return;
                                    }
                                    JCCoreHttpInterface.getInstance().uploadFile(str2, new RequestCallback() { // from class: co.tinode.tindroid.presenter.CashOutPresenterImpl.4
                                        @Override // co.tinode.tinodesdk.http.RequestCallback
                                        public void onFailure(int i, String str3, ResponseBean responseBean) {
                                            JCCoreApplication.showJcToast("上传收款二维码失败！");
                                            ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68588c(0);
                                        }

                                        @Override // co.tinode.tinodesdk.http.RequestCallback
                                        public void onSuccess(ResponseBean responseBean) {
                                            hashMap2.put("qrCode", responseBean.getData());
                                            JCUIInterface.getInstance().jcBillAdd(CashOutPresenterImpl.this.f3873a.getId(), 1, trim3, CashOutPresenterImpl.this.f3873a.getName(), "" + longValue3, Long.parseLong(CashOutPresenterImpl.this.f3875c), "CNY", "" + longValue4, hashMap2, new RequestCallback() { // from class: co.tinode.tindroid.presenter.CashOutPresenterImpl.4.1
                                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                                public void onFailure(int i, String str3, ResponseBean responseBean2) {
                                                    String str4;
                                                    if (111111 == i) {
                                                        str4 = "密码错误";
                                                    } else if (444444 == i) {
                                                        str4 = "余额不足";
                                                    } else if (222222 == i) {
                                                        str4 = "没有代理上线";
                                                    } else {
                                                        JCCoreApplication.showJcToast(str3);
                                                        ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68588c(0);
                                                    }
                                                    JCCoreApplication.showJcToast(str4);
                                                    ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68588c(0);
                                                }

                                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                                public void onSuccess(ResponseBean responseBean2) {
                                                    ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68588c(0);
                                                    ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68593a();
                                                }
                                            });
                                        }
                                    });
                                    return;
                                } else {
                                    return;
                                }
                            }
                            JCCoreApplication.showJcToast("姓名不能为空！");
                            return;
                        }
                        str = "收款账号不能为空！";
                    } else if ("微信".equals(trim)) {
                        String trim9 = cashOutActivity.f3562N.getText().toString().trim();
                        String trim10 = cashOutActivity.f3563O.getText().toString().trim();
                        ArrayList<String> arrayList2 = cashOutActivity.f3566R;
                        String str3 = (arrayList2 == null || arrayList2.size() <= 0) ? null : cashOutActivity.f3566R.get(0);
                        if (!JCCoreHttpInterface.isNull(trim9)) {
                            if (!JCCoreHttpInterface.isNull(trim10)) {
                                final CashOutPresenterImpl cashOutPresenterImpl3 = (CashOutPresenterImpl) cashOutActivity.f3550B;
                                if (cashOutPresenterImpl3 == null) {
                                    throw null;
                                } else if (trim2.length() >= 1) {
                                    double parseDouble3 = Double.parseDouble("" + trim2);
                                    final long longValue5 = new Double(parseDouble3 * 100.0d).longValue();
                                    final long longValue6 = new Double(parseDouble3 * cashOutPresenterImpl3.f3874b * 100.0d).longValue();
                                    ((CashOutActivity) cashOutPresenterImpl3.f3876d).m68588c(1);
                                    final HashMap<String, Object> hashMap3 = new HashMap<>();
                                    hashMap3.put("payWay", 1);
                                    if (!JCCoreHttpInterface.isNull(trim9)) {
                                        hashMap3.put("mobile", trim9);
                                    }
                                    if (!JCCoreHttpInterface.isNull(trim10)) {
                                        hashMap3.put("payNickname", trim10);
                                    }
                                    if (JCCoreHttpInterface.isNull(str3)) {
                                        JCUIInterface.getInstance().jcBillAdd(cashOutPresenterImpl3.f3873a.getId(), 1, trim3, cashOutPresenterImpl3.f3873a.getName(), "" + longValue5, Long.parseLong(cashOutPresenterImpl3.f3875c), "CNY", "" + longValue6, hashMap3, new RequestCallback() { // from class: co.tinode.tindroid.presenter.CashOutPresenterImpl.5
                                            @Override // co.tinode.tinodesdk.http.RequestCallback
                                            public void onFailure(int i, String str4, ResponseBean responseBean) {
                                                String str5;
                                                if (111111 == i) {
                                                    str5 = "密码错误";
                                                } else if (444444 == i) {
                                                    str5 = "余额不足";
                                                } else if (222222 == i) {
                                                    str5 = "没有代理上线";
                                                } else {
                                                    JCCoreApplication.showJcToast(str4);
                                                    ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68588c(0);
                                                }
                                                JCCoreApplication.showJcToast(str5);
                                                ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68588c(0);
                                            }

                                            @Override // co.tinode.tinodesdk.http.RequestCallback
                                            public void onSuccess(ResponseBean responseBean) {
                                                ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68588c(0);
                                                ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68593a();
                                            }
                                        });
                                        return;
                                    }
                                    JCCoreHttpInterface.getInstance().uploadFile(str3, new RequestCallback() { // from class: co.tinode.tindroid.presenter.CashOutPresenterImpl.6
                                        @Override // co.tinode.tinodesdk.http.RequestCallback
                                        public void onFailure(int i, String str4, ResponseBean responseBean) {
                                            JCCoreApplication.showJcToast("上传收款二维码失败！");
                                            ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68588c(0);
                                        }

                                        @Override // co.tinode.tinodesdk.http.RequestCallback
                                        public void onSuccess(ResponseBean responseBean) {
                                            hashMap3.put("qrCode", responseBean.getData());
                                            JCUIInterface.getInstance().jcBillAdd(CashOutPresenterImpl.this.f3873a.getId(), 1, trim3, CashOutPresenterImpl.this.f3873a.getName(), "" + longValue5, Long.parseLong(CashOutPresenterImpl.this.f3875c), "CNY", "" + longValue6, hashMap3, new RequestCallback() { // from class: co.tinode.tindroid.presenter.CashOutPresenterImpl.6.1
                                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                                public void onFailure(int i, String str4, ResponseBean responseBean2) {
                                                    String str5;
                                                    if (111111 == i) {
                                                        str5 = "密码错误";
                                                    } else if (444444 == i) {
                                                        str5 = "余额不足";
                                                    } else if (222222 == i) {
                                                        str5 = "没有代理上线";
                                                    } else {
                                                        JCCoreApplication.showJcToast(str4);
                                                        ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68588c(0);
                                                    }
                                                    JCCoreApplication.showJcToast(str5);
                                                    ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68588c(0);
                                                }

                                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                                public void onSuccess(ResponseBean responseBean2) {
                                                    ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68588c(0);
                                                    ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68593a();
                                                }
                                            });
                                        }
                                    });
                                    return;
                                } else {
                                    return;
                                }
                            }
                            JCCoreApplication.showJcToast("姓名不能为空！");
                            return;
                        }
                        str = "收款账号不能为空！";
                    } else {
                        JCCoreApplication.showJcToast("清选择收款方式！");
                        return;
                    }
                }
                JCCoreApplication.showJcToast(str);
            }
        });
        ((CashOutPresenterImpl) this.f3550B).m68515a();
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        hideSoftInput();
        super.onDestroy();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity, android.support.p019v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @AbstractC0208af String[] strArr, @AbstractC0208af int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 103) {
            if (iArr.length > 0 && iArr[0] == 0) {
                BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
                this.f3570b = bGAPhotoHelper;
                try {
                    startActivityForResult(bGAPhotoHelper.getTakePhotoIntent(), i);
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
                    return;
                }
            }
        } else if (i != 101) {
            return;
        } else {
            if (iArr.length > 0 && iArr[0] == 0) {
                startActivityForResult(new BGAPhotoPickerActivity.IntentBuilder(this).maxChooseCount(this.f3569a).selectedPhotos(this.f3566R).pauseOnScroll(false).build(), i);
                return;
            }
        }
        JCCoreApplication.showJcToast("权限被拒绝");
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        hideSoftInput();
        super.onResume();
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
