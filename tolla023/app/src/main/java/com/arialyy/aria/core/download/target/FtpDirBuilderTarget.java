package com.arialyy.aria.core.download.target;

import com.arialyy.aria.core.common.AbsBuilderTarget;
import com.arialyy.aria.core.common.FtpOption;
import com.arialyy.aria.core.download.DownloadGroupEntity;
import com.arialyy.aria.core.manager.SubTaskManager;
import com.arialyy.aria.util.CommonUtil;
import java.util.Objects;

/* loaded from: classes.dex */
public class FtpDirBuilderTarget extends AbsBuilderTarget<FtpDirBuilderTarget> {
    private FtpDirConfigHandler<FtpDirBuilderTarget> mConfigHandler = new FtpDirConfigHandler<>(this, -1);
    private String url;

    public FtpDirBuilderTarget(String str) {
        this.url = str;
        mo27638getEntity().setGroupHash(str);
        getTaskWrapper().setNewTask(true);
    }

    @Override // com.arialyy.aria.core.inf.AbsTarget
    /* renamed from: getEntity */
    public DownloadGroupEntity mo27638getEntity() {
        return (DownloadGroupEntity) super.mo27638getEntity();
    }

    public SubTaskManager getSubTaskManager() {
        return this.mConfigHandler.getSubTaskManager();
    }

    public FtpDirBuilderTarget option(FtpOption ftpOption) {
        Objects.requireNonNull(ftpOption, "ftp 任务配置为空");
        ftpOption.setUrlEntity(CommonUtil.getFtpUrlInfo(this.url));
        getTaskWrapper().getOptionParams().setParams(ftpOption);
        return this;
    }

    public FtpDirBuilderTarget setDirPath(String str) {
        return this.mConfigHandler.setDirPath(str);
    }

    public FtpDirBuilderTarget setGroupAlias(String str) {
        this.mConfigHandler.setGroupAlias(str);
        return this;
    }
}
