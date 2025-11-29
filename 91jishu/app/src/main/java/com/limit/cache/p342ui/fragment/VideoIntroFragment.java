package com.limit.cache.p342ui.fragment;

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
import com.basics.frame.widget.C3341f;
import com.basics.frame.widget.DialogC3342g;
import com.blankj.utilcode.util.C3382g;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.like.AbstractC5290d;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5344b;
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
import com.limit.cache.p336d.C5369a0;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5383m;
import com.limit.cache.p336d.C5386n;
import com.limit.cache.p336d.C5391o;
import com.limit.cache.p339g.C5503h;
import com.limit.cache.p340h.C5533j;
import com.limit.cache.p341i.AbstractC5558d;
import com.limit.cache.p342ui.page.main.ProductDetailActivity;
import com.limit.cache.p342ui.page.main.ProductDetailListActivity;
import com.limit.cache.p342ui.page.main.StarDetailActivity;
import com.limit.cache.p342ui.page.main.TagFilterActivity;
import com.limit.cache.p342ui.page.mine.MySheetFolderActivity;
import com.p481cw.p482x173d658.R;
import com.umeng.analytics.pro.C6475am;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1462i;
import p063c.p089d.p090a.p093l.C1467m;
import p063c.p089d.p090a.p093l.C1481x;
import p063c.p089d.p090a.p093l.C1482y;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.C7145r;
import p421f.p435x.p436b.AbstractC7225a;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.limit.cache.ui.fragment.VideoIntroFragment */
/* loaded from: classes.dex */
public final class VideoIntroFragment extends BaseFragment implements View.OnClickListener, AbstractC5290d, AbstractC5558d {

    /* renamed from: c */
    public static final C5612a f23417c = new C5612a(null);

    /* renamed from: d */
    private static AbstractC7225a<C7145r> f23418d;

    /* renamed from: A */
    private TextView f23419A;

    /* renamed from: B */
    private CreateSheetDialog f23420B;

    /* renamed from: C */
    private View f23421C;

    /* renamed from: D */
    private C5503h f23422D;

    /* renamed from: G */
    private ActressHorListAdapter f23423G;

    /* renamed from: H */
    private View f23424H;

    /* renamed from: I */
    private FlowTagAdapter f23425I;

    /* renamed from: J */
    private View f23426J;

    /* renamed from: K */
    private ImageView f23427K;

    /* renamed from: L */
    private View f23428L;

    /* renamed from: M */
    private String f23429M;

    /* renamed from: N */
    private int f23430N;

    /* renamed from: e */
    private RecyclerView f23431e;

    /* renamed from: f */
    private View f23432f;

    /* renamed from: g */
    private RecyclerView f23433g;

    /* renamed from: h */
    private MoviesDetail f23434h;

    /* renamed from: i */
    private ImageView f23435i;

    /* renamed from: j */
    private ImageView f23436j;

    /* renamed from: k */
    private ImageView f23437k;

    /* renamed from: l */
    private ImageView f23438l;

    /* renamed from: m */
    private View f23439m;

    /* renamed from: n */
    private LikeButton f23440n;

    /* renamed from: o */
    private TextView f23441o;

    /* renamed from: p */
    private TextView f23442p;

    /* renamed from: q */
    private TextView f23443q;

    /* renamed from: r */
    private TextView f23444r;

    /* renamed from: s */
    private TextView f23445s;

    /* renamed from: t */
    private TextView f23446t;

    /* renamed from: u */
    private TextView f23447u;

    /* renamed from: v */
    private TextView f23448v;

    /* renamed from: w */
    private TextView f23449w;

    /* renamed from: x */
    private TextView f23450x;

    /* renamed from: y */
    private TextView f23451y;

    /* renamed from: z */
    private TextView f23452z;

    /* renamed from: com.limit.cache.ui.fragment.VideoIntroFragment$a */
    /* loaded from: classes.dex */
    public static final class C5612a {
        private C5612a() {
        }

        public /* synthetic */ C5612a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final VideoIntroFragment m6595a(MoviesDetail moviesDetail) {
            VideoIntroFragment videoIntroFragment = new VideoIntroFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("detail", moviesDetail);
            videoIntroFragment.setArguments(bundle);
            return videoIntroFragment;
        }
    }

    /* renamed from: K */
    private final void m6616K() {
        C5391o c5391o = C5391o.f22903a;
        MoviesDetail moviesDetail = this.f23434h;
        View view = null;
        if (c5391o.m7411c(moviesDetail == null ? null : moviesDetail.getId())) {
            C5377i.m7498p(this.f13549b);
            return;
        }
        C5503h c5503h = this.f23422D;
        if (c5503h == null) {
            return;
        }
        MoviesDetail moviesDetail2 = this.f23434h;
        String id = moviesDetail2 == null ? null : moviesDetail2.getId();
        Activity activity = this.f13549b;
        View view2 = getView();
        if (view2 != null) {
            view = view2.findViewById(R$id.iv_cache);
        }
        c5503h.m7057b(id, activity, (ImageView) view);
    }

