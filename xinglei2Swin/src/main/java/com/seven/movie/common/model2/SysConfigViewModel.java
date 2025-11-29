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

public class SysConfigViewModel extends ViewModel {
    private static final String KEY_LIVE_DATA_SYS_CONFIG = "key_live_data_sys_config";
    private MutableLiveData<SessionSysConfig> sysConfigLiveData = new MediatorLiveData();

    public SysConfigViewModel() {
        Object commonCache = SessionManager.getDefault().getCommonCache(KEY_LIVE_DATA_SYS_CONFIG);
        if (!StringUtils.isEmpty(commonCache)) {
            commonCache = (SessionSysConfig) GsonUtils.fromJson(commonCache, SessionSysConfig.class);
            if (commonCache == null) {
                commonCache = new SessionSysConfig();
            }
            this.sysConfigLiveData.postValue(commonCache);
        }
    }

    public void observeSysConfig(LifecycleOwner lifecycleOwner, Observer<SessionSysConfig> observer) {
        this.sysConfigLiveData.observe(lifecycleOwner, observer);
    }

    public SessionSysConfig getSysConfig() {
        SessionSysConfig sessionSysConfig = (SessionSysConfig) this.sysConfigLiveData.getValue();
        return sessionSysConfig == null ? new SessionSysConfig() : sessionSysConfig;
    }

    public void putSysConfig(SessionSysConfig sessionSysConfig) {
        this.sysConfigLiveData.postValue(sessionSysConfig);
        String toJson = GsonUtils.toJson(sessionSysConfig);
        if (StringUtils.isEmpty(toJson)) {
            toJson = "";
        }
        SessionManager.getDefault().putCommonCache(KEY_LIVE_DATA_SYS_CONFIG, toJson);
    }
}
