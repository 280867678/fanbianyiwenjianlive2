package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p001v4.app.NotificationCompat;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.CreateVideoCollectActivity;
import com.blmvl.blvl.adapter.CreateVideoCollectAdapter;
import com.blmvl.blvl.bean.CollectConfigBean;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.blmvl.blvl.event.CreateVideoCollectSuccessEvent;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.util.GridSpacingItemDecoration;
import com.comod.baselib.view.CustomTextView;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.config.PictureMimeType;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.PostRequest;
import com.makeramen.roundedimageview.RoundedImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p108f.VideoCollectVideoListEditDialog;
import p067e.p103c.p104a.p110h.CommonCallback;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.SpUtil;
import p067e.p103c.p104a.p113k.UploadImgUtil;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.ProcessResultUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p522h.p523a.p524a.EventBus;

/* loaded from: classes.dex */
public class CreateVideoCollectActivity extends AbsActivity implements View.OnClickListener, TextWatcher, BaseListViewAdapter.AbstractC0888a<BaseListViewAdapter.C0890c> {

    /* renamed from: b */
    public TextView f426b;

    /* renamed from: c */
    public EditText f427c;

    /* renamed from: d */
    public RoundedImageView f428d;

    /* renamed from: e */
    public ImageView f429e;

    /* renamed from: f */
    public TextView f430f;

    /* renamed from: g */
    public LinearLayout f431g;

    /* renamed from: h */
    public CustomTextView f432h;

    /* renamed from: i */
    public EditText f433i;

    /* renamed from: j */
    public TextView f434j;

    /* renamed from: k */
    public RecyclerView f435k;

    /* renamed from: l */
    public ProcessResultUtil f436l;

    /* renamed from: m */
    public String f437m;

    /* renamed from: n */
    public CreateVideoCollectAdapter f438n;

    /* renamed from: o */
    public String f439o;

    /* renamed from: p */
    public String f440p;

    /* renamed from: q */
    public String f441q;

    /* renamed from: s */
    public Dialog f443s;

    /* renamed from: r */
    public int f442r = 0;

    /* renamed from: t */
    public Runnable f444t = new Runnable() { // from class: e.c.a.c.q1
        @Override // java.lang.Runnable
        public final void run() {
            CreateVideoCollectActivity.this.m21211U();
        }
    };

    /* renamed from: com.blmvl.blvl.activity.CreateVideoCollectActivity$a */
    /* loaded from: classes.dex */
    public class C0605a extends CommonCallback<UserBean> {
        public C0605a() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9799a(UserBean userBean) {
            CreateVideoCollectActivity.this.m21204a(userBean);
        }
    }

    /* renamed from: com.blmvl.blvl.activity.CreateVideoCollectActivity$b */
    /* loaded from: classes.dex */
    public class C0606b implements DialogUtil.AbstractC4242b {
        public C0606b() {
        }

        @Override // p067e.p103c.p104a.p113k.DialogUtil.AbstractC4244d
        /* renamed from: a */
        public void mo9437a(Dialog dialog, String str) {
            CreateVideoCollectActivity.this.m21203a0();
        }

        @Override // p067e.p103c.p104a.p113k.DialogUtil.AbstractC4242b
        /* renamed from: b */
        public void mo9439b() {
        }
    }

    /* renamed from: com.blmvl.blvl.activity.CreateVideoCollectActivity$c */
    /* loaded from: classes.dex */
    public class C0607c extends StringCallback {
        public C0607c() {
        }

        @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
        public void onError(Response<String> response) {
            super.onError(response);
            CreateVideoCollectActivity.this.m21201b0();
        }

