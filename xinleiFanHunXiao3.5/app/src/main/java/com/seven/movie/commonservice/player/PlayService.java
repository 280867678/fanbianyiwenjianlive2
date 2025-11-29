package com.seven.movie.commonservice.player;

import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import io.reactivex.Observable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/commonservice/player/PlayService;", "Lcom/seven/movie/commonservice/common/BizService;", "getVideoDetail", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "Lcom/seven/movie/commonservice/ad/bean/PVideoDetail;", "id", "", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface PlayService extends BizService {
    @Nullable
    Observable<BaseRep<PVideoDetail>> getVideoDetail(int i);
}
