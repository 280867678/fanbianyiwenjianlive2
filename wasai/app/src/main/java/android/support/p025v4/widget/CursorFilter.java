package android.support.p025v4.widget;

import android.database.Cursor;
import android.widget.Filter;

/* renamed from: android.support.v4.widget.e */
/* loaded from: classes.dex */
class CursorFilter extends Filter {

    /* renamed from: a */
    AbstractC0500a f2548a;

    /* compiled from: CursorFilter.java */
    /* renamed from: android.support.v4.widget.e$a */
    /* loaded from: classes.dex */
    interface AbstractC0500a {
        /* renamed from: a */
        Cursor mo23538a();

        /* renamed from: a */
        Cursor mo22035a(CharSequence charSequence);

        /* renamed from: a */
        void mo22042a(Cursor cursor);

        /* renamed from: c */
        CharSequence mo22028c(Cursor cursor);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CursorFilter(AbstractC0500a aVar) {
        this.f2548a = aVar;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f2548a.mo22028c((Cursor) obj);
    }

    @Override // android.widget.Filter
    protected Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor a = this.f2548a.mo22035a(charSequence);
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
        Cursor a = this.f2548a.mo23538a();
        if (filterResults.values != null && filterResults.values != a) {
            this.f2548a.mo22042a((Cursor) filterResults.values);
        }
    }
}
