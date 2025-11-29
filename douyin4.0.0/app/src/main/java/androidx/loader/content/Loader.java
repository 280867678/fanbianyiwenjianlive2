package androidx.loader.content;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p032h.DebugUtils;
import com.alipay.sdk.util.C1705g;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: androidx.loader.content.c */
/* loaded from: classes.dex */
public class Loader<D> {

    /* renamed from: p */
    int f7087p;

    /* renamed from: q */
    AbstractC0847c<D> f7088q;

    /* renamed from: r */
    AbstractC0846b<D> f7089r;

    /* renamed from: s */
    Context f7090s;

    /* renamed from: t */
    boolean f7091t = false;

    /* renamed from: u */
    boolean f7092u = false;

    /* renamed from: v */
    boolean f7093v = true;

    /* renamed from: w */
    boolean f7094w = false;

    /* renamed from: x */
    boolean f7095x = false;

    /* compiled from: Loader.java */
    /* renamed from: androidx.loader.content.c$b */
    /* loaded from: classes.dex */
    public interface AbstractC0846b<D> {
        /* renamed from: a */
        void m36993a(@NonNull Loader<D> cVar);
    }

    /* compiled from: Loader.java */
    /* renamed from: androidx.loader.content.c$c */
    /* loaded from: classes.dex */
    public interface AbstractC0847c<D> {
        /* renamed from: a */
        void mo36992a(@NonNull Loader<D> cVar, @Nullable D d);
    }

    @MainThread
    /* renamed from: C */
    protected void m37020C() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @MainThread
    /* renamed from: a */
    public void mo37014a() {
    }

    @MainThread
    /* renamed from: b */
    protected boolean mo37009b() {
        return false;
    }

    @MainThread
    /* renamed from: j */
    protected void mo37005j() {
    }

    @MainThread
    /* renamed from: k */
    protected void mo37004k() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @MainThread
    /* renamed from: l */
    public void mo37003l() {
    }

    /* compiled from: Loader.java */
    /* renamed from: androidx.loader.content.c$a */
    /* loaded from: classes.dex */
    public final class C0845a extends ContentObserver {
        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        public C0845a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            Loader.this.m37015H();
        }
    }

    public Loader(@NonNull Context context) {
        this.f7090s = context.getApplicationContext();
    }

    @MainThread
    /* renamed from: b */
    public void mo37007b(@Nullable D d) {
        AbstractC0847c<D> cVar = this.f7088q;
        if (cVar != null) {
            cVar.mo36992a(this, d);
        }
    }

    @MainThread
    /* renamed from: r */
    public void m37002r() {
        AbstractC0846b<D> bVar = this.f7089r;
        if (bVar != null) {
            bVar.m36993a(this);
        }
    }

    @NonNull
    /* renamed from: s */
    public Context m37001s() {
        return this.f7090s;
    }

    /* renamed from: t */
    public int m37000t() {
        return this.f7087p;
    }

    @MainThread
    /* renamed from: a */
    public void m37013a(int i, @NonNull AbstractC0847c<D> cVar) {
        if (this.f7088q == null) {
            this.f7088q = cVar;
            this.f7087p = i;
            return;
        }
        throw new IllegalStateException("There is already a listener registered");
    }

    @MainThread
    /* renamed from: a */
    public void m37011a(@NonNull AbstractC0847c<D> cVar) {
        AbstractC0847c<D> cVar2 = this.f7088q;
        if (cVar2 == null) {
            throw new IllegalStateException("No listener register");
        } else if (cVar2 == cVar) {
            this.f7088q = null;
        } else {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
    }

    @MainThread
    /* renamed from: a */
    public void m37012a(@NonNull AbstractC0846b<D> bVar) {
        if (this.f7089r == null) {
            this.f7089r = bVar;
            return;
        }
        throw new IllegalStateException("There is already a listener registered");
    }

    @MainThread
    /* renamed from: b */
    public void m37008b(@NonNull AbstractC0846b<D> bVar) {
        AbstractC0846b<D> bVar2 = this.f7089r;
        if (bVar2 == null) {
            throw new IllegalStateException("No listener register");
        } else if (bVar2 == bVar) {
            this.f7089r = null;
        } else {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
    }

    /* renamed from: u */
    public boolean m36999u() {
        return this.f7091t;
    }

    /* renamed from: v */
    public boolean m36998v() {
        return this.f7092u;
    }

    /* renamed from: w */
    public boolean m36997w() {
        return this.f7093v;
    }

    @MainThread
    /* renamed from: x */
    public final void m36996x() {
        this.f7091t = true;
        this.f7093v = false;
        this.f7092u = false;
        mo37005j();
    }

    @MainThread
    /* renamed from: y */
    public boolean m36995y() {
        return mo37009b();
    }

    @MainThread
    /* renamed from: z */
    public void m36994z() {
        mo37014a();
    }

    @MainThread
    /* renamed from: A */
    public void m37022A() {
        this.f7091t = false;
        mo37004k();
    }

    @MainThread
    /* renamed from: B */
    public void m37021B() {
        this.f7092u = true;
        m37020C();
    }

    @MainThread
    /* renamed from: D */
    public void m37019D() {
        mo37003l();
        this.f7093v = true;
        this.f7091t = false;
        this.f7092u = false;
        this.f7094w = false;
        this.f7095x = false;
    }

    /* renamed from: E */
    public boolean m37018E() {
        boolean z = this.f7094w;
        this.f7094w = false;
        this.f7095x |= z;
        return z;
    }

    /* renamed from: F */
    public void m37017F() {
        this.f7095x = false;
    }

    /* renamed from: G */
    public void m37016G() {
        if (this.f7095x) {
            m37015H();
        }
    }

    @MainThread
    /* renamed from: H */
    public void m37015H() {
        if (this.f7091t) {
            m36994z();
        } else {
            this.f7094w = true;
        }
    }

    @NonNull
    /* renamed from: c */
    public String m37006c(@Nullable D d) {
        StringBuilder sb = new StringBuilder(64);
        DebugUtils.m39349a(d, sb);
        sb.append(C1705g.f11538d);
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        DebugUtils.m39349a(this, sb);
        sb.append(" id=");
        sb.append(this.f7087p);
        sb.append(C1705g.f11538d);
        return sb.toString();
    }

    @Deprecated
    /* renamed from: a */
    public void mo37010a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f7087p);
        printWriter.print(" mListener=");
        printWriter.println(this.f7088q);
        if (this.f7091t || this.f7094w || this.f7095x) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f7091t);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.f7094w);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.f7095x);
        }
        if (this.f7092u || this.f7093v) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f7092u);
            printWriter.print(" mReset=");
            printWriter.println(this.f7093v);
        }
    }
}
