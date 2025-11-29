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
import com.basics.frame.dialog.BaseBottomSheetDialog;
import com.gyf.immersionbar.C5087h;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.adapter.VideoCommentAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.SendCommentEvent;
import com.limit.cache.bean.VideoComment;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6201e;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1462i;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1482y;
import p392d.p393a.p397o.AbstractC6928b;

/* loaded from: classes.dex */
public class CommentDialog extends BaseBottomSheetDialog implements AbstractC6201e {

    /* renamed from: d */
    private String f22931d;

    /* renamed from: e */
    private String f22932e;

    /* renamed from: f */
    private RecyclerView f22933f;

    /* renamed from: g */
    private TextView f22934g;

    /* renamed from: h */
    private View f22935h;

    /* renamed from: i */
    private VideoCommentAdapter f22936i;

    /* renamed from: k */
    private TextView f22938k;

    /* renamed from: l */
    private Activity f22939l;

    /* renamed from: n */
    private ProgressBar f22941n;

    /* renamed from: o */
    private boolean f22942o;

    /* renamed from: p */
    private SmartRefreshLayout f22943p;

    /* renamed from: q */
    private boolean f22944q;

    /* renamed from: r */
    private ConstraintLayout f22945r;

    /* renamed from: j */
    private List<VideoComment> f22937j = new ArrayList();

    /* renamed from: m */
    private int f22940m = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.CommentDialog$a */
    /* loaded from: classes.dex */
    public class C5408a extends AbstractC5471c<ListEntity<VideoComment>> {
        C5408a(Activity activity, boolean z) {
            super(activity, z);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            super.mo216a(th);
            CommentDialog.this.f22941n.setVisibility(8);
            CommentDialog.this.f22936i.setEmptyView(C1462i.m20671b(CommentDialog.this.f22939l, CommentDialog.this.f22933f));
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: b */
        public void mo215b(AbstractC6928b abstractC6928b) {
            super.mo215b(abstractC6928b);
            if (CommentDialog.this.f22944q) {
                CommentDialog.this.f22941n.setVisibility(0);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<VideoComment> listEntity) {
            CommentDialog.this.f22941n.setVisibility(8);
            CommentDialog.this.f22942o = true;
            List<VideoComment> list = listEntity.getList();
            if (list.isEmpty()) {
                CommentDialog.this.f22943p.m5120r();
                CommentDialog.this.f22943p.m5142I(false);
                CommentDialog.this.f22936i.setEmptyView(C1462i.m20671b(CommentDialog.this.f22939l, CommentDialog.this.f22933f));
                return;
            }
            if (CommentDialog.this.f22940m == 1) {
                CommentDialog.this.f22943p.m5115w();
                CommentDialog.this.f22937j.clear();
            } else {
                CommentDialog.this.f22943p.m5120r();
                CommentDialog.this.f22943p.m5142I(true);
            }
            CommentDialog.this.f22937j.addAll(list);
            if (CommentDialog.this.f22936i != null) {
                CommentDialog.this.f22936i.notifyDataSetChanged();
            }
            if (list.size() >= 10) {
                return;
            }
            CommentDialog.this.f22943p.m5142I(false);
        }
    }

    public CommentDialog(String str, String str2) {
        this.f22932e = str;
        this.f22931d = str2;
    }

    /* renamed from: W */
    private void m7360W() {
        C5482i.m7101b().m7156f0(this.f22932e, this.f22940m).m2454k(C1477v.m20621f((RxAppCompatActivity) this.f22939l)).mo2376d(new C5408a(this.f22939l, false));
    }

    /* renamed from: X */
    private void m7359X() {
        this.f22933f = (RecyclerView) this.f22935h.findViewById(R.id.recyclerView);
        this.f22934g = (TextView) this.f22935h.findViewById(R.id.tv_title);
        this.f22938k = (TextView) this.f22935h.findViewById(R.id.et_input);
        this.f22941n = (ProgressBar) this.f22935h.findViewById(R.id.pb_loading);
        this.f22943p = (SmartRefreshLayout) this.f22935h.findViewById(R.id.mRefresh);
        this.f22945r = (ConstraintLayout) this.f22935h.findViewById(R.id.csl);
        this.f22933f.setLayoutManager(new LinearLayoutManager(getContext()));
        VideoCommentAdapter videoCommentAdapter = new VideoCommentAdapter(this.f22937j);
        this.f22936i = videoCommentAdapter;
        videoCommentAdapter.bindToRecyclerView(this.f22933f);
        this.f22943p.m5141J(false);
        C1462i.m20662k(this.f22931d + "条评论", this.f22934g);
        this.f22938k.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommentDialog.this.m7357Z(view);
            }
        });
        this.f22943p.m5140K(false);
        this.f22943p.m5142I(true);
        this.f22943p.m5138M(this);
        if (!this.f22942o) {
            this.f22944q = true;
            m7360W();
        } else if (!this.f22937j.isEmpty()) {
        } else {
            this.f22936i.setEmptyView(C1462i.m20671b(this.f22939l, this.f22933f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public /* synthetic */ void m7357Z(View view) {
        new VideoInputDialogFragment(this.f22932e).show(getChildFragmentManager(), "inputDialog");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.dialog.BaseBottomSheetDialog
    /* renamed from: M */
    public int mo5984M() {
        return this.f22945r.getLayoutParams().height;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f22939l = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.dialog_comment, viewGroup);
        this.f22935h = inflate;
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7786c.m177c().m162r(this);
    }

    @AbstractC7802m
    public void onSendCommentEvent(SendCommentEvent sendCommentEvent) {
        int i = 1;
        if (C1482y.m20587k(this.f22931d)) {
            this.f22931d = (Integer.parseInt(this.f22931d) + 1) + "";
        }
        VideoCommentAdapter videoCommentAdapter = this.f22936i;
        String content = sendCommentEvent.getContent();
        String str = this.f22931d;
        String nick_name = ApplicationC5344b.f22811h.m14601h().getNick_name();
        String avatar = ApplicationC5344b.f22811h.m14601h().getAvatar();
        String m20668e = C1462i.m20668e(System.currentTimeMillis(), false);
        int sex = ApplicationC5344b.f22811h.m14601h().getSex();
        int i2 = ApplicationC5344b.f22811h.m14598k() ? 1 : 2;
        if (!ApplicationC5344b.f22811h.m14599j()) {
            i = 2;
        }
        videoCommentAdapter.addData(0, (int) new VideoComment("", content, "0", str, "", nick_name, avatar, m20668e, sex, i2, i, 0));
        C1462i.m20662k(this.f22931d + "条评论", this.f22934g);
        this.f22933f.m23695t1(0);
        this.f22944q = false;
        m7360W();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C5087h.m8389r0(this).m8445E();
        C7786c.m177c().m164p(this);
        m7359X();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
    /* renamed from: p */
    public void mo5098p(AbstractC6190f abstractC6190f) {
        this.f22940m++;
        this.f22944q = false;
        m7360W();
    }
}
