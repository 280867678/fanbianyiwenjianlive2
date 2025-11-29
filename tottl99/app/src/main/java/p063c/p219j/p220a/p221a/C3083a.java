package p063c.p219j.p220a.p221a;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.huantansheng.easyphotos.p332ui.EasyPhotosActivity;
import com.huantansheng.easyphotos.utils.result.C5193a;
import com.huantansheng.easyphotos.utils.result.HolderFragment;
import java.lang.ref.WeakReference;
import p063c.p219j.p220a.p222l.AbstractC3097b;
import p063c.p219j.p220a.p223m.AbstractC3098a;
import p063c.p219j.p220a.p224n.p225a.AbstractC3099a;
import p063c.p219j.p220a.p231o.C3113a;
import p063c.p219j.p220a.p232p.C3114a;

/* renamed from: c.j.a.a.a */
/* loaded from: classes.dex */
public class C3083a {

    /* renamed from: a */
    private static C3083a f12844a;

    /* renamed from: b */
    private WeakReference<Activity> f12845b;

    /* renamed from: c */
    private WeakReference<Fragment> f12846c;

    /* renamed from: d */
    private WeakReference<android.app.Fragment> f12847d;

    /* renamed from: e */
    private EnumC3085b f12848e;

    /* renamed from: f */
    private WeakReference<AbstractC3099a> f12849f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.a.a$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3084a {

        /* renamed from: a */
        static final /* synthetic */ int[] f12850a;

        static {
            int[] iArr = new int[EnumC3085b.values().length];
            f12850a = iArr;
            try {
                iArr[EnumC3085b.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12850a[EnumC3085b.ALBUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12850a[EnumC3085b.ALBUM_CAMERA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.a$b */
    /* loaded from: classes.dex */
    public enum EnumC3085b {
        CAMERA,
        ALBUM,
        ALBUM_CAMERA
    }

    private C3083a(FragmentActivity fragmentActivity, EnumC3085b enumC3085b) {
        this.f12845b = new WeakReference<>(fragmentActivity);
        this.f12848e = enumC3085b;
    }

    /* renamed from: a */
    private static void m14694a() {
        C3113a.m14750b();
        C3114a.m14763a();
        f12844a = null;
    }

    /* renamed from: b */
    public static C3083a m14695b(FragmentActivity fragmentActivity, boolean z, AbstractC3098a abstractC3098a) {
        if (C3114a.f13109A != abstractC3098a) {
            C3114a.f13109A = abstractC3098a;
        }
        return m14700n(fragmentActivity, z ? EnumC3085b.ALBUM_CAMERA : EnumC3085b.ALBUM);
    }

    /* renamed from: c */
    public static C3083a m14696c(FragmentActivity fragmentActivity) {
        return m14700n(fragmentActivity, EnumC3085b.CAMERA);
    }

    /* renamed from: d */
    private void m14697d(int i) {
        WeakReference<Activity> weakReference = this.f12845b;
        if (weakReference != null && weakReference.get() != null) {
            EasyPhotosActivity.m23157d1(this.f12845b.get(), i);
            return;
        }
        WeakReference<android.app.Fragment> weakReference2 = this.f12847d;
        if (weakReference2 != null && weakReference2.get() != null) {
            EasyPhotosActivity.m23158e1(this.f12847d.get(), i);
            return;
        }
        WeakReference<Fragment> weakReference3 = this.f12846c;
        if (weakReference3 == null || weakReference3.get() == null) {
            return;
        }
        EasyPhotosActivity.m23159f1(this.f12846c.get(), i);
    }

    /* renamed from: e */
    public static void m14698e(AbstractC3099a abstractC3099a) {
        C3083a c3083a = f12844a;
        if (c3083a == null || c3083a.f12848e == EnumC3085b.CAMERA) {
            return;
        }
        f12844a.f12849f = new WeakReference<>(abstractC3099a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
        if (r0 != 3) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m14699k() {
        int i = C3084a.f12850a[this.f12848e.ordinal()];
        if (i != 1) {
            if (i == 2) {
                C3114a.f13126q = false;
            }
            if (!C3114a.f13130u.isEmpty()) {
                if (C3114a.m14767e("gif")) {
                    C3114a.f13131v = true;
                }
                if (C3114a.m14767e("video")) {
                    C3114a.f13132w = true;
                }
            }
            if (C3114a.m14768f()) {
                C3114a.f13126q = false;
                C3114a.f13129t = false;
                C3114a.f13131v = false;
                C3114a.f13132w = true;
            }
            if (C3114a.f13114e != -1 && C3114a.f13115f == -1) {
                return;
            }
            C3114a.f13113d = C3114a.f13114e + C3114a.f13115f;
            if (C3114a.f13114e == -1 && C3114a.f13115f != -1) {
                return;
            }
            C3114a.f13113d++;
        }
        C3114a.f13128s = true;
        C3114a.f13126q = true;
        if (!C3114a.f13130u.isEmpty()) {
        }
        if (C3114a.m14768f()) {
        }
        if (C3114a.f13114e != -1) {
        }
        C3114a.f13113d = C3114a.f13114e + C3114a.f13115f;
        if (C3114a.f13114e == -1) {
        }
        C3114a.f13113d++;
    }

    /* renamed from: n */
    private static C3083a m14700n(FragmentActivity fragmentActivity, EnumC3085b enumC3085b) {
        m14694a();
        C3083a c3083a = new C3083a(fragmentActivity, enumC3085b);
        f12844a = c3083a;
        return c3083a;
    }

    /* renamed from: f */
    public C3083a mo10510f(boolean z) {
        C3114a.f13133x = z;
        return this;
    }

    /* renamed from: g */
    public C3083a mo10511g(int i) {
        C3114a.f13113d = i;
        return this;
    }

    /* renamed from: h */
    public C3083a mo10512h(String str) {
        C3114a.f13125p = str;
        return this;
    }

    /* renamed from: i */
    public C3083a mo10513i(boolean z) {
        C3114a.f13131v = z;
        return this;
    }

    /* renamed from: j */
    public C3083a mo10514j(boolean z) {
        C3114a.f13129t = z;
        return this;
    }

    /* renamed from: l */
    public void mo10515l(int i) {
        m14699k();
        m14697d(i);
    }

    /* renamed from: m */
    public void mo10516m(AbstractC3097b abstractC3097b) {
        HolderFragment m23320b;
        m14699k();
        WeakReference<Activity> weakReference = this.f12845b;
        if (weakReference == null || weakReference.get() == null || !(this.f12845b.get() instanceof FragmentActivity)) {
            WeakReference<Fragment> weakReference2 = this.f12846c;
            if (weakReference2 == null || weakReference2.get() == null) {
                throw new RuntimeException("mActivity or mFragmentV maybe null, you can not use this method... ");
            }
            m23320b = C5193a.m23320b(this.f12846c.get());
        } else {
            m23320b = C5193a.m23321c((FragmentActivity) this.f12845b.get());
        }
        m23320b.mo18757I(abstractC3097b);
    }
}
