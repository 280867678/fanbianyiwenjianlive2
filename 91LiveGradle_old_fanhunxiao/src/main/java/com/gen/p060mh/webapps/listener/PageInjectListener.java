package com.gen.p060mh.webapps.listener;

import com.gen.p060mh.webapps.utils.ResourcesLoader;

/* renamed from: com.gen.mh.webapps.listener.PageInjectListener */
public interface PageInjectListener {

    /* renamed from: com.gen.mh.webapps.listener.PageInjectListener$-CC  reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$aem(PageInjectListener pageInjectListener) {
            return false;
        }
    }

    boolean aem();

    String provideDefaultPath();

    ResourcesLoader.ResourceType provideResourceType();
}
