package com.gg.ssp.video.videoview.a;

import com.gg.ssp.video.videoview.e.a;
import java.lang.reflect.Constructor;

/* compiled from: PlayerLoader */
public class d {
    public static a a(int i) {
        try {
            Object b = b(i);
            if (b instanceof a) {
                return (a) b;
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Object b(int i) {
        Constructor a;
        try {
            Class a2 = a(b.b(i).b());
            if (a2 == null || (a = a(a2)) == null) {
                return null;
            }
            return a.newInstance(new Object[0]);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static Constructor a(Class cls) {
        try {
            return cls.getConstructor(new Class[0]);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static Class a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
