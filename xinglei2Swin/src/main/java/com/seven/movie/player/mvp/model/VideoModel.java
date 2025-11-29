package com.seven.movie.player.mvp.model;

import com.common.use.util.NetworkUtils;
import com.google.gson.reflect.TypeToken;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.bean.PCollect;
import com.seven.movie.commonservice.content.bean.PVideoPage;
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
public class VideoModel extends HBaseModel implements IVideoModel {
    @Inject
    public VideoModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public boolean isLoadCache() {
        return NetworkUtils.isConnected() ^ 1;
    }

    public Observable<BaseRep<List<PBootADs>>> queryBootads(Integer num) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryBootads(convertBaseReq(num));
    }

    public Observable<BaseRep<List<PVideoPage>>> queryHomePage(BasePageReq<QVideo> basePageReq) {
        this.cacheKey = generateCachePageKey("queryHomePage", basePageReq.getCurrentPage(), ((QVideo) basePageReq.getData()).getKey());
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryHomePage(basePageReq).flatMap(new Function<BaseRep<List<PVideoPage>>, ObservableSource<BaseRep<List<PVideoPage>>>>() {
                public ObservableSource<BaseRep<List<PVideoPage>>> apply(BaseRep<List<PVideoPage>> baseRep) throws Exception {
                    HBaseModel hBaseModel = VideoModel.this;
                    return (ObservableSource) hBaseModel.putCache(hBaseModel.cacheKey, baseRep);
                }
            });
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<List<PVideoPage>>>() {
        }.getType());
    }

    public Observable<BaseRep<List<PVideoPage>>> queryHomeRankPage(BasePageReq<Integer> basePageReq) {
        this.cacheKey = generateCachePageKey("queryHomeRankPage", basePageReq.getCurrentPage(), String.valueOf(basePageReq.getData()));
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryHomeRankPage(basePageReq).flatMap(new -$$Lambda$VideoModel$JDHilbRjdqJFBcughC7fPblMn1c());
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<List<PVideoPage>>>() {
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$queryHomeRankPage$0$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    public Observable<BaseRep<PVideoDetail>> searchDetail(Integer num) {
        this.cacheKey = generateCacheKey("searchDetail", String.valueOf(num));
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).searchDetail(convertBaseReq(num)).flatMap(new -$$Lambda$VideoModel$gZ3LSaa3x5RzomIlWUQZFHs8KHE());
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<List<PVideoPage>>>() {
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$searchDetail$1$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    public Observable<BaseRep<List<SearchTypeBean>>> recommendType(Integer num) {
        this.cacheKey = generateCacheKey("recommendType", String.valueOf(num));
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).recommendType(convertBaseReq(num)).flatMap(new -$$Lambda$VideoModel$pRiURZCuMFPM03oX0fZ--yxcEz0());
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<List<SearchTypeBean>>>() {
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$recommendType$2$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    public Observable<BaseRep<List<SearchTypeBean>>> searchType(Integer num) {
        this.cacheKey = generateCacheKey("searchType", String.valueOf(num));
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).searchType(convertBaseReq(num)).flatMap(new -$$Lambda$VideoModel$Q_ausZxPBDlKBBbhtK47pbAjnJA());
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<List<SearchTypeBean>>>() {
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$searchType$3$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    public Observable<BaseRep<PVideoAddr>> getPlayAddr(Integer num) {
        this.cacheKey = generateCacheKey("getPlayAddr", String.valueOf(num));
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(num.intValue());
        if (NetworkUtils.isConnected() != null) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getPlayAddr(convertBaseReq(addressInfoq)).flatMap(new -$$Lambda$VideoModel$n2UaElnPbNK-_59LAJT20AhO3Wo());
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<PVideoAddr>>() {
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$getPlayAddr$4$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    public Observable<BaseRep<PHotSearch>> queryHotSearch(Integer num) {
        this.cacheKey = generateCacheKey("queryHotSearch", String.valueOf(num));
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryHotSearch(convertBaseReq(num)).flatMap(new -$$Lambda$VideoModel$1UJflnHnya61P-tJWrtWKsxwK4Y());
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<PHotSearch>>() {
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$queryHotSearch$5$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    public Observable<BaseRep<List<PVideoPage>>> queryVodByFemaleId(BasePageReq<QActress> basePageReq) {
        this.cacheKey = generateCachePageKey("queryHomePage", basePageReq.getCurrentPage(), ((QActress) basePageReq.getData()).getKey());
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryVodByFemaleId(basePageReq).flatMap(new -$$Lambda$VideoModel$0FPPQ8wDXr5jQ2FzBkp4aeBcBdI());
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<List<PVideoPage>>>() {
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$queryVodByFemaleId$6$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    public Observable<BaseRep<List<String>>> searchByContent(BasePageReq basePageReq) {
        this.cacheKey = generateCachePageKey("searchByContent", basePageReq.getCurrentPage(), "");
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).searchByContent(basePageReq).flatMap(new -$$Lambda$VideoModel$TNyByE_iv-9F9ygKUiAuG1kowDs());
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<List<String>>>() {
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$searchByContent$7$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    public Observable<BaseRep<PCollect>> queryLikes(Likeq likeq) {
        this.cacheKey = generateCacheKey("queryLikes", likeq.getKey());
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryLikes(convertBaseReq(likeq)).flatMap(new -$$Lambda$VideoModel$zd2Y6ye_DYr843OHy_kpBTkg_9k());
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<PCollect>>() {
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$queryLikes$8$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }

    public Observable<BaseRep<List<PActress>>> queryFemaleByParams(BasePageReq<AvQueryBean> basePageReq) {
        this.cacheKey = generateCachePageKey("queryFemaleByParams", basePageReq.getCurrentPage(), ((AvQueryBean) basePageReq.getData()).getKey());
        if (NetworkUtils.isConnected()) {
            return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryFemaleByParams(basePageReq).flatMap(new -$$Lambda$VideoModel$2rs3dOVCPgn-nGwVdi2mrtxHNXA());
        }
        return (Observable) useCache(this.cacheKey, new TypeToken<BaseRep<List<PActress>>>() {
        }.getType());
    }

    public /* synthetic */ ObservableSource lambda$queryFemaleByParams$9$VideoModel(BaseRep baseRep) throws Exception {
        return (ObservableSource) putCache(this.cacheKey, baseRep);
    }
}
