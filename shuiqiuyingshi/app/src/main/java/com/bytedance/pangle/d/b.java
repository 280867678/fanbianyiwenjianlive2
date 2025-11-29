package com.bytedance.pangle.d;

import com.bytedance.pangle.util.MethodUtils;

/* loaded from: classes7.dex */
public final class b {

    /* loaded from: classes7.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static int f892a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static int f893b = 1;
        public static int c = 3;
    }

    public static String a() {
        try {
            return (String) MethodUtils.invokeStaticMethod(Class.forName("dalvik.system.VMRuntime"), "getCurrentInstructionSet", new Object[0]);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
