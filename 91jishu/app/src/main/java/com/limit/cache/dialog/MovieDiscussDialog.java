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
import com.blankj.utilcode.util.C3387l;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.adapter.MoviesCommentAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MoviesComment;
import com.limit.cache.bean.VideoReplyEvent;
import com.limit.cache.p336d.AbstractC5403w;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.AbstractC5470b;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6204h;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1454b0;
import p063c.p089d.p090a.p093l.C1462i;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;

/* loaded from: classes.dex */
public class MovieDiscussDialog extends AbsDialogFragment {

    /* renamed from: a */
    private Context f22977a;

    /* renamed from: b */
    private MoviesComment f22978b;

    /* renamed from: c */
    private String f22979c;

    /* renamed from: d */
    private RecyclerView f22980d;

    /* renamed from: e */
    ImageView f22981e;

    /* renamed from: f */
    TextView f22982f;

    /* renamed from: g */
    TextView f22983g;

    /* renamed from: h */
    TextView f22984h;

    /* renamed from: i */
    ImageView f22985i;

    /* renamed from: j */
    ImageView f22986j;

    /* renamed from: k */
    TextView f22987k;

    /* renamed from: l */
    SmartRefreshLayout f22988l;

    /* renamed from: m */
    private ImageView f22989m;

    /* renamed from: n */
    private EditText f22990n;

    /* renamed from: o */
    private int f22991o = 1;

    /* renamed from: p */
    private MoviesCommentAdapter f22992p;

    /* renamed from: q */
    private TextView f22993q;

    /* renamed from: com.limit.cache.dialog.MovieDiscussDialog$a */
    /* loaded from: classes.dex */
    public class C5415a implements AbstractC6204h {
        C5415a() {
            MovieDiscussDialog.this = r1;
        }

        @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
        /* renamed from: g */
        public void mo5089g(AbstractC6190f abstractC6190f) {
            MovieDiscussDialog.this.f22991o = 1;
            MovieDiscussDialog.this.m7308U();
        }

        @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
        /* renamed from: p */
        public void mo5098p(AbstractC6190f abstractC6190f) {
            MovieDiscussDialog.m7318K(MovieDiscussDialog.this);
            MovieDiscussDialog.this.m7308U();
        }
    }

    /* renamed from: com.limit.cache.dialog.MovieDiscussDialog$b */
    /* loaded from: classes.dex */
    public class C5416b implements AbstractC5403w {
        C5416b() {
            MovieDiscussDialog.this = r1;
        }

        @Override // com.limit.cache.p336d.AbstractC5403w
        /* renamed from: C */
        public void mo5537C(LikeButton likeButton, int i) {
            C1483z.m20581e(MovieDiscussDialog.this.f22977a, MovieDiscussDialog.this.getString(R.string.already_liked));
        }

        @Override // com.limit.cache.p336d.AbstractC5403w
        /* renamed from: D */
        public void mo5535D(LikeButton likeButton, int i) {
            if (ApplicationC5344b.f22811h.m14597l()) {
                C5377i.m7491w((Activity) MovieDiscussDialog.this.f22977a);
                likeButton.setLiked(Boolean.FALSE);
                return;
            }
            MoviesComment item = MovieDiscussDialog.this.f22992p.getItem(i);
            item.setIs_up(1);
            item.setUp_num(item.getUp_num() + 1);
            MovieDiscussDialog.this.f22992p.notifyItemChanged(i);
            MovieDiscussDialog movieDiscussDialog = MovieDiscussDialog.this;
            movieDiscussDialog.m7295h0(item.getId() + "", likeButton);
        }
    }

    /* renamed from: com.limit.cache.dialog.MovieDiscussDialog$c */
    /* loaded from: classes.dex */
    public class C5417c extends AbstractC5471c<Object> {

        /* renamed from: d */
        final /* synthetic */ LikeButton f22996d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5417c(Activity activity, boolean z, LikeButton likeButton) {
            super(activity, z);
            MovieDiscussDialog.this = r1;
            this.f22996d = likeButton;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            super.mo5405f(str);
            this.f22996d.setLiked(Boolean.FALSE);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            this.f22996d.setLiked(Boolean.TRUE);
        }
    }

