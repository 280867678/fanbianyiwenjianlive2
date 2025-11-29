package com.one.cucumber.p292ui.mine;

import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.CommunityGraphicAdapter;
import com.one.cucumber.adapter.CommunityLabelsAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.GIfBean;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.OtherUserInfoBean;
import com.one.cucumber.entity.SearchResult;
import com.one.cucumber.entity.event.GirlMovChangeEvent;
import com.one.cucumber.entity.event.GoodColumnEvent;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.C8949d;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.UserCommunityFragment;
import com.one.cucumber.p292ui.topic.TopicDetailsActivity;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.CommunityDetailActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.p292ui.video.WonderfulAreaDetailActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.AbstractC10715s;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10712p;
import com.one.cucumber.utils.C10716t;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.GridItemDecoration;
import com.one.cucumber.widget.UserBadgeView;
import com.tomatolive.library.http.RequestParams;
import de.greenrobot.event.EventBus;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.one.cucumber.ui.mine.UserCommunityFragment */
/* loaded from: classes4.dex */
public class UserCommunityFragment extends BaseRecyclerViewFragment implements View.OnClickListener, BaseQuickAdapter.OnItemClickListener {

    /* renamed from: b */
    private static String f33347b = "KEY_TYPE";

    /* renamed from: c */
    private static String f33348c = "KEY_INVITE_CODE";

    /* renamed from: d */
    private static String f33349d = "KEY_USER_ID";

    /* renamed from: e */
    private static String f33350e = "KEY_LAZY";

    /* renamed from: f */
    private static String f33351f = "KEY_USER_TYPE";

    /* renamed from: g */
    private static final String f33352g = "queryType";

    /* renamed from: h */
    private static final String f33353h = "id";

    /* renamed from: i */
    private static final int f33354i = 2;

    /* renamed from: a */
    OtherUserInfoBean f33355a;

    /* renamed from: j */
    private LinearLayout f33356j;

    /* renamed from: k */
    private TextView f33357k;

    /* renamed from: l */
    private TextView f33358l;

    /* renamed from: m */
    private TextView f33359m;

    /* renamed from: n */
    private GridItemDecoration f33360n;

    /* renamed from: o */
    private int f33361o;

    /* renamed from: p */
    private BaseModel2<MyVideoBean> f33362p;

    /* renamed from: q */
    private boolean f33363q;

    /* renamed from: s */
    private BaseQuickAdapter<MyVideoBean, BaseViewHolder> f33365s;

    /* renamed from: w */
    private Gloading.Holder f33369w;

    /* renamed from: x */
    private ImageView f33370x;

    /* renamed from: y */
    private TextView f33371y;

    /* renamed from: r */
    private boolean f33364r = true;

    /* renamed from: t */
    private int f33366t = 3;

    /* renamed from: u */
    private String f33367u = "";

    /* renamed from: v */
    private String f33368v = "";

    /* renamed from: com.one.cucumber.ui.mine.UserCommunityFragment$a */
    /* loaded from: classes4.dex */
    public static class C9942a {

        /* renamed from: a */
        public static final int f33395a = 1;

        /* renamed from: b */
        public static final int f33396b = 2;

        /* renamed from: c */
        public static final int f33397c = 3;

        /* renamed from: d */
        private static final int f33398d = 2;
    }

    /* renamed from: com.one.cucumber.ui.mine.UserCommunityFragment$b */
    /* loaded from: classes4.dex */
    public static class C9943b {

        /* renamed from: a */
        public static final int f33399a = 1;

        /* renamed from: b */
        public static final int f33400b = 2;

        /* renamed from: c */
        public static final int f33401c = 3;

        /* renamed from: d */
        public static final int f33402d = 4;

        /* renamed from: e */
        public static final int f33403e = 6;

        /* renamed from: f */
        public static final int f33404f = 7;

        /* renamed from: g */
        public static final int f33405g = 8;

