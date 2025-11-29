package com.slzhibo.library.p018ui.activity.mylive;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.p018ui.activity.mylive.SubmitAppealActivity;
import com.slzhibo.library.p018ui.view.dialog.LoadingDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogBuilder;
import com.slzhibo.library.p018ui.view.widget.ActionSheetView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.ucrop.UCrop;
import java.io.File;
import java.util.ArrayList;
import p067e.p304t.p305a.p316h.p325d.p326q.UploadImageActionListener;
import p067e.p304t.p305a.p316h.p327e.SubmitAppealPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.ISubmitAppealView;
import p067e.p304t.p305a.p316h.p328f.p352k.p391t.Luban;
import p067e.p304t.p305a.p316h.p328f.p352k.p391t.OnCompressListener;
import p067e.p304t.p305a.p316h.p328f.p352k.p402w.Matisse;
import p067e.p304t.p305a.p316h.p328f.p352k.p402w.p406e.p407a.CaptureStrategy;
import p067e.p304t.p305a.p316h.p328f.p352k.p402w.p406e.p412d.MediaStoreCompat;
import p067e.p304t.p305a.p432i.C5991i;
import p067e.p304t.p305a.p432i.RxViewUtils;

/* renamed from: com.slzhibo.library.ui.activity.mylive.SubmitAppealActivity */
/* loaded from: classes2.dex */
public class SubmitAppealActivity extends BaseActivity<SubmitAppealPresenter> implements ISubmitAppealView {

    /* renamed from: A */
    public TextView f5392A;

    /* renamed from: n */
    public String f5393n;

    /* renamed from: o */
    public String f5394o;

    /* renamed from: v */
    public LoadingDialog f5401v;

    /* renamed from: w */
    public MediaStoreCompat f5402w;

    /* renamed from: x */
    public View f5403x;

    /* renamed from: z */
    public EditText f5405z;

    /* renamed from: p */
    public String f5395p = "";

    /* renamed from: q */
    public File[] f5396q = new File[3];

    /* renamed from: r */
    public File[] f5397r = new File[3];

    /* renamed from: s */
    public String[] f5398s = {"", "", ""};

    /* renamed from: t */
    public int f5399t = -1;

    /* renamed from: u */
    public String f5400u = "";

    /* renamed from: y */
    public ImageView[] f5404y = new ImageView[3];

    /* renamed from: com.slzhibo.library.ui.activity.mylive.SubmitAppealActivity$a */
    /* loaded from: classes2.dex */
    public class C2160a implements TextWatcher {
        public C2160a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            TextView textView = SubmitAppealActivity.this.f5392A;
            SubmitAppealActivity submitAppealActivity = SubmitAppealActivity.this;
            textView.setText(submitAppealActivity.getString(R$string.fq_hd_current_max_length, new Object[]{Integer.valueOf(submitAppealActivity.f5405z.length())}));
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_appeal_detail;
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
        RxViewUtils.m1121a().m1120a(this.f5404y[0], 800, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.t2
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                SubmitAppealActivity.this.m17376a(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f5403x, 800, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.r2
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                SubmitAppealActivity.this.m17374b(obj);
            }
        });
        this.f5405z.addTextChangedListener(new C2160a());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISubmitAppealView
    /* renamed from: J */
    public void mo2960J() {
        m18393j(R$string.fq_pic_upload_fail);
        dismissDialog();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    public final void dismissDialog() {
        LoadingDialog loadingDialog = this.f5401v;
        if (loadingDialog != null && loadingDialog.isShowing()) {
            this.f5401v.dismiss();
        }
    }

    /* renamed from: h0 */
    public final void m17367h0() {
        File[] fileArr = this.f5397r;
        if (fileArr[0] == null || !fileArr[0].exists()) {
            m17360m0();
            return;
        }
        LoadingDialog loadingDialog = this.f5401v;
        if (loadingDialog != null) {
            loadingDialog.show();
        }
        ((SubmitAppealPresenter) this.f4602d).m3900a(this.f5397r[0].getAbsolutePath(), 0);
    }

    /* renamed from: i0 */
    public final String m17366i0() {
        return this.f4601c.getPackageName() + ".provider";
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_hd_appeal_center);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra(ConstantUtils.KEY_ANCHOR_NAME);
        String stringExtra2 = intent.getStringExtra(ConstantUtils.KEY_ANCHOR_ID);
        String stringExtra3 = intent.getStringExtra(ConstantUtils.KEY_WINNING_TIME);
        String stringExtra4 = intent.getStringExtra(ConstantUtils.KEY_DRAW_TYPE);
        String stringExtra5 = intent.getStringExtra(ConstantUtils.KEY_LIVE_ID);
        String stringExtra6 = intent.getStringExtra(ConstantUtils.KEY_PRIZE_NAME);
        this.f5394o = intent.getStringExtra(ConstantUtils.KEY_RECORD_ID);
        this.f5393n = intent.getStringExtra(ConstantUtils.KEY_DRAW_ID);
        ((TextView) findViewById(R$id.tv_prize_name)).setText(stringExtra6);
        ((TextView) findViewById(R$id.tv_live_name)).setText(stringExtra5);
        ((TextView) findViewById(R$id.tv_winning_time)).setText(C5991i.m1479c(stringExtra3, "yyyy-MM-dd HH:mm"));
        ((TextView) findViewById(R$id.tv_live_draw_type)).setText(m17365j(stringExtra4));
        ((TextView) findViewById(R$id.tv_user_name)).setText(getString(R$string.fq_hd_name_id, new Object[]{stringExtra, stringExtra2}));
        findViewById(R$id.ll_appeal_status).setVisibility(8);
        findViewById(R$id.tv_appeal_desc).setVisibility(8);
        this.f5405z = (EditText) findViewById(R$id.et_appeal_content);
        this.f5392A = (TextView) findViewById(R$id.tv_current_max_length);
        this.f5392A.setText(getString(R$string.fq_hd_current_max_length, new Object[]{Integer.valueOf(this.f5405z.length())}));
        ((TextView) findViewById(R$id.tv_upload_label)).setText(R$string.fq_hd_appeal_image2);
        this.f5403x = findViewById(R$id.tv_submit_appeal);
        this.f5404y[0] = (ImageView) findViewById(R$id.iv_appeal_img0);
        this.f5404y[1] = (ImageView) findViewById(R$id.iv_appeal_img1);
        this.f5404y[2] = (ImageView) findViewById(R$id.iv_appeal_img2);
        this.f5404y[0].setVisibility(0);
        this.f5404y[0].setImageResource(R$drawable.fq_ic_hd_add);
        this.f5404y[1].setVisibility(8);
        this.f5404y[1].setImageResource(R$drawable.fq_ic_hd_add);
        this.f5404y[2].setVisibility(8);
        this.f5404y[2].setImageResource(R$drawable.fq_ic_hd_add);
        m17364j0();
        if (this.f5401v == null) {
            this.f5401v = new LoadingDialog(this.f4601c, getString(R$string.hint_text_dialog_loading_data));
        }
    }

