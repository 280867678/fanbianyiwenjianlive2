package p463e.p464a;

import com.tencent.qcloud.core.util.IOUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: e.a.a */
/* loaded from: classes2.dex */
public final class Timber {

    /* renamed from: b */
    private static final AbstractC6837a[] f26275b = new AbstractC6837a[0];

    /* renamed from: c */
    private static final List<AbstractC6837a> f26276c = new ArrayList();

    /* renamed from: a */
    static volatile AbstractC6837a[] f26274a = f26275b;

    /* renamed from: d */
    private static final AbstractC6837a f26277d = new AbstractC6837a() { // from class: e.a.a.1
        @Override // p463e.p464a.Timber.AbstractC6837a
        /* renamed from: a */
        public void mo162a(String str, Object... objArr) {
            for (AbstractC6837a aVar : Timber.f26274a) {
                aVar.mo162a(str, objArr);
            }
        }

        @Override // p463e.p464a.Timber.AbstractC6837a
        /* renamed from: a */
        protected void mo165a(int i, String str, String str2, Throwable th) {
            throw new AssertionError("Missing override for log method.");
        }
    };

    /* renamed from: a */
    public static void m168a(String str, Object... objArr) {
        f26277d.mo162a(str, objArr);
    }

    /* compiled from: Timber.java */
    /* renamed from: e.a.a$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6837a {

        /* renamed from: a */
        final ThreadLocal<String> f26278a = new ThreadLocal<>();

        /* renamed from: a */
        protected abstract void mo165a(int i, String str, String str2, Throwable th);

        @Deprecated
        /* renamed from: a */
        protected boolean m166a(int i) {
            return true;
        }

        /* renamed from: a */
        String m167a() {
            String str = this.f26278a.get();
            if (str != null) {
                this.f26278a.remove();
            }
            return str;
        }

        /* renamed from: a */
        public void mo162a(String str, Object... objArr) {
            m164a(3, (Throwable) null, str, objArr);
        }

        /* renamed from: a */
        protected boolean m163a(String str, int i) {
            return m166a(i);
        }

        /* renamed from: a */
        private void m164a(int i, Throwable th, String str, Object... objArr) {
            String a = m167a();
            if (m163a(a, i)) {
                if (str != null && str.length() == 0) {
                    str = null;
                }
                if (str != null) {
                    if (objArr.length > 0) {
                        str = m160b(str, objArr);
                    }
                    if (th != null) {
                        str = str + IOUtils.LINE_SEPARATOR_UNIX + m161a(th);
                    }
                } else if (th != null) {
                    str = m161a(th);
                } else {
                    return;
                }
                mo165a(i, a, str, th);
            }
        }

        /* renamed from: b */
        protected String m160b(String str, Object[] objArr) {
            return String.format(str, objArr);
        }

        /* renamed from: a */
        private String m161a(Throwable th) {
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            th.printStackTrace(printWriter);
            printWriter.flush();
            return stringWriter.toString();
        }
    }
}
