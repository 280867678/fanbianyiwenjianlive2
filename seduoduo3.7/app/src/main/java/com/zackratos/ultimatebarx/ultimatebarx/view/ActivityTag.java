package com.zackratos.ultimatebarx.ultimatebarx.view;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityTag.kt */
/* loaded from: classes2.dex */
public final class ActivityTag implements Tag {

    /* renamed from: a */
    public static final Companion f35080a = new Companion(null);
    @NotNull

    /* renamed from: b */
    public final String f35081b;
    @NotNull

    /* renamed from: c */
    public final String f35082c;

    /* compiled from: ActivityTag.kt */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        /* renamed from: a */
        public final ActivityTag m6148a() {
            return Holder.f35084b.m6147a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: ActivityTag.kt */
    /* loaded from: classes2.dex */
    private static final class Holder {

        /* renamed from: b */
        public static final Holder f35084b = new Holder();
        @NotNull

        /* renamed from: a */
        public static final ActivityTag f35083a = new ActivityTag(null);

        @NotNull
        /* renamed from: a */
        public final ActivityTag m6147a() {
            return f35083a;
        }
    }

    public ActivityTag() {
        this.f35081b = "com.zackratos.ultimatebarx.ultimatebarx_activity_status_bar";
        this.f35082c = "com.zackratos.ultimatebarx.ultimatebarx_activity_navigation_bar";
    }

    @Override // com.zackratos.ultimatebarx.ultimatebarx.view.Tag
    @NotNull
    /* renamed from: a */
    public String mo6140a() {
        return this.f35082c;
    }

    @Override // com.zackratos.ultimatebarx.ultimatebarx.view.Tag
    @NotNull
    /* renamed from: b */
    public String mo6139b() {
        return this.f35081b;
    }

    public /* synthetic */ ActivityTag(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
