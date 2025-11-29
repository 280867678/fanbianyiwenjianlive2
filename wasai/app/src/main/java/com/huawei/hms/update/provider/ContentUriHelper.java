package com.huawei.hms.update.provider;

import android.content.Context;
import android.net.Uri;
import com.huawei.hms.p331i.Checker;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.File;
import java.io.IOException;

/* renamed from: com.huawei.hms.update.provider.a */
/* loaded from: classes.dex */
class ContentUriHelper {

    /* renamed from: a */
    private Context f16393a;

    /* renamed from: b */
    private String f16394b;

    /* renamed from: a */
    private static String m7808a(File file) {
        if (file == null) {
            return null;
        }
        try {
            return file.getCanonicalPath();
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: b */
    private static File m7805b(File file) {
        if (file == null) {
            return null;
        }
        try {
            return file.getCanonicalFile();
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m7810a(Context context) {
        if (this.f16393a == null) {
            Checker.m8318a(context, "context must not be null.");
            this.f16393a = context;
        }
    }

    /* renamed from: a */
    public File m7806a(String str) {
        String a = m7811a();
        if (a == null) {
            return null;
        }
        return m7805b(new File(a, str));
    }

    /* renamed from: a */
    private String m7811a() {
        String str;
        Context context = (Context) Checker.m8317b(this.f16393a, "mContext is null, call setContext first.");
        synchronized (this) {
            if (this.f16394b == null) {
                if (context.getExternalCacheDir() != null) {
                    this.f16394b = m7808a(context.getExternalCacheDir());
                } else {
                    this.f16394b = m7808a(context.getFilesDir());
                }
            }
            str = this.f16394b;
        }
        return str;
    }

    /* renamed from: a */
    public Uri m7807a(File file, String str) {
        String b;
        String a = m7808a(file);
        if (a == null || (b = m7804b(a)) == null) {
            return null;
        }
        return new Uri.Builder().scheme("content").authority(str).encodedPath(b).build();
    }

    /* renamed from: b */
    private String m7804b(String str) {
        int i;
        String a = m7811a();
        if (a == null || !str.startsWith(a)) {
            return null;
        }
        if (a.endsWith("/")) {
            i = a.length();
        } else {
            i = a.length() + 1;
        }
        return Uri.encode("ContentUriHelper") + IOUtils.DIR_SEPARATOR_UNIX + str.substring(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public File m7809a(Uri uri) {
        String c;
        String encodedPath = uri.getEncodedPath();
        if (encodedPath == null || (c = m7803c(encodedPath)) == null) {
            return null;
        }
        return m7805b(new File(c));
    }

    /* renamed from: c */
    private String m7803c(String str) {
        int indexOf;
        String a;
        String a2 = m7811a();
        if (a2 != null && (indexOf = str.indexOf(47, 1)) >= 0 && "ContentUriHelper".equals(Uri.decode(str.substring(1, indexOf))) && (a = m7808a(new File(a2, Uri.decode(str.substring(indexOf + 1))))) != null && a.startsWith(a2)) {
            return a;
        }
        return null;
    }
}
