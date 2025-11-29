package com;

import android.net.Uri;
import com.fasterxml.jackson.core.C4781d;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ۢۖۢۢۖۖۢۢۖۖۢۖۢۖۢۖۢۢۖۖۖۖۖۢۢۖۢۢۖۢ */
/* renamed from: com.d */
/* loaded from: classes6.dex */
public class C4321d implements AbstractC3800c {

    /* renamed from: a */
    public final String f12621a;

    /* renamed from: b */
    public final HashMap<String, File> f12622b = new HashMap<>();

    public C4321d(String str) {
        this.f12621a = str;
    }

    @Override // com.AbstractC3800c
    /* renamed from: a */
    public Uri mo56238a(File file) {
        try {
            String canonicalPath = file.getCanonicalPath();
            Map.Entry<String, File> entry = null;
            for (Map.Entry<String, File> entry2 : this.f12622b.entrySet()) {
                String path = entry2.getValue().getPath();
                if (canonicalPath.startsWith(path) && (entry == null || path.length() > entry.getValue().getPath().length())) {
                    entry = entry2;
                }
            }
            if (entry != null) {
                String path2 = entry.getValue().getPath();
                boolean endsWith = path2.endsWith("/");
                int length = path2.length();
                if (!endsWith) {
                    length++;
                }
                String substring = canonicalPath.substring(length);
                return new Uri.Builder().scheme(C16398a.f51310e).authority(this.f12621a).encodedPath(Uri.encode(entry.getKey()) + C4781d.f14060a + Uri.encode(substring, "/")).build();
            }
            throw new IllegalArgumentException(C7565hQ.m44560a("Failed to find configured root that contains ", canonicalPath));
        } catch (IOException unused) {
            throw new IllegalArgumentException("Failed to resolve canonical path for " + file);
        }
    }

    @Override // com.AbstractC3800c
    /* renamed from: a */
    public File mo56239a(Uri uri) {
        String encodedPath = uri.getEncodedPath();
        int indexOf = encodedPath.indexOf(47, 1);
        String decode = Uri.decode(encodedPath.substring(1, indexOf));
        String decode2 = Uri.decode(encodedPath.substring(indexOf + 1));
        File file = this.f12622b.get(decode);
        if (file != null) {
            File file2 = new File(file, decode2);
            try {
                File canonicalFile = file2.getCanonicalFile();
                if (canonicalFile.getPath().startsWith(file.getPath())) {
                    return canonicalFile;
                }
                throw new SecurityException("Resolved path jumped beyond configured root");
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file2);
            }
        } else {
            throw new IllegalArgumentException("Unable to find configured root for " + uri);
        }
    }
}
