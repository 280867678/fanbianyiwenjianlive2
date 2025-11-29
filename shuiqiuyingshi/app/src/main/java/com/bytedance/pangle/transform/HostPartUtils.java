package com.bytedance.pangle.transform;

import androidx.fragment.app.FragmentActivity;

/* loaded from: classes7.dex */
public class HostPartUtils {
    private Class fragmentActivityClazz;

    /* loaded from: classes7.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final HostPartUtils f1017a = new HostPartUtils();

        static {
            System.out.println("HostPartUtils SingletonHolder");
        }
    }

    public HostPartUtils() {
        try {
            this.fragmentActivityClazz = FragmentActivity.class;
        } catch (Throwable unused) {
        }
    }

    public static final Class getFragmentActivityClass() {
        System.out.println("HostPartUtils getFragmentActivityClass");
        return a.f1017a.fragmentActivityClazz;
    }

    public static FragmentActivity getFragmentActivity(Object obj, String str) {
        return (FragmentActivity) ZeusTransformUtils._getActivity(obj, str);
    }
}
