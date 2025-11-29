package com.slzhibo.library.ui.activity.shelf;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p001v4.content.ContextCompat;
import android.text.Html;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.widget.ActionSheetView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.ucrop.UCrop;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.ui.interfaces.impl.UploadImageActionListener;
import p067e.slzhibo.library.ui.presenter.HJProductAddPresenter;
import p067e.slzhibo.library.ui.view.iview.IHJProductAddView;
import p067e.slzhibo.library.ui.view.widget.rxbinding2.widget.RxTextView;
import p067e.slzhibo.library.ui.view.widget.luban.Luban;
import p067e.slzhibo.library.ui.view.widget.luban.OnCompressListener;
import p067e.slzhibo.library.ui.view.widget.matisse.Matisse;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.entity.CaptureStrategy;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.utils.MediaStoreCompat;
import p067e.slzhibo.library.utils.live.ProductEntityManage;
import io1.reactivex.Observable;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.functions.Consumer;
import io1.reactivex.functions.Function;
import io1.reactivex.functions.Function4;
import io1.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductAddActivity */
/* loaded from: classes2.dex */
public class HJProductAddActivity extends BaseActivity<HJProductAddPresenter> implements IHJProductAddView {

    /* renamed from: A */
    public CheckBox f5510A;

    /* renamed from: B */
    public CheckBox f5511B;

    /* renamed from: C */
    public ImageView f5512C;

    /* renamed from: E */
    public MediaStoreCompat f5514E;

    /* renamed from: F */
    public String f5515F;

    /* renamed from: H */
    public File f5517H;

    /* renamed from: I */
    public List<String> f5518I;

    /* renamed from: J */
    public List<String> f5519J;

    /* renamed from: n */
    public EditText f5520n;

    /* renamed from: o */
    public EditText f5521o;

    /* renamed from: p */
    public EditText f5522p;

    /* renamed from: q */
    public EditText f5523q;

    /* renamed from: r */
    public TextView f5524r;

    /* renamed from: s */
    public TextView f5525s;

    /* renamed from: t */
    public TextView f5526t;

    /* renamed from: u */
    public TextView f5527u;

    /* renamed from: v */
    public TextView f5528v;

    /* renamed from: w */
    public TextView f5529w;

    /* renamed from: x */
    public TextView f5530x;

    /* renamed from: y */
    public TextView f5531y;

    /* renamed from: z */
    public CheckBox f5532z;

    /* renamed from: D */
    public HJProductEntity f5513D = null;

