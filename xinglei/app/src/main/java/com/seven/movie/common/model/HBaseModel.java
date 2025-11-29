package com.seven.movie.common.model;

import android.app.Application;
import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.session.SessionManager;
import io.reactivex.internal.operators.observable.ObservableJust;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Type;
import javax.inject.Inject;

/* loaded from: classes10.dex */
public class HBaseModel extends BaseModel {
    public static final String cacheApiKey = "api";
    public String cacheKey;
    @Inject
    Application mApplication;
    @Inject
    Gson mGson;

    public HBaseModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T> BaseReq<T> convertBaseReq(T t) {
        BaseReq<T> baseReq = new BaseReq<>();
        baseReq.setData(t);
        return baseReq;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T> BaseReq<T> convertBaseReq() {
        return new BaseReq<>();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseReq convertBaseRequest() {
        return new BaseReq();
    }

    @Override // com.jess.arms.mvp.BaseModel, com.jess.arms.mvp.IModel
    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }

    public <T, D> T useCache(String str, Type type) {
        String apiCache = SessionManager.getDefault().getApiCache(str);
        if (StringUtils.isEmpty(apiCache)) {
            BaseRep baseRep = new BaseRep();
            baseRep.setSuccess(false);
            baseRep.setCode(ResultCode.NET_WORK_IS_BAD);
            baseRep.setDescription("当前网络不可用");
            return (T) RxJavaPlugins.onAssembly(new ObservableJust(baseRep));
        }
        Object fromJson = GsonUtils.fromJson(apiCache, type);
        ToastUtils.showShort("当前网络不可用");
        return (T) RxJavaPlugins.onAssembly(new ObservableJust(fromJson));
    }

    public <T, D> T putCache(String str, D d) {
        SessionManager.getDefault().putApiCache(str, GsonUtils.toJson(d));
        return (T) RxJavaPlugins.onAssembly(new ObservableJust(d));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String generateCacheKey(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(cacheApiKey);
        stringBuffer.append("_");
        stringBuffer.append(str);
        stringBuffer.append("_");
        stringBuffer.append(str2);
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String generateCachePageKey(String str, int i, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(cacheApiKey);
        stringBuffer.append("_");
        stringBuffer.append(str);
        stringBuffer.append("_");
        stringBuffer.append(i);
        stringBuffer.append("_");
        stringBuffer.append(str2);
        return stringBuffer.toString();
    }
}
