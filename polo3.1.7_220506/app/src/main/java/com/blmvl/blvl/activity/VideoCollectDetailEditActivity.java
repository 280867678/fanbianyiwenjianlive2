package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.VideoCollectDetailEditActivity;
import com.blmvl.blvl.adapter.VideoCollectVideoListAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoCollectBean;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p108f.VideoCollectVideoListEditDialog;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.JumpUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.NumberUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class VideoCollectDetailEditActivity extends AbsActivity implements View.OnClickListener, BaseListViewAdapter.AbstractC0888a<VideoBean> {

    /* renamed from: b */
    public RoundedImageView f871b;

    /* renamed from: c */
    public TextView f872c;

    /* renamed from: d */
    public RoundedImageView f873d;

    /* renamed from: e */
    public TextView f874e;

    /* renamed from: f */
    public CustomTextView f875f;

    /* renamed from: g */
    public TextView f876g;

    /* renamed from: h */
    public LinearLayout f877h;

    /* renamed from: i */
    public RecyclerView f878i;

    /* renamed from: j */
    public VideoCollectVideoListAdapter f879j;

    /* renamed from: k */
    public TextView f880k;

    /* renamed from: l */
    public TextView f881l;

    /* renamed from: m */
    public TextView f882m;

    /* renamed from: n */
    public List<VideoBean> f883n = new ArrayList();

    /* renamed from: o */
    public int f884o;

    /* renamed from: p */
    public ImageView f885p;

    /* renamed from: q */
    public TextView f886q;

    /* renamed from: r */
    public Dialog f887r;

    /* renamed from: s */
    public VideoCollectBean f888s;

    /* renamed from: com.blmvl.blvl.activity.VideoCollectDetailEditActivity$a */
    /* loaded from: classes.dex */
    public class C0690a extends HttpCallback {
        public C0690a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            DialogUtil.m9459a(VideoCollectDetailEditActivity.this.f887r);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(VideoCollectDetailEditActivity.this, str);
            }
            DialogUtil.m9459a(VideoCollectDetailEditActivity.this.f887r);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(VideoCollectDetailEditActivity.this.f887r);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                VideoCollectDetailEditActivity.this.m20735h(str);
                DialogUtil.m9459a(VideoCollectDetailEditActivity.this.f887r);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.VideoCollectDetailEditActivity$b */
    /* loaded from: classes.dex */
    public class C0691b extends HttpCallback {
        public C0691b() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(VideoCollectDetailEditActivity.this, str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            VideoCollectDetailEditActivity videoCollectDetailEditActivity = VideoCollectDetailEditActivity.this;
            videoCollectDetailEditActivity.m20734l(videoCollectDetailEditActivity.f884o);
        }
    }

    /* renamed from: com.blmvl.blvl.activity.VideoCollectDetailEditActivity$c */
    /* loaded from: classes.dex */
    public class C0692c extends HttpCallback {
        public C0692c() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(VideoCollectDetailEditActivity.this, str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            int i;
            super.onSuccess(str, str2, z, z2);
            try {
                String string = JSON.parseObject(str).getString("status");
                int like_count = VideoCollectDetailEditActivity.this.f888s.getInfo().getLike_count();
                if (string.equals("set")) {
                    VideoCollectDetailEditActivity.this.m20732n(1);
                    i = like_count + 1;
                } else {
                    VideoCollectDetailEditActivity.this.m20732n(0);
                    i = like_count - 1;
                }
                VideoCollectDetailEditActivity.this.f888s.getInfo().setLike_count(i);
                VideoCollectDetailEditActivity.this.m20733m(i);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: G */
    public final void m20748G() {
        m21291d(getString(R.string.str_video_collect_detail));
        this.f871b = (RoundedImageView) findViewById(R.id.img_cover);
        this.f872c = (TextView) findViewById(R.id.tv_collect_title);
        this.f873d = (RoundedImageView) findViewById(R.id.img_avatar);
        this.f874e = (TextView) findViewById(R.id.tv_name);
        this.f875f = (CustomTextView) findViewById(R.id.tv_num);
        this.f876g = (TextView) findViewById(R.id.tv_intro);
        this.f877h = (LinearLayout) findViewById(R.id.layout_like_collect);
        this.f877h.setOnClickListener(this);
        this.f878i = (RecyclerView) findViewById(R.id.recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.f878i.setLayoutManager(linearLayoutManager);
        this.f879j = new VideoCollectVideoListAdapter();
        this.f878i.setAdapter(this.f879j);
        this.f879j.setOnItemClickListener(this);
        this.f880k = (TextView) findViewById(R.id.btn_add_video);
        this.f880k.setOnClickListener(this);
        this.f881l = (TextView) findViewById(R.id.btn_remove_video);
        this.f881l.setOnClickListener(this);
        this.f882m = (TextView) findViewById(R.id.btn_adjust_order);
        this.f882m.setOnClickListener(this);
        this.f885p = (ImageView) findViewById(R.id.img_like_tag);
        this.f886q = (TextView) findViewById(R.id.tv_like_hint);
    }

    /* renamed from: N */
    public final void m20747N() {
        HttpUtil.m9668k(this.f884o, new C0692c());
    }

    /* renamed from: d */
    public final void m20736d(List<VideoBean> list) {
        HttpUtil.m9776a(this.f884o, m20737c(list), new C0691b());
    }

    /* renamed from: h */
    public final void m20735h(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.f888s = (VideoCollectBean) JSON.parseObject(str, VideoCollectBean.class);
                if (this.f888s != null) {
                    if (this.f888s.getInfo() != null) {
                        ImgLoader.m9425b(this, this.f888s.getInfo().getImage_url(), this.f871b, R.drawable.bg_square_default);
                        this.f872c.setText(CustomWordUtil.m9462a(this.f888s.getInfo().getTitle()));
                        ImgLoader.m9426b(this, this.f888s.getInfo().getUser().getAvatar_url(), this.f873d);
                        this.f874e.setText(this.f888s.getInfo().getUser().getNickname());
                        m20733m(this.f888s.getInfo().getLike_count());
                        String format = String.format("合集简介：%s", this.f888s.getInfo().getDesp());
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) format);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(-10066330), 5, format.length(), 33);
                        this.f876g.setText(spannableStringBuilder);
                    }
                    if (this.f888s.getList() != null) {
                        this.f883n = this.f888s.getList();
                        this.f879j.refreshAddItems(this.f883n);
                    }
                    m20732n(this.f888s.getInfo().getIs_like());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: l */
    public final void m20734l(int i) {
        DialogUtil.m9457a(this, this.f887r);
        HttpUtil.m9671j(i, new C0690a());
    }

    /* renamed from: m */
    public final void m20733m(int i) {
        this.f875f.setText(String.format("%s人喜欢ㆍ共%s集", NumberUtil.m9067a(i, 1), String.valueOf(this.f888s.getInfo().getVideo_count())));
    }

    /* renamed from: n */
    public final void m20732n(int i) {
        if (i == 1) {
            this.f885p.setImageResource(R.mipmap.ic_collect_liked);
            this.f886q.setText(getResources().getString(R.string.str_liked));
            return;
        }
        this.f885p.setImageResource(R.mipmap.ic_collect_like);
        this.f886q.setText(getResources().getString(R.string.str_like_collect));
    }

    /* renamed from: o */
    public final void m20731o(int i) {
        VideoCollectVideoListEditDialog q0Var = new VideoCollectVideoListEditDialog(this, i, this.f883n);
        q0Var.setOnConfirmListener(new VideoCollectVideoListEditDialog.AbstractC4160d() { // from class: e.c.a.c.p2
            @Override // p067e.p103c.p104a.p108f.VideoCollectVideoListEditDialog.AbstractC4160d
            /* renamed from: a */
            public final void mo9835a(List list) {
                VideoCollectDetailEditActivity.this.m20736d(list);
            }
        });
        DialogUtil.m9457a(this, q0Var);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            if (view.getId() == R.id.btn_add_video) {
                m20731o(1);
            } else if (view.getId() == R.id.btn_remove_video) {
                m20731o(2);
            } else if (view.getId() == R.id.btn_adjust_order) {
                m20731o(3);
            } else if (view.getId() == R.id.layout_like_collect) {
                m20747N();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_video_collect_detail_edit;
    }

    /* renamed from: c */
    public final String m20737c(List<VideoBean> list) {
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
    public static void m20746a(Context context, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("VIDEO_COLLECT_ID", i);
        IntentUtil.m9080a(context, VideoCollectDetailEditActivity.class, bundle);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        this.f884o = getIntent().getExtras().getInt("VIDEO_COLLECT_ID", -1);
        if (this.f884o == -1) {
            finish();
            return;
        }
        m20748G();
        this.f887r = DialogUtil.m9458a(this);
        m20734l(this.f884o);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9802a(View view, VideoBean videoBean, int i) {
        try {
            if (ObjUtil.m9224a(videoBean)) {
                JumpUtil.m9417a().m9414a(this, videoBean.getId());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
