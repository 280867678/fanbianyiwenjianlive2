package com.wasai.apk.p426a;

import android.content.Intent;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActiveCommentActivity;
import com.wasai.apk.activity.ActorUserInfoActivity;
import com.wasai.apk.activity.ActorVideoPlayActivity;
import com.wasai.apk.activity.PhotoActivity;
import com.wasai.apk.activity.PhotoViewActivity;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ActiveBean;
import com.wasai.apk.bean.ActiveFileBean;
import com.wasai.apk.p426a.ActiveImagesRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.TimeUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.view.ExpandTextView;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* renamed from: com.wasai.apk.a.ay */
/* loaded from: classes2.dex */
public class UserActiveRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19615a;

    /* renamed from: b */
    private List<ActiveBean<ActiveFileBean>> f19616b = new ArrayList();

    public UserActiveRecyclerAdapter(BaseActivity baseActivity) {
        this.f19615a = baseActivity;
    }

    /* renamed from: a */
    public void m4941a(List<ActiveBean<ActiveFileBean>> list) {
        for (ActiveBean<ActiveFileBean> activeBean : list) {
            for (ActiveFileBean activeFileBean : activeBean.dynamicFiles) {
                if (activeFileBean.t_gold > 0) {
                    activeFileBean.t_gold = 0;
                }
            }
        }
        this.f19616b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4688a(LayoutInflater.from(this.f19615a).inflate(R.layout.item_user_active_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, final int i) {
        final ActiveBean<ActiveFileBean> activeBean = this.f19616b.get(i);
        final C4688a aVar = (C4688a) xVar;
        if (activeBean != null) {
            String str = activeBean.t_handImg;
            if (!TextUtils.isEmpty(str)) {
                ImageLoadHelper.m4391b(this.f19615a, str, aVar.f19650a, DevicesUtil.m3873a(this.f19615a, 40.0f), DevicesUtil.m3873a(this.f19615a, 40.0f));
            } else {
                aVar.f19650a.setImageResource(R.drawable.default_head_img);
            }
            String str2 = activeBean.t_nickName;
            if (!TextUtils.isEmpty(str2)) {
                aVar.f19651b.setText(str2);
            }
            long j = activeBean.t_create_time;
            if (j > 0) {
                aVar.f19653d.setText(TimeUtil.m3826a(j));
                aVar.f19653d.setVisibility(0);
            } else {
                aVar.f19653d.setVisibility(8);
            }
            if (!TextUtils.isEmpty(activeBean.t_address)) {
                aVar.f19674y.setText(activeBean.t_address);
                aVar.f19674y.setVisibility(0);
            } else {
                aVar.f19674y.setVisibility(8);
            }
            aVar.f19669t.setText(String.valueOf(activeBean.praiseCount));
            if (activeBean.isPraise == 1) {
                aVar.f19668s.setSelected(true);
            } else {
                aVar.f19668s.setSelected(false);
            }
            aVar.f19672w.setText(String.valueOf(activeBean.commentCount));
            m4945a(aVar, activeBean);
            aVar.f19670u.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ay.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (activeBean.dynamicId > 0) {
                        Intent intent = new Intent(UserActiveRecyclerAdapter.this.f19615a, ActiveCommentActivity.class);
                        intent.putExtra("active_id", activeBean.dynamicId);
                        intent.putExtra("actor_id", activeBean.t_id);
                        intent.putExtra("comment_number", activeBean.commentCount);
                        UserActiveRecyclerAdapter.this.f19615a.startActivity(intent);
                    }
                }
            });
            aVar.f19667r.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ay.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (activeBean.dynamicId > 0 && !aVar.f19668s.isSelected()) {
                        UserActiveRecyclerAdapter.this.m4946a(aVar.f19669t, aVar.f19668s, activeBean.dynamicId);
                    }
                }
            });
            aVar.f19650a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ay.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ActorUserInfoActivity.start(UserActiveRecyclerAdapter.this.f19615a, activeBean.t_id);
                }
            });
            aVar.f19649D.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ay.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    UserActiveRecyclerAdapter.this.f19615a.showLoadingDialog();
                    UserActiveRecyclerAdapter.this.m4947a(i, activeBean.dynamicId);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4947a(final int i, int i2) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", this.f19615a.getUserId());
        hashMap.put("dynamicId", String.valueOf(i2));
        OkHttpUtils.m387e().m380a(ChatApi.f21843bL).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.a.ay.8
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i3) {
                UserActiveRecyclerAdapter.this.f19615a.dismissLoadingDialog();
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(UserActiveRecyclerAdapter.this.f19615a, (int) R.string.delete_fail);
                    return;
                }
                ToastUtil.m3822a(UserActiveRecyclerAdapter.this.f19615a, (int) R.string.delete_success);
                if (UserActiveRecyclerAdapter.this.f19616b != null && UserActiveRecyclerAdapter.this.f19616b.size() > i) {
                    UserActiveRecyclerAdapter.this.f19616b.remove(i);
                    UserActiveRecyclerAdapter.this.notifyDataSetChanged();
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i3) {
                super.onError(eVar, exc, i3);
                ToastUtil.m3822a(UserActiveRecyclerAdapter.this.f19615a, (int) R.string.delete_fail);
                UserActiveRecyclerAdapter.this.f19615a.dismissLoadingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4946a(final TextView textView, final ImageView imageView, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", this.f19615a.getUserId());
        hashMap.put("dynamicId", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21833bB).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.a.ay.9
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    imageView.setSelected(true);
                    textView.setText(String.valueOf(Integer.parseInt(textView.getText().toString().trim()) + 1));
                    ToastUtil.m3822a(UserActiveRecyclerAdapter.this.f19615a, (int) R.string.heart_success);
                }
            }
        });
    }

    /* renamed from: a */
    private void m4945a(final C4688a aVar, final ActiveBean<ActiveFileBean> activeBean) {
        String str;
        String str2 = activeBean.t_content;
        if (!TextUtils.isEmpty(str2)) {
            aVar.f19675z.setVisibility(0);
            aVar.f19647B.m3658a(str2, false, new ExpandTextView.AbstractC6097a() { // from class: com.wasai.apk.a.ay.10
                @Override // com.wasai.apk.view.ExpandTextView.AbstractC6097a
                /* renamed from: a */
                public void mo3657a() {
                    aVar.f19646A.setVisibility(0);
                    aVar.f19646A.setText(UserActiveRecyclerAdapter.this.f19615a.getResources().getString(R.string.collapse));
                }

                @Override // com.wasai.apk.view.ExpandTextView.AbstractC6097a
                /* renamed from: b */
                public void mo3656b() {
                    aVar.f19646A.setVisibility(0);
                    aVar.f19646A.setText(UserActiveRecyclerAdapter.this.f19615a.getResources().getString(R.string.see_all));
                }

                @Override // com.wasai.apk.view.ExpandTextView.AbstractC6097a
                /* renamed from: c */
                public void mo3655c() {
                    aVar.f19646A.setVisibility(8);
                }
            });
            aVar.f19646A.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ay.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (aVar.f19646A.getText().toString().trim().equals(UserActiveRecyclerAdapter.this.f19615a.getResources().getString(R.string.see_all))) {
                        aVar.f19647B.setChanged(true);
                        aVar.f19646A.setText(UserActiveRecyclerAdapter.this.f19615a.getResources().getString(R.string.collapse));
                        return;
                    }
                    aVar.f19647B.setChanged(false);
                    aVar.f19646A.setText(UserActiveRecyclerAdapter.this.f19615a.getResources().getString(R.string.see_all));
                }
            });
        } else {
            aVar.f19675z.setVisibility(8);
        }
        final List<ActiveFileBean> list = activeBean.dynamicFiles;
        if (list == null || list.size() <= 0) {
            aVar.f19655f.setVisibility(8);
            return;
        }
        aVar.f19655f.setVisibility(0);
        if (list.size() == 1) {
            final ActiveFileBean activeFileBean = list.get(0);
            aVar.f19657h.setVisibility(0);
            aVar.f19659j.setVisibility(8);
            aVar.f19666q.setVisibility(8);
            int a = DevicesUtil.m3873a(this.f19615a, 180.0f);
            int a2 = DevicesUtil.m3873a(this.f19615a, 240.0f);
            if (activeFileBean.t_file_type == 1) {
                str = activeFileBean.t_cover_img_url;
            } else {
                str = activeFileBean.t_file_url;
            }
            if (!TextUtils.isEmpty(str)) {
                aVar.f19656g.setVisibility(8);
                ImageLoadHelper.m4395a(this.f19615a, str, aVar.f19658i, a, a2);
            } else {
                aVar.f19657h.setVisibility(8);
            }
            if (TextUtils.isEmpty(activeFileBean.t_video_time) || activeFileBean.t_file_type != 1) {
                aVar.f19648C.setVisibility(8);
            } else {
                aVar.f19648C.setVisibility(0);
                aVar.f19648C.setText(activeFileBean.t_video_time);
            }
            aVar.f19657h.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ay.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (activeFileBean.t_file_type == 1) {
                        ActorVideoPlayActivity.start(UserActiveRecyclerAdapter.this.f19615a, activeBean.t_id, activeFileBean.t_file_url);
                        return;
                    }
                    Intent intent = new Intent(UserActiveRecyclerAdapter.this.f19615a, PhotoActivity.class);
                    intent.putExtra("image_url", activeFileBean.t_file_url);
                    UserActiveRecyclerAdapter.this.f19615a.startActivity(intent);
                }
            });
        } else if (list.size() == 2) {
            aVar.f19657h.setVisibility(8);
            aVar.f19659j.setVisibility(0);
            aVar.f19666q.setVisibility(8);
            ActiveFileBean activeFileBean2 = list.get(0);
            int a3 = DevicesUtil.m3873a(this.f19615a, 126.0f);
            int a4 = DevicesUtil.m3873a(this.f19615a, 135.0f);
            if (!TextUtils.isEmpty(activeFileBean2.t_file_url)) {
                aVar.f19661l.setVisibility(0);
                aVar.f19662m.setVisibility(8);
                ImageLoadHelper.m4395a(this.f19615a, activeFileBean2.t_file_url, aVar.f19661l, a3, a4);
            } else {
                aVar.f19662m.setVisibility(8);
                aVar.f19661l.setVisibility(8);
            }
            ActiveFileBean activeFileBean3 = list.get(1);
            if (!TextUtils.isEmpty(activeFileBean3.t_file_url)) {
                aVar.f19664o.setVisibility(0);
                aVar.f19665p.setVisibility(8);
                ImageLoadHelper.m4395a(this.f19615a, activeFileBean3.t_file_url, aVar.f19664o, a3, a4);
            } else {
                aVar.f19665p.setVisibility(8);
                aVar.f19664o.setVisibility(8);
            }
            aVar.f19660k.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ay.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Intent intent = new Intent(UserActiveRecyclerAdapter.this.f19615a, PhotoViewActivity.class);
                    intent.putExtra("image_url", (Serializable) list);
                    intent.putExtra("click_position", 0);
                    intent.putExtra("actor_id", activeBean.t_id);
                    UserActiveRecyclerAdapter.this.f19615a.startActivity(intent);
                }
            });
            aVar.f19663n.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ay.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Intent intent = new Intent(UserActiveRecyclerAdapter.this.f19615a, PhotoViewActivity.class);
                    intent.putExtra("image_url", (Serializable) list);
                    intent.putExtra("click_position", 1);
                    UserActiveRecyclerAdapter.this.f19615a.startActivity(intent);
                }
            });
        } else {
            aVar.f19657h.setVisibility(8);
            aVar.f19659j.setVisibility(8);
            aVar.f19666q.setVisibility(0);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f19615a, 3);
            ActiveImagesRecyclerAdapter cVar = new ActiveImagesRecyclerAdapter(this.f19615a);
            aVar.f19666q.setLayoutManager(gridLayoutManager);
            aVar.f19666q.setAdapter(cVar);
            cVar.m4898a(new ActiveImagesRecyclerAdapter.AbstractC4718b() { // from class: com.wasai.apk.a.ay.4
                @Override // com.wasai.apk.p426a.ActiveImagesRecyclerAdapter.AbstractC4718b
                /* renamed from: a */
                public void mo4800a(int i, ActiveFileBean activeFileBean4) {
                    Intent intent = new Intent(UserActiveRecyclerAdapter.this.f19615a, PhotoViewActivity.class);
                    intent.putExtra("image_url", (Serializable) list);
                    intent.putExtra("click_position", i);
                    UserActiveRecyclerAdapter.this.f19615a.startActivity(intent);
                }
            });
            cVar.m4896a(list);
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<ActiveBean<ActiveFileBean>> list = this.f19616b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserActiveRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.ay$a */
    /* loaded from: classes2.dex */
    public static class C4688a extends RecyclerView.AbstractC0681x {

        /* renamed from: A */
        TextView f19646A;

        /* renamed from: B */
        ExpandTextView f19647B;

        /* renamed from: C */
        TextView f19648C;

        /* renamed from: D */
        TextView f19649D;

        /* renamed from: a */
        ImageView f19650a;

        /* renamed from: b */
        TextView f19651b;

        /* renamed from: c */
        TextView f19652c;

        /* renamed from: d */
        TextView f19653d;

        /* renamed from: e */
        TextView f19654e;

        /* renamed from: f */
        FrameLayout f19655f;

        /* renamed from: g */
        FrameLayout f19656g;

        /* renamed from: h */
        FrameLayout f19657h;

        /* renamed from: i */
        ImageView f19658i;

        /* renamed from: j */
        LinearLayout f19659j;

        /* renamed from: k */
        FrameLayout f19660k;

        /* renamed from: l */
        ImageView f19661l;

        /* renamed from: m */
        ImageView f19662m;

        /* renamed from: n */
        FrameLayout f19663n;

        /* renamed from: o */
        ImageView f19664o;

        /* renamed from: p */
        ImageView f19665p;

        /* renamed from: q */
        RecyclerView f19666q;

        /* renamed from: r */
        View f19667r;

        /* renamed from: s */
        ImageView f19668s;

        /* renamed from: t */
        TextView f19669t;

        /* renamed from: u */
        View f19670u;

        /* renamed from: v */
        ImageView f19671v;

        /* renamed from: w */
        TextView f19672w;

        /* renamed from: x */
        ImageView f19673x;

        /* renamed from: y */
        TextView f19674y;

        /* renamed from: z */
        LinearLayout f19675z;

        C4688a(View view) {
            super(view);
            this.f19650a = (ImageView) view.findViewById(R.id.head_iv);
            this.f19651b = (TextView) view.findViewById(R.id.nick_tv);
            this.f19652c = (TextView) view.findViewById(R.id.age_tv);
            this.f19653d = (TextView) view.findViewById(R.id.time_tv);
            this.f19654e = (TextView) view.findViewById(R.id.content_tv);
            this.f19655f = (FrameLayout) view.findViewById(R.id.image_fl);
            this.f19656g = (FrameLayout) view.findViewById(R.id.one_lock_fl);
            this.f19657h = (FrameLayout) view.findViewById(R.id.one_image_fl);
            this.f19658i = (ImageView) view.findViewById(R.id.one_image_iv);
            this.f19659j = (LinearLayout) view.findViewById(R.id.two_image_ll);
            this.f19661l = (ImageView) view.findViewById(R.id.two_image_one_iv);
            this.f19662m = (ImageView) view.findViewById(R.id.two_lock_one_iv);
            this.f19664o = (ImageView) view.findViewById(R.id.two_image_two_iv);
            this.f19665p = (ImageView) view.findViewById(R.id.two_lock_two_iv);
            this.f19666q = (RecyclerView) view.findViewById(R.id.three_rv);
            this.f19667r = view.findViewById(R.id.heart_ll);
            this.f19668s = (ImageView) view.findViewById(R.id.heart_iv);
            this.f19669t = (TextView) view.findViewById(R.id.heart_tv);
            this.f19670u = view.findViewById(R.id.comment_ll);
            this.f19671v = (ImageView) view.findViewById(R.id.comment_iv);
            this.f19672w = (TextView) view.findViewById(R.id.comment_tv);
            this.f19673x = (ImageView) view.findViewById(R.id.more_iv);
            this.f19674y = (TextView) view.findViewById(R.id.position_tv);
            this.f19675z = (LinearLayout) view.findViewById(R.id.text_content_ll);
            this.f19646A = (TextView) view.findViewById(R.id.see_more_tv);
            this.f19647B = (ExpandTextView) view.findViewById(R.id.expand_tv);
            this.f19648C = (TextView) view.findViewById(R.id.video_time_tv);
            this.f19660k = (FrameLayout) view.findViewById(R.id.two_image_one_fl);
            this.f19663n = (FrameLayout) view.findViewById(R.id.two_image_two_fl);
            this.f19649D = (TextView) view.findViewById(R.id.delete_tv);
        }
    }
}
