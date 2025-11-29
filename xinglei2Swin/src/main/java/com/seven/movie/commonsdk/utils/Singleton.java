package com.seven.movie.commonsdk.utils;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class Singleton<T> {
    private static final ConcurrentMap<Class, Object> INSTANCES_MAP = new ConcurrentHashMap();

    private Singleton() {
    }

    public static <T> T getSingleton(Class<T> cls) {
        T t = INSTANCES_MAP.get(cls);
        if (t == null) {
            try {
                synchronized (INSTANCES_MAP) {
                    t = cls.newInstance();
                    INSTANCES_MAP.put(cls, t);
                }
            } catch (Class<T> cls2) {
                cls2.printStackTrace();
            } catch (Class<T> cls22) {
                cls22.printStackTrace();
            }
        }
        return t;
    }

    public static <T> void removeSingleton(Class<T> cls) {
        INSTANCES_MAP.remove(cls);
    }
}
