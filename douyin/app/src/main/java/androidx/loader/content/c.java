package androidx.loader.content;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alipay.sdk.util.g;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: Loader.java */
/* loaded from: classes.dex */
public class c<D> {

    /* renamed from: a  reason: collision with root package name */
    int f1432a;

    /* renamed from: b  reason: collision with root package name */
    AbstractC0046c<D> f1433b;

    /* renamed from: c  reason: collision with root package name */
    b<D> f1434c;

    /* renamed from: d  reason: collision with root package name */
    Context f1435d;
    boolean e = false;
    boolean f = false;
    boolean g = true;
    boolean h = false;
    boolean i = false;

    /* compiled from: Loader.java */
    /* loaded from: classes.dex */
    public final class a extends ContentObserver {
        public a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            c.this.m();
        }
    }

    /* compiled from: Loader.java */
    /* loaded from: classes.dex */
    public interface b<D> {
        void a(@NonNull c<D> cVar);
    }

    /* compiled from: Loader.java */
    /* renamed from: androidx.loader.content.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0046c<D> {
        void a(@NonNull c<D> cVar, @Nullable D d2);
    }

    public c(@NonNull Context context) {
        this.f1435d = context.getApplicationContext();
    }

    @MainThread
    public void a(int i, @NonNull AbstractC0046c<D> cVar) {
        if (this.f1433b == null) {
            this.f1433b = cVar;
            this.f1432a = i;
            return;
        }
        throw new IllegalStateException("There is already a listener registered");
    }

    @MainThread
    public void b(@Nullable D d2) {
        AbstractC0046c<D> cVar = this.f1433b;
        if (cVar != null) {
            cVar.a(this, d2);
        }
    }

    public void c() {
        this.i = false;
    }

    @MainThread
    public void d() {
        b<D> bVar = this.f1434c;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    @MainThread
    public void e() {
        n();
    }

    @NonNull
    public Context f() {
        return this.f1435d;
    }

    public int g() {
        return this.f1432a;
    }

    public boolean h() {
        return this.f;
    }

    public boolean i() {
        return this.g;
    }

    public boolean j() {
        return this.e;
    }

    @MainThread
    protected void k() {
    }

    @MainThread
    protected boolean l() {
        return false;
    }

    @MainThread
    public void m() {
        if (this.e) {
            e();
        } else {
            this.h = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @MainThread
    public void n() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @MainThread
    public void o() {
    }

    @MainThread
    protected void p() {
    }

    @MainThread
    protected void q() {
    }

    @MainThread
    public void r() {
        o();
        this.g = true;
        this.e = false;
        this.f = false;
        this.h = false;
        this.i = false;
    }

    public void s() {
        if (this.i) {
            m();
        }
    }

    @MainThread
    public final void t() {
        this.e = true;
        this.g = false;
        this.f = false;
        p();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        androidx.core.i.c.a(this, sb);
        sb.append(" id=");
        sb.append(this.f1432a);
        sb.append(g.f3195d);
        return sb.toString();
    }

    @MainThread
    public void u() {
        this.e = false;
        q();
    }

    public boolean v() {
        boolean z = this.h;
        this.h = false;
        this.i |= z;
        return z;
    }

    @MainThread
    public void b(@NonNull b<D> bVar) {
        b<D> bVar2 = this.f1434c;
        if (bVar2 == null) {
            throw new IllegalStateException("No listener register");
        } else if (bVar2 == bVar) {
            this.f1434c = null;
        } else {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
    }

    @MainThread
    public void a(@NonNull AbstractC0046c<D> cVar) {
        AbstractC0046c<D> cVar2 = this.f1433b;
        if (cVar2 == null) {
            throw new IllegalStateException("No listener register");
        } else if (cVar2 == cVar) {
            this.f1433b = null;
        } else {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
    }

    @MainThread
    public boolean b() {
        return l();
    }

    @MainThread
    public void a(@NonNull b<D> bVar) {
        if (this.f1434c == null) {
            this.f1434c = bVar;
            return;
        }
        throw new IllegalStateException("There is already a listener registered");
    }

    @MainThread
    public void a() {
        this.f = true;
        k();
    }

    @NonNull
    public String a(@Nullable D d2) {
        StringBuilder sb = new StringBuilder(64);
        androidx.core.i.c.a(d2, sb);
        sb.append(g.f3195d);
        return sb.toString();
    }

    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f1432a);
        printWriter.print(" mListener=");
        printWriter.println(this.f1433b);
        if (this.e || this.h || this.i) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.e);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.h);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.i);
        }
        if (this.f || this.g) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f);
            printWriter.print(" mReset=");
            printWriter.println(this.g);
        }
    }
}
