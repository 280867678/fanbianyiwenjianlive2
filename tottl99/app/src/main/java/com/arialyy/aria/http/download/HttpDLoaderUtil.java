package com.arialyy.aria.http.download;

import com.arialyy.aria.core.download.DTaskWrapper;
import com.arialyy.aria.core.loader.AbsNormalLoader;
import com.arialyy.aria.core.loader.AbsNormalLoaderUtil;
import com.arialyy.aria.core.loader.LoaderStructure;
import com.arialyy.aria.core.loader.NormalLoader;
import com.arialyy.aria.core.loader.NormalTTBuilder;
import com.arialyy.aria.core.loader.NormalThreadStateManager;
import com.arialyy.aria.http.HttpRecordHandler;
import com.arialyy.aria.http.HttpTaskOption;

/* loaded from: classes.dex */
public final class HttpDLoaderUtil extends AbsNormalLoaderUtil {
    @Override // com.arialyy.aria.core.loader.AbsNormalLoaderUtil
    public LoaderStructure BuildLoaderStructure() {
        LoaderStructure loaderStructure = new LoaderStructure();
        loaderStructure.addComponent(new HttpRecordHandler(mo33076getTaskWrapper())).addComponent(new NormalThreadStateManager(getListener())).addComponent(new HttpDFileInfoTask((DTaskWrapper) mo33076getTaskWrapper())).addComponent(new NormalTTBuilder(mo33076getTaskWrapper(), new HttpDTTBuilderAdapter()));
        loaderStructure.accept(mo33072getLoader());
        return loaderStructure;
    }

    @Override // com.arialyy.aria.core.loader.AbsNormalLoaderUtil
    /* renamed from: getLoader */
    public AbsNormalLoader mo33072getLoader() {
        if (this.mLoader == null) {
            mo33076getTaskWrapper().generateTaskOption(HttpTaskOption.class);
            this.mLoader = new NormalLoader(mo33076getTaskWrapper(), getListener());
        }
        return this.mLoader;
    }
}
