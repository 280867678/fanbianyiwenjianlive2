package com.gen.mh.webapps.listener;

import com.gen.mh.webapps.utils.ResourcesLoader;

/* loaded from: classes.dex */
public interface PageInjectListener {

    /* renamed from: com.gen.mh.webapps.listener.PageInjectListener$-CC  reason: invalid class name */
    /* loaded from: classes.dex */
    public final /* synthetic */ class CC {
        public static boolean $default$aem(PageInjectListener pageInjectListener) {
            return false;
        }
    }

    boolean aem();

    String provideDefaultPath();

    ResourcesLoader.ResourceType provideResourceType();
}
