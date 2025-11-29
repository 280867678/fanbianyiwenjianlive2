package com.limit.cache.p343f;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.basics.frame.bean.BaseEntity;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p244l.p245a.p246e.AbstractC3183d;
import p063c.p244l.p245a.p246e.C3182c;
import p397d.p398a.AbstractC7252g;
import p397d.p398a.AbstractC7254h;

/* renamed from: com.limit.cache.f.d */
/* loaded from: classes.dex */
public final class C5584d {

    /* renamed from: a */
    public static final C5584d f23406a = new C5584d();

    /* renamed from: com.limit.cache.f.d$a */
    /* loaded from: classes.dex */
    public static final class C5585a extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ Activity f23407d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5585a(Activity activity) {
            super(activity, false);
            this.f23407d = activity;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
        }
    }

    /* renamed from: com.limit.cache.f.d$b */
    /* loaded from: classes.dex */
    public static final class C5586b extends AbstractC3183d<Object> {

        /* renamed from: d */
        final /* synthetic */ Context f23408d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5586b(Context context) {
            super((Activity) context, false);
            this.f23408d = context;
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: g */
        protected void mo5611g(Object obj) {
        }
    }

    /* renamed from: com.limit.cache.f.d$c */
    /* loaded from: classes.dex */
    public static final class C5587c extends AbstractC3183d<Object> {

        /* renamed from: d */
        final /* synthetic */ Context f23409d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5587c(Context context) {
            super((Activity) context, false);
            this.f23409d = context;
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: g */
        protected void mo5611g(Object obj) {
        }
    }

    /* renamed from: com.limit.cache.f.d$d */
    /* loaded from: classes.dex */
    public static final class C5588d extends AbstractC3183d<Object> {

        /* renamed from: d */
        final /* synthetic */ Context f23410d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5588d(Context context) {
            super((Activity) context, false);
            this.f23410d = context;
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: g */
        protected void mo5611g(Object obj) {
        }
    }

    private C5584d() {
    }

    /* renamed from: a */
    public final void m7850a(Activity activity, String str) {
        AbstractC7252g<BaseEntity<Object>> m7872q1;
        AbstractC7254h m2583k;
        if (TextUtils.isEmpty(str) || (m7872q1 = C5594i.m7839b().m7872q1(str)) == null || (m2583k = m7872q1.m2583k(C1493w.m21634f((RxAppCompatActivity) activity))) == null) {
            return;
        }
        m2583k.mo2505d(new C5585a(activity));
    }

    /* renamed from: b */
    public final void m7849b(Context context, String str) {
        if (str == null) {
            return;
        }
        AbstractC7252g<BaseEntity<Object>> m15929j = C3182c.m15947d().m15929j(str);
        Objects.requireNonNull(context, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
        m15929j.m2583k(C1493w.m21634f((RxAppCompatActivity) context)).mo2505d(new C5586b(context));
    }

    /* renamed from: c */
    public final void m7848c(Context context, String str) {
        if (str == null) {
            return;
        }
        AbstractC7252g<BaseEntity<Object>> m15921r = C3182c.m15947d().m15921r(str);
        Objects.requireNonNull(context, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
        m15921r.m2583k(C1493w.m21634f((RxAppCompatActivity) context)).mo2505d(new C5587c(context));
    }

    /* renamed from: d */
    public final void m7847d(Context context, String str) {
        if (str == null) {
            return;
        }
        AbstractC7252g<BaseEntity<Object>> m7948N = C5594i.m7839b().m7948N("30", str, "android");
        Objects.requireNonNull(context, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
        m7948N.m2583k(C1493w.m21634f((RxAppCompatActivity) context)).mo2505d(new C5588d(context));
    }
}
