package com.seven.movie.actress.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.api.BaseRep;
import io.reactivex.Observable;

public interface ActressDetailContract$Model extends IModel {
    Observable<BaseRep<PActress>> queryFemaleById(int i);
}
