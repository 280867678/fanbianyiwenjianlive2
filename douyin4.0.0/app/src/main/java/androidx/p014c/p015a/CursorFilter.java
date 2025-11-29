package androidx.p014c.p015a;

import android.database.Cursor;
import android.widget.Filter;

/* renamed from: androidx.c.a.b */
/* loaded from: classes.dex */
class CursorFilter extends Filter {

    /* renamed from: a */
    AbstractC0298a f1849a;

    /* compiled from: CursorFilter.java */
    /* renamed from: androidx.c.a.b$a */
    /* loaded from: classes.dex */
    interface AbstractC0298a {
        /* renamed from: a */
        Cursor mo42166a(CharSequence charSequence);

        /* renamed from: a */
        void mo42167a(Cursor cursor);

        /* renamed from: b */
        CharSequence mo42150b(Cursor cursor);

        /* renamed from: c */
        Cursor mo42165c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CursorFilter(AbstractC0298a aVar) {
        this.f1849a = aVar;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f1849a.mo42150b((Cursor) obj);
    }

    @Override // android.widget.Filter
    protected Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor a = this.f1849a.mo42166a(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (a != null) {
            filterResults.count = a.getCount();
            filterResults.values = a;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor c = this.f1849a.mo42165c();
        if (filterResults.values != null && filterResults.values != c) {
            this.f1849a.mo42167a((Cursor) filterResults.values);
        }
    }
}
