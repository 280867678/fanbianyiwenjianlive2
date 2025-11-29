package com.gen.p060mh.webapps.utils;

import java.io.File;
import java.util.Comparator;

/* renamed from: com.gen.mh.webapps.utils.-$$Lambda$InjectJsContextUtils$_9OXuFXEnUv3gOfkQa8W6ZYsSkk  reason: invalid class name */
/* compiled from: lambda */
public final /* synthetic */ class $$Lambda$InjectJsContextUtils$_9OXuFXEnUv3gOfkQa8W6ZYsSkk implements Comparator {
    public static final /* synthetic */ $$Lambda$InjectJsContextUtils$_9OXuFXEnUv3gOfkQa8W6ZYsSkk INSTANCE = new $$Lambda$InjectJsContextUtils$_9OXuFXEnUv3gOfkQa8W6ZYsSkk();

    private /* synthetic */ $$Lambda$InjectJsContextUtils$_9OXuFXEnUv3gOfkQa8W6ZYsSkk() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ((File) obj).getName().compareTo(((File) obj2).getName());
    }
}
