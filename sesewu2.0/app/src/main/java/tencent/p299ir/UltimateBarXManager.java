package tencent.p299ir;

import android.content.Context;
import android.text.TextUtils;
import android.view.Window;
import com.umeng.analytics.pro.UContent;
import java.lang.reflect.Field;
import java.util.Map;
import tencent.p052b1.LifecycleOwner;
import tencent.p330jr.BarBackground;
import tencent.p330jr.BarConfig;
import tencent.p331js.RxJavaPlugins;
import tencent.p392lr.EmuiRom;
import tencent.p392lr.FuntouchRom;
import tencent.p392lr.MiuiRom;
import tencent.p392lr.OtherRom;
import tencent.p392lr.Rom;
import tencent.p455ns.AbstractC3560e;
import tencent.p643u.ArrayMap;
import tencent.p670uq.C5659d;
import tencent.p672us.Functions;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import tencent.p703vs.Lambda;
import tencent.p768y0.ActivityC6903p;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ir.b */
/* loaded from: classes.dex */
public final class UltimateBarXManager {

    /* renamed from: b */
    public Context f10973b;

    /* renamed from: a */
    public final AbstractC3560e f10972a = RxJavaPlugins.m7682i(C2490g.f10988a);

    /* renamed from: c */
    public final AbstractC3560e f10974c = RxJavaPlugins.m7682i(C2486c.f10984a);

    /* renamed from: d */
    public final AbstractC3560e f10975d = RxJavaPlugins.m7682i(C2492i.f10990a);

    /* renamed from: e */
    public final AbstractC3560e f10976e = RxJavaPlugins.m7682i(C2489f.f10987a);

    /* renamed from: f */
    public final AbstractC3560e f10977f = RxJavaPlugins.m7682i(C2485b.f10983a);

    /* renamed from: g */
    public final AbstractC3560e f10978g = RxJavaPlugins.m7682i(C2487d.f10985a);

    /* renamed from: h */
    public final AbstractC3560e f10979h = RxJavaPlugins.m7682i(C2491h.f10989a);

    /* renamed from: i */
    public final AbstractC3560e f10980i = RxJavaPlugins.m7682i(C2488e.f10986a);

    /* compiled from: UltimateBarXManager.kt */
    /* renamed from: tencent.ir.b$a */
    /* loaded from: classes.dex */
    public static final class C2484a {

        /* renamed from: a */
        public static final UltimateBarXManager f10981a = new UltimateBarXManager(null);

        /* renamed from: b */
        public static final C2484a f10982b = null;
    }

    /* compiled from: UltimateBarXManager.kt */
    /* renamed from: tencent.ir.b$b */
    /* loaded from: classes.dex */
    public static final class C2485b extends Lambda implements Functions<ArrayMap<String, Boolean>> {

        /* renamed from: a */
        public static final C2485b f10983a = new C2485b();

        public C2485b() {
            super(0);
        }

        @Override // tencent.p672us.Functions
        /* renamed from: b */
        public ArrayMap<String, Boolean> mo62b() {
            return new ArrayMap<>();
        }
    }

    /* compiled from: UltimateBarXManager.kt */
    /* renamed from: tencent.ir.b$c */
    /* loaded from: classes.dex */
    public static final class C2486c extends Lambda implements Functions<Field> {

        /* renamed from: a */
        public static final C2486c f10984a = new C2486c();

        public C2486c() {
            super(0);
        }

        @Override // tencent.p672us.Functions
        /* renamed from: b */
        public Field mo62b() {
            Field declaredField = Fragment.class.getDeclaredField("P");
            declaredField.setAccessible(true);
            return declaredField;
        }
    }

    /* compiled from: UltimateBarXManager.kt */
    /* renamed from: tencent.ir.b$d */
    /* loaded from: classes.dex */
    public static final class C2487d extends Lambda implements Functions<ArrayMap<String, Boolean>> {

        /* renamed from: a */
        public static final C2487d f10985a = new C2487d();

        public C2487d() {
            super(0);
        }

