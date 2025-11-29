package p063c.p089d.p090a.p093l;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.AbstractC0579r;
import androidx.fragment.app.Fragment;
import com.basics.frame.activity.SingleFragmentActivity;
import p063c.p089d.p090a.C1434a;
import p421f.C7135j;
import p421f.C7145r;
import p421f.p435x.p436b.AbstractC7240p;
import p421f.p435x.p437c.C7259j;
import p421f.p435x.p437c.C7261l;

/* renamed from: c.d.a.l.o */
/* loaded from: classes.dex */
public final class C1469o {

    /* renamed from: a */
    public static final C1469o f6868a = new C1469o();

    /* renamed from: c.d.a.l.o$a */
    /* loaded from: classes.dex */
    public /* synthetic */ class C1470a extends C7259j implements AbstractC7240p<AbstractC0557j, Integer, C7145r> {

        /* renamed from: j */
        final /* synthetic */ Fragment f6869j;

        /* renamed from: k */
        final /* synthetic */ C7135j<String, Object> f6870k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1470a(Fragment fragment, C7135j<String, ? extends Object> c7135j) {
            super(2, C7261l.C7262a.class, "func", "startNewFragmentActivity$func(Landroidx/fragment/app/Fragment;Lkotlin/Pair;Landroidx/fragment/app/FragmentManager;I)V", 0);
            this.f6869j = fragment;
            this.f6870k = c7135j;
        }

        @Override // p421f.p435x.p436b.AbstractC7240p
        /* renamed from: c */
        public /* bridge */ /* synthetic */ C7145r mo1882c(AbstractC0557j abstractC0557j, Integer num) {
            m20643h(abstractC0557j, num.intValue());
            return C7145r.f29143a;
        }

        /* renamed from: h */
        public final void m20643h(AbstractC0557j abstractC0557j, int i) {
            C7261l.m1863e(abstractC0557j, "p0");
            C1469o.m20644d(this.f6869j, this.f6870k, abstractC0557j, i);
        }
    }

    private C1469o() {
    }

    /* renamed from: c */
    public static /* synthetic */ void m20645c(C1469o c1469o, Context context, Fragment fragment, int i, C7135j c7135j, View view, int i2, Object obj) {
        c1469o.m20646b(context, fragment, (i2 & 2) != 0 ? 1 : i, (i2 & 4) != 0 ? null : c7135j, (i2 & 8) != 0 ? null : view);
    }

    /* renamed from: d */
    public static final void m20644d(Fragment fragment, C7135j<String, ? extends Object> c7135j, AbstractC0557j abstractC0557j, int i) {
        AbstractC0579r m24163i = abstractC0557j.m24163i();
        C7261l.m1864d(m24163i, "fragmentManager.beginTransaction()");
        m24163i.m24049q(i, fragment);
        if (c7135j != null) {
            Bundle bundle = new Bundle();
            bundle.putParcelable(c7135j.m2078c(), (Parcelable) c7135j.m2077d());
            fragment.setArguments(bundle);
        }
        m24163i.mo24058h();
    }

    /* renamed from: b */
    public final void m20646b(Context context, Fragment fragment, int i, C7135j<String, ? extends Object> c7135j, View view) {
        C7261l.m1863e(context, "<this>");
        C7261l.m1863e(fragment, "fragment");
        SingleFragmentActivity.C3323a c3323a = SingleFragmentActivity.f13546u;
        c3323a.m14619a(new C1470a(fragment, c7135j));
        c3323a.m14618b(i);
        if (view == null) {
            context.startActivity(new Intent(context, SingleFragmentActivity.class));
            return;
        }
        context.startActivity(new Intent(context, SingleFragmentActivity.class));
        ((Activity) context).overridePendingTransition(C1434a.f6621a, C1434a.f6622b);
    }
}
