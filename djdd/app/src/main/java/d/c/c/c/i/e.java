package d.c.c.c.i;

import a.b.a.h0;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.duoduo.util.t;
import d.c.c.c.c.b;
import d.c.c.c.e.c;
import d.c.c.c.f;
import d.c.c.c.m.d;
import d.c.c.c.m.h;
import d.c.c.c.m.j;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import org.json.JSONObject;

/* compiled from: CrashFileCollector.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private Context f7603a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CrashFileCollector.java */
    /* loaded from: classes.dex */
    public class a implements FilenameFilter {
        a() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str != null && str.endsWith(".npth");
        }
    }

    public e(Context context) {
        this.f7603a = context;
    }

    private void b() {
        File[] a2 = a(h.a(this.f7603a), ".npth");
        if (a2 != null) {
            Arrays.sort(a2, Collections.reverseOrder());
            for (int i2 = 0; i2 < a2.length && i2 < 50; i2++) {
                File file = a2[i2];
                try {
                    if (b.a().a(file.getAbsolutePath())) {
                        d.a(file);
                    } else {
                        c c2 = d.c(file.getAbsolutePath());
                        if (!(c2 == null || c2.b() == null)) {
                            JSONObject b2 = c2.b();
                            a(file.getName(), b2);
                            c2.b().put("upload_scene", "launch_scan");
                            if (com.bytedance.tea.crash.upload.b.a(c2.a(), b2.toString(), c2.c()).a() && !d.a(file)) {
                                b.a().a(d.c.c.c.c.a.a.a(file.getAbsolutePath()));
                            }
                        }
                    }
                } catch (Exception e2) {
                    j.b(e2);
                }
            }
        }
    }

    public void a(boolean z) {
        a();
        if (z) {
            b();
        }
    }

    private void a() {
        try {
            SharedPreferences sharedPreferences = this.f7603a.getSharedPreferences("npth", 0);
            long j2 = sharedPreferences.getLong("history_time", -1L);
            if (j2 < 0) {
                sharedPreferences.edit().putLong("history_time", System.currentTimeMillis()).apply();
            } else if (System.currentTimeMillis() - j2 > t.T_MS_DAY) {
                d.a(h.b(this.f7603a));
                sharedPreferences.edit().putLong("history_time", System.currentTimeMillis()).apply();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private f a(String str, JSONObject jSONObject) {
        if (jSONObject == null && TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("launch_")) {
            return f.LAUNCH;
        }
        if (str.startsWith("anr_")) {
            return f.ANR;
        }
        if (str.startsWith("java_")) {
            if (jSONObject.optInt("is_dart") == 1) {
                return f.DART;
            }
            if (jSONObject.optInt("isJava") == 1) {
                return f.JAVA;
            }
        }
        return null;
    }

    @h0
    private File[] a(File file, String str) {
        if (!file.exists()) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return file.listFiles();
        }
        return file.listFiles(new a());
    }
}
