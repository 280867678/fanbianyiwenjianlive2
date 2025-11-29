package com.slzhibo.library.ui.activity.home;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p001v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.CountryCodeEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.ui.view.dialog.CommonRuleTipsDialog;
import com.slzhibo.library.ui.view.dialog.LoadingDialog;
import com.slzhibo.library.ui.view.widget.ActionSheetView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.ucrop.UCrop;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p067e.slzhibo.library.ui.activity.home.C4853c;
import p067e.slzhibo.library.ui.activity.home.C4855d;
import p067e.slzhibo.library.ui.activity.home.RunnableC4867j;
import p067e.slzhibo.library.ui.interfaces.impl.UploadImageActionListener;
import p067e.slzhibo.library.ui.presenter.AnchorAuthPresenter;
import p067e.slzhibo.library.ui.view.dialog.C5694t3;
import p067e.slzhibo.library.ui.view.iview.IAnchorAuthView;
import p067e.slzhibo.library.ui.view.widget.rxbinding2.view.RxView;
import p067e.slzhibo.library.ui.view.widget.rxbinding2.widget.RxTextView;
import p067e.slzhibo.library.ui.view.widget.luban.Luban;
import p067e.slzhibo.library.ui.view.widget.luban.OnCompressListener;
import p067e.slzhibo.library.ui.view.widget.matisse.Matisse;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.entity.CaptureStrategy;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.utils.MediaStoreCompat;
import p067e.slzhibo.library.utils.C5970b0;
import p067e.slzhibo.library.utils.C6014k;
import p067e.slzhibo.library.utils.LogEventUtils;
import p067e.slzhibo.library.utils.emoji.C5988f;
import io1.reactivex.Observable;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.functions.Consumer;
import io1.reactivex.functions.Function;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.activity.home.AnchorAuthActivity */
/* loaded from: classes2.dex */
public class AnchorAuthActivity extends BaseActivity<AnchorAuthPresenter> implements IAnchorAuthView, View.OnClickListener {

    /* renamed from: A */
    public File f4654A;

    /* renamed from: B */
    public File f4655B;

    /* renamed from: F */
    public LoadingDialog f4659F;

    /* renamed from: H */
    public List<CountryCodeEntity> f4661H;

    /* renamed from: I */
    public MediaStoreCompat f4662I;

    /* renamed from: n */
    public EditText f4663n;

    /* renamed from: o */
    public EditText f4664o;

    /* renamed from: p */
    public EditText f4665p;

    /* renamed from: q */
    public EditText f4666q;

    /* renamed from: r */
    public TextView f4667r;

    /* renamed from: s */
    public TextView f4668s;

    /* renamed from: t */
    public TextView f4669t;

    /* renamed from: u */
    public FrameLayout f4670u;

    /* renamed from: v */
    public FrameLayout f4671v;

    /* renamed from: w */
    public ImageView f4672w;

    /* renamed from: x */
    public ImageView f4673x;

    /* renamed from: y */
    public File f4674y;

    /* renamed from: z */
    public File f4675z;

    /* renamed from: C */
    public boolean f4656C = true;

    /* renamed from: D */
    public String f4657D = "";

    /* renamed from: E */
    public String f4658E = "";

    /* renamed from: G */
    public String f4660G = "86";

