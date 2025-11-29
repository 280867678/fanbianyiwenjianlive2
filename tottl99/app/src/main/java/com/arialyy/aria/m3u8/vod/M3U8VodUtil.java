package com.arialyy.aria.m3u8.vod;

import com.arialyy.aria.core.download.DTaskWrapper;
import com.arialyy.aria.core.loader.AbsNormalLoader;
import com.arialyy.aria.core.loader.AbsNormalLoaderUtil;
import com.arialyy.aria.core.loader.LoaderStructure;
import com.arialyy.aria.http.HttpTaskOption;
import com.arialyy.aria.m3u8.M3U8InfoTask;
import com.arialyy.aria.m3u8.M3U8Listener;
import com.arialyy.aria.m3u8.M3U8TaskOption;

/* loaded from: classes.dex */
public final class M3U8VodUtil extends AbsNormalLoaderUtil {
    @Override // com.arialyy.aria.core.loader.AbsNormalLoaderUtil
    public LoaderStructure BuildLoaderStructure() {
        LoaderStructure loaderStructure = new LoaderStructure();
        loaderStructure.addComponent(new VodRecordHandler(mo33076getTaskWrapper())).addComponent(new M3U8InfoTask(mo33076getTaskWrapper())).addComponent(new VodStateManager(mo33076getTaskWrapper(), (M3U8Listener) getListener()));
        loaderStructure.accept(mo33072getLoader());
        return loaderStructure;
    }

    @Override // com.arialyy.aria.core.loader.AbsNormalLoaderUtil
    /* renamed from: getLoader */
    public AbsNormalLoader mo33072getLoader() {
        if (this.mLoader == null) {
            mo33076getTaskWrapper().generateM3u8Option(M3U8TaskOption.class);
            mo33076getTaskWrapper().generateTaskOption(HttpTaskOption.class);
            this.mLoader = new M3U8VodLoader(mo33076getTaskWrapper(), (M3U8Listener) getListener());
        }
        return this.mLoader;
    }

    @Override // com.arialyy.aria.core.loader.AbsNormalLoaderUtil
    /* renamed from: getTaskWrapper */
    public DTaskWrapper mo33076getTaskWrapper() {
        return (DTaskWrapper) super.mo33076getTaskWrapper();
    }
}
