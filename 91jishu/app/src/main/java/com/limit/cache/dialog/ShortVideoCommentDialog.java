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
import com.basics.frame.base.ApplicationC3325b;
import com.basics.frame.dialog.BaseBottomSheetDialog;
import com.gyf.immersionbar.C5087h;
import com.limit.shortvideo.common.CommentAdapter;
import com.limit.shortvideo.p347dc.Comment;
import com.limit.shortvideo.p347dc.ShortVideoComment;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6201e;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p091j.C1443a;
import p063c.p089d.p090a.p092k.C1448a;
import p063c.p089d.p090a.p093l.C1462i;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p242k.p243a.p244e.AbstractC3159d;
import p063c.p242k.p243a.p244e.C3158c;
import p392d.p393a.p397o.AbstractC6928b;

/* loaded from: classes.dex */
public class ShortVideoCommentDialog extends BaseBottomSheetDialog implements AbstractC6201e {

    /* renamed from: d */
    private String f23004d;

    /* renamed from: e */
    private String f23005e;

    /* renamed from: f */
    private String f23006f;

    /* renamed from: g */
    private RecyclerView f23007g;

    /* renamed from: h */
    private TextView f23008h;

    /* renamed from: i */
    private View f23009i;

    /* renamed from: j */
    private CommentAdapter f23010j;

    /* renamed from: l */
    private TextView f23012l;

    /* renamed from: m */
    private Activity f23013m;

    /* renamed from: o */
    private ProgressBar f23015o;

    /* renamed from: p */
    private boolean f23016p;

    /* renamed from: q */
    private SmartRefreshLayout f23017q;

    /* renamed from: r */
    private boolean f23018r;

    /* renamed from: s */
    private ConstraintLayout f23019s;

    /* renamed from: k */
    private List<Comment> f23011k = new ArrayList();

