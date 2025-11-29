package com.seven.movie.commonservice.common;

import android.content.Context;
import androidx.annotation.NonNull;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonservice.api.BaseReq;

public class HModelService implements ModelService {
    protected Context mContext;
    protected IRepositoryManager mRepositoryManager;

    public void init(Context context) {
        this.mContext = context;
    }

    public void initModelService(IRepositoryManager iRepositoryManager) {
        this.mRepositoryManager = iRepositoryManager;
    }

    protected <T> BaseReq<T> convertBaseReq(T t) {
        BaseReq<T> baseReq = new BaseReq();
        baseReq.setData(t);
        return baseReq;
    }

    protected <T> BaseReq<T> convertBaseReq() {
        return new BaseReq();
    }

    protected BaseReq convertReq() {
        return new BaseReq();
    }

    protected <T> BaseReq convertReq(T t) {
        BaseReq baseReq = new BaseReq();
        baseReq.setData(t);
        return baseReq;
    }

    protected <T> T getApi(@NonNull Class<T> cls) {
        if (this.mRepositoryManager == null) {
            this.mRepositoryManager = ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager();
        }
        return this.mRepositoryManager.obtainRetrofitService(cls);
    }
}