        @Override // com.lzy.okgo.callback.Callback
        public void onSuccess(Response<String> response) {
            try {
                JSONObject parseObject = JSON.parseObject(response.body());
                if (parseObject == null || !parseObject.containsKey("code") || parseObject.getInteger("code").intValue() != 1) {
                    CreateVideoCollectActivity.this.m21201b0();
                } else {
                    String string = parseObject.getString(NotificationCompat.CATEGORY_MESSAGE);
                    if (!TextUtils.isEmpty(string)) {
                        CreateVideoCollectActivity.this.m21197h(string);
                    } else {
                        CreateVideoCollectActivity.this.m21201b0();
                    }
                }
            } catch (Exception unused) {
                CreateVideoCollectActivity.this.m21201b0();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.CreateVideoCollectActivity$d */
    /* loaded from: classes.dex */
    public class C0608d extends HttpCallback {
        public C0608d() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            DialogUtil.m9459a(CreateVideoCollectActivity.this.f443s);
            CreateVideoCollectActivity createVideoCollectActivity = CreateVideoCollectActivity.this;
            ToastUtil.m9102c(createVideoCollectActivity, createVideoCollectActivity.getString(R.string.str_create_fail));
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            DialogUtil.m9459a(CreateVideoCollectActivity.this.f443s);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(CreateVideoCollectActivity.this, str);
                return;
            }
            CreateVideoCollectActivity createVideoCollectActivity = CreateVideoCollectActivity.this;
            ToastUtil.m9102c(createVideoCollectActivity, createVideoCollectActivity.getString(R.string.str_create_fail));
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(CreateVideoCollectActivity.this.f443s);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            VideoCollectInfoBean videoCollectInfoBean;
            super.onSuccess(str, str2, z, z2);
            try {
                DialogUtil.m9459a(CreateVideoCollectActivity.this.f443s);
                if (!TextUtils.isEmpty(str2)) {
                    ToastUtil.m9102c(CreateVideoCollectActivity.this, str2);
                } else {
                    ToastUtil.m9102c(CreateVideoCollectActivity.this, CreateVideoCollectActivity.this.getString(R.string.str_create_success));
                }
                EventBus.m309d().m320a(new CreateVideoCollectSuccessEvent());
                if (!TextUtils.isEmpty(str) && (videoCollectInfoBean = (VideoCollectInfoBean) JSON.parseObject(str, VideoCollectInfoBean.class)) != null) {
                    VideoCollectDetailEditActivity.m20746a(CreateVideoCollectActivity.this, videoCollectInfoBean.getId());
                }
                CreateVideoCollectActivity.this.finish();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: G */
    public final BaseListViewAdapter.C0890c m21215G() {
        BaseListViewAdapter.C0890c cVar = new BaseListViewAdapter.C0890c();
        cVar.setViewRenderType(1);
        return cVar;
    }

    /* renamed from: N */
    public final void m21214N() {
        try {
            CollectConfigBean collectConfigBean = (CollectConfigBean) JSON.parseObject(JSON.parseObject(SpUtil.m9573D().m9522r()).getString("topic_cfg"), CollectConfigBean.class);
            int total_free = collectConfigBean.getTotal_free();
            int over_free = collectConfigBean.getOver_free();
            int amount = collectConfigBean.getAmount();
            if (over_free > 0) {
                this.f442r = 0;
            } else {
                this.f442r = 1;
            }
            String format = String.format("%s/%s", String.valueOf(over_free), String.valueOf(total_free));
            String format2 = String.format("免費創建合集數:%s，超過後每次創建合集收費%s%s", format, String.valueOf(amount), "鑽石");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) format2);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-34816), 8, format.length() + 8, 33);
            this.f426b = (TextView) findViewById(R.id.tv_create_hint);
            this.f426b.setText(spannableStringBuilder);
            this.f427c = (EditText) findViewById(R.id.et_collect_title);
            this.f428d = (RoundedImageView) findViewById(R.id.img_collect_cover);
            this.f429e = (ImageView) findViewById(R.id.img_img_add);
            this.f430f = (TextView) findViewById(R.id.tv_add_cover);
            this.f431g = (LinearLayout) findViewById(R.id.layout_add_cover);
            this.f431g.setOnClickListener(this);
            this.f432h = (CustomTextView) findViewById(R.id.tv_text_num);
            this.f433i = (EditText) findViewById(R.id.et_collect_intro);
            this.f433i.addTextChangedListener(this);
            this.f432h.setText(String.format("%s/%s", String.valueOf(0), 150));
            this.f434j = (TextView) findViewById(R.id.tv_collect_video_hint);
            m21196l(0);
            this.f435k = (RecyclerView) findViewById(R.id.recyclerView);
            this.f435k.setLayoutManager(new GridLayoutManager(this, 2));
            this.f435k.addItemDecoration(new GridSpacingItemDecoration(2, DpUtil.m9101a(this, 12), true, true, true));
            this.f438n = new CreateVideoCollectAdapter();
            this.f435k.setAdapter(this.f438n);
            this.f438n.clear();
            this.f438n.addItem(m21215G());
            this.f438n.setOnItemClickListener(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: Q */
    public final void m21213Q() {
        ImgLoader.m9423c(this, this.f437m, this.f428d);
        m21212R();
    }

    /* renamed from: R */
    public final void m21212R() {
        try {
            if (!TextUtils.isEmpty(this.f437m)) {
                this.f429e.setImageResource(R.mipmap.ic_plus_white);
                this.f430f.setTextColor(getResources().getColor(R.color.white));
                this.f430f.setText(getResources().getString(R.string.str_replace_cover));
                this.f431g.setBackgroundResource(R.drawable.bg_rectangle_color_80000_corner_5);
            } else {
                this.f429e.setImageResource(R.mipmap.ic_plus_black);
                this.f430f.setTextColor(getResources().getColor(R.color.primary_text_color));
                this.f430f.setText(getResources().getString(R.string.str_add_cover));
                this.f431g.setBackgroundColor(getResources().getColor(R.color.transparent));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: U */
    public final void m21211U() {
        PictureSelector.create(this).openGallery(PictureMimeType.ofImage()).maxSelectNum(1).minSelectNum(1).imageSpanCount(4).selectionMode(1).previewImage(true).previewVideo(true).isCamera(true).isZoomAnim(true).enableCrop(true).compress(true).synOrAsy(true).isGif(false).freeStyleCropEnabled(true).circleDimmedLayer(false).showCropFrame(true).showCropGrid(true).minimumCompressSize(100).forResult(1000);
    }

    /* renamed from: V */
    public final void m21210V() {
        this.f436l.m9218a(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA", "android.permission.READ_PHONE_STATE"}, this.f444t);
    }

    /* renamed from: a0 */
    public final void m21203a0() {
        String b = UploadImgUtil.m9505b();
        if (TextUtils.isEmpty(b)) {
            m21201b0();
            return;
        }
        DialogUtil.m9457a(this, this.f443s);
        ((PostRequest) ((PostRequest) OkGo.post(b).params(UploadImgUtil.m9504b(new File(this.f437m)))).tag("uploadVideoCollectCover")).execute(new C0607c());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    /* renamed from: b0 */
    public final void m21201b0() {
        ToastUtil.m9102c(this, getString(R.string.str_upload_cover_fail));
        DialogUtil.m9459a(this.f443s);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* renamed from: d */
    public /* synthetic */ void m21198d(List list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    this.f438n.clear();
                    this.f438n.addItem(m21215G());
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((VideoBean) it.next()).setViewRenderType(2);
                    }
                    this.f438n.addItems(list);
                    m21196l(list.size());
                    this.f439o = m21199c(list);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: h */
    public final void m21197h(String str) {
        HttpUtil.m9749a(this.f440p, this.f441q, str, this.f439o, this.f442r, new C0608d());
    }

    /* renamed from: l */
    public final void m21196l(int i) {
        this.f434j.setText(String.format("%s(%s/%s)", getString(R.string.str_video_collect_content), String.valueOf(i), String.valueOf(20)));
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 1000) {
            try {
                this.f437m = PictureSelector.obtainMultipleResult(intent).get(0).getCutPath();
                m21213Q();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        m21210V();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.f432h.setText(String.format("%s/%s", String.valueOf(charSequence != null ? charSequence.toString().length() : 0), 150));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void subTitleClick(View view) {
        super.subTitleClick(view);
        this.f440p = this.f427c.getText().toString();
        if (TextUtils.isEmpty(this.f440p)) {
            ToastUtil.m9102c(this, getString(R.string.str_add_video_collect_title_hint));
        } else if (TextUtils.isEmpty(this.f437m)) {
            ToastUtil.m9102c(this, getString(R.string.str_add_video_collect_cover_hint));
        } else {
            this.f441q = this.f433i.getText().toString();
            if (TextUtils.isEmpty(this.f441q)) {
                ToastUtil.m9102c(this, getString(R.string.str_add_video_collect_info_hint));
            } else if (TextUtils.isEmpty(this.f439o)) {
                ToastUtil.m9102c(this, getString(R.string.str_add_video_collect_video_hint));
            } else if (this.f442r == 1) {
                DialogUtil.m9454a(this, getString(R.string.str_add_video_collect_count_out_hint), getString(R.string.str_no_need), getString(R.string.str_go_on_create_video_collect_hint), new C0606b());
            } else {
                m21203a0();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_create_video_collect;
    }

    /* renamed from: c */
    public final String m21199c(List<VideoBean> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) != null) {
                sb.append(list.get(i).getId());
                if (i != list.size() - 1) {
                    sb.append(",");
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static void m21209a(Context context) {
        IntentUtil.m9081a(context, CreateVideoCollectActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        HttpUtil.m9737b(new C0605a());
    }

    /* renamed from: a */
    public final void m21204a(UserBean userBean) {
        if (userBean.getAuth_status() != 4) {
            finish();
            ToastUtil.m9102c(this, getString(R.string.str_create_video_collect_hint));
            return;
        }
        m21291d(getResources().getString(R.string.str_create_video_collect));
        m21292c(getString(R.string.str_finish));
        m21289j(getResources().getColor(R.color.color_1a));
        m21214N();
        this.f443s = DialogUtil.m9456a(this, getString(R.string.str_creating));
        this.f436l = new ProcessResultUtil(this);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9802a(View view, BaseListViewAdapter.C0890c cVar, int i) {
        try {
            if (cVar.getViewRenderType() == 1) {
                ArrayList arrayList = new ArrayList();
                if (!(this.f438n == null || this.f438n.getItems() == null || this.f438n.getItems().isEmpty())) {
                    List items = this.f438n.getItems();
                    for (int i2 = 0; i2 < items.size(); i2++) {
                        if (((BaseListViewAdapter.C0890c) items.get(i2)).getViewRenderType() == 2) {
                            arrayList.add((VideoBean) items.get(i2));
                        }
                    }
                }
                VideoCollectVideoListEditDialog q0Var = new VideoCollectVideoListEditDialog(this, 1, arrayList);
                q0Var.setOnConfirmListener(new VideoCollectVideoListEditDialog.AbstractC4160d() { // from class: e.c.a.c.k
                    @Override // p067e.p103c.p104a.p108f.VideoCollectVideoListEditDialog.AbstractC4160d
                    /* renamed from: a */
                    public final void mo9835a(List list) {
                        CreateVideoCollectActivity.this.m21198d(list);
                    }
                });
                DialogUtil.m9457a(this, q0Var);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
