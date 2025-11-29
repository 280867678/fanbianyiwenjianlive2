package com.kuaishou.weapon.p0;

import android.content.Context;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.kuaishou.weapon.p0.ʻˉ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0070 {

    /* renamed from: com.kuaishou.weapon.p0.ʻˉ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public static class C0071 implements FileFilter {

        /* renamed from: ʻ  reason: contains not printable characters */
        public final /* synthetic */ String f18;

        public C0071(String str) {
            this.f18 = str;
        }

        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            return file.isDirectory() || file.getName().toLowerCase().contains(this.f18);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001c, code lost:
        r0.add(r3);
     */
    /* renamed from: ʻ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<File> m1471(File file, String str, int i) {
        ArrayList arrayList = new ArrayList();
        try {
            File[] listFiles = file.listFiles(new C0071(str));
            if (listFiles != null) {
                int length = listFiles.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    File file2 = listFiles[i2];
                    if (file2.isFile()) {
                        break;
                    }
                    int i3 = i + 1;
                    arrayList.addAll(m1471(file2, str, i));
                    i2++;
                    i = i3;
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static void m1472(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static boolean m1473(Context context, String str) {
        return m1471(context.getFilesDir(), str, 0).size() > 0;
    }
}
