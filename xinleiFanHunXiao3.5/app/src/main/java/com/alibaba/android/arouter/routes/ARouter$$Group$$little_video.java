package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.lvideo.mvp.p093ui.activity.LVHotTopActivity;
import com.seven.movie.lvideo.mvp.p093ui.activity.LVideoInfoActivity;
import com.seven.movie.lvideo.mvp.p093ui.activity.LVideoSingleVideoActivity;
import com.seven.movie.lvideo.mvp.p093ui.activity.LevelCenterActivity;
import com.seven.movie.lvideo.mvp.p093ui.activity.ReportActivity;
import com.seven.movie.lvideo.mvp.p093ui.activity.ReviewLVideoActivity;
import com.seven.movie.lvideo.mvp.p093ui.activity.ReviewLongVideoActivity;
import com.seven.movie.lvideo.mvp.p093ui.activity.SelectPicActivity;
import com.seven.movie.lvideo.mvp.p093ui.activity.TitleLVideoActivity;
import com.seven.movie.lvideo.mvp.p093ui.activity.UpInfoActivity;
import com.seven.movie.lvideo.mvp.p093ui.activity.UploadExplanationActivity;
import com.seven.movie.lvideo.mvp.p093ui.activity.UploadLAreaActivity;
import com.seven.movie.lvideo.mvp.p093ui.activity.UploadLVideoActivity;
import com.seven.movie.lvideo.mvp.p093ui.activity.VideoCutActivity;
import com.seven.movie.lvideo.mvp.p093ui.activity.WorksListNewActivity;
import com.seven.movie.lvideo.mvp.p093ui.fragment.AttentionAndFanFragment;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVHotFragment;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVHotRankFragment;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVideoFragment;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVideoInfoListFragment;
import com.seven.movie.lvideo.mvp.p093ui.fragment.MyLVideoWorksFragment;
import com.seven.movie.lvideo.mvp.p093ui.fragment.MyLikeLVideoFragment;
import com.seven.movie.lvideo.mvp.p093ui.fragment.MyPurchaseFragment;
import com.seven.movie.lvideo.mvp.p093ui.fragment.SearchResultShortVideoFragment;
import com.seven.movie.lvideo.mvp.p093ui.fragment.UpLongVideoFragment;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$little_video implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.LVideo.ATTENTION_AND_FAN, RouteMeta.build(RouteType.FRAGMENT, AttentionAndFanFragment.class, "/little_video/attentionandfanfragment", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideoComponent.LVIDEO_HOT_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, LVHotFragment.class, "/little_video/lvhotfragment", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_HOTRANK_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, LVHotRankFragment.class, "/little_video/lvhotrankfragment", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.HOT_TOP_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, LVHotTopActivity.class, "/little_video/lvhottopactivity", "little_video", null, -1, Integer.MIN_VALUE));
        map.put("/little_video/LVideoFragment", RouteMeta.build(RouteType.FRAGMENT, LVideoFragment.class, "/little_video/lvideofragment", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_INFO_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, LVideoInfoActivity.class, "/little_video/lvideoinfoactivity", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_LISTINFO_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, LVideoInfoListFragment.class, "/little_video/lvideoinfolistfragment", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_SINGLE_VIDEO_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, LVideoSingleVideoActivity.class, "/little_video/lvideosinglevideoactivity", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_LEVEL_CENTER_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, LevelCenterActivity.class, "/little_video/levelcenteractivity", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_WORKS_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, MyLVideoWorksFragment.class, "/little_video/mylvideoworksfragment", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.MY_LIKE_LVIDEO, RouteMeta.build(RouteType.FRAGMENT, MyLikeLVideoFragment.class, "/little_video/mylikelvideofragment", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_MY_PURCHASE_ACTIVITY, RouteMeta.build(RouteType.FRAGMENT, MyPurchaseFragment.class, "/little_video/mypurchasefragment", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_REPORT_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, ReportActivity.class, "/little_video/reportactivity", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_REVIEW_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, ReviewLVideoActivity.class, "/little_video/reviewlvideoactivity", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_LONG_REVIEW_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, ReviewLongVideoActivity.class, "/little_video/reviewlongvideoactivity", "little_video", null, -1, Integer.MIN_VALUE));
        map.put("/little_video/SearchResultShortVideoFragment", RouteMeta.build(RouteType.FRAGMENT, SearchResultShortVideoFragment.class, "/little_video/searchresultshortvideofragment", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_SELECT_PIC_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, SelectPicActivity.class, "/little_video/selectpicactivity", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_TITLELVIDEO_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, TitleLVideoActivity.class, "/little_video/titlelvideoactivity", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_UPINFO_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, UpInfoActivity.class, "/little_video/upinfoactivity", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_LONG_UP_FRAGMENT, RouteMeta.build(RouteType.FRAGMENT, UpLongVideoFragment.class, "/little_video/uplongvideofragment", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_EXPLANATION_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, UploadExplanationActivity.class, "/little_video/uploadexplanationactivity", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_UPLOADLAREA_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, UploadLAreaActivity.class, "/little_video/uploadlareaactivity", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_UPLOAD_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, UploadLVideoActivity.class, "/little_video/uploadlvideoactivity", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_SELECT_VIDEO_CUT_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, VideoCutActivity.class, "/little_video/videocutactivity", "little_video", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LVideo.LVIDEO_WORKS_NEW_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, WorksListNewActivity.class, "/little_video/workslistnewactivity", "little_video", null, -1, Integer.MIN_VALUE));
    }
}
