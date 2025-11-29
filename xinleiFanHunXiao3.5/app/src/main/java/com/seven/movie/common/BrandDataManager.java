package com.seven.movie.common;

import com.seven.movie.commonres.utils.data.UploadInfoUtils;

/* loaded from: classes10.dex */
public class BrandDataManager {
    private static BrandDataManager instance;

    public boolean playRecord() {
        return true;
    }

    public static BrandDataManager getInstance() {
        if (instance == null) {
            instance = new BrandDataManager();
        }
        return instance;
    }

    public void setInstance(BrandDataManager brandDataManager) {
        instance = brandDataManager;
    }

    public int videoMaxDuration() {
        return UploadInfoUtils.getUploadConfig().getLongMaxDuration();
    }
}
