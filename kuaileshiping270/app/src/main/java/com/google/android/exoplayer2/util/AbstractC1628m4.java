package com.google.android.exoplayer2.util;

import com.cxw.comment.network.ApiResponse;
import com.cxw.hv_lsj.bean.AuthorEntity;
import com.cxw.hv_lsj.bean.C1005T;
import com.cxw.hv_lsj.bean.ChoiceEntity;
import com.cxw.hv_lsj.bean.GoldBean;
import com.cxw.hv_lsj.bean.HomeRecommendBean;
import com.cxw.hv_lsj.bean.ImageAuthorEntity;
import com.cxw.hv_lsj.bean.ImageHeaderBean;
import com.cxw.hv_lsj.bean.ImageMoreBean;
import com.cxw.hv_lsj.bean.NewVideoBean;
import com.cxw.hv_lsj.bean.ReadImageEntity;
import com.cxw.hv_lsj.bean.StationMoreBean;
import com.cxw.hv_lsj.bean.StationsEntity;
import com.cxw.hv_lsj.bean.UpActivityEntity;
import com.cxw.hv_lsj.bean.UserEntity;
import com.cxw.hv_lsj.bean.V6Entity;
import com.cxw.hv_lsj.bean.VodListBean;

/* renamed from: com.google.android.exoplayer2.util.m4 */
/* loaded from: classes4.dex */
public interface AbstractC1628m4 {
    @cc0("api/video/exclusiveStationVideo")
    Object OooO(@oc0("page") int i, @oc0("pageSize") int i2, @oc0("stationId") int i3, AbstractC1476hu<? super ApiResponse<StationMoreBean>> huVar);

    @gc0({"User-Agent: Mozilla/5.0 (Linux; Android 5.1.1; NX629J Build/LMY47I; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/52.0.2743.100 Mobile Safari/537.36;SuiRui/d/ver=5.1.8"})
    @jc0("api/user/traveler")
    Object OooO00o(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<UserEntity>> huVar);

    @cc0("api/video/queryNewVideo")
    Object OooO0O0(AbstractC1476hu<? super ApiResponse<NewVideoBean>> huVar);

    @cc0("api/av/station/getStationsMore")
    Object OooO0OO(@oc0("stationId") int i, @oc0("lastId") int i2, @oc0("pageSize") int i3, AbstractC1476hu<? super ApiResponse<StationMoreBean>> huVar);

    @cc0("api/video/queryNewVideoMore")
    Object OooO0Oo(@oc0("page") int i, @oc0("pageSize") int i2, @oc0("recommendDate") String str, AbstractC1476hu<? super ApiResponse<StationMoreBean>> huVar);

    @jc0("api/video/queryVideoByChoice")
    Object OooO0o(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<VodListBean>> huVar);

    @cc0("api/user/goddess/league/list")
    Object OooO0o0(@oc0("page") int i, @oc0("pageSize") int i2, AbstractC1476hu<? super ApiResponse<ImageAuthorEntity>> huVar);

    @cc0("api/video/recommendVideo")
    Object OooO0oO(AbstractC1476hu<? super ApiResponse<HomeRecommendBean>> huVar);

    @cc0("api/video/getGoldVideo")
    Object OooO0oo(@oc0("lastId") int i, @oc0("pageSize") int i2, @oc0("sortBy") int i3, AbstractC1476hu<? super ApiResponse<GoldBean>> huVar);

    @cc0("api/featuredPortray/stationPortrayList")
    Object OooOO0(AbstractC1476hu<? super ApiResponse<ImageHeaderBean>> huVar);

    @cc0("api/video/queryVideoByTitle")
    Object OooOO0O(@oc0("pageSize") int i, @oc0("title") String str, @oc0("lastId") int i2, @oc0("videoType") int i3, AbstractC1476hu<? super ApiResponse<VodListBean>> huVar);

    @cc0("api/video/exclusiveList")
    Object OooOO0o(@oc0("page") int i, @oc0("pageSize") int i2, AbstractC1476hu<? super ApiResponse<V6Entity>> huVar);

    @cc0("api/classify/activity/getClassifyActivity")
    Object OooOOO(AbstractC1476hu<? super ApiResponse<UpActivityEntity>> huVar);

    @cc0("api/original/originalGodRecommendList?pageSize=100&page=1")
    Object OooOOO0(AbstractC1476hu<? super ApiResponse<AuthorEntity>> huVar);

    @cc0("api/featuredPortray/stationPortrayMore")
    Object OooOOOO(@oc0("page") int i, @oc0("pageSize") int i2, @oc0("stationId") int i3, AbstractC1476hu<? super ApiResponse<ImageMoreBean>> huVar);

    @cc0("api/user/portray/user")
    Object OooOOOo(@oc0("page") int i, @oc0("pageSize") int i2, @oc0("userId") int i3, AbstractC1476hu<? super ApiResponse<ImageMoreBean>> huVar);

    @cc0("api/av/station/getStations")
    Object OooOOo(AbstractC1476hu<? super ApiResponse<StationsEntity>> huVar);

    @cc0("api/video/getVideoById")
    Object OooOOo0(@oc0("videoId") int i, AbstractC1476hu<? super ApiResponse<C1005T>> huVar);

    @cc0("api/video/userWorks")
    Object OooOOoo(@oc0("pageSize") int i, @oc0("userId") int i2, @oc0("page") int i3, AbstractC1476hu<? super ApiResponse<VodListBean>> huVar);

    @jc0("api/video/queryVideoByTag")
    Object OooOo0(@xb0 a60 a60Var, AbstractC1476hu<? super ApiResponse<VodListBean>> huVar);

    @cc0("api/user/portray/info")
    Object OooOo00(@oc0("portrayId") int i, AbstractC1476hu<? super ApiResponse<ReadImageEntity>> huVar);

    @cc0("api/video/choice/list")
    Object OooOo0O(@oc0("choiceType") int i, AbstractC1476hu<? super ApiResponse<ChoiceEntity>> huVar);
}
