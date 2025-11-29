package p063c.p221k.p222a.p223a;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.huantansheng.easyphotos.p336ui.EasyPhotosActivity;
import com.huantansheng.easyphotos.utils.result.C5291a;
import com.huantansheng.easyphotos.utils.result.HolderFragment;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p063c.p221k.p222a.p224l.AbstractC3139b;
import p063c.p221k.p222a.p225m.AbstractC3140a;
import p063c.p221k.p222a.p226n.p227a.AbstractC3141a;
import p063c.p221k.p222a.p233o.C3155a;
import p063c.p221k.p222a.p234p.C3156a;

/* renamed from: c.k.a.a.a */
/* loaded from: classes.dex */
public class C3125a {

    /* renamed from: a */
    private static C3125a f12878a;

    /* renamed from: b */
    private WeakReference<Activity> f12879b;

    /* renamed from: c */
    private WeakReference<Fragment> f12880c;

    /* renamed from: d */
    private WeakReference<android.app.Fragment> f12881d;

    /* renamed from: e */
    private EnumC3127b f12882e;

    /* renamed from: f */
    private WeakReference<AbstractC3141a> f12883f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.k.a.a.a$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3126a {

        /* renamed from: a */
        static final /* synthetic */ int[] f12884a;

        static {
            int[] iArr = new int[EnumC3127b.values().length];
            f12884a = iArr;
            try {
                iArr[EnumC3127b.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12884a[EnumC3127b.ALBUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12884a[EnumC3127b.ALBUM_CAMERA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.k.a.a.a$b */
    /* loaded from: classes.dex */
    public enum EnumC3127b {
        CAMERA,
        ALBUM,
        ALBUM_CAMERA
    }

    private C3125a(Activity activity, EnumC3127b enumC3127b) {
        this.f12879b = new WeakReference<>(activity);
        this.f12882e = enumC3127b;
    }

    private C3125a(FragmentActivity fragmentActivity, EnumC3127b enumC3127b) {
        this.f12879b = new WeakReference<>(fragmentActivity);
        this.f12882e = enumC3127b;
    }

    /* renamed from: a */
    private static void m16072a() {
        C3155a.m16015b();
        C3156a.m16002a();
        f12878a = null;
    }

    /* renamed from: b */
    public static C3125a m16071b(Activity activity, boolean z, AbstractC3140a abstractC3140a) {
        if (C3156a.f13143A != abstractC3140a) {
            C3156a.f13143A = abstractC3140a;
        }
        return m16055r(activity, z ? EnumC3127b.ALBUM_CAMERA : EnumC3127b.ALBUM);
    }

    /* renamed from: c */
    public static C3125a m16070c(FragmentActivity fragmentActivity, boolean z, AbstractC3140a abstractC3140a) {
        if (C3156a.f13143A != abstractC3140a) {
            C3156a.f13143A = abstractC3140a;
        }
        return m16054s(fragmentActivity, z ? EnumC3127b.ALBUM_CAMERA : EnumC3127b.ALBUM);
    }

    /* renamed from: d */
    public static C3125a m16069d(FragmentActivity fragmentActivity) {
        return m16054s(fragmentActivity, EnumC3127b.CAMERA);
    }

    /* renamed from: f */
    private void m16067f(int i) {
        WeakReference<Activity> weakReference = this.f12879b;
        if (weakReference != null && weakReference.get() != null) {
            EasyPhotosActivity.m8963n1(this.f12879b.get(), i);
            return;
        }
        WeakReference<android.app.Fragment> weakReference2 = this.f12881d;
        if (weakReference2 != null && weakReference2.get() != null) {
            EasyPhotosActivity.m8962o1(this.f12881d.get(), i);
            return;
        }
        WeakReference<Fragment> weakReference3 = this.f12880c;
        if (weakReference3 == null || weakReference3.get() == null) {
            return;
        }
        EasyPhotosActivity.m8961p1(this.f12880c.get(), i);
    }

    /* renamed from: h */
    public static void m16065h(AbstractC3141a abstractC3141a) {
        C3125a c3125a = f12878a;
        if (c3125a == null || c3125a.f12882e == EnumC3127b.CAMERA) {
            return;
        }
        f12878a.f12883f = new WeakReference<>(abstractC3141a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
        if (r0 != 3) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m16059n() {
        int i = C3126a.f12884a[this.f12882e.ordinal()];
        if (i != 1) {
            if (i == 2) {
                C3156a.f13160q = false;
            }
            if (!C3156a.f13164u.isEmpty()) {
                if (C3156a.m15998e("gif")) {
                    C3156a.f13165v = true;
                }
                if (C3156a.m15998e("video")) {
                    C3156a.f13166w = true;
                }
            }
            if (C3156a.m15997f()) {
                C3156a.f13160q = false;
                C3156a.f13163t = false;
                C3156a.f13165v = false;
                C3156a.f13166w = true;
            }
            if (C3156a.f13148e != -1 && C3156a.f13149f == -1) {
                return;
            }
            C3156a.f13147d = C3156a.f13148e + C3156a.f13149f;
            if (C3156a.f13148e == -1 && C3156a.f13149f != -1) {
                return;
            }
            C3156a.f13147d++;
        }
        C3156a.f13162s = true;
        C3156a.f13160q = true;
        if (!C3156a.f13164u.isEmpty()) {
        }
        if (C3156a.m15997f()) {
        }
        if (C3156a.f13148e != -1) {
        }
        C3156a.f13147d = C3156a.f13148e + C3156a.f13149f;
        if (C3156a.f13148e == -1) {
        }
        C3156a.f13147d++;
    }

    /* renamed from: r */
    private static C3125a m16055r(Activity activity, EnumC3127b enumC3127b) {
        m16072a();
        C3125a c3125a = new C3125a(activity, enumC3127b);
        f12878a = c3125a;
        return c3125a;
    }

    /* renamed from: s */
    private static C3125a m16054s(FragmentActivity fragmentActivity, EnumC3127b enumC3127b) {
        m16072a();
        C3125a c3125a = new C3125a(fragmentActivity, enumC3127b);
        f12878a = c3125a;
        return c3125a;
    }

    /* renamed from: e */
    public C3125a m16068e(String... strArr) {
        C3156a.f13164u = Arrays.asList(strArr);
        return this;
    }

    /* renamed from: g */
    public C3125a m16066g() {
        return m16068e("video");
    }

    /* renamed from: i */
    public C3125a m16064i(boolean z) {
        C3156a.f13167x = z;
        return this;
    }

    /* renamed from: j */
    public C3125a m16063j(int i) {
        C3156a.f13147d = i;
        return this;
    }

    /* renamed from: k */
    public C3125a m16062k(String str) {
        C3156a.f13159p = str;
        return this;
    }

    /* renamed from: l */
    public C3125a m16061l(boolean z) {
        C3156a.f13165v = z;
        return this;
    }

    /* renamed from: m */
    public C3125a m16060m(boolean z) {
        C3156a.f13163t = z;
        return this;
    }

    /* renamed from: o */
    public C3125a m16058o(boolean z) {
        C3156a.f13166w = z;
        return this;
    }

    /* renamed from: p */
    public void m16057p(int i) {
        m16059n();
        m16067f(i);
    }

    /* renamed from: q */
    public void m16056q(AbstractC3139b abstractC3139b) {
        HolderFragment m8826b;
        m16059n();
        WeakReference<Activity> weakReference = this.f12879b;
        if (weakReference == null || weakReference.get() == null || !(this.f12879b.get() instanceof FragmentActivity)) {
            WeakReference<Fragment> weakReference2 = this.f12880c;
            if (weakReference2 == null || weakReference2.get() == null) {
                throw new RuntimeException("mActivity or mFragmentV maybe null, you can not use this method... ");
            }
            m8826b = C5291a.m8826b(this.f12880c.get());
        } else {
            m8826b = C5291a.m8825c((FragmentActivity) this.f12879b.get());
        }
        m8826b.m8828L(abstractC3139b);
    }
}
