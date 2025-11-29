package com.limit.cache.dialog;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.ApplicationC3307b;
import com.basics.frame.dialog.BaseBottomSheetDialog;
import com.gyf.immersionbar.C5062h;
import com.limit.shortvideo.common.CommentAdapter;
import com.limit.shortvideo.p348dc.Comment;
import com.limit.shortvideo.p348dc.ShortVideoComment;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6174e;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p091j.C1425a;
import p063c.p089d.p090a.p092k.C1430a;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p242k.p243a.p244e.AbstractC3141d;
import p063c.p242k.p243a.p244e.C3140c;
import p393d.p394a.p398o.AbstractC6901b;

/* loaded from: classes.dex */
public class ShortVideoCommentDialog extends BaseBottomSheetDialog implements AbstractC6174e {

    /* renamed from: d */
    private String f20851d;

    /* renamed from: e */
    private String f20852e;

    /* renamed from: f */
    private String f20853f;

    /* renamed from: g */
    private RecyclerView f20854g;

    /* renamed from: h */
    private TextView f20855h;

    /* renamed from: i */
    private View f20856i;

    /* renamed from: j */
    private CommentAdapter f20857j;

    /* renamed from: l */
    private TextView f20859l;

    /* renamed from: m */
    private Activity f20860m;

    /* renamed from: o */
    private ProgressBar f20862o;

    /* renamed from: p */
    private boolean f20863p;

    /* renamed from: q */
    private SmartRefreshLayout f20864q;

    /* renamed from: r */
    private boolean f20865r;

    /* renamed from: s */
    private ConstraintLayout f20866s;

    /* renamed from: k */
    private List<Comment> f20858k = new ArrayList();

    /* renamed from: n */
    private int f20861n = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.ShortVideoCommentDialog$a */
    /* loaded from: classes.dex */
    public class C5397a extends AbstractC3141d<ShortVideoComment> {
        C5397a(Activity activity, boolean z) {
            super(activity, z);
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            super.mo10572a(th);
            ShortVideoCommentDialog.this.f20862o.setVisibility(8);
            ShortVideoCommentDialog.this.f20857j.setEmptyView(C1444i.m7370c(ShortVideoCommentDialog.this.f20860m, ShortVideoCommentDialog.this.f20854g));
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d, p393d.p394a.AbstractC6887j
        /* renamed from: b */
        public void mo10573b(AbstractC6901b abstractC6901b) {
            super.mo10573b(abstractC6901b);
            if (ShortVideoCommentDialog.this.f20865r) {
                ShortVideoCommentDialog.this.f20862o.setVisibility(0);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: i */
        public void mo10577g(ShortVideoComment shortVideoComment) {
            List<Comment> comment = shortVideoComment.getComment();
            ShortVideoCommentDialog.this.f20862o.setVisibility(8);
            ShortVideoCommentDialog.this.f20864q.mo22393w();
            ShortVideoCommentDialog.this.f20864q.mo22382r();
            ShortVideoCommentDialog.this.f20863p = true;
            if (ShortVideoCommentDialog.this.f20861n == 1) {
                ShortVideoCommentDialog.this.f20857j.setNewData(comment);
                ShortVideoCommentDialog.this.f20858k.clear();
                ShortVideoCommentDialog.this.f20858k.addAll(comment);
            } else {
                ShortVideoCommentDialog.this.f20857j.addData((Collection) comment);
            }
            if (comment.isEmpty() || comment.size() < 20) {
                ShortVideoCommentDialog.this.f20864q.mo22392v();
            }
            if (comment.isEmpty()) {
                ShortVideoCommentDialog.this.f20857j.setEmptyView(C1444i.m7370c(ShortVideoCommentDialog.this.f20860m, ShortVideoCommentDialog.this.f20854g));
            }
            C1444i.m7378k(shortVideoComment.getCount() + "条评论", ShortVideoCommentDialog.this.f20855h);
            ShortVideoCommentDialog.this.f20851d = shortVideoComment.getCount();
        }
    }

    public ShortVideoCommentDialog(String str, String str2, String str3) {
        this.f20852e = str;
        this.f20853f = str2;
        this.f20851d = str3;
    }

    /* renamed from: Y */
    private void m24089Y() {
        C3140c.m14823c().mo10586g(this.f20852e, this.f20861n).mo24599k(C1459v.m7424f((RxAppCompatActivity) this.f20860m)).mo24598d(new C5397a(this.f20860m, false));
    }

    /* renamed from: Z */
    private void m24090Z() {
        this.f20854g = (RecyclerView) this.f20856i.findViewById(R.id.recyclerView);
        this.f20855h = (TextView) this.f20856i.findViewById(R.id.tv_title);
        this.f20859l = (TextView) this.f20856i.findViewById(R.id.et_input);
        this.f20862o = (ProgressBar) this.f20856i.findViewById(R.id.pb_loading);
        this.f20864q = (SmartRefreshLayout) this.f20856i.findViewById(R.id.mRefresh);
        this.f20866s = (ConstraintLayout) this.f20856i.findViewById(R.id.csl);
        View findViewById = this.f20856i.findViewById(R.id.fl_comment);
        this.f20854g.setLayoutManager(new LinearLayoutManager(getContext()));
        CommentAdapter commentAdapter = new CommentAdapter(this.f20858k);
        this.f20857j = commentAdapter;
        commentAdapter.bindToRecyclerView(this.f20854g);
        this.f20864q.mo22351J(false);
        C1444i.m7378k(this.f20851d + "条评论", this.f20855h);
        if (C1425a.f6837h) {
            findViewById.setVisibility(0);
        } else {
            findViewById.setVisibility(8);
        }
        this.f20859l.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoCommentDialog.this.mo20905b0(view);
            }
        });
        this.f20864q.mo22352K(false);
        this.f20864q.mo22350I(true);
        this.f20864q.mo22354M(this);
        if (!this.f20858k.isEmpty() && this.f20858k.size() < 20) {
            this.f20864q.mo22392v();
        }
        if (!this.f20863p) {
            this.f20865r = true;
            m24089Y();
        } else if (!this.f20858k.isEmpty()) {
        } else {
            this.f20857j.setEmptyView(C1444i.m7370c(this.f20860m, this.f20854g));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public /* synthetic */ void mo20905b0(View view) {
        new InputDialogFragment(this.f20852e, this.f20853f).show(getChildFragmentManager(), "inputDialog");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.dialog.BaseBottomSheetDialog
    /* renamed from: M */
    public int mo12496M() {
        return this.f20866s.getLayoutParams().height;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f20860m = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.dialog_comment, viewGroup);
        this.f20856i = inflate;
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7759c.m32683c().mo26427r(this);
    }

    @AbstractC7775m
    public void onSendCommentEvent(C1430a c1430a) {
        this.f20851d = (Integer.parseInt(this.f20851d) + 1) + "";
        String avatar = ApplicationC3307b.f13548a.mo12205h().getAvatar();
        this.f20857j.addData(0, (int) new Comment("", "", ApplicationC3307b.f13548a.mo12205h().getNick_name(), c1430a.mo6750a(), avatar == null ? "" : avatar, 0, "刚刚"));
        C1444i.m7378k(this.f20851d + "条评论", this.f20855h);
        this.f20854g.mo3905t1(0);
        this.f20865r = false;
        m24089Y();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C5062h.m22687r0(this).mo18432E();
        C7759c.m32683c().mo26426p(this);
        m24090Z();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
    /* renamed from: p */
    public void mo20881p(AbstractC6163f abstractC6163f) {
        this.f20861n++;
        this.f20865r = false;
        m24089Y();
    }
}
