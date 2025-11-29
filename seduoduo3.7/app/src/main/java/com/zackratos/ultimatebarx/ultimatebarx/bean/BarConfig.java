package com.zackratos.ultimatebarx.ultimatebarx.bean;

import android.os.Build;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BarConfig.kt */
/* loaded from: classes2.dex */
public final class BarConfig {

    /* renamed from: a */
    public static final Companion f35065a = new Companion(null);

    /* renamed from: b */
    public boolean f35066b;
    @NotNull

    /* renamed from: c */
    public BarBackground f35067c;

    /* renamed from: d */
    public boolean f35068d;
    @NotNull

    /* renamed from: e */
    public BarBackground f35069e;

    /* compiled from: BarConfig.kt */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        /* renamed from: a */
        public final BarConfig m6208a() {
            BarConfig barConfig = new BarConfig();
            barConfig.m6215a().m6222a();
            barConfig.m6210d().m6222a();
            barConfig.m6214a(true);
            barConfig.m6212b(false);
            return barConfig;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public BarConfig() {
        BarBackground e = BarBackground.m6217e();
        Intrinsics.m3932a((Object) e, "BarBackground.newInstance()");
        this.f35067c = e;
        BarBackground e2 = BarBackground.m6217e();
        Intrinsics.m3932a((Object) e2, "BarBackground.newInstance()");
        this.f35069e = e2;
    }

    /* renamed from: a */
    public final void m6214a(boolean z) {
        this.f35066b = z;
    }

    /* renamed from: b */
    public final boolean m6213b() {
        return this.f35066b;
    }

    /* renamed from: c */
    public final boolean m6211c() {
        return this.f35068d;
    }

    @NotNull
    /* renamed from: d */
    public final BarBackground m6210d() {
        return this.f35069e;
    }

    @NotNull
    /* renamed from: e */
    public final BarConfig m6209e() {
        this.f35066b = false;
        this.f35067c.m6216f();
        return this;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof BarConfig)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        BarConfig barConfig = (BarConfig) obj;
        return this.f35068d == barConfig.f35068d && Intrinsics.m3933a(this.f35067c, barConfig.f35067c) && Intrinsics.m3933a(this.f35069e, barConfig.f35069e) && this.f35066b == barConfig.f35066b;
    }

    public int hashCode() {
        return Build.VERSION.SDK_INT >= 19 ? Objects.hash(Boolean.valueOf(this.f35068d), Boolean.valueOf(this.f35066b), this.f35067c, this.f35069e) : super.hashCode();
    }

    @NotNull
    /* renamed from: a */
    public final BarBackground m6215a() {
        return this.f35067c;
    }

    /* renamed from: b */
    public final void m6212b(boolean z) {
        this.f35068d = z;
    }
}
