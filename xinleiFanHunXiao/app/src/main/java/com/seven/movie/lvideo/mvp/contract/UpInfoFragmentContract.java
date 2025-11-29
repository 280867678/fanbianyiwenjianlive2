package com.seven.movie.lvideo.mvp.contract;

import androidx.fragment.app.Fragment;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.live.bean.LiveActor;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes13.dex */
public interface UpInfoFragmentContract {

    /* loaded from: classes14.dex */
    public interface Model extends IModel {
        Observable<BaseRep<ShortAuthorRep>> queryUpUserInfo(int i);

        Observable<BaseRep<UpUserStat>> queryUpUserStat(int i);

        Observable<BaseRep<String>> subscribeUpUser(int i);

        Observable<BaseRep<String>> unsubscribeUpUser(int i);
    }

    /* loaded from: classes14.dex */
    public interface View extends IView {
        void UpdateUpUserStat(UpUserStat upUserStat, boolean z);

        void checkSubscribe();

        void hiddenDialog();

        void initInfoData(List<Fragment> list, String[] strArr);

        void setLiveActor(LiveActor liveActor);

        void showDialog();

        void updateUpinfo(ShortAuthorRep shortAuthorRep);
    }
}
