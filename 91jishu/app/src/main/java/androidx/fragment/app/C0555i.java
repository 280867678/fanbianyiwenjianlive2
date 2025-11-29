package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.AbstractC0557j;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.fragment.app.i */
/* loaded from: classes.dex */
public class C0555i {

    /* renamed from: a */
    private final CopyOnWriteArrayList<C0556a> f3089a = new CopyOnWriteArrayList<>();

    /* renamed from: b */
    private final AbstractC0557j f3090b;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.fragment.app.i$a */
    /* loaded from: classes.dex */
    public static final class C0556a {

        /* renamed from: a */
        final AbstractC0557j.AbstractC0563f f3091a;

        /* renamed from: b */
        final boolean f3092b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0555i(AbstractC0557j abstractC0557j) {
        this.f3090b = abstractC0557j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m24248a(Fragment fragment, Bundle bundle, boolean z) {
        Fragment m24158k0 = this.f3090b.m24158k0();
        if (m24158k0 != null) {
            m24158k0.getParentFragmentManager().m24160j0().m24248a(fragment, bundle, true);
        }
        Iterator<C0556a> it = this.f3089a.iterator();
        while (it.hasNext()) {
            C0556a next = it.next();
            if (!z || next.f3092b) {
                AbstractC0557j.AbstractC0563f abstractC0563f = next.f3091a;
                throw null;
            }
            while (it.hasNext()) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m24247b(Fragment fragment, Context context, boolean z) {
        Fragment m24158k0 = this.f3090b.m24158k0();
        if (m24158k0 != null) {
            m24158k0.getParentFragmentManager().m24160j0().m24247b(fragment, context, true);
        }
        Iterator<C0556a> it = this.f3089a.iterator();
        while (it.hasNext()) {
            C0556a next = it.next();
            if (!z || next.f3092b) {
                AbstractC0557j.AbstractC0563f abstractC0563f = next.f3091a;
                throw null;
            }
            while (it.hasNext()) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m24246c(Fragment fragment, Bundle bundle, boolean z) {
        Fragment m24158k0 = this.f3090b.m24158k0();
        if (m24158k0 != null) {
            m24158k0.getParentFragmentManager().m24160j0().m24246c(fragment, bundle, true);
        }
        Iterator<C0556a> it = this.f3089a.iterator();
        while (it.hasNext()) {
            C0556a next = it.next();
            if (!z || next.f3092b) {
                AbstractC0557j.AbstractC0563f abstractC0563f = next.f3091a;
                throw null;
            }
            while (it.hasNext()) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m24245d(Fragment fragment, boolean z) {
        Fragment m24158k0 = this.f3090b.m24158k0();
        if (m24158k0 != null) {
            m24158k0.getParentFragmentManager().m24160j0().m24245d(fragment, true);
        }
        Iterator<C0556a> it = this.f3089a.iterator();
        while (it.hasNext()) {
            C0556a next = it.next();
            if (!z || next.f3092b) {
                AbstractC0557j.AbstractC0563f abstractC0563f = next.f3091a;
                throw null;
            }
            while (it.hasNext()) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m24244e(Fragment fragment, boolean z) {
        Fragment m24158k0 = this.f3090b.m24158k0();
        if (m24158k0 != null) {
            m24158k0.getParentFragmentManager().m24160j0().m24244e(fragment, true);
        }
        Iterator<C0556a> it = this.f3089a.iterator();
        while (it.hasNext()) {
            C0556a next = it.next();
            if (!z || next.f3092b) {
                AbstractC0557j.AbstractC0563f abstractC0563f = next.f3091a;
                throw null;
            }
            while (it.hasNext()) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m24243f(Fragment fragment, boolean z) {
        Fragment m24158k0 = this.f3090b.m24158k0();
        if (m24158k0 != null) {
            m24158k0.getParentFragmentManager().m24160j0().m24243f(fragment, true);
        }
        Iterator<C0556a> it = this.f3089a.iterator();
        while (it.hasNext()) {
            C0556a next = it.next();
            if (!z || next.f3092b) {
                AbstractC0557j.AbstractC0563f abstractC0563f = next.f3091a;
                throw null;
            }
            while (it.hasNext()) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m24242g(Fragment fragment, Context context, boolean z) {
        Fragment m24158k0 = this.f3090b.m24158k0();
        if (m24158k0 != null) {
            m24158k0.getParentFragmentManager().m24160j0().m24242g(fragment, context, true);
        }
        Iterator<C0556a> it = this.f3089a.iterator();
        while (it.hasNext()) {
            C0556a next = it.next();
            if (!z || next.f3092b) {
                AbstractC0557j.AbstractC0563f abstractC0563f = next.f3091a;
                throw null;
            }
            while (it.hasNext()) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m24241h(Fragment fragment, Bundle bundle, boolean z) {
        Fragment m24158k0 = this.f3090b.m24158k0();
        if (m24158k0 != null) {
            m24158k0.getParentFragmentManager().m24160j0().m24241h(fragment, bundle, true);
        }
        Iterator<C0556a> it = this.f3089a.iterator();
        while (it.hasNext()) {
            C0556a next = it.next();
            if (!z || next.f3092b) {
                AbstractC0557j.AbstractC0563f abstractC0563f = next.f3091a;
                throw null;
            }
            while (it.hasNext()) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m24240i(Fragment fragment, boolean z) {
        Fragment m24158k0 = this.f3090b.m24158k0();
        if (m24158k0 != null) {
            m24158k0.getParentFragmentManager().m24160j0().m24240i(fragment, true);
        }
        Iterator<C0556a> it = this.f3089a.iterator();
        while (it.hasNext()) {
            C0556a next = it.next();
            if (!z || next.f3092b) {
                AbstractC0557j.AbstractC0563f abstractC0563f = next.f3091a;
                throw null;
            }
            while (it.hasNext()) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m24239j(Fragment fragment, Bundle bundle, boolean z) {
        Fragment m24158k0 = this.f3090b.m24158k0();
        if (m24158k0 != null) {
            m24158k0.getParentFragmentManager().m24160j0().m24239j(fragment, bundle, true);
        }
        Iterator<C0556a> it = this.f3089a.iterator();
        while (it.hasNext()) {
            C0556a next = it.next();
            if (!z || next.f3092b) {
                AbstractC0557j.AbstractC0563f abstractC0563f = next.f3091a;
                throw null;
            }
            while (it.hasNext()) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m24238k(Fragment fragment, boolean z) {
        Fragment m24158k0 = this.f3090b.m24158k0();
        if (m24158k0 != null) {
            m24158k0.getParentFragmentManager().m24160j0().m24238k(fragment, true);
        }
        Iterator<C0556a> it = this.f3089a.iterator();
        while (it.hasNext()) {
            C0556a next = it.next();
            if (!z || next.f3092b) {
                AbstractC0557j.AbstractC0563f abstractC0563f = next.f3091a;
                throw null;
            }
            while (it.hasNext()) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m24237l(Fragment fragment, boolean z) {
        Fragment m24158k0 = this.f3090b.m24158k0();
        if (m24158k0 != null) {
            m24158k0.getParentFragmentManager().m24160j0().m24237l(fragment, true);
        }
        Iterator<C0556a> it = this.f3089a.iterator();
        while (it.hasNext()) {
            C0556a next = it.next();
            if (!z || next.f3092b) {
                AbstractC0557j.AbstractC0563f abstractC0563f = next.f3091a;
                throw null;
            }
            while (it.hasNext()) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m24236m(Fragment fragment, View view, Bundle bundle, boolean z) {
        Fragment m24158k0 = this.f3090b.m24158k0();
        if (m24158k0 != null) {
            m24158k0.getParentFragmentManager().m24160j0().m24236m(fragment, view, bundle, true);
        }
        Iterator<C0556a> it = this.f3089a.iterator();
        while (it.hasNext()) {
            C0556a next = it.next();
            if (!z || next.f3092b) {
                AbstractC0557j.AbstractC0563f abstractC0563f = next.f3091a;
                throw null;
            }
            while (it.hasNext()) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m24235n(Fragment fragment, boolean z) {
        Fragment m24158k0 = this.f3090b.m24158k0();
        if (m24158k0 != null) {
            m24158k0.getParentFragmentManager().m24160j0().m24235n(fragment, true);
        }
        Iterator<C0556a> it = this.f3089a.iterator();
        while (it.hasNext()) {
            C0556a next = it.next();
            if (!z || next.f3092b) {
                AbstractC0557j.AbstractC0563f abstractC0563f = next.f3091a;
                throw null;
            }
            while (it.hasNext()) {
            }
        }
    }
}
