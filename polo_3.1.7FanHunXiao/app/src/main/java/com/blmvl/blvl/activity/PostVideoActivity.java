package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.support.p001v4.media.session.PlaybackStateCompat;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.PostVideoActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.PreUploadDataBean;
import com.blmvl.blvl.bean.UploadVideoBean;
import com.blmvl.blvl.bean.UploadVideoTaskBean;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.event.UpdateVideoEvent;
import com.blmvl.blvl.event.VideoMakerApplySuccessEvent;
import com.blmvl.blvl.service.UploadService;
import com.comod.baselib.view.tag.FlowLayout;
import com.comod.baselib.view.tag.TagFlowLayout;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.makeramen.roundedimageview.RoundedImageView;
import com.slzhibo.library.p018ui.view.widget.luban.Checker;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.Config;
import p067e.p103c.p104a.p108f.SelectTagsDialog;
import p067e.p103c.p104a.p108f.UploadLimitDialog;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p112j.UploadManager;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.SpUtil;
import p067e.p130f.p131a.p135d.C4327q;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.PictureUtils;
import p067e.p130f.p131a.p135d.ProcessResultUtil;
import p067e.p130f.p131a.p135d.ScreenUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p130f.p131a.p136e.p147g.TagAdapter;
import p522h.p523a.p524a.EventBus;
import p522h.p523a.p524a.Subscribe;

/* loaded from: classes.dex */
public class PostVideoActivity extends AbsActivity implements View.OnClickListener {

    /* renamed from: A */
    public long f634A;

    /* renamed from: B */
    public long f635B;

    /* renamed from: C */
    public LinearLayout f636C;

    /* renamed from: D */
    public TextView f637D;

    /* renamed from: E */
    public TextView f638E;

    /* renamed from: F */
    public TextView f639F;

    /* renamed from: G */
    public FrameLayout f640G;

    /* renamed from: H */
    public FrameLayout f641H;

    /* renamed from: b */
    public RoundedImageView f644b;

    /* renamed from: c */
    public TextView f645c;

    /* renamed from: d */
    public LinearLayout f646d;

    /* renamed from: e */
    public RoundedImageView f647e;

    /* renamed from: f */
    public TextView f648f;

    /* renamed from: g */
    public LinearLayout f649g;

    /* renamed from: h */
    public EditText f650h;

    /* renamed from: i */
    public EditText f651i;

    /* renamed from: j */
    public TagFlowLayout f652j;

    /* renamed from: k */
    public CheckBox f653k;

    /* renamed from: l */
    public TextView f654l;

    /* renamed from: m */
    public LinearLayout f655m;

    /* renamed from: n */
    public TextView f656n;

    /* renamed from: o */
    public TextView f657o;

    /* renamed from: p */
    public TextView f658p;

    /* renamed from: q */
    public ProcessResultUtil f659q;

    /* renamed from: r */
    public String f660r;

    /* renamed from: s */
    public String f661s;

    /* renamed from: t */
    public ImageView f662t;

    /* renamed from: u */
    public ImageView f663u;

    /* renamed from: v */
    public UploadVideoBean f664v;

    /* renamed from: y */
    public PreUploadDataBean f667y;

    /* renamed from: z */
    public LinearLayout f668z;

    /* renamed from: w */
    public String f665w = "";

    /* renamed from: x */
    public boolean f666x = false;

    /* renamed from: I */
    public Runnable f642I = new Runnable() { // from class: e.c.a.c.b
        @Override // java.lang.Runnable
        public final void run() {
            PostVideoActivity.this.m20993U();
        }
    };

    /* renamed from: J */
    public Runnable f643J = new Runnable() { // from class: e.c.a.c.c
        @Override // java.lang.Runnable
        public final void run() {
            PostVideoActivity.this.m20976e0();
        }
    };

    /* renamed from: com.blmvl.blvl.activity.PostVideoActivity$a */
    /* loaded from: classes.dex */
    public class C0648a extends HttpCallback {

        /* renamed from: com.blmvl.blvl.activity.PostVideoActivity$a$a */
        /* loaded from: classes.dex */
        public class C0649a implements UploadLimitDialog.AbstractC4151c {
            public C0649a() {
            }

