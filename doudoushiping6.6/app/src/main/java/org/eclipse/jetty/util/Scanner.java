package org.eclipse.jetty.util;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.eclipse.jetty.util.p573b.AbstractC20884a;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* loaded from: classes.dex */
public class Scanner extends AbstractC20884a {

    /* renamed from: a */
    private static final AbstractC20904e f64964a = C20902d.m3444a(Scanner.class);

    /* renamed from: b */
    private static int f64965b = 0;

    /* renamed from: c */
    private int f64966c;

    /* renamed from: h */
    private FilenameFilter f64971h;

    /* renamed from: m */
    private Timer f64976m;

    /* renamed from: n */
    private TimerTask f64977n;

    /* renamed from: d */
    private int f64967d = 0;

    /* renamed from: e */
    private final List<AbstractC20851c> f64968e = new ArrayList();

    /* renamed from: f */
    private final Map<String, C20854f> f64969f = new HashMap();

    /* renamed from: g */
    private final Map<String, C20854f> f64970g = new HashMap();

    /* renamed from: i */
    private final List<File> f64972i = new ArrayList();

    /* renamed from: j */
    private volatile boolean f64973j = false;

    /* renamed from: k */
    private boolean f64974k = true;

    /* renamed from: l */
    private boolean f64975l = true;

    /* renamed from: o */
    private int f64978o = 0;

    /* renamed from: p */
    private final Map<String, Notification> f64979p = new HashMap();

    /* loaded from: classes.dex */
    public enum Notification {
        ADDED,
        CHANGED,
        REMOVED
    }

    /* renamed from: org.eclipse.jetty.util.Scanner$a */
    /* loaded from: classes.dex */
    public interface AbstractC20849a extends AbstractC20851c {
        /* renamed from: a */
        void mo3619a(List<String> list) throws Exception;
    }

    /* renamed from: org.eclipse.jetty.util.Scanner$b */
    /* loaded from: classes.dex */
    public interface AbstractC20850b extends AbstractC20851c {
        /* renamed from: a */
        void m3618a(String str) throws Exception;

        /* renamed from: b */
        void m3617b(String str) throws Exception;

        /* renamed from: c */
        void m3616c(String str) throws Exception;
    }

    /* renamed from: org.eclipse.jetty.util.Scanner$c */
    /* loaded from: classes.dex */
    public interface AbstractC20851c {
    }

    /* renamed from: org.eclipse.jetty.util.Scanner$d */
    /* loaded from: classes.dex */
    public interface AbstractC20852d extends AbstractC20851c {
        /* renamed from: a */
        void m3615a(int i) throws Exception;

        /* renamed from: b */
        void m3614b(int i) throws Exception;
    }

    /* renamed from: org.eclipse.jetty.util.Scanner$e */
    /* loaded from: classes.dex */
    public interface AbstractC20853e extends AbstractC20851c {
        /* renamed from: a */
        void m3613a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.eclipse.jetty.util.Scanner$f */
    /* loaded from: classes.dex */
    public static class C20854f {

        /* renamed from: a */
        final long f64983a;

        /* renamed from: b */
        final long f64984b;

        public C20854f(long j, long j2) {
            this.f64983a = j;
            this.f64984b = j2;
        }

        public int hashCode() {
            return ((int) this.f64984b) ^ ((int) this.f64983a);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C20854f)) {
                return false;
            }
            C20854f fVar = (C20854f) obj;
            return fVar.f64983a == this.f64983a && fVar.f64984b == this.f64984b;
        }

