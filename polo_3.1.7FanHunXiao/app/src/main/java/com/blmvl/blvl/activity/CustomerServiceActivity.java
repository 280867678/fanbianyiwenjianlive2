package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p001v4.app.NotificationCompat;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.CustomerServiceActivity;
import com.blmvl.blvl.adapter.FeedbackListAdapter;
import com.blmvl.blvl.bean.FeedbackInfoBean;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.config.PictureMimeType;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.PostRequest;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p103c.p104a.p113k.UploadImgUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.ProcessResultUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p248k.p249a.ImmersionBar;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;

/* loaded from: classes.dex */
public class CustomerServiceActivity extends AbsActivity implements OnRefreshListener {

    /* renamed from: b */
    public RecyclerView f449b;

    /* renamed from: c */
    public SmartRefreshLayout f450c;

    /* renamed from: d */
    public ImageView f451d;

    /* renamed from: e */
    public EditText f452e;

    /* renamed from: f */
    public ImageView f453f;

    /* renamed from: g */
    public ProcessResultUtil f454g;

    /* renamed from: h */
    public Dialog f455h;

    /* renamed from: i */
    public FeedbackListAdapter f456i;

    /* renamed from: j */
    public boolean f457j = false;

    /* renamed from: k */
    public int f458k = 1;

    /* renamed from: l */
    public int f459l = 0;

    /* renamed from: m */
    public final Runnable f460m = new Runnable() { // from class: e.c.a.c.q2
        @Override // java.lang.Runnable
        public final void run() {
            CustomerServiceActivity.this.m21189V();
        }
    };

    /* renamed from: com.blmvl.blvl.activity.CustomerServiceActivity$a */
    /* loaded from: classes.dex */
    public class C0609a extends StringCallback {
        public C0609a() {
        }

        @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
        public void onError(Response<String> response) {
            super.onError(response);
            CustomerServiceActivity.this.m21177c0();
        }