    /* renamed from: G */
    public String f5516G = "";

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductAddActivity$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2182a implements View.OnClickListener {
        public View$OnClickListenerC2182a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductAddActivity hJProductAddActivity = HJProductAddActivity.this;
            hJProductAddActivity.m17250a(new UploadImageActionListener(hJProductAddActivity, hJProductAddActivity.f5514E));
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductAddActivity$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2183b implements View.OnClickListener {
        public View$OnClickListenerC2183b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TextUtils.isEmpty(HJProductAddActivity.this.f5515F)) {
                HJProductAddActivity.this.m18393j(R$string.fq_hj_upload_img_tips);
            } else if (!HJProductAddActivity.this.f5511B.isChecked()) {
                HJProductAddActivity.this.m18393j(R$string.fq_hj_product_manage_protocol_tips);
            } else {
                HJProductEntity h0 = HJProductAddActivity.this.m17240h0();
                if (NumberUtils.string2long(h0.promotionPrice) > NumberUtils.string2long(h0.price)) {
                    HJProductAddActivity.this.m18393j(R$string.fq_hj_promotion_more_than_price_tips);
                } else if (HJProductAddActivity.this.f5513D != null) {
                    ((HJProductAddPresenter) HJProductAddActivity.this.f4602d).m3608a(HJProductAddActivity.this.m17235j0(), HJProductAddActivity.this.f5518I, HJProductAddActivity.this.f5519J);
                } else if (HJProductAddActivity.this.f5518I == null || HJProductAddActivity.this.f5518I.isEmpty()) {
                    HJProductAddActivity.this.m18393j(R$string.fq_hj_add_product_content_empty_tips);
                } else {
                    ((HJProductAddPresenter) HJProductAddActivity.this.f4602d).m3609a(h0, HJProductAddActivity.this.f5518I);
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductAddActivity$c */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2184c implements View.OnClickListener {
        public View$OnClickListenerC2184c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(HJProductAddActivity.this.f4601c, WebViewActivity.class);
            intent.putExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, true);
            intent.putExtra("url", ConstantUtils.APP_PARAM_PRODUCT_MANAGE_DESC);
            intent.putExtra("title", HJProductAddActivity.this.getString(R$string.fq_hj_product_manage_protocol_title));
            HJProductAddActivity.this.f4601c.startActivity(intent);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductAddActivity$d */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2185d implements View.OnClickListener {
        public View$OnClickListenerC2185d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = HJProductAddActivity.this.f5513D != null;
            String trim = HJProductAddActivity.this.f5520n.getText().toString().trim();
            Intent intent = new Intent(HJProductAddActivity.this, ProductContentActivity.class);
            String str = "";
            if (TextUtils.isEmpty(trim)) {
                trim = str;
            }
            intent.putExtra("name", trim);
            if (HJProductAddActivity.this.f5513D != null) {
                str = HJProductAddActivity.this.f5513D.f4637id;
            }
            intent.putExtra("product_id", str);
            intent.putExtra("modify_mode", z);
            HJProductAddActivity.this.startActivityForResult(intent, 16);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductAddActivity$e */
    /* loaded from: classes2.dex */
    public class C2186e implements OnCompressListener {
        public C2186e() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p391t.OnCompressListener
        /* renamed from: a */
        public void mo2097a(File file) {
            GlideUtils.loadRoundCornersImage(HJProductAddActivity.this.f4601c, HJProductAddActivity.this.f5512C, file, 6);
            ((HJProductAddPresenter) HJProductAddActivity.this.f4602d).m3604b(file.getAbsolutePath());
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p391t.OnCompressListener
        public void onError(Throwable th) {
            HJProductAddActivity.this.m18393j(R$string.fq_pic_compress_fail);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p391t.OnCompressListener
        public void onStart() {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductAddActivity$f */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2187f implements View.OnClickListener {
        public View$OnClickListenerC2187f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ProductEntityManage.m1257g().m1261d().clear();
            HJProductAddActivity.super.onBackPressed();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductAddActivity$g */
    /* loaded from: classes2.dex */
    public class C2188g implements CompoundButton.OnCheckedChangeListener {
        public C2188g() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            HJProductAddActivity.this.m17243f(z);
            if (z) {
                HJProductAddActivity.this.f5529w.setEnabled(HJProductAddActivity.this.m17229l0() && !TextUtils.isEmpty(HJProductAddActivity.this.f5523q.getText().toString().trim()));
                return;
            }
            HJProductAddActivity.this.f5529w.setEnabled(HJProductAddActivity.this.m17229l0());
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductAddActivity$h */
    /* loaded from: classes2.dex */
    public class C2189h implements CompoundButton.OnCheckedChangeListener {
        public C2189h(HJProductAddActivity hJProductAddActivity) {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            SysConfigInfoManager.getInstance().setCheckedProductProtocol(z);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductAddActivity$i */
    /* loaded from: classes2.dex */
    public class C2190i extends SimpleRxObserver<Integer> {
        public C2190i() {
        }

        /* renamed from: a */
        public void accept(Integer num) {
            int intValue = num.intValue();
            if (num.intValue() <= 0) {
                intValue = 0;
            }
            TextView textView = HJProductAddActivity.this.f5524r;
            textView.setText(intValue + "/20");
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductAddActivity$j */
    /* loaded from: classes2.dex */
    public class C2191j implements Function<CharSequence, Integer> {
        public C2191j(HJProductAddActivity hJProductAddActivity) {
        }

        /* renamed from: a */
        public Integer apply(CharSequence charSequence) throws Exception {
            return Integer.valueOf(charSequence.toString().trim().length());
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductAddActivity$k */
    /* loaded from: classes2.dex */
    public class C2192k extends SimpleRxObserver<Integer> {
        public C2192k() {
        }

        /* renamed from: a */
        public void accept(Integer num) {
            int intValue = num.intValue();
            if (num.intValue() <= 0) {
                intValue = 0;
            }
            TextView textView = HJProductAddActivity.this.f5525s;
            textView.setText(intValue + "/50");
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductAddActivity$l */
    /* loaded from: classes2.dex */
    public class C2193l implements Function<CharSequence, Integer> {
        public C2193l(HJProductAddActivity hJProductAddActivity) {
        }

        /* renamed from: a */
        public Integer apply(CharSequence charSequence) throws Exception {
            return Integer.valueOf(charSequence.toString().trim().length());
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductAddActivity$m */
    /* loaded from: classes2.dex */
    public class C2194m implements TextView.OnEditorActionListener {
        public C2194m(HJProductAddActivity hJProductAddActivity) {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            return keyEvent.getKeyCode() == 66;
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductAddActivity$n */
    /* loaded from: classes2.dex */
    public class C2195n implements Consumer<Boolean> {
        public C2195n() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) throws Exception {
            HJProductAddActivity.this.f5529w.setEnabled(bool.booleanValue());
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductAddActivity$o */
    /* loaded from: classes2.dex */
    public class C2196o implements Function4<CharSequence, CharSequence, CharSequence, CharSequence, Boolean> {
        public C2196o() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Boolean mo716a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4) throws Exception {
            boolean z = false;
            boolean z2 = !TextUtils.isEmpty(charSequence.toString().trim()) && !TextUtils.isEmpty(charSequence2.toString().trim()) && !TextUtils.isEmpty(charSequence3);
            boolean z3 = HJProductAddActivity.this.f5532z.isChecked() ? !TextUtils.isEmpty(charSequence4) : true;
            if (z2 && z3) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_hj_activity_product_add;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f5532z.setOnCheckedChangeListener(new C2188g());
        this.f5511B.setOnCheckedChangeListener(new C2189h(this));
        RxTextView.m2837a(this.f5520n).m484c(new C2191j(this)).m489b(AndroidSchedulers.m453a()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2190i());
        RxTextView.m2837a(this.f5521o).m484c(new C2193l(this)).m489b(AndroidSchedulers.m453a()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2192k());
        this.f5521o.setOnEditorActionListener(new C2194m(this));
        Observable.m510a(RxTextView.m2837a(this.f5520n), RxTextView.m2837a(this.f5521o), RxTextView.m2837a(this.f5522p), RxTextView.m2837a(this.f5523q), new C2196o()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).m494b(new C2195n());
        this.f5512C.setOnClickListener(new View$OnClickListenerC2182a());
        this.f5529w.setOnClickListener(new View$OnClickListenerC2183b());
        this.f5530x.setOnClickListener(new View$OnClickListenerC2184c());
        this.f5528v.setOnClickListener(new View$OnClickListenerC2185d());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductAddView
    /* renamed from: H */
    public void mo3065H() {
        ProductEntityManage.m1257g().m1261d().clear();
        m18393j(R$string.fq_submit_suc);
        setResult(-1);
        finish();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductAddView
    /* renamed from: T */
    public void mo3064T() {
    }

    /* renamed from: h0 */
    public final HJProductEntity m17240h0() {
        HJProductEntity hJProductEntity = new HJProductEntity();
        hJProductEntity.name = this.f5520n.getText().toString().trim();
        hJProductEntity.description = this.f5521o.getText().toString().trim();
        hJProductEntity.price = m17236j(this.f5522p.getText().toString().trim());
        String str = "1";
        hJProductEntity.isPromotion = this.f5532z.isChecked() ? str : "0";
        hJProductEntity.promotionPrice = m17236j(this.f5523q.getText().toString().trim());
        if (!this.f5510A.isChecked()) {
            str = "0";
        }
        hJProductEntity.isPutAway = str;
        hJProductEntity.image = this.f5515F;
        return hJProductEntity;
    }

    /* renamed from: i0 */
    public final String m17238i0() {
        return this.f4601c.getPackageName() + ".provider";
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_hj_live_product_manage);
        this.f5513D = (HJProductEntity) getIntent().getParcelableExtra(ConstantUtils.RESULT_ITEM);
        this.f5520n = (EditText) findViewById(R$id.et_product_name);
        this.f5521o = (EditText) findViewById(R$id.et_product_desc);
        this.f5522p = (EditText) findViewById(R$id.et_product_price);
        this.f5523q = (EditText) findViewById(R$id.et_promotion_price);
        this.f5524r = (TextView) findViewById(R$id.tv_name_num);
        this.f5525s = (TextView) findViewById(R$id.tv_desc_num);
        this.f5526t = (TextView) findViewById(R$id.tv_promotion_price_title);
        this.f5527u = (TextView) findViewById(R$id.tv_content_manage_title);
        this.f5528v = (TextView) findViewById(R$id.tv_content_manage);
        this.f5529w = (TextView) findViewById(R$id.tv_submit_modify);
        this.f5532z = (CheckBox) findViewById(R$id.cb_promotion);
        this.f5510A = (CheckBox) findViewById(R$id.cb_up_shelf);
        this.f5511B = (CheckBox) findViewById(R$id.cb_protocol);
        this.f5512C = (ImageView) findViewById(R$id.iv_product_cover);
        this.f5530x = (TextView) findViewById(R$id.tv_protocol);
        this.f5531y = (TextView) findViewById(R$id.tv_promotion_price_tips);
        this.f5518I = new ArrayList();
        this.f5519J = new ArrayList();
        this.f5530x.setText(Html.fromHtml(getString(R$string.fq_hj_product_manage_protocol)));
        this.f5511B.setChecked(SysConfigInfoManager.getInstance().isCheckedProductProtocol());
        m17231k0();
        HJProductEntity hJProductEntity = this.f5513D;
        if (hJProductEntity != null) {
            this.f5515F = hJProductEntity.image;
            boolean isPromotionFlag = hJProductEntity.isPromotionFlag();
            this.f5520n.setText(this.f5513D.name);
            this.f5521o.setText(this.f5513D.description);
            this.f5522p.setText(AppUtils.formatDisplayPrice(this.f5513D.price, false));
            this.f5532z.setChecked(isPromotionFlag);
            this.f5510A.setChecked(this.f5513D.isPutAwayFlag());
            GlideUtils.loadRoundCornersImage(this.f4601c, this.f5512C, this.f5513D.image, 6, R$drawable.fq_ic_hj_cover_default);
            ((HJProductAddPresenter) this.f4602d).m3606a(this.f5513D.f4637id);
            m17243f(isPromotionFlag);
            if (isPromotionFlag) {
                this.f5523q.setText(AppUtils.formatDisplayPrice(this.f5513D.promotionPrice, false));
            } else {
                this.f5523q.setText("");
            }
        } else {
            m17243f(false);
            m17234k(0);
        }
    }

    /* renamed from: j0 */
    public final HJProductEntity m17235j0() {
        HJProductEntity h0 = m17240h0();
        h0.f4637id = this.f5513D.f4637id;
        return h0;
    }

    /* renamed from: k0 */
    public final void m17231k0() {
        this.f5514E = new MediaStoreCompat(this.f4600b);
        this.f5514E.m1992a(new CaptureStrategy(true, m17238i0()));
        this.f5516G = AppUtils.getUploadPicPath();
        this.f5517H = new File(this.f5516G, "tempProductImg.jpg");
    }

    /* renamed from: l0 */
    public final boolean m17229l0() {
        return !TextUtils.isEmpty(this.f5520n.getText().toString().trim()) && !TextUtils.isEmpty(this.f5521o.getText().toString().trim()) && !TextUtils.isEmpty(this.f5522p.getText().toString().trim());
    }

    /* renamed from: m0 */
    public final boolean m17227m0() {
        String trim = this.f5520n.getText().toString().trim();
        String trim2 = this.f5521o.getText().toString().trim();
        String trim3 = this.f5522p.getText().toString().trim();
        String trim4 = this.f5523q.getText().toString().trim();
        List<String> list = this.f5518I;
        boolean z = list != null && !list.isEmpty();
        if (this.f5513D == null) {
            return !TextUtils.isEmpty(trim) || !TextUtils.isEmpty(trim2) || !TextUtils.isEmpty(trim3) || !TextUtils.isEmpty(trim4) || this.f5532z.isChecked() || this.f5510A.isChecked() || !TextUtils.isEmpty(this.f5515F) || z;
        }
        String str = "1";
        String str2 = this.f5532z.isChecked() ? str : "0";
        if (!this.f5510A.isChecked()) {
            str = "0";
        }
        String formatDisplayPrice = AppUtils.formatDisplayPrice(this.f5513D.price, false);
        AppUtils.formatDisplayPrice(this.f5513D.promotionPrice, false);
        return !TextUtils.equals(trim, this.f5513D.name) || !TextUtils.equals(trim2, this.f5513D.description) || !TextUtils.equals(trim3, formatDisplayPrice) || !TextUtils.equals(str2, this.f5513D.isPromotion) || !TextUtils.equals(str, this.f5513D.isPutAway) || !TextUtils.equals(this.f5515F, this.f5513D.image) || z;
    }

    /* renamed from: n0 */
    public void m17225n0() {
        Uri c = this.f5514E.m1990c();
        if (c == null) {
            m18393j(R$string.fq_pic_take_fail);
        } else {
            m17254a(c);
        }
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 16) {
                this.f5518I = ProductEntityManage.m1257g().m1259e();
                this.f5519J = ProductEntityManage.m1257g().m1265b();
                int size = this.f5518I.size();
                if (size > 0) {
                    this.f5528v.setText(getString(R$string.fq_hj_current_add_count, new Object[]{String.valueOf(size)}));
                }
                if (size == 0) {
                    this.f5528v.setHint(R$string.fq_hj_add_manage_content);
                    this.f5528v.setText("");
                }
            } else if (i == 69) {
                m17249a(this.f5517H);
            } else if (i == 908) {
                m17225n0();
            } else if (i == 909) {
                m17255a(intent);
            }
        }
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (m17227m0()) {
            SureCancelDialog.m14650a(null, this.f4601c.getString(R$string.fq_hj_product_change_back_tips), this.f4601c.getString(R$string.fq_btn_cancel), this.f4601c.getString(R$string.fq_btn_confirm), R$color.fq_text_black, true, null, new View$OnClickListenerC2187f()).show(getSupportFragmentManager());
            return;
        }
        ProductEntityManage.m1257g().m1261d().clear();
        super.onBackPressed();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductAddView
    /* renamed from: d */
    public void mo3062d(int i) {
        m17234k(i);
    }

    /* renamed from: f */
    public final void m17243f(boolean z) {
        this.f5526t.setTextColor(ContextCompat.getColor(this.f4601c, z ? R$color.fq_text_black : R$color.fq_text_gray));
        this.f5523q.setEnabled(z);
        int i = 8;
        this.f5531y.setVisibility(z ? 8 : 0);
        EditText editText = this.f5523q;
        if (z) {
            i = 0;
        }
        editText.setVisibility(i);
    }

    /* renamed from: j */
    public final String m17236j(String str) {
        double d;
        double string2Double = NumberUtils.string2Double(str);
        if (SysConfigInfoManager.getInstance().isEnableExchangeProportion()) {
            d = NumberUtils.mul(string2Double, 100.0d);
        } else {
            d = new BigDecimal(Double.toString(NumberUtils.mul(string2Double, 100.0d))).divide(new BigDecimal(10)).doubleValue();
        }
        return String.valueOf(new Double(d).longValue());
    }

    /* renamed from: k */
    public final void m17234k(int i) {
        this.f5527u.setText(Html.fromHtml(getString(R$string.fq_hj_add_product_content_manage, new Object[]{String.valueOf(i)})));
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductAddView
    /* renamed from: o */
    public void mo3061o() {
        m18393j(R$string.fq_pic_upload_fail);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public HJProductAddPresenter mo17085z() {
        return new HJProductAddPresenter(this.f4601c, this);
    }

    /* renamed from: k */
    public final boolean m17232k(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        String[] split = str.split("\\.");
        String lowerCase = split[split.length - 1].toLowerCase();
        return lowerCase.equals("jpg") || lowerCase.equals("jpeg") || lowerCase.equals("png");
    }

    /* renamed from: a */
    public final void m17250a(ActionSheetView.ActionSheetOperateListener actionSheetOperateListener) {
        String[] stringArray = this.f4601c.getResources().getStringArray(R$array.take_photo_text);
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            arrayList.add(new MenuEntity(str));
        }
        ActionSheetView.showOperateCancelDialog(this.f4601c, arrayList, actionSheetOperateListener);
    }

    /* renamed from: a */
    public void m17255a(Intent intent) {
        if (intent != null) {
            if (!m17232k(Matisse.m2046a(intent).get(0))) {
                m18393j(R$string.fq_pic_format_error);
                return;
            }
            Uri uri = Matisse.m2042b(intent).get(0);
            if (uri == null) {
                m18393j(R$string.fq_pic_format_error);
            } else {
                m17254a(uri);
            }
        }
    }

    /* renamed from: a */
    public final void m17254a(@NonNull Uri uri) {
        UCrop.m13072of(uri, Uri.fromFile(this.f5517H)).withAspectRatio(1.0f, 1.0f).withMaxResultSize(1080, 1080).start(this.f4600b);
    }

    /* renamed from: a */
    public final void m17249a(File file) {
        if (file == null || !file.exists()) {
            m18393j(R$string.fq_pic_compress_fail);
            return;
        }
        try {
            Luban.C5898b c = Luban.m2111c(this);
            c.m2105a(file);
            c.m2108a(50);
            c.m2104a(this.f5516G);
            c.m2106a(new C2186e());
            c.m2103b();
        } catch (Exception e) {
            e.printStackTrace();
            m18393j(R$string.fq_pic_compress_fail);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductAddView
    /* renamed from: a */
    public void mo3063a(UploadFileEntity uploadFileEntity) {
        if (uploadFileEntity == null) {
            m18393j(R$string.fq_pic_upload_fail);
        } else {
            this.f5515F = uploadFileEntity.getFilename();
        }
    }
}
