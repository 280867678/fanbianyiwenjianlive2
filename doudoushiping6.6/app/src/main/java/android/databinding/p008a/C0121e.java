package android.databinding.p008a;

import android.databinding.AbstractC0170d;
import android.databinding.AbstractC0173g;
import android.databinding.AbstractC0174h;
import android.databinding.AbstractC0180m;
import android.databinding.AbstractC0181n;
import android.databinding.AbstractC0182o;
import android.support.annotation.RestrictTo;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;

@AbstractC0174h(m72308a = {@AbstractC0173g(m72311a = AdapterView.class, m72310b = "android:onItemClick", m72309c = "setOnItemClickListener"), @AbstractC0173g(m72311a = AdapterView.class, m72310b = "android:onItemLongClick", m72309c = "setOnItemLongClickListener")})
@AbstractC0182o(m72272a = {@AbstractC0181n(m72276a = AdapterView.class, m72275b = "android:selectedItemPosition"), @AbstractC0181n(m72276a = AdapterView.class, m72275b = "android:selection", m72274c = "android:selectedItemPositionAttrChanged", m72273d = "getSelectedItemPosition")})
@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.e */
/* loaded from: classes3.dex */
public class C0121e {

    /* renamed from: android.databinding.a.e$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0122a {
        /* renamed from: a */
        void m72358a(AdapterView<?> adapterView, View view, int i, long j);
    }

    /* renamed from: android.databinding.a.e$c */
    /* loaded from: classes3.dex */
    public interface AbstractC0124c {
        /* renamed from: a */
        void m72357a(AdapterView<?> adapterView);
    }

    @AbstractC0170d(m72314a = {"android:selectedItemPosition"})
    /* renamed from: a */
    public static void m72363a(AdapterView adapterView, int i) {
        if (adapterView.getSelectedItemPosition() != i) {
            adapterView.setSelection(i);
        }
    }

    @AbstractC0170d(m72314a = {"android:selection"})
    /* renamed from: b */
    public static void m72360b(AdapterView adapterView, int i) {
        m72363a(adapterView, i);
    }

    @AbstractC0170d(m72314a = {"android:selectedItemPosition", "android:adapter"})
    /* renamed from: a */
    public static void m72362a(AdapterView adapterView, int i, Adapter adapter) {
        if (adapter != adapterView.getAdapter()) {
            adapterView.setAdapter(adapter);
            adapterView.setSelection(i);
        } else if (adapterView.getSelectedItemPosition() != i) {
            adapterView.setSelection(i);
        }
    }

    @AbstractC0170d(m72314a = {"android:selection", "android:adapter"})
    /* renamed from: b */
    public static void m72359b(AdapterView adapterView, int i, Adapter adapter) {
        m72362a(adapterView, i, adapter);
    }

    @AbstractC0170d(m72314a = {"android:onItemSelected", "android:onNothingSelected", "android:selectedItemPositionAttrChanged"}, m72313b = false)
    /* renamed from: a */
    public static void m72361a(AdapterView adapterView, AbstractC0122a aVar, AbstractC0124c cVar, AbstractC0180m mVar) {
        if (aVar == null && cVar == null && mVar == null) {
            adapterView.setOnItemSelectedListener(null);
        } else {
            adapterView.setOnItemSelectedListener(new C0123b(aVar, cVar, mVar));
        }
    }

    /* renamed from: android.databinding.a.e$b */
    /* loaded from: classes3.dex */
    public static class C0123b implements AdapterView.OnItemSelectedListener {

        /* renamed from: a */
        private final AbstractC0122a f159a;

        /* renamed from: b */
        private final AbstractC0124c f160b;

        /* renamed from: c */
        private final AbstractC0180m f161c;

        public C0123b(AbstractC0122a aVar, AbstractC0124c cVar, AbstractC0180m mVar) {
            this.f159a = aVar;
            this.f160b = cVar;
            this.f161c = mVar;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            AbstractC0122a aVar = this.f159a;
            if (aVar != null) {
                aVar.m72358a(adapterView, view, i, j);
            }
            AbstractC0180m mVar = this.f161c;
            if (mVar != null) {
                mVar.m72277a();
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
            AbstractC0124c cVar = this.f160b;
            if (cVar != null) {
                cVar.m72357a(adapterView);
            }
            AbstractC0180m mVar = this.f161c;
            if (mVar != null) {
                mVar.m72277a();
            }
        }
    }
}