        @Override // tencent.p672us.Functions
        /* renamed from: b */
        public ArrayMap<String, Boolean> mo62b() {
            return new ArrayMap<>();
        }
    }

    /* compiled from: UltimateBarXManager.kt */
    /* renamed from: tencent.ir.b$e */
    /* loaded from: classes.dex */
    public static final class C2488e extends Lambda implements Functions<ArrayMap<String, BarConfig>> {

        /* renamed from: a */
        public static final C2488e f10986a = new C2488e();

        public C2488e() {
            super(0);
        }

        @Override // tencent.p672us.Functions
        /* renamed from: b */
        public ArrayMap<String, BarConfig> mo62b() {
            return new ArrayMap<>();
        }
    }

    /* compiled from: UltimateBarXManager.kt */
    /* renamed from: tencent.ir.b$f */
    /* loaded from: classes.dex */
    public static final class C2489f extends Lambda implements Functions<ArrayMap<String, Boolean>> {

        /* renamed from: a */
        public static final C2489f f10987a = new C2489f();

        public C2489f() {
            super(0);
        }

        @Override // tencent.p672us.Functions
        /* renamed from: b */
        public ArrayMap<String, Boolean> mo62b() {
            return new ArrayMap<>();
        }
    }

    /* compiled from: UltimateBarXManager.kt */
    /* renamed from: tencent.ir.b$g */
    /* loaded from: classes.dex */
    public static final class C2490g extends Lambda implements Functions<Rom> {

        /* renamed from: a */
        public static final C2490g f10988a = new C2490g();

        public C2490g() {
            super(0);
        }

        @Override // tencent.p672us.Functions
        /* renamed from: b */
        public Rom mo62b() {
            if (!TextUtils.isEmpty(C5659d.m2997g("ro.miui.ui.version.name"))) {
                return new MiuiRom();
            }
            if (!TextUtils.isEmpty(C5659d.m2997g("ro.build.version.emui"))) {
                return new EmuiRom();
            }
            if (!TextUtils.isEmpty(C5659d.m2997g("ro.vivo.os.version"))) {
                return new FuntouchRom();
            }
            return new OtherRom();
        }
    }

    /* compiled from: UltimateBarXManager.kt */
    /* renamed from: tencent.ir.b$h */
    /* loaded from: classes.dex */
    public static final class C2491h extends Lambda implements Functions<ArrayMap<String, BarConfig>> {

        /* renamed from: a */
        public static final C2491h f10989a = new C2491h();

        public C2491h() {
            super(0);
        }

        @Override // tencent.p672us.Functions
        /* renamed from: b */
        public ArrayMap<String, BarConfig> mo62b() {
            return new ArrayMap<>();
        }
    }

    /* compiled from: UltimateBarXManager.kt */
    /* renamed from: tencent.ir.b$i */
    /* loaded from: classes.dex */
    public static final class C2492i extends Lambda implements Functions<ArrayMap<String, Boolean>> {

        /* renamed from: a */
        public static final C2492i f10990a = new C2492i();

        public C2492i() {
            super(0);
        }

        @Override // tencent.p672us.Functions
        /* renamed from: b */
        public ArrayMap<String, Boolean> mo62b() {
            return new ArrayMap<>();
        }
    }

    public UltimateBarXManager() {
    }

    /* renamed from: a */
    public final Map<String, Boolean> m8091a() {
        return (Map) this.f10977f.getValue();
    }

    /* renamed from: b */
    public final Context m8090b() {
        Context context = this.f10973b;
        if (context != null) {
            return context;
        }
        C5964j.m2147k(UContent.f3484Q);
        throw null;
    }