    /* renamed from: L */
    private final void m6615L() {
        MoviesProduct product;
        List<VideoTag> tags;
        View view;
        MoviesDetail moviesDetail = (MoviesDetail) requireArguments().getSerializable("detail");
        this.f23434h = moviesDetail;
        Integer num = null;
        this.f23420B = new CreateSheetDialog(this.f13549b, moviesDetail == null ? null : moviesDetail.getId(), true);
        MoviesDetail moviesDetail2 = this.f23434h;
        C1462i.m20662k(moviesDetail2 == null ? null : moviesDetail2.getTitle(), this.f23441o);
        MoviesDetail moviesDetail3 = this.f23434h;
        C1462i.m20662k(moviesDetail3 == null ? null : moviesDetail3.getDetail(), this.f23442p);
        MoviesDetail moviesDetail4 = this.f23434h;
        Integer valueOf = moviesDetail4 == null ? null : Integer.valueOf(moviesDetail4.getUp_num());
        C7261l.m1865c(valueOf);
        C1462i.m20662k(C1482y.m20594d(valueOf.intValue()), this.f23443q);
        MoviesDetail moviesDetail5 = this.f23434h;
        C1462i.m20662k(C7261l.m1857k(moviesDetail5 == null ? null : moviesDetail5.getCreate_time(), "发布"), this.f23452z);
        MoviesDetail moviesDetail6 = this.f23434h;
        C1462i.m20662k(moviesDetail6 == null ? null : moviesDetail6.getClick_num_str(), this.f23451y);
        MoviesDetail moviesDetail7 = this.f23434h;
        if (!TextUtils.isEmpty(moviesDetail7 == null ? null : moviesDetail7.getNumber())) {
            MoviesDetail moviesDetail8 = this.f23434h;
            C1462i.m20662k(C7261l.m1857k("番号:", moviesDetail8 == null ? null : moviesDetail8.getNumber()), this.f23419A);
        } else {
            TextView textView = this.f23419A;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
        MoviesDetail moviesDetail9 = this.f23434h;
        if (TextUtils.isEmpty(moviesDetail9 == null ? null : moviesDetail9.getDetail()) && (view = this.f23424H) != null) {
            view.setVisibility(8);
        }
        MoviesDetail moviesDetail10 = this.f23434h;
        List<Actor> stars = moviesDetail10 == null ? null : moviesDetail10.getStars();
        LikeButton likeButton = this.f23440n;
        if (likeButton != null) {
            MoviesDetail moviesDetail11 = this.f23434h;
            likeButton.setLiked(Boolean.valueOf(moviesDetail11 != null && moviesDetail11.getIs_like() == 1));
        }
        ImageView imageView = this.f23435i;
        if (imageView != null) {
            MoviesDetail moviesDetail12 = this.f23434h;
            imageView.setSelected(moviesDetail12 != null && moviesDetail12.getIs_folder() == 1);
        }
        C5533j c5533j = C5533j.f23194a;
        MoviesDetail moviesDetail13 = this.f23434h;
        String valueOf2 = String.valueOf(moviesDetail13 == null ? null : moviesDetail13.getId());
        MoviesDetail moviesDetail14 = this.f23434h;
        String allow_download = moviesDetail14 == null ? null : moviesDetail14.getAllow_download();
        View view2 = getView();
        ImageView imageView2 = (ImageView) (view2 == null ? null : view2.findViewById(R$id.iv_cache));
        View view3 = getView();
        c5533j.m6991b(valueOf2, allow_download, imageView2, (TextView) (view3 == null ? null : view3.findViewById(R$id.tv_down)));
        if (stars == null || stars.size() == 0) {
            View view4 = this.f23432f;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        } else {
            View view5 = this.f23432f;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13549b);
            linearLayoutManager.m23860M2(0);
            RecyclerView recyclerView = this.f23433g;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(linearLayoutManager);
            }
            ActressHorListAdapter actressHorListAdapter = new ActressHorListAdapter(R.layout.item_actress_intro, stars);
            this.f23423G = actressHorListAdapter;
            RecyclerView recyclerView2 = this.f23433g;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(actressHorListAdapter);
            }
            ActressHorListAdapter actressHorListAdapter2 = this.f23423G;
            if (actressHorListAdapter2 != null) {
                actressHorListAdapter2.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.fragment.r0
                    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
                    public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view6, int i) {
                        VideoIntroFragment.m6614M(VideoIntroFragment.this, baseQuickAdapter, view6, i);
                    }
                });
            }
            ActressHorListAdapter actressHorListAdapter3 = this.f23423G;
            if (actressHorListAdapter3 != null) {
                actressHorListAdapter3.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.q0
                    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view6, int i) {
                        VideoIntroFragment.m6613N(VideoIntroFragment.this, baseQuickAdapter, view6, i);
                    }
                });
            }
        }
        MoviesDetail moviesDetail15 = this.f23434h;
        if ((moviesDetail15 == null ? null : moviesDetail15.getProduct()) == null) {
            View view6 = this.f23439m;
            if (view6 != null) {
                view6.setVisibility(8);
            }
        } else {
            MoviesDetail moviesDetail16 = this.f23434h;
            MoviesProduct product2 = moviesDetail16 == null ? null : moviesDetail16.getProduct();
            View view7 = this.f23439m;
            if (view7 != null) {
                view7.setVisibility(0);
            }
            C1445c.f6845a.m20702f(this.f23438l, product2 == null ? null : product2.getIcon());
            TextView textView2 = this.f23450x;
            if (textView2 != null) {
                textView2.setText(product2 == null ? null : product2.getTitle());
            }
            this.f23429M = String.valueOf(product2 == null ? null : Integer.valueOf(product2.getSubscribs()));
            MoviesDetail moviesDetail17 = this.f23434h;
            Integer valueOf3 = (moviesDetail17 == null || (product = moviesDetail17.getProduct()) == null) ? null : Integer.valueOf(product.getIs_subscrib());
            C7261l.m1865c(valueOf3);
            this.f23430N = valueOf3.intValue();
            TextView textView3 = this.f23445s;
            if (textView3 != null) {
                textView3.setText(this.f23429M);
            }
            TextView textView4 = this.f23446t;
            if (textView4 != null) {
                textView4.setText(product2 == null ? null : product2.getPlays());
            }
            TextView textView5 = this.f23447u;
            if (textView5 != null) {
                textView5.setText(product2 == null ? null : product2.getVideos());
            }
            TextView textView6 = this.f23448v;
            if (textView6 != null) {
                textView6.setText(product2 == null ? null : product2.getNation());
            }
            m6601Z();
        }
        MoviesDetail moviesDetail18 = this.f23434h;
        if ((moviesDetail18 == null || (tags = moviesDetail18.getTags()) == null || !tags.isEmpty()) ? false : true) {
            View view8 = this.f23428L;
            if (view8 == null) {
                return;
            }
            view8.setVisibility(8);
            return;
        }
        View view9 = this.f23428L;
        if (view9 != null) {
            view9.setVisibility(0);
        }
        MoviesDetail moviesDetail19 = this.f23434h;
        final List<VideoTag> tags2 = moviesDetail19 == null ? null : moviesDetail19.getTags();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f13549b, 4);
        RecyclerView recyclerView3 = this.f23431e;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(gridLayoutManager);
        }
        FlowTagAdapter flowTagAdapter = new FlowTagAdapter(R.layout.item_tag_flow3, tags2);
        this.f23425I = flowTagAdapter;
        RecyclerView recyclerView4 = this.f23431e;
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(flowTagAdapter);
        }
        FlowTagAdapter flowTagAdapter2 = this.f23425I;
        if (flowTagAdapter2 != null) {
            flowTagAdapter2.m7827b(true);
        }
        if (tags2 != null) {
            num = Integer.valueOf(tags2.size());
        }
        C7261l.m1865c(num);
        if (num.intValue() > 12) {
            TextView textView7 = this.f23449w;
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
        } else {
            TextView textView8 = this.f23449w;
            if (textView8 != null) {
                textView8.setVisibility(8);
            }
            ImageView imageView3 = this.f23427K;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        }
        FlowTagAdapter flowTagAdapter3 = this.f23425I;
        if (flowTagAdapter3 == null) {
            return;
        }
        flowTagAdapter3.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.p0
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view10, int i) {
                VideoIntroFragment.m6612O(VideoIntroFragment.this, tags2, baseQuickAdapter, view10, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public static final void m6614M(VideoIntroFragment videoIntroFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Actor item;
        C7261l.m1863e(videoIntroFragment, "this$0");
        if (ApplicationC5344b.f22811h.m14597l()) {
            C5377i.m7491w(videoIntroFragment.f13549b);
            return;
        }
        C5503h c5503h = videoIntroFragment.f23422D;
        if (c5503h == null) {
            return;
        }
        ActressHorListAdapter actressHorListAdapter = videoIntroFragment.f23423G;
        Integer num = null;
        if (actressHorListAdapter != null && (item = actressHorListAdapter.getItem(i)) != null) {
            num = Integer.valueOf(item.getId());
        }
        C7261l.m1865c(num);
        c5503h.m7055d(num.intValue(), i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public static final void m6613N(VideoIntroFragment videoIntroFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(videoIntroFragment, "this$0");
        ActressHorListAdapter actressHorListAdapter = videoIntroFragment.f23423G;
        Actor item = actressHorListAdapter == null ? null : actressHorListAdapter.getItem(i);
        Bundle bundle = new Bundle();
        StringBuilder sb = new StringBuilder();
        sb.append(item == null ? 0 : item.getId());
        sb.append("");
        bundle.putString("id", sb.toString());
        C5377i.m7523O(videoIntroFragment.f13549b, StarDetailActivity.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public static final void m6612O(VideoIntroFragment videoIntroFragment, List list, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(videoIntroFragment, "this$0");
        Activity activity = videoIntroFragment.f13549b;
        VideoTag videoTag = (VideoTag) list.get(i);
        String str = null;
        String title = videoTag == null ? null : videoTag.getTitle();
        VideoTag videoTag2 = (VideoTag) list.get(i);
        if (videoTag2 != null) {
            str = videoTag2.getId();
        }
        TagFilterActivity.m5990Q0(activity, title, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public static final void m6605V(DialogC3342g dialogC3342g) {
        C7261l.m1863e(dialogC3342g, "$dialog");
        dialogC3342g.dismiss();
        AbstractC7225a<C7145r> abstractC7225a = f23418d;
        if (abstractC7225a != null) {
            abstractC7225a.mo803b();
        } else {
            C7261l.m1851q("mBuyMovieInterface");
            throw null;
        }
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    /* renamed from: W */
    private final void m6604W(boolean z) {
        MoviesProduct product;
        MoviesProduct product2;
        MoviesProduct product3;
        MoviesProduct product4;
        this.f23430N = z ? 1 : 0;
        int i = 0;
        MoviesProduct moviesProduct = null;
        if (!z) {
            Drawable drawable = this.f13549b.getDrawable(R.drawable.bg_subscribe_add);
            TextView textView = this.f23444r;
            if (textView != null) {
                textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            TextView textView2 = this.f23444r;
            if (textView2 != null) {
                textView2.setText(this.f13549b.getString(R.string.subscribe));
            }
            TextView textView3 = this.f23444r;
            if (textView3 != null) {
                textView3.setBackgroundResource(R.drawable.normal_btn_selector);
            }
            MoviesDetail moviesDetail = this.f23434h;
            String valueOf = String.valueOf((moviesDetail == null || (product = moviesDetail.getProduct()) == null) ? null : Integer.valueOf(product.getSubscribs() - 1));
            this.f23429M = valueOf;
            TextView textView4 = this.f23445s;
            if (textView4 != null) {
                textView4.setText(valueOf);
            }
            MoviesDetail moviesDetail2 = this.f23434h;
            MoviesProduct product5 = moviesDetail2 == null ? null : moviesDetail2.getProduct();
            if (product5 != null) {
                MoviesDetail moviesDetail3 = this.f23434h;
                product5.setSubscribs((moviesDetail3 == null || (product2 = moviesDetail3.getProduct()) == null) ? 0 : product2.getSubscribs() - 1);
            }
            MoviesDetail moviesDetail4 = this.f23434h;
            if (moviesDetail4 != null) {
                moviesProduct = moviesDetail4.getProduct();
            }
            if (moviesProduct == null) {
                return;
            }
            moviesProduct.setIs_subscrib(0);
            return;
        }
        TextView textView5 = this.f23444r;
        if (textView5 != null) {
            textView5.setText(this.f13549b.getString(R.string.has_subscribe));
        }
        TextView textView6 = this.f23444r;
        if (textView6 != null) {
            textView6.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        TextView textView7 = this.f23444r;
        if (textView7 != null) {
            textView7.setBackgroundResource(R.drawable.normal_btn_gray);
        }
        MoviesDetail moviesDetail5 = this.f23434h;
        String valueOf2 = String.valueOf((moviesDetail5 == null || (product3 = moviesDetail5.getProduct()) == null) ? null : Integer.valueOf(product3.getSubscribs() + 1));
        this.f23429M = valueOf2;
        TextView textView8 = this.f23445s;
        if (textView8 != null) {
            textView8.setText(valueOf2);
        }
        MoviesDetail moviesDetail6 = this.f23434h;
        MoviesProduct product6 = moviesDetail6 == null ? null : moviesDetail6.getProduct();
        if (product6 != null) {
            MoviesDetail moviesDetail7 = this.f23434h;
            if (moviesDetail7 != null && (product4 = moviesDetail7.getProduct()) != null) {
                i = product4.getSubscribs() + 1;
            }
            product6.setSubscribs(i);
        }
        MoviesDetail moviesDetail8 = this.f23434h;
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
    private final void m6601Z() {
        TextView textView;
        int i;
        MoviesProduct product;
        MoviesDetail moviesDetail = this.f23434h;
        boolean z = false;
        if (moviesDetail != null && (product = moviesDetail.getProduct()) != null && product.getIs_subscrib() == 0) {
            z = true;
        }
        if (z) {
            TextView textView2 = this.f23444r;
            if (textView2 != null) {
                textView2.setText(this.f13549b.getString(R.string.subscribe));
            }
            Drawable drawable = this.f13549b.getDrawable(R.drawable.bg_subscribe_add);
            TextView textView3 = this.f23444r;
            if (textView3 != null) {
                textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            textView = this.f23444r;
            if (textView == null) {
                return;
            }
            i = R.drawable.normal_btn_selector;
        } else {
            TextView textView4 = this.f23444r;
            if (textView4 != null) {
                textView4.setText(this.f13549b.getString(R.string.has_subscribe));
            }
            TextView textView5 = this.f23444r;
            if (textView5 != null) {
                textView5.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            textView = this.f23444r;
            if (textView == null) {
                return;
            }
            i = R.drawable.normal_btn_gray;
        }
        textView.setBackgroundResource(i);
    }

    @Override // com.limit.cache.p341i.AbstractC5558d
    /* renamed from: A */
    public void mo6619A(int i) {
        Actor item;
        Actor item2;
        Actor item3;
        ActressHorListAdapter actressHorListAdapter = this.f23423G;
        Integer num = null;
        if ((actressHorListAdapter == null || (item = actressHorListAdapter.getItem(i)) == null || item.getIs_subscrib() != 0) ? false : true) {
            ActressHorListAdapter actressHorListAdapter2 = this.f23423G;
            Actor item4 = actressHorListAdapter2 == null ? null : actressHorListAdapter2.getItem(i);
            if (item4 != null) {
                item4.setIs_subscrib(1);
            }
            C1483z.m20581e(this.f13549b, getString(R.string.follow_success));
            C7786c m177c = C7786c.m177c();
            StringBuilder sb = new StringBuilder();
            ActressHorListAdapter actressHorListAdapter3 = this.f23423G;
            if (actressHorListAdapter3 != null && (item3 = actressHorListAdapter3.getItem(i)) != null) {
                num = Integer.valueOf(item3.getId());
            }
            sb.append(num);
            sb.append("");
            m177c.m168l(new C5369a0(sb.toString(), 1));
        } else {
            ActressHorListAdapter actressHorListAdapter4 = this.f23423G;
            Actor item5 = actressHorListAdapter4 == null ? null : actressHorListAdapter4.getItem(i);
            if (item5 != null) {
                item5.setIs_subscrib(0);
            }
            C1483z.m20581e(this.f13549b, getString(R.string.unFollow_success));
            C7786c m177c2 = C7786c.m177c();
            StringBuilder sb2 = new StringBuilder();
            ActressHorListAdapter actressHorListAdapter5 = this.f23423G;
            if (actressHorListAdapter5 != null && (item2 = actressHorListAdapter5.getItem(i)) != null) {
                num = Integer.valueOf(item2.getId());
            }
            sb2.append(num);
            sb2.append("");
            m177c2.m168l(new C5369a0(sb2.toString(), 0));
        }
        ActressHorListAdapter actressHorListAdapter6 = this.f23423G;
        if (actressHorListAdapter6 == null) {
            return;
        }
        actressHorListAdapter6.notifyDataSetChanged();
    }

    @Override // com.limit.cache.p341i.AbstractC5558d
    /* renamed from: B */
    public void mo6618B(PromoLink promoLink) {
        C7261l.m1863e(promoLink, "promoLink");
        ApplicationC5344b.f22811h.m14593p(promoLink);
        C1482y.m20596b(ApplicationC5344b.f22811h.m14603f().getLink(), this.f13549b);
        C1483z.m20581e(this.f13549b, getString(R.string.copy_success));
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", ApplicationC5344b.f22811h.m14603f().getLink());
        startActivity(Intent.createChooser(intent, "分享"));
    }

    @Override // com.limit.cache.p341i.AbstractC5558d
    /* renamed from: G */
    public void mo6617G(List<? extends Movies> list) {
        C7261l.m1863e(list, "list");
    }

    /* renamed from: P */
    public void m6611P() {
        this.f23452z = (TextView) requireView().findViewById(R.id.tv_publish_time);
        this.f23421C = requireView().findViewById(R.id.cl_product);
        this.f23432f = requireView().findViewById(R.id.ly_star);
        this.f23424H = requireView().findViewById(R.id.tv_intro);
        this.f23441o = (TextView) requireView().findViewById(R.id.tv_title);
        this.f23419A = (TextView) requireView().findViewById(R.id.tv_serial);
        this.f23451y = (TextView) requireView().findViewById(R.id.tv_all_viewcount);
        this.f23433g = (RecyclerView) requireView().findViewById(R.id.recyclerView);
        this.f23431e = (RecyclerView) requireView().findViewById(R.id.tagRv);
        this.f23439m = requireView().findViewById(R.id.ll_product);
        this.f23443q = (TextView) requireView().findViewById(R.id.tv_view_num);
        this.f23442p = (TextView) requireView().findViewById(R.id.tv_des);
        this.f23440n = (LikeButton) requireView().findViewById(R.id.iv_zan);
        this.f23435i = (ImageView) requireView().findViewById(R.id.iv_favor);
        this.f23436j = (ImageView) requireView().findViewById(R.id.iv_cache);
        this.f23437k = (ImageView) requireView().findViewById(R.id.iv_share);
        this.f23438l = (ImageView) requireView().findViewById(R.id.iv_cover);
        this.f23449w = (TextView) requireView().findViewById(R.id.tv_show_more_tags);
        this.f23450x = (TextView) requireView().findViewById(R.id.tv_name);
        this.f23445s = (TextView) requireView().findViewById(R.id.tv_subscriber);
        this.f23444r = (TextView) requireView().findViewById(R.id.tv_follow);
        this.f23446t = (TextView) requireView().findViewById(R.id.tv_hot);
        this.f23447u = (TextView) requireView().findViewById(R.id.tv_works);
        this.f23448v = (TextView) requireView().findViewById(R.id.tv_tag);
        this.f23426J = requireView().findViewById(R.id.ll_all);
        this.f23427K = (ImageView) requireView().findViewById(R.id.iv_arrow);
        this.f23428L = requireView().findViewById(R.id.ll_tag);
    }

    /* renamed from: Q */
    public void m6610Q() {
        TextView textView = this.f23444r;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        ImageView imageView = this.f23435i;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        ImageView imageView2 = this.f23436j;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
        }
        ImageView imageView3 = this.f23437k;
        if (imageView3 != null) {
            imageView3.setOnClickListener(this);
        }
        View view = this.f23421C;
        if (view != null) {
            view.setOnClickListener(this);
        }
        LikeButton likeButton = this.f23440n;
        if (likeButton != null) {
            likeButton.setOnLikeListener(this);
        }
        View view2 = this.f23426J;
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
    public final void m6603X() {
        ImageView imageView = this.f23435i;
        if (imageView == null) {
            return;
        }
        imageView.setSelected(true);
    }

    /* renamed from: Y */
    public void m6602Y(C5503h c5503h) {
        C7261l.m1863e(c5503h, "presenter");
        this.f23422D = c5503h;
    }

    @Override // com.like.AbstractC5290d
    /* renamed from: e */
    public void mo6600e(LikeButton likeButton) {
        C7261l.m1863e(likeButton, "likeButton");
        if (ApplicationC5344b.f22811h.m14597l()) {
            C5377i.m7491w(this.f13549b);
            likeButton.setLiked(Boolean.FALSE);
            return;
        }
        MoviesDetail moviesDetail = this.f23434h;
        boolean z = false;
        if (moviesDetail != null && moviesDetail.getUp_down() == 1) {
            z = true;
        }
        String str = null;
        if (!z) {
            C5503h c5503h = this.f23422D;
            if (c5503h != null) {
                MoviesDetail moviesDetail2 = this.f23434h;
                c5503h.m7051h(moviesDetail2 == null ? null : moviesDetail2.getId());
            }
        } else {
            C1483z.m20581e(this.f13549b, getString(R.string.already_liked));
        }
        MoviesDetail moviesDetail3 = this.f23434h;
        String url = moviesDetail3 == null ? null : moviesDetail3.getUrl();
        MoviesDetail moviesDetail4 = this.f23434h;
        String title = moviesDetail4 == null ? null : moviesDetail4.getTitle();
        MoviesDetail moviesDetail5 = this.f23434h;
        if (moviesDetail5 != null) {
            str = moviesDetail5.getId();
        }
        C1481x.m20599j("video_long_detail_like", url, title, str);
    }

    @Override // com.like.AbstractC5290d
    /* renamed from: o */
    public void mo6599o(LikeButton likeButton) {
        C7261l.m1863e(likeButton, "likeButton");
        likeButton.setLiked(Boolean.TRUE);
        C1483z.m20581e(this.f13549b, getString(R.string.already_liked));
        MoviesDetail moviesDetail = this.f23434h;
        String str = null;
        String url = moviesDetail == null ? null : moviesDetail.getUrl();
        MoviesDetail moviesDetail2 = this.f23434h;
        String title = moviesDetail2 == null ? null : moviesDetail2.getTitle();
        MoviesDetail moviesDetail3 = this.f23434h;
        if (moviesDetail3 != null) {
            str = moviesDetail3.getId();
        }
        C1481x.m20599j("video_long_detail_like_un", url, title, str);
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
        C7261l.m1863e(view, C6475am.f26137aE);
        if (!C3341f.m14558a()) {
            return;
        }
        boolean z = true;
        String str2 = null;
        switch (view.getId()) {
            case R.id.cl_product /* 2131361988 */:
                Bundle bundle = new Bundle();
                MoviesDetail moviesDetail2 = this.f23434h;
                MoviesProduct product2 = moviesDetail2 == null ? null : moviesDetail2.getProduct();
                bundle.putString("id", product2 == null ? null : product2.getId());
                bundle.putString("title", product2 == null ? null : product2.getTitle());
                bundle.putString("avatar", product2 == null ? null : product2.getIcon());
                bundle.putString("subscribes", this.f23429M);
                bundle.putString("hots", product2 == null ? null : product2.getPlays());
                bundle.putString("videos", product2 == null ? null : product2.getVideos());
                bundle.putString("nation", product2 == null ? null : product2.getNation());
                if (product2 != null) {
                    str2 = product2.getIcon();
                }
                bundle.putString("icon", str2);
                bundle.putInt("isSub", this.f23430N);
                C5377i.m7523O(this.f13549b, ProductDetailActivity.class, bundle);
                return;
            case R.id.iv_cache /* 2131362261 */:
            case R.id.tv_down /* 2131362882 */:
                C5533j c5533j = C5533j.f23194a;
                MoviesDetail moviesDetail3 = this.f23434h;
                if (!c5533j.m6992a(moviesDetail3 == null ? null : moviesDetail3.getAllow_download())) {
                    return;
                }
                if (!ApplicationC5344b.f22811h.m14597l()) {
                    MoviesDetail moviesDetail4 = this.f23434h;
                    Integer valueOf = moviesDetail4 == null ? null : Integer.valueOf(moviesDetail4.getType());
                    if (valueOf != null && valueOf.intValue() == 2) {
                        MoviesDetail moviesDetail5 = this.f23434h;
                        if (moviesDetail5 == null || moviesDetail5.getIs_buy() != 1) {
                            z = false;
                        }
                        if (!z && !ApplicationC5344b.f22811h.m14599j()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("确认支付<font color='#FF940E'>");
                            MoviesDetail moviesDetail6 = this.f23434h;
                            sb.append((Object) (moviesDetail6 == null ? null : moviesDetail6.getPrice()));
                            sb.append("</font>元?");
                            final DialogC3342g dialogC3342g = new DialogC3342g(requireContext(), Html.fromHtml(sb.toString()));
                            dialogC3342g.m14551g(new DialogC3342g.AbstractC3343a() { // from class: com.limit.cache.ui.fragment.s0
                                @Override // com.basics.frame.widget.DialogC3342g.AbstractC3343a
                                /* renamed from: a */
                                public final void mo5347a() {
                                    VideoIntroFragment.m6605V(DialogC3342g.this);
                                }
                            });
                            dialogC3342g.show();
                            MoviesDetail moviesDetail7 = this.f23434h;
                            url = moviesDetail7 != null ? null : moviesDetail7.getUrl();
                            MoviesDetail moviesDetail8 = this.f23434h;
                            title = moviesDetail8 != null ? null : moviesDetail8.getTitle();
                            moviesDetail = this.f23434h;
                            if (moviesDetail != null) {
                                str2 = moviesDetail.getId();
                            }
                            str = "video_long_detail_download";
                        }
                        m6616K();
                        MoviesDetail moviesDetail72 = this.f23434h;
                        if (moviesDetail72 != null) {
                        }
                        MoviesDetail moviesDetail82 = this.f23434h;
                        if (moviesDetail82 != null) {
                        }
                        moviesDetail = this.f23434h;
                        if (moviesDetail != null) {
                        }
                        str = "video_long_detail_download";
                    } else {
                        if (((valueOf != null && valueOf.intValue() == 3) || (valueOf != null && valueOf.intValue() == 1)) && !ApplicationC5344b.f22811h.m14600i()) {
                            C5383m.m7426q(getContext());
                            MoviesDetail moviesDetail722 = this.f23434h;
                            if (moviesDetail722 != null) {
                            }
                            MoviesDetail moviesDetail822 = this.f23434h;
                            if (moviesDetail822 != null) {
                            }
                            moviesDetail = this.f23434h;
                            if (moviesDetail != null) {
                            }
                            str = "video_long_detail_download";
                        }
                        m6616K();
                        MoviesDetail moviesDetail7222 = this.f23434h;
                        if (moviesDetail7222 != null) {
                        }
                        MoviesDetail moviesDetail8222 = this.f23434h;
                        if (moviesDetail8222 != null) {
                        }
                        moviesDetail = this.f23434h;
                        if (moviesDetail != null) {
                        }
                        str = "video_long_detail_download";
                    }
                    C1481x.m20599j(str, url, title, str2);
                    return;
                }
                C5377i.m7491w(this.f13549b);
                return;
            case R.id.iv_favor /* 2131362275 */:
                if (ApplicationC5344b.f22811h.m14597l()) {
                    C5377i.m7491w(this.f13549b);
                } else {
                    MoviesDetail moviesDetail9 = this.f23434h;
                    if (moviesDetail9 == null || moviesDetail9.getIs_like() != 1) {
                        z = false;
                    }
                    if (z) {
                        C5377i.m7524N(this.f13549b, MySheetFolderActivity.class);
                    } else {
                        CreateSheetDialog createSheetDialog = this.f23420B;
                        if (createSheetDialog != null) {
                            createSheetDialog.show(getChildFragmentManager(), "sheetDialog");
                        }
                    }
                }
                MoviesDetail moviesDetail10 = this.f23434h;
                url = moviesDetail10 == null ? null : moviesDetail10.getUrl();
                MoviesDetail moviesDetail11 = this.f23434h;
                title = moviesDetail11 == null ? null : moviesDetail11.getTitle();
                MoviesDetail moviesDetail12 = this.f23434h;
                if (moviesDetail12 != null) {
                    str2 = moviesDetail12.getId();
                }
                str = "video_long_detail_favorites";
                C1481x.m20599j(str, url, title, str2);
                return;
            case R.id.iv_share /* 2131362316 */:
                C5503h c5503h = this.f23422D;
                if (c5503h != null) {
                    c5503h.m7052g();
                }
                MoviesDetail moviesDetail13 = this.f23434h;
                url = moviesDetail13 == null ? null : moviesDetail13.getUrl();
                MoviesDetail moviesDetail14 = this.f23434h;
                title = moviesDetail14 == null ? null : moviesDetail14.getTitle();
                MoviesDetail moviesDetail15 = this.f23434h;
                if (moviesDetail15 != null) {
                    str2 = moviesDetail15.getId();
                }
                str = "video_long_detail_share";
                C1481x.m20599j(str, url, title, str2);
                return;
            case R.id.ll_all /* 2131362356 */:
                FlowTagAdapter flowTagAdapter = this.f23425I;
                if (flowTagAdapter != null && flowTagAdapter.getItemCount() == 12) {
                    ImageView imageView = this.f23427K;
                    if (imageView != null) {
                        imageView.setImageResource(R.drawable.arrow_up);
                    }
                    FlowTagAdapter flowTagAdapter2 = this.f23425I;
                    if (flowTagAdapter2 != null) {
                        flowTagAdapter2.m7827b(false);
                    }
                    textView = this.f23449w;
                    if (textView == null) {
                        return;
                    }
                    i = R.string.hide_all;
                } else {
                    ImageView imageView2 = this.f23427K;
                    if (imageView2 != null) {
                        imageView2.setImageResource(R.drawable.arrow_down);
                    }
                    FlowTagAdapter flowTagAdapter3 = this.f23425I;
                    if (flowTagAdapter3 != null) {
                        flowTagAdapter3.m7827b(true);
                    }
                    textView = this.f23449w;
                    if (textView == null) {
                        return;
                    }
                    i = R.string.all;
                }
                textView.setText(i);
                return;
            case R.id.tv_follow /* 2131362885 */:
                if (!ApplicationC5344b.f22811h.m14597l()) {
                    C5503h c5503h2 = this.f23422D;
                    if (c5503h2 == null) {
                        return;
                    }
                    MoviesDetail moviesDetail16 = this.f23434h;
                    if (moviesDetail16 != null && (product = moviesDetail16.getProduct()) != null) {
                        str2 = product.getId();
                    }
                    c5503h2.m7054e(str2);
                    return;
                }
                C5377i.m7491w(this.f13549b);
                return;
            default:
                return;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_video_intro, viewGroup, false);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7786c.m177c().m162r(this);
    }

    @AbstractC7802m
    public final void onProductFollowEvent(ProductFollowEvent productFollowEvent) {
        C7261l.m1863e(productFollowEvent, "event");
        MoviesDetail moviesDetail = this.f23434h;
        MoviesProduct product = moviesDetail == null ? null : moviesDetail.getProduct();
        if (product != null) {
            product.setIs_subscrib(productFollowEvent.isSubs());
        }
        m6601Z();
        boolean z = true;
        if (productFollowEvent.isSubs() != 1) {
            z = false;
        }
        m6604W(z);
    }

    @AbstractC7802m
    public final void onSubscribeChangeEvent(C5369a0 c5369a0) {
        C7261l.m1863e(c5369a0, "event");
        ActressHorListAdapter actressHorListAdapter = this.f23423G;
        List<Actor> data = actressHorListAdapter == null ? null : actressHorListAdapter.getData();
        C7261l.m1865c(data);
        for (Actor actor : data) {
            if (C7261l.m1867a(actor.getId() + "", c5369a0.m7539a())) {
                actor.setIs_subscrib(c5369a0.m7538b() == 0 ? 0 : 1);
                ActressHorListAdapter actressHorListAdapter2 = this.f23423G;
                if (actressHorListAdapter2 == null) {
                    return;
                }
                actressHorListAdapter2.notifyDataSetChanged();
                return;
            }
        }
    }

    @AbstractC7802m
    public final void onVideoCacheEvent(VideoCacheEvent videoCacheEvent) {
        ImageView imageView;
        ImageView imageView2;
        C7261l.m1863e(videoCacheEvent, "event");
        if (videoCacheEvent.getType() == 1 && (imageView2 = this.f23436j) != null) {
            imageView2.setImageResource(R.drawable.download_press);
        }
        if (videoCacheEvent.getType() != -1 || (imageView = this.f23436j) == null) {
            return;
        }
        imageView.setImageResource(R.drawable.download_nopress);
    }

    @AbstractC7802m
    public final void onVideoLikeEvent(VideoLikeEvent videoLikeEvent) {
        C7261l.m1863e(videoLikeEvent, "event");
        if (videoLikeEvent.getType() == 0) {
            LikeButton likeButton = this.f23440n;
            if (likeButton != null) {
                likeButton.setLiked(Boolean.TRUE);
            }
            C1462i.m20662k(C1482y.m20594d(videoLikeEvent.getUpNum()), this.f23443q);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        m6602Y(new C5503h(this));
        m6611P();
        m6610Q();
        m6615L();
        C7786c.m177c().m164p(this);
    }

    @Override // com.limit.cache.p341i.AbstractC5558d
    /* renamed from: s */
    public void mo6598s() {
        Activity activity;
        int i;
        MoviesDetail moviesDetail = this.f23434h;
        if (!(moviesDetail != null && moviesDetail.getUp_down() == 1)) {
            MoviesDetail moviesDetail2 = this.f23434h;
            if (moviesDetail2 != null) {
                moviesDetail2.setUp_down(1);
            }
            LikeButton likeButton = this.f23440n;
            if (likeButton != null) {
                likeButton.setLiked(Boolean.TRUE);
            }
            MoviesDetail moviesDetail3 = this.f23434h;
            Integer num = null;
            MoviesProduct product = moviesDetail3 == null ? null : moviesDetail3.getProduct();
            if (product != null) {
                product.setIs_subscrib(1);
            }
            MoviesDetail moviesDetail4 = this.f23434h;
            if (moviesDetail4 != null) {
                Integer valueOf = moviesDetail4 == null ? null : Integer.valueOf(moviesDetail4.getUp_num() + 1);
                C7261l.m1865c(valueOf);
                moviesDetail4.setUp_num(valueOf.intValue());
            }
            MoviesDetail moviesDetail5 = this.f23434h;
            Integer valueOf2 = moviesDetail5 == null ? null : Integer.valueOf(moviesDetail5.getUp_num());
            C7261l.m1865c(valueOf2);
            C1462i.m20662k(C1482y.m20594d(valueOf2.intValue()), this.f23443q);
            C7786c m177c = C7786c.m177c();
            MoviesDetail moviesDetail6 = this.f23434h;
            if (moviesDetail6 != null) {
                num = Integer.valueOf(moviesDetail6.getUp_num());
            }
            C7261l.m1865c(num);
            m177c.m168l(new VideoLikeEvent(num.intValue(), 1));
            activity = this.f13549b;
            i = R.string.like_success;
        } else {
            MoviesDetail moviesDetail7 = this.f23434h;
            if (moviesDetail7 != null) {
                moviesDetail7.setUp_down(0);
            }
            LikeButton likeButton2 = this.f23440n;
            if (likeButton2 != null) {
                likeButton2.setLiked(Boolean.FALSE);
            }
            activity = this.f13549b;
            i = R.string.unlike_success;
        }
        C1483z.m20581e(activity, getString(i));
    }

    @Override // com.limit.cache.p341i.AbstractC5558d
    /* renamed from: u */
    public void mo6597u(CacheUrl cacheUrl) {
        C7261l.m1863e(cacheUrl, "cacheUrl");
        long m14381e = C3382g.m14381e(C1467m.m20649b());
        C1459g.f6860a.m20683a(C7261l.m1857k("availablesize:", Long.valueOf(m14381e)));
        String str = null;
        View view = null;
        if (m14381e < IjkMediaMeta.AV_CH_STEREO_RIGHT) {
            ToastUtils.m14501s("空间不足！！！", new Object[0]);
            View view2 = getView();
            if (view2 != null) {
                view = view2.findViewById(R$id.iv_cache);
            }
            ((ImageView) view).setEnabled(true);
            return;
        }
        C1483z.m20581e(this.f13549b, "已添加到下载队列");
        ImageView imageView = this.f23436j;
        if (imageView != null) {
            imageView.setEnabled(true);
        }
        MoviesDetail moviesDetail = this.f23434h;
        if (moviesDetail != null) {
            moviesDetail.setIs_cache(1);
        }
        ImageView imageView2 = this.f23436j;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.download_press);
        }
        MoviesDetail moviesDetail2 = this.f23434h;
        long m7419c = C5386n.m7419c(moviesDetail2 == null ? null : moviesDetail2.getTitle(), cacheUrl.getUrl(), this.f13549b);
        C5391o c5391o = C5391o.f22903a;
        MoviesDetail moviesDetail3 = this.f23434h;
        String id = moviesDetail3 == null ? null : moviesDetail3.getId();
        String url = cacheUrl.getUrl();
        C7261l.m1864d(url, "cacheUrl.url");
        MoviesDetail moviesDetail4 = this.f23434h;
        String title = moviesDetail4 == null ? null : moviesDetail4.getTitle();
        MoviesDetail moviesDetail5 = this.f23434h;
        if (moviesDetail5 != null) {
            str = moviesDetail5.getCover();
        }
        c5391o.m7412b(id, url, title, str, "00:00:00", m7419c);
        C7786c.m177c().m168l(new VideoCacheEvent(0));
    }

    @Override // com.limit.cache.p341i.AbstractC5558d
    /* renamed from: z */
    public void mo6596z() {
        MoviesProduct product;
        MoviesProduct product2;
        MoviesDetail moviesDetail = this.f23434h;
        int i = 0;
        boolean z = (moviesDetail == null || (product = moviesDetail.getProduct()) == null || product.getIs_subscrib() != 1) ? false : true;
        C1483z.m20581e(this.f13549b, getString(z ? R.string.cancel_product_subscribe : R.string.subscribe_success));
        C7786c m177c = C7786c.m177c();
        MoviesDetail moviesDetail2 = this.f23434h;
        String valueOf = String.valueOf(moviesDetail2 == null ? null : moviesDetail2.getId());
        MoviesDetail moviesDetail3 = this.f23434h;
        if (moviesDetail3 != null && (product2 = moviesDetail3.getProduct()) != null) {
            i = product2.getIs_subscrib();
        }
        String name = ProductDetailListActivity.class.getName();
        C7261l.m1864d(name, "ProductDetailListActivity::class.java.name");
        m177c.m168l(new ProductFollowEvent(valueOf, i, name));
        m6604W(!z);
    }
}
