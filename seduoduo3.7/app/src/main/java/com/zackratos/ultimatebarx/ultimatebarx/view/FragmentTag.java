package com.zackratos.ultimatebarx.ultimatebarx.view;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: FragmentTag.kt */
/* loaded from: classes2.dex */
public final class FragmentTag implements Tag {

    /* renamed from: a */
    public static final Companion f35087a = new Companion(null);
    @NotNull

    /* renamed from: b */
    public final String f35088b;
    @NotNull

    /* renamed from: c */
    public final String f35089c;

    /* compiled from: FragmentTag.kt */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        /* renamed from: a */
        public final FragmentTag m6144a() {
            return Holder.f35091b.m6143a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: FragmentTag.kt */
    /* loaded from: classes2.dex */
    private static final class Holder {

        /* renamed from: b */
        public static final Holder f35091b = new Holder();
        @NotNull

        /* renamed from: a */
        public static final FragmentTag f35090a = new FragmentTag(null);

        @NotNull
        /* renamed from: a */
        public final FragmentTag m6143a() {
            return f35090a;
        }
    }

    public FragmentTag() {
        this.f35088b = "com.zackratos.ultimatebarx.ultimatebarx_fragment_status_bar";
        this.f35089c = "com.zackratos.ultimatebarx.ultimatebarx_fragment_navigation_bar";
    }

    @Override // com.zackratos.ultimatebarx.ultimatebarx.view.Tag
    @NotNull
    /* renamed from: a */
    public String mo6140a() {
        return this.f35089c;
    }

    @Override // com.zackratos.ultimatebarx.ultimatebarx.view.Tag
    @NotNull
    /* renamed from: b */
    public String mo6139b() {
        return this.f35088b;
    }

    public /* synthetic */ FragmentTag(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
