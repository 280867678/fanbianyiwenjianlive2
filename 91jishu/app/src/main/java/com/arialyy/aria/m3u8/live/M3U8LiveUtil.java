package com.arialyy.aria.m3u8.live;

import com.arialyy.aria.core.download.DTaskWrapper;
import com.arialyy.aria.core.loader.AbsNormalLoaderUtil;
import com.arialyy.aria.core.loader.LoaderStructure;
import com.arialyy.aria.http.HttpTaskOption;
import com.arialyy.aria.m3u8.M3U8InfoTask;
import com.arialyy.aria.m3u8.M3U8Listener;
import com.arialyy.aria.m3u8.M3U8TaskOption;

/* loaded from: classes.dex */
public class M3U8LiveUtil extends AbsNormalLoaderUtil {
    @Override // com.arialyy.aria.core.loader.AbsNormalLoaderUtil
    public LoaderStructure BuildLoaderStructure() {
        LoaderStructure loaderStructure = new LoaderStructure();
        loaderStructure.addComponent(new LiveRecordHandler(mo26611getTaskWrapper())).addComponent(new M3U8InfoTask(mo26611getTaskWrapper())).addComponent(new LiveStateManager(mo26611getTaskWrapper(), getListener()));
        loaderStructure.accept(mo26607getLoader());
        return loaderStructure;
    }

    @Override // com.arialyy.aria.core.loader.AbsNormalLoaderUtil
    /* renamed from: getLoader  reason: collision with other method in class */
    public M3U8LiveLoader mo26607getLoader() {
        if (this.mLoader == null) {
            mo26611getTaskWrapper().generateM3u8Option(M3U8TaskOption.class);
            mo26611getTaskWrapper().generateTaskOption(HttpTaskOption.class);
            this.mLoader = new M3U8LiveLoader(mo26611getTaskWrapper(), (M3U8Listener) getListener());
        }
        return (M3U8LiveLoader) this.mLoader;
    }

    @Override // com.arialyy.aria.core.loader.AbsNormalLoaderUtil
    /* renamed from: getTaskWrapper */
    public DTaskWrapper mo26611getTaskWrapper() {
        return (DTaskWrapper) super.mo26611getTaskWrapper();
    }
}
