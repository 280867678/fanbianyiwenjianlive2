package p063c.p089d.p090a.p093l;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.AbstractC0568r;
import androidx.fragment.app.Fragment;
import com.basics.frame.activity.SingleFragmentActivity;
import p063c.p089d.p090a.C1416a;
import p423f.C7108j;
import p423f.C7118r;
import p423f.p437x.p438b.AbstractC7213p;
import p423f.p437x.p439c.C7232j;
import p423f.p437x.p439c.C7234l;

/* renamed from: c.d.a.l.o */
/* loaded from: classes.dex */
public final class C1451o {

    /* renamed from: a */
    public static final C1451o f6862a = new C1451o();

    /* renamed from: c.d.a.l.o$a */
    /* loaded from: classes.dex */
    public /* synthetic */ class C1452a extends C7232j implements AbstractC7213p<AbstractC0546j, Integer, C7118r> {

        /* renamed from: j */
        final /* synthetic */ Fragment f6863j;

        /* renamed from: k */
        final /* synthetic */ C7108j<String, Object> f6864k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1452a(Fragment fragment, C7108j<String, ? extends Object> c7108j) {
            super(2, C7234l.C7235a.class, "func", "startNewFragmentActivity$func(Landroidx/fragment/app/Fragment;Lkotlin/Pair;Landroidx/fragment/app/FragmentManager;I)V", 0);
            this.f6863j = fragment;
            this.f6864k = c7108j;
        }

        @Override // p423f.p437x.p438b.AbstractC7213p
        /* renamed from: c */
        public /* bridge */ /* synthetic */ C7118r mo6776c(AbstractC0546j abstractC0546j, Integer num) {
            mo6777h(abstractC0546j, num.intValue());
            return C7118r.f26294a;
        }

        /* renamed from: h */
        public final void mo6777h(AbstractC0546j abstractC0546j, int i) {
            C7234l.m30617e(abstractC0546j, "p0");
            C1451o.m7399d(this.f6863j, this.f6864k, abstractC0546j, i);
        }
    }

    private C1451o() {
    }

    /* renamed from: c */
    public static /* synthetic */ void m7398c(C1451o c1451o, Context context, Fragment fragment, int i, C7108j c7108j, View view, int i2, Object obj) {
        c1451o.mo6775b(context, fragment, (i2 & 2) != 0 ? 1 : i, (i2 & 4) != 0 ? null : c7108j, (i2 & 8) != 0 ? null : view);
    }

    /* renamed from: d */
    public static final void m7399d(Fragment fragment, C7108j<String, ? extends Object> c7108j, AbstractC0546j abstractC0546j, int i) {
        AbstractC0568r mo3359i = abstractC0546j.mo3359i();
        C7234l.m30616d(mo3359i, "fragmentManager.beginTransaction()");
        mo3359i.mo3476q(i, fragment);
        if (c7108j != null) {
            Bundle bundle = new Bundle();
            bundle.putParcelable(c7108j.mo24823c(), (Parcelable) c7108j.mo24824d());
            fragment.setArguments(bundle);
        }
        mo3359i.mo3233h();
    }

    /* renamed from: b */
    public final void mo6775b(Context context, Fragment fragment, int i, C7108j<String, ? extends Object> c7108j, View view) {
        C7234l.m30617e(context, "<this>");
        C7234l.m30617e(fragment, "fragment");
        SingleFragmentActivity.C3305a c3305a = SingleFragmentActivity.f13540u;
        c3305a.mo12184a(new C1452a(fragment, c7108j));
        c3305a.mo12185b(i);
        if (view == null) {
            context.startActivity(new Intent(context, SingleFragmentActivity.class));
            return;
        }
        context.startActivity(new Intent(context, SingleFragmentActivity.class));
        ((Activity) context).overridePendingTransition(C1416a.f6615a, C1416a.f6616b);
    }
}
