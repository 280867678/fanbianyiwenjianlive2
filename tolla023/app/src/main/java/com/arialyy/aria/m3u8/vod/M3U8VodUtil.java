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
        loaderStructure.addComponent(new VodRecordHandler(mo27646getTaskWrapper())).addComponent(new M3U8InfoTask(mo27646getTaskWrapper())).addComponent(new VodStateManager(mo27646getTaskWrapper(), (M3U8Listener) getListener()));
        loaderStructure.accept(mo27642getLoader());
        return loaderStructure;
    }

    @Override // com.arialyy.aria.core.loader.AbsNormalLoaderUtil
    /* renamed from: getLoader */
    public AbsNormalLoader mo27642getLoader() {
        if (this.mLoader == null) {
            mo27646getTaskWrapper().generateM3u8Option(M3U8TaskOption.class);
            mo27646getTaskWrapper().generateTaskOption(HttpTaskOption.class);
            this.mLoader = new M3U8VodLoader(mo27646getTaskWrapper(), (M3U8Listener) getListener());
        }
        return this.mLoader;
    }

    @Override // com.arialyy.aria.core.loader.AbsNormalLoaderUtil
    /* renamed from: getTaskWrapper */
    public DTaskWrapper mo27646getTaskWrapper() {
        return (DTaskWrapper) super.mo27646getTaskWrapper();
    }
}