    /* renamed from: j */
    public final String m17365j(String str) {
        if ("1".equals(str)) {
            return getString(R$string.fq_hd_gift_lottery);
        }
        return getString(R$string.fq_hd_gift_lottery);
    }

    /* renamed from: j0 */
    public final void m17364j0() {
        this.f5402w = new MediaStoreCompat(this.f4600b);
        this.f5402w.m1992a(new CaptureStrategy(true, m17366i0()));
        this.f5400u = AppUtils.getUploadPicPath();
        int i = 0;
        while (true) {
            File[] fileArr = this.f5396q;
            if (i < fileArr.length) {
                String str = this.f5400u;
                fileArr[i] = new File(str, "tempImg" + i + ".jpg");
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: k */
    public final boolean m17363k(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        String[] split = str.split("\\.");
        String lowerCase = split[split.length - 1].toLowerCase();
        return lowerCase.equals("jpg") || lowerCase.equals("jpeg") || lowerCase.equals("png");
    }

    /* renamed from: k0 */
    public final boolean m17362k0() {
        File[] fileArr = this.f5397r;
        return fileArr[0] != null && fileArr[0].exists();
    }

    /* renamed from: l0 */
    public void m17361l0() {
        Uri c = this.f5402w.m1990c();
        if (c == null) {
            m18393j(R$string.fq_pic_take_fail);
        } else {
            m17383a(c);
        }
    }

    /* renamed from: m0 */
    public final void m17360m0() {
        this.f5395p = this.f5405z.getText().toString();
        if (this.f5395p.isEmpty()) {
            dismissDialog();
            m18393j(R$string.fq_hd_appeal_content_can_not_be_empty);
            return;
        }
        SubmitAppealPresenter h1Var = (SubmitAppealPresenter) this.f4602d;
        String str = this.f5393n;
        String str2 = this.f5394o;
        String str3 = this.f5395p;
        String[] strArr = this.f5398s;
        h1Var.m3899a(str, str2, str3, strArr[0], strArr[1], strArr[2], true);
    }

    /* renamed from: n0 */
    public final void m17359n0() {
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 69) {
                m17377a(this.f5396q[this.f5399t]);
            } else if (i == 908) {
                m17361l0();
            } else if (i == 909) {
                m17384a(intent);
            }
        }
    }

    @Override // android.view.Window.Callback
    public void onPointerCaptureChanged(boolean z) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISubmitAppealView
    /* renamed from: t */
    public void mo2957t() {
        dismissDialog();
        m18393j(R$string.fq_hd_submit_appeal_success);
        finish();
    }

    /* renamed from: b */
    public /* synthetic */ void m17374b(Object obj) {
        this.f5395p = this.f5405z.getText().toString();
        if (TextUtils.isEmpty(this.f5395p)) {
            m18393j(R$string.fq_hd_appeal_content_can_not_be_empty);
        } else if (!m17362k0()) {
            m18393j(R$string.fq_hd_no_image_empty_tips);
        } else {
            BaseDialogBuilder baseDialogBuilder = new BaseDialogBuilder();
            baseDialogBuilder.m14674c(R$string.fq_hd_submit_appeal);
            baseDialogBuilder.m14679a(R$string.fq_hd_submit_appeal_content);
            baseDialogBuilder.m14676b(R$string.fq_hd_sure_submit);
            baseDialogBuilder.m14678a(new View.OnClickListener() { // from class: e.t.a.h.a.c.s2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SubmitAppealActivity.this.m17382a(view);
                }
            });
            baseDialogBuilder.m14680a().show(getSupportFragmentManager());
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISubmitAppealView
    /* renamed from: g */
    public void mo2958g(int i, String str) {
        dismissDialog();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public SubmitAppealPresenter mo17085z() {
        return new SubmitAppealPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public /* synthetic */ void m17376a(Object obj) {
        this.f5399t = 0;
        m17378a((ActionSheetView.ActionSheetOperateListener) new UploadImageActionListener(this, this.f5402w));
    }

    /* renamed from: a */
    public /* synthetic */ void m17382a(View view) {
        m17367h0();
    }

    /* renamed from: a */
    public final void m17383a(@NonNull Uri uri) {
        UCrop.m13072of(uri, Uri.fromFile(this.f5396q[this.f5399t])).withAspectRatio(1.0f, 1.0f).withMaxResultSize(1080, 1080).start(this.f4600b);
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.SubmitAppealActivity$b */
    /* loaded from: classes2.dex */
    public class C2161b implements OnCompressListener {
        public C2161b() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p391t.OnCompressListener
        /* renamed from: a */
        public void mo2097a(File file) {
            SubmitAppealActivity.this.f5397r[SubmitAppealActivity.this.f5399t] = file;
            GlideUtils.loadRoundCornersImage(SubmitAppealActivity.this.f4601c, SubmitAppealActivity.this.f5404y[SubmitAppealActivity.this.f5399t], file, 4);
            if (SubmitAppealActivity.this.f5399t == 0 || SubmitAppealActivity.this.f5399t == 1) {
                final int i = SubmitAppealActivity.this.f5399t + 1;
                ImageView imageView = SubmitAppealActivity.this.f5404y[i];
                imageView.setVisibility(0);
                RxViewUtils.m1121a().m1120a(imageView, 800, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.q2
                    @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
                    /* renamed from: a */
                    public final void mo1118a(Object obj) {
                        SubmitAppealActivity.C2161b.this.m17358a(i, obj);
                    }
                });
            }
            SubmitAppealActivity.this.m17359n0();
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p391t.OnCompressListener
        public void onError(Throwable th) {
            SubmitAppealActivity.this.m18393j(R$string.fq_pic_compress_fail);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p391t.OnCompressListener
        public void onStart() {
        }

        /* renamed from: a */
        public /* synthetic */ void m17358a(int i, Object obj) {
            SubmitAppealActivity.this.f5399t = i;
            SubmitAppealActivity submitAppealActivity = SubmitAppealActivity.this;
            submitAppealActivity.m17378a((ActionSheetView.ActionSheetOperateListener) new UploadImageActionListener(submitAppealActivity, submitAppealActivity.f5402w));
        }
    }

    /* renamed from: a */
    public final void m17378a(ActionSheetView.ActionSheetOperateListener actionSheetOperateListener) {
        String[] stringArray = this.f4601c.getResources().getStringArray(R$array.take_photo_text);
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            arrayList.add(new MenuEntity(str));
        }
        ActionSheetView.showOperateCancelDialog(this.f4601c, arrayList, actionSheetOperateListener);
    }

    /* renamed from: a */
    public void m17384a(Intent intent) {
        if (intent != null) {
            if (!m17363k(Matisse.m2046a(intent).get(0))) {
                m18393j(R$string.fq_pic_format_error);
                return;
            }
            Uri uri = Matisse.m2042b(intent).get(0);
            if (uri == null) {
                m18393j(R$string.fq_pic_format_error);
            } else {
                m17383a(uri);
            }
        }
    }

    /* renamed from: a */
    public final void m17377a(File file) {
        if (file == null || !file.exists()) {
            m18393j(R$string.fq_pic_compress_fail);
            return;
        }
        try {
            Luban.C5898b c = Luban.m2111c(this);
            c.m2105a(file);
            c.m2108a(50);
            c.m2104a(this.f5400u);
            c.m2106a(new C2161b());
            c.m2103b();
        } catch (Exception e) {
            e.printStackTrace();
            m18393j(R$string.fq_pic_compress_fail);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISubmitAppealView
    /* renamed from: a */
    public void mo2959a(UploadFileEntity uploadFileEntity, int i) {
        this.f5398s[i] = uploadFileEntity.getFilename();
        int i2 = i + 1;
        File[] fileArr = this.f5397r;
        if (i2 >= fileArr.length || fileArr[i2] == null) {
            m17360m0();
        } else if (fileArr[i2] != null && fileArr[i2].exists()) {
            ((SubmitAppealPresenter) this.f4602d).m3900a(this.f5397r[i2].getAbsolutePath(), i2);
        }
    }
}
