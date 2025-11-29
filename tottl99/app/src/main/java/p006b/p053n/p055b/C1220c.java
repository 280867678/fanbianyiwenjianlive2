package p006b.p053n.p055b;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p006b.p028g.p037k.C1056a;

/* renamed from: b.n.b.c */
/* loaded from: classes.dex */
public class C1220c<D> {

    /* renamed from: a */
    int f6062a;

    /* renamed from: b */
    AbstractC1223c<D> f6063b;

    /* renamed from: c */
    AbstractC1222b<D> f6064c;

    /* renamed from: d */
    Context f6065d;

    /* renamed from: e */
    boolean f6066e = false;

    /* renamed from: f */
    boolean f6067f = false;

    /* renamed from: g */
    boolean f6068g = true;

    /* renamed from: h */
    boolean f6069h = false;

    /* renamed from: i */
    boolean f6070i = false;

    /* renamed from: b.n.b.c$a */
    /* loaded from: classes.dex */
    public final class C1221a extends ContentObserver {
        public C1221a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            C1220c.this.mo6338o();
        }
    }

    /* renamed from: b.n.b.c$b */
    /* loaded from: classes.dex */
    public interface AbstractC1222b<D> {
        /* renamed from: a */
        void mo6348a(C1220c<D> c1220c);
    }

    /* renamed from: b.n.b.c$c */
    /* loaded from: classes.dex */
    public interface AbstractC1223c<D> {
        /* renamed from: a */
        void mo6296a(C1220c<D> c1220c, D d);
    }

    public C1220c(Context context) {
        this.f6065d = context.getApplicationContext();
    }

    /* renamed from: a */
    public void mo6327a() {
        this.f6067f = true;
        mo6337m();
    }

    /* renamed from: b */
    public boolean mo6328b() {
        return mo6312n();
    }

    /* renamed from: c */
    public void mo6329c() {
        this.f6070i = false;
    }

    /* renamed from: d */
    public String mo6330d(D d) {
        StringBuilder sb = new StringBuilder(64);
        C1056a.m5952a(d, sb);
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: e */
    public void mo6331e() {
        AbstractC1222b<D> abstractC1222b = this.f6064c;
        if (abstractC1222b != null) {
            abstractC1222b.mo6348a(this);
        }
    }

    /* renamed from: f */
    public void mo6323f(D d) {
        AbstractC1223c<D> abstractC1223c = this.f6063b;
        if (abstractC1223c != null) {
            abstractC1223c.mo6296a(this, d);
        }
    }

    @Deprecated
    /* renamed from: g */
    public void mo6311g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f6062a);
        printWriter.print(" mListener=");
        printWriter.println(this.f6063b);
        if (this.f6066e || this.f6069h || this.f6070i) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f6066e);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.f6069h);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.f6070i);
        }
        if (this.f6067f || this.f6068g) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f6067f);
            printWriter.print(" mReset=");
            printWriter.println(this.f6068g);
        }
    }

    /* renamed from: h */
    public void mo6332h() {
        mo6313p();
    }

    /* renamed from: i */
    public Context mo6333i() {
        return this.f6065d;
    }

    /* renamed from: j */
    public boolean mo6334j() {
        return this.f6067f;
    }

    /* renamed from: k */
    public boolean mo6335k() {
        return this.f6068g;
    }

    /* renamed from: l */
    public boolean mo6336l() {
        return this.f6066e;
    }

    /* renamed from: m */
    protected void mo6337m() {
    }

    /* renamed from: n */
    protected boolean mo6312n() {
        throw null;
    }

    /* renamed from: o */
    public void mo6338o() {
        if (this.f6066e) {
            mo6332h();
        } else {
            this.f6069h = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public void mo6313p() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: q */
    public void mo6324q() {
    }

    /* renamed from: r */
    protected void mo6325r() {
        throw null;
    }

    /* renamed from: s */
    protected void mo6326s() {
        throw null;
    }

    /* renamed from: t */
    public void mo6339t() {
        mo6324q();
        this.f6068g = true;
        this.f6066e = false;
        this.f6067f = false;
        this.f6069h = false;
        this.f6070i = false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        C1056a.m5952a(this, sb);
        sb.append(" id=");
        sb.append(this.f6062a);
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: u */
    public void mo6341u() {
        if (this.f6070i) {
            mo6338o();
        }
    }

    /* renamed from: v */
    public final void mo6342v() {
        this.f6066e = true;
        this.f6068g = false;
        this.f6067f = false;
        mo6325r();
    }

    /* renamed from: w */
    public void mo6343w() {
        this.f6066e = false;
        mo6326s();
    }

    /* renamed from: x */
    public boolean mo6344x() {
        boolean z = this.f6069h;
        this.f6069h = false;
        this.f6070i |= z;
        return z;
    }

    /* renamed from: y */
    public void mo6345y(AbstractC1223c<D> abstractC1223c) {
        AbstractC1223c<D> abstractC1223c2 = this.f6063b;
        if (abstractC1223c2 != null) {
            if (abstractC1223c2 != abstractC1223c) {
                throw new IllegalArgumentException("Attempting to unregister the wrong listener");
            }
            this.f6063b = null;
            return;
        }
        throw new IllegalStateException("No listener register");
    }
}
