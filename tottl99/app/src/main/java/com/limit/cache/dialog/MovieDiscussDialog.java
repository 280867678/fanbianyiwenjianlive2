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
import com.blankj.utilcode.util.C3369l;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.adapter.MoviesCommentAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MoviesComment;
import com.limit.cache.bean.VideoReplyEvent;
import com.limit.cache.p337d.AbstractC5378w;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p339f.AbstractC5444b;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6177h;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1436b0;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;

/* loaded from: classes.dex */
public class MovieDiscussDialog extends AbsDialogFragment {

    /* renamed from: a */
    private Context f20824a;

    /* renamed from: b */
    private MoviesComment f20825b;

    /* renamed from: c */
    private String f20826c;

    /* renamed from: d */
    private RecyclerView f20827d;

    /* renamed from: e */
    ImageView f20828e;

    /* renamed from: f */
    TextView f20829f;

    /* renamed from: g */
    TextView f20830g;

    /* renamed from: h */
    TextView f20831h;

    /* renamed from: i */
    ImageView f20832i;

    /* renamed from: j */
    ImageView f20833j;

    /* renamed from: k */
    TextView f20834k;

    /* renamed from: l */
    SmartRefreshLayout f20835l;

    /* renamed from: m */
    private ImageView f20836m;

    /* renamed from: n */
    private EditText f20837n;

    /* renamed from: o */
    private int f20838o = 1;

    /* renamed from: p */
    private MoviesCommentAdapter f20839p;

    /* renamed from: q */
    private TextView f20840q;

    /* renamed from: com.limit.cache.dialog.MovieDiscussDialog$a */
    /* loaded from: classes.dex */
    public class C5390a implements AbstractC6177h {
        C5390a() {
            MovieDiscussDialog.this = r1;
        }

        @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
        /* renamed from: g */
        public void mo20900g(AbstractC6163f abstractC6163f) {
            MovieDiscussDialog.this.f20838o = 1;
            MovieDiscussDialog.this.m24048U();
        }

        @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
        /* renamed from: p */
        public void mo20881p(AbstractC6163f abstractC6163f) {
            MovieDiscussDialog.m24038K(MovieDiscussDialog.this);
            MovieDiscussDialog.this.m24048U();
        }
    }

    /* renamed from: com.limit.cache.dialog.MovieDiscussDialog$b */
    /* loaded from: classes.dex */
    public class C5391b implements AbstractC5378w {
        C5391b() {
            MovieDiscussDialog.this = r1;
        }

        @Override // com.limit.cache.p337d.AbstractC5378w
        /* renamed from: C */
        public void mo20871C(LikeButton likeButton, int i) {
            C1465z.m7463e(MovieDiscussDialog.this.f20824a, MovieDiscussDialog.this.getString(R.string.already_liked));
        }

        @Override // com.limit.cache.p337d.AbstractC5378w
        /* renamed from: D */
        public void mo20872D(LikeButton likeButton, int i) {
            if (ApplicationC5319b.f20658h.mo12209l()) {
                C5352i.m23845w((Activity) MovieDiscussDialog.this.f20824a);
                likeButton.setLiked(Boolean.FALSE);
                return;
            }
            MoviesComment item = MovieDiscussDialog.this.f20839p.getItem(i);
            item.setIs_up(1);
            item.setUp_num(item.getUp_num() + 1);
            MovieDiscussDialog.this.f20839p.notifyItemChanged(i);
            MovieDiscussDialog movieDiscussDialog = MovieDiscussDialog.this;
            movieDiscussDialog.m24056h0(item.getId() + "", likeButton);
        }
    }

    /* renamed from: com.limit.cache.dialog.MovieDiscussDialog$c */
    /* loaded from: classes.dex */
    public class C5392c extends AbstractC5445c<Object> {

        /* renamed from: d */
        final /* synthetic */ LikeButton f20843d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5392c(Activity activity, boolean z, LikeButton likeButton) {
            super(activity, z);
            MovieDiscussDialog.this = r1;
            this.f20843d = likeButton;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            super.mo19353f(str);
            this.f20843d.setLiked(Boolean.FALSE);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            this.f20843d.setLiked(Boolean.TRUE);
        }
    }

