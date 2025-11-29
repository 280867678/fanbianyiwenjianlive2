package com.one.tomato.thirdpart.domain;

import com.one.tomato.entity.BaseResponse;
import com.one.tomato.entity.DomainJsonBean;
import p114io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Url;

public interface IDomainRequestService {
    @GET
    Observable<String> requestBlog(@Url String str);

    @GET("/app/domain/listDomainWithWeight")
    Observable<BaseResponse<DomainJsonBean>> requestDomainList();
}
