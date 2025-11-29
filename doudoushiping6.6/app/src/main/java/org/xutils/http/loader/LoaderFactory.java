package org.xutils.http.loader;

import java.io.File;
import java.lang.reflect.Type;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xutils.http.RequestParams;

/* loaded from: classes.dex */
public final class LoaderFactory {

    /* renamed from: a */
    private static final HashMap<Type, Loader> f66982a = new HashMap<>();

    private LoaderFactory() {
    }

    static {
        f66982a.put(JSONObject.class, new C21603e());
        f66982a.put(JSONArray.class, new C21602d());
        f66982a.put(String.class, new C21605g());
        f66982a.put(File.class, new FileLoader());
        f66982a.put(byte[].class, new C21600b());
        C21599a aVar = new C21599a();
        f66982a.put(Boolean.TYPE, aVar);
        f66982a.put(Boolean.class, aVar);
        C21601c cVar = new C21601c();
        f66982a.put(Integer.TYPE, cVar);
        f66982a.put(Integer.class, cVar);
    }

    public static Loader<?> getLoader(Type type, RequestParams requestParams) {
        Loader<?> loader;
        Loader loader2 = f66982a.get(type);
        if (loader2 == null) {
            loader = new C21604f(type);
        } else {
            loader = loader2.newInstance();
        }
        loader.setParams(requestParams);
        return loader;
    }

    public static <T> void registerLoader(Type type, Loader<T> loader) {
        f66982a.put(type, loader);
    }
}
