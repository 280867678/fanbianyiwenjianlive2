package com.seven.movie.sysstting.mvp.model.api;

import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.systemsetting.bean.ApkUpgrade;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.systemsetting.bean.Domain;
import com.seven.movie.commonservice.systemsetting.bean.NavBean;
import com.seven.movie.sysstting.mvp.model.entity.RequestApkRes;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes4.dex */
public interface Api {
    @POST("/api/app/video/brand/queryBrand")
    Observable<BaseRep<SessionBrand>> getBrandInfo(@Body BaseReq baseReq);

    @POST("/api/app/video/channelBag/queryChannel")
    Observable<BaseRep<ChannelInfop>> getChannelInfo(@Body BaseReq baseReq);

    @POST("/api/app/video/channelBag/queryApkRes")
    Observable<BaseRep<ApkUpgrade>> queryApkRes(@Body BaseReq<RequestApkRes> baseReq);

    @POST("/api/app/video/bottom/queryBottom")
    Observable<BaseRep<List<NavBean>>> queryBottom(@Body BaseReq baseReq);

    @POST("/api/app/video/domain/querySourceDomain")
    Observable<BaseRep<Map<String, Domain>>> querySourceDomain(@Body BaseReq baseReq);

    @POST("/api/app/video/channelBag/queryUninstallPackageName")
    Observable<BaseRep<List<String>>> queryUninstallPackageName(@Body BaseReq baseReq);
}
