package com.arialyy.aria.core.download;

import com.arialyy.aria.core.config.Configuration;
import com.arialyy.aria.core.config.DGroupConfig;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class DGTaskWrapper extends AbsGroupTaskWrapper<DownloadGroupEntity, DTaskWrapper> {
    private String dirPathTemp;
    private List<DTaskWrapper> subWrappers;
    private boolean unknownSize = false;
    private List<String> subNameTemp = new ArrayList();

    public DGTaskWrapper(DownloadGroupEntity downloadGroupEntity) {
        super(downloadGroupEntity);
    }

    @Override // com.arialyy.aria.core.wrapper.AbsTaskWrapper
    /* renamed from: getConfig */
    public DGroupConfig mo26600getConfig() {
        return Configuration.getInstance().dGroupCfg;
    }

    public String getDirPathTemp() {
        return this.dirPathTemp;
    }

    @Override // com.arialyy.aria.core.wrapper.ITaskWrapper
    public String getKey() {
        return ((DownloadGroupEntity) mo26604getEntity()).getKey();
    }

    public List<String> getSubNameTemp() {
        return this.subNameTemp;
    }

    @Override // com.arialyy.aria.core.download.AbsGroupTaskWrapper
    public List<DTaskWrapper> getSubTaskWrapper() {
        if (this.subWrappers == null) {
            this.subWrappers = new ArrayList();
        }
        return this.subWrappers;
    }

    public boolean isUnknownSize() {
        return this.unknownSize;
    }

    public void setDirPathTemp(String str) {
        this.dirPathTemp = str;
    }

    public void setSubNameTemp(List<String> list) {
        this.subNameTemp = list;
    }

    @Override // com.arialyy.aria.core.download.AbsGroupTaskWrapper
    public void setSubTaskWrapper(List<DTaskWrapper> list) {
        this.subWrappers = list;
    }

    public void setUnknownSize(boolean z) {
        this.unknownSize = z;
    }
}
