package cn.jiguang.common.app.helper;

import android.os.Build;
import cn.jiguang.common.app.entity.Cgroup;
import cn.jiguang.common.app.entity.ControlGroup;
import cn.jiguang.common.app.entity.Stat;
import cn.jiguang.common.app.entity.Status;
import java.io.File;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class AndroidAppProcess extends AndroidProcess {

    /* renamed from: e */
    private static final boolean f6052e = new File("/dev/cpuctl/tasks").exists();

    /* renamed from: f */
    private static final Pattern f6053f = Pattern.compile("^([A-Za-z]{1}[A-Za-z0-9_]*[\\.|:])*[A-Za-z][A-Za-z0-9_]*$");

    /* renamed from: a */
    public final boolean f6054a;

    /* renamed from: b */
    public final int f6055b;

    /* renamed from: cn.jiguang.common.app.helper.AndroidAppProcess$a */
    /* loaded from: classes.dex */
    public static final class C1164a extends Exception {
        public C1164a(int i) {
            super(String.format("The process %d does not belong to any application", Integer.valueOf(i)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidAppProcess(int i) {
        super(i);
        boolean z;
        int i2;
        int i3;
        Status status;
        String str;
        if (this.f6056c == null || !f6053f.matcher(this.f6056c).matches() || !new File("/data/data", m19658a()).exists()) {
            throw new C1164a(i);
        }
        if (f6052e) {
            Cgroup b = m19655b();
            ControlGroup a = b.m19699a("cpuacct");
            ControlGroup a2 = b.m19699a("cpu");
            try {
                if (Build.VERSION.SDK_INT >= 21) {
                    if (a2 == null || a == null || !a.f6010c.contains("pid_")) {
                        throw new C1164a(i);
                    }
                    int i4 = !a2.f6010c.contains("bg_non_interactive");
                    str = a.f6010c.split("/")[1].replace("uid_", "");
                    i = i4;
                } else if (a2 == null || a == null || !a2.f6010c.contains("apps")) {
                    throw new C1164a(i);
                } else {
                    int i5 = !a2.f6010c.contains("bg_non_interactive");
                    str = a.f6010c.substring(a.f6010c.lastIndexOf("/") + 1);
                    i = i5;
                }
                i2 = Integer.parseInt(str);
                z = i;
            } catch (Throwable unused) {
                status = m19650g();
                i3 = i;
            }
            this.f6054a = z;
            this.f6055b = i2;
        }
        Stat f = m19651f();
        status = m19650g();
        i3 = f.m19678m() == 0 ? 1 : 0;
        i2 = status.m19675a();
        z = i3;
        this.f6054a = z;
        this.f6055b = i2;
    }

    /* renamed from: a */
    public String m19658a() {
        return this.f6056c.split(":")[0];
    }
}