    /* renamed from: c */
    public final boolean m8089c(LifecycleOwner gVar) {
        C5964j.m2152f(gVar, "owner");
        Boolean bool = m8088d().get(String.valueOf(gVar.hashCode()));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: d */
    public final Map<String, Boolean> m8088d() {
        return (Map) this.f10978g.getValue();
    }

    /* renamed from: e */
    public final Map<String, BarConfig> m8087e() {
        return (Map) this.f10980i.getValue();
    }

    /* renamed from: f */
    public final Map<String, Boolean> m8086f() {
        return (Map) this.f10976e.getValue();
    }

    /* renamed from: g */
    public final BarConfig m8085g(LifecycleOwner gVar) {
        C5964j.m2152f(gVar, "owner");
        BarConfig bVar = m8087e().get(String.valueOf(gVar.hashCode()));
        if (bVar != null) {
            return bVar;
        }
        BarConfig bVar2 = new BarConfig();
        bVar2.f12018b.m7692a();
        bVar2.f12020d.m7692a();
        bVar2.f12017a = true;
        bVar2.f12019c = false;
        return bVar2;
    }

    /* renamed from: h */
    public final boolean m8084h(LifecycleOwner gVar) {
        C5964j.m2152f(gVar, "owner");
        Boolean bool = m8086f().get(String.valueOf(gVar.hashCode()));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: i */
    public final Rom m8083i() {
        return (Rom) this.f10972a.getValue();
    }

    /* renamed from: j */
    public final Map<String, BarConfig> m8082j() {
        return (Map) this.f10979h.getValue();
    }

    /* renamed from: k */
    public final Map<String, Boolean> m8081k() {
        return (Map) this.f10975d.getValue();
    }

    /* renamed from: l */
    public final BarConfig m8080l(LifecycleOwner gVar) {
        C5964j.m2152f(gVar, "owner");
        BarConfig bVar = m8082j().get(String.valueOf(gVar.hashCode()));
        if (bVar != null) {
            return bVar;
        }
        BarConfig bVar2 = new BarConfig();
        bVar2.f12018b.m7692a();
        bVar2.f12020d.m7692a();
        bVar2.f12017a = true;
        bVar2.f12019c = false;
        return bVar2;
    }

    /* renamed from: m */
    public final boolean m8079m(LifecycleOwner gVar) {
        C5964j.m2152f(gVar, "owner");
        Boolean bool = m8081k().get(String.valueOf(gVar.hashCode()));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: n */
    public final void m8078n(LifecycleOwner gVar) {
        C5964j.m2152f(gVar, "owner");
        m8088d().put(String.valueOf(gVar.hashCode()), Boolean.TRUE);
    }

    /* renamed from: o */
    public final void m8077o(LifecycleOwner gVar, BarConfig bVar) {
        C5964j.m2152f(gVar, "owner");
        C5964j.m2152f(bVar, "config");
        m8087e().put(String.valueOf(gVar.hashCode()), bVar);
    }

    /* renamed from: p */
    public final void m8076p(LifecycleOwner gVar) {
        C5964j.m2152f(gVar, "owner");
        m8086f().put(String.valueOf(gVar.hashCode()), Boolean.TRUE);
    }

    /* renamed from: q */
    public final void m8075q(ActivityC6903p pVar) {
        C5964j.m2152f(pVar, "activity");
        BarConfig l = m8080l(pVar);
        BarBackground aVar = l.f12018b;
        C5964j.m2152f(pVar, "$this$originStatusBarColor");
        Window window = pVar.getWindow();
        int statusBarColor = window != null ? window.getStatusBarColor() : 0;
        aVar.f12015b = -1;
        aVar.f12016c = -1;
        aVar.f12014a = statusBarColor;
        m8074r(pVar, l);
    }

    /* renamed from: r */
    public final void m8074r(LifecycleOwner gVar, BarConfig bVar) {
        C5964j.m2152f(gVar, "owner");
        C5964j.m2152f(bVar, "config");
        m8082j().put(String.valueOf(gVar.hashCode()), bVar);
    }

    /* renamed from: s */
    public final void m8073s(LifecycleOwner gVar) {
        C5964j.m2152f(gVar, "owner");
        m8081k().put(String.valueOf(gVar.hashCode()), Boolean.TRUE);
    }

    public UltimateBarXManager(DefaultConstructorMarker fVar) {
    }
}
