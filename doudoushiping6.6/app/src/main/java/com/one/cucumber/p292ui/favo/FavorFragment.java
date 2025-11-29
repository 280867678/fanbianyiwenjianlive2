package com.one.cucumber.p292ui.favo;

import android.app.Activity;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.CommunityLabelsAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.GirlMovChangeEvent;
import com.one.cucumber.entity.event.RefreshAttentionEvent;
import com.one.cucumber.entity.event.RefreshAttentionRedPointEvent;
import com.one.cucumber.entity.event.RefreshUploadVideosEvent;
import com.one.cucumber.entity.notification.FansBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.topic.TopicDetailsActivity;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.CommunityDetailActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.p292ui.video.WonderfulAreaDetailActivity;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10700h;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.C11042g;
import com.one.cucumber.widget.UserBadgeView;
import com.one.cucumber.widget.component.AttentionStateButton;
import com.one.cucumber.widget.component.VideoTagView;
import com.previewlibrary.GPreviewActivity;
import com.previewlibrary.enitity.ImageViewInfo;
import com.tomatolive.library.http.RequestParams;
import de.greenrobot.event.EventBus;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.one.cucumber.ui.favo.FavorFragment */
/* loaded from: classes4.dex */
public class FavorFragment extends BaseRvFragment<CommunityBean> {

    /* renamed from: g */
    public static final int f31752g = 1;

    /* renamed from: h */
    public static final int f31753h = 2;

    /* renamed from: i */
    public static final int f31754i = 3;

    /* renamed from: j */
    public static final int f31755j = 4;

    /* renamed from: k */
    public static final int f31756k = 5;

    /* renamed from: l */
    public static final int f31757l = 6;

    /* renamed from: m */
    private static final String f31758m = "type";

    /* renamed from: o */
    private static final int f31759o = 2;

    /* renamed from: p */
    private static final int f31760p = 3;

    /* renamed from: n */
    private int f31761n;

    /* renamed from: q */
    private FavorActivity f31762q;

    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: b */
    protected int mo39163b() {
        return 0;
    }

    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: d */
    protected int mo39160d() {
        return 0;
    }

    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: e */
    protected int mo39159e() {
        return 0;
    }

    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: g */
    protected void mo39157g() {
    }

    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: h */
    protected boolean mo39156h() {
        return true;
    }

