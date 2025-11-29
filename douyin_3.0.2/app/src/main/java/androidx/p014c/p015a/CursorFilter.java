package androidx.p014c.p015a;

import android.database.Cursor;
import android.widget.Filter;

/* renamed from: androidx.c.a.b */
/* loaded from: classes.dex */
class CursorFilter extends Filter {

    /* renamed from: a */
    AbstractC0293a f1857a;

    /* compiled from: CursorFilter.java */
    /* renamed from: androidx.c.a.b$a */
    /* loaded from: classes.dex */
    interface AbstractC0293a {
        /* renamed from: a */
        Cursor mo37244a(CharSequence charSequence);

        /* renamed from: a */
        void mo37245a(Cursor cursor);

        /* renamed from: b */
        CharSequence mo37228b(Cursor cursor);

        /* renamed from: c */
        Cursor mo37243c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CursorFilter(AbstractC0293a aVar) {
        this.f1857a = aVar;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f1857a.mo37228b((Cursor) obj);
    }

    @Override // android.widget.Filter
    protected Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor a = this.f1857a.mo37244a(charSequence);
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
        Cursor c = this.f1857a.mo37243c();
        if (filterResults.values != null && filterResults.values != c) {
            this.f1857a.mo37245a((Cursor) filterResults.values);
        }
    }
}
