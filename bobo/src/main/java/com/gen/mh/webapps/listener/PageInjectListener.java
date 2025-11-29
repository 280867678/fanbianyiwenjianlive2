package com.gen.mh.webapps.listener;

import com.gen.mh.webapps.utils.ResourcesLoader;

public interface PageInjectListener {
    String provideDefaultPath();

    ResourcesLoader.ResourceType provideResourceType();
}