    /* renamed from: a */
    public static FavorFragment m39917a(int i) {
        FavorFragment favorFragment = new FavorFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        favorFragment.setArguments(bundle);
        return favorFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f31761n = getArguments().getInt("type");
        }
        this.f31762q = (FavorActivity) getActivity();
    }

    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: a */
    protected int mo39171a() {
        return this.f31761n == 3 ? 3 : 1;
    }

    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: c */
    protected int mo39161c() {
        int i = C8607R.C8611layout.card_info_history;
        int i2 = this.f31761n;
        if (i2 == 3) {
            return C8607R.C8611layout.item_small_video;
        }
        if (i2 != 5) {
            return i2 != 6 ? i : C8607R.C8611layout.item_short_article_favor;
        }
        return C8607R.C8611layout.item_community_graphic_favor;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo39167a(BaseViewHolder baseViewHolder, CommunityBean communityBean) {
        baseViewHolder.setGone(C8607R.C8610id.iv_check, this.f31762q.f31736b);
        if (communityBean.isMySelector()) {
            baseViewHolder.setImageResource(C8607R.C8610id.iv_check, C8607R.C8609drawable.common_icon_selected_circle_yellow);
        } else {
            baseViewHolder.setImageResource(C8607R.C8610id.iv_check, C8607R.C8609drawable.common_icon_normal_circle);
        }
        switch (this.f31761n) {
            case 1:
            case 2:
            case 4:
                m39902e(baseViewHolder, communityBean);
                return;
            case 3:
                m39903d(baseViewHolder, communityBean);
                return;
            case 5:
                m39904c(baseViewHolder, communityBean);
                return;
            case 6:
                m39906b(baseViewHolder, communityBean);
                return;
            default:
                return;
        }
    }

    /* renamed from: b */
    private void m39906b(final BaseViewHolder baseViewHolder, final CommunityBean communityBean) {
        baseViewHolder.setText(C8607R.C8610id.tv_video_title, Html.fromHtml(communityBean.getMovName()));
        baseViewHolder.setGone(C8607R.C8610id.tv_video_title, false);
        baseViewHolder.setText(C8607R.C8610id.tv_short_essay_title, Html.fromHtml(communityBean.getMovName()));
        baseViewHolder.setVisible(C8607R.C8610id.tv_short_essay_title, true);
        baseViewHolder.setText(C8607R.C8610id.tv_short_essay_content, Html.fromHtml(communityBean.getContent()));
        baseViewHolder.setVisible(C8607R.C8610id.tv_short_essay_content, true);
        int i = C8607R.C8610id.tv_topics_name;
        baseViewHolder.setText(i, "#" + communityBean.getTopicName());
        baseViewHolder.setGone(C8607R.C8610id.tv_topics_name, TextUtils.isEmpty(communityBean.getTopicName()) ^ true);
        baseViewHolder.getView(C8607R.C8610id.tv_topics_name).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.favo.FavorFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TopicDetailsActivity.m37940a(FavorFragment.this.getContext(), communityBean.getTopicId());
            }
        });
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(C8607R.C8610id.labels_recycler);
        if (communityBean.getTagName() == null || communityBean.getTagName().size() <= 0) {
            recyclerView.setVisibility(8);
        } else {
            CommunityLabelsAdapter communityLabelsAdapter = new CommunityLabelsAdapter(getActivity());
            recyclerView.setAdapter(communityLabelsAdapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
            communityLabelsAdapter.m41900a(communityBean.getTagName());
            communityLabelsAdapter.notifyDataSetChanged();
            recyclerView.setVisibility(0);
        }
        baseViewHolder.setText(C8607R.C8610id.tv_comment_num, C10724x.m35986e(communityBean.getCommentCnt()));
        baseViewHolder.setText(C8607R.C8610id.tv_favorite_num, C10724x.m35986e(communityBean.getFavoCnt()));
        final ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.img_favorite);
        baseViewHolder.setVisible(C8607R.C8610id.tv_focus_button, false);
        ((UserBadgeView) baseViewHolder.getView(C8607R.C8610id.view_badge)).m35144a(communityBean);
        baseViewHolder.setText(C8607R.C8610id.tv_upload_name, communityBean.getAliasName());
        CircleImageView circleImageView = (CircleImageView) baseViewHolder.getView(C8607R.C8610id.img_upload_avatar);
        circleImageView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.favo.FavorFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UserSpaceActivity.m38662a(FavorFragment.this.getContext(), communityBean.getMyInviteCode());
            }
        });
        C8930b.m41342a(circleImageView, communityBean.getIcon());
        int i2 = C8607R.C8610id.tv_video_upload_time;
        baseViewHolder.setText(i2, "发表于:" + communityBean.getPublishTime());
        baseViewHolder.getView(C8607R.C8610id.img_favorite).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.favo.-$$Lambda$FavorFragment$s5YQHvpPJmmVNTQCT1b0G0md1s8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FavorFragment.this.m39910a(communityBean, imageView, baseViewHolder, view);
            }
        });
        UserInfoBean l = C10633an.m36595a().m36558l();
        String myInviteCode = l == null ? "" : l.getMyInviteCode();
        if (communityBean.isHasAtten() || myInviteCode.equals(communityBean.getMyInviteCode())) {
            baseViewHolder.setGone(C8607R.C8610id.tv_focus_button, false);
        } else {
            baseViewHolder.setGone(C8607R.C8610id.tv_focus_button, true);
            m39916a(baseViewHolder.getView(C8607R.C8610id.tv_focus_button), false);
        }
        baseViewHolder.addOnClickListener(C8607R.C8610id.img_upload_avatar);
        baseViewHolder.addOnClickListener(C8607R.C8610id.tv_upload_name);
        baseViewHolder.addOnClickListener(C8607R.C8610id.tv_video_upload_time);
        baseViewHolder.addOnClickListener(C8607R.C8610id.tv_focus_button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39910a(CommunityBean communityBean, ImageView imageView, BaseViewHolder baseViewHolder, View view) {
        if (C10537c.m36867b(getContext()) && !communityBean.isHasFavo()) {
            imageView.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            int i = C8607R.C8610id.tv_favorite_num;
            baseViewHolder.setText(i, (communityBean.getFavoCnt() + 1) + "");
            communityBean.setHasFavo(true);
            m39907b(communityBean.getId());
        }
    }

    /* renamed from: a */
    private void m39916a(View view, boolean z) {
        if (view instanceof AttentionStateButton) {
            ((AttentionStateButton) view).setAttentionState(z ? AttentionStateButton.AttentionState.FOLLOWED : AttentionStateButton.AttentionState.FOLLOW);
        }
    }

    /* renamed from: b */
    public void m39907b(int i) {
        C8940b.m41306a(C8915i.f29252cO, String.class).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(i)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.favo.FavorFragment.3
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

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo39166a(BaseViewHolder baseViewHolder, CommunityBean communityBean, Integer num) {
        int intValue = num.intValue();
        if (intValue == 2) {
            m39916a(baseViewHolder.getView(C8607R.C8610id.tv_focus_button), !communityBean.isHasAtten());
            communityBean.setHasAtten(!communityBean.isHasAtten());
        } else if (intValue == 3) {
            baseViewHolder.setGone(C8607R.C8610id.iv_check, this.f31762q.f31736b);
            baseViewHolder.setImageResource(C8607R.C8610id.iv_check, communityBean.isMySelector() ? C8607R.C8609drawable.common_icon_selected_circle_yellow : C8607R.C8609drawable.common_icon_normal_circle);
        }
    }

    /* renamed from: c */
    private void m39904c(BaseViewHolder baseViewHolder, final CommunityBean communityBean) {
        if (communityBean != null) {
            ((UserBadgeView) baseViewHolder.getView(C8607R.C8610id.view_badge)).m35144a(communityBean);
            m39912a(communityBean, (RecyclerView) baseViewHolder.getView(C8607R.C8610id.rv_graphic_list), baseViewHolder.getAdapterPosition());
            boolean z = true;
            baseViewHolder.setGone(C8607R.C8610id.rv_graphic_list, true);
            ArrayList<String> cover = communityBean.getCover();
            if (cover == null || cover.size() <= 0) {
                baseViewHolder.setImageResource(C8607R.C8610id.iv_img, C8607R.color.color_loading);
            } else {
                C8930b.m41333c((ImageView) baseViewHolder.getView(C8607R.C8610id.img_upload_avatar), communityBean.getIcon());
            }
            baseViewHolder.setText(C8607R.C8610id.tv_upload_name, Html.fromHtml(communityBean.getAliasName()));
            int i = C8607R.C8610id.tv_video_upload_time;
            baseViewHolder.setText(i, "发表于" + communityBean.getPublishTime());
            baseViewHolder.setText(C8607R.C8610id.tv_video_title, Html.fromHtml(communityBean.getTitle()));
            baseViewHolder.setText(C8607R.C8610id.tv_comment_num, C10724x.m35986e(communityBean.getDisCnt()));
            baseViewHolder.setText(C8607R.C8610id.tv_favorite_num, C10724x.m35986e(communityBean.getFavoCnt()));
            baseViewHolder.setImageResource(C8607R.C8610id.img_favorite, C8607R.C8609drawable.common_icon_collect_selected);
            ((ImageView) baseViewHolder.getView(C8607R.C8610id.img_favorite)).setClickable(false);
            UserInfoBean l = C10633an.m36595a().m36558l();
            String myInviteCode = l == null ? "" : l.getMyInviteCode();
            if (communityBean.isHasAtten() || myInviteCode.equals(communityBean.getMyInviteCode())) {
                baseViewHolder.setGone(C8607R.C8610id.tv_focus_button, false);
            } else {
                baseViewHolder.setGone(C8607R.C8610id.tv_focus_button, true);
                m39916a(baseViewHolder.getView(C8607R.C8610id.tv_focus_button), false);
            }
            baseViewHolder.addOnClickListener(C8607R.C8610id.img_upload_avatar);
            baseViewHolder.addOnClickListener(C8607R.C8610id.tv_upload_name);
            baseViewHolder.addOnClickListener(C8607R.C8610id.tv_video_upload_time);
            baseViewHolder.addOnClickListener(C8607R.C8610id.tv_focus_button);
            int i2 = C8607R.C8610id.tv_topics_name;
            baseViewHolder.setText(i2, "#" + communityBean.getTopicName());
            baseViewHolder.setGone(C8607R.C8610id.tv_topics_name, TextUtils.isEmpty(communityBean.getTopicName()) ^ true);
            baseViewHolder.getView(C8607R.C8610id.tv_topics_name).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.favo.FavorFragment.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TopicDetailsActivity.m37940a(FavorFragment.this.getContext(), communityBean.getTopicId());
                }
            });
            RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(C8607R.C8610id.labels_recycler);
            if (communityBean.getTagName() == null || communityBean.getTagName().size() <= 0) {
                recyclerView.setVisibility(8);
            } else {
                CommunityLabelsAdapter communityLabelsAdapter = new CommunityLabelsAdapter(getActivity());
                recyclerView.setAdapter(communityLabelsAdapter);
                recyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
                communityLabelsAdapter.m41900a(communityBean.getTagName());
                communityLabelsAdapter.notifyDataSetChanged();
                recyclerView.setVisibility(0);
            }
            int i3 = C8607R.C8610id.tv_related_original_video;
            if (communityBean.getOriginalMovid() <= 0) {
                z = false;
            }
            baseViewHolder.setVisible(i3, z);
            baseViewHolder.getView(C8607R.C8610id.tv_related_original_video).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.favo.FavorFragment.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    VideoPlayActivity.m37182a(FavorFragment.this.getContext(), communityBean.getOriginalMovid());
                    EventBus.getDefault().post(new GirlMovChangeEvent(communityBean.getId(), communityBean.getAddress()));
                }
            });
        }
    }

    /* renamed from: a */
    private void m39912a(final CommunityBean communityBean, RecyclerView recyclerView, final int i) {
        new C9525a(communityBean.getCover(), recyclerView).setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.favo.-$$Lambda$FavorFragment$ge270UQKJOPgAvGprX5N3U-uJYw
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                FavorFragment.this.m39913a(communityBean, i, baseQuickAdapter, view, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39913a(CommunityBean communityBean, int i, BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        if (communityBean.getjCover().size() > 0) {
            if (this.f31762q.f31736b) {
                m39911a(communityBean, (ImageView) baseQuickAdapter.getViewByPosition(this.f31709d, i, C8607R.C8610id.iv_check));
                this.f31762q.m39923b();
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < communityBean.getjCover().size(); i3++) {
                String p = C10680c.m36272p(C10700h.m36195a().m36183c(communityBean.getjCover().get(i3)) + ((Object) communityBean.getjCover().get(i3)));
                arrayList.add(new ImageViewInfo(p, C10680c.m36272p(C10700h.m36195a().m36183c((String) baseQuickAdapter.getData().get(i3)) + baseQuickAdapter.getData().get(i3))));
            }
            GPreviewActivity.m34042a(this.mContext, arrayList, i2);
        }
    }

    /* renamed from: d */
    private void m39903d(BaseViewHolder baseViewHolder, CommunityBean communityBean) {
        baseViewHolder.setText(C8607R.C8610id.tv_like_count, C10724x.m35986e(communityBean.getFavoCnt()));
        VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
        if (videoTagView != null) {
            videoTagView.m34967a(communityBean);
        }
        ArrayList<String> cover = communityBean.getCover();
        if (cover == null || cover.size() <= 0) {
            baseViewHolder.setImageResource(C8607R.C8610id.iv_img, C8607R.color.color_loading);
        } else {
            C8930b.m41335b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), cover.get(0).toString(), C8930b.m41352a(10));
        }
    }

    /* renamed from: e */
    private void m39902e(BaseViewHolder baseViewHolder, CommunityBean communityBean) {
        boolean z = true;
        baseViewHolder.setGone(C8607R.C8610id.tv_gif, communityBean.getType() == 2 || communityBean.getType() == 4);
        int i = C8607R.C8610id.tv_length;
        if (communityBean.getType() == 2 || communityBean.getType() == 4) {
            z = false;
        }
        baseViewHolder.setGone(i, z);
        VideoTagView videoTagView = (VideoTagView) baseViewHolder.getView(C8607R.C8610id.video_tag_view);
        if (videoTagView != null) {
            videoTagView.m34967a(communityBean);
        }
        ArrayList<String> cover = communityBean.getCover();
        if (cover == null || cover.size() <= 0) {
            baseViewHolder.setImageResource(C8607R.C8610id.iv_img, C8607R.color.color_loading);
        } else {
            C8930b.m41335b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), cover.get(0).toString(), C8930b.m41352a(10));
        }
        baseViewHolder.setText(C8607R.C8610id.tv_title, Html.fromHtml(communityBean.getTitle()));
        if (TextUtils.isEmpty(communityBean.getPlayCntStr())) {
            int i2 = C8607R.C8610id.tv_count;
            baseViewHolder.setText(i2, C10724x.m35986e(communityBean.getPlayCnt()) + "次播放");
        } else {
            baseViewHolder.setText(C8607R.C8610id.tv_count, communityBean.getPlayCntStr());
        }
        if (communityBean.getMovSnOri() != null) {
            baseViewHolder.setText(C8607R.C8610id.tv_number, communityBean.getMovSnOri().toUpperCase());
        }
        baseViewHolder.setText(C8607R.C8610id.tv_length, C10724x.m35985e(communityBean.getMins()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: a */
    public void mo39170a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CommunityBean communityBean = (CommunityBean) baseQuickAdapter.getData().get(i);
        if (communityBean != null) {
            if (this.f31762q.f31736b) {
                m39911a(communityBean, (ImageView) view.findViewById(C8607R.C8610id.iv_check));
                this.f31762q.m39923b();
                return;
            }
            ArrayList<String> cover = communityBean.getCover();
            switch (this.f31761n) {
                case 1:
                    if (cover == null || cover.size() <= 0) {
                        VideoPlayActivity.m37181a(this.mContext, communityBean.getId(), communityBean.getTitle(), communityBean.getAddress());
                        return;
                    } else {
                        VideoPlayActivity.m37181a(this.mContext, communityBean.getId(), communityBean.getTitle(), communityBean.getAddress());
                        return;
                    }
                case 2:
                    CommunityDetailActivity.m37705a(this.mContext, communityBean);
                    return;
                case 3:
                    ArrayList arrayList = new ArrayList();
                    MyVideoBean myVideoBean = new MyVideoBean();
                    myVideoBean.setUploadIcon(communityBean.getIcon());
                    myVideoBean.setUploadInviteCode(communityBean.getMyInviteCode());
                    myVideoBean.setUploadName(communityBean.getAliasName());
                    myVideoBean.setState(0);
                    myVideoBean.setAddress(communityBean.getAddress());
                    myVideoBean.setMovName(communityBean.getTitle());
                    if (cover == null || cover.size() <= 0) {
                        myVideoBean.setCover("");
                    } else {
                        myVideoBean.setCover(cover.get(0).toString());
                    }
                    myVideoBean.setFavorCnt(communityBean.getFavoCnt());
                    myVideoBean.setCommentCnt(communityBean.getDisCnt());
                    myVideoBean.setHasFavor(true);
                    myVideoBean.setMovDesc(communityBean.getTitle());
                    myVideoBean.setMovId(communityBean.getId());
                    myVideoBean.setTag(communityBean.getTag());
                    arrayList.add(myVideoBean);
                    ShortVideoSecondLevelActivity.m37396a(this.mContext, communityBean.getMyInviteCode(), arrayList, 0, false, 1, myVideoBean);
                    return;
                case 4:
                    CommunityDetailActivity.m37705a(this.mContext, communityBean);
                    EventBus.getDefault().post(new GirlMovChangeEvent(communityBean.getId(), communityBean.getAddress()));
                    return;
                case 5:
                    CommunityDetailActivity.m37705a(this.mContext, communityBean);
                    EventBus.getDefault().post(new GirlMovChangeEvent(communityBean.getId(), communityBean.getAddress()));
                    return;
                case 6:
                    List data = baseQuickAdapter.getData();
                    if (data.size() > i) {
                        CommunityBean communityBean2 = (CommunityBean) data.get(i);
                        CommunityDetailActivity.m37706a(getContext(), communityBean2.getId(), 10, communityBean2.getCover());
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: b */
    public void mo39162b(BaseQuickAdapter baseQuickAdapter, View view, final int i) {
        final CommunityBean communityBean = (CommunityBean) baseQuickAdapter.getData().get(i);
        if (this.f31762q.f31736b) {
            m39911a(communityBean, (ImageView) baseQuickAdapter.getViewByPosition(this.f31709d, i, C8607R.C8610id.iv_check));
            this.f31762q.m39923b();
            return;
        }
        int id = view.getId();
        if (id == C8607R.C8610id.img_upload_avatar || id == C8607R.C8610id.tv_upload_name || id == C8607R.C8610id.tv_video_upload_time) {
            UserSpaceActivity.m38661a(this.mContext, communityBean.getMyInviteCode(), C9025c.C9052b.C9055c.f29877g);
        } else if (id != C8607R.C8610id.tv_focus_button) {
        } else {
            if (!communityBean.isHasAtten()) {
                FansBean fansBean = new FansBean();
                fansBean.setMyInviteCode(communityBean.getMyInviteCode());
                fansBean.setIcon(communityBean.getIcon());
                fansBean.setName(communityBean.getAliasName());
                fansBean.setType(2);
                EventBus.getDefault().post(new RefreshAttentionRedPointEvent(true));
                EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean, -1));
                EventBus.getDefault().post(new RefreshAttentionEvent(fansBean.getMyInviteCode(), 1));
                m39960a(i, 2);
                return;
            }
            C11042g.m34867a((Activity) this.mContext, new AbstractC10556h() { // from class: com.one.cucumber.ui.favo.FavorFragment.6
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                    FansBean fansBean2 = new FansBean();
                    fansBean2.setName(communityBean.getAliasName());
                    fansBean2.setIcon(communityBean.getIcon());
                    communityBean.setHasAtten(true);
                    fansBean2.setMyInviteCode(communityBean.getMyInviteCode());
                    fansBean2.setType(0);
                    EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean2, -1));
                    EventBus.getDefault().post(new RefreshAttentionEvent(communityBean.getMyInviteCode(), 0));
                    FavorFragment.this.m39960a(i, 2);
                }
            }, new AbstractC10556h() { // from class: com.one.cucumber.ui.favo.FavorFragment.7
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public void refreshAction(Object obj) {
                }
            }, null, this.mContext.getResources().getString(C8607R.string.cancel_attention), "", this.mContext.getResources().getString(C8607R.string.pay_txt_confirm), this.mContext.getResources().getString(C8607R.string.cancel), false);
        }
    }

    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: f */
    protected void mo39158f() {
        m39901k();
        C8940b.m41306a(C8915i.f29335ds, CommunityBean.class).m41250a("type", Integer.valueOf(this.f31761n)).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.f31706a)).m41250a(RequestParams.PAGE_SIZE, Integer.valueOf(this.f31707b)).m41253a(new RequestCallback<CommunityBean>() { // from class: com.one.cucumber.ui.favo.FavorFragment.8
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<CommunityBean> baseModel2, boolean z) {
                FavorFragment.this.m39905b(baseModel2.dataList);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<CommunityBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                FavorFragment.this.m39952j();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                FavorFragment.this.hideWaitingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m39905b(ArrayList<CommunityBean> arrayList) {
        boolean z = this.f31762q.f31736b;
        m39957a(arrayList);
        if (arrayList != null && arrayList.size() != 0) {
            m39908a(this.f31762q.f31737c);
            if (this.f31762q.f31737c) {
                this.f31762q.f31738d = m39894r();
                this.f31762q.m39923b();
            }
        }
    }

    /* renamed from: k */
    public void m39901k() {
        this.f31710e.mo33364c(!this.f31762q.f31736b);
    }

    /* renamed from: a */
    public void m39908a(boolean z) {
        List<CommunityBean> r = m39894r();
        for (int i = 0; i < r.size(); i++) {
            r.get(i).setMySelector(z);
        }
        m39959a(0, this.f31711f.getData().size(), 3);
    }

    /* renamed from: l */
    public void m39900l() {
        this.f31711f.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public void m39899m() {
        List<CommunityBean> r = m39894r();
        Iterator<CommunityBean> it2 = r.iterator();
        while (it2.hasNext()) {
            if (it2.next().isMySelector()) {
                it2.remove();
            }
        }
        this.f31711f.setNewData(r);
        if (m39897o() || r == null || r.size() == 0) {
            this.f31706a = 1;
            mo39158f();
        }
    }

    /* renamed from: n */
    public boolean m39898n() {
        return this.f31711f.getData().isEmpty();
    }

    /* renamed from: o */
    public boolean m39897o() {
        List<CommunityBean> r = m39894r();
        if (r == null || r.size() == 0) {
            return false;
        }
        for (int i = 0; i < r.size(); i++) {
            if (!r.get(i).isMySelector()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: p */
    public List<CommunityBean> m39896p() {
        List<CommunityBean> r = m39894r();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < r.size(); i++) {
            r.get(i).setMySelector(true);
            arrayList.add(r.get(i));
        }
        return arrayList;
    }

    /* renamed from: q */
    public List<CommunityBean> m39895q() {
        List<CommunityBean> r = m39894r();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < r.size(); i++) {
            if (r.get(i).isMySelector()) {
                arrayList.add(r.get(i));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m39911a(CommunityBean communityBean, ImageView imageView) {
        if (communityBean.isMySelector()) {
            this.f31762q.f31738d.remove(communityBean);
            imageView.setImageResource(C8607R.C8609drawable.common_icon_normal_circle);
            communityBean.setMySelector(false);
        } else {
            this.f31762q.f31738d.add(communityBean);
            imageView.setImageResource(C8607R.C8609drawable.common_icon_selected_circle_yellow);
            communityBean.setMySelector(true);
        }
        this.f31762q.m39928a();
    }

    /* renamed from: r */
    public List<CommunityBean> m39894r() {
        return this.f31711f.getData();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.favo.FavorFragment$a */
    /* loaded from: classes4.dex */
    public class C9525a extends BaseQuickAdapter<String, BaseViewHolder> {
        public C9525a(List<String> list, @AbstractC0209ag RecyclerView recyclerView) {
            super(C8607R.C8611layout.item_graphic, list);
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, this.mData.size() > 1 ? 3 : 1));
            recyclerView.setAdapter(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, String str) {
            C8930b.m41333c((ImageView) baseViewHolder.getView(C8607R.C8610id.img_item_graphic), str);
        }
    }
}
