package com.arialyy.aria.core.download.target;

import com.arialyy.aria.core.common.AbsNormalTarget;
import com.arialyy.aria.core.common.HttpOption;
import com.arialyy.aria.core.download.DTaskWrapper;
import com.arialyy.aria.core.download.DownloadEntity;
import com.arialyy.aria.core.download.m3u8.M3U8LiveOption;
import com.arialyy.aria.core.download.m3u8.M3U8VodOption;
import java.util.Objects;

/* loaded from: classes.dex */
public class HttpNormalTarget extends AbsNormalTarget<HttpNormalTarget> {
    private DNormalConfigHandler<HttpNormalTarget> mConfigHandler;

    public HttpNormalTarget(long j) {
        this.mConfigHandler = new DNormalConfigHandler<>(this, j);
        getTaskWrapper().setRequestType(getTaskWrapper().mo33069getEntity().getTaskType());
        getTaskWrapper().setNewTask(false);
    }

    public String getContentDisposition() {
        return mo33068getEntity().getDisposition();
    }

    @Override // com.arialyy.aria.core.inf.AbsTarget
    /* renamed from: getEntity */
    public DownloadEntity mo33068getEntity() {
        return (DownloadEntity) super.mo33068getEntity();
    }

    @Override // com.arialyy.aria.core.common.AbsNormalTarget
    public boolean isRunning() {
        return this.mConfigHandler.isRunning();
    }

    public HttpNormalTarget m3u8LiveOption(M3U8LiveOption m3U8LiveOption) {
        Objects.requireNonNull(m3U8LiveOption, "m3u8任务设置为空");
        getTaskWrapper().setRequestType(8);
        ((DTaskWrapper) getTaskWrapper()).getM3U8Params().setParams(m3U8LiveOption);
        return this;
    }

    public M3U8NormalTarget m3u8VodOption() {
        return new M3U8NormalTarget((DTaskWrapper) getTaskWrapper());
    }

    public M3U8NormalTarget m3u8VodOption(M3U8VodOption m3U8VodOption) {
        Objects.requireNonNull(m3U8VodOption, "m3u8任务设置为空");
        getTaskWrapper().setRequestType(7);
        getTaskWrapper().mo33069getEntity().setFileSize(m3U8VodOption.getFileSize());
        ((DTaskWrapper) getTaskWrapper()).getM3U8Params().setParams(m3U8VodOption);
        return new M3U8NormalTarget((DTaskWrapper) getTaskWrapper());
    }

    public HttpNormalTarget modifyFilePath(String str) {
        this.mConfigHandler.setTempFilePath(str);
        return this;
    }

    public HttpNormalTarget option(HttpOption httpOption) {
        Objects.requireNonNull(httpOption, "任务配置为空");
        getTaskWrapper().getOptionParams().setParams(httpOption);
        return this;
    }

    @Override // com.arialyy.aria.core.common.AbsNormalTarget
    public boolean taskExists() {
        return this.mConfigHandler.taskExists();
    }

    public HttpNormalTarget updateUrl(String str) {
        return this.mConfigHandler.updateUrl(str);
    }
}
