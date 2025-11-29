package com.limit.cache.p343ui.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseFragment;
import com.basics.frame.bean.Movies;
import com.basics.frame.bean.PromoLink;
import com.basics.frame.widget.C3323f;
import com.basics.frame.widget.DialogC3324g;
import com.blankj.utilcode.util.C3364g;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.like.AbstractC5265d;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.ActressHorListAdapter;
import com.limit.cache.adapter.FlowTagAdapter;
import com.limit.cache.bean.Actor;
import com.limit.cache.bean.CacheUrl;
import com.limit.cache.bean.MoviesDetail;
import com.limit.cache.bean.MoviesProduct;
import com.limit.cache.bean.ProductFollowEvent;
import com.limit.cache.bean.VideoCacheEvent;
import com.limit.cache.bean.VideoLikeEvent;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.dialog.CreateSheetDialog;
import com.limit.cache.p337d.C5344a0;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5358m;
import com.limit.cache.p337d.C5361n;
import com.limit.cache.p337d.C5366o;
import com.limit.cache.p340g.C5477h;
import com.limit.cache.p341h.C5507j;
import com.limit.cache.p342i.AbstractC5532d;
import com.limit.cache.p343ui.page.main.ProductDetailActivity;
import com.limit.cache.p343ui.page.main.ProductDetailListActivity;
import com.limit.cache.p343ui.page.main.StarDetailActivity;
import com.limit.cache.p343ui.page.main.TagFilterActivity;
import com.limit.cache.p343ui.page.mine.MySheetFolderActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.umeng.analytics.pro.C6448am;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p089d.p090a.p093l.C1449m;
import p063c.p089d.p090a.p093l.C1463x;
import p063c.p089d.p090a.p093l.C1464y;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.C7118r;
import p423f.p437x.p438b.AbstractC7198a;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.limit.cache.ui.fragment.VideoIntroFragment */
/* loaded from: classes.dex */
public final class VideoIntroFragment extends BaseFragment implements View.OnClickListener, AbstractC5265d, AbstractC5532d {

    /* renamed from: c */
    public static final C5586a f21265c = new C5586a(null);

    /* renamed from: d */
    private static AbstractC7198a<C7118r> f21266d;

    /* renamed from: A */
    private TextView f21267A;

    /* renamed from: B */
    private CreateSheetDialog f21268B;

    /* renamed from: C */
    private View f21269C;

    /* renamed from: D */
    private C5477h f21270D;

    /* renamed from: G */
    private ActressHorListAdapter f21271G;

    /* renamed from: H */
    private View f21272H;

    /* renamed from: I */
    private FlowTagAdapter f21273I;

    /* renamed from: J */
    private View f21274J;

    /* renamed from: K */
    private ImageView f21275K;

    /* renamed from: L */
    private View f21276L;

    /* renamed from: M */
    private String f21277M;

    /* renamed from: N */
    private int f21278N;

    /* renamed from: e */
    private RecyclerView f21279e;

    /* renamed from: f */
    private View f21280f;

    /* renamed from: g */
    private RecyclerView f21281g;

    /* renamed from: h */
    private MoviesDetail f21282h;

    /* renamed from: i */
    private ImageView f21283i;

    /* renamed from: j */
    private ImageView f21284j;

    /* renamed from: k */
    private ImageView f21285k;

    /* renamed from: l */
    private ImageView f21286l;

    /* renamed from: m */
    private View f21287m;

    /* renamed from: n */
    private LikeButton f21288n;

    /* renamed from: o */
    private TextView f21289o;

    /* renamed from: p */
    private TextView f21290p;

    /* renamed from: q */
    private TextView f21291q;

    /* renamed from: r */
    private TextView f21292r;

    /* renamed from: s */
    private TextView f21293s;

    /* renamed from: t */
    private TextView f21294t;

    /* renamed from: u */
    private TextView f21295u;

    /* renamed from: v */
    private TextView f21296v;

    /* renamed from: w */
    private TextView f21297w;

    /* renamed from: x */
    private TextView f21298x;

    /* renamed from: y */
    private TextView f21299y;

    /* renamed from: z */
    private TextView f21300z;

    /* renamed from: com.limit.cache.ui.fragment.VideoIntroFragment$a */
    /* loaded from: classes.dex */
    public static final class C5586a {
        private C5586a() {
        }

        public /* synthetic */ C5586a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final VideoIntroFragment mo21296a(MoviesDetail moviesDetail) {
            VideoIntroFragment videoIntroFragment = new VideoIntroFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("detail", moviesDetail);
            videoIntroFragment.setArguments(bundle);
            return videoIntroFragment;
        }
    }

    /* renamed from: K */
    private final void m24956K() {
        C5366o c5366o = C5366o.f20750a;
        MoviesDetail moviesDetail = this.f21282h;
        View view = null;
        if (c5366o.mo20843c(moviesDetail == null ? null : moviesDetail.getId())) {
            C5352i.m23838p(this.f13543b);
            return;
        }
        C5477h c5477h = this.f21270D;
        if (c5477h == null) {
            return;
        }
        MoviesDetail moviesDetail2 = this.f21282h;
        String id = moviesDetail2 == null ? null : moviesDetail2.getId();
        Activity activity = this.f13543b;
        View view2 = getView();
        if (view2 != null) {
            view = view2.findViewById(R$id.iv_cache);
        }
        c5477h.mo21120b(id, activity, (ImageView) view);
    }

