package com.seven.movie.commonsdk.utils;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes10.dex */
public class Singleton<T> {
    private static final ConcurrentMap<Class, Object> INSTANCES_MAP = new ConcurrentHashMap();

    private Singleton() {
    }

    public static <T> T getSingleton(Class<T> cls) {
        T t = (T) INSTANCES_MAP.get(cls);
        if (t == null) {
            try {
                synchronized (INSTANCES_MAP) {
                    t = cls.newInstance();
                    INSTANCES_MAP.put(cls, t);
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InstantiationException e2) {
                e2.printStackTrace();
            }
        }
        return t;
    }

    public static <T> void removeSingleton(Class<T> cls) {
        INSTANCES_MAP.remove(cls);
    }
}
