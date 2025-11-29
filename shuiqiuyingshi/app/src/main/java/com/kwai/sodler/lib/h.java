package com.kwai.sodler.lib;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.utils.o;
import com.kwad.sdk.utils.z;
import com.kwai.sodler.lib.ext.PluginError;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public class h extends g {
    public h(String str) {
        super(str);
    }

    private File a(File file) {
        File file2 = new File(file.getParentFile(), this.c.d());
        o.i(file2);
        return file2;
    }

    private Set<File> a(Context context, File file, File file2) {
        String[] list;
        new StringBuilder("Install plugin so libs, destDir = ").append(file2);
        HashSet hashSet = new HashSet();
        if (file2.exists() && (list = file2.list()) != null && list.length > 0) {
            for (String str : list) {
                hashSet.add(new File(file2.getAbsolutePath() + File.separator + str));
            }
            return hashSet;
        }
        File file3 = new File(file2.getParentFile(), this.c.e());
        o.i(file3);
        for (String str2 : com.kwai.sodler.lib.d.c.a(file, file3)) {
            new StringBuilder("extractSoLib, soName = ").append(str2);
            File a2 = com.kwai.sodler.lib.d.c.a(file3, str2, file2);
            if (a2 != null) {
                hashSet.add(a2);
            }
        }
        o.d(file3);
        return hashSet;
    }

    private void a(Set<File> set) {
        if (this.f == null || this.f.i.size() <= 0 || set == null) {
            return;
        }
        HashMap<String, String> hashMap = this.f.i;
        for (File file : set) {
            String a2 = z.a(file);
            String str = hashMap.get(file.getName());
            if (str != null && !TextUtils.equals(a2, str)) {
                b(set);
                throw new PluginError.LoadError(new Exception(file.getName() + " Md5 check error,find " + a2 + ",except " + str), 4008);
            }
        }
    }

    private static void b(Set<File> set) {
        for (File file : set) {
            o.d(file);
        }
    }

    @Override // com.kwai.sodler.lib.g, com.kwai.sodler.lib.a.a
    public void a(Context context, String str) {
        super.a(context, str);
        File file = new File(str);
        try {
            this.f3969a = a(file);
            try {
                try {
                    a(a(context, file, this.f3969a));
                    ClassLoader classLoader = (this.f == null || this.f.l == null) ? getClass().getClassLoader() : this.f.l;
                    synchronized (Runtime.getRuntime()) {
                        com.kwai.sodler.lib.ext.d.a(classLoader, this.f3969a);
                    }
                } catch (PluginError.LoadError e) {
                    o.d(file);
                    throw e;
                }
            } catch (IOException e2) {
                throw new PluginError.LoadError(e2, 4004);
            }
        } catch (IOException e3) {
            throw new PluginError.LoadError(e3, 4003);
        }
    }
}
