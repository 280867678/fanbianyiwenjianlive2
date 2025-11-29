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
import com.basics.frame.base.ApplicationC3387b;
import com.basics.frame.dialog.BaseBottomSheetDialog;
import com.gyf.immersionbar.C5160h;
import com.limit.shortvideo.common.CommentAdapter;
import com.limit.shortvideo.p352dc.Comment;
import com.limit.shortvideo.p352dc.ShortVideoComment;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6543e;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p091j.C1452a;
import p063c.p089d.p090a.p092k.C1461a;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p244l.p245a.p246e.AbstractC3183d;
import p063c.p244l.p245a.p246e.C3182c;
import p397d.p398a.p402o.AbstractC7270b;

/* loaded from: classes.dex */
public class ShortVideoCommentDialog extends BaseBottomSheetDialog implements AbstractC6543e {

    /* renamed from: d */
    private String f23298d;

    /* renamed from: e */
    private String f23299e;

    /* renamed from: f */
    private String f23300f;

    /* renamed from: g */
    private RecyclerView f23301g;

    /* renamed from: h */
    private TextView f23302h;

    /* renamed from: i */
    private View f23303i;

    /* renamed from: j */
    private CommentAdapter f23304j;

    /* renamed from: l */
    private TextView f23306l;

    /* renamed from: m */
    private Activity f23307m;

    /* renamed from: o */
    private ProgressBar f23309o;

    /* renamed from: p */
    private boolean f23310p;

    /* renamed from: q */
    private SmartRefreshLayout f23311q;

    /* renamed from: r */
    private boolean f23312r;

    /* renamed from: s */
    private ConstraintLayout f23313s;

    /* renamed from: k */
    private List<Comment> f23305k = new ArrayList();

    /* renamed from: n */
    private int f23308n = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.ShortVideoCommentDialog$a */
    /* loaded from: classes.dex */
    public class C5527a extends AbstractC3183d<ShortVideoComment> {
        C5527a(Activity activity, boolean z) {
            super(activity, z);
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            super.mo248a(th);
            ShortVideoCommentDialog.this.f23309o.setVisibility(8);
            ShortVideoCommentDialog.this.f23304j.setEmptyView(C1478j.m21689e(ShortVideoCommentDialog.this.f23307m, ShortVideoCommentDialog.this.f23301g));
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d, p397d.p398a.AbstractC7256j
        /* renamed from: b */
        public void mo247b(AbstractC7270b abstractC7270b) {
            super.mo247b(abstractC7270b);
            if (ShortVideoCommentDialog.this.f23312r) {
                ShortVideoCommentDialog.this.f23309o.setVisibility(0);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(ShortVideoComment shortVideoComment) {
            List<Comment> comment = shortVideoComment.getComment();
            ShortVideoCommentDialog.this.f23309o.setVisibility(8);
            ShortVideoCommentDialog.this.f23311q.m5242w();
            ShortVideoCommentDialog.this.f23311q.m5247r();
            ShortVideoCommentDialog.this.f23310p = true;
            if (ShortVideoCommentDialog.this.f23308n == 1) {
                ShortVideoCommentDialog.this.f23304j.setNewData(comment);
                ShortVideoCommentDialog.this.f23305k.clear();
                ShortVideoCommentDialog.this.f23305k.addAll(comment);
            } else {
                ShortVideoCommentDialog.this.f23304j.addData((Collection) comment);
            }
            if (comment.isEmpty() || comment.size() < 20) {
                ShortVideoCommentDialog.this.f23311q.m5243v();
            }
            if (comment.isEmpty()) {
                ShortVideoCommentDialog.this.f23304j.setEmptyView(C1478j.m21689e(ShortVideoCommentDialog.this.f23307m, ShortVideoCommentDialog.this.f23301g));
            }
            C1478j.m21679o(shortVideoComment.getCount() + "条评论", ShortVideoCommentDialog.this.f23302h);
            ShortVideoCommentDialog.this.f23298d = shortVideoComment.getCount();
        }
    }

    public ShortVideoCommentDialog(String str, String str2, String str3) {
        this.f23299e = str;
        this.f23300f = str2;
        this.f23298d = str3;
    }

    /* renamed from: d0 */
    private void m8041d0() {
        C3182c.m15947d().m15928k(this.f23299e, this.f23308n).m2583k(C1493w.m21634f((RxAppCompatActivity) this.f23307m)).mo2505d(new C5527a(this.f23307m, false));
    }

    /* renamed from: e0 */
    private void m8040e0() {
        this.f23301g = (RecyclerView) this.f23303i.findViewById(R.id.recyclerView);
        this.f23302h = (TextView) this.f23303i.findViewById(R.id.tv_title);
        this.f23306l = (TextView) this.f23303i.findViewById(R.id.et_input);
        this.f23309o = (ProgressBar) this.f23303i.findViewById(R.id.pb_loading);
        this.f23311q = (SmartRefreshLayout) this.f23303i.findViewById(R.id.mRefresh);
        this.f23313s = (ConstraintLayout) this.f23303i.findViewById(R.id.csl);
        View findViewById = this.f23303i.findViewById(R.id.fl_comment);
        this.f23301g.setLayoutManager(new LinearLayoutManager(getContext()));
        CommentAdapter commentAdapter = new CommentAdapter(this.f23305k);
        this.f23304j = commentAdapter;
        commentAdapter.bindToRecyclerView(this.f23301g);
        this.f23311q.m5268J(false);
        C1478j.m21679o(this.f23298d + "条评论", this.f23302h);
        if (C1452a.f6837i) {
            findViewById.setVisibility(0);
        } else {
            findViewById.setVisibility(8);
        }
        this.f23306l.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoCommentDialog.this.m8038g0(view);
            }
        });
        this.f23311q.m5267K(false);
        this.f23311q.m5269I(true);
        this.f23311q.m5265M(this);
        if (!this.f23305k.isEmpty() && this.f23305k.size() < 20) {
            this.f23311q.m5243v();
        }
        if (!this.f23310p) {
            this.f23312r = true;
            m8041d0();
        } else if (!this.f23305k.isEmpty()) {
        } else {
            this.f23304j.setEmptyView(C1478j.m21689e(this.f23307m, this.f23301g));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f0 */
    public /* synthetic */ void m8038g0(View view) {
        new InputDialogFragment(this.f23299e, this.f23300f).show(getChildFragmentManager(), "inputDialog");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.dialog.BaseBottomSheetDialog
    /* renamed from: Q */
    public int mo6258Q() {
        return this.f23313s.getLayoutParams().height;
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
    /* renamed from: l */
    public void mo5225l(AbstractC6532f abstractC6532f) {
        this.f23308n++;
        this.f23312r = false;
        m8041d0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f23307m = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.dialog_comment, viewGroup);
        this.f23303i = inflate;
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @AbstractC8178m
    public void onSendCommentEvent(C1461a c1461a) {
        this.f23298d = (Integer.parseInt(this.f23298d) + 1) + "";
        String avatar = ApplicationC3387b.f13696a.m15538h().getAvatar();
        this.f23304j.addData(0, (int) new Comment("", "", ApplicationC3387b.f13696a.m15538h().getNick_name(), c1461a.m21734a(), avatar == null ? "" : avatar, 0, "刚刚"));
        C1478j.m21679o(this.f23298d + "条评论", this.f23302h);
        this.f23301g.m24726u1(0);
        this.f23312r = false;
        m8041d0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C5160h.m9299r0(this).m9355E();
        C8162c.m177c().m164p(this);
        m8040e0();
    }
}
