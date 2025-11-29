package p006b.p040h.p041a;

import android.database.Cursor;
import android.widget.Filter;

/* renamed from: b.h.a.b */
/* loaded from: classes.dex */
class C1168b extends Filter {

    /* renamed from: a */
    AbstractC1169a f5814a;

    /* renamed from: b.h.a.b$a */
    /* loaded from: classes.dex */
    interface AbstractC1169a {
        /* renamed from: a */
        void mo21456a(Cursor cursor);

        /* renamed from: b */
        Cursor mo21455b();

        /* renamed from: c */
        CharSequence mo21454c(Cursor cursor);

        /* renamed from: d */
        Cursor mo21453d(CharSequence charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1168b(AbstractC1169a abstractC1169a) {
        this.f5814a = abstractC1169a;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f5814a.mo21454c((Cursor) obj);
    }

    @Override // android.widget.Filter
    protected Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor mo21453d = this.f5814a.mo21453d(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (mo21453d != null) {
            filterResults.count = mo21453d.getCount();
        } else {
            filterResults.count = 0;
            mo21453d = null;
        }
        filterResults.values = mo21453d;
        return filterResults;
    }

    @Override // android.widget.Filter
    protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor mo21455b = this.f5814a.mo21455b();
        Object obj = filterResults.values;
        if (obj == null || obj == mo21455b) {
            return;
        }
        this.f5814a.mo21456a((Cursor) obj);
    }
}