        @Override // com.lzy.okgo.callback.Callback
        public void onSuccess(Response<String> response) {
            try {
                JSONObject parseObject = JSON.parseObject(response.body());
                if (parseObject == null || !parseObject.containsKey("code") || parseObject.getInteger("code").intValue() != 1) {
                    CustomerServiceActivity.this.m21177c0();
                } else {
                    String string = parseObject.getString(NotificationCompat.CATEGORY_MESSAGE);
                    if (!TextUtils.isEmpty(string)) {
                        CustomerServiceActivity.this.m21171h(string);
                    } else {
                        CustomerServiceActivity.this.m21177c0();
                    }
                }
            } catch (Exception unused) {
                CustomerServiceActivity.this.m21177c0();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.CustomerServiceActivity$b */
    /* loaded from: classes.dex */
    public class C0610b extends HttpCallback {
        public C0610b() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            DialogUtil.m9459a(CustomerServiceActivity.this.f455h);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(CustomerServiceActivity.this, str);
            }
            DialogUtil.m9459a(CustomerServiceActivity.this.f455h);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(CustomerServiceActivity.this.f455h);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                DialogUtil.m9459a(CustomerServiceActivity.this.f455h);
                if (!TextUtils.isEmpty(str)) {
                    JSONObject parseObject = JSON.parseObject(str);
                    if (parseObject != null) {
                        String string = parseObject.getString(NotificationCompat.CATEGORY_MESSAGE);
                        if (!TextUtils.isEmpty(string)) {
                            ToastUtil.m9102c(CustomerServiceActivity.this, string);
                        } else {
                            ToastUtil.m9102c(CustomerServiceActivity.this, CustomerServiceActivity.this.getString(R.string.str_feedback_success));
                        }
                    } else {
                        ToastUtil.m9102c(CustomerServiceActivity.this, CustomerServiceActivity.this.getString(R.string.str_feedback_success));
                    }
                } else {
                    ToastUtil.m9102c(CustomerServiceActivity.this, CustomerServiceActivity.this.getString(R.string.str_feedback_success));
                }
                CustomerServiceActivity.this.f452e.setText("");
                CustomerServiceActivity.this.m21190U();
            } catch (Exception e) {
                e.printStackTrace();
                CustomerServiceActivity.this.f452e.setText("");
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.CustomerServiceActivity$c */
    /* loaded from: classes.dex */
    public class C0611c extends HttpCallback {
        public C0611c() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            CustomerServiceActivity.this.m21194G();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(CustomerServiceActivity.this, str);
            }
            CustomerServiceActivity.this.m21194G();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            CustomerServiceActivity.this.m21194G();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                CustomerServiceActivity.this.m21194G();
                List<FeedbackInfoBean> parseArray = JSON.parseArray(str, FeedbackInfoBean.class);
                ArrayList arrayList = new ArrayList();
                if (parseArray != null && !parseArray.isEmpty()) {
                    for (FeedbackInfoBean feedbackInfoBean : parseArray) {
                        if (!TextUtils.isEmpty(feedbackInfoBean.getContent())) {
                            FeedbackInfoBean feedbackInfoBean2 = new FeedbackInfoBean();
                            feedbackInfoBean2.setAddtime_str(feedbackInfoBean.getAddtime_str());
                            feedbackInfoBean2.setContent(feedbackInfoBean.getContent());
                            feedbackInfoBean2.setCreated_at_str(feedbackInfoBean.getCreated_at_str());
                            feedbackInfoBean2.setId(feedbackInfoBean.getId());
                            feedbackInfoBean2.setReply_content(feedbackInfoBean.getReply_content());
                            feedbackInfoBean2.setStatus(feedbackInfoBean.getStatus());
                            feedbackInfoBean2.setThumb_full(feedbackInfoBean.getThumb_full());
                            feedbackInfoBean2.setUptime_str(feedbackInfoBean.getUptime_str());
                            feedbackInfoBean2.setViewRenderType(2);
                            arrayList.add(feedbackInfoBean2);
                        }
                        if (!TextUtils.isEmpty(feedbackInfoBean.getThumb_full())) {
                            FeedbackInfoBean feedbackInfoBean3 = new FeedbackInfoBean();
                            feedbackInfoBean3.setAddtime_str(feedbackInfoBean.getAddtime_str());
                            feedbackInfoBean3.setContent(feedbackInfoBean.getContent());
                            feedbackInfoBean3.setCreated_at_str(feedbackInfoBean.getCreated_at_str());
                            feedbackInfoBean3.setId(feedbackInfoBean.getId());
                            feedbackInfoBean3.setReply_content(feedbackInfoBean.getReply_content());
                            feedbackInfoBean3.setStatus(feedbackInfoBean.getStatus());
                            feedbackInfoBean3.setThumb_full(feedbackInfoBean.getThumb_full());
                            feedbackInfoBean3.setUptime_str(feedbackInfoBean.getUptime_str());
                            feedbackInfoBean3.setViewRenderType(3);
                            arrayList.add(feedbackInfoBean3);
                        }
                        if (!TextUtils.isEmpty(feedbackInfoBean.getReply_content())) {
                            FeedbackInfoBean feedbackInfoBean4 = new FeedbackInfoBean();
                            feedbackInfoBean4.setAddtime_str(feedbackInfoBean.getAddtime_str());
                            feedbackInfoBean4.setContent(feedbackInfoBean.getContent());
                            feedbackInfoBean4.setCreated_at_str(feedbackInfoBean.getCreated_at_str());
                            feedbackInfoBean4.setId(feedbackInfoBean.getId());
                            feedbackInfoBean4.setReply_content(feedbackInfoBean.getReply_content());
                            feedbackInfoBean4.setStatus(feedbackInfoBean.getStatus());
                            feedbackInfoBean4.setThumb_full(feedbackInfoBean.getThumb_full());
                            feedbackInfoBean4.setUptime_str(feedbackInfoBean.getUptime_str());
                            feedbackInfoBean4.setViewRenderType(1);
                            arrayList.add(feedbackInfoBean4);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    if (CustomerServiceActivity.this.f458k == 1) {
                        CustomerServiceActivity.this.f456i.refreshAddItems(arrayList);
                    } else {
                        CustomerServiceActivity.this.f456i.addItems(0, arrayList);
                    }
                    CustomerServiceActivity.m21173g(CustomerServiceActivity.this);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: g */
    public static /* synthetic */ int m21173g(CustomerServiceActivity customerServiceActivity) {
        int i = customerServiceActivity.f458k;
        customerServiceActivity.f458k = i + 1;
        return i;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20620B() {
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5062g(R.color.white);
        b.m5070c(true);
        b.m5072c(R.color.white);
        b.m5045w();
    }

    /* renamed from: G */
    public final void m21194G() {
        this.f457j = false;
        this.f450c.m18524d();
    }

    /* renamed from: N */
    public final void m21193N() {
        this.f454g = new ProcessResultUtil(this);
        this.f449b = (RecyclerView) findViewById(R.id.recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.f449b.setLayoutManager(linearLayoutManager);
        this.f450c = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
        this.f450c.m18540a(SmartRefreshLayoutUtil.m9579b(this));
        this.f450c.m18537a(this);
        this.f456i = new FeedbackListAdapter();
        this.f449b.setAdapter(this.f456i);
        this.f451d = (ImageView) findViewById(R.id.img_select);
        this.f451d.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceActivity.this.m21187a(view);
            }
        });
        this.f452e = (EditText) findViewById(R.id.et_content);
        this.f453f = (ImageView) findViewById(R.id.img_send);
        this.f453f.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceActivity.this.m21182b(view);
            }
        });
        this.f455h = DialogUtil.m9456a(this, CustomWordUtil.m9463a((int) R.string.str_submitting));
        m21190U();
    }

    /* renamed from: Q */
    public final void m21192Q() {
        HttpUtil.m9786a(this.f458k, this.f459l, new C0611c());
    }

    /* renamed from: R */
    public final void m21191R() {
        if (!this.f457j) {
            this.f457j = true;
            m21192Q();
        }
    }

    /* renamed from: U */
    public final void m21190U() {
        if (!this.f457j) {
            this.f457j = true;
            this.f458k = 1;
            m21192Q();
        }
    }

    /* renamed from: V */
    public final void m21189V() {
        try {
            PictureSelector.create(this).openGallery(PictureMimeType.ofImage()).theme(2131821110).maxSelectNum(1).minSelectNum(1).imageSpanCount(4).selectionMode(1).previewImage(true).previewVideo(true).enablePreviewAudio(true).isCamera(true).isZoomAnim(true).enableCrop(true).compress(true).synOrAsy(true).isGif(false).freeStyleCropEnabled(true).circleDimmedLayer(false).showCropFrame(false).showCropGrid(false).minimumCompressSize(100).forResult(188);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a0 */
    public final void m21183a0() {
        this.f454g.m9218a(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA", "android.permission.READ_PHONE_STATE"}, this.f460m);
    }

    /* renamed from: b0 */
    public final void m21179b0() {
        String trim = this.f452e.getText().toString().trim();
        if (TextUtils.isEmpty(trim) || trim.length() < 5) {
            ToastUtil.m9102c(this, CustomWordUtil.m9463a((int) R.string.str_customer_service_content_empty_hint));
        } else {
            m21180b("", trim);
        }
    }

    /* renamed from: c0 */
    public final void m21177c0() {
        DialogUtil.m9459a(this.f455h);
        ToastUtil.m9102c(this, getString(R.string.str_upload_img_fail));
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 188) {
            try {
                String cutPath = PictureSelector.obtainMultipleResult(intent).get(0).getCutPath();
                if (!TextUtils.isEmpty(cutPath)) {
                    m21184a(new File(cutPath));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        HttpUtil.m9735b("onlineFeedbackList");
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_customer_service;
    }

    /* renamed from: b */
    public /* synthetic */ void m21182b(View view) {
        m21179b0();
    }

    /* renamed from: h */
    public final void m21171h(String str) {
        m21180b(str, "");
    }

    /* renamed from: a */
    public static void m21188a(Context context, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        IntentUtil.m9080a(context, CustomerServiceActivity.class, bundle);
    }

    /* renamed from: b */
    public final void m21180b(String str, String str2) {
        DialogUtil.m9457a(this, this.f455h);
        HttpUtil.m9730b(str, str2, this.f459l, new C0610b());
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(@NonNull RefreshLayout jVar) {
        m21191R();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d("菠蘿客服");
        this.f459l = getIntent().getExtras().getInt("type", 0);
        m21193N();
        LogUtil.m9410a("BL_CUSTOMER_SERVICE_PAGE");
    }

    /* renamed from: a */
    public /* synthetic */ void m21187a(View view) {
        m21183a0();
    }

    /* renamed from: a */
    public final void m21184a(File file) {
        String b = UploadImgUtil.m9505b();
        DialogUtil.m9457a(this, this.f455h);
        ((PostRequest) OkGo.post(b).params(UploadImgUtil.m9504b(file))).execute(new C0609a());
    }
}