    /* renamed from: com.limit.cache.dialog.MovieDiscussDialog$d */
    /* loaded from: classes.dex */
    public class C5418d extends AbstractC5471c<ListEntity<MoviesComment>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5418d(Activity activity, boolean z) {
            super(activity, z);
            MovieDiscussDialog.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<MoviesComment> listEntity) {
            MovieDiscussDialog.this.f22988l.m5120r();
            List<MoviesComment> list = listEntity.getList();
            C1462i.m20662k("相关回复" + list.size() + "条", MovieDiscussDialog.this.f22993q);
            boolean z = false;
            if (!list.isEmpty()) {
                MovieDiscussDialog.this.f22980d.setVisibility(0);
                z = true;
                if (MovieDiscussDialog.this.f22991o == 1) {
                    MovieDiscussDialog.this.f22992p.setNewData(list);
                    return;
                }
                MovieDiscussDialog.this.f22992p.addData((Collection) list);
            } else if (MovieDiscussDialog.this.f22992p.getData().isEmpty()) {
                MovieDiscussDialog.this.f22980d.setVisibility(8);
                return;
            }
            MovieDiscussDialog.this.f22988l.m5142I(z);
        }
    }

    /* renamed from: com.limit.cache.dialog.MovieDiscussDialog$e */
    /* loaded from: classes.dex */
    public class C5419e extends AbstractC5471c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5419e(Activity activity, boolean z) {
            super(activity, z);
            MovieDiscussDialog.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
        }
    }

    /* renamed from: com.limit.cache.dialog.MovieDiscussDialog$f */
    /* loaded from: classes.dex */
    public class C5420f extends AbstractC5471c<Object> {

        /* renamed from: d */
        final /* synthetic */ String f23000d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5420f(Activity activity, boolean z, String str) {
            super(activity, z);
            MovieDiscussDialog.this = r1;
            this.f23000d = str;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            C1483z.m20581e(ApplicationC5344b.f22811h, MovieDiscussDialog.this.f22977a.getString(R.string.comment_success));
            MovieDiscussDialog.this.f22990n.setText("");
            MovieDiscussDialog.this.f22991o = 1;
            MovieDiscussDialog.this.f22992p.addData((MoviesCommentAdapter) new MoviesComment(this.f23000d));
            MovieDiscussDialog.this.f22980d.setVisibility(0);
            C7786c.m177c().m168l(new VideoReplyEvent(MovieDiscussDialog.this.f22978b.getId(), MovieDiscussDialog.this.f22978b.getReplys_num() + 1));
            MovieDiscussDialog.this.m7308U();
        }
    }

    public MovieDiscussDialog(Context context, MoviesComment moviesComment, String str) {
        this.f22977a = context;
        this.f22978b = moviesComment;
        this.f22979c = str;
    }

    /* renamed from: K */
    static /* synthetic */ int m7318K(MovieDiscussDialog movieDiscussDialog) {
        int i = movieDiscussDialog.f22991o;
        movieDiscussDialog.f22991o = i + 1;
        return i;
    }

    /* renamed from: T */
    private void m7309T() {
        if (this.f22978b.getIs_up() != 1) {
            this.f22978b.setIs_up(1);
            MoviesComment moviesComment = this.f22978b;
            moviesComment.setUp_num(moviesComment.getUp_num() + 1);
            C1462i.m20662k(this.f22978b.getUp_num() + "", this.f22984h);
            this.f22986j.setImageResource(this.f22978b.getIs_up() == 1 ? R.drawable.praise_press : R.drawable.praise_unpress);
            AbstractC5470b m7101b = C5482i.m7101b();
            String str = this.f22979c;
            m7101b.m7155g(str, this.f22978b.getId() + "").m2454k(C1477v.m20621f((RxAppCompatActivity) this.f22977a)).mo2376d(new C5419e((Activity) this.f22977a, false));
        }
    }

    /* renamed from: U */
    public void m7308U() {
        AbstractC5470b m7101b = C5482i.m7101b();
        String str = this.f22979c;
        m7101b.m7186N0(str, this.f22978b.getId() + "", this.f22991o).m2454k(C1477v.m20621f((RxAppCompatActivity) this.f22977a)).mo2376d(new C5418d((Activity) this.f22977a, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00db  */
    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m7307V() {
        ImageView imageView;
        int i;
        if (TextUtils.isEmpty(this.f22978b.getAvatar())) {
            this.f22981e.setImageResource(R.drawable.ic_head_l);
        } else {
            ComponentCallbacks2C3436c.m14172u(ApplicationC5344b.f22811h).mo7548x(this.f22978b.getAvatar()).mo7583g().mo7596a0(R.drawable.ic_head_l).m14006z0(this.f22981e);
        }
        C1462i.m20662k("相关回复" + this.f22978b.getReplys_num() + "条", this.f22993q);
        C1462i.m20662k(this.f22978b.getNick_name(), this.f22982f);
        C1462i.m20662k(this.f22978b.getCreate_time(), this.f22983g);
        C1462i.m20662k(this.f22978b.getUp_num() + "", this.f22984h);
        EditText editText = this.f22990n;
        editText.setHint("回复  " + this.f22978b.getNick_name());
        if (this.f22978b.getSex() == 1) {
            imageView = this.f22985i;
            i = R.drawable.icon_sex_male;
        } else if (this.f22978b.getSex() != 2) {
            this.f22985i.setVisibility(8);
            this.f22986j.setImageResource(this.f22978b.getIs_up() != 1 ? R.drawable.praise_press : R.drawable.image_comment_zan_normal);
            C1462i.m20662k(this.f22978b.getContent(), this.f22987k);
            m7308U();
            this.f22986j.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.o
                {
                    MovieDiscussDialog.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MovieDiscussDialog.this.m7304Y(view);
                }
            });
            findViewById(R.id.image_dialog_detail_close).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.m
                {
                    MovieDiscussDialog.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MovieDiscussDialog.this.m7302a0(view);
                }
            });
            this.f22990n.setOnTouchListener(new View.OnTouchListener() { // from class: com.limit.cache.dialog.l
                {
                    MovieDiscussDialog.this = this;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return MovieDiscussDialog.this.m7300c0(view, motionEvent);
                }
            });
            this.f22980d.setLayoutManager(new LinearLayoutManager(this.f22977a));
            MoviesCommentAdapter moviesCommentAdapter = new MoviesCommentAdapter(R.layout.item_comment_index, false);
            this.f22992p = moviesCommentAdapter;
            this.f22980d.setAdapter(moviesCommentAdapter);
            this.f22992p.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.dialog.k
                {
                    MovieDiscussDialog.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
                public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                    MovieDiscussDialog.this.m7298e0(baseQuickAdapter, view, i2);
                }
            });
            this.f22992p.m7768e(new C5416b());
        } else {
            imageView = this.f22985i;
            i = R.drawable.icon_sex_woman;
        }
        imageView.setImageResource(i);
        this.f22986j.setImageResource(this.f22978b.getIs_up() != 1 ? R.drawable.praise_press : R.drawable.image_comment_zan_normal);
        C1462i.m20662k(this.f22978b.getContent(), this.f22987k);
        m7308U();
        this.f22986j.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.o
            {
                MovieDiscussDialog.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MovieDiscussDialog.this.m7304Y(view);
            }
        });
        findViewById(R.id.image_dialog_detail_close).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.m
            {
                MovieDiscussDialog.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MovieDiscussDialog.this.m7302a0(view);
            }
        });
        this.f22990n.setOnTouchListener(new View.OnTouchListener() { // from class: com.limit.cache.dialog.l
            {
                MovieDiscussDialog.this = this;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return MovieDiscussDialog.this.m7300c0(view, motionEvent);
            }
        });
        this.f22980d.setLayoutManager(new LinearLayoutManager(this.f22977a));
        MoviesCommentAdapter moviesCommentAdapter2 = new MoviesCommentAdapter(R.layout.item_comment_index, false);
        this.f22992p = moviesCommentAdapter2;
        this.f22980d.setAdapter(moviesCommentAdapter2);
        this.f22992p.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.dialog.k
            {
                MovieDiscussDialog.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                MovieDiscussDialog.this.m7298e0(baseQuickAdapter, view, i2);
            }
        });
        this.f22992p.m7768e(new C5416b());
    }

    /* renamed from: W */
    private void m7306W() {
        this.f22980d = (RecyclerView) findViewById(R.id.recyclerview_comment_detail);
        this.f22981e = (ImageView) findViewById(R.id.image_item_comment_user);
        this.f22982f = (TextView) findViewById(R.id.text_item_comment_name);
        this.f22983g = (TextView) findViewById(R.id.text_item_comment_time);
        this.f22984h = (TextView) findViewById(R.id.text_itemn_comment_num);
        this.f22985i = (ImageView) findViewById(R.id.iamge_item_comment_mark);
        this.f22986j = (ImageView) findViewById(R.id.image_item_comment_zan);
        this.f22987k = (TextView) findViewById(R.id.text_item_comment_content);
        this.f22993q = (TextView) findViewById(R.id.replay_title);
        this.f22988l = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.f22989m = (ImageView) findViewById(R.id.iv_avatar);
        this.f22990n = (EditText) findViewById(R.id.et_reply);
        this.f22988l.m5140K(false);
        this.f22980d.setNestedScrollingEnabled(false);
        this.f22988l.m5141J(false);
        this.f22990n.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.limit.cache.dialog.n
            {
                MovieDiscussDialog.this = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return MovieDiscussDialog.this.m7296g0(textView, i, keyEvent);
            }
        });
        this.f22988l.m5136O(new C5415a());
    }

    /* renamed from: X */
    public /* synthetic */ void m7304Y(View view) {
        m7309T();
    }

    /* renamed from: Z */
    public /* synthetic */ void m7302a0(View view) {
        dismiss();
    }

    /* renamed from: b0 */
    public /* synthetic */ boolean m7300c0(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || !ApplicationC5344b.f22811h.m14597l()) {
            return false;
        }
        C5377i.m7491w((Activity) this.f22977a);
        this.f22990n.clearFocus();
        return false;
    }

    /* renamed from: d0 */
    public /* synthetic */ void m7298e0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view.getId() != R.id.iv_reply) {
            return;
        }
        C3387l.m14370d(this.f22990n);
    }

    /* renamed from: f0 */
    public /* synthetic */ boolean m7296g0(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 4 || (keyEvent != null && keyEvent.getKeyCode() == 66)) {
            if (ApplicationC5344b.f22811h.m14597l()) {
                C5377i.m7491w((Activity) this.f22977a);
                return true;
            }
            String obj = this.f22990n.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                C1483z.m20581e(this.f22977a, getString(R.string.edit_empty_tips));
                return true;
            }
            m7294i0(obj);
            return true;
        }
        return false;
    }

    /* renamed from: h0 */
    public void m7295h0(String str, LikeButton likeButton) {
        C5482i.m7101b().m7155g(this.f22979c, str).m2454k(C1477v.m20621f((RxAppCompatActivity) this.f22977a)).mo2376d(new C5417c((RxAppCompatActivity) this.f22977a, false, likeButton));
    }

    /* renamed from: i0 */
    private void m7294i0(String str) {
        AbstractC5470b m7101b = C5482i.m7101b();
        String str2 = this.f22979c;
        m7101b.m7135q(str2, this.f22978b.getId() + "", str).m2454k(C1477v.m20621f((RxAppCompatActivity) this.f22977a)).mo2376d(new C5420f((Activity) this.f22977a, true, str));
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
        m7306W();
        m7307V();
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
            attributes.height = C1454b0.m20689a(this.f22977a, 430);
            attributes.gravity |= 80;
            window.setAttributes(attributes);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