    /* renamed from: L */
    private final void m24957L() {
        MoviesProduct product;
        List<VideoTag> tags;
        View view;
        MoviesDetail moviesDetail = (MoviesDetail) requireArguments().getSerializable("detail");
        this.f21282h = moviesDetail;
        Integer num = null;
        this.f21268B = new CreateSheetDialog(this.f13543b, moviesDetail == null ? null : moviesDetail.getId(), true);
        MoviesDetail moviesDetail2 = this.f21282h;
        C1444i.m7378k(moviesDetail2 == null ? null : moviesDetail2.getTitle(), this.f21289o);
        MoviesDetail moviesDetail3 = this.f21282h;
        C1444i.m7378k(moviesDetail3 == null ? null : moviesDetail3.getDetail(), this.f21290p);
        MoviesDetail moviesDetail4 = this.f21282h;
        Integer valueOf = moviesDetail4 == null ? null : Integer.valueOf(moviesDetail4.getUp_num());
        C7234l.m30615c(valueOf);
        C1444i.m7378k(C1464y.m7451d(valueOf.intValue()), this.f21291q);
        MoviesDetail moviesDetail5 = this.f21282h;
        C1444i.m7378k(C7234l.m30623k(moviesDetail5 == null ? null : moviesDetail5.getCreate_time(), "发布"), this.f21300z);
        MoviesDetail moviesDetail6 = this.f21282h;
        C1444i.m7378k(moviesDetail6 == null ? null : moviesDetail6.getClick_num_str(), this.f21299y);
        MoviesDetail moviesDetail7 = this.f21282h;
        if (!TextUtils.isEmpty(moviesDetail7 == null ? null : moviesDetail7.getNumber())) {
            MoviesDetail moviesDetail8 = this.f21282h;
            C1444i.m7378k(C7234l.m30623k("番号:", moviesDetail8 == null ? null : moviesDetail8.getNumber()), this.f21267A);
        } else {
            TextView textView = this.f21267A;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
        MoviesDetail moviesDetail9 = this.f21282h;
        if (TextUtils.isEmpty(moviesDetail9 == null ? null : moviesDetail9.getDetail()) && (view = this.f21272H) != null) {
            view.setVisibility(8);
        }
        MoviesDetail moviesDetail10 = this.f21282h;
        List<Actor> stars = moviesDetail10 == null ? null : moviesDetail10.getStars();
        LikeButton likeButton = this.f21288n;
        if (likeButton != null) {
            MoviesDetail moviesDetail11 = this.f21282h;
            likeButton.setLiked(Boolean.valueOf(moviesDetail11 != null && moviesDetail11.getIs_like() == 1));
        }
        ImageView imageView = this.f21283i;
        if (imageView != null) {
            MoviesDetail moviesDetail12 = this.f21282h;
            imageView.setSelected(moviesDetail12 != null && moviesDetail12.getIs_folder() == 1);
        }
        C5507j c5507j = C5507j.f21042a;
        MoviesDetail moviesDetail13 = this.f21282h;
        String valueOf2 = String.valueOf(moviesDetail13 == null ? null : moviesDetail13.getId());
        MoviesDetail moviesDetail14 = this.f21282h;
        String allow_download = moviesDetail14 == null ? null : moviesDetail14.getAllow_download();
        View view2 = getView();
        ImageView imageView2 = (ImageView) (view2 == null ? null : view2.findViewById(R$id.iv_cache));
        View view3 = getView();
        c5507j.mo21155b(valueOf2, allow_download, imageView2, (TextView) (view3 == null ? null : view3.findViewById(R$id.tv_down)));
        if (stars == null || stars.size() == 0) {
            View view4 = this.f21280f;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        } else {
            View view5 = this.f21280f;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13543b);
            linearLayoutManager.mo3696M2(0);
            RecyclerView recyclerView = this.f21281g;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(linearLayoutManager);
            }
            ActressHorListAdapter actressHorListAdapter = new ActressHorListAdapter(R.layout.item_actress_intro, stars);
            this.f21271G = actressHorListAdapter;
            RecyclerView recyclerView2 = this.f21281g;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(actressHorListAdapter);
            }
            ActressHorListAdapter actressHorListAdapter2 = this.f21271G;
            if (actressHorListAdapter2 != null) {
                actressHorListAdapter2.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.fragment.r0
                    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
                    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view6, int i) {
                        VideoIntroFragment.m24958M(VideoIntroFragment.this, baseQuickAdapter, view6, i);
                    }
                });
            }
            ActressHorListAdapter actressHorListAdapter3 = this.f21271G;
            if (actressHorListAdapter3 != null) {
                actressHorListAdapter3.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.q0
                    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view6, int i) {
                        VideoIntroFragment.m24959N(VideoIntroFragment.this, baseQuickAdapter, view6, i);
                    }
                });
            }
        }
        MoviesDetail moviesDetail15 = this.f21282h;
        if ((moviesDetail15 == null ? null : moviesDetail15.getProduct()) == null) {
            View view6 = this.f21287m;
            if (view6 != null) {
                view6.setVisibility(8);
            }
        } else {
            MoviesDetail moviesDetail16 = this.f21282h;
            MoviesProduct product2 = moviesDetail16 == null ? null : moviesDetail16.getProduct();
            View view7 = this.f21287m;
            if (view7 != null) {
                view7.setVisibility(0);
            }
            C1427c.f6839a.mo6742f(this.f21286l, product2 == null ? null : product2.getIcon());
            TextView textView2 = this.f21298x;
            if (textView2 != null) {
                textView2.setText(product2 == null ? null : product2.getTitle());
            }
            this.f21277M = String.valueOf(product2 == null ? null : Integer.valueOf(product2.getSubscribs()));
            MoviesDetail moviesDetail17 = this.f21282h;
            Integer valueOf3 = (moviesDetail17 == null || (product = moviesDetail17.getProduct()) == null) ? null : Integer.valueOf(product.getIs_subscrib());
            C7234l.m30615c(valueOf3);
            this.f21278N = valueOf3.intValue();
            TextView textView3 = this.f21293s;
            if (textView3 != null) {
                textView3.setText(this.f21277M);
            }
            TextView textView4 = this.f21294t;
            if (textView4 != null) {
                textView4.setText(product2 == null ? null : product2.getPlays());
            }
            TextView textView5 = this.f21295u;
            if (textView5 != null) {
                textView5.setText(product2 == null ? null : product2.getVideos());
            }
            TextView textView6 = this.f21296v;
            if (textView6 != null) {
                textView6.setText(product2 == null ? null : product2.getNation());
            }
            m24967Z();
        }
        MoviesDetail moviesDetail18 = this.f21282h;
        if ((moviesDetail18 == null || (tags = moviesDetail18.getTags()) == null || !tags.isEmpty()) ? false : true) {
            View view8 = this.f21276L;
            if (view8 == null) {
                return;
            }
            view8.setVisibility(8);
            return;
        }
        View view9 = this.f21276L;
        if (view9 != null) {
            view9.setVisibility(0);
        }
        MoviesDetail moviesDetail19 = this.f21282h;
        final List<VideoTag> tags2 = moviesDetail19 == null ? null : moviesDetail19.getTags();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f13543b, 4);
        RecyclerView recyclerView3 = this.f21279e;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(gridLayoutManager);
        }
        FlowTagAdapter flowTagAdapter = new FlowTagAdapter(R.layout.item_tag_flow3, tags2);
        this.f21273I = flowTagAdapter;
        RecyclerView recyclerView4 = this.f21279e;
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(flowTagAdapter);
        }
        FlowTagAdapter flowTagAdapter2 = this.f21273I;
        if (flowTagAdapter2 != null) {
            flowTagAdapter2.mo19244b(true);
        }
        if (tags2 != null) {
            num = Integer.valueOf(tags2.size());
        }
        C7234l.m30615c(num);
        if (num.intValue() > 12) {
            TextView textView7 = this.f21297w;
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
        } else {
            TextView textView8 = this.f21297w;
            if (textView8 != null) {
                textView8.setVisibility(8);
            }
            ImageView imageView3 = this.f21275K;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        }
        FlowTagAdapter flowTagAdapter3 = this.f21273I;
        if (flowTagAdapter3 == null) {
            return;
        }
        flowTagAdapter3.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.p0
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view10, int i) {
                VideoIntroFragment.m24960O(VideoIntroFragment.this, tags2, baseQuickAdapter, view10, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public static final void m24958M(VideoIntroFragment videoIntroFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Actor item;
        C7234l.m30617e(videoIntroFragment, "this$0");
        if (ApplicationC5319b.f20658h.mo12209l()) {
            C5352i.m23845w(videoIntroFragment.f13543b);
            return;
        }
        C5477h c5477h = videoIntroFragment.f21270D;
        if (c5477h == null) {
            return;
        }
        ActressHorListAdapter actressHorListAdapter = videoIntroFragment.f21271G;
        Integer num = null;
        if (actressHorListAdapter != null && (item = actressHorListAdapter.getItem(i)) != null) {
            num = Integer.valueOf(item.getId());
        }
        C7234l.m30615c(num);
        c5477h.mo21122d(num.intValue(), i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public static final void m24959N(VideoIntroFragment videoIntroFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(videoIntroFragment, "this$0");
        ActressHorListAdapter actressHorListAdapter = videoIntroFragment.f21271G;
        Actor item = actressHorListAdapter == null ? null : actressHorListAdapter.getItem(i);
        Bundle bundle = new Bundle();
        StringBuilder sb = new StringBuilder();
        sb.append(item == null ? 0 : item.getId());
        sb.append("");
        bundle.putString("id", sb.toString());
        C5352i.m23813O(videoIntroFragment.f13543b, StarDetailActivity.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public static final void m24960O(VideoIntroFragment videoIntroFragment, List list, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(videoIntroFragment, "this$0");
        Activity activity = videoIntroFragment.f13543b;
        VideoTag videoTag = (VideoTag) list.get(i);
        String str = null;
        String title = videoTag == null ? null : videoTag.getTitle();
        VideoTag videoTag2 = (VideoTag) list.get(i);
        if (videoTag2 != null) {
            str = videoTag2.getId();
        }
        TagFilterActivity.m25762Q0(activity, title, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public static final void m24965V(DialogC3324g dialogC3324g) {
        C7234l.m30617e(dialogC3324g, "$dialog");
        dialogC3324g.dismiss();
        AbstractC7198a<C7118r> abstractC7198a = f21266d;
        if (abstractC7198a != null) {
            abstractC7198a.mo21221b();
        } else {
            C7234l.m30629q("mBuyMovieInterface");
            throw null;
        }
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    /* renamed from: W */
    private final void m24966W(boolean z) {
        MoviesProduct product;
        MoviesProduct product2;
        MoviesProduct product3;
        MoviesProduct product4;
        this.f21278N = z ? 1 : 0;
        int i = 0;
        MoviesProduct moviesProduct = null;
        if (!z) {
            Drawable drawable = this.f13543b.getDrawable(R.drawable.bg_subscribe_add);
            TextView textView = this.f21292r;
            if (textView != null) {
                textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            TextView textView2 = this.f21292r;
            if (textView2 != null) {
                textView2.setText(this.f13543b.getString(R.string.subscribe));
            }
            TextView textView3 = this.f21292r;
            if (textView3 != null) {
                textView3.setBackgroundResource(R.drawable.normal_btn_selector);
            }
            MoviesDetail moviesDetail = this.f21282h;
            String valueOf = String.valueOf((moviesDetail == null || (product = moviesDetail.getProduct()) == null) ? null : Integer.valueOf(product.getSubscribs() - 1));
            this.f21277M = valueOf;
            TextView textView4 = this.f21293s;
            if (textView4 != null) {
                textView4.setText(valueOf);
            }
            MoviesDetail moviesDetail2 = this.f21282h;
            MoviesProduct product5 = moviesDetail2 == null ? null : moviesDetail2.getProduct();
            if (product5 != null) {
                MoviesDetail moviesDetail3 = this.f21282h;
                product5.setSubscribs((moviesDetail3 == null || (product2 = moviesDetail3.getProduct()) == null) ? 0 : product2.getSubscribs() - 1);
            }
            MoviesDetail moviesDetail4 = this.f21282h;
            if (moviesDetail4 != null) {
                moviesProduct = moviesDetail4.getProduct();
            }
            if (moviesProduct == null) {
                return;
            }
            moviesProduct.setIs_subscrib(0);
            return;
        }
        TextView textView5 = this.f21292r;
        if (textView5 != null) {
            textView5.setText(this.f13543b.getString(R.string.has_subscribe));
        }
        TextView textView6 = this.f21292r;
        if (textView6 != null) {
            textView6.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        TextView textView7 = this.f21292r;
        if (textView7 != null) {
            textView7.setBackgroundResource(R.drawable.normal_btn_gray);
        }
        MoviesDetail moviesDetail5 = this.f21282h;
        String valueOf2 = String.valueOf((moviesDetail5 == null || (product3 = moviesDetail5.getProduct()) == null) ? null : Integer.valueOf(product3.getSubscribs() + 1));
        this.f21277M = valueOf2;
        TextView textView8 = this.f21293s;
        if (textView8 != null) {
            textView8.setText(valueOf2);
        }
        MoviesDetail moviesDetail6 = this.f21282h;
        MoviesProduct product6 = moviesDetail6 == null ? null : moviesDetail6.getProduct();
        if (product6 != null) {
            MoviesDetail moviesDetail7 = this.f21282h;
            if (moviesDetail7 != null && (product4 = moviesDetail7.getProduct()) != null) {
                i = product4.getSubscribs() + 1;
            }
            product6.setSubscribs(i);
        }
        MoviesDetail moviesDetail8 = this.f21282h;
        if (moviesDetail8 != null) {
            moviesProduct = moviesDetail8.getProduct();
        }
        if (moviesProduct == null) {
            return;
        }
        moviesProduct.setIs_subscrib(1);
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    /* renamed from: Z */
    private final void m24967Z() {
        TextView textView;
        int i;
        MoviesProduct product;
        MoviesDetail moviesDetail = this.f21282h;
        boolean z = false;
        if (moviesDetail != null && (product = moviesDetail.getProduct()) != null && product.getIs_subscrib() == 0) {
            z = true;
        }
        if (z) {
            TextView textView2 = this.f21292r;
            if (textView2 != null) {
                textView2.setText(this.f13543b.getString(R.string.subscribe));
            }
            Drawable drawable = this.f13543b.getDrawable(R.drawable.bg_subscribe_add);
            TextView textView3 = this.f21292r;
            if (textView3 != null) {
                textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            textView = this.f21292r;
            if (textView == null) {
                return;
            }
            i = R.drawable.normal_btn_selector;
        } else {
            TextView textView4 = this.f21292r;
            if (textView4 != null) {
                textView4.setText(this.f13543b.getString(R.string.has_subscribe));
            }
            TextView textView5 = this.f21292r;
            if (textView5 != null) {
                textView5.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            textView = this.f21292r;
            if (textView == null) {
                return;
            }
            i = R.drawable.normal_btn_gray;
        }
        textView.setBackgroundResource(i);
    }

    @Override // com.limit.cache.p342i.AbstractC5532d
    /* renamed from: A */
    public void mo21192A(int i) {
        Actor item;
        Actor item2;
        Actor item3;
        ActressHorListAdapter actressHorListAdapter = this.f21271G;
        Integer num = null;
        if ((actressHorListAdapter == null || (item = actressHorListAdapter.getItem(i)) == null || item.getIs_subscrib() != 0) ? false : true) {
            ActressHorListAdapter actressHorListAdapter2 = this.f21271G;
            Actor item4 = actressHorListAdapter2 == null ? null : actressHorListAdapter2.getItem(i);
            if (item4 != null) {
                item4.setIs_subscrib(1);
            }
            C1465z.m7463e(this.f13543b, getString(R.string.follow_success));
            C7759c m32683c = C7759c.m32683c();
            StringBuilder sb = new StringBuilder();
            ActressHorListAdapter actressHorListAdapter3 = this.f21271G;
            if (actressHorListAdapter3 != null && (item3 = actressHorListAdapter3.getItem(i)) != null) {
                num = Integer.valueOf(item3.getId());
            }
            sb.append(num);
            sb.append("");
            m32683c.mo26425l(new C5344a0(sb.toString(), 1));
        } else {
            ActressHorListAdapter actressHorListAdapter4 = this.f21271G;
            Actor item5 = actressHorListAdapter4 == null ? null : actressHorListAdapter4.getItem(i);
            if (item5 != null) {
                item5.setIs_subscrib(0);
            }
            C1465z.m7463e(this.f13543b, getString(R.string.unFollow_success));
            C7759c m32683c2 = C7759c.m32683c();
            StringBuilder sb2 = new StringBuilder();
            ActressHorListAdapter actressHorListAdapter5 = this.f21271G;
            if (actressHorListAdapter5 != null && (item2 = actressHorListAdapter5.getItem(i)) != null) {
                num = Integer.valueOf(item2.getId());
            }
            sb2.append(num);
            sb2.append("");
            m32683c2.mo26425l(new C5344a0(sb2.toString(), 0));
        }
        ActressHorListAdapter actressHorListAdapter6 = this.f21271G;
        if (actressHorListAdapter6 == null) {
            return;
        }
        actressHorListAdapter6.notifyDataSetChanged();
    }

    @Override // com.limit.cache.p342i.AbstractC5532d
    /* renamed from: B */
    public void mo21193B(PromoLink promoLink) {
        C7234l.m30617e(promoLink, "promoLink");
        ApplicationC5319b.f20658h.mo12214p(promoLink);
        C1464y.m7449b(ApplicationC5319b.f20658h.mo12203f().getLink(), this.f13543b);
        C1465z.m7463e(this.f13543b, getString(R.string.copy_success));
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", ApplicationC5319b.f20658h.mo12203f().getLink());
        startActivity(Intent.createChooser(intent, "分享"));
    }

    @Override // com.limit.cache.p342i.AbstractC5532d
    /* renamed from: G */
    public void mo21194G(List<? extends Movies> list) {
        C7234l.m30617e(list, "list");
    }

    /* renamed from: P */
    public void mo21287P() {
        this.f21300z = (TextView) requireView().findViewById(R.id.tv_publish_time);
        this.f21269C = requireView().findViewById(R.id.cl_product);
        this.f21280f = requireView().findViewById(R.id.ly_star);
        this.f21272H = requireView().findViewById(R.id.tv_intro);
        this.f21289o = (TextView) requireView().findViewById(R.id.tv_title);
        this.f21267A = (TextView) requireView().findViewById(R.id.tv_serial);
        this.f21299y = (TextView) requireView().findViewById(R.id.tv_all_viewcount);
        this.f21281g = (RecyclerView) requireView().findViewById(R.id.recyclerView);
        this.f21279e = (RecyclerView) requireView().findViewById(R.id.tagRv);
        this.f21287m = requireView().findViewById(R.id.ll_product);
        this.f21291q = (TextView) requireView().findViewById(R.id.tv_view_num);
        this.f21290p = (TextView) requireView().findViewById(R.id.tv_des);
        this.f21288n = (LikeButton) requireView().findViewById(R.id.iv_zan);
        this.f21283i = (ImageView) requireView().findViewById(R.id.iv_favor);
        this.f21284j = (ImageView) requireView().findViewById(R.id.iv_cache);
        this.f21285k = (ImageView) requireView().findViewById(R.id.iv_share);
        this.f21286l = (ImageView) requireView().findViewById(R.id.iv_cover);
        this.f21297w = (TextView) requireView().findViewById(R.id.tv_show_more_tags);
        this.f21298x = (TextView) requireView().findViewById(R.id.tv_name);
        this.f21293s = (TextView) requireView().findViewById(R.id.tv_subscriber);
        this.f21292r = (TextView) requireView().findViewById(R.id.tv_follow);
        this.f21294t = (TextView) requireView().findViewById(R.id.tv_hot);
        this.f21295u = (TextView) requireView().findViewById(R.id.tv_works);
        this.f21296v = (TextView) requireView().findViewById(R.id.tv_tag);
        this.f21274J = requireView().findViewById(R.id.ll_all);
        this.f21275K = (ImageView) requireView().findViewById(R.id.iv_arrow);
        this.f21276L = requireView().findViewById(R.id.ll_tag);
    }

    /* renamed from: Q */
    public void mo21288Q() {
        TextView textView = this.f21292r;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        ImageView imageView = this.f21283i;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        ImageView imageView2 = this.f21284j;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
        }
        ImageView imageView3 = this.f21285k;
        if (imageView3 != null) {
            imageView3.setOnClickListener(this);
        }
        View view = this.f21269C;
        if (view != null) {
            view.setOnClickListener(this);
        }
        LikeButton likeButton = this.f21288n;
        if (likeButton != null) {
            likeButton.setOnLikeListener(this);
        }
        View view2 = this.f21274J;
        if (view2 != null) {
            view2.setOnClickListener(this);
        }
        View view3 = getView();
        View view4 = null;
        TextView textView2 = (TextView) (view3 == null ? null : view3.findViewById(R$id.tv_down));
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        View view5 = getView();
        if (view5 != null) {
            view4 = view5.findViewById(R$id.iv_cache);
        }
        ImageView imageView4 = (ImageView) view4;
        if (imageView4 == null) {
            return;
        }
        imageView4.setOnClickListener(this);
    }

    /* renamed from: X */
    public final void mo21289X() {
        ImageView imageView = this.f21283i;
        if (imageView == null) {
            return;
        }
        imageView.setSelected(true);
    }

    /* renamed from: Y */
    public void mo21290Y(C5477h c5477h) {
        C7234l.m30617e(c5477h, "presenter");
        this.f21270D = c5477h;
    }

    @Override // com.like.AbstractC5265d
    /* renamed from: e */
    public void mo19218e(LikeButton likeButton) {
        C7234l.m30617e(likeButton, "likeButton");
        if (ApplicationC5319b.f20658h.mo12209l()) {
            C5352i.m23845w(this.f13543b);
            likeButton.setLiked(Boolean.FALSE);
            return;
        }
        MoviesDetail moviesDetail = this.f21282h;
        boolean z = false;
        if (moviesDetail != null && moviesDetail.getUp_down() == 1) {
            z = true;
        }
        String str = null;
        if (!z) {
            C5477h c5477h = this.f21270D;
            if (c5477h != null) {
                MoviesDetail moviesDetail2 = this.f21282h;
                c5477h.mo21126h(moviesDetail2 == null ? null : moviesDetail2.getId());
            }
        } else {
            C1465z.m7463e(this.f13543b, getString(R.string.already_liked));
        }
        MoviesDetail moviesDetail3 = this.f21282h;
        String url = moviesDetail3 == null ? null : moviesDetail3.getUrl();
        MoviesDetail moviesDetail4 = this.f21282h;
        String title = moviesDetail4 == null ? null : moviesDetail4.getTitle();
        MoviesDetail moviesDetail5 = this.f21282h;
        if (moviesDetail5 != null) {
            str = moviesDetail5.getId();
        }
        C1463x.m7437j("video_long_detail_like", url, title, str);
    }

    @Override // com.like.AbstractC5265d
    /* renamed from: o */
    public void mo19219o(LikeButton likeButton) {
        C7234l.m30617e(likeButton, "likeButton");
        likeButton.setLiked(Boolean.TRUE);
        C1465z.m7463e(this.f13543b, getString(R.string.already_liked));
        MoviesDetail moviesDetail = this.f21282h;
        String str = null;
        String url = moviesDetail == null ? null : moviesDetail.getUrl();
        MoviesDetail moviesDetail2 = this.f21282h;
        String title = moviesDetail2 == null ? null : moviesDetail2.getTitle();
        MoviesDetail moviesDetail3 = this.f21282h;
        if (moviesDetail3 != null) {
            str = moviesDetail3.getId();
        }
        C1463x.m7437j("video_long_detail_like_un", url, title, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01bf  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        String url;
        String title;
        MoviesDetail moviesDetail;
        String str;
        TextView textView;
        int i;
        MoviesProduct product;
        C7234l.m30617e(view, C6448am.f23976aE);
        if (!C3323f.m15249a()) {
            return;
        }
        boolean z = true;
        String str2 = null;
        switch (view.getId()) {
            case R.id.cl_product /* 2131361988 */:
                Bundle bundle = new Bundle();
                MoviesDetail moviesDetail2 = this.f21282h;
                MoviesProduct product2 = moviesDetail2 == null ? null : moviesDetail2.getProduct();
                bundle.putString("id", product2 == null ? null : product2.getId());
                bundle.putString("title", product2 == null ? null : product2.getTitle());
                bundle.putString("avatar", product2 == null ? null : product2.getIcon());
                bundle.putString("subscribes", this.f21277M);
                bundle.putString("hots", product2 == null ? null : product2.getPlays());
                bundle.putString("videos", product2 == null ? null : product2.getVideos());
                bundle.putString("nation", product2 == null ? null : product2.getNation());
                if (product2 != null) {
                    str2 = product2.getIcon();
                }
                bundle.putString("icon", str2);
                bundle.putInt("isSub", this.f21278N);
                C5352i.m23813O(this.f13543b, ProductDetailActivity.class, bundle);
                return;
            case R.id.iv_cache /* 2131362261 */:
            case R.id.tv_down /* 2131362882 */:
                C5507j c5507j = C5507j.f21042a;
                MoviesDetail moviesDetail3 = this.f21282h;
                if (!c5507j.mo21154a(moviesDetail3 == null ? null : moviesDetail3.getAllow_download())) {
                    return;
                }
                if (!ApplicationC5319b.f20658h.mo12209l()) {
                    MoviesDetail moviesDetail4 = this.f21282h;
                    Integer valueOf = moviesDetail4 == null ? null : Integer.valueOf(moviesDetail4.getType());
                    if (valueOf != null && valueOf.intValue() == 2) {
                        MoviesDetail moviesDetail5 = this.f21282h;
                        if (moviesDetail5 == null || moviesDetail5.getIs_buy() != 1) {
                            z = false;
                        }
                        if (!z && !ApplicationC5319b.f20658h.mo12207j()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("确认支付<font color='#FF940E'>");
                            MoviesDetail moviesDetail6 = this.f21282h;
                            sb.append((Object) (moviesDetail6 == null ? null : moviesDetail6.getPrice()));
                            sb.append("</font>元?");
                            final DialogC3324g dialogC3324g = new DialogC3324g(requireContext(), Html.fromHtml(sb.toString()));
                            dialogC3324g.mo12559g(new DialogC3324g.AbstractC3325a() { // from class: com.limit.cache.ui.fragment.s0
                                @Override // com.basics.frame.widget.DialogC3324g.AbstractC3325a
                                /* renamed from: a */
                                public final void mo12564a() {
                                    VideoIntroFragment.m24965V(DialogC3324g.this);
                                }
                            });
                            dialogC3324g.show();
                            MoviesDetail moviesDetail7 = this.f21282h;
                            url = moviesDetail7 != null ? null : moviesDetail7.getUrl();
                            MoviesDetail moviesDetail8 = this.f21282h;
                            title = moviesDetail8 != null ? null : moviesDetail8.getTitle();
                            moviesDetail = this.f21282h;
                            if (moviesDetail != null) {
                                str2 = moviesDetail.getId();
                            }
                            str = "video_long_detail_download";
                        }
                        m24956K();
                        MoviesDetail moviesDetail72 = this.f21282h;
                        if (moviesDetail72 != null) {
                        }
                        MoviesDetail moviesDetail82 = this.f21282h;
                        if (moviesDetail82 != null) {
                        }
                        moviesDetail = this.f21282h;
                        if (moviesDetail != null) {
                        }
                        str = "video_long_detail_download";
                    } else {
                        if (((valueOf != null && valueOf.intValue() == 3) || (valueOf != null && valueOf.intValue() == 1)) && !ApplicationC5319b.f20658h.mo12206i()) {
                            C5358m.m23908q(getContext());
                            MoviesDetail moviesDetail722 = this.f21282h;
                            if (moviesDetail722 != null) {
                            }
                            MoviesDetail moviesDetail822 = this.f21282h;
                            if (moviesDetail822 != null) {
                            }
                            moviesDetail = this.f21282h;
                            if (moviesDetail != null) {
                            }
                            str = "video_long_detail_download";
                        }
                        m24956K();
                        MoviesDetail moviesDetail7222 = this.f21282h;
                        if (moviesDetail7222 != null) {
                        }
                        MoviesDetail moviesDetail8222 = this.f21282h;
                        if (moviesDetail8222 != null) {
                        }
                        moviesDetail = this.f21282h;
                        if (moviesDetail != null) {
                        }
                        str = "video_long_detail_download";
                    }
                    C1463x.m7437j(str, url, title, str2);
                    return;
                }
                C5352i.m23845w(this.f13543b);
                return;
            case R.id.iv_favor /* 2131362275 */:
                if (ApplicationC5319b.f20658h.mo12209l()) {
                    C5352i.m23845w(this.f13543b);
                } else {
                    MoviesDetail moviesDetail9 = this.f21282h;
                    if (moviesDetail9 == null || moviesDetail9.getIs_like() != 1) {
                        z = false;
                    }
                    if (z) {
                        C5352i.m23812N(this.f13543b, MySheetFolderActivity.class);
                    } else {
                        CreateSheetDialog createSheetDialog = this.f21268B;
                        if (createSheetDialog != null) {
                            createSheetDialog.show(getChildFragmentManager(), "sheetDialog");
                        }
                    }
                }
                MoviesDetail moviesDetail10 = this.f21282h;
                url = moviesDetail10 == null ? null : moviesDetail10.getUrl();
                MoviesDetail moviesDetail11 = this.f21282h;
                title = moviesDetail11 == null ? null : moviesDetail11.getTitle();
                MoviesDetail moviesDetail12 = this.f21282h;
                if (moviesDetail12 != null) {
                    str2 = moviesDetail12.getId();
                }
                str = "video_long_detail_favorites";
                C1463x.m7437j(str, url, title, str2);
                return;
            case R.id.iv_share /* 2131362316 */:
                C5477h c5477h = this.f21270D;
                if (c5477h != null) {
                    c5477h.mo21125g();
                }
                MoviesDetail moviesDetail13 = this.f21282h;
                url = moviesDetail13 == null ? null : moviesDetail13.getUrl();
                MoviesDetail moviesDetail14 = this.f21282h;
                title = moviesDetail14 == null ? null : moviesDetail14.getTitle();
                MoviesDetail moviesDetail15 = this.f21282h;
                if (moviesDetail15 != null) {
                    str2 = moviesDetail15.getId();
                }
                str = "video_long_detail_share";
                C1463x.m7437j(str, url, title, str2);
                return;
            case R.id.ll_all /* 2131362356 */:
                FlowTagAdapter flowTagAdapter = this.f21273I;
                if (flowTagAdapter != null && flowTagAdapter.getItemCount() == 12) {
                    ImageView imageView = this.f21275K;
                    if (imageView != null) {
                        imageView.setImageResource(R.drawable.arrow_up);
                    }
                    FlowTagAdapter flowTagAdapter2 = this.f21273I;
                    if (flowTagAdapter2 != null) {
                        flowTagAdapter2.mo19244b(false);
                    }
                    textView = this.f21297w;
                    if (textView == null) {
                        return;
                    }
                    i = R.string.hide_all;
                } else {
                    ImageView imageView2 = this.f21275K;
                    if (imageView2 != null) {
                        imageView2.setImageResource(R.drawable.arrow_down);
                    }
                    FlowTagAdapter flowTagAdapter3 = this.f21273I;
                    if (flowTagAdapter3 != null) {
                        flowTagAdapter3.mo19244b(true);
                    }
                    textView = this.f21297w;
                    if (textView == null) {
                        return;
                    }
                    i = R.string.all;
                }
                textView.setText(i);
                return;
            case R.id.tv_follow /* 2131362885 */:
                if (!ApplicationC5319b.f20658h.mo12209l()) {
                    C5477h c5477h2 = this.f21270D;
                    if (c5477h2 == null) {
                        return;
                    }
                    MoviesDetail moviesDetail16 = this.f21282h;
                    if (moviesDetail16 != null && (product = moviesDetail16.getProduct()) != null) {
                        str2 = product.getId();
                    }
                    c5477h2.mo21123e(str2);
                    return;
                }
                C5352i.m23845w(this.f13543b);
                return;
            default:
                return;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_video_intro, viewGroup, false);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7759c.m32683c().mo26427r(this);
    }

    @AbstractC7775m
    public final void onProductFollowEvent(ProductFollowEvent productFollowEvent) {
        C7234l.m30617e(productFollowEvent, "event");
        MoviesDetail moviesDetail = this.f21282h;
        MoviesProduct product = moviesDetail == null ? null : moviesDetail.getProduct();
        if (product != null) {
            product.setIs_subscrib(productFollowEvent.isSubs());
        }
        m24967Z();
        boolean z = true;
        if (productFollowEvent.isSubs() != 1) {
            z = false;
        }
        m24966W(z);
    }

    @AbstractC7775m
    public final void onSubscribeChangeEvent(C5344a0 c5344a0) {
        C7234l.m30617e(c5344a0, "event");
        ActressHorListAdapter actressHorListAdapter = this.f21271G;
        List<Actor> data = actressHorListAdapter == null ? null : actressHorListAdapter.getData();
        C7234l.m30615c(data);
        for (Actor actor : data) {
            if (C7234l.m30613a(actor.getId() + "", c5344a0.mo20821a())) {
                actor.setIs_subscrib(c5344a0.mo20822b() == 0 ? 0 : 1);
                ActressHorListAdapter actressHorListAdapter2 = this.f21271G;
                if (actressHorListAdapter2 == null) {
                    return;
                }
                actressHorListAdapter2.notifyDataSetChanged();
                return;
            }
        }
    }

    @AbstractC7775m
    public final void onVideoCacheEvent(VideoCacheEvent videoCacheEvent) {
        ImageView imageView;
        ImageView imageView2;
        C7234l.m30617e(videoCacheEvent, "event");
        if (videoCacheEvent.getType() == 1 && (imageView2 = this.f21284j) != null) {
            imageView2.setImageResource(R.drawable.download_press);
        }
        if (videoCacheEvent.getType() != -1 || (imageView = this.f21284j) == null) {
            return;
        }
        imageView.setImageResource(R.drawable.download_nopress);
    }

    @AbstractC7775m
    public final void onVideoLikeEvent(VideoLikeEvent videoLikeEvent) {
        C7234l.m30617e(videoLikeEvent, "event");
        if (videoLikeEvent.getType() == 0) {
            LikeButton likeButton = this.f21288n;
            if (likeButton != null) {
                likeButton.setLiked(Boolean.TRUE);
            }
            C1444i.m7378k(C1464y.m7451d(videoLikeEvent.getUpNum()), this.f21291q);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        mo21290Y(new C5477h(this));
        mo21287P();
        mo21288Q();
        m24957L();
        C7759c.m32683c().mo26426p(this);
    }

    @Override // com.limit.cache.p342i.AbstractC5532d
    /* renamed from: s */
    public void mo21195s() {
        Activity activity;
        int i;
        MoviesDetail moviesDetail = this.f21282h;
        if (!(moviesDetail != null && moviesDetail.getUp_down() == 1)) {
            MoviesDetail moviesDetail2 = this.f21282h;
            if (moviesDetail2 != null) {
                moviesDetail2.setUp_down(1);
            }
            LikeButton likeButton = this.f21288n;
            if (likeButton != null) {
                likeButton.setLiked(Boolean.TRUE);
            }
            MoviesDetail moviesDetail3 = this.f21282h;
            Integer num = null;
            MoviesProduct product = moviesDetail3 == null ? null : moviesDetail3.getProduct();
            if (product != null) {
                product.setIs_subscrib(1);
            }
            MoviesDetail moviesDetail4 = this.f21282h;
            if (moviesDetail4 != null) {
                Integer valueOf = moviesDetail4 == null ? null : Integer.valueOf(moviesDetail4.getUp_num() + 1);
                C7234l.m30615c(valueOf);
                moviesDetail4.setUp_num(valueOf.intValue());
            }
            MoviesDetail moviesDetail5 = this.f21282h;
            Integer valueOf2 = moviesDetail5 == null ? null : Integer.valueOf(moviesDetail5.getUp_num());
            C7234l.m30615c(valueOf2);
            C1444i.m7378k(C1464y.m7451d(valueOf2.intValue()), this.f21291q);
            C7759c m32683c = C7759c.m32683c();
            MoviesDetail moviesDetail6 = this.f21282h;
            if (moviesDetail6 != null) {
                num = Integer.valueOf(moviesDetail6.getUp_num());
            }
            C7234l.m30615c(num);
            m32683c.mo26425l(new VideoLikeEvent(num.intValue(), 1));
            activity = this.f13543b;
            i = R.string.like_success;
        } else {
            MoviesDetail moviesDetail7 = this.f21282h;
            if (moviesDetail7 != null) {
                moviesDetail7.setUp_down(0);
            }
            LikeButton likeButton2 = this.f21288n;
            if (likeButton2 != null) {
                likeButton2.setLiked(Boolean.FALSE);
            }
            activity = this.f13543b;
            i = R.string.unlike_success;
        }
        C1465z.m7463e(activity, getString(i));
    }

    @Override // com.limit.cache.p342i.AbstractC5532d
    /* renamed from: u */
    public void mo21196u(CacheUrl cacheUrl) {
        C7234l.m30617e(cacheUrl, "cacheUrl");
        long m15443e = C3364g.m15443e(C1449m.m7391b());
        C1441g.f6854a.mo6765a(C7234l.m30623k("availablesize:", Long.valueOf(m15443e)));
        String str = null;
        View view = null;
        if (m15443e < IjkMediaMeta.AV_CH_STEREO_RIGHT) {
            ToastUtils.m15311s("空间不足！！！", new Object[0]);
            View view2 = getView();
            if (view2 != null) {
                view = view2.findViewById(R$id.iv_cache);
            }
            ((ImageView) view).setEnabled(true);
            return;
        }
        C1465z.m7463e(this.f13543b, "已添加到下载队列");
        ImageView imageView = this.f21284j;
        if (imageView != null) {
            imageView.setEnabled(true);
        }
        MoviesDetail moviesDetail = this.f21282h;
        if (moviesDetail != null) {
            moviesDetail.setIs_cache(1);
        }
        ImageView imageView2 = this.f21284j;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.download_press);
        }
        MoviesDetail moviesDetail2 = this.f21282h;
        long m23918c = C5361n.m23918c(moviesDetail2 == null ? null : moviesDetail2.getTitle(), cacheUrl.getUrl(), this.f13543b);
        C5366o c5366o = C5366o.f20750a;
        MoviesDetail moviesDetail3 = this.f21282h;
        String id = moviesDetail3 == null ? null : moviesDetail3.getId();
        String url = cacheUrl.getUrl();
        C7234l.m30616d(url, "cacheUrl.url");
        MoviesDetail moviesDetail4 = this.f21282h;
        String title = moviesDetail4 == null ? null : moviesDetail4.getTitle();
        MoviesDetail moviesDetail5 = this.f21282h;
        if (moviesDetail5 != null) {
            str = moviesDetail5.getCover();
        }
        c5366o.mo20842b(id, url, title, str, "00:00:00", m23918c);
        C7759c.m32683c().mo26425l(new VideoCacheEvent(0));
    }

    @Override // com.limit.cache.p342i.AbstractC5532d
    /* renamed from: z */
    public void mo21197z() {
        MoviesProduct product;
        MoviesProduct product2;
        MoviesDetail moviesDetail = this.f21282h;
        int i = 0;
        boolean z = (moviesDetail == null || (product = moviesDetail.getProduct()) == null || product.getIs_subscrib() != 1) ? false : true;
        C1465z.m7463e(this.f13543b, getString(z ? R.string.cancel_product_subscribe : R.string.subscribe_success));
        C7759c m32683c = C7759c.m32683c();
        MoviesDetail moviesDetail2 = this.f21282h;
        String valueOf = String.valueOf(moviesDetail2 == null ? null : moviesDetail2.getId());
        MoviesDetail moviesDetail3 = this.f21282h;
        if (moviesDetail3 != null && (product2 = moviesDetail3.getProduct()) != null) {
            i = product2.getIs_subscrib();
        }
        String name = ProductDetailListActivity.class.getName();
        C7234l.m30616d(name, "ProductDetailListActivity::class.java.name");
        m32683c.mo26425l(new ProductFollowEvent(valueOf, i, name));
        m24966W(!z);
    }
}
