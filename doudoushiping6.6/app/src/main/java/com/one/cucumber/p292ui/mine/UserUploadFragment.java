package com.one.cucumber.p292ui.mine;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.content.ContextCompat;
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
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.CommunityGraphicAdapter;
import com.one.cucumber.adapter.CommunityLabelsAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.OtherUserInfoBean;
import com.one.cucumber.entity.SearchResult;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.GirlMovChangeEvent;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.C8949d;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.UserUploadFragment;
import com.one.cucumber.p292ui.topic.TopicDetailsActivity;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.CommunityDetailActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.p292ui.video.WonderfulAreaDetailActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10712p;
import com.one.cucumber.utils.C10716t;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.GridItemDecoration;
import com.one.cucumber.widget.UserBadgeView;
import com.one.cucumber.widget.component.VideoTagView;
import com.tomatolive.library.http.RequestParams;
import de.greenrobot.event.EventBus;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.one.cucumber.ui.mine.UserUploadFragment */
/* loaded from: classes4.dex */
public class UserUploadFragment extends BaseRecyclerViewFragment implements View.OnClickListener, BaseQuickAdapter.OnItemClickListener {

    /* renamed from: b */
    private static String f33500b = "KEY_TYPE";

    /* renamed from: c */
    private static String f33501c = "KEY_INVITE_CODE";

    /* renamed from: d */
    private static String f33502d = "KEY_USER_ID";

    /* renamed from: e */
    private static String f33503e = "KEY_LAZY";

    /* renamed from: f */
    private static String f33504f = "KEY_USER_TYPE";

    /* renamed from: g */
    private static final String f33505g = "queryType";

    /* renamed from: h */
    private static final String f33506h = "id";

    /* renamed from: i */
    private static final int f33507i = 2;

    /* renamed from: a */
    OtherUserInfoBean f33508a;

    /* renamed from: j */
    private LinearLayout f33509j;

    /* renamed from: k */
    private TextView f33510k;

    /* renamed from: l */
    private TextView f33511l;

    /* renamed from: m */
    private TextView f33512m;

    /* renamed from: n */
    private TextView f33513n;

    /* renamed from: o */
    private GridItemDecoration f33514o;

    /* renamed from: p */
    private int f33515p;

    /* renamed from: q */
    private BaseModel2<MyVideoBean> f33516q;

    /* renamed from: r */
    private boolean f33517r;

    /* renamed from: t */
    private BaseQuickAdapter<MyVideoBean, BaseViewHolder> f33519t;

    /* renamed from: x */
    private Gloading.Holder f33523x;

    /* renamed from: s */
    private boolean f33518s = true;

    /* renamed from: u */
    private int f33520u = 3;

    /* renamed from: v */
    private String f33521v = "";

    /* renamed from: w */
    private String f33522w = "";

    /* renamed from: com.one.cucumber.ui.mine.UserUploadFragment$a */
    /* loaded from: classes4.dex */
    public static class C9970a {

        /* renamed from: a */
        public static final int f33540a = 1;

        /* renamed from: b */
        public static final int f33541b = 2;

        /* renamed from: c */
        public static final int f33542c = 3;

        /* renamed from: d */
        private static final int f33543d = 2;
    }

    /* renamed from: com.one.cucumber.ui.mine.UserUploadFragment$b */
    /* loaded from: classes4.dex */
    public static class C9971b {

        /* renamed from: a */
        public static final int f33544a = 1;

        /* renamed from: b */
        public static final int f33545b = 2;

        /* renamed from: c */
        public static final int f33546c = 3;

        /* renamed from: d */
        public static final int f33547d = 4;

        /* renamed from: e */
        public static final int f33548e = 5;

        /* renamed from: f */
        public static final int f33549f = 6;

        /* renamed from: g */
        public static final int f33550g = 7;

        /* renamed from: h */
        public static final int f33551h = 8;

        /* renamed from: i */
        public static final int f33552i = 10;
    }

    /* renamed from: d */
    static /* synthetic */ int m38592d(UserUploadFragment userUploadFragment) {
        int i = userUploadFragment.pageNo;
        userUploadFragment.pageNo = i + 1;
        return i;
    }

