package p063c.p219j.p220a.p221a;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.huantansheng.easyphotos.p331ui.EasyPhotosActivity;
import com.huantansheng.easyphotos.utils.result.C5218a;
import com.huantansheng.easyphotos.utils.result.HolderFragment;
import java.lang.ref.WeakReference;
import p063c.p219j.p220a.p222l.AbstractC3115b;
import p063c.p219j.p220a.p223m.AbstractC3116a;
import p063c.p219j.p220a.p224n.p225a.AbstractC3117a;
import p063c.p219j.p220a.p231o.C3131a;
import p063c.p219j.p220a.p232p.C3132a;

/* renamed from: c.j.a.a.a */
/* loaded from: classes.dex */
public class C3101a {

    /* renamed from: a */
    private static C3101a f12850a;

    /* renamed from: b */
    private WeakReference<Activity> f12851b;

    /* renamed from: c */
    private WeakReference<Fragment> f12852c;

    /* renamed from: d */
    private WeakReference<android.app.Fragment> f12853d;

    /* renamed from: e */
    private EnumC3103b f12854e;

    /* renamed from: f */
    private WeakReference<AbstractC3117a> f12855f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.a.a$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3102a {

        /* renamed from: a */
        static final /* synthetic */ int[] f12856a;

        static {
            int[] iArr = new int[EnumC3103b.values().length];
            f12856a = iArr;
            try {
                iArr[EnumC3103b.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12856a[EnumC3103b.ALBUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12856a[EnumC3103b.ALBUM_CAMERA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.a$b */
    /* loaded from: classes.dex */
    public enum EnumC3103b {
        CAMERA,
        ALBUM,
        ALBUM_CAMERA
    }

    private C3101a(FragmentActivity fragmentActivity, EnumC3103b enumC3103b) {
        this.f12851b = new WeakReference<>(fragmentActivity);
        this.f12854e = enumC3103b;
    }

    /* renamed from: a */
    private static void m15065a() {
        C3131a.m15014b();
        C3132a.m15001a();
        f12850a = null;
    }

    /* renamed from: b */
    public static C3101a m15064b(FragmentActivity fragmentActivity, boolean z, AbstractC3116a abstractC3116a) {
        if (C3132a.f13115A != abstractC3116a) {
            C3132a.f13115A = abstractC3116a;
        }
        return m15052n(fragmentActivity, z ? EnumC3103b.ALBUM_CAMERA : EnumC3103b.ALBUM);
    }

    /* renamed from: c */
    public static C3101a m15063c(FragmentActivity fragmentActivity) {
        return m15052n(fragmentActivity, EnumC3103b.CAMERA);
    }

    /* renamed from: d */
    private void m15062d(int i) {
        WeakReference<Activity> weakReference = this.f12851b;
        if (weakReference != null && weakReference.get() != null) {
            EasyPhotosActivity.m8056d1(this.f12851b.get(), i);
            return;
        }
        WeakReference<android.app.Fragment> weakReference2 = this.f12853d;
        if (weakReference2 != null && weakReference2.get() != null) {
            EasyPhotosActivity.m8055e1(this.f12853d.get(), i);
            return;
        }
        WeakReference<Fragment> weakReference3 = this.f12852c;
        if (weakReference3 == null || weakReference3.get() == null) {
            return;
        }
        EasyPhotosActivity.m8054f1(this.f12852c.get(), i);
    }

    /* renamed from: e */
    public static void m15061e(AbstractC3117a abstractC3117a) {
        C3101a c3101a = f12850a;
        if (c3101a == null || c3101a.f12854e == EnumC3103b.CAMERA) {
            return;
        }
        f12850a.f12855f = new WeakReference<>(abstractC3117a);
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
    private void m15055k() {
        int i = C3102a.f12856a[this.f12854e.ordinal()];
        if (i != 1) {
            if (i == 2) {
                C3132a.f13132q = false;
            }
            if (!C3132a.f13136u.isEmpty()) {
                if (C3132a.m14997e("gif")) {
                    C3132a.f13137v = true;
                }
                if (C3132a.m14997e("video")) {
                    C3132a.f13138w = true;
                }
            }
            if (C3132a.m14996f()) {
                C3132a.f13132q = false;
                C3132a.f13135t = false;
                C3132a.f13137v = false;
                C3132a.f13138w = true;
            }
            if (C3132a.f13120e != -1 && C3132a.f13121f == -1) {
                return;
            }
            C3132a.f13119d = C3132a.f13120e + C3132a.f13121f;
            if (C3132a.f13120e == -1 && C3132a.f13121f != -1) {
                return;
            }
            C3132a.f13119d++;
        }
        C3132a.f13134s = true;
        C3132a.f13132q = true;
        if (!C3132a.f13136u.isEmpty()) {
        }
        if (C3132a.m14996f()) {
        }
        if (C3132a.f13120e != -1) {
        }
        C3132a.f13119d = C3132a.f13120e + C3132a.f13121f;
        if (C3132a.f13120e == -1) {
        }
        C3132a.f13119d++;
    }

    /* renamed from: n */
    private static C3101a m15052n(FragmentActivity fragmentActivity, EnumC3103b enumC3103b) {
        m15065a();
        C3101a c3101a = new C3101a(fragmentActivity, enumC3103b);
        f12850a = c3101a;
        return c3101a;
    }

    /* renamed from: f */
    public C3101a m15060f(boolean z) {
        C3132a.f13139x = z;
        return this;
    }

    /* renamed from: g */
    public C3101a m15059g(int i) {
        C3132a.f13119d = i;
        return this;
    }

    /* renamed from: h */
    public C3101a m15058h(String str) {
        C3132a.f13131p = str;
        return this;
    }

    /* renamed from: i */
    public C3101a m15057i(boolean z) {
        C3132a.f13137v = z;
        return this;
    }

    /* renamed from: j */
    public C3101a m15056j(boolean z) {
        C3132a.f13135t = z;
        return this;
    }

    /* renamed from: l */
    public void m15054l(int i) {
        m15055k();
        m15062d(i);
    }

    /* renamed from: m */
    public void m15053m(AbstractC3115b abstractC3115b) {
        HolderFragment m7916b;
        m15055k();
        WeakReference<Activity> weakReference = this.f12851b;
        if (weakReference == null || weakReference.get() == null || !(this.f12851b.get() instanceof FragmentActivity)) {
            WeakReference<Fragment> weakReference2 = this.f12852c;
            if (weakReference2 == null || weakReference2.get() == null) {
                throw new RuntimeException("mActivity or mFragmentV maybe null, you can not use this method... ");
            }
            m7916b = C5218a.m7916b(this.f12852c.get());
        } else {
            m7916b = C5218a.m7915c((FragmentActivity) this.f12851b.get());
        }
        m7916b.m7918I(abstractC3115b);
    }
}