        /* renamed from: h */
        public static final int f33406h = 10;
    }

    /* renamed from: d */
    static /* synthetic */ int m38711d(UserCommunityFragment userCommunityFragment) {
        int i = userCommunityFragment.pageNo;
        userCommunityFragment.pageNo = i + 1;
        return i;
    }

    /* renamed from: k */
    static /* synthetic */ int m38704k(UserCommunityFragment userCommunityFragment) {
        int i = userCommunityFragment.pageNo;
        userCommunityFragment.pageNo = i + 1;
        return i;
    }

    /* renamed from: q */
    static /* synthetic */ int m38698q(UserCommunityFragment userCommunityFragment) {
        int i = userCommunityFragment.pageNo;
        userCommunityFragment.pageNo = i + 1;
        return i;
    }

    /* renamed from: a */
    public static UserCommunityFragment m38733a(int i, String str, boolean z) {
        UserCommunityFragment userCommunityFragment = new UserCommunityFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(f33347b, i);
        bundle.putString(f33348c, str);
        bundle.putBoolean(f33350e, z);
        userCommunityFragment.setArguments(bundle);
        return userCommunityFragment;
    }

    /* renamed from: a */
    public static UserCommunityFragment m38732a(int i, String str, boolean z, int i2) {
        UserCommunityFragment userCommunityFragment = new UserCommunityFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(f33347b, i);
        bundle.putString(f33348c, str);
        bundle.putBoolean(f33350e, z);
        bundle.putInt(f33351f, i2);
        userCommunityFragment.setArguments(bundle);
        return userCommunityFragment;
    }

