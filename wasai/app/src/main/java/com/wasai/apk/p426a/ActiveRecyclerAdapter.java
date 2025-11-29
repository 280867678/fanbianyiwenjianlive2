package com.wasai.apk.p426a;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.support.p025v4.app.FragmentActivity;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.p252d.p253a.CenterCrop;
import com.bumptech.glide.load.p252d.p255c.DrawableTransitionOptions;
import com.p416ut.device.AidConstants;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorUserInfoActivity;
import com.wasai.apk.activity.ReportActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ActiveBean;
import com.wasai.apk.bean.ActiveFileBean;
import com.wasai.apk.dialog.LookResourceDialog;
import com.wasai.apk.p426a.ActiveImagesRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p428c.GlideCircleTransform;
import com.wasai.apk.p428c.GlideRoundTransform;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p432g.AudioVideoRequester;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.TimeUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.view.ExpandTextView;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p000a.p001a.p002a.p003a.BlurTransformation;

/* renamed from: com.wasai.apk.a.d */
/* loaded from: classes2.dex */
public class ActiveRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19797a;

    /* renamed from: c */
    private int f19799c;

    /* renamed from: b */
    private List<ActiveBean<ActiveFileBean>> f19798b = new ArrayList();

    /* renamed from: d */
    private OnCommonListener<Boolean> f19800d = new OnCommonListener<Boolean>() { // from class: com.wasai.apk.a.d.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo3663a(Boolean bool) {
            if (bool.booleanValue()) {
                ActiveRecyclerAdapter.this.notifyDataSetChanged();
            }
        }
    };

    public ActiveRecyclerAdapter(BaseActivity baseActivity) {
        this.f19797a = baseActivity;
        this.f19799c = DevicesUtil.m3873a(this.f19797a, 40.0f);
    }

    /* renamed from: a */
    public void m4887a(List<ActiveBean<ActiveFileBean>> list) {
        this.f19798b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4735a(LayoutInflater.from(this.f19797a).inflate(R.layout.item_active_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        final ActiveBean<ActiveFileBean> activeBean = this.f19798b.get(i);
        final C4735a aVar = (C4735a) xVar;
        if (activeBean != null) {
            Glide.m11477a((FragmentActivity) this.f19797a).m11132a(activeBean.t_handImg).m11406a((int) R.drawable.default_head).m11389b(this.f19799c).m11396a((Transformation<Bitmap>) new GlideCircleTransform(this.f19797a)).m11167a(aVar.f19843a);
            aVar.f19844b.setText(activeBean.t_nickName);
            aVar.f19845c.setText(String.valueOf(activeBean.t_age));
            boolean z = false;
            aVar.f19845c.setSelected(activeBean.t_sex == 1);
            int i2 = 8;
            aVar.f19846d.setVisibility(8);
            if (activeBean.t_create_time > 0) {
                aVar.f19846d.setText(TimeUtil.m3826a(activeBean.t_create_time));
                aVar.f19846d.setVisibility(0);
            }
            aVar.f19867y.setText(activeBean.t_address);
            TextView textView = aVar.f19867y;
            if (!TextUtils.isEmpty(activeBean.t_address)) {
                i2 = 0;
            }
            textView.setVisibility(i2);
            aVar.f19866x.setText(activeBean.isFollow == 1 ? R.string.have_focus : R.string.focus);
            aVar.f19862t.setSelected(activeBean.isFollow == 1);
            TextView textView2 = aVar.f19866x;
            if (activeBean.isFollow == 1) {
                z = true;
            }
            textView2.setSelected(z);
            m4891a(aVar, activeBean);
            aVar.f19847e.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.d.10
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int i3;
                    if (!AppManager.m4489h().m4491f().isSameSexToast(ActiveRecyclerAdapter.this.f19797a, activeBean.t_sex) && (i3 = activeBean.t_id) > 0) {
                        IMHelper.m4422a(ActiveRecyclerAdapter.this.f19797a, activeBean.t_nickName, i3);
                    }
                }
            });
            aVar.f19866x.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.d.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (AppManager.m4489h().m4491f().isSameSexToast(ActiveRecyclerAdapter.this.f19797a, activeBean.t_sex) || activeBean.t_id <= 0) {
                        return;
                    }
                    if (aVar.f19866x.getText().toString().trim().equals(ActiveRecyclerAdapter.this.f19797a.getResources().getString(R.string.focus))) {
                        aVar.f19843a.setSelected(true);
                        ActiveRecyclerAdapter.this.m4893a(activeBean.t_id, aVar.f19866x, aVar.f19862t);
                        return;
                    }
                    aVar.f19843a.setSelected(false);
                    ActiveRecyclerAdapter.this.m4885b(activeBean.t_id, aVar.f19866x, aVar.f19862t);
                }
            });
            aVar.f19843a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.d.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ActorUserInfoActivity.start(ActiveRecyclerAdapter.this.f19797a, activeBean.t_id);
                }
            });
            aVar.f19865w.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.d.13
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (activeBean.t_id > 0) {
                        ActiveRecyclerAdapter.this.m4894a(activeBean.t_id);
                    }
                }
            });
            aVar.f19868z.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.d.14
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (!AppManager.m4489h().m4491f().isSameSexToast(ActiveRecyclerAdapter.this.f19797a, activeBean.t_sex)) {
                        new AudioVideoRequester(ActiveRecyclerAdapter.this.f19797a, true, activeBean.t_id, activeBean.t_nickName, activeBean.t_handImg).m4052b();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4893a(int i, final TextView textView, final ImageView imageView) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", this.f19797a.getUserId());
        hashMap.put("coverFollowUserId", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21952q).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.a.d.15
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    ToastUtil.m3822a(ActiveRecyclerAdapter.this.f19797a, (int) R.string.focus_success);
                    textView.setText(R.string.have_focus);
                    textView.setSelected(true);
                    imageView.setSelected(true);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m4885b(int i, final TextView textView, final ImageView imageView) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", this.f19797a.getUserId());
        hashMap.put("coverFollow", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21953r).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.a.d.16
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    ToastUtil.m3822a(ActiveRecyclerAdapter.this.f19797a, (int) R.string.cancel_focus_success);
                    textView.setText(R.string.focus);
                    textView.setSelected(false);
                    imageView.setSelected(false);
                }
            }
        });
    }

    /* renamed from: a */
    private void m4891a(final C4735a aVar, final ActiveBean<ActiveFileBean> activeBean) {
        String str = activeBean.t_content;
        int i = 8;
        if (!TextUtils.isEmpty(str)) {
            aVar.f19839A.setVisibility(0);
            aVar.f19841C.m3658a(str, false, new ExpandTextView.AbstractC6097a() { // from class: com.wasai.apk.a.d.2
                @Override // com.wasai.apk.view.ExpandTextView.AbstractC6097a
                /* renamed from: a */
                public void mo3657a() {
                    aVar.f19840B.setVisibility(0);
                    aVar.f19840B.setText(ActiveRecyclerAdapter.this.f19797a.getResources().getString(R.string.collapse));
                }

                @Override // com.wasai.apk.view.ExpandTextView.AbstractC6097a
                /* renamed from: b */
                public void mo3656b() {
                    aVar.f19840B.setVisibility(0);
                    aVar.f19840B.setText(ActiveRecyclerAdapter.this.f19797a.getResources().getString(R.string.see_all));
                }

                @Override // com.wasai.apk.view.ExpandTextView.AbstractC6097a
                /* renamed from: c */
                public void mo3655c() {
                    aVar.f19840B.setVisibility(8);
                }
            });
            aVar.f19840B.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.d.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (aVar.f19840B.getText().toString().trim().equals(ActiveRecyclerAdapter.this.f19797a.getResources().getString(R.string.see_all))) {
                        aVar.f19841C.setChanged(true);
                        aVar.f19840B.setText(ActiveRecyclerAdapter.this.f19797a.getResources().getString(R.string.collapse));
                        return;
                    }
                    aVar.f19841C.setChanged(false);
                    aVar.f19840B.setText(ActiveRecyclerAdapter.this.f19797a.getResources().getString(R.string.see_all));
                }
            });
        } else {
            aVar.f19839A.setVisibility(8);
        }
        List<ActiveFileBean> list = activeBean.dynamicFiles;
        if (list == null || list.size() <= 0) {
            aVar.f19849g.setVisibility(8);
            return;
        }
        aVar.f19849g.setVisibility(0);
        boolean z = true;
        if (list.size() == 1) {
            final ActiveFileBean activeFileBean = list.get(0);
            aVar.f19853k.setVisibility(8);
            aVar.f19860r.setVisibility(8);
            aVar.f19851i.setVisibility(0);
            String str2 = activeFileBean.t_file_type == 1 ? activeFileBean.t_cover_img_url : activeFileBean.t_file_url;
            if (!TextUtils.isEmpty(str2)) {
                boolean z2 = activeFileBean.t_gold > 0 && activeFileBean.isConsume == 0;
                aVar.f19850h.setVisibility(z2 ? 0 : 8);
                m4886a(z2, str2, DevicesUtil.m3873a(this.f19797a, 180.0f), DevicesUtil.m3873a(this.f19797a, 240.0f), aVar.f19852j);
            }
            aVar.f19842D.setVisibility(8);
            if (!TextUtils.isEmpty(activeFileBean.t_video_time) && activeFileBean.t_file_type == 1) {
                aVar.f19842D.setVisibility(0);
                aVar.f19842D.setText(activeFileBean.t_video_time);
            }
            aVar.f19851i.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.d.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    LookResourceDialog.m4221a(ActiveRecyclerAdapter.this.f19797a, activeFileBean, activeBean.t_id, ActiveRecyclerAdapter.this.f19800d);
                }
            });
        } else if (list.size() == 2) {
            aVar.f19851i.setVisibility(8);
            aVar.f19860r.setVisibility(8);
            aVar.f19853k.setVisibility(0);
            final ActiveFileBean activeFileBean2 = list.get(0);
            boolean z3 = activeFileBean2.t_gold > 0 && activeFileBean2.isConsume == 0;
            aVar.f19856n.setVisibility(z3 ? 0 : 8);
            m4886a(z3, activeFileBean2.t_file_url, DevicesUtil.m3873a(this.f19797a, 126.0f), DevicesUtil.m3873a(this.f19797a, 135.0f), aVar.f19855m);
            aVar.f19854l.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.d.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    LookResourceDialog.m4221a(ActiveRecyclerAdapter.this.f19797a, activeFileBean2, activeBean.t_id, ActiveRecyclerAdapter.this.f19800d);
                }
            });
            final ActiveFileBean activeFileBean3 = list.get(1);
            if (activeFileBean3.t_gold <= 0 || activeFileBean3.isConsume != 0) {
                z = false;
            }
            ImageView imageView = aVar.f19859q;
            if (z) {
                i = 0;
            }
            imageView.setVisibility(i);
            m4886a(z3, activeFileBean3.t_file_url, DevicesUtil.m3873a(this.f19797a, 126.0f), DevicesUtil.m3873a(this.f19797a, 135.0f), aVar.f19858p);
            aVar.f19857o.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.d.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    LookResourceDialog.m4221a(ActiveRecyclerAdapter.this.f19797a, activeFileBean3, activeBean.t_id, ActiveRecyclerAdapter.this.f19800d);
                }
            });
        } else {
            aVar.f19851i.setVisibility(8);
            aVar.f19853k.setVisibility(8);
            aVar.f19860r.setVisibility(0);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f19797a, 3);
            ActiveImagesRecyclerAdapter cVar = new ActiveImagesRecyclerAdapter(this.f19797a);
            aVar.f19860r.setLayoutManager(gridLayoutManager);
            aVar.f19860r.setAdapter(cVar);
            cVar.m4898a(new ActiveImagesRecyclerAdapter.AbstractC4718b() { // from class: com.wasai.apk.a.d.7
                @Override // com.wasai.apk.p426a.ActiveImagesRecyclerAdapter.AbstractC4718b
                /* renamed from: a */
                public void mo4800a(int i2, ActiveFileBean activeFileBean4) {
                    LookResourceDialog.m4221a(ActiveRecyclerAdapter.this.f19797a, activeFileBean4, activeBean.t_id, ActiveRecyclerAdapter.this.f19800d);
                }
            });
            cVar.m4896a(list);
        }
    }

    /* renamed from: a */
    private void m4886a(boolean z, String str, int i, int i2, ImageView imageView) {
        if (z) {
            Glide.m11477a((FragmentActivity) this.f19797a).m11132a(str).m11406a((int) R.drawable.default_back).m11385c(i, i2).m11158a((TransitionOptions) DrawableTransitionOptions.m10574a((int) AidConstants.EVENT_REQUEST_STARTED)).m11391a(new GlideRoundTransform(6), new CenterCrop(), new BlurTransformation(100, 2)).m11167a(imageView);
        } else {
            Glide.m11477a((FragmentActivity) this.f19797a).m11132a(str).m11406a((int) R.drawable.default_back).m11385c(i, i2).m11379g().m11391a(new GlideRoundTransform(6), new CenterCrop()).m11167a(imageView);
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<ActiveBean<ActiveFileBean>> list = this.f19798b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ActiveRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.d$a */
    /* loaded from: classes2.dex */
    public static class C4735a extends RecyclerView.AbstractC0681x {

        /* renamed from: A */
        LinearLayout f19839A;

        /* renamed from: B */
        TextView f19840B;

        /* renamed from: C */
        ExpandTextView f19841C;

        /* renamed from: D */
        TextView f19842D;

        /* renamed from: a */
        ImageView f19843a;

        /* renamed from: b */
        TextView f19844b;

        /* renamed from: c */
        TextView f19845c;

        /* renamed from: d */
        TextView f19846d;

        /* renamed from: e */
        LinearLayout f19847e;

        /* renamed from: f */
        TextView f19848f;

        /* renamed from: g */
        FrameLayout f19849g;

        /* renamed from: h */
        FrameLayout f19850h;

        /* renamed from: i */
        FrameLayout f19851i;

        /* renamed from: j */
        ImageView f19852j;

        /* renamed from: k */
        LinearLayout f19853k;

        /* renamed from: l */
        FrameLayout f19854l;

        /* renamed from: m */
        ImageView f19855m;

        /* renamed from: n */
        ImageView f19856n;

        /* renamed from: o */
        FrameLayout f19857o;

        /* renamed from: p */
        ImageView f19858p;

        /* renamed from: q */
        ImageView f19859q;

        /* renamed from: r */
        RecyclerView f19860r;

        /* renamed from: s */
        View f19861s;

        /* renamed from: t */
        ImageView f19862t;

        /* renamed from: u */
        ImageView f19863u;

        /* renamed from: v */
        TextView f19864v;

        /* renamed from: w */
        ImageView f19865w;

        /* renamed from: x */
        TextView f19866x;

        /* renamed from: y */
        TextView f19867y;

        /* renamed from: z */
        LinearLayout f19868z;

        C4735a(View view) {
            super(view);
            this.f19843a = (ImageView) view.findViewById(R.id.head_iv);
            this.f19844b = (TextView) view.findViewById(R.id.nick_tv);
            this.f19845c = (TextView) view.findViewById(R.id.age_tv);
            this.f19846d = (TextView) view.findViewById(R.id.time_tv);
            this.f19847e = (LinearLayout) view.findViewById(R.id.chat_her_tv);
            this.f19848f = (TextView) view.findViewById(R.id.content_tv);
            this.f19849g = (FrameLayout) view.findViewById(R.id.image_fl);
            this.f19850h = (FrameLayout) view.findViewById(R.id.one_lock_fl);
            this.f19851i = (FrameLayout) view.findViewById(R.id.one_image_fl);
            this.f19852j = (ImageView) view.findViewById(R.id.one_image_iv);
            this.f19853k = (LinearLayout) view.findViewById(R.id.two_image_ll);
            this.f19855m = (ImageView) view.findViewById(R.id.two_image_one_iv);
            this.f19856n = (ImageView) view.findViewById(R.id.two_lock_one_iv);
            this.f19858p = (ImageView) view.findViewById(R.id.two_image_two_iv);
            this.f19859q = (ImageView) view.findViewById(R.id.two_lock_two_iv);
            this.f19860r = (RecyclerView) view.findViewById(R.id.three_rv);
            this.f19861s = view.findViewById(R.id.focus_ll);
            this.f19862t = (ImageView) view.findViewById(R.id.focus_iv);
            this.f19863u = (ImageView) view.findViewById(R.id.comment_iv);
            this.f19864v = (TextView) view.findViewById(R.id.comment_tv);
            this.f19865w = (ImageView) view.findViewById(R.id.more_iv);
            this.f19866x = (TextView) view.findViewById(R.id.focus_tv);
            this.f19867y = (TextView) view.findViewById(R.id.position_tv);
            this.f19839A = (LinearLayout) view.findViewById(R.id.text_content_ll);
            this.f19840B = (TextView) view.findViewById(R.id.see_more_tv);
            this.f19841C = (ExpandTextView) view.findViewById(R.id.expand_tv);
            this.f19842D = (TextView) view.findViewById(R.id.video_time_tv);
            this.f19854l = (FrameLayout) view.findViewById(R.id.two_image_one_fl);
            this.f19857o = (FrameLayout) view.findViewById(R.id.two_image_two_fl);
            this.f19868z = (LinearLayout) view.findViewById(R.id.video_ll);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4894a(int i) {
        Dialog dialog = new Dialog(this.f19797a, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this.f19797a).inflate(R.layout.dialog_active_more_layout, (ViewGroup) null);
        m4892a(inflate, dialog, i);
        dialog.setContentView(inflate);
        Point point = new Point();
        this.f19797a.getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(80);
            window.setWindowAnimations(R.style.BottomPopupAnimation);
        }
        dialog.setCanceledOnTouchOutside(true);
        if (!this.f19797a.isFinishing()) {
            dialog.show();
        }
    }

    /* renamed from: a */
    private void m4892a(View view, final Dialog dialog, final int i) {
        ((TextView) view.findViewById(R.id.cancel_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.d.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.report_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.d.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Intent intent = new Intent(ActiveRecyclerAdapter.this.f19797a, ReportActivity.class);
                intent.putExtra("actor_id", i);
                ActiveRecyclerAdapter.this.f19797a.startActivity(intent);
                dialog.dismiss();
            }
        });
    }
}
