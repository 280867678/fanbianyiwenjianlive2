package cn.jiguang.p121k;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import cn.jiguang.common.app.entity.C1160a;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* renamed from: cn.jiguang.k.b */
/* loaded from: classes.dex */
public class C1212b extends C1211a {
    /* renamed from: a */
    private long m19278a(Context context, String str, HashMap<String, List<String>> hashMap, HashMap<String, C1160a> hashMap2) {
        long b = m19276b(m19277a(str));
        List<String> list = hashMap.get(str);
        if (list != null && list.size() > 0) {
            for (String str2 : list) {
                long b2 = m19276b(m19279a(context, str2));
                if (b2 > 0) {
                    b = Math.max(b, b2);
                }
            }
        }
        C1160a aVar = hashMap2.get(str);
        if (aVar != null && aVar.f6016d.size() > 0) {
            b = Math.max(b, aVar.f6016d.get(0).longValue());
        }
        return Math.max(b, 0L);
    }

    /* renamed from: a */
    private String m19279a(Context context, String str) {
        if (Build.VERSION.SDK_INT < 29 || context.getApplicationInfo().targetSdkVersion < 29) {
            return Environment.getExternalStoragePublicDirectory(str).getAbsolutePath();
        }
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            do {
                externalFilesDir = ((File) Objects.requireNonNull(externalFilesDir)).getParentFile();
            } while (((File) Objects.requireNonNull(externalFilesDir)).getAbsolutePath().contains("/Android"));
            String absolutePath = ((File) Objects.requireNonNull(externalFilesDir)).getAbsolutePath();
            return absolutePath + File.separator + str;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private String m19277a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "Android" + File.separator + "data" + File.separator + str;
        return !new File(str2).exists() ? "" : str2;
    }

    /* renamed from: b */
    private long m19276b(String str) {
        File[] listFiles;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        File file = new File(str);
        if (!file.exists()) {
            Log.d("CollectByFileModifyDate", "file is not exists, path: " + str);
            return 0L;
        }
        long max = Math.max(file.lastModified(), 0L);
        if (!(!file.isDirectory() || (listFiles = file.listFiles()) == null || listFiles.length == 0)) {
            for (File file2 : listFiles) {
                max = Math.max(m19276b(file2.getAbsolutePath()), max);
            }
        }
        return max;
    }

    @Override // cn.jiguang.p121k.C1211a
    @TargetApi(16)
    /* renamed from: a */
    public HashMap<String, C1160a> mo19271a(Context context, List<String> list) {
        C1160a aVar;
        HashMap<String, C1160a> hashMap = new HashMap<>();
        if (C1232d.m19125a(context, "android.permission.READ_EXTERNAL_STORAGE") || C1232d.m19125a(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            C0972a.m20678b("CollectByFileModifyDate", "start collect active data by file modify date, package size: " + list.size());
            HashMap<String, List<String>> a = C1215e.m19264a(C1215e.m19259b(context));
            boolean z = list != null && !list.isEmpty();
            if (z || !a.isEmpty()) {
                if (!z) {
                    list = new ArrayList<>(a.keySet());
                }
                for (String str : list) {
                    long a2 = m19278a(context, str, a, hashMap);
                    if (a2 > 0 && (!hashMap.containsKey(str) || (aVar = hashMap.get(str)) == null || aVar.f6016d.isEmpty() || aVar.f6016d.get(0).longValue() < a2)) {
                        C1160a aVar2 = new C1160a();
                        aVar2.f6013a = str;
                        aVar2.f6016d.add(Long.valueOf(a2));
                        hashMap.put(str, aVar2);
                    }
                }
                C0972a.m20678b("CollectByFileModifyDate", "collect active data by file completed, appActive size: " + hashMap.size());
                return hashMap;
            }
            C0972a.m20675e("CollectByFileModifyDate", "Exception pkgName lst and folder map are empty.");
            return hashMap;
        }
        C0972a.m20678b("CollectByFileModifyDate", "no file read permission give up folder active collect");
        return hashMap;
    }
}
