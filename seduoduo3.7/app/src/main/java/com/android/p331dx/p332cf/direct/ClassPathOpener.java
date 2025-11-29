package com.android.p331dx.p332cf.direct;

import java.io.File;
import java.util.Comparator;
import java.util.zip.ZipEntry;

/* renamed from: com.android.dx.cf.direct.ClassPathOpener */
/* loaded from: classes.dex */
public class ClassPathOpener {

    /* renamed from: a */
    public static final FileNameFilter f9448a = new FileNameFilter() { // from class: com.android.dx.cf.direct.ClassPathOpener.1
    };

    /* renamed from: com.android.dx.cf.direct.ClassPathOpener$2 */
    /* loaded from: classes.dex */
    public class C27082 implements Comparator<File> {
        /* renamed from: a */
        public int compare(File file, File file2) {
            return ClassPathOpener.m34732b(file.getName(), file2.getName());
        }
    }

    /* renamed from: com.android.dx.cf.direct.ClassPathOpener$3 */
    /* loaded from: classes.dex */
    public class C27093 implements Comparator<ZipEntry> {
        /* renamed from: a */
        public int compare(ZipEntry zipEntry, ZipEntry zipEntry2) {
            return ClassPathOpener.m34732b(zipEntry.getName(), zipEntry2.getName());
        }
    }

    /* renamed from: com.android.dx.cf.direct.ClassPathOpener$Consumer */
    /* loaded from: classes.dex */
    public interface Consumer {
    }

    /* renamed from: com.android.dx.cf.direct.ClassPathOpener$FileNameFilter */
    /* loaded from: classes.dex */
    public interface FileNameFilter {
    }

    /* renamed from: b */
    public static int m34732b(String str, String str2) {
        return str.replace('$', '0').replace("package-info", "").compareTo(str2.replace('$', '0').replace("package-info", ""));
    }
}
