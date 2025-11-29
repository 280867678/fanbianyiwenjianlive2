package com.wasai.apk.p426a;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Point;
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
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.ReportActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ActiveBean;
import com.wasai.apk.bean.ActiveFileBean;
import com.wasai.apk.dialog.LookResourceDialog;
import com.wasai.apk.p426a.ActiveImagesRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p429d.SharedPreferenceHelper;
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
import p054c.Call;

/* renamed from: com.wasai.apk.a.y */
/* loaded from: classes2.dex */
public class InfoActiveRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f20037a;

    /* renamed from: b */
    private List<ActiveBean<ActiveFileBean>> f20038b = new ArrayList();

    public InfoActiveRecyclerAdapter(Activity activity) {
        this.f20037a = activity;
    }

    /* renamed from: a */
    public void m4805a(List<ActiveBean<ActiveFileBean>> list) {
        this.f20038b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4787a(LayoutInflater.from(this.f20037a).inflate(R.layout.item_active_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, final int i) {
        final ActiveBean<ActiveFileBean> activeBean = this.f20038b.get(i);
        final C4787a aVar = (C4787a) xVar;
        if (activeBean != null) {
            String str = activeBean.t_handImg;
            if (!TextUtils.isEmpty(str)) {
                ImageLoadHelper.m4391b(this.f20037a, str, aVar.f20085a, DevicesUtil.m3873a(this.f20037a, 40.0f), DevicesUtil.m3873a(this.f20037a, 40.0f));
            } else {
                aVar.f20085a.setImageResource(R.drawable.default_head_img);
            }
            String str2 = activeBean.t_nickName;
            if (!TextUtils.isEmpty(str2)) {
                aVar.f20086b.setText(str2);
            }
            aVar.f20087c.setText(String.valueOf(activeBean.t_age));
            boolean z = true;
            aVar.f20087c.setSelected(activeBean.t_sex == 1);
            long j = activeBean.t_create_time;
            if (j > 0) {
                aVar.f20088d.setText(TimeUtil.m3826a(j));
                aVar.f20088d.setVisibility(0);
            } else {
                aVar.f20088d.setVisibility(8);
            }
            if (!TextUtils.isEmpty(activeBean.t_address)) {
                aVar.f20105u.setText(activeBean.t_address);
                aVar.f20105u.setVisibility(0);
            } else {
                aVar.f20105u.setVisibility(8);
            }
            aVar.f20082C.setText(activeBean.isFollow == 1 ? R.string.have_focus : R.string.focus);
            aVar.f20103s.setSelected(activeBean.isFollow == 1);
            TextView textView = aVar.f20082C;
            if (activeBean.isFollow != 1) {
                z = false;
            }
            textView.setSelected(z);
            m4810a(aVar, activeBean);
            if (activeBean.t_id == SharedPreferenceHelper.m4347b()) {
                aVar.f20083D.setVisibility(0);
                aVar.f20084E.setVisibility(8);
            } else {
                aVar.f20083D.setVisibility(8);
                aVar.f20084E.setVisibility(0);
            }
            aVar.f20104t.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.y.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (activeBean.t_id > 0) {
                        InfoActiveRecyclerAdapter.this.m4814a(activeBean.t_id);
                    }
                }
            });
            aVar.f20110z.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.y.10
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int i2;
                    if (!AppManager.m4489h().m4491f().isSameSexToast(InfoActiveRecyclerAdapter.this.f20037a, activeBean.t_sex) && (i2 = activeBean.t_id) > 0) {
                        IMHelper.m4422a(InfoActiveRecyclerAdapter.this.f20037a, activeBean.t_nickName, i2);
                    }
                }
            });
            aVar.f20080A.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.y.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (AppManager.m4489h().m4491f().isSameSexToast(InfoActiveRecyclerAdapter.this.f20037a, activeBean.t_sex) || activeBean.t_id <= 0) {
                        return;
                    }
                    if (aVar.f20082C.getText().toString().trim().equals(InfoActiveRecyclerAdapter.this.f20037a.getResources().getString(R.string.focus))) {
                        aVar.f20085a.setSelected(true);
                        InfoActiveRecyclerAdapter.this.m4812a(activeBean.t_id, aVar.f20082C, aVar.f20103s);
                        return;
                    }
                    aVar.f20085a.setSelected(false);
                    InfoActiveRecyclerAdapter.this.m4804b(activeBean.t_id, aVar.f20082C, aVar.f20103s);
                }
            });
            aVar.f20081B.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.y.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (!AppManager.m4489h().m4491f().isSameSexToast(InfoActiveRecyclerAdapter.this.f20037a, activeBean.t_sex)) {
                        new AudioVideoRequester(InfoActiveRecyclerAdapter.this.f20037a, true, activeBean.t_id, activeBean.t_nickName, activeBean.t_handImg).m4052b();
                    }
                }
            });
            aVar.f20083D.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.y.13
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ((BaseActivity) InfoActiveRecyclerAdapter.this.f20037a).showLoadingDialog();
                    InfoActiveRecyclerAdapter.this.m4813a(i, activeBean.dynamicId);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4813a(final int i, int i2) {
        final BaseActivity baseActivity = (BaseActivity) this.f20037a;
        HashMap hashMap = new HashMap();
        hashMap.put("userId", baseActivity.getUserId());
        hashMap.put("dynamicId", String.valueOf(i2));
        OkHttpUtils.m387e().m380a(ChatApi.f21843bL).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.a.y.14
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i3) {
                baseActivity.dismissLoadingDialog();
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(InfoActiveRecyclerAdapter.this.f20037a, (int) R.string.delete_fail);
                    return;
                }
                ToastUtil.m3822a(InfoActiveRecyclerAdapter.this.f20037a, (int) R.string.delete_success);
                if (InfoActiveRecyclerAdapter.this.f20038b != null && InfoActiveRecyclerAdapter.this.f20038b.size() > i) {
                    InfoActiveRecyclerAdapter.this.f20038b.remove(i);
                    InfoActiveRecyclerAdapter.this.notifyDataSetChanged();
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i3) {
                super.onError(eVar, exc, i3);
                ToastUtil.m3822a(InfoActiveRecyclerAdapter.this.f20037a, (int) R.string.delete_fail);
                baseActivity.dismissLoadingDialog();
            }
        });
    }

    /* renamed from: a */
    private void m4810a(final C4787a aVar, final ActiveBean<ActiveFileBean> activeBean) {
        String str;
        String str2 = activeBean.t_content;
        if (!TextUtils.isEmpty(str2)) {
            aVar.f20106v.setVisibility(0);
            aVar.f20108x.m3658a(str2, false, new ExpandTextView.AbstractC6097a() { // from class: com.wasai.apk.a.y.15
                @Override // com.wasai.apk.view.ExpandTextView.AbstractC6097a
                /* renamed from: a */
                public void mo3657a() {
                    aVar.f20107w.setVisibility(0);
                    aVar.f20107w.setText(InfoActiveRecyclerAdapter.this.f20037a.getResources().getString(R.string.collapse));
                }

                @Override // com.wasai.apk.view.ExpandTextView.AbstractC6097a
                /* renamed from: b */
                public void mo3656b() {
                    aVar.f20107w.setVisibility(0);
                    aVar.f20107w.setText(InfoActiveRecyclerAdapter.this.f20037a.getResources().getString(R.string.see_all));
                }

                @Override // com.wasai.apk.view.ExpandTextView.AbstractC6097a
                /* renamed from: c */
                public void mo3655c() {
                    aVar.f20107w.setVisibility(8);
                }
            });
            aVar.f20107w.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.y.16
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (aVar.f20107w.getText().toString().trim().equals(InfoActiveRecyclerAdapter.this.f20037a.getResources().getString(R.string.see_all))) {
                        aVar.f20108x.setChanged(true);
                        aVar.f20107w.setText(InfoActiveRecyclerAdapter.this.f20037a.getResources().getString(R.string.collapse));
                        return;
                    }
                    aVar.f20108x.setChanged(false);
                    aVar.f20107w.setText(InfoActiveRecyclerAdapter.this.f20037a.getResources().getString(R.string.see_all));
                }
            });
        } else {
            aVar.f20106v.setVisibility(8);
        }
        List<ActiveFileBean> list = activeBean.dynamicFiles;
        if (list == null || list.size() <= 0) {
            aVar.f20090f.setVisibility(8);
            return;
        }
        aVar.f20090f.setVisibility(0);
        if (list.size() == 1) {
            final ActiveFileBean activeFileBean = list.get(0);
            aVar.f20092h.setVisibility(0);
            aVar.f20094j.setVisibility(8);
            aVar.f20101q.setVisibility(8);
            int a = DevicesUtil.m3873a(this.f20037a, 180.0f);
            int a2 = DevicesUtil.m3873a(this.f20037a, 240.0f);
            if (activeFileBean.t_file_type == 1) {
                str = activeFileBean.t_cover_img_url;
            } else {
                str = activeFileBean.t_file_url;
            }
            if (TextUtils.isEmpty(str)) {
                aVar.f20092h.setVisibility(8);
            } else if (activeFileBean.t_gold <= 0 || activeFileBean.isConsume != 0) {
                aVar.f20091g.setVisibility(8);
                ImageLoadHelper.m4395a(this.f20037a, str, aVar.f20093i, a, a2);
            } else {
                aVar.f20091g.setVisibility(0);
                ImageLoadHelper.m4389c(this.f20037a, str, aVar.f20093i, a, a2);
            }
            if (TextUtils.isEmpty(activeFileBean.t_video_time) || activeFileBean.t_file_type != 1) {
                aVar.f20109y.setVisibility(8);
            } else {
                aVar.f20109y.setVisibility(0);
                aVar.f20109y.setText(activeFileBean.t_video_time);
            }
            aVar.f20092h.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.y.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    LookResourceDialog.m4221a(InfoActiveRecyclerAdapter.this.f20037a, activeFileBean, activeBean.t_id, (OnCommonListener<Boolean>) null);
                }
            });
        } else if (list.size() == 2) {
            aVar.f20092h.setVisibility(8);
            aVar.f20094j.setVisibility(0);
            aVar.f20101q.setVisibility(8);
            final ActiveFileBean activeFileBean2 = list.get(0);
            int a3 = DevicesUtil.m3873a(this.f20037a, 126.0f);
            int a4 = DevicesUtil.m3873a(this.f20037a, 135.0f);
            if (!TextUtils.isEmpty(activeFileBean2.t_file_url)) {
                aVar.f20096l.setVisibility(0);
                if (activeFileBean2.t_gold <= 0 || activeFileBean2.isConsume != 0) {
                    aVar.f20097m.setVisibility(8);
                    ImageLoadHelper.m4395a(this.f20037a, activeFileBean2.t_file_url, aVar.f20096l, a3, a4);
                } else {
                    aVar.f20097m.setVisibility(0);
                    ImageLoadHelper.m4389c(this.f20037a, activeFileBean2.t_file_url, aVar.f20096l, a3, a4);
                }
            } else {
                aVar.f20097m.setVisibility(8);
                aVar.f20096l.setVisibility(8);
            }
            ActiveFileBean activeFileBean3 = list.get(1);
            if (!TextUtils.isEmpty(activeFileBean3.t_file_url)) {
                aVar.f20099o.setVisibility(0);
                if (activeFileBean3.t_gold <= 0 || activeFileBean3.isConsume != 0) {
                    aVar.f20100p.setVisibility(8);
                    ImageLoadHelper.m4395a(this.f20037a, activeFileBean3.t_file_url, aVar.f20099o, a3, a4);
                } else {
                    aVar.f20100p.setVisibility(0);
                    ImageLoadHelper.m4389c(this.f20037a, activeFileBean3.t_file_url, aVar.f20099o, a3, a4);
                }
            } else {
                aVar.f20100p.setVisibility(8);
                aVar.f20099o.setVisibility(8);
            }
            aVar.f20095k.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.y.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    LookResourceDialog.m4221a(InfoActiveRecyclerAdapter.this.f20037a, activeFileBean2, activeBean.t_id, (OnCommonListener<Boolean>) null);
                }
            });
            aVar.f20098n.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.y.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    LookResourceDialog.m4221a(InfoActiveRecyclerAdapter.this.f20037a, activeFileBean2, activeBean.t_id, (OnCommonListener<Boolean>) null);
                }
            });
        } else {
            aVar.f20092h.setVisibility(8);
            aVar.f20094j.setVisibility(8);
            aVar.f20101q.setVisibility(0);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f20037a, 3);
            ActiveImagesRecyclerAdapter cVar = new ActiveImagesRecyclerAdapter(this.f20037a);
            aVar.f20101q.setLayoutManager(gridLayoutManager);
            aVar.f20101q.setAdapter(cVar);
            cVar.m4898a(new ActiveImagesRecyclerAdapter.AbstractC4718b() { // from class: com.wasai.apk.a.y.5
                @Override // com.wasai.apk.p426a.ActiveImagesRecyclerAdapter.AbstractC4718b
                /* renamed from: a */
                public void mo4800a(int i, ActiveFileBean activeFileBean4) {
                    LookResourceDialog.m4221a(InfoActiveRecyclerAdapter.this.f20037a, activeFileBean4, activeBean.t_id, (OnCommonListener<Boolean>) null);
                }
            });
            cVar.m4896a(list);
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<ActiveBean<ActiveFileBean>> list = this.f20038b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InfoActiveRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.y$a */
    /* loaded from: classes2.dex */
    public static class C4787a extends RecyclerView.AbstractC0681x {

        /* renamed from: A */
        View f20080A;

        /* renamed from: B */
        View f20081B;

        /* renamed from: C */
        TextView f20082C;

        /* renamed from: D */
        TextView f20083D;

        /* renamed from: E */
        RelativeLayout f20084E;

        /* renamed from: a */
        ImageView f20085a;

        /* renamed from: b */
        TextView f20086b;

        /* renamed from: c */
        TextView f20087c;

        /* renamed from: d */
        TextView f20088d;

        /* renamed from: e */
        TextView f20089e;

        /* renamed from: f */
        FrameLayout f20090f;

        /* renamed from: g */
        FrameLayout f20091g;

        /* renamed from: h */
        FrameLayout f20092h;

        /* renamed from: i */
        ImageView f20093i;

        /* renamed from: j */
        LinearLayout f20094j;

        /* renamed from: k */
        FrameLayout f20095k;

        /* renamed from: l */
        ImageView f20096l;

        /* renamed from: m */
        ImageView f20097m;

        /* renamed from: n */
        FrameLayout f20098n;

        /* renamed from: o */
        ImageView f20099o;

        /* renamed from: p */
        ImageView f20100p;

        /* renamed from: q */
        RecyclerView f20101q;

        /* renamed from: r */
        View f20102r;

        /* renamed from: s */
        ImageView f20103s;

        /* renamed from: t */
        ImageView f20104t;

        /* renamed from: u */
        TextView f20105u;

        /* renamed from: v */
        LinearLayout f20106v;

        /* renamed from: w */
        TextView f20107w;

        /* renamed from: x */
        ExpandTextView f20108x;

        /* renamed from: y */
        TextView f20109y;

        /* renamed from: z */
        View f20110z;

        C4787a(View view) {
            super(view);
            this.f20110z = view.findViewById(R.id.chat_her_tv);
            this.f20080A = view.findViewById(R.id.focus_ll);
            this.f20081B = view.findViewById(R.id.video_ll);
            this.f20085a = (ImageView) view.findViewById(R.id.head_iv);
            this.f20086b = (TextView) view.findViewById(R.id.nick_tv);
            this.f20087c = (TextView) view.findViewById(R.id.age_tv);
            this.f20088d = (TextView) view.findViewById(R.id.time_tv);
            this.f20089e = (TextView) view.findViewById(R.id.content_tv);
            this.f20090f = (FrameLayout) view.findViewById(R.id.image_fl);
            this.f20091g = (FrameLayout) view.findViewById(R.id.one_lock_fl);
            this.f20092h = (FrameLayout) view.findViewById(R.id.one_image_fl);
            this.f20093i = (ImageView) view.findViewById(R.id.one_image_iv);
            this.f20094j = (LinearLayout) view.findViewById(R.id.two_image_ll);
            this.f20096l = (ImageView) view.findViewById(R.id.two_image_one_iv);
            this.f20097m = (ImageView) view.findViewById(R.id.two_lock_one_iv);
            this.f20099o = (ImageView) view.findViewById(R.id.two_image_two_iv);
            this.f20100p = (ImageView) view.findViewById(R.id.two_lock_two_iv);
            this.f20101q = (RecyclerView) view.findViewById(R.id.three_rv);
            this.f20102r = view.findViewById(R.id.heart_ll);
            this.f20103s = (ImageView) view.findViewById(R.id.focus_iv);
            this.f20104t = (ImageView) view.findViewById(R.id.more_iv);
            this.f20105u = (TextView) view.findViewById(R.id.position_tv);
            this.f20106v = (LinearLayout) view.findViewById(R.id.text_content_ll);
            this.f20107w = (TextView) view.findViewById(R.id.see_more_tv);
            this.f20108x = (ExpandTextView) view.findViewById(R.id.expand_tv);
            this.f20109y = (TextView) view.findViewById(R.id.video_time_tv);
            this.f20095k = (FrameLayout) view.findViewById(R.id.two_image_one_fl);
            this.f20098n = (FrameLayout) view.findViewById(R.id.two_image_two_fl);
            this.f20082C = (TextView) view.findViewById(R.id.focus_tv);
            this.f20084E = (RelativeLayout) view.findViewById(R.id.rl_btn);
            this.f20083D = (TextView) view.findViewById(R.id.delete_tv);
            this.f20083D.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4814a(int i) {
        Dialog dialog = new Dialog(this.f20037a, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this.f20037a).inflate(R.layout.dialog_active_more_layout, (ViewGroup) null);
        m4811a(inflate, dialog, i);
        dialog.setContentView(inflate);
        Point point = new Point();
        this.f20037a.getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(80);
            window.setWindowAnimations(R.style.BottomPopupAnimation);
        }
        dialog.setCanceledOnTouchOutside(true);
        if (!this.f20037a.isFinishing()) {
            dialog.show();
        }
    }

    /* renamed from: a */
    private void m4811a(View view, final Dialog dialog, final int i) {
        ((TextView) view.findViewById(R.id.cancel_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.y.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.report_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.y.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Intent intent = new Intent(InfoActiveRecyclerAdapter.this.f20037a, ReportActivity.class);
                intent.putExtra("actor_id", i);
                InfoActiveRecyclerAdapter.this.f20037a.startActivity(intent);
                dialog.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4812a(int i, final TextView textView, final ImageView imageView) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", String.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("coverFollowUserId", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21952q).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.a.y.8
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    ToastUtil.m3822a(InfoActiveRecyclerAdapter.this.f20037a, (int) R.string.focus_success);
                    textView.setText(R.string.have_focus);
                    textView.setSelected(true);
                    imageView.setSelected(true);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m4804b(int i, final TextView textView, final ImageView imageView) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", String.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("coverFollow", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21953r).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.a.y.9
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    ToastUtil.m3822a(InfoActiveRecyclerAdapter.this.f20037a, (int) R.string.cancel_focus_success);
                    textView.setText(R.string.focus);
                    textView.setSelected(false);
                    imageView.setSelected(false);
                }
            }
        });
    }
}