    /* renamed from: com.limit.cache.dialog.MovieDiscussDialog$d */
    /* loaded from: classes.dex */
    public class C5393d extends AbstractC5445c<ListEntity<MoviesComment>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5393d(Activity activity, boolean z) {
            super(activity, z);
            MovieDiscussDialog.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<MoviesComment> listEntity) {
            MovieDiscussDialog.this.f20835l.mo22382r();
            List<MoviesComment> list = listEntity.getList();
            C1444i.m7378k("相关回复" + list.size() + "条", MovieDiscussDialog.this.f20840q);
            boolean z = false;
            if (!list.isEmpty()) {
                MovieDiscussDialog.this.f20827d.setVisibility(0);
                z = true;
                if (MovieDiscussDialog.this.f20838o == 1) {
                    MovieDiscussDialog.this.f20839p.setNewData(list);
                    return;
                }
                MovieDiscussDialog.this.f20839p.addData((Collection) list);
            } else if (MovieDiscussDialog.this.f20839p.getData().isEmpty()) {
                MovieDiscussDialog.this.f20827d.setVisibility(8);
                return;
            }
            MovieDiscussDialog.this.f20835l.mo22350I(z);
        }
    }

    /* renamed from: com.limit.cache.dialog.MovieDiscussDialog$e */
    /* loaded from: classes.dex */
    public class C5394e extends AbstractC5445c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5394e(Activity activity, boolean z) {
            super(activity, z);
            MovieDiscussDialog.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
        }
    }

    /* renamed from: com.limit.cache.dialog.MovieDiscussDialog$f */
    /* loaded from: classes.dex */
    public class C5395f extends AbstractC5445c<Object> {

        /* renamed from: d */
        final /* synthetic */ String f20847d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5395f(Activity activity, boolean z, String str) {
            super(activity, z);
            MovieDiscussDialog.this = r1;
            this.f20847d = str;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            C1465z.m7463e(ApplicationC5319b.f20658h, MovieDiscussDialog.this.f20824a.getString(R.string.comment_success));
            MovieDiscussDialog.this.f20837n.setText("");
            MovieDiscussDialog.this.f20838o = 1;
            MovieDiscussDialog.this.f20839p.addData((MoviesCommentAdapter) new MoviesComment(this.f20847d));
            MovieDiscussDialog.this.f20827d.setVisibility(0);
            C7759c.m32683c().mo26425l(new VideoReplyEvent(MovieDiscussDialog.this.f20825b.getId(), MovieDiscussDialog.this.f20825b.getReplys_num() + 1));
            MovieDiscussDialog.this.m24048U();
        }
    }

    public MovieDiscussDialog(Context context, MoviesComment moviesComment, String str) {
        this.f20824a = context;
        this.f20825b = moviesComment;
        this.f20826c = str;
    }

    /* renamed from: K */
    static /* synthetic */ int m24038K(MovieDiscussDialog movieDiscussDialog) {
        int i = movieDiscussDialog.f20838o;
        movieDiscussDialog.f20838o = i + 1;
        return i;
    }

    /* renamed from: T */
    private void m24047T() {
        if (this.f20825b.getIs_up() != 1) {
            this.f20825b.setIs_up(1);
            MoviesComment moviesComment = this.f20825b;
            moviesComment.setUp_num(moviesComment.getUp_num() + 1);
            C1444i.m7378k(this.f20825b.getUp_num() + "", this.f20831h);
            this.f20833j.setImageResource(this.f20825b.getIs_up() == 1 ? R.drawable.praise_press : R.drawable.praise_unpress);
            AbstractC5444b m24297b = C5456i.m24297b();
            String str = this.f20826c;
            m24297b.mo21036g(str, this.f20825b.getId() + "").mo24599k(C1459v.m7424f((RxAppCompatActivity) this.f20824a)).mo24598d(new C5394e((Activity) this.f20824a, false));
        }
    }

    /* renamed from: U */
    public void m24048U() {
        AbstractC5444b m24297b = C5456i.m24297b();
        String str = this.f20826c;
        m24297b.mo21005N0(str, this.f20825b.getId() + "", this.f20838o).mo24599k(C1459v.m7424f((RxAppCompatActivity) this.f20824a)).mo24598d(new C5393d((Activity) this.f20824a, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00db  */
    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m24049V() {
        ImageView imageView;
        int i;
        if (TextUtils.isEmpty(this.f20825b.getAvatar())) {
            this.f20828e.setImageResource(R.drawable.ic_head_l);
        } else {
            ComponentCallbacks2C3418c.m15647u(ApplicationC5319b.f20658h).mo12933x(this.f20825b.getAvatar()).mo13626g().mo13617a0(R.drawable.ic_head_l).mo12907z0(this.f20828e);
        }
        C1444i.m7378k("相关回复" + this.f20825b.getReplys_num() + "条", this.f20840q);
        C1444i.m7378k(this.f20825b.getNick_name(), this.f20829f);
        C1444i.m7378k(this.f20825b.getCreate_time(), this.f20830g);
        C1444i.m7378k(this.f20825b.getUp_num() + "", this.f20831h);
        EditText editText = this.f20837n;
        editText.setHint("回复  " + this.f20825b.getNick_name());
        if (this.f20825b.getSex() == 1) {
            imageView = this.f20832i;
            i = R.drawable.icon_sex_male;
        } else if (this.f20825b.getSex() != 2) {
            this.f20832i.setVisibility(8);
            this.f20833j.setImageResource(this.f20825b.getIs_up() != 1 ? R.drawable.praise_press : R.drawable.image_comment_zan_normal);
            C1444i.m7378k(this.f20825b.getContent(), this.f20834k);
            m24048U();
            this.f20833j.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.o
                {
                    MovieDiscussDialog.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MovieDiscussDialog.this.mo20895Y(view);
                }
            });
            findViewById(R.id.image_dialog_detail_close).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.m
                {
                    MovieDiscussDialog.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MovieDiscussDialog.this.mo20896a0(view);
                }
            });
            this.f20837n.setOnTouchListener(new View.OnTouchListener() { // from class: com.limit.cache.dialog.l
                {
                    MovieDiscussDialog.this = this;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return MovieDiscussDialog.this.mo20897c0(view, motionEvent);
                }
            });
            this.f20827d.setLayoutManager(new LinearLayoutManager(this.f20824a));
            MoviesCommentAdapter moviesCommentAdapter = new MoviesCommentAdapter(R.layout.item_comment_index, false);
            this.f20839p = moviesCommentAdapter;
            this.f20827d.setAdapter(moviesCommentAdapter);
            this.f20839p.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.dialog.k
                {
                    MovieDiscussDialog.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
                public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                    MovieDiscussDialog.this.mo20898e0(baseQuickAdapter, view, i2);
                }
            });
            this.f20839p.mo19277e(new C5391b());
        } else {
            imageView = this.f20832i;
            i = R.drawable.icon_sex_woman;
        }
        imageView.setImageResource(i);
        this.f20833j.setImageResource(this.f20825b.getIs_up() != 1 ? R.drawable.praise_press : R.drawable.image_comment_zan_normal);
        C1444i.m7378k(this.f20825b.getContent(), this.f20834k);
        m24048U();
        this.f20833j.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.o
            {
                MovieDiscussDialog.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MovieDiscussDialog.this.mo20895Y(view);
            }
        });
        findViewById(R.id.image_dialog_detail_close).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.dialog.m
            {
                MovieDiscussDialog.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MovieDiscussDialog.this.mo20896a0(view);
            }
        });
        this.f20837n.setOnTouchListener(new View.OnTouchListener() { // from class: com.limit.cache.dialog.l
            {
                MovieDiscussDialog.this = this;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return MovieDiscussDialog.this.mo20897c0(view, motionEvent);
            }
        });
        this.f20827d.setLayoutManager(new LinearLayoutManager(this.f20824a));
        MoviesCommentAdapter moviesCommentAdapter2 = new MoviesCommentAdapter(R.layout.item_comment_index, false);
        this.f20839p = moviesCommentAdapter2;
        this.f20827d.setAdapter(moviesCommentAdapter2);
        this.f20839p.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.dialog.k
            {
                MovieDiscussDialog.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                MovieDiscussDialog.this.mo20898e0(baseQuickAdapter, view, i2);
            }
        });
        this.f20839p.mo19277e(new C5391b());
    }

    /* renamed from: W */
    private void m24050W() {
        this.f20827d = (RecyclerView) findViewById(R.id.recyclerview_comment_detail);
        this.f20828e = (ImageView) findViewById(R.id.image_item_comment_user);
        this.f20829f = (TextView) findViewById(R.id.text_item_comment_name);
        this.f20830g = (TextView) findViewById(R.id.text_item_comment_time);
        this.f20831h = (TextView) findViewById(R.id.text_itemn_comment_num);
        this.f20832i = (ImageView) findViewById(R.id.iamge_item_comment_mark);
        this.f20833j = (ImageView) findViewById(R.id.image_item_comment_zan);
        this.f20834k = (TextView) findViewById(R.id.text_item_comment_content);
        this.f20840q = (TextView) findViewById(R.id.replay_title);
        this.f20835l = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.f20836m = (ImageView) findViewById(R.id.iv_avatar);
        this.f20837n = (EditText) findViewById(R.id.et_reply);
        this.f20835l.mo22352K(false);
        this.f20827d.setNestedScrollingEnabled(false);
        this.f20835l.mo22351J(false);
        this.f20837n.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.limit.cache.dialog.n
            {
                MovieDiscussDialog.this = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return MovieDiscussDialog.this.mo20899g0(textView, i, keyEvent);
            }
        });
        this.f20835l.mo22356O(new C5390a());
    }

    /* renamed from: X */
    public /* synthetic */ void mo20895Y(View view) {
        m24047T();
    }

    /* renamed from: Z */
    public /* synthetic */ void mo20896a0(View view) {
        dismiss();
    }

    /* renamed from: b0 */
    public /* synthetic */ boolean mo20897c0(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || !ApplicationC5319b.f20658h.mo12209l()) {
            return false;
        }
        C5352i.m23845w((Activity) this.f20824a);
        this.f20837n.clearFocus();
        return false;
    }

    /* renamed from: d0 */
    public /* synthetic */ void mo20898e0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view.getId() != R.id.iv_reply) {
            return;
        }
        C3369l.m15454d(this.f20837n);
    }

    /* renamed from: f0 */
    public /* synthetic */ boolean mo20899g0(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 4 || (keyEvent != null && keyEvent.getKeyCode() == 66)) {
            if (ApplicationC5319b.f20658h.mo12209l()) {
                C5352i.m23845w((Activity) this.f20824a);
                return true;
            }
            String obj = this.f20837n.getText().toString();
            if (TextUtils.isEmpty(obj)) {
                C1465z.m7463e(this.f20824a, getString(R.string.edit_empty_tips));
                return true;
            }
            m24057i0(obj);
            return true;
        }
        return false;
    }

    /* renamed from: h0 */
    public void m24056h0(String str, LikeButton likeButton) {
        C5456i.m24297b().mo21036g(this.f20826c, str).mo24599k(C1459v.m7424f((RxAppCompatActivity) this.f20824a)).mo24598d(new C5392c((RxAppCompatActivity) this.f20824a, false, likeButton));
    }

    /* renamed from: i0 */
    private void m24057i0(String str) {
        AbstractC5444b m24297b = C5456i.m24297b();
        String str2 = this.f20826c;
        m24297b.mo21056q(str2, this.f20825b.getId() + "", str).mo24599k(C1459v.m7424f((RxAppCompatActivity) this.f20824a)).mo24598d(new C5395f((Activity) this.f20824a, true, str));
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
        m24050W();
        m24049V();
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
            attributes.height = C1436b0.m7349a(this.f20824a, 430);
            attributes.gravity |= 80;
            window.setAttributes(attributes);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
