package com.seven.movie.common.model2;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.cache.entity.SessionSysConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;

/* loaded from: classes10.dex */
public class SysConfigViewModel extends ViewModel {
    private static final String KEY_LIVE_DATA_SYS_CONFIG = "key_live_data_sys_config";
    private MutableLiveData<SessionSysConfig> sysConfigLiveData = new MediatorLiveData();

    public SysConfigViewModel() {
        String commonCache = SessionManager.getDefault().getCommonCache(KEY_LIVE_DATA_SYS_CONFIG);
        if (!StringUtils.isEmpty(commonCache)) {
            SessionSysConfig sessionSysConfig = (SessionSysConfig) GsonUtils.fromJson(commonCache, (Class<Object>) SessionSysConfig.class);
            this.sysConfigLiveData.postValue(sessionSysConfig == null ? new SessionSysConfig() : sessionSysConfig);
        }
    }

    public void observeSysConfig(LifecycleOwner lifecycleOwner, Observer<SessionSysConfig> observer) {
        this.sysConfigLiveData.observe(lifecycleOwner, observer);
    }

    public SessionSysConfig getSysConfig() {
        SessionSysConfig value = this.sysConfigLiveData.getValue();
        return value == null ? new SessionSysConfig() : value;
    }

    public void putSysConfig(SessionSysConfig sessionSysConfig) {
        this.sysConfigLiveData.postValue(sessionSysConfig);
        String json = GsonUtils.toJson(sessionSysConfig);
        if (StringUtils.isEmpty(json)) {
            json = "";
        }
        SessionManager.getDefault().putCommonCache(KEY_LIVE_DATA_SYS_CONFIG, json);
    }
}
