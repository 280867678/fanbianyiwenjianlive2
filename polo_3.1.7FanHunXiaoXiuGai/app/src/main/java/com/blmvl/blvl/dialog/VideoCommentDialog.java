package com.blmvl.blvl.dialog;

import android.app.Dialog;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.p004v7.app.AppCompatActivity;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.BuyMemberActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.SaoTalkOptionBean;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoCommentBean;
import com.blmvl.blvl.dialog.CommentEditTextDialog;
import com.blmvl.blvl.dialog.VideoCommentDialog;
import com.comod.baselib.view.MultipleStatusLayout;
import com.lxj.xpopup.core.BottomPopupView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p130f.p131a.p135d.NumberUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p273q.p276c.p281f.C4757b;
import p067e.p273q.p276c.p281f.XPopupUtils;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;

/* loaded from: classes.dex */
public class VideoCommentDialog extends BottomPopupView implements OnRefreshListener, OnLoadMoreListener {

    /* renamed from: p */
    public RecyclerView f1102p;

    /* renamed from: q */
    public SmartRefreshLayout f1103q;

    /* renamed from: s */
    public TextView f1105s;

    /* renamed from: t */
    public VideoBean f1106t;

    /* renamed from: u */
    public TextView f1107u;

    /* renamed from: v */
    public MultipleStatusLayout f1108v;

    /* renamed from: r */
    public int f1104r = 1;

    /* renamed from: w */
    public boolean f1109w = false;

    /* renamed from: x */
    public boolean f1110x = true;

    /* renamed from: com.blmvl.blvl.dialog.VideoCommentDialog$b */
    /* loaded from: classes.dex */
    public class C0738b implements DialogUtil.AbstractC4243c {
        public C0738b() {
        }

        @Override // p067e.p103c.p104a.p113k.DialogUtil.AbstractC4243c
        /* renamed from: a */
        public void mo9438a() {
        }

