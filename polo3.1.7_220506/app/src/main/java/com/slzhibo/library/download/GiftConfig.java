package com.slzhibo.library.download;

import com.bumptech.glide.load.engine.executor.GlideExecutor;
import java.io.File;
import p067e.blankj.utilcode.util.PathUtils;
import p067e.slzhibo.library.utils.MD5Utils;

/* loaded from: classes2.dex */
public enum GiftConfig {
    INSTANCE;
    
    public final String APP_ROOT_DIR_NAME = "giftRes";
    public final String ANIM_ROOT_DIR_NAME = MD5Utils.m1145a(GlideExecutor.ANIMATION_EXECUTOR_NAME);
    public final String ANIM_CAR_DIR_NAME = MD5Utils.m1145a("carAnimation");
    public final String ANIM_NOBILITY_DIR_NAME = MD5Utils.m1145a("nobilityAnimation");
    public final String RES_HOT_LOAD_DIR_NAME = MD5Utils.m1145a("resHotLoad");
    public final String RES_ICON_LOAD_DIR_NAME = MD5Utils.m1145a("resIconLoad");
    public final String CAR_CONFIG_NAME = MD5Utils.m1145a("carConfig.txt");
    public String animResRootPath = getAnimResRootPath();
    public String carAnimResRootPath = getCarAnimResRootPath();
    public String nobilityAnimResRootPath = getNobilityAnimResRootPath();
    public String resHotLoadRootPath = getResHotLoadRootPath();
    public String resIconLoadRootPath = getResIconLoadRootPath();

    GiftConfig() {
    }

    private String getAnimResRootPath() {
        StringBuilder sb = new StringBuilder();
        sb.append(PathUtils.m10256b());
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
        sb.append(PathUtils.m10256b());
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

    private String getNobilityAnimResRootPath() {
        StringBuilder sb = new StringBuilder();
        sb.append(PathUtils.m10256b());
        sb.append(File.separator);
        sb.append("giftRes");
        sb.append(File.separator);
        sb.append(this.ANIM_NOBILITY_DIR_NAME);
        sb.append(File.separator);
        File file = new File(sb.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        return sb.toString();
    }

    private String getResHotLoadRootPath() {
        StringBuilder sb = new StringBuilder();
        sb.append(PathUtils.m10256b());
        sb.append(File.separator);
        sb.append("giftRes");
        sb.append(File.separator);
        sb.append(this.RES_HOT_LOAD_DIR_NAME);
        sb.append(File.separator);
        File file = new File(sb.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        return sb.toString();
    }

    private String getResIconLoadRootPath() {
        StringBuilder sb = new StringBuilder();
        sb.append(PathUtils.m10256b());
        sb.append(File.separator);
        sb.append("giftRes");
        sb.append(File.separator);
        sb.append(this.RES_ICON_LOAD_DIR_NAME);
        sb.append(File.separator);
        File file = new File(sb.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        return sb.toString();
    }
}