    /* renamed from: n */
    private int f23014n = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.ShortVideoCommentDialog$a */
    /* loaded from: classes.dex */
    public class C5422a extends AbstractC3159d<ShortVideoComment> {
        C5422a(Activity activity, boolean z) {
            super(activity, z);
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            super.mo216a(th);
            ShortVideoCommentDialog.this.f23015o.setVisibility(8);
            ShortVideoCommentDialog.this.f23010j.setEmptyView(C1462i.m20670c(ShortVideoCommentDialog.this.f23013m, ShortVideoCommentDialog.this.f23007g));
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d, p392d.p393a.AbstractC6914j
        /* renamed from: b */
        public void mo215b(AbstractC6928b abstractC6928b) {
            super.mo215b(abstractC6928b);
            if (ShortVideoCommentDialog.this.f23018r) {
                ShortVideoCommentDialog.this.f23015o.setVisibility(0);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: i */
        public void mo5436g(ShortVideoComment shortVideoComment) {
            List<Comment> comment = shortVideoComment.getComment();
            ShortVideoCommentDialog.this.f23015o.setVisibility(8);
            ShortVideoCommentDialog.this.f23017q.m5115w();
            ShortVideoCommentDialog.this.f23017q.m5120r();
            ShortVideoCommentDialog.this.f23016p = true;
            if (ShortVideoCommentDialog.this.f23014n == 1) {
                ShortVideoCommentDialog.this.f23010j.setNewData(comment);
                ShortVideoCommentDialog.this.f23011k.clear();
                ShortVideoCommentDialog.this.f23011k.addAll(comment);
            } else {
                ShortVideoCommentDialog.this.f23010j.addData((Collection) comment);
            }
            if (comment.isEmpty() || comment.size() < 20) {
                ShortVideoCommentDialog.this.f23017q.m5116v();
            }
            if (comment.isEmpty()) {
                ShortVideoCommentDialog.this.f23010j.setEmptyView(C1462i.m20670c(ShortVideoCommentDialog.this.f23013m, ShortVideoCommentDialog.this.f23007g));
            }
            C1462i.m20662k(shortVideoComment.getCount() + "条评论", ShortVideoCommentDialog.this.f23008h);
            ShortVideoCommentDialog.this.f23004d = shortVideoComment.getCount();
        }
    }

    public ShortVideoCommentDialog(String str, String str2, String str3) {
        this.f23005e = str;
        this.f23006f = str2;
        this.f23004d = str3;
    }

    /* renamed from: Y */
    private void m7278Y() {
        C3158c.m14947c().m14936g(this.f23005e, this.f23014n).m2454k(C1477v.m20621f((RxAppCompatActivity) this.f23013m)).mo2376d(new C5422a(this.f23013m, false));
    }

    /* renamed from: Z */
    private void m7277Z() {
        this.f23007g = (RecyclerView) this.f23009i.findViewById(R.id.recyclerView);
        this.f23008h = (TextView) this.f23009i.findViewById(R.id.tv_title);
        this.f23012l = (TextView) this.f23009i.findViewById(R.id.et_input);
        this.f23015o = (ProgressBar) this.f23009i.findViewById(R.id.pb_loading);
        this.f23017q = (SmartRefreshLayout) this.f23009i.findViewById(R.id.mRefresh);
        this.f23019s = (ConstraintLayout) this.f23009i.findViewById(R.id.csl);
        View findViewById = this.f23009i.findViewById(R.id.fl_comment);
        this.f23007g.setLayoutManager(new LinearLayoutManager(getContext()));
        CommentAdapter commentAdapter = new CommentAdapter(this.f23011k);
        this.f23010j = commentAdapter;
        commentAdapter.bindToRecyclerView(this.f23007g);
        this.f23017q.m5141J(false);
        C1462i.m20662k(this.f23004d + "条评论", this.f23008h);
        if (C1443a.f6843h) {
            findViewById.setVisibility(0);
        } else {
            findViewById.setVisibility(8);
        }
        this.f23012l.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoCommentDialog.this.m7275b0(view);
            }
        });
        this.f23017q.m5140K(false);
        this.f23017q.m5142I(true);
        this.f23017q.m5138M(this);
        if (!this.f23011k.isEmpty() && this.f23011k.size() < 20) {
            this.f23017q.m5116v();
        }
        if (!this.f23016p) {
            this.f23018r = true;
            m7278Y();
        } else if (!this.f23011k.isEmpty()) {
        } else {
            this.f23010j.setEmptyView(C1462i.m20670c(this.f23013m, this.f23007g));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public /* synthetic */ void m7275b0(View view) {
        new InputDialogFragment(this.f23005e, this.f23006f).show(getChildFragmentManager(), "inputDialog");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.dialog.BaseBottomSheetDialog
    /* renamed from: M */
    public int mo5984M() {
        return this.f23019s.getLayoutParams().height;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f23013m = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.dialog_comment, viewGroup);
        this.f23009i = inflate;
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7786c.m177c().m162r(this);
    }

    @AbstractC7802m
    public void onSendCommentEvent(C1448a c1448a) {
        this.f23004d = (Integer.parseInt(this.f23004d) + 1) + "";
        String avatar = ApplicationC3325b.f13554a.m14601h().getAvatar();
        this.f23010j.addData(0, (int) new Comment("", "", ApplicationC3325b.f13554a.m14601h().getNick_name(), c1448a.m20694a(), avatar == null ? "" : avatar, 0, "刚刚"));
        C1462i.m20662k(this.f23004d + "条评论", this.f23008h);
        this.f23007g.m23695t1(0);
        this.f23018r = false;
        m7278Y();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C5087h.m8389r0(this).m8445E();
        C7786c.m177c().m164p(this);
        m7277Z();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
    /* renamed from: p */
    public void mo5098p(AbstractC6190f abstractC6190f) {
        this.f23014n++;
        this.f23018r = false;
        m7278Y();
    }
}
