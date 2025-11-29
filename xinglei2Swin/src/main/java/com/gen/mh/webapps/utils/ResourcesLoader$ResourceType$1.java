package com.gen.mh.webapps.utils;

import com.gen.mh.webapps.utils.ResourcesLoader.ListHandler;
import com.gen.mh.webapps.utils.ResourcesLoader.ResourceType;
import java.io.File;
import java.util.ArrayList;

class ResourcesLoader$ResourceType$1 implements ListHandler {
    final /* synthetic */ ResourceType this$1;
    final /* synthetic */ ArrayList val$jsFiles;

    ResourcesLoader$ResourceType$1(ResourceType resourceType, ArrayList arrayList) {
        this.this$1 = resourceType;
        this.val$jsFiles = arrayList;
    }

    public void onList(File file, boolean z) {
        if (z) {
            this.val$jsFiles.add(file);
        }
    }
}
