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

    protected <T> BaseReq<T> convertBaseReq(T t) {
        BaseReq<T> baseReq = new BaseReq();
        baseReq.setData(t);
        return baseReq;
    }

    protected <T> BaseReq<T> convertBaseReq() {
        return new BaseReq();
    }

    protected BaseReq convertBaseRequest() {
        return new BaseReq();
    }

    public void onDestroy() {
        super.onDestroy();
        this.mGson = null;
        this.mApplication = null;
    }

    public <T, D> T useCache(String str, Type type) {
        str = SessionManager.getDefault().getApiCache(str);
        String str2 = "当前网络不可用";
        if (StringUtils.isEmpty(str)) {
            str = new BaseRep();
            str.setSuccess(null);
            str.setCode(ResultCode.NET_WORK_IS_BAD);
            str.setDescription(str2);
            return RxJavaPlugins.onAssembly(new ObservableJust(str));
        }
        str = GsonUtils.fromJson(str, type);
        ToastUtils.showShort(str2);
        return RxJavaPlugins.onAssembly(new ObservableJust(str));
    }

    public <T, D> T putCache(String str, D d) {
        SessionManager.getDefault().putApiCache(str, GsonUtils.toJson(d));
        return RxJavaPlugins.onAssembly(new ObservableJust(d));
    }

    protected String generateCacheKey(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(cacheApiKey);
        String str3 = "_";
        stringBuffer.append(str3);
        stringBuffer.append(str);
        stringBuffer.append(str3);
        stringBuffer.append(str2);
        return stringBuffer.toString();
    }

    protected String generateCachePageKey(String str, int i, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(cacheApiKey);
        String str3 = "_";
        stringBuffer.append(str3);
        stringBuffer.append(str);
        stringBuffer.append(str3);
        stringBuffer.append(i);
        stringBuffer.append(str3);
        stringBuffer.append(str2);
        return stringBuffer.toString();
    }
}
