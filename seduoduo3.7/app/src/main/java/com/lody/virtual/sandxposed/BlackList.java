package com.lody.virtual.sandxposed;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes2.dex */
public class BlackList {
    public static Set<String> packageList = new HashSet();
    public static Set<String> processList = new HashSet();

    public static boolean canNotInject(String str, String str2) {
        if (packageList.contains(str) || processList.contains(str2)) {
        }
        return false;
    }
}
