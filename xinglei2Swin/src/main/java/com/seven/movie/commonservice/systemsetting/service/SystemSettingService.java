package com.seven.movie.commonservice.systemsetting.service;

import com.seven.movie.commonservice.common.ModelService;
import io.reactivex.ObservableTransformer;

public interface SystemSettingService extends ModelService {
    void initSystemSettingInfo(ObservableTransformer observableTransformer);
}
