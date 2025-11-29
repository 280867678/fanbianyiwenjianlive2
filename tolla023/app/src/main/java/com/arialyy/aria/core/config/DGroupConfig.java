package com.arialyy.aria.core.config;

import com.arialyy.aria.core.AriaConfig;
import com.arialyy.aria.core.event.DGMaxNumEvent;
import com.arialyy.aria.core.event.DSpeedEvent;
import com.arialyy.aria.core.event.EventMsgUtil;
import com.arialyy.aria.util.ALog;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.io.Serializable;

/* loaded from: classes.dex */
public class DGroupConfig extends BaseTaskConfig implements Serializable {
    private DownloadConfig subConfig;
    int subMaxTaskNum = 3;
    private boolean subFailAsStop = true;
    int subReTryNum = 5;
    int subReTryInterval = GSYVideoView.CHANGE_DELAY_TIME;

    public DGroupConfig() {
        getSubConfig();
    }

    public DownloadConfig getSubConfig() {
        DownloadConfig dConfig = AriaConfig.getInstance().getDConfig();
        this.subConfig = dConfig;
        return dConfig;
    }

    public int getSubMaxTaskNum() {
        return this.subMaxTaskNum;
    }

    public int getSubReTryInterval() {
        return this.subReTryInterval;
    }

    public int getSubReTryNum() {
        return this.subReTryNum;
    }

    @Override // com.arialyy.aria.core.config.BaseConfig
    int getType() {
        return 4;
    }

    public boolean isSubFailAsStop() {
        return this.subFailAsStop;
    }

    @Override // com.arialyy.aria.core.config.BaseTaskConfig
    /* renamed from: setMaxSpeed */
    public DGroupConfig mo27607setMaxSpeed(int i) {
        super.mo27607setMaxSpeed(i);
        EventMsgUtil.getDefault().post(new DSpeedEvent(i));
        return this;
    }

    @Override // com.arialyy.aria.core.config.BaseTaskConfig
    /* renamed from: setMaxTaskNum */
    public DGroupConfig mo27608setMaxTaskNum(int i) {
        if (i <= 0) {
            ALog.m15565e(this.TAG, "组合任务最大任务数不能小于0");
            return this;
        }
        super.mo27608setMaxTaskNum(i);
        EventMsgUtil.getDefault().post(new DGMaxNumEvent(i));
        return this;
    }

    public DGroupConfig setSubFailAsStop(boolean z) {
        this.subFailAsStop = z;
        save();
        return this;
    }

    public DGroupConfig setSubMaxTaskNum(int i) {
        this.subMaxTaskNum = i;
        save();
        return this;
    }

    public DGroupConfig setSubReTryInterval(int i) {
        this.subReTryInterval = i;
        this.subConfig.reTryInterval = i;
        save();
        return this;
    }

    public DGroupConfig setSubReTryNum(int i) {
        this.subReTryNum = i;
        this.subConfig.reTryNum = i;
        save();
        return this;
    }
}
