package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.community.app.service.CommunityBizServiceImpl;
import com.seven.movie.community.app.service.CommunityModelServiceImpl;
import com.seven.movie.community.mvp.p073ui.activity.CommunityApplyMovieDetailActivity;
import com.seven.movie.community.mvp.p073ui.activity.CommunityDetailActivity;
import com.seven.movie.community.mvp.p073ui.activity.CommunityHomeActivity;
import com.seven.movie.community.mvp.p073ui.activity.CommunityPreviewActivity;
import com.seven.movie.community.mvp.p073ui.activity.CommunityTagDetailActivity;
import com.seven.movie.community.mvp.p073ui.activity.FushMovieActivity;
import com.seven.movie.community.mvp.p073ui.activity.InvestRecordActivity;
import com.seven.movie.community.mvp.p073ui.activity.MyApplyMovieMainActivity;
import com.seven.movie.community.mvp.p073ui.activity.MyInvestActivity;
import com.seven.movie.community.mvp.p073ui.activity.OneDollarDatingActivity;
import com.seven.movie.community.mvp.p073ui.activity.PostCommunityActivity;
import com.seven.movie.community.mvp.p073ui.fragment.CommunityEditFragment;
import com.seven.movie.community.mvp.p073ui.fragment.CommunityEditListFragment;
import com.seven.movie.community.mvp.p073ui.fragment.CommunityFragment;
import com.seven.movie.community.mvp.p073ui.fragment.CommunityQueryPostsFragment;
import com.seven.movie.community.mvp.p073ui.fragment.OneDollarDatingFragment;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$community implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.CommunityComponent.COMMUNITY_APPLY_MOVIE_DETAIL_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, CommunityApplyMovieDetailActivity.class, "/community/communityapplymoviedetailactivity", "community", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.CommunityComponent.COMMUNITY_BIZ_SERVICE, RouteMeta.build(RouteType.PROVIDER, CommunityBizServiceImpl.class, "/community/communitybizserviceimpl", "community", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.CommunityComponent.COMMUNITY_DETAIL_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, CommunityDetailActivity.class, "/community/communitydetailactivity", "community", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.CommunityComponent.COMMUNITY_EDIT_POSTS, RouteMeta.build(RouteType.FRAGMENT, CommunityEditFragment.class, "/community/communityeditfragment", "community", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.CommunityComponent.COMMUNITY_EDIT_LIST_POSTS, RouteMeta.build(RouteType.FRAGMENT, CommunityEditListFragment.class, "/community/communityeditlistfragment", "community", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.CommunityComponent.COMMUNITY_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, CommunityFragment.class, "/community/communityfragment", "community", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.CommunityComponent.COMMUNITY_HOME_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, CommunityHomeActivity.class, "/community/communityhomeactivity", "community", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.CommunityComponent.COMMUNITY_MODEL_SERVICE, RouteMeta.build(RouteType.PROVIDER, CommunityModelServiceImpl.class, "/community/communitymodelserviceimpl", "community", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.CommunityComponent.COMMUNITY_PREVIEW_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, CommunityPreviewActivity.class, "/community/communitypreviewactivity", "community", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.CommunityComponent.COMMUNITY_QUERY_POSTS, RouteMeta.build(RouteType.FRAGMENT, CommunityQueryPostsFragment.class, "/community/communityquerypostsfragment", "community", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.CommunityComponent.COMMUNITY_TAG_DETAIL_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, CommunityTagDetailActivity.class, "/community/communitytagdetailactivity", "community", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.CommunityComponent.COMMUNITY_FUSH_MOVIE_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, FushMovieActivity.class, "/community/fushmovieactivity", "community", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.CommunityComponent.COMMUNITY_INVEST_RECORD_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, InvestRecordActivity.class, "/community/investrecordactivity", "community", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.CommunityComponent.COMMUNITY_MY_APPLY_MOVIE_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, MyApplyMovieMainActivity.class, "/community/myapplymoviemainactivity", "community", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.CommunityComponent.COMMUNITY_MY_INVEST_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, MyInvestActivity.class, "/community/myinvestactivity", "community", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.CommunityComponent.COMMUNITY_ONE_DOLLAR_DATING_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, OneDollarDatingActivity.class, "/community/onedollardatingactivity", "community", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.CommunityComponent.COMMUNITY_ONE_DOLLAR_DATING_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, OneDollarDatingFragment.class, "/community/onedollardatingfragment", "community", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.CommunityComponent.COMMUNITY_POST_CONTENT_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, PostCommunityActivity.class, "/community/postcommunityactivity", "community", null, -1, Integer.MIN_VALUE));
    }
}
