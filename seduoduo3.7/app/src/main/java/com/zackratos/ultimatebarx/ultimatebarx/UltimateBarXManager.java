package com.zackratos.ultimatebarx.ultimatebarx;

import android.content.Context;
import androidx.annotation.ColorInt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.zackratos.ultimatebarx.ultimatebarx.bean.BarConfig;
import com.zackratos.ultimatebarx.ultimatebarx.extension.Activity;
import com.zackratos.ultimatebarx.ultimatebarx.rom.Rom;
import java.lang.reflect.Field;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyJVM;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UltimateBarXManager.kt */
/* loaded from: classes2.dex */
public final class UltimateBarXManager {

    /* renamed from: a */
    public static final Companion f35041a = new Companion(null);
    @NotNull

    /* renamed from: b */
    public final Lazy f35042b;
    @NotNull

    /* renamed from: c */
    public Context f35043c;
    @NotNull

    /* renamed from: d */
    public final Lazy f35044d;

    /* renamed from: e */
    public final Lazy f35045e;

    /* renamed from: f */
    public final Lazy f35046f;

    /* renamed from: g */
    public final Lazy f35047g;

    /* renamed from: h */
    public final Lazy f35048h;

    /* renamed from: i */
    public final Lazy f35049i;

    /* renamed from: j */
    public final Lazy f35050j;

