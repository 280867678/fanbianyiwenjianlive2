package com.limit.cache.dialog;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.dialog.AbsDialogFragment;
import com.blankj.utilcode.util.C3460l;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.adapter.MoviesCommentAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MoviesComment;
import com.limit.cache.bean.VideoReplyEvent;
import com.limit.cache.p341d.AbstractC5464b0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5582b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1471d0;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1493w;

/* loaded from: classes.dex */
public class MovieDiscussDialog extends AbsDialogFragment {

    /* renamed from: a */
    private Context f23271a;

    /* renamed from: b */
    private MoviesComment f23272b;

    /* renamed from: c */
    private String f23273c;

    /* renamed from: d */
    private RecyclerView f23274d;

    /* renamed from: e */
    ImageView f23275e;

    /* renamed from: f */
    TextView f23276f;

    /* renamed from: g */
    TextView f23277g;

    /* renamed from: h */
    TextView f23278h;

    /* renamed from: i */
    ImageView f23279i;

    /* renamed from: j */
    ImageView f23280j;

    /* renamed from: k */
    TextView f23281k;

    /* renamed from: l */
    SmartRefreshLayout f23282l;

    /* renamed from: m */
    private ImageView f23283m;

    /* renamed from: n */
    private EditText f23284n;

    /* renamed from: o */
    private int f23285o = 1;

    /* renamed from: p */
    private MoviesCommentAdapter f23286p;

    /* renamed from: q */
    private TextView f23287q;

    /* renamed from: com.limit.cache.dialog.MovieDiscussDialog$a */
    /* loaded from: classes.dex */
    public class C5520a implements AbstractC6546h {
        C5520a() {
            MovieDiscussDialog.this = r1;
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
        /* renamed from: l */
        public void mo5225l(AbstractC6532f abstractC6532f) {
            MovieDiscussDialog.m8081O(MovieDiscussDialog.this);
            MovieDiscussDialog.this.m8071Z();
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
        /* renamed from: p */
        public void mo5216p(AbstractC6532f abstractC6532f) {
            MovieDiscussDialog.this.f23285o = 1;
            MovieDiscussDialog.this.m8071Z();
        }
    }

    /* renamed from: com.limit.cache.dialog.MovieDiscussDialog$b */
    /* loaded from: classes.dex */
    public class C5521b implements AbstractC5464b0 {
        C5521b() {
            MovieDiscussDialog.this = r1;
        }

        @Override // com.limit.cache.p341d.AbstractC5464b0
        /* renamed from: E */
        public void mo5609E(LikeButton likeButton, int i) {
            C1467b0.m21713e(MovieDiscussDialog.this.f23271a, MovieDiscussDialog.this.getString(R.string.already_liked));
        }

        @Override // com.limit.cache.p341d.AbstractC5464b0
        /* renamed from: G */
        public void mo5608G(LikeButton likeButton, int i) {
            if (ApplicationC5437b.f23061h.m15534l()) {
                C5477j.m8341B((Activity) MovieDiscussDialog.this.f23271a);
                likeButton.setLiked(Boolean.FALSE);
                return;
            }
            MoviesComment item = MovieDiscussDialog.this.f23286p.getItem(i);
            item.setIs_up(1);
            item.setUp_num(item.getUp_num() + 1);
            MovieDiscussDialog.this.f23286p.notifyItemChanged(i);
            MovieDiscussDialog movieDiscussDialog = MovieDiscussDialog.this;
            movieDiscussDialog.m8058m0(item.getId() + "", likeButton);
        }
    }

    /* renamed from: com.limit.cache.dialog.MovieDiscussDialog$c */
    /* loaded from: classes.dex */
    public class C5522c extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ LikeButton f23290d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5522c(Activity activity, boolean z, LikeButton likeButton) {
            super(activity, z);
            MovieDiscussDialog.this = r1;
            this.f23290d = likeButton;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            super.mo5536f(str);
            this.f23290d.setLiked(Boolean.FALSE);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            this.f23290d.setLiked(Boolean.TRUE);
        }
    }

