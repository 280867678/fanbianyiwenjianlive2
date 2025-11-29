package android.support.p025v4.widget;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.support.p025v4.widget.CursorFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.FilterQueryProvider;
import android.widget.Filterable;

/* renamed from: android.support.v4.widget.d */
/* loaded from: classes.dex */
public abstract class CursorAdapter extends BaseAdapter implements CursorFilter.AbstractC0500a, Filterable {

    /* renamed from: a */
    protected boolean f2537a;

    /* renamed from: b */
    protected boolean f2538b;

    /* renamed from: c */
    protected Cursor f2539c;

    /* renamed from: d */
    protected Context f2540d;

    /* renamed from: e */
    protected int f2541e;

    /* renamed from: f */
    protected C0498a f2542f;

    /* renamed from: g */
    protected DataSetObserver f2543g;

    /* renamed from: h */
    protected CursorFilter f2544h;

    /* renamed from: i */
    protected FilterQueryProvider f2545i;

    /* renamed from: a */
    public abstract View mo22043a(Context context, Cursor cursor, ViewGroup viewGroup);

    /* renamed from: a */
    public abstract void mo22038a(View view, Context context, Cursor cursor);

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    public CursorAdapter(Context context, Cursor cursor, boolean z) {
        m23541a(context, cursor, z ? 1 : 2);
    }

    /* renamed from: a */
    void m23541a(Context context, Cursor cursor, int i) {
        boolean z = false;
        if ((i & 1) == 1) {
            i |= 2;
            this.f2538b = true;
        } else {
            this.f2538b = false;
        }
        if (cursor != null) {
            z = true;
        }
        this.f2539c = cursor;
        this.f2537a = z;
        this.f2540d = context;
        this.f2541e = z ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i & 2) == 2) {
            this.f2542f = new C0498a();
            this.f2543g = new C0499b();
        } else {
            this.f2542f = null;
            this.f2543g = null;
        }
        if (z) {
            C0498a aVar = this.f2542f;
            if (aVar != null) {
                cursor.registerContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f2543g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    @Override // android.support.p025v4.widget.CursorFilter.AbstractC0500a
    /* renamed from: a */
    public Cursor mo23538a() {
        return this.f2539c;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f2537a || (cursor = this.f2539c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.f2537a || (cursor = this.f2539c) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.f2539c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (!this.f2537a || (cursor = this.f2539c) == null || !cursor.moveToPosition(i)) {
            return 0L;
        }
        return this.f2539c.getLong(this.f2541e);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.f2537a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        } else if (this.f2539c.moveToPosition(i)) {
            if (view == null) {
                view = mo22043a(this.f2540d, this.f2539c, viewGroup);
            }
            mo22038a(view, this.f2540d, this.f2539c);
            return view;
        } else {
            throw new IllegalStateException("couldn't move cursor to position " + i);
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.f2537a) {
            return null;
        }
        this.f2539c.moveToPosition(i);
        if (view == null) {
            view = mo23469b(this.f2540d, this.f2539c, viewGroup);
        }
        mo22038a(view, this.f2540d, this.f2539c);
        return view;
    }

    /* renamed from: b */
    public View mo23469b(Context context, Cursor cursor, ViewGroup viewGroup) {
        return mo22043a(context, cursor, viewGroup);
    }

    @Override // android.support.p025v4.widget.CursorFilter.AbstractC0500a
    /* renamed from: a */
    public void mo22042a(Cursor cursor) {
        Cursor b = m23539b(cursor);
        if (b != null) {
            b.close();
        }
    }

    /* renamed from: b */
    public Cursor m23539b(Cursor cursor) {
        Cursor cursor2 = this.f2539c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0498a aVar = this.f2542f;
            if (aVar != null) {
                cursor2.unregisterContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f2543g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f2539c = cursor;
        if (cursor != null) {
            C0498a aVar2 = this.f2542f;
            if (aVar2 != null) {
                cursor.registerContentObserver(aVar2);
            }
            DataSetObserver dataSetObserver2 = this.f2543g;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f2541e = cursor.getColumnIndexOrThrow("_id");
            this.f2537a = true;
            notifyDataSetChanged();
        } else {
            this.f2541e = -1;
            this.f2537a = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }

    @Override // android.support.p025v4.widget.CursorFilter.AbstractC0500a
    /* renamed from: c */
    public CharSequence mo22028c(Cursor cursor) {
        return cursor == null ? "" : cursor.toString();
    }

    @Override // android.support.p025v4.widget.CursorFilter.AbstractC0500a
    /* renamed from: a */
    public Cursor mo22035a(CharSequence charSequence) {
        FilterQueryProvider filterQueryProvider = this.f2545i;
        if (filterQueryProvider != null) {
            return filterQueryProvider.runQuery(charSequence);
        }
        return this.f2539c;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f2544h == null) {
            this.f2544h = new CursorFilter(this);
        }
        return this.f2544h;
    }

    /* renamed from: b */
    protected void m23540b() {
        Cursor cursor;
        if (this.f2538b && (cursor = this.f2539c) != null && !cursor.isClosed()) {
            this.f2537a = this.f2539c.requery();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CursorAdapter.java */
    /* renamed from: android.support.v4.widget.d$a */
    /* loaded from: classes.dex */
    public class C0498a extends ContentObserver {
        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        C0498a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            CursorAdapter.this.m23540b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CursorAdapter.java */
    /* renamed from: android.support.v4.widget.d$b */
    /* loaded from: classes.dex */
    public class C0499b extends DataSetObserver {
        C0499b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CursorAdapter dVar = CursorAdapter.this;
            dVar.f2537a = true;
            dVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            CursorAdapter dVar = CursorAdapter.this;
            dVar.f2537a = false;
            dVar.notifyDataSetInvalidated();
        }
    }
}
