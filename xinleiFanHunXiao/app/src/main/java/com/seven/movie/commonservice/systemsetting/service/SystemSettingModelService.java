package com.seven.movie.commonservice.systemsetting.service;

import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.systemsetting.bean.ApkUpgrade;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.systemsetting.bean.Domain;
import com.seven.movie.commonservice.systemsetting.bean.NavBean;
import io.reactivex.ObservableTransformer;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public interface SystemSettingModelService extends ModelService {
    void getBrandInfo(ObservableTransformer observableTransformer, NetModelCallback<SessionBrand> netModelCallback);

    void getChannelInfo(ObservableTransformer observableTransformer, NetModelCallback<ChannelInfop> netModelCallback);

    void queryApkRes(ObservableTransformer observableTransformer, NetModelCallback<ApkUpgrade> netModelCallback);

    void queryBottom(ObservableTransformer observableTransformer, NetModelCallback<List<NavBean>> netModelCallback);

    void querySourceDomain(ObservableTransformer observableTransformer, NetModelCallback<Map<String, Domain>> netModelCallback);

    void queryUninstallPackageName(ObservableTransformer observableTransformer, NetModelCallback<List<String>> netModelCallback);
}
