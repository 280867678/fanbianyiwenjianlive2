package com.blmvl.blvl.activity;

import android.os.Bundle;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.VideoMakerRuleAdapter;
import com.blmvl.blvl.bean.VideoMakerHomePageBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p135d.RecyclerViewUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p248k.p249a.ImmersionBar;

/* loaded from: classes.dex */
public class VideoMakerHomePageActivity extends AbsActivity {

    /* renamed from: b */
    public LinearLayout f950b;

    /* renamed from: c */
    public RoundedImageView f951c;

    /* renamed from: d */
    public TextView f952d;

    /* renamed from: e */
    public CustomTextView f953e;

    /* renamed from: f */
    public CustomTextView f954f;

    /* renamed from: g */
    public RecyclerView f955g;

    /* renamed from: h */
    public TextView f956h;

    /* renamed from: i */
    public VideoMakerRuleAdapter f957i;

    /* renamed from: j */
    public TextView f958j;

    /* renamed from: k */
    public LinearLayout f959k;

    /* renamed from: com.blmvl.blvl.activity.VideoMakerHomePageActivity$a */
    /* loaded from: classes.dex */
    public class C0701a extends HttpCallback {
        public C0701a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(VideoMakerHomePageActivity.this, str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str)) {
                    VideoMakerHomePageActivity.this.m20655a((VideoMakerHomePageBean) JSON.parseObject(str, VideoMakerHomePageBean.class));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.VideoMakerHomePageActivity$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0702b implements View.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ VideoMakerHomePageBean f961b;

        public View$OnClickListenerC0702b(VideoMakerHomePageBean videoMakerHomePageBean) {
            this.f961b = videoMakerHomePageBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlainTextActivity.m20998a(VideoMakerHomePageActivity.this, this.f961b.getWarn_tips_detail(), this.f961b.getWarn_tips());
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20620B() {
        super.mo20620B();
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5070c(false);
        b.m5072c(R.color.white);
        b.m5045w();
    }

    /* renamed from: G */
    public final void m20658G() {
        HttpUtil.m9639x(new C0701a());
    }

    /* renamed from: N */
    public final void m20657N() {
        this.f950b = (LinearLayout) findViewById(R.id.layout_violation_notice);
        this.f950b.setVisibility(8);
        this.f951c = (RoundedImageView) findViewById(R.id.img_avatar);
        this.f952d = (TextView) findViewById(R.id.tv_name);
        this.f953e = (CustomTextView) findViewById(R.id.tv_cur_rate);
        this.f954f = (CustomTextView) findViewById(R.id.tv_next_rate);
        this.f955g = (RecyclerView) findViewById(R.id.recyclerView);
        this.f955g.setLayoutManager(RecyclerViewUtil.m9212a(this));
        this.f957i = new VideoMakerRuleAdapter();
        this.f955g.setAdapter(this.f957i);
        this.f956h = (TextView) findViewById(R.id.tv_warn_tips);
        this.f956h.setText("UP主違規處罰公告");
        this.f958j = (TextView) findViewById(R.id.tv_video_maker_level);
        this.f959k = (LinearLayout) findViewById(R.id.layout_video_maker_level);
        this.f959k.setVisibility(8);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_video_maker_home_page;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21290i(R.mipmap.ic_back_white);
        m21294C();
        m20657N();
        m20658G();
    }

    /* renamed from: a */
    public final void m20655a(VideoMakerHomePageBean videoMakerHomePageBean) {
        try {
            ImgLoader.m9426b(this, videoMakerHomePageBean.getAvatar_url(), this.f951c);
            this.f952d.setText(CustomWordUtil.m9462a(videoMakerHomePageBean.getNickname()));
            this.f953e.setText(CustomWordUtil.m9462a(videoMakerHomePageBean.getAuth_rate()));
            this.f954f.setText(CustomWordUtil.m9462a(videoMakerHomePageBean.getNext_rate()));
            if (!TextUtils.isEmpty(videoMakerHomePageBean.getWarn_tips())) {
                this.f950b.setVisibility(0);
                this.f956h.setText(videoMakerHomePageBean.getWarn_tips());
                if (!TextUtils.isEmpty(videoMakerHomePageBean.getWarn_tips_detail())) {
                    this.f950b.setOnClickListener(new View$OnClickListenerC0702b(videoMakerHomePageBean));
                }
            }
            if (videoMakerHomePageBean.getAuth_level() > 0) {
                this.f959k.setVisibility(0);
                this.f958j.setText(String.format("UP主等級LV%s", String.valueOf(videoMakerHomePageBean.getAuth_level())));
            } else {
                this.f959k.setVisibility(8);
            }
            this.f957i.refreshAddItems(videoMakerHomePageBean.getRate_rule());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
