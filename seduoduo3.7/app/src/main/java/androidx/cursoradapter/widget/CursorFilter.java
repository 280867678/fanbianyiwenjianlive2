package androidx.cursoradapter.widget;

import android.database.Cursor;
import android.widget.Filter;

/* loaded from: classes.dex */
public class CursorFilter extends Filter {

    /* renamed from: a */
    public CursorFilterClient f3858a;

    /* loaded from: classes.dex */
    interface CursorFilterClient {
        /* renamed from: a */
        Cursor mo39160a();

        /* renamed from: a */
        Cursor mo39158a(CharSequence charSequence);

        /* renamed from: a */
        void mo39159a(Cursor cursor);

        CharSequence convertToString(Cursor cursor);
    }

    public CursorFilter(CursorFilterClient cursorFilterClient) {
        this.f3858a = cursorFilterClient;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f3858a.convertToString((Cursor) obj);
    }

    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor a = this.f3858a.mo39158a(charSequence);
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
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor a = this.f3858a.mo39160a();
        Object obj = filterResults.values;
        if (obj != null && obj != a) {
            this.f3858a.mo39159a((Cursor) obj);
        }
    }
}