    /* compiled from: UltimateBarXManager.kt */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        /* renamed from: a */
        public final UltimateBarXManager m6226a() {
            return Holder.f35052b.m6225a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UltimateBarXManager.kt */
    /* loaded from: classes2.dex */
    public static final class Holder {

        /* renamed from: b */
        public static final Holder f35052b = new Holder();
        @NotNull

        /* renamed from: a */
        public static final UltimateBarXManager f35051a = new UltimateBarXManager(null);

        @NotNull
        /* renamed from: a */
        public final UltimateBarXManager m6225a() {
            return f35051a;
        }
    }

    public UltimateBarXManager() {
        this.f35042b = LazyJVM.m4423a(UltimateBarXManager$rom$2.f35058b);
        this.f35044d = LazyJVM.m4423a(UltimateBarXManager$fragmentViewFiled$2.f35054b);
        this.f35045e = LazyJVM.m4423a(UltimateBarXManager$staDefMap$2.f35060b);
        this.f35046f = LazyJVM.m4423a(UltimateBarXManager$navDefMap$2.f35057b);
        this.f35047g = LazyJVM.m4423a(UltimateBarXManager$addObsMap$2.f35053b);
        this.f35048h = LazyJVM.m4423a(UltimateBarXManager$initializationMap$2.f35055b);
        this.f35049i = LazyJVM.m4423a(UltimateBarXManager$staConfigMap$2.f35059b);
        this.f35050j = LazyJVM.m4423a(UltimateBarXManager$navConfigMap$2.f35056b);
    }

    /* renamed from: a */
    public final Map<String, Boolean> m6253a() {
        return (Map) this.f35047g.getValue();
    }

    /* renamed from: a */
    public final void m6251a(@NotNull Context context) {
        Intrinsics.m3921d(context, "<set-?>");
        this.f35043c = context;
    }

    /* renamed from: a */
    public final boolean m6252a(@ColorInt int i) {
        return i > -16777216;
    }

    @NotNull
    /* renamed from: b */
    public final Context m6247b() {
        Context context = this.f35043c;
        if (context != null) {
            return context;
        }
        Intrinsics.m3918f("context");
        throw null;
    }

    @NotNull
    /* renamed from: c */
    public final Field m6243c() {
        return (Field) this.f35044d.getValue();
    }

    /* renamed from: c */
    public final void m6242c(@NotNull FragmentActivity activity) {
        Intrinsics.m3921d(activity, "activity");
        BarConfig e = m6237e(activity);
        e.m6215a().m6221a(Activity.m6168e(activity));
        m6244b(activity, e);
    }

    /* renamed from: d */
    public final Map<String, Boolean> m6240d() {
        return (Map) this.f35048h.getValue();
    }

    /* renamed from: d */
    public final boolean m6239d(@NotNull LifecycleOwner owner) {
        Intrinsics.m3921d(owner, "owner");
        Boolean bool = m6236f().get(String.valueOf(owner.hashCode()));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @NotNull
    /* renamed from: e */
    public final BarConfig m6237e(@NotNull LifecycleOwner owner) {
        Intrinsics.m3921d(owner, "owner");
        BarConfig barConfig = m6232h().get(String.valueOf(owner.hashCode()));
        return barConfig != null ? barConfig : BarConfig.f35065a.m6208a();
    }

    /* renamed from: e */
    public final Map<String, BarConfig> m6238e() {
        return (Map) this.f35050j.getValue();
    }

    /* renamed from: f */
    public final Map<String, Boolean> m6236f() {
        return (Map) this.f35046f.getValue();
    }

    /* renamed from: f */
    public final boolean m6235f(@NotNull LifecycleOwner owner) {
        Intrinsics.m3921d(owner, "owner");
        Boolean bool = m6230i().get(String.valueOf(owner.hashCode()));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @NotNull
    /* renamed from: g */
    public final Rom m6234g() {
        return (Rom) this.f35042b.getValue();
    }

    /* renamed from: g */
    public final void m6233g(@NotNull LifecycleOwner owner) {
        Intrinsics.m3921d(owner, "owner");
        m6253a().put(String.valueOf(owner.hashCode()), true);
    }

    /* renamed from: h */
    public final Map<String, BarConfig> m6232h() {
        return (Map) this.f35049i.getValue();
    }

    /* renamed from: h */
    public final void m6231h(@NotNull LifecycleOwner owner) {
        Intrinsics.m3921d(owner, "owner");
        m6240d().put(String.valueOf(owner.hashCode()), true);
    }

    /* renamed from: i */
    public final Map<String, Boolean> m6230i() {
        return (Map) this.f35045e.getValue();
    }

    /* renamed from: i */
    public final void m6229i(@NotNull LifecycleOwner owner) {
        Intrinsics.m3921d(owner, "owner");
        m6236f().put(String.valueOf(owner.hashCode()), true);
    }

    /* renamed from: j */
    public final void m6228j(@NotNull LifecycleOwner owner) {
        Intrinsics.m3921d(owner, "owner");
        m6230i().put(String.valueOf(owner.hashCode()), true);
    }

    /* renamed from: k */
    public final void m6227k(@NotNull LifecycleOwner owner) {
        Intrinsics.m3921d(owner, "owner");
        String valueOf = String.valueOf(owner.hashCode());
        m6230i().remove(valueOf);
        m6236f().remove(valueOf);
        m6253a().remove(valueOf);
        m6240d().remove(valueOf);
        m6232h().remove(valueOf);
        m6238e().remove(valueOf);
    }

    /* renamed from: a */
    public final boolean m6249a(@NotNull LifecycleOwner owner) {
        Intrinsics.m3921d(owner, "owner");
        Boolean bool = m6253a().get(String.valueOf(owner.hashCode()));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: b */
    public final boolean m6245b(@NotNull LifecycleOwner owner) {
        Intrinsics.m3921d(owner, "owner");
        Boolean bool = m6240d().get(String.valueOf(owner.hashCode()));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: a */
    public final void m6250a(@NotNull FragmentActivity activity) {
        Intrinsics.m3921d(activity, "activity");
        m6242c(activity);
        m6246b(activity);
    }

    /* renamed from: b */
    public final void m6246b(@NotNull FragmentActivity activity) {
        Intrinsics.m3921d(activity, "activity");
        BarConfig c = m6241c((LifecycleOwner) activity);
        c.m6215a().m6221a(Activity.m6169d(activity));
        c.m6212b(m6252a(c.m6215a().m6220b()));
        m6248a(activity, c);
    }

    @NotNull
    /* renamed from: c */
    public final BarConfig m6241c(@NotNull LifecycleOwner owner) {
        Intrinsics.m3921d(owner, "owner");
        BarConfig barConfig = m6238e().get(String.valueOf(owner.hashCode()));
        return barConfig != null ? barConfig : BarConfig.f35065a.m6208a();
    }

    /* renamed from: a */
    public final void m6248a(@NotNull LifecycleOwner owner, @NotNull BarConfig config) {
        Intrinsics.m3921d(owner, "owner");
        Intrinsics.m3921d(config, "config");
        m6238e().put(String.valueOf(owner.hashCode()), config);
    }

    /* renamed from: b */
    public final void m6244b(@NotNull LifecycleOwner owner, @NotNull BarConfig config) {
        Intrinsics.m3921d(owner, "owner");
        Intrinsics.m3921d(config, "config");
        m6232h().put(String.valueOf(owner.hashCode()), config);
    }

    public /* synthetic */ UltimateBarXManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
