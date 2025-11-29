package com.seven.movie.common.model2;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;

public class BrandViewModel extends ViewModel {
    private static final String KEY_LIVE_DATA_BRAND = "key_live_data_brand";
    private MutableLiveData<SessionBrand> brandLiveData = new MediatorLiveData();

    public BrandViewModel() {
        Object commonCache = SessionManager.getDefault().getCommonCache(KEY_LIVE_DATA_BRAND);
        if (!StringUtils.isEmpty(commonCache)) {
            commonCache = (SessionBrand) GsonUtils.fromJson(commonCache, SessionBrand.class);
            if (commonCache == null) {
                commonCache = new SessionBrand();
            }
            this.brandLiveData.postValue(commonCache);
        }
    }

    public void observeBrand(LifecycleOwner lifecycleOwner, Observer<SessionBrand> observer) {
        this.brandLiveData.observe(lifecycleOwner, observer);
    }

    public SessionBrand getBrand() {
        SessionBrand sessionBrand = (SessionBrand) this.brandLiveData.getValue();
        return sessionBrand == null ? new SessionBrand() : sessionBrand;
    }

    public void putBrand(SessionBrand sessionBrand) {
        this.brandLiveData.postValue(sessionBrand);
        String toJson = GsonUtils.toJson(sessionBrand);
        if (StringUtils.isEmpty(toJson)) {
            toJson = "";
        }
        SessionManager.getDefault().putCommonCache(KEY_LIVE_DATA_BRAND, toJson);
    }
}
