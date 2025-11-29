package com.seven.movie.commonres.cache;

import com.common.use.util.FileUtils;
import com.common.use.util.PathUtils;
import java.io.File;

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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PathUtils.getExternalAppCachePath());
        stringBuilder.append(File.separator);
        stringBuilder.append(CACHE_IMG_TEMP);
        stringBuilder.append(File.separator);
        return stringBuilder.toString();
    }

    public void clean() {
        String imgTempPath = getImgTempPath();
        if (FileUtils.isFileExists(imgTempPath)) {
            FileUtils.deleteAllInDir(imgTempPath);
        }
    }
}