    /* renamed from: b */
    public static UserCommunityFragment m38717b(int i, String str, boolean z, int i2) {
        UserCommunityFragment userCommunityFragment = new UserCommunityFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(f33347b, i);
        bundle.putString(f33349d, str);
        bundle.putBoolean(f33350e, z);
        bundle.putInt(f33351f, i2);
        userCommunityFragment.setArguments(bundle);
        return userCommunityFragment;
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        Gloading.Holder holder = this.f33369w;
        if (holder == null || holder.getWrapper() == null) {
            this.f33369w = Gloading.inject(onCreateView.findViewById(C8607R.C8610id.refreshLayout));
            m38735a();
            initView();
            if (!this.f33363q) {
                refresh();
            } else if (this.f33364r && this.isVisibleToUser) {
                refresh();
            }
        } else {
            ViewGroup viewGroup2 = (ViewGroup) this.f33369w.getWrapper().getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.f33369w.getWrapper());
                this.f33369w = Gloading.inject(onCreateView.findViewById(C8607R.C8610id.refreshLayout));
                m38735a();
                initView();
                if (this.f33362p != null) {
                    this.f33369w.showLoadSuccess();
                    if (18 > this.f33362p.dataList.size()) {
                        this.refreshLayout.mo33355f();
                    }
                    if (this.f33362p.pageNo != 1 || this.f33362p.dataList.size() > 0) {
                        this.f33369w.showLoadSuccess();
                    } else {
                        this.f33369w.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.video_empty);
                    }
                    if (this.f33362p.dataList.size() > 0) {
                        this.pageNo++;
                    }
                    this.refreshLayout.mo33363d();
                    this.refreshLayout.mo33366c();
                    this.f33365s.addData(this.f33362p.dataList);
                } else {
                    this.f33369w.showEmpty();
                }
            }
        }
        return onCreateView;
    }

    /* renamed from: a */
    public void m38722a(String str) {
        this.f33367u = str;
        refresh();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        if (this.f33363q) {
            refresh();
        }
    }

    /* renamed from: a */
    public void m38735a() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f33366t = arguments.getInt(f33347b, 3);
            this.f33363q = arguments.getBoolean(f33350e);
            this.f33361o = arguments.getInt(f33351f);
            this.f33367u = arguments.getString(f33348c);
            this.f33368v = arguments.getString(f33349d);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.pageNo = 1;
        try {
            this.refreshLayout.mo33328t(false);
            this.recyclerView.scrollTo(0, 0);
            this.f33365s.getData().clear();
            this.f33369w.showLoading();
            m38712d();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onVisibleLoad() {
        super.onVisibleLoad();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        m38712d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38720a(ArrayList<GIfBean> arrayList, MyVideoBean myVideoBean) {
        if (arrayList != null && arrayList.size() != 0) {
            if (myVideoBean.getResourceType() == 7) {
                this.f33370x.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
                TextView textView = this.f33371y;
                textView.setText("" + myVideoBean.getDownCnt() + 1);
                C9989d.m38529a().m38523a(myVideoBean.getMovName(), myVideoBean.getId(), 0, myVideoBean.getJCoverItem().get(0).toString(), arrayList.get(0).getSize(), arrayList.get(0).getDownAddr(), "0", myVideoBean.getVipFlag(), myVideoBean.getMins());
                return;
            }
            TextView textView2 = this.f33371y;
            textView2.setText("" + myVideoBean.getDownCnt() + 1);
            m38721a(arrayList.get(0).getDownAddr(), myVideoBean.getMovName(), arrayList.get(0).getSize());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38730a(final MyVideoBean myVideoBean) {
        C8940b.m41306a(C8915i.f29246cI, GIfBean.class).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(myVideoBean.getId())).m41253a(new RequestCallback<GIfBean>() { // from class: com.one.cucumber.ui.mine.UserCommunityFragment.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GIfBean> baseModel2, boolean z) {
                UserCommunityFragment.this.m38720a(baseModel2.dataList, myVideoBean);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<GIfBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                UserCommunityFragment.this.hideWaitingDialog();
            }
        });
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        int i = this.f33361o;
        if (i == 1 || i == 2) {
            this.f33356j.setVisibility(8);
        } else if (i != 3) {
            this.f33356j.setVisibility(0);
        } else if (this.f33366t != 8) {
            this.f33356j.setVisibility(0);
        } else {
            this.f33356j.setVisibility(8);
        }
        this.f33365s = new C99312(C8607R.C8611layout.item_community_graphic);
        this.recyclerView.setAdapter(this.f33365s);
        this.f33365s.setOnItemClickListener(this);
        if (this.f33366t == 3) {
            this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
            return;
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 1);
        if (this.f33360n == null) {
            this.f33360n = new GridItemDecoration.C10933a(getActivity()).m35328d(C8607R.dimen.dimen_10).m35329c(C8607R.dimen.dimen_1).m35333a(C8607R.color.dd_page_bg).m35332a(true).m35335a();
            this.recyclerView.addItemDecoration(this.f33360n);
        }
        this.recyclerView.setLayoutManager(gridLayoutManager);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.mine.UserCommunityFragment$2 */
    /* loaded from: classes4.dex */
    public class C99312 extends BaseQuickAdapter<MyVideoBean, BaseViewHolder> {
        C99312(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(final BaseViewHolder baseViewHolder, final MyVideoBean myVideoBean) {
            if (UserCommunityFragment.this.f33355a != null) {
                baseViewHolder.setText(C8607R.C8610id.tv_upload_name, Html.fromHtml(UserCommunityFragment.this.f33355a.getName()));
                baseViewHolder.setText(C8607R.C8610id.tv_video_title, Html.fromHtml(myVideoBean.getMovName()));
                baseViewHolder.setGone(C8607R.C8610id.tv_video_title, UserCommunityFragment.this.f33366t != 10);
                baseViewHolder.setText(C8607R.C8610id.tv_short_essay_title, Html.fromHtml(myVideoBean.getMovName()));
                baseViewHolder.setGone(C8607R.C8610id.tv_short_essay_title, UserCommunityFragment.this.f33366t == 10);
                baseViewHolder.setText(C8607R.C8610id.tv_short_essay_content, !TextUtils.isEmpty(myVideoBean.getContent()) ? Html.fromHtml(myVideoBean.getContent()) : "");
                baseViewHolder.setGone(C8607R.C8610id.tv_short_essay_content, UserCommunityFragment.this.f33366t == 10);
                int i = C8607R.C8610id.tv_topics_name;
                baseViewHolder.setText(i, "#" + myVideoBean.getTopicName());
                baseViewHolder.setGone(C8607R.C8610id.tv_topics_name, TextUtils.isEmpty(myVideoBean.getTopicName()) ^ true);
                baseViewHolder.getView(C8607R.C8610id.tv_topics_name).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.UserCommunityFragment.2.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        TopicDetailsActivity.m37940a(UserCommunityFragment.this.getContext(), myVideoBean.getTopicId());
                    }
                });
                RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(C8607R.C8610id.labels_recycler);
                int i2 = 8;
                if (myVideoBean.getTagName() == null || myVideoBean.getTagName().size() <= 0) {
                    recyclerView.setVisibility(8);
                } else {
                    CommunityLabelsAdapter communityLabelsAdapter = new CommunityLabelsAdapter(UserCommunityFragment.this.getActivity());
                    recyclerView.setAdapter(communityLabelsAdapter);
                    recyclerView.setLayoutManager(new LinearLayoutManager(UserCommunityFragment.this.getActivity(), 0, false));
                    communityLabelsAdapter.m41900a(myVideoBean.getTagName());
                    communityLabelsAdapter.notifyDataSetChanged();
                    recyclerView.setVisibility(0);
                }
                baseViewHolder.setText(C8607R.C8610id.tv_comment_num, C10724x.m35986e(myVideoBean.getCommentCnt()));
                baseViewHolder.setText(C8607R.C8610id.tv_favorite_num, C10724x.m35986e(myVideoBean.getFavorCnt()));
                final ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.img_favorite);
                ((UserBadgeView) baseViewHolder.getView(C8607R.C8610id.view_badge)).setVisibility(8);
                if (myVideoBean.getResourceType() == 7 || myVideoBean.getResourceType() == 1 || myVideoBean.getResourceType() == 3 || myVideoBean.getResourceType() == 2) {
                    baseViewHolder.setVisible(C8607R.C8610id.img_download, true);
                    baseViewHolder.setVisible(C8607R.C8610id.tv_download_num, true);
                    int i3 = C8607R.C8610id.tv_download_num;
                    baseViewHolder.setText(i3, myVideoBean.getDownCnt() + "");
                    if (myVideoBean.getResourceType() == 7) {
                        if (C10716t.m36078b(myVideoBean.getMovName())) {
                            baseViewHolder.setImageResource(C8607R.C8610id.img_download, C8607R.C8609drawable.common_shortvideo_icon_download_selected);
                        } else {
                            baseViewHolder.setImageResource(C8607R.C8610id.img_download, C8607R.C8609drawable.common_shortvideo_icon_download_normal);
                        }
                    } else if (C10712p.m36126a(myVideoBean.getId())) {
                        baseViewHolder.setImageResource(C8607R.C8610id.img_download, C8607R.C8609drawable.common_shortvideo_icon_download_selected);
                    } else {
                        baseViewHolder.setImageResource(C8607R.C8610id.img_download, C8607R.C8609drawable.common_shortvideo_icon_download_normal);
                    }
                }
                baseViewHolder.setVisible(C8607R.C8610id.tv_related_original_video, myVideoBean.getOriginalMovid() > 0);
                baseViewHolder.getView(C8607R.C8610id.tv_related_original_video).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.UserCommunityFragment.2.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        VideoPlayActivity.m37182a(UserCommunityFragment.this.getContext(), myVideoBean.getOriginalMovid());
                        EventBus.getDefault().post(new GirlMovChangeEvent(myVideoBean.getId(), myVideoBean.getAddress()));
                    }
                });
                baseViewHolder.getView(C8607R.C8610id.img_download).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.UserCommunityFragment.2.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        UserCommunityFragment.this.f33371y = (TextView) baseViewHolder.getView(C8607R.C8610id.tv_download_num);
                        UserCommunityFragment.this.f33370x = (ImageView) baseViewHolder.getView(C8607R.C8610id.img_download);
                        if (myVideoBean.getResourceType() != 7) {
                            UserCommunityFragment.this.m38730a(myVideoBean);
                        } else if (!C10712p.m36126a(myVideoBean.getId())) {
                            UserCommunityFragment.this.m38730a(myVideoBean);
                            C8932e.m41311a("首页", C9025c.C9089w.C9095f.f30027a, C9025c.C9089w.C9095f.f30032f, myVideoBean.getId() + C10724x.m35987d(myVideoBean.getMovName()));
                        }
                    }
                });
                baseViewHolder.getView(C8607R.C8610id.img_favorite).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.-$$Lambda$UserCommunityFragment$2$0jGe2TWmvH6xg4FQyvtI2e6aHiY
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        UserCommunityFragment.C99312.this.m38692a(myVideoBean, imageView, baseViewHolder, view);
                    }
                });
                C8930b.m41342a((CircleImageView) baseViewHolder.getView(C8607R.C8610id.img_upload_avatar), UserCommunityFragment.this.f33355a.getIcon());
                int i4 = C8607R.C8610id.tv_video_upload_time;
                baseViewHolder.setText(i4, "发表于:" + C10724x.m35985e(myVideoBean.getGmtCreate()));
                final RecyclerView recyclerView2 = (RecyclerView) baseViewHolder.getView(C8607R.C8610id.rv_graphic_list);
                if (myVideoBean.getResourceType() != 10) {
                    i2 = 0;
                }
                recyclerView2.setVisibility(i2);
                final CommunityGraphicAdapter communityGraphicAdapter = new CommunityGraphicAdapter(UserCommunityFragment.this.getContext());
                if (myVideoBean.getResourceType() == 7) {
                    communityGraphicAdapter.m41984a(true);
                    communityGraphicAdapter.m41986a(myVideoBean);
                }
                final boolean[] zArr = {false};
                if (myVideoBean.getJCoverItem().size() == 1) {
                    recyclerView2.setLayoutManager(new GridLayoutManager(UserCommunityFragment.this.getActivity(), 1) { // from class: com.one.cucumber.ui.mine.UserCommunityFragment.2.4
                        @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
                        public void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i5, int i6) {
                            super.onMeasure(recycler, state, i5, i6);
                            if (!zArr[0]) {
                                int measuredWidth = recyclerView2.getMeasuredWidth();
                                int measuredWidth2 = recyclerView2.getMeasuredWidth();
                                communityGraphicAdapter.m41991a((measuredWidth / 16) * 9);
                                communityGraphicAdapter.notifyDataSetChanged();
                                setMeasuredDimension(measuredWidth, measuredWidth2);
                                zArr[0] = true;
                            }
                        }
                    });
                } else {
                    recyclerView2.setLayoutManager(new GridLayoutManager(UserCommunityFragment.this.getActivity(), 3) { // from class: com.one.cucumber.ui.mine.UserCommunityFragment.2.5
                        @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
                        public void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i5, int i6) {
                            super.onMeasure(recycler, state, i5, i6);
                            if (!zArr[0]) {
                                int measuredWidth = recyclerView2.getMeasuredWidth();
                                int measuredWidth2 = recyclerView2.getMeasuredWidth();
                                communityGraphicAdapter.m41991a(measuredWidth / 3);
                                communityGraphicAdapter.notifyDataSetChanged();
                                setMeasuredDimension(measuredWidth, measuredWidth2);
                                zArr[0] = true;
                            }
                        }
                    });
                }
                recyclerView2.setAdapter(communityGraphicAdapter);
                communityGraphicAdapter.m41981b(myVideoBean.getJCoverItem());
                communityGraphicAdapter.m41985a(myVideoBean.getJCoverItem());
                return;
            }
            C10624ag.m36660a("test", "user is null");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m38692a(MyVideoBean myVideoBean, ImageView imageView, BaseViewHolder baseViewHolder, View view) {
            if (C10537c.m36867b(UserCommunityFragment.this.getContext()) && !myVideoBean.isHasFavo()) {
                imageView.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
                int i = C8607R.C8610id.tv_favorite_num;
                baseViewHolder.setText(i, (myVideoBean.getFavorCnt() + 1) + "");
                myVideoBean.setHasFavo(true);
                UserCommunityFragment.this.m38734a(myVideoBean.getId());
            }
        }
    }

    /* renamed from: a */
    public void m38734a(int i) {
        C8940b.m41306a(C8915i.f29252cO, String.class).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(i)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.mine.UserCommunityFragment.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* renamed from: b */
    private String m38716b(MyVideoBean myVideoBean) {
        String _$1080p = myVideoBean.getAddress().get_$1080P();
        if (!TextUtils.isEmpty(_$1080p)) {
            return _$1080p;
        }
        String _$720p = myVideoBean.getAddress().get_$720P();
        if (!TextUtils.isEmpty(_$720p)) {
            return _$720p;
        }
        String _$480p = myVideoBean.getAddress().get_$480P();
        if (!TextUtils.isEmpty(_$480p)) {
            return _$480p;
        }
        String _$360p = myVideoBean.getAddress().get_$360P();
        if (!TextUtils.isEmpty(_$360p)) {
            return _$360p;
        }
        String _$240p = myVideoBean.getAddress().get_$240P();
        return !TextUtils.isEmpty(_$240p) ? _$240p : myVideoBean.getjCover();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_user_upload;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33356j = (LinearLayout) findViewById(C8607R.C8610id.ll_buttons);
        this.f33357k = (TextView) findViewById(C8607R.C8610id.tv_long_video);
        this.f33358l = (TextView) findViewById(C8607R.C8610id.tv_short_video);
        this.f33359m = (TextView) findViewById(C8607R.C8610id.tv_gif);
        this.f33357k.setOnClickListener(this);
        this.f33358l.setOnClickListener(this);
        this.f33359m.setOnClickListener(this);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.tv_long_video || view.getId() == C8607R.C8610id.tv_short_video || view.getId() == C8607R.C8610id.tv_gif) {
            m38731a(view.getId());
            if (view.getId() == C8607R.C8610id.tv_long_video) {
                this.f33366t = 1;
            }
            if (view.getId() == C8607R.C8610id.tv_short_video) {
                this.f33366t = 3;
            }
            if (view.getId() == C8607R.C8610id.tv_gif) {
                this.f33366t = 2;
            }
            this.pageNo = 1;
            initView();
            m38712d();
        }
    }

    /* renamed from: a */
    private void m38731a(long j) {
        for (int i = 0; i < this.f33356j.getChildCount(); i++) {
            View childAt = this.f33356j.getChildAt(i);
            if (childAt.getId() == j) {
                childAt.setBackgroundColor(getResources().getColor(C8607R.color.white));
            } else {
                childAt.setBackgroundColor(getResources().getColor(C8607R.color.background));
            }
        }
    }

    /* renamed from: b */
    public void m38719b() {
        this.f33356j.setVisibility(8);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List data = baseQuickAdapter.getData();
        if (data.size() > i) {
            MyVideoBean myVideoBean = (MyVideoBean) data.get(i);
            if (myVideoBean.getResourceType() == 7) {
                CommunityDetailActivity.m37706a(getContext(), myVideoBean.getId() == 0 ? myVideoBean.getMovId() : myVideoBean.getId(), 1, myVideoBean.getJCoverItem());
            } else {
                CommunityDetailActivity.m37706a(getContext(), myVideoBean.getId() == 0 ? myVideoBean.getMovId() : myVideoBean.getId(), myVideoBean.getResourceType(), myVideoBean.getJCoverItem());
            }
        }
    }

    /* renamed from: d */
    private void m38712d() {
        if (C10633an.m36595a().m36558l() == null) {
            this.f33369w.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.video_empty);
        } else if (this.f33361o != 2 || this.f33366t != 7) {
            if (this.f33366t == 8) {
                m38714c();
                return;
            }
            C8949d dVar = null;
            if (!TextUtils.isEmpty(this.f33367u)) {
                dVar = C8940b.m41306a(C8915i.f29317da, MyVideoBean.class).m41250a("inviteCode", this.f33367u);
            } else if (!TextUtils.isEmpty(this.f33368v)) {
                dVar = C8940b.m41306a(C8915i.f29318db, MyVideoBean.class).m41250a(TopicDb.COLUMN_NAME_USERID, this.f33368v);
            }
            if (dVar == null) {
                this.f33369w.showNetError();
            } else {
                dVar.m41250a("type", Integer.valueOf(this.f33366t)).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.pageNo)).m41250a(RequestParams.PAGE_SIZE, (Object) 18).m41253a(new RequestCallback<MyVideoBean>() { // from class: com.one.cucumber.ui.mine.UserCommunityFragment.4
                    @Override // com.one.cucumber.net.net2.RequestCallback
                    public void onSuccess(BaseModel2<MyVideoBean> baseModel2, boolean z) {
                        UserCommunityFragment.this.f33362p = baseModel2;
                        if (18 > baseModel2.dataList.size()) {
                            UserCommunityFragment.this.refreshLayout.mo33355f();
                        }
                        if (baseModel2.pageNo != 1 || baseModel2.dataList.size() > 0) {
                            UserCommunityFragment.this.f33369w.showLoadSuccess();
                        } else {
                            UserCommunityFragment.this.f33369w.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.video_empty);
                        }
                        if (baseModel2.dataList.size() > 0) {
                            UserCommunityFragment.m38711d(UserCommunityFragment.this);
                        }
                        UserCommunityFragment.this.refreshLayout.mo33363d();
                        UserCommunityFragment.this.refreshLayout.mo33366c();
                        UserCommunityFragment.this.f33365s.addData((Collection) baseModel2.dataList);
                    }

                    @Override // com.one.cucumber.net.net2.RequestCallback
                    public void onFail(BaseModel2<MyVideoBean> baseModel2, Throwable th) {
                        super.onFail(baseModel2, th);
                        if (UserCommunityFragment.this.f33365s.getData().size() > 0) {
                            UserCommunityFragment.this.refreshLayout.mo33363d();
                            UserCommunityFragment.this.refreshLayout.mo33366c();
                            return;
                        }
                        UserCommunityFragment.this.f33369w.showNetError();
                    }

                    @Override // com.one.cucumber.net.net2.RequestCallback
                    public void onFinish() {
                        super.onFinish();
                    }
                });
            }
        }
    }

    /* renamed from: c */
    public void m38714c() {
        C8940b.m41306a(C8915i.f29337du, MyVideoBean.class).m41250a("inviteCode", this.f33367u).m41250a("type", Integer.valueOf(this.f33366t)).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.pageNo)).m41250a(RequestParams.PAGE_SIZE, (Object) 18).m41254a(1).m41253a(new RequestCallback<MyVideoBean>() { // from class: com.one.cucumber.ui.mine.UserCommunityFragment.5
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<MyVideoBean> baseModel2, boolean z) {
                UserCommunityFragment.this.f33362p = baseModel2;
                if (18 > baseModel2.dataList.size()) {
                    UserCommunityFragment.this.refreshLayout.mo33355f();
                }
                if (baseModel2.pageNo != 1 || baseModel2.dataList.size() > 0) {
                    UserCommunityFragment.this.f33369w.showLoadSuccess();
                } else {
                    UserCommunityFragment.this.f33369w.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.video_empty);
                }
                if (baseModel2.dataList.size() > 0) {
                    UserCommunityFragment.m38704k(UserCommunityFragment.this);
                }
                UserCommunityFragment.this.refreshLayout.mo33363d();
                UserCommunityFragment.this.refreshLayout.mo33366c();
                UserCommunityFragment.this.f33365s.addData((Collection) baseModel2.dataList);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<MyVideoBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                if (UserCommunityFragment.this.f33365s.getData().size() > 0) {
                    UserCommunityFragment.this.refreshLayout.mo33363d();
                    UserCommunityFragment.this.refreshLayout.mo33366c();
                    return;
                }
                UserCommunityFragment.this.f33369w.showNetError();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* renamed from: b */
    private void m38718b(int i) {
        C8940b.m41306a(C8915i.f29133aB, SearchResult.class).m41250a("id", Long.valueOf(this.f33355a.getActorId())).m41250a(f33352g, Integer.valueOf(this.f33366t)).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.pageNo)).m41250a(RequestParams.PAGE_SIZE, (Object) 18).m41254a(1).m41253a(new RequestCallback<SearchResult>() { // from class: com.one.cucumber.ui.mine.UserCommunityFragment.6
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<SearchResult> baseModel2, boolean z) {
                if (18 > baseModel2.dataList.size()) {
                    UserCommunityFragment.this.refreshLayout.mo33355f();
                }
                if (baseModel2.pageNo != 1 || baseModel2.dataList.size() > 0) {
                    UserCommunityFragment.this.f33369w.showLoadSuccess();
                } else {
                    UserCommunityFragment.this.f33369w.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.video_empty);
                }
                if (baseModel2.dataList.size() > 0) {
                    UserCommunityFragment.m38698q(UserCommunityFragment.this);
                }
                UserCommunityFragment.this.refreshLayout.mo33363d();
                UserCommunityFragment.this.refreshLayout.mo33366c();
                UserCommunityFragment.this.f33365s.addData((Collection) SearchResult.toMyVideoBeanList(baseModel2.dataList));
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<SearchResult> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                if (UserCommunityFragment.this.f33365s.getData().size() > 0) {
                    UserCommunityFragment.this.refreshLayout.mo33363d();
                    UserCommunityFragment.this.refreshLayout.mo33366c();
                    return;
                }
                UserCommunityFragment.this.f33369w.showNetError();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* renamed from: a */
    public void m38729a(OtherUserInfoBean otherUserInfoBean) {
        this.f33355a = otherUserInfoBean;
        if (this.f33361o == 2 && this.f33366t == 7) {
            m38718b(this.pageNo);
        }
    }

    /* renamed from: a */
    private void m38721a(String str, String str2, long j) {
        new C10716t().m36087a(this.mContext, str, str2, j, new AbstractC10715s() { // from class: com.one.cucumber.ui.mine.UserCommunityFragment.7
            @Override // com.one.cucumber.utils.AbstractC10715s
            /* renamed from: a */
            public void mo36076a() {
            }

            @Override // com.one.cucumber.utils.AbstractC10715s
            /* renamed from: a */
            public void mo36075a(int i) {
            }

            @Override // com.one.cucumber.utils.AbstractC10715s
            /* renamed from: a */
            public void mo36069a(String str3) {
                C10650ay.m36467a(UserCommunityFragment.this.getString(C8607R.string.txt_pic_downloaded));
                GoodColumnEvent goodColumnEvent = new GoodColumnEvent();
                goodColumnEvent.type = 2;
                EventBus.getDefault().post(goodColumnEvent);
            }

            @Override // com.one.cucumber.utils.AbstractC10715s
            /* renamed from: b */
            public void mo36068b() {
                C10650ay.m36467a(C9025c.C9102z.C9105c.f30094k);
            }
        });
    }
}
