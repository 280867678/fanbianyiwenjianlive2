package com.kwai.filedownloader.e;

import android.content.Context;
import com.kwai.filedownloader.exception.PathConflictException;
import com.kwai.filedownloader.y;
import java.io.File;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static Context f3884a;

    /* loaded from: classes6.dex */
    public interface a {
        int a(long j);
    }

    /* loaded from: classes6.dex */
    public interface b {
        com.kwai.filedownloader.kwai.b a(String str);
    }

    /* renamed from: com.kwai.filedownloader.e.c$c  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public interface AbstractC0332c {
        com.kwai.filedownloader.a.a a();
    }

    /* loaded from: classes6.dex */
    public interface d {
        int a(String str, String str2, boolean z);

        int b(String str, String str2, boolean z);
    }

    /* loaded from: classes6.dex */
    public interface e {
        com.kwai.filedownloader.d.a a(File file);
    }

    public static Context a() {
        return f3884a;
    }

    public static void a(Context context) {
        f3884a = context;
    }

    public static boolean a(int i, long j, String str, String str2, y yVar) {
        int a2;
        if (str2 == null || str == null || (a2 = yVar.a(str, i)) == 0) {
            return false;
        }
        com.kwai.filedownloader.message.e.a().a(com.kwai.filedownloader.message.f.a(i, j, new PathConflictException(a2, str, str2)));
        return true;
    }

    public static boolean a(int i, com.kwai.filedownloader.c.c cVar, y yVar, boolean z) {
        if (yVar.a(cVar)) {
            com.kwai.filedownloader.message.e.a().a(com.kwai.filedownloader.message.f.a(i, cVar.g(), cVar.h(), z));
            return true;
        }
        return false;
    }

    public static boolean a(int i, String str, boolean z, boolean z2) {
        if (!z && str != null) {
            File file = new File(str);
            if (file.exists()) {
                com.kwai.filedownloader.message.e.a().a(com.kwai.filedownloader.message.f.a(i, file, z2));
                return true;
            }
        }
        return false;
    }
}
