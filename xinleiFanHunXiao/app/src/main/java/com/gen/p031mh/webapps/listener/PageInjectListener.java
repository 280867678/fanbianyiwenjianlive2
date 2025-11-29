package com.gen.p031mh.webapps.listener;

import com.gen.p031mh.webapps.utils.ResourcesLoader;

/* renamed from: com.gen.mh.webapps.listener.PageInjectListener */
/* loaded from: classes6.dex */
public interface PageInjectListener {

    /* renamed from: com.gen.mh.webapps.listener.PageInjectListener$-CC  reason: invalid class name */
    /* loaded from: classes6.dex */
    public final /* synthetic */ class CC {
        public static boolean $default$aem(PageInjectListener pageInjectListener) {
            return false;
        }
    }

    boolean aem();

    String provideDefaultPath();

    ResourcesLoader.ResourceType provideResourceType();
}
