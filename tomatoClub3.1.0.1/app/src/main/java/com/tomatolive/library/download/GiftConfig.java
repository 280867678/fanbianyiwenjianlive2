package com.tomatolive.library.download;

import com.blankj.utilcode.util.i;
import com.tomatolive.library.utils.MD5Utils;
import java.io.File;

/* loaded from: classes2.dex */
public enum GiftConfig {
    INSTANCE;
    
    private final String APP_ROOT_DIR_NAME = "giftRes";
    private final String ANIM_ROOT_DIR_NAME = MD5Utils.getMd5("animation");
    private final String ANIM_CAR_DIR_NAME = MD5Utils.getMd5("carAnimation");
    public String animResRootPath = getAnimResRootPath();
    public String carAnimResRootPath = getCarAnimResRootPath();
    public final String CONFIG_NAME = MD5Utils.getMd5("config.txt");
    public final String CAR_CONFIG_NAME = MD5Utils.getMd5("carConfig.txt");

    GiftConfig() {
    }

    private String getAnimResRootPath() {
        StringBuilder sb = new StringBuilder();
        sb.append(i.b());
        sb.append(File.separator);
        sb.append("giftRes");
        sb.append(File.separator);
        sb.append(this.ANIM_ROOT_DIR_NAME);
        sb.append(File.separator);
        File file = new File(sb.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        return sb.toString();
    }

    private String getCarAnimResRootPath() {
        StringBuilder sb = new StringBuilder();
        sb.append(i.b());
        sb.append(File.separator);
        sb.append("giftRes");
        sb.append(File.separator);
        sb.append(this.ANIM_CAR_DIR_NAME);
        sb.append(File.separator);
        File file = new File(sb.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        return sb.toString();
    }
}
