package com.seven.movie.home.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commonservice.api.BaseRep;
import io.reactivex.Observable;
import java.util.List;

public interface HomeContract$Model extends IModel {
    Observable<BaseRep<List<PlateColumn>>> queryPlate();
}
