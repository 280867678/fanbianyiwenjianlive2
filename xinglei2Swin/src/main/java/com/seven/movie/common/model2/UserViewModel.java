package com.seven.movie.common.model2;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;

public class UserViewModel extends ViewModel {
    private static final String KEY_LIVE_DATA_USER_INFO = "key_live_data_user_info";
    private MutableLiveData<SessionUser> userLiveData = new MediatorLiveData();

    public UserViewModel() {
        Object commonCache = SessionManager.getDefault().getCommonCache(KEY_LIVE_DATA_USER_INFO);
        if (!StringUtils.isEmpty(commonCache)) {
            commonCache = (SessionUser) GsonUtils.fromJson(commonCache, SessionUser.class);
            if (commonCache == null) {
                commonCache = new SessionUser();
            }
            this.userLiveData.postValue(commonCache);
        }
    }

    public void observeUser(LifecycleOwner lifecycleOwner, Observer<SessionUser> observer) {
        this.userLiveData.observe(lifecycleOwner, observer);
    }

    public SessionUser getUser() {
        SessionUser sessionUser = (SessionUser) this.userLiveData.getValue();
        return sessionUser == null ? new SessionUser() : sessionUser;
    }

    public void putUser(SessionUser sessionUser) {
        this.userLiveData.postValue(sessionUser);
        String toJson = GsonUtils.toJson(sessionUser);
        if (StringUtils.isEmpty(toJson)) {
            toJson = "";
        }
        SessionManager.getDefault().putCommonCache(KEY_LIVE_DATA_USER_INFO, toJson);
    }
}