        @Override // p067e.p103c.p104a.p113k.DialogUtil.AbstractC4244d
        /* renamed from: a */
        public void mo9437a(Dialog dialog, String str) {
            try {
                BuyMemberActivity.m21257a(VideoCommentDialog.this.getContext());
                VideoCommentDialog.this.mo18613c();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p113k.DialogUtil.AbstractC4242b
        /* renamed from: b */
        public void mo9439b() {
        }
    }

    /* renamed from: com.blmvl.blvl.dialog.VideoCommentDialog$c */
    /* loaded from: classes.dex */
    public class C0739c extends HttpCallback {
        public C0739c() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(VideoCommentDialog.this.getContext(), str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                ToastUtil.m9102c(VideoCommentDialog.this.getContext(), VideoCommentDialog.this.getContext().getResources().getString(R.string.comment_success));
                VideoCommentDialog.this.m20532s();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.dialog.VideoCommentDialog$d */
    /* loaded from: classes.dex */
    public class C0740d extends HttpCallback {
        public C0740d() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            VideoCommentDialog.this.m20534q();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            VideoCommentDialog.this.m20534q();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            VideoCommentDialog.this.m20534q();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                VideoCommentDialog.this.m20534q();
                List parseArray = JSON.parseArray(str, VideoCommentBean.class);
                if (parseArray == null || parseArray.isEmpty()) {
                    VideoCommentDialog.this.f1103q.m18522d(false);
                    VideoCommentDialog.this.f1103q.m18515g();
                    VideoCommentDialog.this.f1110x = false;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public VideoCommentDialog(@NonNull Context context, VideoBean videoBean) {
        super(context);
        this.f1106t = videoBean;
    }

    public void getCommentList() {
        try {
            this.f1108v.m20141a();
            HttpUtil.m9722c(this.f1106t.getId(), this.f1104r, new C0740d());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R.layout.custom_bottom_comment_popup;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (XPopupUtils.m4759b(getContext()) * 0.6f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: l */
    public void mo18626l() {
        super.mo18626l();
        try {
            if (this.f1106t != null) {
                this.f1105s = (TextView) findViewById(R.id.text_comment);
                this.f1107u = (TextView) findViewById(R.id.tv_context);
                this.f1102p = (RecyclerView) findViewById(R.id.recyclerView);
                this.f1103q = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
                this.f1103q.m18540a(SmartRefreshLayoutUtil.m9579b(getContext()));
                this.f1103q.m18542a(SmartRefreshLayoutUtil.m9581a(getContext()));
                findViewById(R.id.image_close).setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.u
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VideoCommentDialog.this.m20544a(view);
                    }
                });
                this.f1102p.setLayoutManager(new LinearLayoutManager(getContext()));
                this.f1107u.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.s
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VideoCommentDialog.this.m20540b(view);
                    }
                });
                this.f1105s.setText(String.format("%s條評論", NumberUtil.m9067a(this.f1106t.getComment(), 1)));
                this.f1103q.m18537a((OnRefreshListener) this);
                this.f1103q.m18538a((OnLoadMoreListener) this);
                LogUtil.m9410a("BL_DIALOG_VIDEO_COMMENT");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: n */
    public void mo18625n() {
        super.mo18625n();
        try {
            this.f1108v = (MultipleStatusLayout) findViewById(R.id.multipleStatusLayout);
            this.f1108v.m20139a(R.layout.layout_empty_view, MultipleStatusLayout.f1557q);
            this.f1108v.m20133b(R.layout.layout_error_view, MultipleStatusLayout.f1557q);
            this.f1108v.m20127d(R.layout.layout_no_network_view, MultipleStatusLayout.f1557q);
            this.f1108v.m20141a();
            this.f1108v.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.f.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoCommentDialog.this.m20538c(view);
                }
            });
            this.f1103q.m18551a();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: q */
    public final void m20534q() {
        this.f1109w = false;
        this.f1103q.m18524d();
        this.f1103q.m18534b();
    }

    /* renamed from: r */
    public void m20533r() {
        if (!this.f1109w && this.f1110x) {
            this.f1109w = true;
            getCommentList();
        }
    }

    /* renamed from: s */
    public final void m20532s() {
        if (!this.f1109w) {
            this.f1109w = true;
            this.f1104r = 1;
            this.f1103q.m18522d(true);
            this.f1103q.m18515g();
            this.f1110x = true;
            getCommentList();
        }
    }

    /* renamed from: t */
    public final void m20531t() {
        DialogUtil.m9453a(getContext(), CustomWordUtil.m9463a((int) R.string.str_tips), CustomWordUtil.m9463a((int) R.string.become_member_to_comment_hint), CustomWordUtil.m9463a((int) R.string.no_need), CustomWordUtil.m9463a((int) R.string.str_become_vip), false, false, new C0738b());
    }

    /* renamed from: b */
    public /* synthetic */ void m20540b(View view) {
        m20541a(false, "");
    }

    /* renamed from: c */
    public /* synthetic */ void m20538c(View view) {
        m20532s();
    }

    /* renamed from: a */
    public /* synthetic */ void m20544a(View view) {
        mo18613c();
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(RefreshLayout jVar) {
        m20532s();
    }

    /* renamed from: a */
    public void m20541a(boolean z, String str) {
        try {
            new CommentEditTextDialog(getContext(), z, str, new C0737a()).show(((AppCompatActivity) getContext()).getSupportFragmentManager(), "dialog");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: com.blmvl.blvl.dialog.VideoCommentDialog$a */
    /* loaded from: classes.dex */
    public class C0737a implements CommentEditTextDialog.AbstractC0731b {
        public C0737a() {
        }

        @Override // com.blmvl.blvl.dialog.CommentEditTextDialog.AbstractC0731b
        /* renamed from: a */
        public void mo10105a(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    UserBean user = AppUser.getInstance().getUser();
                    if (user == null || !user.isRealVip()) {
                        VideoCommentDialog.this.m20531t();
                        C4757b.m4784a(VideoCommentDialog.this);
                    } else {
                        VideoCommentDialog.this.m20545a(VideoCommentDialog.this.f1106t.getId(), str, 0);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.blmvl.blvl.dialog.CommentEditTextDialog.AbstractC0731b
        /* renamed from: a */
        public void mo10106a(SaoTalkOptionBean saoTalkOptionBean) {
            try {
                VideoCommentDialog.this.m20545a(VideoCommentDialog.this.f1106t.getId(), saoTalkOptionBean.getTips(), saoTalkOptionBean.getId());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final void m20545a(int i, String str, int i2) {
        HttpUtil.m9777a(i, str, i2, new C0739c());
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener
    /* renamed from: a */
    public void mo4730a(RefreshLayout jVar) {
        m20533r();
    }
}
