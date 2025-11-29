package androidx.loader.content;

import android.content.Context;
import android.database.ContentObserver;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.DebugUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class Loader<D> {

    /* renamed from: a */
    public int f4717a;

    /* renamed from: b */
    public OnLoadCompleteListener<D> f4718b;

    /* renamed from: c */
    public OnLoadCanceledListener<D> f4719c;

    /* renamed from: d */
    public Context f4720d;

    /* renamed from: e */
    public boolean f4721e;

    /* renamed from: f */
    public boolean f4722f;

    /* renamed from: g */
    public boolean f4723g;

    /* renamed from: h */
    public boolean f4724h;

    /* renamed from: i */
    public boolean f4725i;

    /* loaded from: classes.dex */
    public final class ForceLoadContentObserver extends ContentObserver {
        public final /* synthetic */ Loader this$0;

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            this.this$0.m38124l();
        }
    }

    /* loaded from: classes.dex */
    public interface OnLoadCanceledListener<D> {
        /* renamed from: a */
        void m38114a(@NonNull Loader<D> loader);
    }

    /* loaded from: classes.dex */
    public interface OnLoadCompleteListener<D> {
        /* renamed from: a */
        void mo38113a(@NonNull Loader<D> loader, @Nullable D d);
    }

    @MainThread
    /* renamed from: a */
    public void m38138a(@NonNull OnLoadCompleteListener<D> onLoadCompleteListener) {
        OnLoadCompleteListener<D> onLoadCompleteListener2 = this.f4718b;
        if (onLoadCompleteListener2 == null) {
            throw new IllegalStateException("No listener register");
        } else if (onLoadCompleteListener2 == onLoadCompleteListener) {
            this.f4718b = null;
        } else {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
    }

    @MainThread
    /* renamed from: b */
    public void mo38134b(@Nullable D d) {
        OnLoadCompleteListener<D> onLoadCompleteListener = this.f4718b;
        if (onLoadCompleteListener != null) {
            onLoadCompleteListener.mo38113a(this, d);
        }
    }

    /* renamed from: c */
    public void m38133c() {
        this.f4725i = false;
    }

    @MainThread
    /* renamed from: d */
    public void m38132d() {
        OnLoadCanceledListener<D> onLoadCanceledListener = this.f4719c;
        if (onLoadCanceledListener != null) {
            onLoadCanceledListener.m38114a(this);
        }
    }

    @MainThread
    /* renamed from: e */
    public void m38131e() {
        mo38123m();
    }

    @NonNull
    /* renamed from: f */
    public Context m38130f() {
        return this.f4720d;
    }

    /* renamed from: g */
    public boolean m38129g() {
        return this.f4722f;
    }

    /* renamed from: h */
    public boolean m38128h() {
        return this.f4723g;
    }

    /* renamed from: i */
    public boolean m38127i() {
        return this.f4721e;
    }

    @MainThread
    /* renamed from: j */
    public void m38126j() {
    }

    @MainThread
    /* renamed from: k */
    public boolean mo38125k() {
        return false;
    }

    @MainThread
    /* renamed from: l */
    public void m38124l() {
        if (this.f4721e) {
            m38131e();
        } else {
            this.f4724h = true;
        }
    }

    @MainThread
    /* renamed from: m */
    public void mo38123m() {
    }

    @MainThread
    /* renamed from: n */
    public void mo38122n() {
    }

    @MainThread
    /* renamed from: o */
    public void mo38121o() {
    }

    @MainThread
    /* renamed from: p */
    public void mo38120p() {
    }

    @MainThread
    /* renamed from: q */
    public void m38119q() {
        mo38122n();
        this.f4723g = true;
        this.f4721e = false;
        this.f4722f = false;
        this.f4724h = false;
        this.f4725i = false;
    }

    /* renamed from: r */
    public void m38118r() {
        if (this.f4725i) {
            m38124l();
        }
    }

    @MainThread
    /* renamed from: s */
    public final void m38117s() {
        this.f4721e = true;
        this.f4723g = false;
        this.f4722f = false;
        mo38121o();
    }

    @MainThread
    /* renamed from: t */
    public void m38116t() {
        this.f4721e = false;
        mo38120p();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        DebugUtils.m39794a(this, sb);
        sb.append(" id=");
        sb.append(this.f4717a);
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: u */
    public boolean m38115u() {
        boolean z = this.f4724h;
        this.f4724h = false;
        this.f4725i |= z;
        return z;
    }

    @MainThread
    /* renamed from: b */
    public boolean m38135b() {
        return mo38125k();
    }

    @MainThread
    /* renamed from: a */
    public void m38139a() {
        this.f4722f = true;
        m38126j();
    }

    @NonNull
    /* renamed from: a */
    public String m38137a(@Nullable D d) {
        StringBuilder sb = new StringBuilder(64);
        DebugUtils.m39794a(d, sb);
        sb.append("}");
        return sb.toString();
    }

    @Deprecated
    /* renamed from: a */
    public void mo38136a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f4717a);
        printWriter.print(" mListener=");
        printWriter.println(this.f4718b);
        if (this.f4721e || this.f4724h || this.f4725i) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f4721e);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.f4724h);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.f4725i);
        }
        if (this.f4722f || this.f4723g) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f4722f);
            printWriter.print(" mReset=");
            printWriter.println(this.f4723g);
        }
    }
}
