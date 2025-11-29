package com.seven.movie.commonservice.p069ad.service;

import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import io.reactivex.Observable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\"\u0010\b\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\"\u0010\f\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u0004\u0018\u00010\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/commonservice/ad/service/PlayerModelService;", "Lcom/seven/movie/commonservice/common/ModelService;", "getPlayAddress", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "Lcom/seven/movie/commonservice/ad/bean/PVideoAddr;", "addressInfoq", "Lcom/seven/movie/commonservice/player/bean/AddressInfoq;", "getVideoDetail", "Lcom/seven/movie/commonservice/ad/bean/PVideoDetail;", "id", "", "queryShareAddr", "Lcom/seven/movie/commonservice/wallet/bean/Sharep;", "url", "", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.commonservice.ad.service.PlayerModelService */
/* loaded from: classes10.dex */
public interface PlayerModelService extends ModelService {
    @NotNull
    Observable<BaseRep<PVideoAddr>> getPlayAddress(@NotNull AddressInfoq addressInfoq);

    @Nullable
    Observable<BaseRep<PVideoDetail>> getVideoDetail(int i);

    @Nullable
    Observable<BaseRep<Sharep>> queryShareAddr(@NotNull String str);
}
