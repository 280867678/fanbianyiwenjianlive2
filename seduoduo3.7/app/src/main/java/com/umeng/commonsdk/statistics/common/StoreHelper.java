package com.umeng.commonsdk.statistics.common;

import java.io.File;
import java.io.FilenameFilter;

/* renamed from: com.umeng.commonsdk.statistics.common.d */
/* loaded from: classes2.dex */
public final class StoreHelper {

    /* compiled from: StoreHelper.java */
    /* renamed from: com.umeng.commonsdk.statistics.common.d$a */
    /* loaded from: classes2.dex */
    public static class C5062a {

        /* compiled from: StoreHelper.java */
        /* renamed from: com.umeng.commonsdk.statistics.common.d$a$1 */
        /* loaded from: classes2.dex */
        public class C50631 implements FilenameFilter {
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return str.startsWith("um");
            }
        }
    }

    /* compiled from: StoreHelper.java */
    /* renamed from: com.umeng.commonsdk.statistics.common.d$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5064b {
    }
}
