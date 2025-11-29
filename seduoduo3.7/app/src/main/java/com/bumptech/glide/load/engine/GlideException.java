package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class GlideException extends Exception {

    /* renamed from: a */
    public static final StackTraceElement[] f11634a = new StackTraceElement[0];

    /* renamed from: b */
    public final List<Throwable> f11635b;

    /* renamed from: c */
    public Key f11636c;

    /* renamed from: d */
    public DataSource f11637d;

    /* renamed from: e */
    public Class<?> f11638e;

    /* renamed from: f */
    public String f11639f;
    @Nullable

    /* renamed from: g */
    public Exception f11640g;

    public GlideException(String str) {
        this(str, Collections.emptyList());
    }

    /* renamed from: a */
    public void m32852a(Key key, DataSource dataSource) {
        m32851a(key, dataSource, null);
    }

    /* renamed from: b */
    public List<Throwable> m32844b() {
        return this.f11635b;
    }

    /* renamed from: c */
    public List<Throwable> m32842c() {
        ArrayList arrayList = new ArrayList();
        m32846a(this, arrayList);
        return arrayList;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f11639f);
        String str = "";
        sb.append(this.f11638e != null ? ", " + this.f11638e : str);
        sb.append(this.f11637d != null ? ", " + this.f11637d : str);
        if (this.f11636c != null) {
            str = ", " + this.f11636c;
        }
        sb.append(str);
        List<Throwable> c = m32842c();
        if (c.isEmpty()) {
            return sb.toString();
        }
        if (c.size() == 1) {
            sb.append("\nThere was 1 root cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(c.size());
            sb.append(" root causes:");
        }
        for (Throwable th : c) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    public GlideException(String str, Throwable th) {
        this(str, Collections.singletonList(th));
    }

    /* renamed from: b */
    public static void m32843b(List<Throwable> list, Appendable appendable) throws IOException {
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            appendable.append("Cause (").append(String.valueOf(i2)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = list.get(i);
            if (th instanceof GlideException) {
                ((GlideException) th).m32850a(appendable);
            } else {
                m32847a(th, appendable);
            }
            i = i2;
        }
    }

    /* renamed from: a */
    public void m32851a(Key key, DataSource dataSource, Class<?> cls) {
        this.f11636c = key;
        this.f11637d = dataSource;
        this.f11638e = cls;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m32850a(printStream);
    }

    public GlideException(String str, List<Throwable> list) {
        this.f11639f = str;
        setStackTrace(f11634a);
        this.f11635b = list;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m32850a(printWriter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class IndentedAppendable implements Appendable {

        /* renamed from: a */
        public final Appendable f11641a;

        /* renamed from: b */
        public boolean f11642b = true;

        public IndentedAppendable(Appendable appendable) {
            this.f11641a = appendable;
        }

        @NonNull
        /* renamed from: a */
        public final CharSequence m32841a(@Nullable CharSequence charSequence) {
            return charSequence == null ? "" : charSequence;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c) throws IOException {
            boolean z = false;
            if (this.f11642b) {
                this.f11642b = false;
                this.f11641a.append("  ");
            }
            if (c == '\n') {
                z = true;
            }
            this.f11642b = z;
            this.f11641a.append(c);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(@Nullable CharSequence charSequence) throws IOException {
            CharSequence a = m32841a(charSequence);
            return append(a, 0, a.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(@Nullable CharSequence charSequence, int i, int i2) throws IOException {
            CharSequence a = m32841a(charSequence);
            boolean z = false;
            if (this.f11642b) {
                this.f11642b = false;
                this.f11641a.append("  ");
            }
            if (a.length() > 0 && a.charAt(i2 - 1) == '\n') {
                z = true;
            }
            this.f11642b = z;
            this.f11641a.append(a, i, i2);
            return this;
        }
    }

    /* renamed from: a */
    public void m32849a(@Nullable Exception exc) {
        this.f11640g = exc;
    }

    /* renamed from: a */
    public void m32848a(String str) {
        List<Throwable> c = m32842c();
        int size = c.size();
        int i = 0;
        while (i < size) {
            StringBuilder sb = new StringBuilder();
            sb.append("Root cause (");
            int i2 = i + 1;
            sb.append(i2);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            Log.i(str, sb.toString(), c.get(i));
            i = i2;
        }
    }

    /* renamed from: a */
    public final void m32846a(Throwable th, List<Throwable> list) {
        if (th instanceof GlideException) {
            for (Throwable th2 : ((GlideException) th).m32844b()) {
                m32846a(th2, list);
            }
            return;
        }
        list.add(th);
    }

    /* renamed from: a */
    public final void m32850a(Appendable appendable) {
        m32847a(this, appendable);
        m32845a(m32844b(), new IndentedAppendable(appendable));
    }

    /* renamed from: a */
    public static void m32847a(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    /* renamed from: a */
    public static void m32845a(List<Throwable> list, Appendable appendable) {
        try {
            m32843b(list, appendable);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