    /* renamed from: com.limit.cache.dialog.MovieDiscussDialog$d */
    /* loaded from: classes.dex */
    public class C5523d extends AbstractC5583c<ListEntity<MoviesComment>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5523d(Activity activity, boolean z) {
            super(activity, z);
            MovieDiscussDialog.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<MoviesComment> listEntity) {
            MovieDiscussDialog.this.f23282l.m5247r();
            List<MoviesComment> list = listEntity.getList();
            C1478j.m21679o("相关回复" + list.size() + "条", MovieDiscussDialog.this.f23287q);
            boolean z = false;
            if (!list.isEmpty()) {
                MovieDiscussDialog.this.f23274d.setVisibility(0);
                z = true;
                if (MovieDiscussDialog.this.f23285o == 1) {
                    MovieDiscussDialog.this.f23286p.setNewData(list);
                    return;
                }
                MovieDiscussDialog.this.f23286p.addData((Collection) list);
            } else if (MovieDiscussDialog.this.f23286p.getData().isEmpty()) {
                MovieDiscussDialog.this.f23274d.setVisibility(8);
                return;
            }
            MovieDiscussDialog.this.f23282l.m5269I(z);
        }
    }

    /* renamed from: com.limit.cache.dialog.MovieDiscussDialog$e */
    /* loaded from: classes.dex */
    public class C5524e extends AbstractC5583c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5524e(Activity activity, boolean z) {
            super(activity, z);
            MovieDiscussDialog.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
        }
    }

    /* renamed from: com.limit.cache.dialog.MovieDiscussDialog$f */
    /* loaded from: classes.dex */
    public class C5525f extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ String f23294d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5525f(Activity activity, boolean z, String str) {
            super(activity, z);
            MovieDiscussDialog.this = r1;
            this.f23294d = str;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, MovieDiscussDialog.this.f23271a.getString(R.string.comment_success));
            MovieDiscussDialog.this.f23284n.setText("");
            MovieDiscussDialog.this.f23285o = 1;
            MovieDiscussDialog.this.f23286p.addData((MoviesCommentAdapter) new MoviesComment(this.f23294d));
            MovieDiscussDialog.this.f23274d.setVisibility(0);
            C8162c.m177c().m168l(new VideoReplyEvent(MovieDiscussDialog.this.f23272b.getId(), MovieDiscussDialog.this.f23272b.getReplys_num() + 1));
            MovieDiscussDialog.this.m8071Z();
        }
    }

    public MovieDiscussDialog(Context context, MoviesComment moviesComment, String str) {
        this.f23271a = context;
        this.f23272b = moviesComment;
        this.f23273c = str;
    }

    /* renamed from: O */
    static /* synthetic */ int m8081O(MovieDiscussDialog movieDiscussDialog) {
        int i = movieDiscussDialog.f23285o;
        movieDiscussDialog.f23285o = i + 1;
        return i;
    }

    /* renamed from: Y */
    private void m8072Y() {
        if (this.f23272b.getIs_up() != 1) {
            this.f23272b.setIs_up(1);
            MoviesComment moviesComment = this.f23272b;
            moviesComment.setUp_num(moviesComment.getUp_num() + 1);
            C1478j.m21679o(this.f23272b.getUp_num() + "", this.f23278h);
            this.f23280j.setImageResource(this.f23272b.getIs_up() == 1 ? R.drawable.praise_press : R.drawable.praise_unpress);
            AbstractC5582b m7839b = C5594i.m7839b();
            String str = this.f23273c;
            m7839b.m7904g(str, this.f23272b.getId() + "").m2583k(C1493w.m21634f((RxAppCompatActivity) this.f23271a)).mo2505d(new C5524e((Activity) this.f23271a, false));
        }
    }

    /* renamed from: Z */
    public void m8071Z() {
        AbstractC5582b m7839b = C5594i.m7839b();
        String str = this.f23273c;
        m7839b.m7893j1(str, this.f23272b.getId() + "", this.f23285o).m2583k(C1493w.m21634f((RxAppCompatActivity) this.f23271a)).mo2505d(new C5523d((Activity) this.f23271a, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00db  */
    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m8070a0() {
        ImageView imageView;
        int i;
        if (TextUtils.isEmpty(this.f23272b.getAvatar())) {
            this.f23275e.setImageResource(R.drawable.ic_head_l);
        } else {
            ComponentCallbacks2C3509c.m15083u(ApplicationC5437b.f23061h).mo8357x(this.f23272b.getAvatar()).mo8397h().mo8408c0(R.drawable.ic_head_l).m14929B0(this.f23275e);
        }
        C1478j.m21679o("相关回复" + this.f23272b.getReplys_num() + "条", this.f23287q);
        C1478j.m21679o(this.f23272b.getNick_name(), this.f23276f);
        C1478j.m21679o(this.f23272b.getCreate_time(), this.f23277g);
        C1478j.m21679o(this.f23272b.getUp_num() + "", this.f23278h);
        EditText editText = this.f23284n;
        editText.setHint("回复  " + this.f23272b.getNick_name());
        if (this.f23272b.getSex() == 1) {
            imageView = this.f23279i;
            i = R.drawable.icon_sex_male;
        } else if (this.f23272b.getSex() != 2) {
            this.f23279i.setVisibility(8);
            this.f23280j.setImageResource(this.f23272b.getIs_up() != 1 ? R.drawable.praise_press : R.drawable.image_comment_zan_normal);
            C1478j.m21679o(this.f23272b.getContent(), this.f23281k);
            m8071Z();
            this.f23280j.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.u
                {
                    MovieDiscussDialog.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MovieDiscussDialog.this.m8067d0(view);
                }
            });
            findViewById(R.id.image_dialog_detail_close).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.s
                {
                    MovieDiscussDialog.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MovieDiscussDialog.this.m8065f0(view);
                }
            });
            this.f23284n.setOnTouchListener(new View.OnTouchListener() { // from class: com.limit.cache.dialog.r
                {
                    MovieDiscussDialog.this = this;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return MovieDiscussDialog.this.m8063h0(view, motionEvent);
                }
            });
            this.f23274d.setLayoutManager(new LinearLayoutManager(this.f23271a));
            MoviesCommentAdapter moviesCommentAdapter = new MoviesCommentAdapter(R.layout.item_comment_index, false);
            this.f23286p = moviesCommentAdapter;
            this.f23274d.setAdapter(moviesCommentAdapter);
            this.f23286p.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.dialog.q
                {
                    MovieDiscussDialog.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
                public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                    MovieDiscussDialog.this.m8061j0(baseQuickAdapter, view, i2);
                }
            });
            this.f23286p.m8657e(new C5521b());
        } else {
            imageView = this.f23279i;
            i = R.drawable.icon_sex_woman;
        }
        imageView.setImageResource(i);
        this.f23280j.setImageResource(this.f23272b.getIs_up() != 1 ? R.drawable.praise_press : R.drawable.image_comment_zan_normal);
        C1478j.m21679o(this.f23272b.getContent(), this.f23281k);
        m8071Z();
        this.f23280j.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.u
            {
                MovieDiscussDialog.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MovieDiscussDialog.this.m8067d0(view);
            }
        });
        findViewById(R.id.image_dialog_detail_close).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.s
            {
                MovieDiscussDialog.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MovieDiscussDialog.this.m8065f0(view);
            }
        });
        this.f23284n.setOnTouchListener(new View.OnTouchListener() { // from class: com.limit.cache.dialog.r
            {
                MovieDiscussDialog.this = this;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return MovieDiscussDialog.this.m8063h0(view, motionEvent);
            }
        });
        this.f23274d.setLayoutManager(new LinearLayoutManager(this.f23271a));
        MoviesCommentAdapter moviesCommentAdapter2 = new MoviesCommentAdapter(R.layout.item_comment_index, false);
        this.f23286p = moviesCommentAdapter2;
        this.f23274d.setAdapter(moviesCommentAdapter2);
        this.f23286p.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.dialog.q
            {
                MovieDiscussDialog.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                MovieDiscussDialog.this.m8061j0(baseQuickAdapter, view, i2);
            }
        });
        this.f23286p.m8657e(new C5521b());
    }

    /* renamed from: b0 */
    private void m8069b0() {
        this.f23274d = (RecyclerView) findViewById(R.id.recyclerview_comment_detail);
        this.f23275e = (ImageView) findViewById(R.id.image_item_comment_user);
        this.f23276f = (TextView) findViewById(R.id.text_item_comment_name);
        this.f23277g = (TextView) findViewById(R.id.text_item_comment_time);
        this.f23278h = (TextView) findViewById(R.id.text_itemn_comment_num);
        this.f23279i = (ImageView) findViewById(R.id.iamge_item_comment_mark);
        this.f23280j = (ImageView) findViewById(R.id.image_item_comment_zan);
        this.f23281k = (TextView) findViewById(R.id.text_item_comment_content);
        this.f23287q = (TextView) findViewById(R.id.replay_title);
        this.f23282l = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.f23283m = (ImageView) findViewById(R.id.iv_avatar);
        this.f23284n = (EditText) findViewById(R.id.et_reply);
        this.f23282l.m5267K(false);
        this.f23274d.setNestedScrollingEnabled(false);
        this.f23282l.m5268J(false);
        this.f23284n.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.limit.cache.dialog.t
            {
                MovieDiscussDialog.this = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return MovieDiscussDialog.this.m8059l0(textView, i, keyEvent);
            }
        });
        this.f23282l.m5263O(new C5520a());
    }

    /* renamed from: c0 */
    public /* synthetic */ void m8067d0(View view) {
        m8072Y();
    }

    /* renamed from: e0 */
    public /* synthetic */ void m8065f0(View view) {
        dismiss();
    }

    /* renamed from: g0 */
    public /* synthetic */ boolean m8063h0(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || !ApplicationC5437b.f23061h.m15534l()) {
            return false;
        }
        C5477j.m8341B((Activity) this.f23271a);
        this.f23284n.clearFocus();
        return false;
    }

    /* renamed from: i0 */
    public /* synthetic */ void m8061j0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view.getId() != R.id.iv_reply) {
            return;
        }
        C3460l.m15281d(this.f23284n);
    }

    /* renamed from: k0 */
    public /* synthetic */ boolean m8059l0(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 4 || (keyEvent != null && keyEvent.getKeyCode() == 66)) {
            if (ApplicationC5437b.f23061h.m15534l()) {
                C5477j.m8341B((Activity) this.f23271a);
                return true;
            }
            String obj = this.f23284n.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                C1467b0.m21713e(this.f23271a, getString(R.string.edit_empty_tips));
                return true;
            }
            m8057n0(obj);
            return true;
        }
        return false;
    }

    /* renamed from: m0 */
    public void m8058m0(String str, LikeButton likeButton) {
        C5594i.m7839b().m7904g(this.f23273c, str).m2583k(C1493w.m21634f((RxAppCompatActivity) this.f23271a)).mo2505d(new C5522c((RxAppCompatActivity) this.f23271a, false, likeButton));
    }

    /* renamed from: n0 */
    private void m8057n0(String str) {
        AbstractC5582b m7839b = C5594i.m7839b();
        String str2 = this.f23273c;
        m7839b.m7867t(str2, this.f23272b.getId() + "", str).m2583k(C1493w.m21634f((RxAppCompatActivity) this.f23271a)).mo2505d(new C5525f((Activity) this.f23271a, true, str));
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected boolean canCancel() {
        return false;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getDialogStyle() {
        return R.style.friend_dialog;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getLayoutId() {
        return R.layout.dialog_comment_details;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m8069b0();
        m8070a0();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected void setWindowAttributes(Window window) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = displayMetrics.widthPixels;
            attributes.height = C1471d0.m21710a(this.f23271a, 430);
            attributes.gravity |= 80;
            window.setAttributes(attributes);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
