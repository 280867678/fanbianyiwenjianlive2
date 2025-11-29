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
import com.gyf.immersionbar.C5160h;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.adapter.VideoCommentAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.SendCommentEvent;
import com.limit.cache.bean.VideoComment;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6543e;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1493w;
import p397d.p398a.p402o.AbstractC7270b;

/* loaded from: classes.dex */
public class CommentDialog extends BaseBottomSheetDialog implements AbstractC6543e {

    /* renamed from: d */
    private String f23211d;

    /* renamed from: e */
    private String f23212e;

    /* renamed from: f */
    private RecyclerView f23213f;

    /* renamed from: g */
    private TextView f23214g;

    /* renamed from: h */
    private View f23215h;

    /* renamed from: i */
    private VideoCommentAdapter f23216i;

    /* renamed from: k */
    private TextView f23218k;

    /* renamed from: l */
    private Activity f23219l;

    /* renamed from: n */
    private ProgressBar f23221n;

    /* renamed from: o */
    private boolean f23222o;

    /* renamed from: p */
    private SmartRefreshLayout f23223p;

    /* renamed from: q */
    private boolean f23224q;

    /* renamed from: r */
    private ConstraintLayout f23225r;

    /* renamed from: j */
    private List<VideoComment> f23217j = new ArrayList();

    /* renamed from: m */
    private int f23220m = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.dialog.CommentDialog$a */
    /* loaded from: classes.dex */
    public class C5508a extends AbstractC5583c<ListEntity<VideoComment>> {
        C5508a(Activity activity, boolean z) {
            super(activity, z);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            super.mo248a(th);
            CommentDialog.this.f23221n.setVisibility(8);
            CommentDialog.this.f23216i.setEmptyView(C1478j.m21690d(CommentDialog.this.f23219l, CommentDialog.this.f23213f));
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: b */
        public void mo247b(AbstractC7270b abstractC7270b) {
            super.mo247b(abstractC7270b);
            if (CommentDialog.this.f23224q) {
                CommentDialog.this.f23221n.setVisibility(0);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<VideoComment> listEntity) {
            CommentDialog.this.f23221n.setVisibility(8);
            CommentDialog.this.f23222o = true;
            List<VideoComment> list = listEntity.getList();
            if (list.isEmpty()) {
                CommentDialog.this.f23223p.m5247r();
                CommentDialog.this.f23223p.m5269I(false);
                CommentDialog.this.f23216i.setEmptyView(C1478j.m21690d(CommentDialog.this.f23219l, CommentDialog.this.f23213f));
                return;
            }
            if (CommentDialog.this.f23220m == 1) {
                CommentDialog.this.f23223p.m5242w();
                CommentDialog.this.f23217j.clear();
            } else {
                CommentDialog.this.f23223p.m5247r();
                CommentDialog.this.f23223p.m5269I(true);
            }
            CommentDialog.this.f23217j.addAll(list);
            if (CommentDialog.this.f23216i != null) {
                CommentDialog.this.f23216i.notifyDataSetChanged();
            }
            if (list.size() >= 10) {
                return;
            }
            CommentDialog.this.f23223p.m5269I(false);
        }
    }

    public CommentDialog(String str, String str2) {
        this.f23212e = str;
        this.f23211d = str2;
    }

    /* renamed from: b0 */
    private void m8151b0() {
        C5594i.m7839b().m7864u0(this.f23212e, this.f23220m).m2583k(C1493w.m21634f((RxAppCompatActivity) this.f23219l)).mo2505d(new C5508a(this.f23219l, false));
    }

    /* renamed from: c0 */
    private void m8150c0() {
        this.f23213f = (RecyclerView) this.f23215h.findViewById(R.id.recyclerView);
        this.f23214g = (TextView) this.f23215h.findViewById(R.id.tv_title);
        this.f23218k = (TextView) this.f23215h.findViewById(R.id.et_input);
        this.f23221n = (ProgressBar) this.f23215h.findViewById(R.id.pb_loading);
        this.f23223p = (SmartRefreshLayout) this.f23215h.findViewById(R.id.mRefresh);
        this.f23225r = (ConstraintLayout) this.f23215h.findViewById(R.id.csl);
        this.f23213f.setLayoutManager(new LinearLayoutManager(getContext()));
        VideoCommentAdapter videoCommentAdapter = new VideoCommentAdapter(this.f23217j);
        this.f23216i = videoCommentAdapter;
        videoCommentAdapter.bindToRecyclerView(this.f23213f);
        this.f23223p.m5268J(false);
        C1478j.m21679o(this.f23211d + "条评论", this.f23214g);
        this.f23218k.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommentDialog.this.m8148e0(view);
            }
        });
        this.f23223p.m5267K(false);
        this.f23223p.m5269I(true);
        this.f23223p.m5265M(this);
        if (!this.f23222o) {
            this.f23224q = true;
            m8151b0();
        } else if (!this.f23217j.isEmpty()) {
        } else {
            this.f23216i.setEmptyView(C1478j.m21690d(this.f23219l, this.f23213f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d0 */
    public /* synthetic */ void m8148e0(View view) {
        new VideoInputDialogFragment(this.f23212e).show(getChildFragmentManager(), "inputDialog");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.dialog.BaseBottomSheetDialog
    /* renamed from: Q */
    public int mo6258Q() {
        return this.f23225r.getLayoutParams().height;
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
    /* renamed from: l */
    public void mo5225l(AbstractC6532f abstractC6532f) {
        this.f23220m++;
        this.f23224q = false;
        m8151b0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f23219l = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.dialog_comment, viewGroup);
        this.f23215h = inflate;
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @AbstractC8178m
    public void onSendCommentEvent(SendCommentEvent sendCommentEvent) {
        int i = 1;
        if (C1465a0.m21719l(this.f23211d)) {
            this.f23211d = (Integer.parseInt(this.f23211d) + 1) + "";
        }
        VideoCommentAdapter videoCommentAdapter = this.f23216i;
        String content = sendCommentEvent.getContent();
        String str = this.f23211d;
        String nick_name = ApplicationC5437b.f23061h.m15538h().getNick_name();
        String avatar = ApplicationC5437b.f23061h.m15538h().getAvatar();
        String m21685i = C1478j.m21685i(System.currentTimeMillis(), false);
        int sex = ApplicationC5437b.f23061h.m15538h().getSex();
        int i2 = ApplicationC5437b.f23061h.m15535k() ? 1 : 2;
        if (!ApplicationC5437b.f23061h.m15536j()) {
            i = 2;
        }
        videoCommentAdapter.addData(0, (int) new VideoComment("", content, "0", str, "", nick_name, avatar, m21685i, sex, i2, i, 0));
        C1478j.m21679o(this.f23211d + "条评论", this.f23214g);
        this.f23213f.m24726u1(0);
        this.f23224q = false;
        m8151b0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C5160h.m9299r0(this).m9355E();
        C8162c.m177c().m164p(this);
        m8150c0();
    }
}
