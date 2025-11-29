package com.seven.movie.commonres.cache;

import com.common.use.util.FileUtils;
import com.common.use.util.PathUtils;
import java.io.File;

/* loaded from: classes10.dex */
public class CacheManager {
    private static final String CACHE_IMG_TEMP = "imgTemp";
    private static CacheManager instance;

    public static CacheManager getInstance() {
        if (instance == null) {
            instance = new CacheManager();
        }
        return instance;
    }

    public String getImgTempPath() {
        return PathUtils.getExternalAppCachePath() + File.separator + CACHE_IMG_TEMP + File.separator;
    }

    public void clean() {
        String imgTempPath = getImgTempPath();
        if (FileUtils.isFileExists(imgTempPath)) {
            FileUtils.deleteAllInDir(imgTempPath);
        }
    }
}
