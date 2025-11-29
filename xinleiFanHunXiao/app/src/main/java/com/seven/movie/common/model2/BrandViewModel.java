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

/* loaded from: classes10.dex */
public class BrandViewModel extends ViewModel {
    private static final String KEY_LIVE_DATA_BRAND = "key_live_data_brand";
    private MutableLiveData<SessionBrand> brandLiveData = new MediatorLiveData();

    public BrandViewModel() {
        String commonCache = SessionManager.getDefault().getCommonCache(KEY_LIVE_DATA_BRAND);
        if (!StringUtils.isEmpty(commonCache)) {
            SessionBrand sessionBrand = (SessionBrand) GsonUtils.fromJson(commonCache, (Class<Object>) SessionBrand.class);
            this.brandLiveData.postValue(sessionBrand == null ? new SessionBrand() : sessionBrand);
        }
    }

    public void observeBrand(LifecycleOwner lifecycleOwner, Observer<SessionBrand> observer) {
        this.brandLiveData.observe(lifecycleOwner, observer);
    }

    public SessionBrand getBrand() {
        SessionBrand value = this.brandLiveData.getValue();
        return value == null ? new SessionBrand() : value;
    }

    public void putBrand(SessionBrand sessionBrand) {
        this.brandLiveData.postValue(sessionBrand);
        String json = GsonUtils.toJson(sessionBrand);
        if (StringUtils.isEmpty(json)) {
            json = "";
        }
        SessionManager.getDefault().putCommonCache(KEY_LIVE_DATA_BRAND, json);
    }
}
