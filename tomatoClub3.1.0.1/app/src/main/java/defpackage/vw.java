package defpackage;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Timber.java */
/* renamed from: vw  reason: default package */
/* loaded from: classes2.dex */
public final class vw {
    private static final b[] a = new b[0];
    private static final List<b> b = new ArrayList();
    static volatile b[] c = a;
    private static final b d = new a();

    /* compiled from: Timber.java */
    /* renamed from: vw$b */
    /* loaded from: classes2.dex */
    public static abstract class b {
        final ThreadLocal<String> explicitTag = new ThreadLocal<>();

        private String getStackTraceString(Throwable th) {
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            th.printStackTrace(printWriter);
            printWriter.flush();
            return stringWriter.toString();
        }

        private void prepareLog(int i, Throwable th, String str, Object... objArr) {
            String tag = getTag();
            if (isLoggable(tag, i)) {
                if (str != null && str.length() == 0) {
                    str = null;
                }
                if (str != null) {
                    if (objArr != null && objArr.length > 0) {
                        str = formatMessage(str, objArr);
                    }
                    if (th != null) {
                        str = str + "\n" + getStackTraceString(th);
                    }
                } else if (th != null) {
                    str = getStackTraceString(th);
                } else {
                    return;
                }
                log(i, tag, str, th);
            }
        }

        public void d(String str, Object... objArr) {
            prepareLog(3, null, str, objArr);
        }

        public void e(String str, Object... objArr) {
            prepareLog(6, null, str, objArr);
        }

        protected String formatMessage(String str, Object[] objArr) {
            return String.format(str, objArr);
        }

        String getTag() {
            String str = this.explicitTag.get();
            if (str != null) {
                this.explicitTag.remove();
            }
            return str;
        }

        public void i(String str, Object... objArr) {
            prepareLog(4, null, str, objArr);
        }

        @Deprecated
        protected boolean isLoggable(int i) {
            return true;
        }

        protected boolean isLoggable(String str, int i) {
            return isLoggable(i);
        }

        protected abstract void log(int i, String str, String str2, Throwable th);

        public void log(int i, String str, Object... objArr) {
            prepareLog(i, null, str, objArr);
        }

        public void v(String str, Object... objArr) {
            prepareLog(2, null, str, objArr);
        }

        public void w(String str, Object... objArr) {
            prepareLog(5, null, str, objArr);
        }

        public void wtf(String str, Object... objArr) {
            prepareLog(7, null, str, objArr);
        }

        public void d(Throwable th, String str, Object... objArr) {
            prepareLog(3, th, str, objArr);
        }

        public void e(Throwable th, String str, Object... objArr) {
            prepareLog(6, th, str, objArr);
        }

        public void i(Throwable th, String str, Object... objArr) {
            prepareLog(4, th, str, objArr);
        }

        public void log(int i, Throwable th, String str, Object... objArr) {
            prepareLog(i, th, str, objArr);
        }

        public void v(Throwable th, String str, Object... objArr) {
            prepareLog(2, th, str, objArr);
        }

        public void w(Throwable th, String str, Object... objArr) {
            prepareLog(5, th, str, objArr);
        }

        public void wtf(Throwable th, String str, Object... objArr) {
            prepareLog(7, th, str, objArr);
        }

        public void d(Throwable th) {
            prepareLog(3, th, null, new Object[0]);
        }

        public void e(Throwable th) {
            prepareLog(6, th, null, new Object[0]);
        }

        public void i(Throwable th) {
            prepareLog(4, th, null, new Object[0]);
        }

        public void log(int i, Throwable th) {
            prepareLog(i, th, null, new Object[0]);
        }

        public void v(Throwable th) {
            prepareLog(2, th, null, new Object[0]);
        }

        public void w(Throwable th) {
            prepareLog(5, th, null, new Object[0]);
        }

        public void wtf(Throwable th) {
            prepareLog(7, th, null, new Object[0]);
        }
    }

    public static b a(String str) {
        for (b bVar : c) {
            bVar.explicitTag.set(str);
        }
        return d;
    }

    /* compiled from: Timber.java */
    /* renamed from: vw$a */
    /* loaded from: classes2.dex */
    static class a extends b {
        a() {
        }

