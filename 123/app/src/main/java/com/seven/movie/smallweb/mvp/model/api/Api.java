package com.seven.movie.smallweb.mvp.model.api;

import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.smallweb.mvp.model.entity.MiniAppletBean;
import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes3.dex */
public interface Api {
    @POST("/api/app/video/applets/queryApplets")
    Observable<BaseRep<List<MiniAppletBean>>> queryApplets(@Body BaseReq<List<MiniAppletBean>> baseReq);
}
