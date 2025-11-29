package com.limit.cache.p338f;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.basics.frame.bean.BaseEntity;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p242k.p243a.p244e.AbstractC3159d;
import p063c.p242k.p243a.p244e.C3158c;
import p392d.p393a.AbstractC6910g;
import p392d.p393a.AbstractC6912h;

/* renamed from: com.limit.cache.f.d */
/* loaded from: classes.dex */
public final class C5472d {

    /* renamed from: a */
    public static final C5472d f23102a = new C5472d();

    /* renamed from: com.limit.cache.f.d$a */
    /* loaded from: classes.dex */
    public static final class C5473a extends AbstractC5471c<Object> {

        /* renamed from: d */
        final /* synthetic */ Activity f23103d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5473a(Activity activity) {
            super(activity, false);
            this.f23103d = activity;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
        }
    }

    /* renamed from: com.limit.cache.f.d$b */
    /* loaded from: classes.dex */
    public static final class C5474b extends AbstractC3159d<Object> {

        /* renamed from: d */
        final /* synthetic */ Context f23104d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5474b(Context context) {
            super((Activity) context, false);
            this.f23104d = context;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: g */
        protected void mo5436g(Object obj) {
        }
    }

    /* renamed from: com.limit.cache.f.d$c */
    /* loaded from: classes.dex */
    public static final class C5475c extends AbstractC3159d<Object> {

        /* renamed from: d */
        final /* synthetic */ Context f23105d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5475c(Context context) {
            super((Activity) context, false);
            this.f23105d = context;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: e */
        public void mo5438e(String str) {
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: g */
        protected void mo5436g(Object obj) {
        }
    }

    /* renamed from: com.limit.cache.f.d$d */
    /* loaded from: classes.dex */
    public static final class C5476d extends AbstractC3159d<Object> {

        /* renamed from: d */
        final /* synthetic */ Context f23106d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5476d(Context context) {
            super((Activity) context, false);
            this.f23106d = context;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: e */
        public void mo5438e(String str) {
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: g */
        protected void mo5436g(Object obj) {
        }
    }

    private C5472d() {
    }

    /* renamed from: a */
    public final void m7112a(Activity activity, String str) {
        AbstractC6910g<BaseEntity<Object>> m7174T0;
        AbstractC6912h m2454k;
        if (TextUtils.isEmpty(str) || (m7174T0 = C5482i.m7101b().m7174T0(str)) == null || (m2454k = m7174T0.m2454k(C1477v.m20621f((RxAppCompatActivity) activity))) == null) {
            return;
        }
        m2454k.mo2376d(new C5473a(activity));
    }

    /* renamed from: b */
    public final void m7111b(Context context, String str) {
        if (str == null) {
            return;
        }
        AbstractC6910g<BaseEntity<Object>> m14937f = C3158c.m14947c().m14937f(str);
        Objects.requireNonNull(context, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
        m14937f.m2454k(C1477v.m20621f((RxAppCompatActivity) context)).mo2376d(new C5474b(context));
    }

    /* renamed from: c */
    public final void m7110c(Context context, String str) {
        if (str == null) {
            return;
        }
        AbstractC6910g<BaseEntity<Object>> m14931l = C3158c.m14947c().m14931l(str);
        Objects.requireNonNull(context, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
        m14931l.m2454k(C1477v.m20621f((RxAppCompatActivity) context)).mo2376d(new C5475c(context));
    }

    /* renamed from: d */
    public final void m7109d(Context context, String str) {
        if (str == null) {
            return;
        }
        AbstractC6910g<BaseEntity<Object>> m7201G = C5482i.m7101b().m7201G("30", str, "android");
        Objects.requireNonNull(context, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
        m7201G.m2454k(C1477v.m20621f((RxAppCompatActivity) context)).mo2376d(new C5476d(context));
    }
}