            @Override // p067e.p103c.p104a.p108f.UploadLimitDialog.AbstractC4151c
            /* renamed from: a */
            public void mo9878a() {
                PostVideoActivity.this.finish();
            }

            @Override // p067e.p103c.p104a.p108f.UploadLimitDialog.AbstractC4151c
            /* renamed from: b */
            public void mo9877b() {
                IntentUtil.m9081a(PostVideoActivity.this, BecomeVideoMakerActivity.class);
                PostVideoActivity.this.finish();
            }
        }

        public C0648a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            PostVideoActivity.this.finish();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(PostVideoActivity.this, str);
            }
            PostVideoActivity.this.finish();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            PostVideoActivity.this.finish();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str)) {
                    PostVideoActivity.this.f667y = (PreUploadDataBean) JSON.parseObject(str, PreUploadDataBean.class);
                    if (PostVideoActivity.this.f667y != null) {
                        PostVideoActivity.this.f651i.setHint(String.format("最高%s%s，不設置或者0為免費", String.valueOf(PostVideoActivity.this.f667y.getPrice_max()), "鑽石"));
                        String price_text = PostVideoActivity.this.f667y.getPrice_text();
                        if (!TextUtils.isEmpty(price_text)) {
                            int indexOf = price_text.indexOf("#txt#");
                            String price_strong = PostVideoActivity.this.f667y.getPrice_strong();
                            if (!TextUtils.isEmpty(price_strong)) {
                                String replaceAll = price_text.replaceAll("#txt#", price_strong);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                spannableStringBuilder.append((CharSequence) replaceAll);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(-206539), indexOf, price_strong.length() + indexOf, 33);
                                PostVideoActivity.this.f637D.setText(spannableStringBuilder);
                            } else {
                                PostVideoActivity.this.f637D.setVisibility(8);
                            }
                        } else {
                            PostVideoActivity.this.f637D.setVisibility(8);
                        }
                        if (PostVideoActivity.this.f667y.getNew_rule() != null && PostVideoActivity.this.f667y.getNew_rule().getCan_release() != 1 && !TextUtils.isEmpty(PostVideoActivity.this.f667y.getNew_rule().getMsg_tips())) {
                            DialogUtil.m9457a(PostVideoActivity.this, new UploadLimitDialog(PostVideoActivity.this, PostVideoActivity.this.f667y.getNew_rule().getMsg_tips(), new C0649a()));
                            return;
                        }
                        return;
                    }
                    PostVideoActivity.this.finish();
                    return;
                }
                PostVideoActivity.this.finish();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.PostVideoActivity$b */
    /* loaded from: classes.dex */
    public class C0650b extends TagAdapter<String> {
        public C0650b(List list) {
            super(list);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public View mo9012a(FlowLayout flowLayout, int i, String str) {
            TextView textView = (TextView) LayoutInflater.from(PostVideoActivity.this).inflate(R.layout.item_tag_selected, (ViewGroup) PostVideoActivity.this.f652j, false);
            textView.setText(String.format("# %s", str));
            return textView;
        }
    }

    /* renamed from: com.blmvl.blvl.activity.PostVideoActivity$c */
    /* loaded from: classes.dex */
    public class C0651c implements DialogUtil.AbstractC4242b {
        public C0651c() {
        }

        @Override // p067e.p103c.p104a.p113k.DialogUtil.AbstractC4244d
        /* renamed from: a */
        public void mo9437a(Dialog dialog, String str) {
            PostVideoActivity.this.m20974f0();
        }

        @Override // p067e.p103c.p104a.p113k.DialogUtil.AbstractC4242b
        /* renamed from: b */
        public void mo9439b() {
            PostVideoActivity postVideoActivity = PostVideoActivity.this;
            SelectVideoCoverActivity.m20885a(postVideoActivity, postVideoActivity.f661s);
        }
    }

    /* renamed from: G */
    public final void m20997G() {
        try {
            if (!TextUtils.isEmpty(this.f661s)) {
                DialogUtil.m9454a(this, getString(R.string.please_choose_how_set_cover), getString(R.string.choose_from_video), getString(R.string.select_from_album), new C0651c());
            } else {
                m20974f0();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: N */
    public final void m20996N() {
        this.f659q.m9218a(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA", "android.permission.RECORD_AUDIO", "android.permission.READ_PHONE_STATE"}, this.f642I);
    }

    /* renamed from: Q */
    public final void m20995Q() {
        HttpUtil.m9658n(new C0648a());
    }

    /* renamed from: R */
    public final void m20994R() {
        try {
            this.f644b = (RoundedImageView) findViewById(R.id.img_video);
            this.f645c = (TextView) findViewById(R.id.tv_upload_video);
            this.f646d = (LinearLayout) findViewById(R.id.layout_upload_video);
            this.f647e = (RoundedImageView) findViewById(R.id.img_cover);
            this.f648f = (TextView) findViewById(R.id.tv_add_cover);
            this.f649g = (LinearLayout) findViewById(R.id.layout_add_cover);
            this.f650h = (EditText) findViewById(R.id.et_title);
            this.f651i = (EditText) findViewById(R.id.et_price);
            this.f637D = (TextView) findViewById(R.id.tv_price_hint);
            this.f652j = (TagFlowLayout) findViewById(R.id.layout_tags);
            this.f653k = (CheckBox) findViewById(R.id.cb_agree);
            this.f654l = (TextView) findViewById(R.id.tv_upload_rule);
            this.f655m = (LinearLayout) findViewById(R.id.btn_post_video);
            this.f656n = (TextView) findViewById(R.id.tv_upload_video_hint_1);
            this.f657o = (TextView) findViewById(R.id.tv_upload_video_hint_2);
            this.f658p = (TextView) findViewById(R.id.tv_upload_cover_hint_1);
            this.f646d.setOnClickListener(this);
            this.f649g.setOnClickListener(this);
            this.f655m.setOnClickListener(this);
            this.f654l.setOnClickListener(this);
            this.f653k.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: e.c.a.c.n0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    PostVideoActivity.this.m20989a(compoundButton, z);
                }
            });
            this.f662t = (ImageView) findViewById(R.id.img_video_add);
            this.f663u = (ImageView) findViewById(R.id.img_img_add);
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout_price);
            this.f668z = (LinearLayout) findViewById(R.id.layout_tag);
            this.f668z.setOnClickListener(this);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "請同意並遵守《菠蘿直播上傳規範》");
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-206539), 6, 16, 33);
            this.f654l.setText(spannableStringBuilder);
            String string = getString(R.string.str_upload_video_hint_1);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) string);
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-206539), 5, string.length(), 33);
            this.f656n.setText(spannableStringBuilder2);
            String string2 = getString(R.string.str_upload_video_hint_2);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) string2);
            spannableStringBuilder3.setSpan(new ForegroundColorSpan(-206539), 5, 10, 33);
            this.f657o.setText(spannableStringBuilder3);
            String string3 = getString(R.string.str_upload_video_hint_3);
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
            spannableStringBuilder4.append((CharSequence) string3);
            spannableStringBuilder4.setSpan(new ForegroundColorSpan(-206539), 3, 7, 33);
            this.f658p.setText(spannableStringBuilder4);
            this.f636C = (LinearLayout) findViewById(R.id.layout_become_video_maker);
            this.f638E = (TextView) findViewById(R.id.tv_mul);
            this.f639F = (TextView) findViewById(R.id.tv_level);
            UserBean user = AppUser.getInstance().getUser();
            if (user != null) {
                this.f636C.setVisibility(0);
                final int auth_status = user.getAuth_status();
                if (auth_status == 4) {
                    this.f638E.setText(String.format("您好，%s", user.getNickname()));
                    this.f639F.setText(String.format("UP主等級LV%s", Integer.valueOf(user.getAuth_level())));
                } else {
                    this.f638E.setText("成為菠蘿UP主，流量更多分成更高");
                    this.f639F.setText("");
                }
                this.f636C.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.o0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PostVideoActivity.this.m20991a(auth_status, view);
                    }
                });
            } else {
                this.f636C.setVisibility(8);
            }
            this.f640G = (FrameLayout) findViewById(R.id.layout_video);
            this.f640G.setOnClickListener(this);
            this.f641H = (FrameLayout) findViewById(R.id.layout_cover);
            int b = (ScreenUtil.m9202b(this) - DpUtil.m9101a(this, 36)) / 2;
            ViewGroup.LayoutParams layoutParams = this.f640G.getLayoutParams();
            layoutParams.width = b;
            int i = b * 9;
            layoutParams.height = i / 16;
            this.f640G.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.f641H.getLayoutParams();
            layoutParams2.width = b;
            layoutParams2.height = i / 16;
            this.f641H.setLayoutParams(layoutParams2);
            m20995Q();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: U */
    public final void m20993U() {
        PictureSelector.create(this).openGallery(PictureMimeType.ofVideo()).theme(2131821110).maxSelectNum(1).minSelectNum(1).imageSpanCount(4).selectionMode(1).previewImage(true).previewVideo(true).isCamera(true).isZoomAnim(true).enableCrop(true).compress(true).synOrAsy(true).isGif(true).freeStyleCropEnabled(true).circleDimmedLayer(false).showCropFrame(false).showCropGrid(false).minimumCompressSize(100).videoMinSecond(10).forResult(1001);
    }

    /* renamed from: V */
    public final void m20992V() {
        try {
            if (this.f667y == null || this.f667y.getRule() == null || this.f667y.getRule().getStatus() == 1) {
                if (TextUtils.isEmpty(this.f661s)) {
                    ToastUtil.m9105a(this, getString(R.string.str_add_video_hint));
                } else if (this.f634A > 100) {
                    ToastUtil.m9105a(this, getString(R.string.str_video_too_big_hint));
                } else if (TextUtils.isEmpty(this.f660r)) {
                    ToastUtil.m9105a(this, getString(R.string.str_add_cover_hint));
                } else {
                    String obj = this.f650h.getText().toString();
                    if (TextUtils.isEmpty(obj)) {
                        ToastUtil.m9105a(this, getString(R.string.str_add_title_hint));
                    } else if (obj.length() < 6) {
                        ToastUtil.m9105a(this, getString(R.string.str_add_more_title_hint));
                    } else {
                        String obj2 = this.f651i.getText().toString();
                        int i = 0;
                        if (!TextUtils.isEmpty(obj2) && this.f667y != null) {
                            if (Integer.parseInt(obj2) > 0 && this.f667y.getIs_fee() != 1) {
                                ToastUtil.m9105a(this, String.format("您暫時還不能發布%s視頻～", "鑽石"));
                                return;
                            } else if (Integer.parseInt(obj2) > this.f667y.getPrice_max()) {
                                ToastUtil.m9105a(this, getString(R.string.str_price_set_too_high_hint));
                                return;
                            } else {
                                i = Integer.parseInt(obj2);
                            }
                        }
                        if (TextUtils.isEmpty(this.f665w)) {
                            ToastUtil.m9105a(this, getString(R.string.please_choose_right_label));
                        } else if (!this.f666x) {
                            ToastUtil.m9105a(this, getString(R.string.please_read_agree_upload_rules));
                        } else {
                            this.f664v.title = obj;
                            this.f664v.tags = this.f665w;
                            this.f664v.coins = i;
                            DialogUtil.m9456a(this, getResources().getString(R.string.str_uploading));
                            UploadVideoTaskBean uploadVideoTaskBean = new UploadVideoTaskBean();
                            long currentTimeMillis = System.currentTimeMillis();
                            uploadVideoTaskBean.setTaskId(currentTimeMillis);
                            uploadVideoTaskBean.setAddTime(currentTimeMillis);
                            uploadVideoTaskBean.setLocalCoverUrl(this.f660r);
                            uploadVideoTaskBean.setLocalVideoUrl(this.f661s);
                            uploadVideoTaskBean.setTitle(this.f664v.title);
                            uploadVideoTaskBean.setTags(this.f664v.tags);
                            uploadVideoTaskBean.setVideoPrice(this.f664v.coins);
                            uploadVideoTaskBean.setCoverHeight(this.f664v.thumbHeight);
                            uploadVideoTaskBean.setCoverWidth(this.f664v.thumbWidth);
                            uploadVideoTaskBean.setUserId(SpUtil.m9573D().m9535i());
                            uploadVideoTaskBean.setDuration(this.f635B);
                            UploadManager a = UploadService.m20178a();
                            if (a == null) {
                                startService(new Intent(this, UploadService.class));
                                return;
                            }
                            a.m9628a(uploadVideoTaskBean);
                            ToastUtil.m9103b(this, getString(R.string.str_upload_task_executed));
                            UploadManageActivity.m20787a(this);
                            finish();
                        }
                    }
                }
            } else if (!TextUtils.isEmpty(this.f667y.getRule().getMsg())) {
                ToastUtil.m9105a(this, this.f667y.getRule().getMsg());
            } else {
                ToastUtil.m9105a(this, getString(R.string.str_unable_upload_video_hint));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a0 */
    public final void m20986a0() {
        ImgLoader.m9423c(this, this.f660r, this.f647e);
        m20983b0();
    }

    /* renamed from: b0 */
    public final void m20983b0() {
        try {
            if (!TextUtils.isEmpty(this.f660r)) {
                this.f663u.setImageResource(R.mipmap.ic_plus_white);
                this.f648f.setTextColor(getResources().getColor(R.color.white));
                this.f648f.setText(getResources().getString(R.string.str_replace_cover));
                this.f649g.setBackgroundResource(R.drawable.bg_rectangle_color_80000_corner_5);
            } else {
                this.f663u.setImageResource(R.mipmap.ic_plus_black);
                this.f648f.setTextColor(getResources().getColor(R.color.primary_text_color));
                this.f648f.setText(getResources().getString(R.string.str_add_cover));
                this.f649g.setBackgroundColor(getResources().getColor(R.color.transparent));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c0 */
    public final void m20980c0() {
        try {
            if (!TextUtils.isEmpty(this.f661s)) {
                this.f662t.setImageResource(R.mipmap.ic_plus_white);
                this.f645c.setTextColor(getResources().getColor(R.color.white));
                this.f645c.setText(getResources().getString(R.string.str_replace_video));
                this.f646d.setBackgroundResource(R.drawable.bg_rectangle_color_80000_corner_5);
            } else {
                this.f662t.setImageResource(R.mipmap.ic_plus_black);
                this.f645c.setTextColor(getResources().getColor(R.color.primary_text_color));
                this.f645c.setText(getResources().getString(R.string.str_upload_video));
                this.f646d.setBackgroundColor(getResources().getColor(R.color.transparent));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: d0 */
    public final void m20978d0() {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(this, Uri.parse(this.f661s));
            Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime();
            if (frameAtTime != null) {
                String a = PictureUtils.m9221a(frameAtTime, Config.f12188i, System.currentTimeMillis() + "_0" + Checker.JPEG);
                if (!frameAtTime.isRecycled()) {
                    frameAtTime.recycle();
                }
                String str = System.currentTimeMillis() + Checker.JPEG;
                C4327q.m9086a(a, Config.f12189j, str);
                ImgLoader.m9423c(this, Config.f12189j + "/" + str, this.f644b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: e0 */
    public final void m20976e0() {
        PictureSelector.create(this).openGallery(PictureMimeType.ofImage()).maxSelectNum(1).minSelectNum(1).imageSpanCount(4).selectionMode(1).previewImage(true).previewVideo(true).isCamera(true).isZoomAnim(true).enableCrop(true).compress(true).synOrAsy(true).isGif(false).freeStyleCropEnabled(true).circleDimmedLayer(false).showCropFrame(true).showCropGrid(true).minimumCompressSize(100).forResult(1002);
    }

    /* renamed from: f0 */
    public final void m20974f0() {
        this.f659q.m9218a(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA", "android.permission.READ_PHONE_STATE"}, this.f643J);
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 != -1) {
            return;
        }
        if (i == 1001) {
            try {
                List<LocalMedia> obtainMultipleResult = PictureSelector.obtainMultipleResult(intent);
                if (obtainMultipleResult.size() != 0) {
                    this.f661s = obtainMultipleResult.get(0).getPath();
                    this.f634A = obtainMultipleResult.get(0).getDuration() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                    this.f635B = obtainMultipleResult.get(0).getDuration();
                    m20978d0();
                    m20980c0();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (i == 1002) {
            try {
                List<LocalMedia> obtainMultipleResult2 = PictureSelector.obtainMultipleResult(intent);
                this.f660r = obtainMultipleResult2.get(0).getCutPath();
                this.f664v.thumbWidth = obtainMultipleResult2.get(0).getWidth();
                this.f664v.thumbHeight = obtainMultipleResult2.get(0).getHeight();
                m20986a0();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.layout_upload_video) {
            m20996N();
        } else if (view.getId() == R.id.layout_add_cover) {
            m20997G();
        } else if (view.getId() == R.id.btn_post_video) {
            m20992V();
        } else if (view.getId() == R.id.layout_tag) {
            try {
                if (this.f667y != null && this.f667y.getTags() != null && !this.f667y.getTags().isEmpty()) {
                    SelectTagsDialog k0Var = new SelectTagsDialog(this, this.f667y.getTags());
                    k0Var.setConfirmListener(new SelectTagsDialog.AbstractC4140b() { // from class: e.c.a.c.m0
                        @Override // p067e.p103c.p104a.p108f.SelectTagsDialog.AbstractC4140b
                        /* renamed from: a */
                        public final void mo9903a(List list, String str) {
                            PostVideoActivity.this.m20984b(list, str);
                        }
                    });
                    DialogUtil.m9457a(this, k0Var);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (view.getId() == R.id.tv_upload_rule) {
            try {
                if (this.f667y != null && !TextUtils.isEmpty(this.f667y.getRule_text())) {
                    PlainTextActivity.m20998a(this, this.f667y.getRule_text(), getString(R.string.str_upload_rule));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else if (view.getId() == R.id.layout_video && !TextUtils.isEmpty(this.f661s)) {
            VideoSimplePlayActivity.m20653a(this, this.f661s);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onCoverInfoChangeEvent(UpdateVideoEvent updateVideoEvent) {
        this.f660r = updateVideoEvent.thumbUrl;
        UploadVideoBean uploadVideoBean = this.f664v;
        uploadVideoBean.thumbWidth = updateVideoEvent.width;
        uploadVideoBean.thumbHeight = updateVideoEvent.height;
        m20986a0();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onVideoMakerApplySuccessEvent(VideoMakerApplySuccessEvent videoMakerApplySuccessEvent) {
        finish();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_post_video;
    }

    /* renamed from: b */
    public /* synthetic */ void m20984b(List list, String str) {
        m20981c(list);
        this.f665w = str;
    }

    /* renamed from: c */
    public final void m20981c(List<String> list) {
        if (list != null && !list.isEmpty()) {
            this.f652j.setAdapter(new C0650b(list));
        }
    }

    /* renamed from: a */
    public static void m20990a(Context context) {
        context.startActivity(new Intent(context, PostVideoActivity.class));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        try {
            m21291d(getString(R.string.str_post_video));
            EventBus.m309d().m310c(this);
            this.f664v = new UploadVideoBean();
            m20994R();
            m20983b0();
            m20980c0();
            this.f659q = new ProcessResultUtil(this);
            LogUtil.m9410a("BL_POST_VIDEO_PAGE");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m20989a(CompoundButton compoundButton, boolean z) {
        this.f666x = z;
    }

    /* renamed from: a */
    public /* synthetic */ void m20991a(int i, View view) {
        if (i == 4) {
            IntentUtil.m9081a(this, VideoMakerHomePageActivity.class);
        } else if (i == 0 || i == 2) {
            IntentUtil.m9081a(this, BecomeVideoMakerActivity.class);
        } else if (i == 1 || i == 3) {
            IntentUtil.m9081a(this, VideoMakerApplySubmitResultActivity.class);
        }
    }
}
