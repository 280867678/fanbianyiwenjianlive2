package com.danikula.videocache.p150c.p151a;

import android.os.Environment;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.danikula.videocache.c.a.b */
/* loaded from: classes2.dex */
public final class C4407b {
    /* renamed from: a */
    public static boolean m55911a() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    /* renamed from: a */
    public static boolean m55908a(String str) {
        File file = new File(str);
        if (!file.isFile() || !file.exists()) {
            return false;
        }
        return file.delete();
    }

    /* renamed from: b */
    public static boolean m55906b(String str) {
        if (!str.endsWith(File.separator)) {
            str = str + File.separator;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            return false;
        }
        File[] listFiles = file.listFiles();
        boolean z = true;
        for (int i = 0; i < listFiles.length; i++) {
            if (listFiles[i].isFile()) {
                z = m55908a(listFiles[i].getAbsolutePath());
                if (!z) {
                    break;
                }
            } else {
                z = m55906b(listFiles[i].getAbsolutePath());
                if (!z) {
                    break;
                }
            }
        }
        if (!z) {
            return false;
        }
        return file.delete();
    }

    /* renamed from: c */
    public static boolean m55905c(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        if (file.isFile()) {
            return m55908a(str);
        }
        return m55906b(str);
    }

    /* renamed from: a */
    public static String m55910a(long j) {
        return new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").format(new Date(j));
    }

    /* renamed from: a */
    public List<File> m55909a(File file) {
        LinkedList linkedList = new LinkedList();
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return linkedList;
        }
        List<File> asList = Arrays.asList(listFiles);
        Collections.sort(asList, new C4409a());
        return asList;
    }

    /* renamed from: a */
    public List<File> m55907a(File[] fileArr) {
        LinkedList linkedList = new LinkedList();
        if (fileArr == null) {
            return linkedList;
        }
        List<File> asList = Arrays.asList(fileArr);
        Collections.sort(asList, new C4409a());
        return asList;
    }

    /* renamed from: com.danikula.videocache.c.a.b$a */
    /* loaded from: classes2.dex */
    private final class C4409a implements Comparator<File> {
        /* renamed from: a */
        private int m55904a(long j, long j2) {
            if (j > j2) {
                return -1;
            }
            return j == j2 ? 0 : 1;
        }

        private C4409a() {
        }

        /* renamed from: a */
        public int compare(File file, File file2) {
            return m55904a(file.lastModified(), file2.lastModified());
        }
    }
}
