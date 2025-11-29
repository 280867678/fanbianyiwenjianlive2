package p006b.p040h.p041a;

import android.database.Cursor;
import android.widget.Filter;

/* renamed from: b.h.a.b */
/* loaded from: classes.dex */
class C1150b extends Filter {

    /* renamed from: a */
    AbstractC1151a f5808a;

    /* renamed from: b.h.a.b$a */
    /* loaded from: classes.dex */
    interface AbstractC1151a {
        /* renamed from: a */
        void mo1625a(Cursor cursor);

        /* renamed from: b */
        Cursor mo6121b();

        /* renamed from: c */
        CharSequence mo1626c(Cursor cursor);

        /* renamed from: d */
        Cursor mo1627d(CharSequence charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1150b(AbstractC1151a abstractC1151a) {
        this.f5808a = abstractC1151a;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f5808a.mo1626c((Cursor) obj);
    }

    @Override // android.widget.Filter
    protected Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor mo1627d = this.f5808a.mo1627d(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (mo1627d != null) {
            filterResults.count = mo1627d.getCount();
        } else {
            filterResults.count = 0;
            mo1627d = null;
        }
        filterResults.values = mo1627d;
        return filterResults;
    }

    @Override // android.widget.Filter
    protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor mo6121b = this.f5808a.mo6121b();
        Object obj = filterResults.values;
        if (obj == null || obj == mo6121b) {
            return;
        }
        this.f5808a.mo1625a((Cursor) obj);
    }
}
