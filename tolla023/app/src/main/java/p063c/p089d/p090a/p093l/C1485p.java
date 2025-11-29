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
import p063c.p089d.p090a.C1443a;
import p426f.C7477j;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7582p;
import p426f.p440x.p442c.C7601j;
import p426f.p440x.p442c.C7603l;

/* renamed from: c.d.a.l.p */
/* loaded from: classes.dex */
public final class C1485p {

    /* renamed from: a */
    public static final C1485p f6875a = new C1485p();

    /* renamed from: c.d.a.l.p$a */
    /* loaded from: classes.dex */
    public /* synthetic */ class C1486a extends C7601j implements AbstractC7582p<AbstractC0557j, Integer, C7487r> {

        /* renamed from: j */
        final /* synthetic */ Fragment f6876j;

        /* renamed from: k */
        final /* synthetic */ C7477j<String, Object> f6877k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1486a(Fragment fragment, C7477j<String, ? extends Object> c7477j) {
            super(2, C7603l.C7604a.class, "func", "startNewFragmentActivity$func(Landroidx/fragment/app/Fragment;Lkotlin/Pair;Landroidx/fragment/app/FragmentManager;I)V", 0);
            this.f6876j = fragment;
            this.f6877k = c7477j;
        }

        @Override // p426f.p440x.p441b.AbstractC7582p
        /* renamed from: c */
        public /* bridge */ /* synthetic */ C7487r mo1999c(AbstractC0557j abstractC0557j, Integer num) {
            m21657h(abstractC0557j, num.intValue());
            return C7487r.f29901a;
        }

        /* renamed from: h */
        public final void m21657h(AbstractC0557j abstractC0557j, int i) {
            C7603l.m1980e(abstractC0557j, "p0");
            C1485p.m21658d(this.f6876j, this.f6877k, abstractC0557j, i);
        }
    }

    private C1485p() {
    }

    /* renamed from: c */
    public static /* synthetic */ void m21659c(C1485p c1485p, Context context, Fragment fragment, int i, C7477j c7477j, View view, int i2, Object obj) {
        c1485p.m21660b(context, fragment, (i2 & 2) != 0 ? 1 : i, (i2 & 4) != 0 ? null : c7477j, (i2 & 8) != 0 ? null : view);
    }

    /* renamed from: d */
    public static final void m21658d(Fragment fragment, C7477j<String, ? extends Object> c7477j, AbstractC0557j abstractC0557j, int i) {
        AbstractC0579r m25198i = abstractC0557j.m25198i();
        C7603l.m1981d(m25198i, "fragmentManager.beginTransaction()");
        m25198i.m25084q(i, fragment);
        if (c7477j != null) {
            Bundle bundle = new Bundle();
            bundle.putParcelable(c7477j.m2202c(), (Parcelable) c7477j.m2201d());
            fragment.setArguments(bundle);
        }
        m25198i.mo25093h();
    }

    /* renamed from: b */
    public final void m21660b(Context context, Fragment fragment, int i, C7477j<String, ? extends Object> c7477j, View view) {
        C7603l.m1980e(context, "<this>");
        C7603l.m1980e(fragment, "fragment");
        SingleFragmentActivity.C3385a c3385a = SingleFragmentActivity.f13688u;
        c3385a.m15556a(new C1486a(fragment, c7477j));
        c3385a.m15555b(i);
        if (view == null) {
            context.startActivity(new Intent(context, SingleFragmentActivity.class));
            return;
        }
        context.startActivity(new Intent(context, SingleFragmentActivity.class));
        ((Activity) context).overridePendingTransition(C1443a.f6608a, C1443a.f6609b);
    }
}