        @Override // defpackage.vw.b
        public void d(String str, Object... objArr) {
            for (b bVar : vw.c) {
                bVar.d(str, objArr);
            }
        }

        @Override // defpackage.vw.b
        public void e(String str, Object... objArr) {
            for (b bVar : vw.c) {
                bVar.e(str, objArr);
            }
        }

        @Override // defpackage.vw.b
        public void i(String str, Object... objArr) {
            for (b bVar : vw.c) {
                bVar.i(str, objArr);
            }
        }

        @Override // defpackage.vw.b
        public void log(int i, String str, Object... objArr) {
            for (b bVar : vw.c) {
                bVar.log(i, str, objArr);
            }
        }

        @Override // defpackage.vw.b
        public void v(String str, Object... objArr) {
            for (b bVar : vw.c) {
                bVar.v(str, objArr);
            }
        }

        @Override // defpackage.vw.b
        public void w(String str, Object... objArr) {
            for (b bVar : vw.c) {
                bVar.w(str, objArr);
            }
        }

        @Override // defpackage.vw.b
        public void wtf(String str, Object... objArr) {
            for (b bVar : vw.c) {
                bVar.wtf(str, objArr);
            }
        }

        @Override // defpackage.vw.b
        public void d(Throwable th, String str, Object... objArr) {
            for (b bVar : vw.c) {
                bVar.d(th, str, objArr);
            }
        }

        @Override // defpackage.vw.b
        public void e(Throwable th, String str, Object... objArr) {
            for (b bVar : vw.c) {
                bVar.e(th, str, objArr);
            }
        }

        @Override // defpackage.vw.b
        public void i(Throwable th, String str, Object... objArr) {
            for (b bVar : vw.c) {
                bVar.i(th, str, objArr);
            }
        }

        @Override // defpackage.vw.b
        public void log(int i, Throwable th, String str, Object... objArr) {
            for (b bVar : vw.c) {
                bVar.log(i, th, str, objArr);
            }
        }

        @Override // defpackage.vw.b
        public void v(Throwable th, String str, Object... objArr) {
            for (b bVar : vw.c) {
                bVar.v(th, str, objArr);
            }
        }

        @Override // defpackage.vw.b
        public void w(Throwable th, String str, Object... objArr) {
            for (b bVar : vw.c) {
                bVar.w(th, str, objArr);
            }
        }

        @Override // defpackage.vw.b
        public void wtf(Throwable th, String str, Object... objArr) {
            for (b bVar : vw.c) {
                bVar.wtf(th, str, objArr);
            }
        }

        @Override // defpackage.vw.b
        public void d(Throwable th) {
            for (b bVar : vw.c) {
                bVar.d(th);
            }
        }

        @Override // defpackage.vw.b
        public void e(Throwable th) {
            for (b bVar : vw.c) {
                bVar.e(th);
            }
        }

        @Override // defpackage.vw.b
        public void i(Throwable th) {
            for (b bVar : vw.c) {
                bVar.i(th);
            }
        }

        @Override // defpackage.vw.b
        public void log(int i, Throwable th) {
            for (b bVar : vw.c) {
                bVar.log(i, th);
            }
        }

        @Override // defpackage.vw.b
        public void v(Throwable th) {
            for (b bVar : vw.c) {
                bVar.v(th);
            }
        }

        @Override // defpackage.vw.b
        public void w(Throwable th) {
            for (b bVar : vw.c) {
                bVar.w(th);
            }
        }

        @Override // defpackage.vw.b
        public void wtf(Throwable th) {
            for (b bVar : vw.c) {
                bVar.wtf(th);
            }
        }

        @Override // defpackage.vw.b
        protected void log(int i, String str, String str2, Throwable th) {
            throw new AssertionError("Missing override for log method.");
        }
    }

    public static void a(b bVar) {
        if (bVar == null) {
            throw new NullPointerException("tree == null");
        } else if (bVar != d) {
            synchronized (b) {
                b.add(bVar);
                c = (b[]) b.toArray(new b[b.size()]);
            }
        } else {
            throw new IllegalArgumentException("Cannot plant Timber into itself.");
        }
    }
}
