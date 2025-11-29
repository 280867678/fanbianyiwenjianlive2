package p006b.p040h.p041a;

import android.database.Cursor;
import android.widget.Filter;

/* renamed from: b.h.a.b */
/* loaded from: classes.dex */
class C1176b extends Filter {

    /* renamed from: a */
    AbstractC1177a f5799a;

    /* renamed from: b.h.a.b$a */
    /* loaded from: classes.dex */
    interface AbstractC1177a {
        /* renamed from: a */
        void mo22501a(Cursor cursor);

        /* renamed from: b */
        Cursor mo22500b();

        /* renamed from: c */
        CharSequence mo22499c(Cursor cursor);

        /* renamed from: d */
        Cursor mo22498d(CharSequence charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1176b(AbstractC1177a abstractC1177a) {
        this.f5799a = abstractC1177a;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f5799a.mo22499c((Cursor) obj);
    }

    @Override // android.widget.Filter
    protected Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor mo22498d = this.f5799a.mo22498d(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (mo22498d != null) {
            filterResults.count = mo22498d.getCount();
        } else {
            filterResults.count = 0;
            mo22498d = null;
        }
        filterResults.values = mo22498d;
        return filterResults;
    }

    @Override // android.widget.Filter
    protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor mo22500b = this.f5799a.mo22500b();
        Object obj = filterResults.values;
        if (obj == null || obj == mo22500b) {
            return;
        }
        this.f5799a.mo22501a((Cursor) obj);
    }
}
