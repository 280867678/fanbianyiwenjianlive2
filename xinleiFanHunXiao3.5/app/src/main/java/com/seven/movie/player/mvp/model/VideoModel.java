package com.seven.movie.player.mvp.model;

import com.common.use.util.NetworkUtils;
import com.google.gson.reflect.TypeToken;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.bean.PCollect;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.player.mvp.contract.IVideoModel;
import com.seven.movie.player.mvp.model.api.Api;
import com.seven.movie.player.mvp.model.entity.rep.PHotSearch;
import com.seven.movie.player.mvp.model.entity.rep.SearchTypeBean;
import com.seven.movie.player.mvp.model.entity.req.AvQueryBean;
import com.seven.movie.player.mvp.model.entity.req.QActress;
import com.seven.movie.player.mvp.model.entity.req.QVideo;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes3.dex */
public class VideoModel extends HBaseModel implements IVideoModel {
    @Inject
    public VideoModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public boolean isLoadCache() {
        return !NetworkUtils.isConnected();
    }

    @Override // com.seven.movie.player.mvp.contract.IVideoModel
    public Observable<BaseRep<List<PBootADs>>> queryBootads(Integer num) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryBootads(convertBaseReq(num));
    }

    @Override // com.seven.movie.player.mvp.contract.IVideoModel
    public Observable<BaseRep<List<PVideoPage>>> queryHomePage(BasePageReq<QVideo> basePageReq) {
        this.cacheKey = generateCachePageKey("queryHomePage", basePageReq.getCurrentPage(), basePageReq.getData().getKey());
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryHomePage(basePageReq).flatMap(new Function<BaseRep<List<PVideoPage>>, ObservableSource<BaseRep<List<PVideoPage>>>>() { // from class: com.seven.movie.player.mvp.model.VideoModel.1
                public ObservableSource<BaseRep<List<PVideoPage>>> apply(BaseRep<List<PVideoPage>> baseRep) throws Exception {
                    VideoModel videoModel = VideoModel.this;
                    return (ObservableSource) videoModel.putCache(videoModel.cacheKey, baseRep);
                }
            });
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<List<PVideoPage>>>() { // from class: com.seven.movie.player.mvp.model.VideoModel.2
        }.getType());
    }

    @Override // com.seven.movie.player.mvp.contract.IVideoModel
    public Observable<BaseRep<List<PVideoPage>>> queryHomeRankPage(BasePageReq<Integer> basePageReq) {
        this.cacheKey = generateCachePageKey("queryHomeRankPage", basePageReq.getCurrentPage(), String.valueOf(basePageReq.getData()));
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryHomeRankPage(basePageReq).flatMap(new Function() { // from class: com.seven.movie.player.mvp.model.-$$Lambda$VideoModel$JDHilbRjdqJFBcughC7fPblMn1c
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return VideoModel.this.lambda$queryHomeRankPage$0$VideoModel((BaseRep) obj);
                }
            });
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<List<PVideoPage>>>() { // from class: com.seven.movie.player.mvp.model.VideoModel.3
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$queryHomeRankPage$0$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    @Override // com.seven.movie.player.mvp.contract.IVideoModel
    public Observable<BaseRep<PVideoDetail>> searchDetail(Integer num) {
        this.cacheKey = generateCacheKey("searchDetail", String.valueOf(num));
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).searchDetail(convertBaseReq(num)).flatMap(new Function() { // from class: com.seven.movie.player.mvp.model.-$$Lambda$VideoModel$gZ3LSaa3x5RzomIlWUQZFHs8KHE
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return VideoModel.this.lambda$searchDetail$1$VideoModel((BaseRep) obj);
                }
            });
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<List<PVideoPage>>>() { // from class: com.seven.movie.player.mvp.model.VideoModel.4
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$searchDetail$1$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    @Override // com.seven.movie.player.mvp.contract.IVideoModel
    public Observable<BaseRep<List<SearchTypeBean>>> recommendType(Integer num) {
        this.cacheKey = generateCacheKey("recommendType", String.valueOf(num));
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).recommendType(convertBaseReq(num)).flatMap(new Function() { // from class: com.seven.movie.player.mvp.model.-$$Lambda$VideoModel$pRiURZCuMFPM03oX0fZ--yxcEz0
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return VideoModel.this.lambda$recommendType$2$VideoModel((BaseRep) obj);
                }
            });
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<List<SearchTypeBean>>>() { // from class: com.seven.movie.player.mvp.model.VideoModel.5
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$recommendType$2$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    @Override // com.seven.movie.player.mvp.contract.IVideoModel
    public Observable<BaseRep<List<SearchTypeBean>>> searchType(Integer num) {
        this.cacheKey = generateCacheKey("searchType", String.valueOf(num));
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).searchType(convertBaseReq(num)).flatMap(new Function() { // from class: com.seven.movie.player.mvp.model.-$$Lambda$VideoModel$Q_ausZxPBDlKBBbhtK47pbAjnJA
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return VideoModel.this.lambda$searchType$3$VideoModel((BaseRep) obj);
                }
            });
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<List<SearchTypeBean>>>() { // from class: com.seven.movie.player.mvp.model.VideoModel.6
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$searchType$3$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    @Override // com.seven.movie.player.mvp.contract.IVideoModel
    public Observable<BaseRep<PVideoAddr>> getPlayAddr(Integer num) {
        this.cacheKey = generateCacheKey("getPlayAddr", String.valueOf(num));
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(num.intValue());
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getPlayAddr(convertBaseReq(addressInfoq)).flatMap(new Function() { // from class: com.seven.movie.player.mvp.model.-$$Lambda$VideoModel$n2UaElnPbNK-_59LAJT20AhO3Wo
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return VideoModel.this.lambda$getPlayAddr$4$VideoModel((BaseRep) obj);
                }
            });
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<PVideoAddr>>() { // from class: com.seven.movie.player.mvp.model.VideoModel.7
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$getPlayAddr$4$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    @Override // com.seven.movie.player.mvp.contract.IVideoModel
    public Observable<BaseRep<PHotSearch>> queryHotSearch(Integer num) {
        this.cacheKey = generateCacheKey("queryHotSearch", String.valueOf(num));
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryHotSearch(convertBaseReq(num)).flatMap(new Function() { // from class: com.seven.movie.player.mvp.model.-$$Lambda$VideoModel$1UJflnHnya61P-tJWrtWKsxwK4Y
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return VideoModel.this.lambda$queryHotSearch$5$VideoModel((BaseRep) obj);
                }
            });
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<PHotSearch>>() { // from class: com.seven.movie.player.mvp.model.VideoModel.8
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$queryHotSearch$5$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    @Override // com.seven.movie.player.mvp.contract.IVideoModel
    public Observable<BaseRep<List<PVideoPage>>> queryVodByFemaleId(BasePageReq<QActress> basePageReq) {
        this.cacheKey = generateCachePageKey("queryHomePage", basePageReq.getCurrentPage(), basePageReq.getData().getKey());
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryVodByFemaleId(basePageReq).flatMap(new Function() { // from class: com.seven.movie.player.mvp.model.-$$Lambda$VideoModel$0FPPQ8wDXr5jQ2FzBkp4aeBcBdI
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return VideoModel.this.lambda$queryVodByFemaleId$6$VideoModel((BaseRep) obj);
                }
            });
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<List<PVideoPage>>>() { // from class: com.seven.movie.player.mvp.model.VideoModel.9
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$queryVodByFemaleId$6$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    @Override // com.seven.movie.player.mvp.contract.IVideoModel
    public Observable<BaseRep<List<String>>> searchByContent(BasePageReq basePageReq) {
        this.cacheKey = generateCachePageKey("searchByContent", basePageReq.getCurrentPage(), "");
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).searchByContent(basePageReq).flatMap(new Function() { // from class: com.seven.movie.player.mvp.model.-$$Lambda$VideoModel$TNyByE_iv-9F9ygKUiAuG1kowDs
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return VideoModel.this.lambda$searchByContent$7$VideoModel((BaseRep) obj);
                }
            });
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<List<String>>>() { // from class: com.seven.movie.player.mvp.model.VideoModel.10
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$searchByContent$7$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    @Override // com.seven.movie.player.mvp.contract.IVideoModel
    public Observable<BaseRep<PCollect>> queryLikes(Likeq likeq) {
        this.cacheKey = generateCacheKey("queryLikes", likeq.getKey());
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryLikes(convertBaseReq(likeq)).flatMap(new Function() { // from class: com.seven.movie.player.mvp.model.-$$Lambda$VideoModel$zd2Y6ye_DYr843OHy_kpBTkg_9k
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return VideoModel.this.lambda$queryLikes$8$VideoModel((BaseRep) obj);
                }
            });
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<PCollect>>() { // from class: com.seven.movie.player.mvp.model.VideoModel.11
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$queryLikes$8$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    @Override // com.seven.movie.player.mvp.contract.IVideoModel
    public Observable<BaseRep<List<PActress>>> queryFemaleByParams(BasePageReq<AvQueryBean> basePageReq) {
        this.cacheKey = generateCachePageKey("queryFemaleByParams", basePageReq.getCurrentPage(), basePageReq.getData().getKey());
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryFemaleByParams(basePageReq).flatMap(new Function() { // from class: com.seven.movie.player.mvp.model.-$$Lambda$VideoModel$2rs3dOVCPgn-nGwVdi2mrtxHNXA
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return VideoModel.this.lambda$queryFemaleByParams$9$VideoModel((BaseRep) obj);
                }
            });
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<List<PActress>>>() { // from class: com.seven.movie.player.mvp.model.VideoModel.12
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$queryFemaleByParams$9$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    @Override // com.seven.movie.player.mvp.contract.IVideoModel
    public Observable<BaseRep<List<PActress>>> queryFemaleByModuleParams(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryFemaleByModuleParams(basePageReq);
    }
}
