package com.lody.virtual.server.notification;

import android.widget.RemoteViews;

/* loaded from: classes2.dex */
public class ReflectionActionCompat {
    public static final int BITMAP = 12;
    public static final int BOOLEAN = 1;
    public static final int BUNDLE = 13;
    public static final int BYTE = 2;
    public static final int CHAR = 8;
    public static final int CHAR_SEQUENCE = 10;
    public static final int COLOR_STATE_LIST = 15;
    public static final int DOUBLE = 7;
    public static final int FLOAT = 6;
    public static final int ICON = 16;
    public static final int INT = 4;
    public static final int INTENT = 14;
    public static final int LONG = 5;
    public static final String ReflectionAction = "ReflectionAction";
    public static Class ReflectionActionClass = null;
    public static final int SHORT = 3;
    public static final int STRING = 9;
    public static final int TAG = 2;
    public static final int URI = 11;

    static {
        try {
            ReflectionActionClass = Class.forName(RemoteViews.class.getName() + "$" + ReflectionAction);
        } catch (ClassNotFoundException unused) {
        }
    }

    public static boolean isInstance(Object obj) {
        Class cls = ReflectionActionClass;
        return cls != null && cls.isInstance(obj);
    }
}
