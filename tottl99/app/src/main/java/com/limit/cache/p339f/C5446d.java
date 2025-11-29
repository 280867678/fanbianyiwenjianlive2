package com.limit.cache.p339f;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.basics.frame.bean.BaseEntity;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p242k.p243a.p244e.AbstractC3141d;
import p063c.p242k.p243a.p244e.C3140c;
import p393d.p394a.AbstractC6883g;
import p393d.p394a.AbstractC6885h;

/* renamed from: com.limit.cache.f.d */
/* loaded from: classes.dex */
public final class C5446d {

    /* renamed from: a */
    public static final C5446d f20950a = new C5446d();

    /* renamed from: com.limit.cache.f.d$a */
    /* loaded from: classes.dex */
    public static final class C5447a extends AbstractC5445c<Object> {

        /* renamed from: d */
        final /* synthetic */ Activity f20951d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5447a(Activity activity) {
            super(activity, false);
            this.f20951d = activity;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
        }
    }

    /* renamed from: com.limit.cache.f.d$b */
    /* loaded from: classes.dex */
    public static final class C5448b extends AbstractC3141d<Object> {

        /* renamed from: d */
        final /* synthetic */ Context f20952d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5448b(Context context) {
            super((Activity) context, false);
            this.f20952d = context;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: g */
        protected void mo10577g(Object obj) {
        }
    }

    /* renamed from: com.limit.cache.f.d$c */
    /* loaded from: classes.dex */
    public static final class C5449c extends AbstractC3141d<Object> {

        /* renamed from: d */
        final /* synthetic */ Context f20953d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5449c(Context context) {
            super((Activity) context, false);
            this.f20953d = context;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: e */
        public void mo10575e(String str) {
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: g */
        protected void mo10577g(Object obj) {
        }
    }

    /* renamed from: com.limit.cache.f.d$d */
    /* loaded from: classes.dex */
    public static final class C5450d extends AbstractC3141d<Object> {

        /* renamed from: d */
        final /* synthetic */ Context f20954d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5450d(Context context) {
            super((Activity) context, false);
            this.f20954d = context;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: e */
        public void mo10575e(String str) {
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: g */
        protected void mo10577g(Object obj) {
        }
    }

    private C5446d() {
    }

    /* renamed from: a */
    public final void mo21078a(Activity activity, String str) {
        AbstractC6883g<BaseEntity<Object>> mo21017T0;
        AbstractC6885h mo24599k;
        if (TextUtils.isEmpty(str) || (mo21017T0 = C5456i.m24297b().mo21017T0(str)) == null || (mo24599k = mo21017T0.mo24599k(C1459v.m7424f((RxAppCompatActivity) activity))) == null) {
            return;
        }
        mo24599k.mo24598d(new C5447a(activity));
    }

    /* renamed from: b */
    public final void mo21079b(Context context, String str) {
        if (str == null) {
            return;
        }
        AbstractC6883g<BaseEntity<Object>> mo10585f = C3140c.m14823c().mo10585f(str);
        Objects.requireNonNull(context, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
        mo10585f.mo24599k(C1459v.m7424f((RxAppCompatActivity) context)).mo24598d(new C5448b(context));
    }

    /* renamed from: c */
    public final void mo21080c(Context context, String str) {
        if (str == null) {
            return;
        }
        AbstractC6883g<BaseEntity<Object>> mo10591l = C3140c.m14823c().mo10591l(str);
        Objects.requireNonNull(context, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
        mo10591l.mo24599k(C1459v.m7424f((RxAppCompatActivity) context)).mo24598d(new C5449c(context));
    }

    /* renamed from: d */
    public final void mo21081d(Context context, String str) {
        if (str == null) {
            return;
        }
        AbstractC6883g<BaseEntity<Object>> mo20990G = C5456i.m24297b().mo20990G("30", str, "android");
        Objects.requireNonNull(context, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
        mo20990G.mo24599k(C1459v.m7424f((RxAppCompatActivity) context)).mo24598d(new C5450d(context));
    }
}
