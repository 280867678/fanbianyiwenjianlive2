package p006b.p053n.p055b;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p006b.p028g.p037k.C1082a;

/* renamed from: b.n.b.c */
/* loaded from: classes.dex */
public class C1246c<D> {

    /* renamed from: a */
    int f6053a;

    /* renamed from: b */
    AbstractC1249c<D> f6054b;

    /* renamed from: c */
    AbstractC1248b<D> f6055c;

    /* renamed from: d */
    Context f6056d;

    /* renamed from: e */
    boolean f6057e = false;

    /* renamed from: f */
    boolean f6058f = false;

    /* renamed from: g */
    boolean f6059g = true;

    /* renamed from: h */
    boolean f6060h = false;

    /* renamed from: i */
    boolean f6061i = false;

    /* renamed from: b.n.b.c$a */
    /* loaded from: classes.dex */
    public final class C1247a extends ContentObserver {
        public C1247a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            C1246c.this.m22222o();
        }
    }

    /* renamed from: b.n.b.c$b */
    /* loaded from: classes.dex */
    public interface AbstractC1248b<D> {
        /* renamed from: a */
        void m22211a(C1246c<D> c1246c);
    }

    /* renamed from: b.n.b.c$c */
    /* loaded from: classes.dex */
    public interface AbstractC1249c<D> {
        /* renamed from: a */
        void mo22210a(C1246c<D> c1246c, D d);
    }

    public C1246c(Context context) {
        this.f6056d = context.getApplicationContext();
    }

    /* renamed from: a */
    public void m22236a() {
        this.f6058f = true;
        m22224m();
    }

    /* renamed from: b */
    public boolean m22235b() {
        return mo22223n();
    }

    /* renamed from: c */
    public void m22234c() {
        this.f6061i = false;
    }

    /* renamed from: d */
    public String m22233d(D d) {
        StringBuilder sb = new StringBuilder(64);
        C1082a.m22903a(d, sb);
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: e */
    public void m22232e() {
        AbstractC1248b<D> abstractC1248b = this.f6055c;
        if (abstractC1248b != null) {
            abstractC1248b.m22211a(this);
        }
    }

    /* renamed from: f */
    public void mo22231f(D d) {
        AbstractC1249c<D> abstractC1249c = this.f6054b;
        if (abstractC1249c != null) {
            abstractC1249c.mo22210a(this, d);
        }
    }

    @Deprecated
    /* renamed from: g */
    public void mo22230g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f6053a);
        printWriter.print(" mListener=");
        printWriter.println(this.f6054b);
        if (this.f6057e || this.f6060h || this.f6061i) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f6057e);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.f6060h);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.f6061i);
        }
        if (this.f6058f || this.f6059g) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f6058f);
            printWriter.print(" mReset=");
            printWriter.println(this.f6059g);
        }
    }

    /* renamed from: h */
    public void m22229h() {
        mo22221p();
    }

    /* renamed from: i */
    public Context m22228i() {
        return this.f6056d;
    }

    /* renamed from: j */
    public boolean m22227j() {
        return this.f6058f;
    }

    /* renamed from: k */
    public boolean m22226k() {
        return this.f6059g;
    }

    /* renamed from: l */
    public boolean m22225l() {
        return this.f6057e;
    }

    /* renamed from: m */
    protected void m22224m() {
    }

    /* renamed from: n */
    protected boolean mo22223n() {
        throw null;
    }

    /* renamed from: o */
    public void m22222o() {
        if (this.f6057e) {
            m22229h();
        } else {
            this.f6060h = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public void mo22221p() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: q */
    public void mo22220q() {
    }

    /* renamed from: r */
    protected void mo22219r() {
        throw null;
    }

    /* renamed from: s */
    protected void mo22218s() {
        throw null;
    }

    /* renamed from: t */
    public void m22217t() {
        mo22220q();
        this.f6059g = true;
        this.f6057e = false;
        this.f6058f = false;
        this.f6060h = false;
        this.f6061i = false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        C1082a.m22903a(this, sb);
        sb.append(" id=");
        sb.append(this.f6053a);
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: u */
    public void m22216u() {
        if (this.f6061i) {
            m22222o();
        }
    }

    /* renamed from: v */
    public final void m22215v() {
        this.f6057e = true;
        this.f6059g = false;
        this.f6058f = false;
        mo22219r();
    }

    /* renamed from: w */
    public void m22214w() {
        this.f6057e = false;
        mo22218s();
    }

    /* renamed from: x */
    public boolean m22213x() {
        boolean z = this.f6060h;
        this.f6060h = false;
        this.f6061i |= z;
        return z;
    }

    /* renamed from: y */
    public void m22212y(AbstractC1249c<D> abstractC1249c) {
        AbstractC1249c<D> abstractC1249c2 = this.f6054b;
        if (abstractC1249c2 != null) {
            if (abstractC1249c2 != abstractC1249c) {
                throw new IllegalArgumentException("Attempting to unregister the wrong listener");
            }
            this.f6054b = null;
            return;
        }
        throw new IllegalStateException("No listener register");
    }
}
