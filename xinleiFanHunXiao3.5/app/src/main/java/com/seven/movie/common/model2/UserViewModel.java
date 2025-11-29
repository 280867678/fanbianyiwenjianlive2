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

/* loaded from: classes10.dex */
public class UserViewModel extends ViewModel {
    private static final String KEY_LIVE_DATA_USER_INFO = "key_live_data_user_info";
    private MutableLiveData<SessionUser> userLiveData = new MediatorLiveData();

    public UserViewModel() {
        String commonCache = SessionManager.getDefault().getCommonCache(KEY_LIVE_DATA_USER_INFO);
        if (!StringUtils.isEmpty(commonCache)) {
            SessionUser sessionUser = (SessionUser) GsonUtils.fromJson(commonCache, (Class<Object>) SessionUser.class);
            this.userLiveData.postValue(sessionUser == null ? new SessionUser() : sessionUser);
        }
    }

    public void observeUser(LifecycleOwner lifecycleOwner, Observer<SessionUser> observer) {
        this.userLiveData.observe(lifecycleOwner, observer);
    }

    public SessionUser getUser() {
        SessionUser value = this.userLiveData.getValue();
        return value == null ? new SessionUser() : value;
    }

    public void putUser(SessionUser sessionUser) {
        this.userLiveData.postValue(sessionUser);
        String json = GsonUtils.toJson(sessionUser);
        if (StringUtils.isEmpty(json)) {
            json = "";
        }
        SessionManager.getDefault().putCommonCache(KEY_LIVE_DATA_USER_INFO, json);
    }
}
