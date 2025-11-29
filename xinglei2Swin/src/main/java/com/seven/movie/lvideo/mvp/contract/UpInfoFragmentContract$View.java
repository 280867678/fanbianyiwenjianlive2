package com.seven.movie.lvideo.mvp.contract;

import androidx.fragment.app.Fragment;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.live.bean.LiveActor;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import java.util.List;

public interface UpInfoFragmentContract$View extends IView {
    void UpdateUpUserStat(UpUserStat upUserStat, boolean z);

    void checkSubscribe();

    void hiddenDialog();

    void initInfoData(List<Fragment> list, String[] strArr);

    void setLiveActor(LiveActor liveActor);

    void showDialog();

    void updateUpinfo(ShortAuthorRep shortAuthorRep);
}
