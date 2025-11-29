package androidx.loader.content;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p029h.DebugUtils;
import com.alipay.sdk.util.C1493g;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: androidx.loader.content.c */
/* loaded from: classes.dex */
public class Loader<D> {

    /* renamed from: p */
    int f5644p;

    /* renamed from: q */
    AbstractC0721c<D> f5645q;

    /* renamed from: r */
    AbstractC0720b<D> f5646r;

    /* renamed from: s */
    Context f5647s;

    /* renamed from: t */
    boolean f5648t = false;

    /* renamed from: u */
    boolean f5649u = false;

    /* renamed from: v */
    boolean f5650v = true;

    /* renamed from: w */
    boolean f5651w = false;

    /* renamed from: x */
    boolean f5652x = false;

    /* compiled from: Loader.java */
    /* renamed from: androidx.loader.content.c$b */
    /* loaded from: classes.dex */
    public interface AbstractC0720b<D> {
        /* renamed from: a */
        void m33295a(@NonNull Loader<D> cVar);
    }

    /* compiled from: Loader.java */
    /* renamed from: androidx.loader.content.c$c */
    /* loaded from: classes.dex */
    public interface AbstractC0721c<D> {
        /* renamed from: a */
        void mo33294a(@NonNull Loader<D> cVar, @Nullable D d);
    }

    @MainThread
    /* renamed from: C */
    protected void m33322C() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @MainThread
    /* renamed from: a */
    public void mo33316a() {
    }

    @MainThread
    /* renamed from: b */
    protected boolean mo33311b() {
        return false;
    }

    @MainThread
    /* renamed from: j */
    protected void mo33307j() {
    }

    @MainThread
    /* renamed from: k */
    protected void mo33306k() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @MainThread
    /* renamed from: l */
    public void mo33305l() {
    }

    /* compiled from: Loader.java */
    /* renamed from: androidx.loader.content.c$a */
    /* loaded from: classes.dex */
    public final class C0719a extends ContentObserver {
        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        public C0719a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            Loader.this.m33317H();
        }
    }

    public Loader(@NonNull Context context) {
        this.f5647s = context.getApplicationContext();
    }

    @MainThread
    /* renamed from: b */
    public void mo33309b(@Nullable D d) {
        AbstractC0721c<D> cVar = this.f5645q;
        if (cVar != null) {
            cVar.mo33294a(this, d);
        }
    }

    @MainThread
    /* renamed from: r */
    public void m33304r() {
        AbstractC0720b<D> bVar = this.f5646r;
        if (bVar != null) {
            bVar.m33295a(this);
        }
    }

    @NonNull
    /* renamed from: s */
    public Context m33303s() {
        return this.f5647s;
    }

    /* renamed from: t */
    public int m33302t() {
        return this.f5644p;
    }

    @MainThread
    /* renamed from: a */
    public void m33315a(int i, @NonNull AbstractC0721c<D> cVar) {
        if (this.f5645q == null) {
            this.f5645q = cVar;
            this.f5644p = i;
            return;
        }
        throw new IllegalStateException("There is already a listener registered");
    }

    @MainThread
    /* renamed from: a */
    public void m33313a(@NonNull AbstractC0721c<D> cVar) {
        AbstractC0721c<D> cVar2 = this.f5645q;
        if (cVar2 == null) {
            throw new IllegalStateException("No listener register");
        } else if (cVar2 == cVar) {
            this.f5645q = null;
        } else {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
    }

    @MainThread
    /* renamed from: a */
    public void m33314a(@NonNull AbstractC0720b<D> bVar) {
        if (this.f5646r == null) {
            this.f5646r = bVar;
            return;
        }
        throw new IllegalStateException("There is already a listener registered");
    }

    @MainThread
    /* renamed from: b */
    public void m33310b(@NonNull AbstractC0720b<D> bVar) {
        AbstractC0720b<D> bVar2 = this.f5646r;
        if (bVar2 == null) {
            throw new IllegalStateException("No listener register");
        } else if (bVar2 == bVar) {
            this.f5646r = null;
        } else {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
    }

    /* renamed from: u */
    public boolean m33301u() {
        return this.f5648t;
    }

    /* renamed from: v */
    public boolean m33300v() {
        return this.f5649u;
    }

    /* renamed from: w */
    public boolean m33299w() {
        return this.f5650v;
    }

    @MainThread
    /* renamed from: x */
    public final void m33298x() {
        this.f5648t = true;
        this.f5650v = false;
        this.f5649u = false;
        mo33307j();
    }

    @MainThread
    /* renamed from: y */
    public boolean m33297y() {
        return mo33311b();
    }

    @MainThread
    /* renamed from: z */
    public void m33296z() {
        mo33316a();
    }

    @MainThread
    /* renamed from: A */
    public void m33324A() {
        this.f5648t = false;
        mo33306k();
    }

    @MainThread
    /* renamed from: B */
    public void m33323B() {
        this.f5649u = true;
        m33322C();
    }

    @MainThread
    /* renamed from: D */
    public void m33321D() {
        mo33305l();
        this.f5650v = true;
        this.f5648t = false;
        this.f5649u = false;
        this.f5651w = false;
        this.f5652x = false;
    }

    /* renamed from: E */
    public boolean m33320E() {
        boolean z = this.f5651w;
        this.f5651w = false;
        this.f5652x |= z;
        return z;
    }

    /* renamed from: F */
    public void m33319F() {
        this.f5652x = false;
    }

    /* renamed from: G */
    public void m33318G() {
        if (this.f5652x) {
            m33317H();
        }
    }

    @MainThread
    /* renamed from: H */
    public void m33317H() {
        if (this.f5648t) {
            m33296z();
        } else {
            this.f5651w = true;
        }
    }

    @NonNull
    /* renamed from: c */
    public String m33308c(@Nullable D d) {
        StringBuilder sb = new StringBuilder(64);
        DebugUtils.m35574a(d, sb);
        sb.append(C1493g.f10008d);
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        DebugUtils.m35574a(this, sb);
        sb.append(" id=");
        sb.append(this.f5644p);
        sb.append(C1493g.f10008d);
        return sb.toString();
    }

    @Deprecated
    /* renamed from: a */
    public void mo33312a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f5644p);
        printWriter.print(" mListener=");
        printWriter.println(this.f5645q);
        if (this.f5648t || this.f5651w || this.f5652x) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f5648t);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.f5651w);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.f5652x);
        }
        if (this.f5649u || this.f5650v) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f5649u);
            printWriter.print(" mReset=");
            printWriter.println(this.f5650v);
        }
    }
}