    /* renamed from: com.slzhibo.library.ui.activity.home.AnchorAuthActivity$a */
    /* loaded from: classes2.dex */
    public class C1978a extends SimpleRxObserver<Object> {
        public C1978a() {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            AnchorAuthActivity.this.m18363h0();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.AnchorAuthActivity$b */
    /* loaded from: classes2.dex */
    public class C1979b extends SimpleRxObserver<Boolean> {
        public C1979b() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            if (AnchorAuthActivity.this.f4654A != null && AnchorAuthActivity.this.f4654A.exists() && AnchorAuthActivity.this.f4655B != null && AnchorAuthActivity.this.f4655B.exists()) {
                AnchorAuthActivity.this.f4668s.setEnabled(bool.booleanValue());
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.AnchorAuthActivity$c */
    /* loaded from: classes2.dex */
    public class C1980c implements Observer<Boolean> {
        public C1980c() {
        }

        /* renamed from: a */
        public void onNext(Boolean bool) {
            AnchorAuthActivity.this.f4667r.setEnabled(bool.booleanValue());
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.AnchorAuthActivity$d */
    /* loaded from: classes2.dex */
    public class C1981d implements Observer<Long> {
        public C1981d() {
        }

        /* renamed from: a */
        public void onNext(Long l) {
            AnchorAuthActivity.this.f4667r.setText(AnchorAuthActivity.this.getString(R$string.fq_second, new Object[]{String.valueOf(l)}));
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            AnchorAuthActivity.this.f4667r.setText(R$string.fq_get_code);
            AnchorAuthActivity.this.f4667r.setEnabled(true);
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.AnchorAuthActivity$e */
    /* loaded from: classes2.dex */
    public class C1982e implements OnCompressListener {

        /* renamed from: a */
        public final /* synthetic */ Boolean f4680a;

        public C1982e(Boolean bool) {
            this.f4680a = bool;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p391t.OnCompressListener
        /* renamed from: a */
        public void mo2097a(File file) {
            if (this.f4680a.booleanValue()) {
                AnchorAuthActivity.this.f4654A = file;
                AnchorAuthActivity.this.f4670u.setVisibility(4);
                AnchorAuthActivity.this.f4672w.setVisibility(0);
                GlideUtils.loadRoundCornersImage(AnchorAuthActivity.this.f4601c, AnchorAuthActivity.this.f4672w, AnchorAuthActivity.this.f4654A, 6);
                AnchorAuthActivity.this.m18353m0();
                return;
            }
            AnchorAuthActivity.this.f4655B = file;
            AnchorAuthActivity.this.f4671v.setVisibility(4);
            AnchorAuthActivity.this.f4673x.setVisibility(0);
            GlideUtils.loadRoundCornersImage(AnchorAuthActivity.this.f4601c, AnchorAuthActivity.this.f4673x, AnchorAuthActivity.this.f4655B, 6);
            AnchorAuthActivity.this.m18353m0();
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p391t.OnCompressListener
        public void onError(Throwable th) {
            AnchorAuthActivity.this.m18393j(R$string.fq_pic_compress_fail);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p391t.OnCompressListener
        public void onStart() {
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_anchor_identy;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: C */
    public void mo17295C() {
        super.mo17295C();
        this.f4603e.keyboardEnable(true).init();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4672w.setOnClickListener(this);
        this.f4673x.setOnClickListener(this);
        this.f4667r.setOnClickListener(this);
        this.f4670u.setOnClickListener(this);
        this.f4671v.setOnClickListener(this);
        RxView.m2838a(this.f4668s).m486c(3L, TimeUnit.SECONDS).mo118a((Observer<? super Object>) new C1978a());
        Observable.m510a(RxTextView.m2837a(this.f4663n), RxTextView.m2837a(this.f4664o), RxTextView.m2837a(this.f4665p), RxTextView.m2837a(this.f4666q), C4853c.f17666a).m489b(AndroidSchedulers.m453a()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C1979b());
        RxTextView.m2837a(this.f4665p).m484c(C4855d.f17668b).m508a(bindToLifecycle()).mo118a((Observer) new C1980c());
        this.f4669t.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnchorAuthActivity.this.m18383a(view);
            }
        });
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAnchorAuthView
    /* renamed from: P */
    public void mo3171P() {
        LogEventUtils.m1176a(C5970b0.m1619b(this.f4665p.getText().toString().trim()), 0);
    }

    public final void dismissDialog() {
        LoadingDialog loadingDialog = this.f4659F;
        if (loadingDialog != null && loadingDialog.isShowing()) {
            this.f4659F.dismiss();
        }
    }

    /* renamed from: h0 */
    public final void m18363h0() {
        File file;
        File file2 = this.f4654A;
        if (file2 != null && file2.exists() && (file = this.f4655B) != null && file.exists()) {
            LoadingDialog loadingDialog = this.f4659F;
            if (loadingDialog != null) {
                loadingDialog.show();
            }
            ((AnchorAuthPresenter) this.f4602d).m3914a(this.f4654A.getAbsolutePath(), true);
        }
    }

    /* renamed from: i0 */
    public final String m18361i0() {
        return this.f4601c.getPackageName() + ".provider";
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_anchor_identy);
        this.f4673x = (ImageView) findViewById(R$id.iv_up_idcrad_back);
        this.f4672w = (ImageView) findViewById(R$id.iv_up_idcrad_front);
        this.f4663n = (EditText) findViewById(R$id.edit_name);
        this.f4664o = (EditText) findViewById(R$id.edit_idcard);
        this.f4665p = (EditText) findViewById(R$id.edit_phone);
        this.f4666q = (EditText) findViewById(R$id.edit_code);
        this.f4667r = (TextView) findViewById(R$id.tv_send_code);
        this.f4668s = (TextView) findViewById(R$id.tv_commit_info);
        this.f4669t = (TextView) findViewById(R$id.tv_country_code);
        this.f4670u = (FrameLayout) findViewById(R$id.fl_id_card_front);
        this.f4671v = (FrameLayout) findViewById(R$id.fl_id_card_back);
        m18358j0();
        if (this.f4659F == null) {
            this.f4659F = new LoadingDialog(this.f4601c, getString(R$string.hint_text_dialog_loading_data));
        }
        CommonRuleTipsDialog.m15852a(ConstantUtils.APP_PARAM_AUTH_PROMPT, getString(R$string.fq_contact_warm_tips), true, 0.32d).show(getSupportFragmentManager());
    }

    /* renamed from: j0 */
    public final void m18358j0() {
        this.f4662I = new MediaStoreCompat(this.f4600b);
        this.f4662I.m1992a(new CaptureStrategy(true, m18361i0()));
        this.f4658E = AppUtils.getUploadPicPath();
        this.f4674y = new File(this.f4658E, "tempFrontImg.jpg");
        this.f4675z = new File(this.f4658E, "tempBackImg.jpg");
    }

    /* renamed from: k0 */
    public void m18356k0() {
        Uri c = this.f4662I.m1990c();
        if (c == null) {
            m18393j(R$string.fq_pic_take_fail);
        } else {
            m18384a(c);
        }
    }

    /* renamed from: l0 */
    public final void m18354l0() {
        Observable.m530a(0L, 1L, TimeUnit.SECONDS).m481d(61L).m484c(new Function() { // from class: e.t.a.h.a.a.a
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return AnchorAuthActivity.this.m18374a((Long) obj);
            }
        }).m507a(AndroidSchedulers.m453a()).m525a(new Consumer() { // from class: e.t.a.h.a.a.e
            @Override // p481f.p482a.p483a0.Consumer
            public final void accept(Object obj) {
                AnchorAuthActivity.this.m18378a((Disposable) obj);
            }
        }).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C1981d());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAnchorAuthView
    /* renamed from: m */
    public void mo3168m(List<CountryCodeEntity> list) {
        if (list != null) {
            this.f4661H = list;
            m18370c(list);
        }
    }

    /* renamed from: m0 */
    public final void m18353m0() {
        File file;
        File file2;
        String trim = this.f4663n.getText().toString().trim();
        String trim2 = this.f4664o.getText().toString().trim();
        String b = C5970b0.m1619b(this.f4665p.getText().toString().trim());
        String trim3 = this.f4666q.getText().toString().trim();
        String b2 = C5988f.m1503b(trim);
        String b3 = C5988f.m1503b(trim2);
        if (TextUtils.isEmpty(b2) || TextUtils.isEmpty(b3) || TextUtils.isEmpty(b) || TextUtils.isEmpty(trim3) || (file = this.f4654A) == null || !file.exists() || (file2 = this.f4655B) == null || !file2.exists()) {
            this.f4668s.setEnabled(false);
        } else {
            this.f4668s.setEnabled(true);
        }
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 != -1) {
            return;
        }
        if (i != 69) {
            if (i != 908) {
                if (i == 909 && i2 == -1) {
                    m18385a(intent);
                }
            } else if (i2 == -1) {
                m18356k0();
            }
        } else if (i2 == -1) {
            m18377a(this.f4656C ? this.f4674y : this.f4675z, Boolean.valueOf(this.f4656C));
        } else if (i2 == 96) {
            m18393j(R$string.fq_pic_cut_fail);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.iv_up_idcrad_front || id == R$id.fl_id_card_front) {
            this.f4656C = true;
            m18379a(new UploadImageActionListener(this, this.f4662I));
        } else if (id == R$id.iv_up_idcrad_back || id == R$id.fl_id_card_back) {
            this.f4656C = false;
            m18379a(new UploadImageActionListener(this, this.f4662I));
        } else if (id != R$id.tv_send_code) {
        } else {
            if (TextUtils.isEmpty(this.f4660G)) {
                m18393j(R$string.fq_choose_phone_encode);
                return;
            }
            ((AnchorAuthPresenter) this.f4602d).m3916a(C5970b0.m1619b(this.f4665p.getText().toString().trim()), this.f4660G);
        }
    }

    @Override // p067e.p304t.p305a.p311e.BaseView
    public void onResultError(int i) {
        LogEventUtils.m1156e("0");
        runOnUiThread(new RunnableC4867j(this));
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAnchorAuthView
    /* renamed from: v */
    public void mo3167v() {
        runOnUiThread(new RunnableC4867j(this));
        LogEventUtils.m1156e("1");
        m18393j(R$string.fq_submit_suc);
        C6014k.m1353a(this.f4658E);
        Intent intent = new Intent(this.f4601c, AnchorAuthResultActivity.class);
        intent.putExtra(ConstantUtils.AUTH_TYPE, 0);
        startActivity(intent);
        finish();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAnchorAuthView
    /* renamed from: x */
    public void mo3166x() {
        m18354l0();
        LogEventUtils.m1176a(C5970b0.m1619b(this.f4665p.getText().toString().trim()), 1);
    }

    /* renamed from: c */
    public final void m18370c(List<CountryCodeEntity> list) {
        C5694t3.m3433a(this.f4601c, list, new C5694t3.AbstractC5703i() { // from class: e.t.a.h.a.a.f
            @Override // p067e.p304t.p305a.p316h.p328f.p331b.C5694t3.AbstractC5703i
            /* renamed from: a */
            public final void mo3418a(CountryCodeEntity countryCodeEntity, int i) {
                AnchorAuthActivity.this.m18382a(countryCodeEntity, i);
            }
        }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: e.t.a.h.a.a.g
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                AnchorAuthActivity.this.m18386a(dialogInterface);
            }
        });
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAnchorAuthView
    /* renamed from: d */
    public void mo3169d(boolean z) {
        m18393j(R$string.fq_pic_upload_fail);
        dismissDialog();
    }

    /* renamed from: f */
    public final void m18366f(boolean z) {
        this.f4669t.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, ContextCompat.getDrawable(this.f4601c, z ? R$drawable.fq_ic_code_arrow_up : R$drawable.fq_ic_code_arrow_down), (Drawable) null);
    }

    /* renamed from: j */
    public final boolean m18359j(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        String[] split = str.split("\\.");
        String lowerCase = split[split.length - 1].toLowerCase();
        return lowerCase.equals("jpg") || lowerCase.equals("jpeg") || lowerCase.equals("png");
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public AnchorAuthPresenter mo17085z() {
        return new AnchorAuthPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public /* synthetic */ void m18383a(View view) {
        m18366f(true);
        List<CountryCodeEntity> list = this.f4661H;
        if (list == null || list.size() <= 0) {
            ((AnchorAuthPresenter) this.f4602d).m3907i();
        } else {
            m18370c(this.f4661H);
        }
    }

    /* renamed from: a */
    public /* synthetic */ Long m18374a(Long l) throws Exception {
        return Long.valueOf(60 - l.longValue());
    }

    /* renamed from: a */
    public /* synthetic */ void m18378a(Disposable bVar) throws Exception {
        m18393j(R$string.fq_code_send_suc);
        this.f4667r.setEnabled(false);
    }

    /* renamed from: a */
    public final void m18384a(@NonNull Uri uri) {
        UCrop.m13072of(uri, Uri.fromFile(this.f4656C ? this.f4674y : this.f4675z)).withAspectRatio(1.0f, 1.0f).withMaxResultSize(1080, 1080).start(this.f4600b);
    }

    /* renamed from: a */
    public final void m18379a(ActionSheetView.ActionSheetOperateListener actionSheetOperateListener) {
        String[] stringArray = this.f4601c.getResources().getStringArray(R$array.take_photo_text);
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            arrayList.add(new MenuEntity(str));
        }
        ActionSheetView.showOperateCancelDialog(this.f4601c, arrayList, actionSheetOperateListener);
    }

    /* renamed from: a */
    public void m18385a(Intent intent) {
        if (intent != null) {
            if (!m18359j(Matisse.m2046a(intent).get(0))) {
                m18393j(R$string.fq_pic_format_error);
                return;
            }
            Uri uri = Matisse.m2042b(intent).get(0);
            if (uri == null) {
                m18393j(R$string.fq_pic_format_error);
            } else {
                m18384a(uri);
            }
        }
    }

    /* renamed from: a */
    public final void m18377a(File file, Boolean bool) {
        if (file == null || !file.exists()) {
            m18393j(R$string.fq_pic_compress_fail);
            return;
        }
        try {
            Luban.C5898b c = Luban.m2111c(this);
            c.m2105a(file);
            c.m2108a(50);
            c.m2104a(this.f4658E);
            c.m2106a(new C1982e(bool));
            c.m2103b();
        } catch (Exception e) {
            e.printStackTrace();
            m18393j(R$string.fq_pic_compress_fail);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAnchorAuthView
    /* renamed from: a */
    public void mo3170a(UploadFileEntity uploadFileEntity, boolean z) {
        if (z) {
            this.f4657D = uploadFileEntity.getFilename();
            ((AnchorAuthPresenter) this.f4602d).m3914a(this.f4655B.getAbsolutePath(), false);
            return;
        }
        String trim = this.f4663n.getText().toString().trim();
        String trim2 = this.f4664o.getText().toString().trim();
        String b = C5970b0.m1619b(this.f4665p.getText().toString().trim());
        String trim3 = this.f4666q.getText().toString().trim();
        ((AnchorAuthPresenter) this.f4602d).m3915a(C5988f.m1503b(trim), C5988f.m1503b(trim2), b, trim3, this.f4657D, uploadFileEntity.getFilename(), this.f4660G);
    }

    /* renamed from: a */
    public /* synthetic */ void m18382a(CountryCodeEntity countryCodeEntity, int i) {
        this.f4660G = countryCodeEntity.countryCode;
        this.f4669t.setText(String.format(getString(R$string.fq_add), countryCodeEntity.countryCode));
    }

    /* renamed from: a */
    public /* synthetic */ void m18386a(DialogInterface dialogInterface) {
        m18366f(false);
    }
}
