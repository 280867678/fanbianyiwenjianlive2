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
import com.gyf.immersionbar.C5062h;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.adapter.VideoCommentAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.SendCommentEvent;
import com.limit.cache.bean.VideoComment;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6174e;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1464y;
import p393d.p394a.p398o.AbstractC6901b;

/* loaded from: classes.dex */
public class CommentDialog extends BaseBottomSheetDialog implements AbstractC6174e {

    /* renamed from: d */
    private String f20778d;

    /* renamed from: e */
    private String f20779e;

    /* renamed from: f */
    private RecyclerView f20780f;

    /* renamed from: g */
    private TextView f20781g;

    /* renamed from: h */
    private View f20782h;

    /* renamed from: i */
    private VideoCommentAdapter f20783i;

    /* renamed from: k */
    private TextView f20785k;

    /* renamed from: l */
    private Activity f20786l;

    /* renamed from: n */
    private ProgressBar f20788n;

    /* renamed from: o */
    private boolean f20789o;

    /* renamed from: p */
    private SmartRefreshLayout f20790p;

    /* renamed from: q */
    private boolean f20791q;

    /* renamed from: r */
    private ConstraintLayout f20792r;

    /* renamed from: j */
    private List<VideoComment> f20784j = new ArrayList();

    /* renamed from: m */
    private int f20787m = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.CommentDialog$a */
    /* loaded from: classes.dex */
    public class C5383a extends AbstractC5445c<ListEntity<VideoComment>> {
        C5383a(Activity activity, boolean z) {
            super(activity, z);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            super.mo10572a(th);
            CommentDialog.this.f20788n.setVisibility(8);
            CommentDialog.this.f20783i.setEmptyView(C1444i.m7369b(CommentDialog.this.f20786l, CommentDialog.this.f20780f));
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: b */
        public void mo10573b(AbstractC6901b abstractC6901b) {
            super.mo10573b(abstractC6901b);
            if (CommentDialog.this.f20791q) {
                CommentDialog.this.f20788n.setVisibility(0);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<VideoComment> listEntity) {
            CommentDialog.this.f20788n.setVisibility(8);
            CommentDialog.this.f20789o = true;
            List<VideoComment> list = listEntity.getList();
            if (list.isEmpty()) {
                CommentDialog.this.f20790p.mo22382r();
                CommentDialog.this.f20790p.mo22350I(false);
                CommentDialog.this.f20783i.setEmptyView(C1444i.m7369b(CommentDialog.this.f20786l, CommentDialog.this.f20780f));
                return;
            }
            if (CommentDialog.this.f20787m == 1) {
                CommentDialog.this.f20790p.mo22393w();
                CommentDialog.this.f20784j.clear();
            } else {
                CommentDialog.this.f20790p.mo22382r();
                CommentDialog.this.f20790p.mo22350I(true);
            }
            CommentDialog.this.f20784j.addAll(list);
            if (CommentDialog.this.f20783i != null) {
                CommentDialog.this.f20783i.notifyDataSetChanged();
            }
            if (list.size() >= 10) {
                return;
            }
            CommentDialog.this.f20790p.mo22350I(false);
        }
    }

    public CommentDialog(String str, String str2) {
        this.f20779e = str;
        this.f20778d = str2;
    }

    /* renamed from: W */
    private void m23985W() {
        C5456i.m24297b().mo21035f0(this.f20779e, this.f20787m).mo24599k(C1459v.m7424f((RxAppCompatActivity) this.f20786l)).mo24598d(new C5383a(this.f20786l, false));
    }

    /* renamed from: X */
    private void m23986X() {
        this.f20780f = (RecyclerView) this.f20782h.findViewById(R.id.recyclerView);
        this.f20781g = (TextView) this.f20782h.findViewById(R.id.tv_title);
        this.f20785k = (TextView) this.f20782h.findViewById(R.id.et_input);
        this.f20788n = (ProgressBar) this.f20782h.findViewById(R.id.pb_loading);
        this.f20790p = (SmartRefreshLayout) this.f20782h.findViewById(R.id.mRefresh);
        this.f20792r = (ConstraintLayout) this.f20782h.findViewById(R.id.csl);
        this.f20780f.setLayoutManager(new LinearLayoutManager(getContext()));
        VideoCommentAdapter videoCommentAdapter = new VideoCommentAdapter(this.f20784j);
        this.f20783i = videoCommentAdapter;
        videoCommentAdapter.bindToRecyclerView(this.f20780f);
        this.f20790p.mo22351J(false);
        C1444i.m7378k(this.f20778d + "条评论", this.f20781g);
        this.f20785k.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommentDialog.this.mo20879Z(view);
            }
        });
        this.f20790p.mo22352K(false);
        this.f20790p.mo22350I(true);
        this.f20790p.mo22354M(this);
        if (!this.f20789o) {
            this.f20791q = true;
            m23985W();
        } else if (!this.f20784j.isEmpty()) {
        } else {
            this.f20783i.setEmptyView(C1444i.m7369b(this.f20786l, this.f20780f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public /* synthetic */ void mo20879Z(View view) {
        new VideoInputDialogFragment(this.f20779e).show(getChildFragmentManager(), "inputDialog");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.dialog.BaseBottomSheetDialog
    /* renamed from: M */
    public int mo12496M() {
        return this.f20792r.getLayoutParams().height;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f20786l = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.dialog_comment, viewGroup);
        this.f20782h = inflate;
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7759c.m32683c().mo26427r(this);
    }

    @AbstractC7775m
    public void onSendCommentEvent(SendCommentEvent sendCommentEvent) {
        int i = 1;
        if (C1464y.m7458k(this.f20778d)) {
            this.f20778d = (Integer.parseInt(this.f20778d) + 1) + "";
        }
        VideoCommentAdapter videoCommentAdapter = this.f20783i;
        String content = sendCommentEvent.getContent();
        String str = this.f20778d;
        String nick_name = ApplicationC5319b.f20658h.mo12205h().getNick_name();
        String avatar = ApplicationC5319b.f20658h.mo12205h().getAvatar();
        String m7372e = C1444i.m7372e(System.currentTimeMillis(), false);
        int sex = ApplicationC5319b.f20658h.mo12205h().getSex();
        int i2 = ApplicationC5319b.f20658h.mo12208k() ? 1 : 2;
        if (!ApplicationC5319b.f20658h.mo12207j()) {
            i = 2;
        }
        videoCommentAdapter.addData(0, (int) new VideoComment("", content, "0", str, "", nick_name, avatar, m7372e, sex, i2, i, 0));
        C1444i.m7378k(this.f20778d + "条评论", this.f20781g);
        this.f20780f.mo3905t1(0);
        this.f20791q = false;
        m23985W();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C5062h.m22687r0(this).mo18432E();
        C7759c.m32683c().mo26426p(this);
        m23986X();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
    /* renamed from: p */
    public void mo20881p(AbstractC6163f abstractC6163f) {
        this.f20787m++;
        this.f20791q = false;
        m23985W();
    }
}