    /* renamed from: k */
    static /* synthetic */ int m38585k(UserUploadFragment userUploadFragment) {
        int i = userUploadFragment.pageNo;
        userUploadFragment.pageNo = i + 1;
        return i;
    }

    /* renamed from: q */
    static /* synthetic */ int m38579q(UserUploadFragment userUploadFragment) {
        int i = userUploadFragment.pageNo;
        userUploadFragment.pageNo = i + 1;
        return i;
    }

    /* renamed from: a */
    public static UserUploadFragment m38607a(int i, String str, boolean z) {
        UserUploadFragment userUploadFragment = new UserUploadFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(f33500b, i);
        bundle.putString(f33501c, str);
        bundle.putBoolean(f33503e, z);
        userUploadFragment.setArguments(bundle);
        return userUploadFragment;
    }

    /* renamed from: a */
    public static UserUploadFragment m38606a(int i, String str, boolean z, int i2) {
        UserUploadFragment userUploadFragment = new UserUploadFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(f33500b, i);
        bundle.putString(f33502d, str);
        bundle.putBoolean(f33503e, z);
        bundle.putInt(f33504f, i2);
        userUploadFragment.setArguments(bundle);
        return userUploadFragment;
    }

    /* renamed from: b */
    public static UserUploadFragment m38597b(int i, String str, boolean z, int i2) {
        UserUploadFragment userUploadFragment = new UserUploadFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(f33500b, i);
        bundle.putString(f33501c, str);
        bundle.putBoolean(f33503e, z);
        bundle.putInt(f33504f, i2);
        userUploadFragment.setArguments(bundle);
        return userUploadFragment;
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        Gloading.Holder holder = this.f33523x;
        if (holder == null || holder.getWrapper() == null) {
            this.f33523x = Gloading.inject(onCreateView.findViewById(C8607R.C8610id.refreshLayout));
            m38609a();
            if (this.f33515p == 3 && this.f33520u == 7) {
                this.f33520u = 1;
            }
            initView();
            if (!this.f33517r) {
                refresh();
            } else if (this.f33518s && this.isVisibleToUser) {
                refresh();
            }
        } else {
            ViewGroup viewGroup2 = (ViewGroup) this.f33523x.getWrapper().getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.f33523x.getWrapper());
                this.f33523x = Gloading.inject(onCreateView.findViewById(C8607R.C8610id.refreshLayout));
                m38609a();
                initView();
                if (this.f33516q != null) {
                    this.f33523x.showLoadSuccess();
                    if (18 > this.f33516q.dataList.size()) {
                        this.refreshLayout.mo33355f();
                    }
                    if (this.f33516q.pageNo != 1 || this.f33516q.dataList.size() > 0) {
                        this.f33523x.showLoadSuccess();
                    } else {
                        this.f33523x.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.video_empty);
                    }
                    if (this.f33516q.dataList.size() > 0) {
                        this.pageNo++;
                    }
                    this.refreshLayout.mo33363d();
                    this.refreshLayout.mo33366c();
                    this.f33519t.addData(this.f33516q.dataList);
                } else {
                    this.f33523x.showEmpty();
                }
            }
        }
        return onCreateView;
    }

    /* renamed from: a */
    public void m38599a(String str) {
        this.f33521v = str;
        refresh();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        if (this.f33517r) {
            refresh();
        }
    }

    /* renamed from: a */
    public void m38609a() {
        UserInfoBean l;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f33520u = arguments.getInt(f33500b, 3);
            this.f33517r = arguments.getBoolean(f33503e);
            this.f33515p = arguments.getInt(f33504f);
            this.f33521v = arguments.getString(f33501c);
            this.f33522w = arguments.getString(f33502d);
            if (TextUtils.isEmpty(this.f33521v) && TextUtils.isEmpty(this.f33522w) && (l = C10633an.m36595a().m36558l()) != null) {
                this.f33521v = l.getMyInviteCode();
            }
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
            this.f33519t.getData().clear();
            this.f33523x.showLoading();
            m38593d();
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
        m38593d();
    }

    /* renamed from: com.one.cucumber.ui.mine.UserUploadFragment$MultipleItemQuickAdapter */
    /* loaded from: classes4.dex */
    public class MultipleItemQuickAdapter extends BaseMultiItemQuickAdapter<MyVideoBean, BaseViewHolder> {
        public MultipleItemQuickAdapter(List<MyVideoBean> list) {
            super(list);
            addItemType(1, C8607R.C8611layout.item_upload_video);
            addItemType(3, C8607R.C8611layout.item_upload_video);
            addItemType(2, C8607R.C8611layout.item_upload_video);
            addItemType(4, C8607R.C8611layout.item_upload_video);
            addItemType(5, C8607R.C8611layout.item_upload_video);
            addItemType(6, C8607R.C8611layout.item_upload_video);
            addItemType(7, C8607R.C8611layout.item_upload_video);
            addItemType(10, C8607R.C8611layout.item_community_graphic);
            addItemType(8, C8607R.C8611layout.item_community_graphic);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        public View getItemView(int i, ViewGroup viewGroup) {
            if (UserUploadFragment.this.f33520u == 10) {
                return super.getItemView(C8607R.C8611layout.item_community_graphic, viewGroup);
            }
            return super.getItemView(C8607R.C8611layout.item_upload_video, viewGroup);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(final BaseViewHolder baseViewHolder, final MyVideoBean myVideoBean) {
            boolean z = false;
            if (UserUploadFragment.this.f33520u == 10) {
                if (UserUploadFragment.this.f33508a != null) {
                    baseViewHolder.setText(C8607R.C8610id.tv_upload_name, Html.fromHtml(UserUploadFragment.this.f33508a.getName()));
                    baseViewHolder.setText(C8607R.C8610id.tv_video_title, Html.fromHtml(myVideoBean.getMovName()));
                    baseViewHolder.setGone(C8607R.C8610id.tv_video_title, UserUploadFragment.this.f33520u != 10);
                    baseViewHolder.setText(C8607R.C8610id.tv_short_essay_title, Html.fromHtml(myVideoBean.getMovName()));
                    baseViewHolder.setGone(C8607R.C8610id.tv_short_essay_title, UserUploadFragment.this.f33520u == 10);
                    baseViewHolder.setText(C8607R.C8610id.tv_short_essay_content, !TextUtils.isEmpty(myVideoBean.getContent()) ? Html.fromHtml(myVideoBean.getContent()) : "");
                    baseViewHolder.setGone(C8607R.C8610id.tv_short_essay_content, UserUploadFragment.this.f33520u == 10);
                    int i = C8607R.C8610id.tv_topics_name;
                    baseViewHolder.setText(i, "#" + myVideoBean.getTopicName());
                    baseViewHolder.setGone(C8607R.C8610id.tv_topics_name, TextUtils.isEmpty(myVideoBean.getTopicName()) ^ true);
                    baseViewHolder.getView(C8607R.C8610id.tv_topics_name).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.UserUploadFragment.MultipleItemQuickAdapter.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            TopicDetailsActivity.m37940a(UserUploadFragment.this.getContext(), myVideoBean.getTopicId());
                        }
                    });
                    RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(C8607R.C8610id.labels_recycler);
                    if (myVideoBean.getTagName() == null || myVideoBean.getTagName().size() <= 0) {
                        recyclerView.setVisibility(8);
                    } else {
                        CommunityLabelsAdapter communityLabelsAdapter = new CommunityLabelsAdapter(UserUploadFragment.this.getActivity());
                        recyclerView.setAdapter(communityLabelsAdapter);
                        recyclerView.setLayoutManager(new LinearLayoutManager(UserUploadFragment.this.getActivity(), 0, false));
                        communityLabelsAdapter.m41900a(myVideoBean.getTagName());
                        communityLabelsAdapter.notifyDataSetChanged();
                        recyclerView.setVisibility(0);
                    }
                    baseViewHolder.setText(C8607R.C8610id.tv_comment_num, C10724x.m35986e(myVideoBean.getCommentCnt()));
                    baseViewHolder.setText(C8607R.C8610id.tv_favorite_num, C10724x.m35986e(myVideoBean.getFavorCnt()));
                    final ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.img_favorite);
                    if (baseViewHolder.getView(C8607R.C8610id.tv_focus_button) != null) {
                        baseViewHolder.setVisible(C8607R.C8610id.tv_focus_button, false);
                    }
                    ((UserBadgeView) baseViewHolder.getView(C8607R.C8610id.view_badge)).setVisibility(8);
                    if (myVideoBean.getResourceType() == 7 || myVideoBean.getResourceType() == 1 || myVideoBean.getResourceType() == 3 || myVideoBean.getResourceType() == 2) {
                        baseViewHolder.setVisible(C8607R.C8610id.img_download, true);
                        baseViewHolder.setVisible(C8607R.C8610id.tv_download_num, true);
                        int i2 = C8607R.C8610id.tv_download_num;
                        baseViewHolder.setText(i2, myVideoBean.getDownCnt() + "");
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
                    baseViewHolder.getView(C8607R.C8610id.tv_related_original_video).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.UserUploadFragment.MultipleItemQuickAdapter.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            VideoPlayActivity.m37182a(UserUploadFragment.this.getContext(), myVideoBean.getOriginalMovid());
                            EventBus.getDefault().post(new GirlMovChangeEvent(myVideoBean.getId(), myVideoBean.getAddress()));
                        }
                    });
                    baseViewHolder.getView(C8607R.C8610id.img_favorite).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.-$$Lambda$UserUploadFragment$MultipleItemQuickAdapter$eoMPQhBVRKYoKZC5ugr0nF-D0xc
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            UserUploadFragment.MultipleItemQuickAdapter.this.m38573a(myVideoBean, imageView, baseViewHolder, view);
                        }
                    });
                    C8930b.m41342a((CircleImageView) baseViewHolder.getView(C8607R.C8610id.img_upload_avatar), UserUploadFragment.this.f33508a.getIcon());
                    int i3 = C8607R.C8610id.tv_video_upload_time;
                    baseViewHolder.setText(i3, "发表于:" + C10724x.m35985e(myVideoBean.getGmtCreate()));
                    final RecyclerView recyclerView2 = (RecyclerView) baseViewHolder.getView(C8607R.C8610id.rv_graphic_list);
                    recyclerView2.setVisibility(0);
                    final CommunityGraphicAdapter communityGraphicAdapter = new CommunityGraphicAdapter(UserUploadFragment.this.getContext());
                    if (myVideoBean.getResourceType() == 7) {
                        communityGraphicAdapter.m41984a(true);
                        communityGraphicAdapter.m41986a(myVideoBean);
                    }
                    final boolean[] zArr = {false};
                    if (myVideoBean.getJCoverItem().size() == 1) {
                        recyclerView2.setLayoutManager(new GridLayoutManager(UserUploadFragment.this.getActivity(), 1) { // from class: com.one.cucumber.ui.mine.UserUploadFragment.MultipleItemQuickAdapter.3
                            @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
                            public void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i4, int i5) {
                                super.onMeasure(recycler, state, i4, i5);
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
                        recyclerView2.setLayoutManager(new GridLayoutManager(UserUploadFragment.this.getActivity(), 3) { // from class: com.one.cucumber.ui.mine.UserUploadFragment.MultipleItemQuickAdapter.4
                            @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
                            public void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i4, int i5) {
                                super.onMeasure(recycler, state, i4, i5);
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
            } else if (UserUploadFragment.this.f33520u == 3) {
                baseViewHolder.setGone(C8607R.C8610id.rl_short, true);
                baseViewHolder.setGone(C8607R.C8610id.ll_video, false);
                baseViewHolder.setText(C8607R.C8610id.tv_like_count, C10724x.m35986e(myVideoBean.getFavorCnt()));
                C8930b.m41333c((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), myVideoBean.getCover());
                VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view_1);
                if (videoTagView != null) {
                    videoTagView.m34962a(myVideoBean);
                }
            } else {
                if (UserUploadFragment.this.f33520u == 2) {
                    baseViewHolder.setVisible(C8607R.C8610id.tv_time, false);
                }
                VideoTagView videoTagView2 = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
                if (videoTagView2 != null) {
                    videoTagView2.m34962a(myVideoBean);
                }
                baseViewHolder.setGone(C8607R.C8610id.rl_short, false);
                baseViewHolder.setGone(C8607R.C8610id.ll_video, true);
                baseViewHolder.setText(C8607R.C8610id.tv_time, C10724x.m35985e(myVideoBean.getMins()));
                baseViewHolder.setText(C8607R.C8610id.tv_title, myVideoBean.getMovName());
                baseViewHolder.setText(C8607R.C8610id.tv_play_times, myVideoBean.getPlayCntStr());
                int i4 = C8607R.C8610id.tv_code;
                baseViewHolder.setText(i4, myVideoBean.getMovSnOri() + "");
                baseViewHolder.setVisible(C8607R.C8610id.tv_gif, myVideoBean.getResourceType() == 2 || myVideoBean.getResourceType() == 4);
                baseViewHolder.setVisible(C8607R.C8610id.tv_time, (myVideoBean.getResourceType() == 2 || myVideoBean.getResourceType() == 4) ? false : true);
                if (myVideoBean.getResourceType() == 4 || myVideoBean.getResourceType() == 5) {
                    TextView textView = (TextView) baseViewHolder.getView(C8607R.C8610id.tv_is_success);
                    textView.setVisibility(0);
                    if (myVideoBean.getFindMovSucess() == 1) {
                        textView.setText(UserUploadFragment.this.getResources().getString(C8607R.string.title_number_success));
                        textView.setBackgroundResource(C8607R.C8609drawable.shape_qiufan_btn_success);
                    } else {
                        textView.setText(UserUploadFragment.this.getResources().getString(C8607R.string.title_number_ing));
                        textView.setBackgroundResource(C8607R.C8609drawable.shape_qiufan_btn_checking);
                    }
                }
                if (myVideoBean.getResourceType() == 4 || myVideoBean.getResourceType() == 2) {
                    baseViewHolder.setVisible(C8607R.C8610id.tv_play_times, false);
                } else {
                    baseViewHolder.setVisible(C8607R.C8610id.tv_play_times, true);
                }
                int i5 = C8607R.C8610id.iv_vip;
                if (myVideoBean.getVipFlag() == 1) {
                    z = true;
                }
                baseViewHolder.setVisible(i5, z);
                ImageView imageView2 = (ImageView) baseViewHolder.getView(C8607R.C8610id.iv_cover);
                if (myVideoBean.getResourceType() == 2) {
                    C8930b.m41333c(imageView2, UserUploadFragment.this.m38604a(myVideoBean));
                } else {
                    C8930b.m41333c(imageView2, myVideoBean.getCover());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m38573a(MyVideoBean myVideoBean, ImageView imageView, BaseViewHolder baseViewHolder, View view) {
            if (C10537c.m36867b(UserUploadFragment.this.getContext()) && !myVideoBean.isHasFavo()) {
                imageView.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
                int i = C8607R.C8610id.tv_favorite_num;
                baseViewHolder.setText(i, (myVideoBean.getFavorCnt() + 1) + "");
                myVideoBean.setHasFavo(true);
            }
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        int i = this.f33515p;
        if (i == 1 || i == 2) {
            this.f33509j.setVisibility(8);
        } else if (i != 3) {
            this.f33509j.setVisibility(0);
        } else if (this.f33520u != 8) {
            this.f33509j.setVisibility(0);
        } else {
            this.f33509j.setVisibility(8);
        }
        this.f33519t = new MultipleItemQuickAdapter(new ArrayList());
        this.recyclerView.setAdapter(this.f33519t);
        this.f33519t.setOnItemClickListener(this);
        this.recyclerView.removeItemDecoration(this.f33514o);
        if (this.f33520u == 3) {
            this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
            return;
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 1);
        this.f33514o = new GridItemDecoration.C10933a(getActivity()).m35328d(C8607R.dimen.dimen_10).m35329c(C8607R.dimen.dimen_1).m35333a(C8607R.color.transparent).m35332a(true).m35335a();
        this.recyclerView.addItemDecoration(this.f33514o);
        this.recyclerView.setLayoutManager(gridLayoutManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m38604a(MyVideoBean myVideoBean) {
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
        this.f33509j = (LinearLayout) findViewById(C8607R.C8610id.ll_buttons);
        this.f33510k = (TextView) findViewById(C8607R.C8610id.tv_long_video);
        this.f33511l = (TextView) findViewById(C8607R.C8610id.tv_short_video);
        this.f33513n = (TextView) findViewById(C8607R.C8610id.tv_short_article);
        this.f33512m = (TextView) findViewById(C8607R.C8610id.tv_gif);
        this.f33510k.setOnClickListener(this);
        this.f33511l.setOnClickListener(this);
        this.f33512m.setOnClickListener(this);
        this.f33513n.setOnClickListener(this);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.tv_long_video || view.getId() == C8607R.C8610id.tv_short_video || view.getId() == C8607R.C8610id.tv_gif || view.getId() == C8607R.C8610id.tv_short_article) {
            m38605a(view.getId());
            if (view.getId() == C8607R.C8610id.tv_long_video) {
                this.f33520u = 1;
            }
            if (view.getId() == C8607R.C8610id.tv_short_video) {
                this.f33520u = 3;
            }
            if (view.getId() == C8607R.C8610id.tv_gif) {
                this.f33520u = 2;
            }
            if (view.getId() == C8607R.C8610id.tv_short_article) {
                this.f33520u = 10;
            }
            this.pageNo = 1;
            initView();
            m38593d();
        }
    }

    /* renamed from: a */
    private void m38605a(long j) {
        for (int i = 0; i < this.f33509j.getChildCount(); i++) {
            View childAt = this.f33509j.getChildAt(i);
            if (childAt instanceof TextView) {
                if (childAt.getId() == j) {
                    ((TextView) childAt).setTextColor(ContextCompat.getColor(this.mContext, C8607R.color.dd_title));
                    childAt.setBackgroundResource(C8607R.C8609drawable.shape_4_label_bg);
                } else {
                    ((TextView) childAt).setTextColor(ContextCompat.getColor(this.mContext, C8607R.color.dd_desc));
                    childAt.setBackgroundColor(getResources().getColor(C8607R.color.transparent));
                }
            }
        }
    }

    /* renamed from: b */
    public void m38598b() {
        this.f33509j.setVisibility(8);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List data = baseQuickAdapter.getData();
        if (data.size() > i) {
            MyVideoBean myVideoBean = (MyVideoBean) data.get(i);
            if (LinkUploadActivity.f33201d != null) {
                LinkUploadActivity.f33201d.callback(myVideoBean);
                if (getActivity() != null) {
                    getActivity().finish();
                    return;
                }
                return;
            }
            int i2 = this.f33520u;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 7) {
                                if (i2 != 8) {
                                    if (i2 != 10 || data.size() <= i) {
                                        return;
                                    }
                                    if (myVideoBean.getResourceType() == 7) {
                                        CommunityDetailActivity.m37706a(getContext(), myVideoBean.getId() == 0 ? myVideoBean.getMovId() : myVideoBean.getId(), 1, myVideoBean.getJCoverItem());
                                        return;
                                    } else {
                                        CommunityDetailActivity.m37706a(getContext(), myVideoBean.getId() == 0 ? myVideoBean.getMovId() : myVideoBean.getId(), myVideoBean.getResourceType(), myVideoBean.getJCoverItem());
                                        return;
                                    }
                                }
                            }
                        }
                        CommunityDetailActivity.m37706a(getContext(), myVideoBean.getId() == 0 ? myVideoBean.getMovId() : myVideoBean.getId(), myVideoBean.getResourceType(), myVideoBean.getJCoverItem());
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(data);
                    MyVideoBean myVideoBean2 = new MyVideoBean();
                    OtherUserInfoBean otherUserInfoBean = this.f33508a;
                    if (otherUserInfoBean != null) {
                        myVideoBean2.setUploadIcon(otherUserInfoBean.getIcon());
                        myVideoBean2.setUploadInviteCode(this.f33521v);
                        myVideoBean2.setUploadName(this.f33508a.getName());
                        myVideoBean2.setState(this.f33508a.getAttentionState());
                        myVideoBean2.setAddress(myVideoBean.getAddress());
                        myVideoBean2.setMovName(myVideoBean.getMovName());
                        myVideoBean2.setCover(myVideoBean.getCover());
                        myVideoBean2.setFavorCnt(myVideoBean.getFavorCnt());
                        myVideoBean2.setCommentCnt(myVideoBean.getCommentCnt());
                        myVideoBean2.setHasFavor(myVideoBean.isHasFavor());
                        myVideoBean2.setMovDesc(myVideoBean.getMovDesc());
                        myVideoBean2.setMovId(myVideoBean.getMovId());
                        myVideoBean2.setIsHot(myVideoBean.getIsHot());
                        myVideoBean2.setIsLimit(myVideoBean.getIsLimit());
                        myVideoBean2.setIsOriginal(myVideoBean.getIsOriginal());
                        myVideoBean2.setMovPackageId(myVideoBean.getMovPackageId());
                        myVideoBean2.setTag(myVideoBean.getTag());
                    }
                    ShortVideoSecondLevelActivity.m37396a(getActivity(), this.f33521v, arrayList, i, true, this.pageNo, myVideoBean2);
                    return;
                } else if (this.f33508a != null) {
                    CommunityDetailActivity.m37706a(getContext(), myVideoBean.getId() == 0 ? myVideoBean.getMovId() : myVideoBean.getId(), 2, myVideoBean.getJCoverItem());
                    return;
                } else {
                    return;
                }
            }
            C8932e.m41311a("关注", C9025c.C9052b.C9057e.f29882a, C9025c.C9052b.C9057e.f29891j, myVideoBean.getId() + C10724x.m35987d(myVideoBean.getMovName()), "");
            Intent intent = new Intent(getContext(), VideoPlayActivity.class);
            intent.setFlags(131072);
            Bundle bundle = new Bundle();
            bundle.putInt("movid", myVideoBean.getId());
            bundle.putString(WonderfulAreaDetailActivity.f35707c, myVideoBean.getCover());
            bundle.putString("movieName", myVideoBean.getMovName());
            bundle.putParcelable("movUrl", myVideoBean.getAddress());
            intent.setClass(getContext(), VideoPlayActivity.class);
            intent.putExtras(bundle);
            startActivity(intent);
            EventBus.getDefault().post(new GirlMovChangeEvent(myVideoBean.getId(), myVideoBean.getAddress()));
        }
    }

    /* renamed from: d */
    private void m38593d() {
        if (C10633an.m36595a().m36558l() == null) {
            this.f33523x.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.video_empty);
        } else if (this.f33515p == 2 && this.f33520u == 7) {
            if (this.f33508a != null) {
                m38608a(this.pageNo);
            }
        } else if (this.f33520u == 8) {
            m38595c();
        } else {
            C8949d dVar = null;
            if (!TextUtils.isEmpty(this.f33521v)) {
                dVar = C8940b.m41306a(C8915i.f29317da, MyVideoBean.class).m41250a("inviteCode", this.f33521v);
            } else if (!TextUtils.isEmpty(this.f33522w)) {
                dVar = C8940b.m41306a(C8915i.f29318db, MyVideoBean.class).m41250a(TopicDb.COLUMN_NAME_USERID, this.f33522w);
            }
            if (dVar == null) {
                this.f33523x.showNetError();
            } else {
                dVar.m41250a("type", Integer.valueOf(this.f33520u)).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.pageNo)).m41250a(RequestParams.PAGE_SIZE, (Object) 18).m41253a(new RequestCallback<MyVideoBean>() { // from class: com.one.cucumber.ui.mine.UserUploadFragment.1
                    @Override // com.one.cucumber.net.net2.RequestCallback
                    public void onSuccess(BaseModel2<MyVideoBean> baseModel2, boolean z) {
                        UserUploadFragment.this.f33516q = baseModel2;
                        if (18 > baseModel2.dataList.size()) {
                            UserUploadFragment.this.refreshLayout.mo33355f();
                        }
                        if (baseModel2.pageNo != 1 || baseModel2.dataList.size() > 0) {
                            UserUploadFragment.this.f33523x.showLoadSuccess();
                        } else {
                            UserUploadFragment.this.f33523x.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.video_empty);
                        }
                        if (baseModel2.dataList.size() > 0) {
                            UserUploadFragment.m38592d(UserUploadFragment.this);
                        }
                        UserUploadFragment.this.refreshLayout.mo33363d();
                        UserUploadFragment.this.refreshLayout.mo33366c();
                        int unused = UserUploadFragment.this.f33520u;
                        UserUploadFragment.this.f33519t.addData((Collection) baseModel2.dataList);
                    }

                    @Override // com.one.cucumber.net.net2.RequestCallback
                    public void onFail(BaseModel2<MyVideoBean> baseModel2, Throwable th) {
                        super.onFail(baseModel2, th);
                        if (UserUploadFragment.this.f33519t.getData().size() > 0) {
                            UserUploadFragment.this.refreshLayout.mo33363d();
                            UserUploadFragment.this.refreshLayout.mo33366c();
                            return;
                        }
                        UserUploadFragment.this.f33523x.showNetError();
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
    public void m38595c() {
        C8940b.m41306a(C8915i.f29337du, MyVideoBean.class).m41250a("inviteCode", this.f33521v).m41250a("type", Integer.valueOf(this.f33520u)).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.pageNo)).m41250a(RequestParams.PAGE_SIZE, (Object) 18).m41254a(1).m41253a(new RequestCallback<MyVideoBean>() { // from class: com.one.cucumber.ui.mine.UserUploadFragment.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<MyVideoBean> baseModel2, boolean z) {
                UserUploadFragment.this.f33516q = baseModel2;
                if (18 > baseModel2.dataList.size()) {
                    UserUploadFragment.this.refreshLayout.mo33355f();
                }
                if (baseModel2.pageNo != 1 || baseModel2.dataList.size() > 0) {
                    UserUploadFragment.this.f33523x.showLoadSuccess();
                } else {
                    UserUploadFragment.this.f33523x.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.video_empty);
                }
                if (baseModel2.dataList.size() > 0) {
                    UserUploadFragment.m38585k(UserUploadFragment.this);
                }
                UserUploadFragment.this.refreshLayout.mo33363d();
                UserUploadFragment.this.refreshLayout.mo33366c();
                if (UserUploadFragment.this.f33520u != 10) {
                    UserUploadFragment.this.f33519t.addData((Collection) baseModel2.dataList);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<MyVideoBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                if (UserUploadFragment.this.f33519t.getData().size() > 0) {
                    UserUploadFragment.this.refreshLayout.mo33363d();
                    UserUploadFragment.this.refreshLayout.mo33366c();
                    return;
                }
                UserUploadFragment.this.f33523x.showNetError();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* renamed from: a */
    private void m38608a(int i) {
        C8940b.m41306a(C8915i.f29133aB, SearchResult.class).m41250a("id", Long.valueOf(this.f33508a.getActorId())).m41250a(f33505g, Integer.valueOf(this.f33520u)).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.pageNo)).m41250a(RequestParams.PAGE_SIZE, (Object) 18).m41254a(1).m41253a(new RequestCallback<SearchResult>() { // from class: com.one.cucumber.ui.mine.UserUploadFragment.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<SearchResult> baseModel2, boolean z) {
                if (18 > baseModel2.dataList.size()) {
                    UserUploadFragment.this.refreshLayout.mo33355f();
                }
                if (baseModel2.pageNo != 1 || baseModel2.dataList.size() > 0) {
                    UserUploadFragment.this.f33523x.showLoadSuccess();
                } else {
                    UserUploadFragment.this.f33523x.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.video_empty);
                }
                if (baseModel2.dataList.size() > 0) {
                    UserUploadFragment.m38579q(UserUploadFragment.this);
                }
                UserUploadFragment.this.refreshLayout.mo33363d();
                UserUploadFragment.this.refreshLayout.mo33366c();
                UserUploadFragment.this.f33519t.addData((Collection) SearchResult.toMyVideoBeanList(baseModel2.dataList));
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<SearchResult> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                if (UserUploadFragment.this.f33519t.getData().size() > 0) {
                    UserUploadFragment.this.refreshLayout.mo33363d();
                    UserUploadFragment.this.refreshLayout.mo33366c();
                    return;
                }
                UserUploadFragment.this.f33523x.showNetError();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* renamed from: a */
    public void m38603a(OtherUserInfoBean otherUserInfoBean) {
        this.f33508a = otherUserInfoBean;
        if (this.f33515p == 2 && this.f33520u == 7) {
            m38608a(this.pageNo);
        }
    }
}
