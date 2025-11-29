package com.limit.cache.p348ui.fragment;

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
import com.basics.frame.widget.C3412i;
import com.basics.frame.widget.DialogC3413j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.like.AbstractC5363d;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5437b;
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
import com.limit.cache.p341d.C5472f0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5484n;
import com.limit.cache.p341d.C5487o;
import com.limit.cache.p341d.C5492p;
import com.limit.cache.p345g.C5630j;
import com.limit.cache.p346h.C5676o;
import com.limit.cache.p347i.AbstractC5696f;
import com.limit.cache.p348ui.page.main.ProductDetailActivity;
import com.limit.cache.p348ui.page.main.ProductDetailListActivity;
import com.limit.cache.p348ui.page.main.StarDetailActivity;
import com.limit.cache.p348ui.page.main.TagFilterActivity;
import com.limit.cache.p348ui.page.mine.MySheetFolderActivity;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6817am;
import java.util.List;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.VideoIntroFragment */
/* loaded from: classes.dex */
public final class VideoIntroFragment extends BaseFragment implements View.OnClickListener, AbstractC5363d, AbstractC5696f {

    /* renamed from: c */
    public static final C5774a f23828c = new C5774a(null);

    /* renamed from: d */
    private static AbstractC7567a<C7487r> f23829d;

    /* renamed from: A */
    private TextView f23830A;

    /* renamed from: B */
    private CreateSheetDialog f23831B;

    /* renamed from: C */
    private View f23832C;

    /* renamed from: D */
    private C5630j f23833D;

    /* renamed from: G */
    private ActressHorListAdapter f23834G;

    /* renamed from: H */
    private View f23835H;

    /* renamed from: I */
    private FlowTagAdapter f23836I;

    /* renamed from: J */
    private View f23837J;

    /* renamed from: K */
    private ImageView f23838K;

    /* renamed from: L */
    private View f23839L;

    /* renamed from: M */
    private String f23840M;

    /* renamed from: N */
    private int f23841N;

    /* renamed from: e */
    private RecyclerView f23842e;

    /* renamed from: f */
    private View f23843f;

    /* renamed from: g */
    private RecyclerView f23844g;

    /* renamed from: h */
    private MoviesDetail f23845h;

    /* renamed from: i */
    private ImageView f23846i;

    /* renamed from: j */
    private ImageView f23847j;

    /* renamed from: k */
    private ImageView f23848k;

    /* renamed from: l */
    private ImageView f23849l;

    /* renamed from: m */
    private View f23850m;

    /* renamed from: n */
    private LikeButton f23851n;

    /* renamed from: o */
    private TextView f23852o;

    /* renamed from: p */
    private TextView f23853p;

    /* renamed from: q */
    private TextView f23854q;

    /* renamed from: r */
    private TextView f23855r;

    /* renamed from: s */
    private TextView f23856s;

    /* renamed from: t */
    private TextView f23857t;

    /* renamed from: u */
    private TextView f23858u;

    /* renamed from: v */
    private TextView f23859v;

    /* renamed from: w */
    private TextView f23860w;

    /* renamed from: x */
    private TextView f23861x;

    /* renamed from: y */
    private TextView f23862y;

    /* renamed from: z */
    private TextView f23863z;

    /* renamed from: com.limit.cache.ui.fragment.VideoIntroFragment$a */
    /* loaded from: classes.dex */
    public static final class C5774a {
        private C5774a() {
        }

        public /* synthetic */ C5774a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final VideoIntroFragment m7149a(MoviesDetail moviesDetail) {
            VideoIntroFragment videoIntroFragment = new VideoIntroFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("detail", moviesDetail);
            videoIntroFragment.setArguments(bundle);
            return videoIntroFragment;
        }
    }

    /* renamed from: O */
    private final void m7170O() {
        C5492p c5492p = C5492p.f23183a;
        MoviesDetail moviesDetail = this.f23845h;
        View view = null;
        if (c5492p.m8203c(moviesDetail == null ? null : moviesDetail.getId())) {
            C5477j.m8293t(this.f13691b);
            return;
        }
        C5630j c5630j = this.f23833D;
        if (c5630j == null) {
            return;
        }
        MoviesDetail moviesDetail2 = this.f23845h;
        String id = moviesDetail2 == null ? null : moviesDetail2.getId();
        Activity activity = this.f13691b;
        View view2 = getView();
        if (view2 != null) {
            view = view2.findViewById(R$id.iv_cache);
        }
        c5630j.m7749b(id, activity, (ImageView) view);
    }