        public String toString() {
            return "[lm=" + this.f64983a + ",s=" + this.f64984b + "]";
        }
    }

    /* renamed from: a */
    public int m3652a() {
        return this.f64966c;
    }

    /* renamed from: a */
    public synchronized void m3651a(int i) {
        this.f64966c = i;
        m3622k();
    }

    @Deprecated
    /* renamed from: a */
    public void m3650a(File file) {
        this.f64972i.clear();
        this.f64972i.add(file);
    }

    @Deprecated
    /* renamed from: b */
    public File m3641b() {
        List<File> list = this.f64972i;
        if (list == null) {
            return null;
        }
        return list.get(0);
    }

    /* renamed from: a */
    public void m3645a(List<File> list) {
        this.f64972i.clear();
        this.f64972i.addAll(list);
    }

    /* renamed from: b */
    public synchronized void m3639b(File file) {
        this.f64972i.add(file);
    }

    /* renamed from: c */
    public List<File> m3634c() {
        return Collections.unmodifiableList(this.f64972i);
    }

    /* renamed from: a */
    public void m3642a(boolean z) {
        this.f64978o = z ? -1 : 0;
    }

    /* renamed from: d */
    public boolean m3630d() {
        return this.f64978o == -1;
    }

    /* renamed from: e */
    public int m3628e() {
        return this.f64978o;
    }

    /* renamed from: b */
    public void m3640b(int i) {
        this.f64978o = i;
    }

    /* renamed from: a */
    public void m3648a(FilenameFilter filenameFilter) {
        this.f64971h = filenameFilter;
    }

    /* renamed from: f */
    public FilenameFilter m3627f() {
        return this.f64971h;
    }

    /* renamed from: b */
    public void m3635b(boolean z) {
        this.f64974k = z;
    }

    /* renamed from: g */
    public boolean m3626g() {
        return this.f64974k;
    }

    /* renamed from: c */
    public void m3631c(boolean z) {
        this.f64975l = z;
    }

    /* renamed from: h */
    public boolean m3625h() {
        return this.f64975l;
    }

    /* renamed from: a */
    public synchronized void m3643a(AbstractC20851c cVar) {
        if (cVar != null) {
            this.f64968e.add(cVar);
        }
    }

    /* renamed from: b */
    public synchronized void m3636b(AbstractC20851c cVar) {
        if (cVar != null) {
            this.f64968e.remove(cVar);
        }
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public synchronized void doStart() {
        if (!this.f64973j) {
            this.f64973j = true;
            if (this.f64974k) {
                m3621l();
                m3621l();
            } else {
                m3620m();
                this.f64969f.putAll(this.f64970g);
            }
            m3622k();
        }
    }

    /* renamed from: i */
    public TimerTask m3624i() {
        return new TimerTask() { // from class: org.eclipse.jetty.util.Scanner.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                Scanner.this.m3621l();
            }
        };
    }

    /* renamed from: j */
    public Timer m3623j() {
        StringBuilder sb = new StringBuilder();
        sb.append("Scanner-");
        int i = f64965b;
        f64965b = i + 1;
        sb.append(i);
        return new Timer(sb.toString(), true);
    }

    /* renamed from: k */
    public void m3622k() {
        if (this.f64973j) {
            Timer timer = this.f64976m;
            if (timer != null) {
                timer.cancel();
            }
            TimerTask timerTask = this.f64977n;
            if (timerTask != null) {
                timerTask.cancel();
            }
            if (m3652a() > 0) {
                this.f64976m = m3623j();
                this.f64977n = m3624i();
                this.f64976m.schedule(this.f64977n, m3652a() * 1010, 1010 * m3652a());
            }
        }
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public synchronized void doStop() {
        if (this.f64973j) {
            this.f64973j = false;
            if (this.f64976m != null) {
                this.f64976m.cancel();
            }
            if (this.f64977n != null) {
                this.f64977n.cancel();
            }
            this.f64977n = null;
            this.f64976m = null;
        }
    }

    /* renamed from: l */
    public synchronized void m3621l() {
        int i = this.f64967d + 1;
        this.f64967d = i;
        m3633c(i);
        m3620m();
        m3644a(this.f64970g, this.f64969f);
        this.f64969f.clear();
        this.f64969f.putAll(this.f64970g);
        m3629d(this.f64967d);
        for (AbstractC20851c cVar : this.f64968e) {
            try {
                if (cVar instanceof AbstractC20853e) {
                    ((AbstractC20853e) cVar).m3613a();
                }
            } catch (Error e) {
                f64964a.mo3407a(e);
            } catch (Exception e2) {
                f64964a.mo3407a(e2);
            }
        }
    }

    /* renamed from: m */
    public synchronized void m3620m() {
        if (this.f64972i != null) {
            this.f64970g.clear();
            for (File file : this.f64972i) {
                if (file != null && file.exists()) {
                    try {
                        m3649a(file.getCanonicalFile(), this.f64970g, 0);
                    } catch (IOException e) {
                        f64964a.mo3415a("Error scanning files.", e);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0143 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m3644a(java.util.Map<java.lang.String, org.eclipse.jetty.util.Scanner.C20854f> r10, java.util.Map<java.lang.String, org.eclipse.jetty.util.Scanner.C20854f> r11) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.Scanner.m3644a(java.util.Map, java.util.Map):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.eclipse.jetty.util.Scanner$2 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C208482 {

        /* renamed from: a */
        static final /* synthetic */ int[] f64981a = new int[Notification.values().length];

        static {
            try {
                f64981a[Notification.REMOVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f64981a[Notification.CHANGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f64981a[Notification.ADDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    private void m3649a(File file, Map<String, C20854f> map, int i) {
        try {
            if (file.exists()) {
                if ((file.isFile() || (i > 0 && this.f64975l && file.isDirectory())) && (this.f64971h == null || (this.f64971h != null && this.f64971h.accept(file.getParentFile(), file.getName())))) {
                    map.put(file.getCanonicalPath(), new C20854f(file.lastModified(), file.length()));
                }
                if (!file.isDirectory()) {
                    return;
                }
                if (i < this.f64978o || this.f64978o == -1 || this.f64972i.contains(file)) {
                    File[] listFiles = file.listFiles();
                    if (listFiles != null) {
                        for (File file2 : listFiles) {
                            m3649a(file2, map, i + 1);
                        }
                        return;
                    }
                    f64964a.mo3414a("Error listing files in directory {}", file);
                }
            }
        } catch (IOException e) {
            f64964a.mo3415a("Error scanning watched files", e);
        }
    }

    /* renamed from: a */
    private void m3647a(Object obj, String str, Throwable th) {
        AbstractC20904e eVar = f64964a;
        eVar.mo3415a(obj + " failed on '" + str, th);
    }

    /* renamed from: a */
    private void m3646a(String str) {
        for (AbstractC20851c cVar : this.f64968e) {
            try {
                if (cVar instanceof AbstractC20850b) {
                    ((AbstractC20850b) cVar).m3617b(str);
                }
            } catch (Error e) {
                m3647a(cVar, str, e);
            } catch (Exception e2) {
                m3647a(cVar, str, e2);
            }
        }
    }

    /* renamed from: b */
    private void m3638b(String str) {
        for (AbstractC20851c cVar : this.f64968e) {
            try {
                if (cVar instanceof AbstractC20850b) {
                    ((AbstractC20850b) cVar).m3616c(str);
                }
            } catch (Error e) {
                m3647a(cVar, str, e);
            } catch (Exception e2) {
                m3647a(cVar, str, e2);
            }
        }
    }

    /* renamed from: c */
    private void m3632c(String str) {
        for (AbstractC20851c cVar : this.f64968e) {
            try {
                if (cVar instanceof AbstractC20850b) {
                    ((AbstractC20850b) cVar).m3618a(str);
                }
            } catch (Error e) {
                m3647a(cVar, str, e);
            } catch (Exception e2) {
                m3647a(cVar, str, e2);
            }
        }
    }

    /* renamed from: b */
    private void m3637b(List<String> list) {
        for (AbstractC20851c cVar : this.f64968e) {
            try {
                if (cVar instanceof AbstractC20849a) {
                    ((AbstractC20849a) cVar).mo3619a(list);
                }
            } catch (Error e) {
                m3647a(cVar, list.toString(), e);
            } catch (Exception e2) {
                m3647a(cVar, list.toString(), e2);
            }
        }
    }

    /* renamed from: c */
    private void m3633c(int i) {
        for (AbstractC20851c cVar : this.f64968e) {
            try {
                if (cVar instanceof AbstractC20852d) {
                    ((AbstractC20852d) cVar).m3615a(i);
                }
            } catch (Exception e) {
                AbstractC20904e eVar = f64964a;
                eVar.mo3415a(cVar + " failed on scan start for cycle " + i, e);
            }
        }
    }

    /* renamed from: d */
    private void m3629d(int i) {
        for (AbstractC20851c cVar : this.f64968e) {
            try {
                if (cVar instanceof AbstractC20852d) {
                    ((AbstractC20852d) cVar).m3614b(i);
                }
            } catch (Exception e) {
                AbstractC20904e eVar = f64964a;
                eVar.mo3415a(cVar + " failed on scan end for cycle " + i, e);
            }
        }
    }
}