    /* renamed from: P */
    private final void m7169P() {
        MoviesProduct product;
        List<VideoTag> tags;
        View view;
        MoviesDetail moviesDetail = (MoviesDetail) requireArguments().getSerializable("detail");
        this.f23845h = moviesDetail;
        Integer num = null;
        this.f23831B = new CreateSheetDialog(this.f13691b, moviesDetail == null ? null : moviesDetail.getId(), true);
        MoviesDetail moviesDetail2 = this.f23845h;
        C1478j.m21679o(moviesDetail2 == null ? null : moviesDetail2.getTitle(), this.f23852o);
        MoviesDetail moviesDetail3 = this.f23845h;
        C1478j.m21679o(moviesDetail3 == null ? null : moviesDetail3.getDetail(), this.f23853p);
        MoviesDetail moviesDetail4 = this.f23845h;
        Integer valueOf = moviesDetail4 == null ? null : Integer.valueOf(moviesDetail4.getUp_num());
        C7603l.m1982c(valueOf);
        C1478j.m21679o(C1465a0.m21727d(valueOf.intValue()), this.f23854q);
        MoviesDetail moviesDetail5 = this.f23845h;
        C1478j.m21679o(C7603l.m1974k(moviesDetail5 == null ? null : moviesDetail5.getCreate_time(), "发布"), this.f23863z);
        MoviesDetail moviesDetail6 = this.f23845h;
        C1478j.m21679o(moviesDetail6 == null ? null : moviesDetail6.getClick_num_str(), this.f23862y);
        MoviesDetail moviesDetail7 = this.f23845h;
        if (!TextUtils.isEmpty(moviesDetail7 == null ? null : moviesDetail7.getNumber())) {
            MoviesDetail moviesDetail8 = this.f23845h;
            C1478j.m21679o(C7603l.m1974k("番号:", moviesDetail8 == null ? null : moviesDetail8.getNumber()), this.f23830A);
        } else {
            TextView textView = this.f23830A;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
        MoviesDetail moviesDetail9 = this.f23845h;
        if (TextUtils.isEmpty(moviesDetail9 == null ? null : moviesDetail9.getDetail()) && (view = this.f23835H) != null) {
            view.setVisibility(8);
        }
        MoviesDetail moviesDetail10 = this.f23845h;
        List<Actor> stars = moviesDetail10 == null ? null : moviesDetail10.getStars();
        LikeButton likeButton = this.f23851n;
        if (likeButton != null) {
            MoviesDetail moviesDetail11 = this.f23845h;
            likeButton.setLiked(Boolean.valueOf(moviesDetail11 != null && moviesDetail11.getIs_like() == 1));
        }
        ImageView imageView = this.f23846i;
        if (imageView != null) {
            MoviesDetail moviesDetail12 = this.f23845h;
            imageView.setSelected(moviesDetail12 != null && moviesDetail12.getIs_folder() == 1);
        }
        C5676o c5676o = C5676o.f23539a;
        MoviesDetail moviesDetail13 = this.f23845h;
        String valueOf2 = String.valueOf(moviesDetail13 == null ? null : moviesDetail13.getId());
        MoviesDetail moviesDetail14 = this.f23845h;
        String allow_download = moviesDetail14 == null ? null : moviesDetail14.getAllow_download();
        View view2 = getView();
        ImageView imageView2 = (ImageView) (view2 == null ? null : view2.findViewById(R$id.iv_cache));
        View view3 = getView();
        c5676o.m7646b(valueOf2, allow_download, imageView2, (TextView) (view3 == null ? null : view3.findViewById(R$id.tv_down)));
        if (stars == null || stars.size() == 0) {
            View view4 = this.f23843f;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        } else {
            View view5 = this.f23843f;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13691b);
            linearLayoutManager.m24895M2(0);
            RecyclerView recyclerView = this.f23844g;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(linearLayoutManager);
            }
            ActressHorListAdapter actressHorListAdapter = new ActressHorListAdapter(R.layout.item_actress_intro, stars);
            this.f23834G = actressHorListAdapter;
            RecyclerView recyclerView2 = this.f23844g;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(actressHorListAdapter);
            }
            ActressHorListAdapter actressHorListAdapter2 = this.f23834G;
            if (actressHorListAdapter2 != null) {
                actressHorListAdapter2.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.fragment.l1
                    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
                    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view6, int i) {
                        VideoIntroFragment.m7168Q(VideoIntroFragment.this, baseQuickAdapter, view6, i);
                    }
                });
            }
            ActressHorListAdapter actressHorListAdapter3 = this.f23834G;
            if (actressHorListAdapter3 != null) {
                actressHorListAdapter3.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.k1
                    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view6, int i) {
                        VideoIntroFragment.m7167S(VideoIntroFragment.this, baseQuickAdapter, view6, i);
                    }
                });
            }
        }
        MoviesDetail moviesDetail15 = this.f23845h;
        if ((moviesDetail15 == null ? null : moviesDetail15.getProduct()) == null) {
            View view6 = this.f23850m;
            if (view6 != null) {
                view6.setVisibility(8);
            }
        } else {
            MoviesDetail moviesDetail16 = this.f23845h;
            MoviesProduct product2 = moviesDetail16 == null ? null : moviesDetail16.getProduct();
            View view7 = this.f23850m;
            if (view7 != null) {
                view7.setVisibility(0);
            }
            C1457d.f6844a.m21745f(this.f23849l, product2 == null ? null : product2.getIcon());
            TextView textView2 = this.f23861x;
            if (textView2 != null) {
                textView2.setText(product2 == null ? null : product2.getTitle());
            }
            this.f23840M = String.valueOf(product2 == null ? null : Integer.valueOf(product2.getSubscribs()));
            MoviesDetail moviesDetail17 = this.f23845h;
            Integer valueOf3 = (moviesDetail17 == null || (product = moviesDetail17.getProduct()) == null) ? null : Integer.valueOf(product.getIs_subscrib());
            C7603l.m1982c(valueOf3);
            this.f23841N = valueOf3.intValue();
            TextView textView3 = this.f23856s;
            if (textView3 != null) {
                textView3.setText(this.f23840M);
            }
            TextView textView4 = this.f23857t;
            if (textView4 != null) {
                textView4.setText(product2 == null ? null : product2.getPlays());
            }
            TextView textView5 = this.f23858u;
            if (textView5 != null) {
                textView5.setText(product2 == null ? null : product2.getVideos());
            }
            TextView textView6 = this.f23859v;
            if (textView6 != null) {
                textView6.setText(product2 == null ? null : product2.getNation());
            }
            m7154e0();
        }
        MoviesDetail moviesDetail18 = this.f23845h;
        if ((moviesDetail18 == null || (tags = moviesDetail18.getTags()) == null || !tags.isEmpty()) ? false : true) {
            View view8 = this.f23839L;
            if (view8 == null) {
                return;
            }
            view8.setVisibility(8);
            return;
        }
        View view9 = this.f23839L;
        if (view9 != null) {
            view9.setVisibility(0);
        }
        MoviesDetail moviesDetail19 = this.f23845h;
        final List<VideoTag> tags2 = moviesDetail19 == null ? null : moviesDetail19.getTags();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f13691b, 4);
        RecyclerView recyclerView3 = this.f23842e;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(gridLayoutManager);
        }
        FlowTagAdapter flowTagAdapter = new FlowTagAdapter(R.layout.item_tag_flow3, tags2);
        this.f23836I = flowTagAdapter;
        RecyclerView recyclerView4 = this.f23842e;
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(flowTagAdapter);
        }
        FlowTagAdapter flowTagAdapter2 = this.f23836I;
        if (flowTagAdapter2 != null) {
            flowTagAdapter2.m8726b(true);
        }
        if (tags2 != null) {
            num = Integer.valueOf(tags2.size());
        }
        C7603l.m1982c(num);
        if (num.intValue() > 12) {
            TextView textView7 = this.f23860w;
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
        } else {
            TextView textView8 = this.f23860w;
            if (textView8 != null) {
                textView8.setVisibility(8);
            }
            ImageView imageView3 = this.f23838K;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        }
        FlowTagAdapter flowTagAdapter3 = this.f23836I;
        if (flowTagAdapter3 == null) {
            return;
        }
        flowTagAdapter3.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.j1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view10, int i) {
                VideoIntroFragment.m7166T(VideoIntroFragment.this, tags2, baseQuickAdapter, view10, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public static final void m7168Q(VideoIntroFragment videoIntroFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Actor item;
        C7603l.m1980e(videoIntroFragment, "this$0");
        if (ApplicationC5437b.f23061h.m15534l()) {
            C5477j.m8341B(videoIntroFragment.f13691b);
            return;
        }
        C5630j c5630j = videoIntroFragment.f23833D;
        if (c5630j == null) {
            return;
        }
        ActressHorListAdapter actressHorListAdapter = videoIntroFragment.f23834G;
        Integer num = null;
        if (actressHorListAdapter != null && (item = actressHorListAdapter.getItem(i)) != null) {
            num = Integer.valueOf(item.getId());
        }
        C7603l.m1982c(num);
        c5630j.m7747d(num.intValue(), i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public static final void m7167S(VideoIntroFragment videoIntroFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(videoIntroFragment, "this$0");
        ActressHorListAdapter actressHorListAdapter = videoIntroFragment.f23834G;
        Actor item = actressHorListAdapter == null ? null : actressHorListAdapter.getItem(i);
        Bundle bundle = new Bundle();
        StringBuilder sb = new StringBuilder();
        sb.append(item == null ? 0 : item.getId());
        sb.append("");
        bundle.putString("id", sb.toString());
        C5477j.m8321V(videoIntroFragment.f13691b, StarDetailActivity.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public static final void m7166T(VideoIntroFragment videoIntroFragment, List list, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(videoIntroFragment, "this$0");
        Activity activity = videoIntroFragment.f13691b;
        VideoTag videoTag = (VideoTag) list.get(i);
        String str = null;
        String title = videoTag == null ? null : videoTag.getTitle();
        VideoTag videoTag2 = (VideoTag) list.get(i);
        if (videoTag2 != null) {
            str = videoTag2.getId();
        }
        TagFilterActivity.m6264a1(activity, title, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public static final void m7159a0(DialogC3413j dialogC3413j) {
        C7603l.m1980e(dialogC3413j, "$dialog");
        dialogC3413j.dismiss();
        AbstractC7567a<C7487r> abstractC7567a = f23829d;
        if (abstractC7567a != null) {
            abstractC7567a.mo851b();
        } else {
            C7603l.m1968q("mBuyMovieInterface");
            throw null;
        }
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    /* renamed from: b0 */
    private final void m7158b0(boolean z) {
        MoviesProduct product;
        MoviesProduct product2;
        MoviesProduct product3;
        MoviesProduct product4;
        this.f23841N = z ? 1 : 0;
        int i = 0;
        MoviesProduct moviesProduct = null;
        if (!z) {
            Drawable drawable = this.f13691b.getDrawable(R.drawable.bg_subscribe_add);
            TextView textView = this.f23855r;
            if (textView != null) {
                textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            TextView textView2 = this.f23855r;
            if (textView2 != null) {
                textView2.setText(this.f13691b.getString(R.string.subscribe));
            }
            TextView textView3 = this.f23855r;
            if (textView3 != null) {
                textView3.setBackgroundResource(R.drawable.normal_btn_selector);
            }
            MoviesDetail moviesDetail = this.f23845h;
            String valueOf = String.valueOf((moviesDetail == null || (product = moviesDetail.getProduct()) == null) ? null : Integer.valueOf(product.getSubscribs() - 1));
            this.f23840M = valueOf;
            TextView textView4 = this.f23856s;
            if (textView4 != null) {
                textView4.setText(valueOf);
            }
            MoviesDetail moviesDetail2 = this.f23845h;
            MoviesProduct product5 = moviesDetail2 == null ? null : moviesDetail2.getProduct();
            if (product5 != null) {
                MoviesDetail moviesDetail3 = this.f23845h;
                product5.setSubscribs((moviesDetail3 == null || (product2 = moviesDetail3.getProduct()) == null) ? 0 : product2.getSubscribs() - 1);
            }
            MoviesDetail moviesDetail4 = this.f23845h;
            if (moviesDetail4 != null) {
                moviesProduct = moviesDetail4.getProduct();
            }
            if (moviesProduct == null) {
                return;
            }
            moviesProduct.setIs_subscrib(0);
            return;
        }
        TextView textView5 = this.f23855r;
        if (textView5 != null) {
            textView5.setText(this.f13691b.getString(R.string.has_subscribe));
        }
        TextView textView6 = this.f23855r;
        if (textView6 != null) {
            textView6.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        TextView textView7 = this.f23855r;
        if (textView7 != null) {
            textView7.setBackgroundResource(R.drawable.normal_btn_gray);
        }
        MoviesDetail moviesDetail5 = this.f23845h;
        String valueOf2 = String.valueOf((moviesDetail5 == null || (product3 = moviesDetail5.getProduct()) == null) ? null : Integer.valueOf(product3.getSubscribs() + 1));
        this.f23840M = valueOf2;
        TextView textView8 = this.f23856s;
        if (textView8 != null) {
            textView8.setText(valueOf2);
        }
        MoviesDetail moviesDetail6 = this.f23845h;
        MoviesProduct product6 = moviesDetail6 == null ? null : moviesDetail6.getProduct();
        if (product6 != null) {
            MoviesDetail moviesDetail7 = this.f23845h;
            if (moviesDetail7 != null && (product4 = moviesDetail7.getProduct()) != null) {
                i = product4.getSubscribs() + 1;
            }
            product6.setSubscribs(i);
        }
        MoviesDetail moviesDetail8 = this.f23845h;
        if (moviesDetail8 != null) {
            moviesProduct = moviesDetail8.getProduct();
        }
        if (moviesProduct == null) {
            return;
        }
        moviesProduct.setIs_subscrib(1);
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    /* renamed from: e0 */
    private final void m7154e0() {
        TextView textView;
        int i;
        MoviesProduct product;
        MoviesDetail moviesDetail = this.f23845h;
        boolean z = false;
        if (moviesDetail != null && (product = moviesDetail.getProduct()) != null && product.getIs_subscrib() == 0) {
            z = true;
        }
        if (z) {
            TextView textView2 = this.f23855r;
            if (textView2 != null) {
                textView2.setText(this.f13691b.getString(R.string.subscribe));
            }
            Drawable drawable = this.f13691b.getDrawable(R.drawable.bg_subscribe_add);
            TextView textView3 = this.f23855r;
            if (textView3 != null) {
                textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            textView = this.f23855r;
            if (textView == null) {
                return;
            }
            i = R.drawable.normal_btn_selector;
        } else {
            TextView textView4 = this.f23855r;
            if (textView4 != null) {
                textView4.setText(this.f13691b.getString(R.string.has_subscribe));
            }
            TextView textView5 = this.f23855r;
            if (textView5 != null) {
                textView5.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            textView = this.f23855r;
            if (textView == null) {
                return;
            }
            i = R.drawable.normal_btn_gray;
        }
        textView.setBackgroundResource(i);
    }

    @Override // com.limit.cache.p347i.AbstractC5696f
    /* renamed from: C */
    public void mo7173C(int i) {
        Actor item;
        Actor item2;
        Actor item3;
        ActressHorListAdapter actressHorListAdapter = this.f23834G;
        Integer num = null;
        if ((actressHorListAdapter == null || (item = actressHorListAdapter.getItem(i)) == null || item.getIs_subscrib() != 0) ? false : true) {
            ActressHorListAdapter actressHorListAdapter2 = this.f23834G;
            Actor item4 = actressHorListAdapter2 == null ? null : actressHorListAdapter2.getItem(i);
            if (item4 != null) {
                item4.setIs_subscrib(1);
            }
            C1467b0.m21713e(this.f13691b, getString(R.string.follow_success));
            C8162c m177c = C8162c.m177c();
            StringBuilder sb = new StringBuilder();
            ActressHorListAdapter actressHorListAdapter3 = this.f23834G;
            if (actressHorListAdapter3 != null && (item3 = actressHorListAdapter3.getItem(i)) != null) {
                num = Integer.valueOf(item3.getId());
            }
            sb.append(num);
            sb.append("");
            m177c.m168l(new C5472f0(sb.toString(), 1));
        } else {
            ActressHorListAdapter actressHorListAdapter4 = this.f23834G;
            Actor item5 = actressHorListAdapter4 == null ? null : actressHorListAdapter4.getItem(i);
            if (item5 != null) {
                item5.setIs_subscrib(0);
            }
            C1467b0.m21713e(this.f13691b, getString(R.string.unFollow_success));
            C8162c m177c2 = C8162c.m177c();
            StringBuilder sb2 = new StringBuilder();
            ActressHorListAdapter actressHorListAdapter5 = this.f23834G;
            if (actressHorListAdapter5 != null && (item2 = actressHorListAdapter5.getItem(i)) != null) {
                num = Integer.valueOf(item2.getId());
            }
            sb2.append(num);
            sb2.append("");
            m177c2.m168l(new C5472f0(sb2.toString(), 0));
        }
        ActressHorListAdapter actressHorListAdapter6 = this.f23834G;
        if (actressHorListAdapter6 == null) {
            return;
        }
        actressHorListAdapter6.notifyDataSetChanged();
    }

    @Override // com.limit.cache.p347i.AbstractC5696f
    /* renamed from: D */
    public void mo7172D(PromoLink promoLink) {
        C7603l.m1980e(promoLink, "promoLink");
        ApplicationC5437b.f23061h.m15530p(promoLink);
        C1465a0.m21729b(ApplicationC5437b.f23061h.m15540f().getLink(), this.f13691b);
        C1467b0.m21713e(this.f13691b, getString(R.string.copy_success));
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", ApplicationC5437b.f23061h.m15540f().getLink());
        startActivity(Intent.createChooser(intent, "分享"));
    }

    @Override // com.limit.cache.p347i.AbstractC5696f
    /* renamed from: J */
    public void mo7171J(List<? extends Movies> list) {
        C7603l.m1980e(list, "list");
    }

    /* renamed from: U */
    public void m7165U() {
        this.f23863z = (TextView) requireView().findViewById(R.id.tv_publish_time);
        this.f23832C = requireView().findViewById(R.id.cl_product);
        this.f23843f = requireView().findViewById(R.id.ly_star);
        this.f23835H = requireView().findViewById(R.id.tv_intro);
        this.f23852o = (TextView) requireView().findViewById(R.id.tv_title);
        this.f23830A = (TextView) requireView().findViewById(R.id.tv_serial);
        this.f23862y = (TextView) requireView().findViewById(R.id.tv_all_viewcount);
        this.f23844g = (RecyclerView) requireView().findViewById(R.id.recyclerView);
        this.f23842e = (RecyclerView) requireView().findViewById(R.id.tagRv);
        this.f23850m = requireView().findViewById(R.id.ll_product);
        this.f23854q = (TextView) requireView().findViewById(R.id.tv_view_num);
        this.f23853p = (TextView) requireView().findViewById(R.id.tv_des);
        this.f23851n = (LikeButton) requireView().findViewById(R.id.iv_zan);
        this.f23846i = (ImageView) requireView().findViewById(R.id.iv_favor);
        this.f23847j = (ImageView) requireView().findViewById(R.id.iv_cache);
        this.f23848k = (ImageView) requireView().findViewById(R.id.iv_share);
        this.f23849l = (ImageView) requireView().findViewById(R.id.iv_cover);
        this.f23860w = (TextView) requireView().findViewById(R.id.tv_show_more_tags);
        this.f23861x = (TextView) requireView().findViewById(R.id.tv_name);
        this.f23856s = (TextView) requireView().findViewById(R.id.tv_subscriber);
        this.f23855r = (TextView) requireView().findViewById(R.id.tv_follow);
        this.f23857t = (TextView) requireView().findViewById(R.id.tv_hot);
        this.f23858u = (TextView) requireView().findViewById(R.id.tv_works);
        this.f23859v = (TextView) requireView().findViewById(R.id.tv_tag);
        this.f23837J = requireView().findViewById(R.id.ll_all);
        this.f23838K = (ImageView) requireView().findViewById(R.id.iv_arrow);
        this.f23839L = requireView().findViewById(R.id.ll_tag);
    }

    /* renamed from: V */
    public void m7164V() {
        TextView textView = this.f23855r;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        ImageView imageView = this.f23846i;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        ImageView imageView2 = this.f23847j;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
        }
        ImageView imageView3 = this.f23848k;
        if (imageView3 != null) {
            imageView3.setOnClickListener(this);
        }
        View view = this.f23832C;
        if (view != null) {
            view.setOnClickListener(this);
        }
        LikeButton likeButton = this.f23851n;
        if (likeButton != null) {
            likeButton.setOnLikeListener(this);
        }
        View view2 = this.f23837J;
        if (view2 == null) {
            return;
        }
        view2.setOnClickListener(this);
    }

    /* renamed from: c0 */
    public final void m7157c0() {
        ImageView imageView = this.f23846i;
        if (imageView == null) {
            return;
        }
        imageView.setSelected(true);
    }

    /* renamed from: d0 */
    public void m7156d0(C5630j c5630j) {
        C7603l.m1980e(c5630j, "presenter");
        this.f23833D = c5630j;
    }

    @Override // com.like.AbstractC5363d
    /* renamed from: e */
    public void mo7155e(LikeButton likeButton) {
        C7603l.m1980e(likeButton, "likeButton");
        if (ApplicationC5437b.f23061h.m15534l()) {
            C5477j.m8341B(this.f13691b);
            likeButton.setLiked(Boolean.FALSE);
            return;
        }
        MoviesDetail moviesDetail = this.f23845h;
        boolean z = false;
        if (moviesDetail != null && moviesDetail.getUp_down() == 1) {
            z = true;
        }
        String str = null;
        if (!z) {
            C5630j c5630j = this.f23833D;
            if (c5630j != null) {
                MoviesDetail moviesDetail2 = this.f23845h;
                c5630j.m7743h(moviesDetail2 == null ? null : moviesDetail2.getId());
            }
        } else {
            C1467b0.m21713e(this.f13691b, getString(R.string.already_liked));
        }
        MoviesDetail moviesDetail3 = this.f23845h;
        String url = moviesDetail3 == null ? null : moviesDetail3.getUrl();
        MoviesDetail moviesDetail4 = this.f23845h;
        String title = moviesDetail4 == null ? null : moviesDetail4.getTitle();
        MoviesDetail moviesDetail5 = this.f23845h;
        if (moviesDetail5 != null) {
            str = moviesDetail5.getId();
        }
        C1498z.m21611j("video_long_detail_like", url, title, str);
    }

    @Override // com.like.AbstractC5363d
    /* renamed from: k */
    public void mo7153k(LikeButton likeButton) {
        C7603l.m1980e(likeButton, "likeButton");
        likeButton.setLiked(Boolean.TRUE);
        C1467b0.m21713e(this.f13691b, getString(R.string.already_liked));
        MoviesDetail moviesDetail = this.f23845h;
        String str = null;
        String url = moviesDetail == null ? null : moviesDetail.getUrl();
        MoviesDetail moviesDetail2 = this.f23845h;
        String title = moviesDetail2 == null ? null : moviesDetail2.getTitle();
        MoviesDetail moviesDetail3 = this.f23845h;
        if (moviesDetail3 != null) {
            str = moviesDetail3.getId();
        }
        C1498z.m21611j("video_long_detail_like_un", url, title, str);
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
        C7603l.m1980e(view, C6817am.f26895aE);
        if (!C3412i.m15482a()) {
            return;
        }
        boolean z = true;
        String str2 = null;
        switch (view.getId()) {
            case R.id.cl_product /* 2131362015 */:
                Bundle bundle = new Bundle();
                MoviesDetail moviesDetail2 = this.f23845h;
                MoviesProduct product2 = moviesDetail2 == null ? null : moviesDetail2.getProduct();
                bundle.putString("id", product2 == null ? null : product2.getId());
                bundle.putString("title", product2 == null ? null : product2.getTitle());
                bundle.putString("avatar", product2 == null ? null : product2.getIcon());
                bundle.putString("subscribes", this.f23840M);
                bundle.putString("hots", product2 == null ? null : product2.getPlays());
                bundle.putString("videos", product2 == null ? null : product2.getVideos());
                bundle.putString("nation", product2 == null ? null : product2.getNation());
                if (product2 != null) {
                    str2 = product2.getIcon();
                }
                bundle.putString("icon", str2);
                bundle.putInt("isSub", this.f23841N);
                C5477j.m8321V(this.f13691b, ProductDetailActivity.class, bundle);
                return;
            case R.id.iv_cache /* 2131362349 */:
            case R.id.tv_down /* 2131363091 */:
                C5676o c5676o = C5676o.f23539a;
                MoviesDetail moviesDetail3 = this.f23845h;
                if (!c5676o.m7647a(moviesDetail3 == null ? null : moviesDetail3.getAllow_download())) {
                    return;
                }
                if (!ApplicationC5437b.f23061h.m15534l()) {
                    MoviesDetail moviesDetail4 = this.f23845h;
                    Integer valueOf = moviesDetail4 == null ? null : Integer.valueOf(moviesDetail4.getType());
                    if (valueOf != null && valueOf.intValue() == 2) {
                        MoviesDetail moviesDetail5 = this.f23845h;
                        if (moviesDetail5 == null || moviesDetail5.getIs_buy() != 1) {
                            z = false;
                        }
                        if (!z && !ApplicationC5437b.f23061h.m15536j()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("确认支付<font color='#FF940E'>");
                            MoviesDetail moviesDetail6 = this.f23845h;
                            sb.append((Object) (moviesDetail6 == null ? null : moviesDetail6.getPrice()));
                            sb.append("</font>元?");
                            final DialogC3413j dialogC3413j = new DialogC3413j(requireContext(), Html.fromHtml(sb.toString()));
                            dialogC3413j.m15475g(new DialogC3413j.AbstractC3414a() { // from class: com.limit.cache.ui.fragment.m1
                                @Override // com.basics.frame.widget.DialogC3413j.AbstractC3414a
                                /* renamed from: a */
                                public final void mo5478a() {
                                    VideoIntroFragment.m7159a0(DialogC3413j.this);
                                }
                            });
                            dialogC3413j.show();
                            MoviesDetail moviesDetail7 = this.f23845h;
                            url = moviesDetail7 != null ? null : moviesDetail7.getUrl();
                            MoviesDetail moviesDetail8 = this.f23845h;
                            title = moviesDetail8 != null ? null : moviesDetail8.getTitle();
                            moviesDetail = this.f23845h;
                            if (moviesDetail != null) {
                                str2 = moviesDetail.getId();
                            }
                            str = "video_long_detail_download";
                        }
                        m7170O();
                        MoviesDetail moviesDetail72 = this.f23845h;
                        if (moviesDetail72 != null) {
                        }
                        MoviesDetail moviesDetail82 = this.f23845h;
                        if (moviesDetail82 != null) {
                        }
                        moviesDetail = this.f23845h;
                        if (moviesDetail != null) {
                        }
                        str = "video_long_detail_download";
                    } else {
                        if (((valueOf != null && valueOf.intValue() == 3) || (valueOf != null && valueOf.intValue() == 1)) && !ApplicationC5437b.f23061h.m15537i()) {
                            C5484n.m8218q(getContext());
                            MoviesDetail moviesDetail722 = this.f23845h;
                            if (moviesDetail722 != null) {
                            }
                            MoviesDetail moviesDetail822 = this.f23845h;
                            if (moviesDetail822 != null) {
                            }
                            moviesDetail = this.f23845h;
                            if (moviesDetail != null) {
                            }
                            str = "video_long_detail_download";
                        }
                        m7170O();
                        MoviesDetail moviesDetail7222 = this.f23845h;
                        if (moviesDetail7222 != null) {
                        }
                        MoviesDetail moviesDetail8222 = this.f23845h;
                        if (moviesDetail8222 != null) {
                        }
                        moviesDetail = this.f23845h;
                        if (moviesDetail != null) {
                        }
                        str = "video_long_detail_download";
                    }
                    C1498z.m21611j(str, url, title, str2);
                    return;
                }
                C5477j.m8341B(this.f13691b);
                return;
            case R.id.iv_favor /* 2131362365 */:
                if (ApplicationC5437b.f23061h.m15534l()) {
                    C5477j.m8341B(this.f13691b);
                } else {
                    MoviesDetail moviesDetail9 = this.f23845h;
                    if (moviesDetail9 == null || moviesDetail9.getIs_like() != 1) {
                        z = false;
                    }
                    if (z) {
                        C5477j.m8322U(this.f13691b, MySheetFolderActivity.class);
                    } else {
                        CreateSheetDialog createSheetDialog = this.f23831B;
                        if (createSheetDialog != null) {
                            createSheetDialog.show(getChildFragmentManager(), "sheetDialog");
                        }
                    }
                }
                MoviesDetail moviesDetail10 = this.f23845h;
                url = moviesDetail10 == null ? null : moviesDetail10.getUrl();
                MoviesDetail moviesDetail11 = this.f23845h;
                title = moviesDetail11 == null ? null : moviesDetail11.getTitle();
                MoviesDetail moviesDetail12 = this.f23845h;
                if (moviesDetail12 != null) {
                    str2 = moviesDetail12.getId();
                }
                str = "video_long_detail_favorites";
                C1498z.m21611j(str, url, title, str2);
                return;
            case R.id.iv_share /* 2131362420 */:
                C5630j c5630j = this.f23833D;
                if (c5630j != null) {
                    c5630j.m7744g();
                }
                MoviesDetail moviesDetail13 = this.f23845h;
                url = moviesDetail13 == null ? null : moviesDetail13.getUrl();
                MoviesDetail moviesDetail14 = this.f23845h;
                title = moviesDetail14 == null ? null : moviesDetail14.getTitle();
                MoviesDetail moviesDetail15 = this.f23845h;
                if (moviesDetail15 != null) {
                    str2 = moviesDetail15.getId();
                }
                str = "video_long_detail_share";
                C1498z.m21611j(str, url, title, str2);
                return;
            case R.id.ll_all /* 2131362467 */:
                FlowTagAdapter flowTagAdapter = this.f23836I;
                if (flowTagAdapter != null && flowTagAdapter.getItemCount() == 12) {
                    ImageView imageView = this.f23838K;
                    if (imageView != null) {
                        imageView.setImageResource(R.drawable.arrow_up);
                    }
                    FlowTagAdapter flowTagAdapter2 = this.f23836I;
                    if (flowTagAdapter2 != null) {
                        flowTagAdapter2.m8726b(false);
                    }
                    textView = this.f23860w;
                    if (textView == null) {
                        return;
                    }
                    i = R.string.hide_all;
                } else {
                    ImageView imageView2 = this.f23838K;
                    if (imageView2 != null) {
                        imageView2.setImageResource(R.drawable.arrow_down);
                    }
                    FlowTagAdapter flowTagAdapter3 = this.f23836I;
                    if (flowTagAdapter3 != null) {
                        flowTagAdapter3.m8726b(true);
                    }
                    textView = this.f23860w;
                    if (textView == null) {
                        return;
                    }
                    i = R.string.all;
                }
                textView.setText(i);
                return;
            case R.id.tv_follow /* 2131363102 */:
                if (!ApplicationC5437b.f23061h.m15534l()) {
                    C5630j c5630j2 = this.f23833D;
                    if (c5630j2 == null) {
                        return;
                    }
                    MoviesDetail moviesDetail16 = this.f23845h;
                    if (moviesDetail16 != null && (product = moviesDetail16.getProduct()) != null) {
                        str2 = product.getId();
                    }
                    c5630j2.m7746e(str2);
                    return;
                }
                C5477j.m8341B(this.f13691b);
                return;
            default:
                return;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_video_intro, viewGroup, false);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @AbstractC8178m
    public final void onProductFollowEvent(ProductFollowEvent productFollowEvent) {
        C7603l.m1980e(productFollowEvent, "event");
        MoviesDetail moviesDetail = this.f23845h;
        MoviesProduct product = moviesDetail == null ? null : moviesDetail.getProduct();
        if (product != null) {
            product.setIs_subscrib(productFollowEvent.isSubs());
        }
        m7154e0();
        boolean z = true;
        if (productFollowEvent.isSubs() != 1) {
            z = false;
        }
        m7158b0(z);
    }

    @AbstractC8178m
    public final void onSubscribeChangeEvent(C5472f0 c5472f0) {
        C7603l.m1980e(c5472f0, "event");
        ActressHorListAdapter actressHorListAdapter = this.f23834G;
        List<Actor> data = actressHorListAdapter == null ? null : actressHorListAdapter.getData();
        C7603l.m1982c(data);
        for (Actor actor : data) {
            if (C7603l.m1984a(actor.getId() + "", c5472f0.m8345a())) {
                actor.setIs_subscrib(c5472f0.m8344b() == 0 ? 0 : 1);
                ActressHorListAdapter actressHorListAdapter2 = this.f23834G;
                if (actressHorListAdapter2 == null) {
                    return;
                }
                actressHorListAdapter2.notifyDataSetChanged();
                return;
            }
        }
    }

    @AbstractC8178m
    public final void onVideoCacheEvent(VideoCacheEvent videoCacheEvent) {
        ImageView imageView;
        ImageView imageView2;
        C7603l.m1980e(videoCacheEvent, "event");
        if (videoCacheEvent.getType() == 1 && (imageView2 = this.f23847j) != null) {
            imageView2.setImageResource(R.drawable.download_press);
        }
        if (videoCacheEvent.getType() != -1 || (imageView = this.f23847j) == null) {
            return;
        }
        imageView.setImageResource(R.drawable.download_nopress);
    }

    @AbstractC8178m
    public final void onVideoLikeEvent(VideoLikeEvent videoLikeEvent) {
        C7603l.m1980e(videoLikeEvent, "event");
        if (videoLikeEvent.getType() == 0) {
            LikeButton likeButton = this.f23851n;
            if (likeButton != null) {
                likeButton.setLiked(Boolean.TRUE);
            }
            C1478j.m21679o(C1465a0.m21727d(videoLikeEvent.getUpNum()), this.f23854q);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        m7156d0(new C5630j(this));
        m7165U();
        m7164V();
        m7169P();
        C8162c.m177c().m164p(this);
    }

    @Override // com.limit.cache.p347i.AbstractC5696f
    /* renamed from: r */
    public void mo7152r() {
        Activity activity;
        int i;
        MoviesDetail moviesDetail = this.f23845h;
        if (!(moviesDetail != null && moviesDetail.getUp_down() == 1)) {
            MoviesDetail moviesDetail2 = this.f23845h;
            if (moviesDetail2 != null) {
                moviesDetail2.setUp_down(1);
            }
            LikeButton likeButton = this.f23851n;
            if (likeButton != null) {
                likeButton.setLiked(Boolean.TRUE);
            }
            MoviesDetail moviesDetail3 = this.f23845h;
            Integer num = null;
            MoviesProduct product = moviesDetail3 == null ? null : moviesDetail3.getProduct();
            if (product != null) {
                product.setIs_subscrib(1);
            }
            MoviesDetail moviesDetail4 = this.f23845h;
            if (moviesDetail4 != null) {
                Integer valueOf = moviesDetail4 == null ? null : Integer.valueOf(moviesDetail4.getUp_num() + 1);
                C7603l.m1982c(valueOf);
                moviesDetail4.setUp_num(valueOf.intValue());
            }
            MoviesDetail moviesDetail5 = this.f23845h;
            Integer valueOf2 = moviesDetail5 == null ? null : Integer.valueOf(moviesDetail5.getUp_num());
            C7603l.m1982c(valueOf2);
            C1478j.m21679o(C1465a0.m21727d(valueOf2.intValue()), this.f23854q);
            C8162c m177c = C8162c.m177c();
            MoviesDetail moviesDetail6 = this.f23845h;
            if (moviesDetail6 != null) {
                num = Integer.valueOf(moviesDetail6.getUp_num());
            }
            C7603l.m1982c(num);
            m177c.m168l(new VideoLikeEvent(num.intValue(), 1));
            activity = this.f13691b;
            i = R.string.like_success;
        } else {
            MoviesDetail moviesDetail7 = this.f23845h;
            if (moviesDetail7 != null) {
                moviesDetail7.setUp_down(0);
            }
            LikeButton likeButton2 = this.f23851n;
            if (likeButton2 != null) {
                likeButton2.setLiked(Boolean.FALSE);
            }
            activity = this.f13691b;
            i = R.string.unlike_success;
        }
        C1467b0.m21713e(activity, getString(i));
    }

    @Override // com.limit.cache.p347i.AbstractC5696f
    /* renamed from: v */
    public void mo7151v(CacheUrl cacheUrl) {
        C7603l.m1980e(cacheUrl, "cacheUrl");
        C1467b0.m21713e(this.f13691b, "已添加到下载队列");
        ImageView imageView = this.f23847j;
        if (imageView != null) {
            imageView.setEnabled(true);
        }
        MoviesDetail moviesDetail = this.f23845h;
        if (moviesDetail != null) {
            moviesDetail.setIs_cache(1);
        }
        ImageView imageView2 = this.f23847j;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.download_press);
        }
        MoviesDetail moviesDetail2 = this.f23845h;
        String str = null;
        long m8211c = C5487o.m8211c(moviesDetail2 == null ? null : moviesDetail2.getTitle(), cacheUrl.getUrl(), this.f13691b);
        C5492p c5492p = C5492p.f23183a;
        MoviesDetail moviesDetail3 = this.f23845h;
        String id = moviesDetail3 == null ? null : moviesDetail3.getId();
        String url = cacheUrl.getUrl();
        C7603l.m1981d(url, "cacheUrl.url");
        MoviesDetail moviesDetail4 = this.f23845h;
        String title = moviesDetail4 == null ? null : moviesDetail4.getTitle();
        MoviesDetail moviesDetail5 = this.f23845h;
        if (moviesDetail5 != null) {
            str = moviesDetail5.getCover();
        }
        c5492p.m8204b(id, url, title, str, "00:00:00", m8211c);
        C8162c.m177c().m168l(new VideoCacheEvent(0));
    }

    @Override // com.limit.cache.p347i.AbstractC5696f
    /* renamed from: z */
    public void mo7150z() {
        MoviesProduct product;
        MoviesProduct product2;
        MoviesDetail moviesDetail = this.f23845h;
        int i = 0;
        boolean z = (moviesDetail == null || (product = moviesDetail.getProduct()) == null || product.getIs_subscrib() != 1) ? false : true;
        C1467b0.m21713e(this.f13691b, getString(z ? R.string.cancel_product_subscribe : R.string.subscribe_success));
        C8162c m177c = C8162c.m177c();
        MoviesDetail moviesDetail2 = this.f23845h;
        String valueOf = String.valueOf(moviesDetail2 == null ? null : moviesDetail2.getId());
        MoviesDetail moviesDetail3 = this.f23845h;
        if (moviesDetail3 != null && (product2 = moviesDetail3.getProduct()) != null) {
            i = product2.getIs_subscrib();
        }
        String name = ProductDetailListActivity.class.getName();
        C7603l.m1981d(name, "ProductDetailListActivity::class.java.name");
        m177c.m168l(new ProductFollowEvent(valueOf, i, name));
        m7158b0(!z);
    }
}
