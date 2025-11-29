package a.i.a;

import a.i.a.b;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, b.a {

    /* renamed from: b  reason: collision with root package name */
    public boolean f970b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f971c;

    /* renamed from: d  reason: collision with root package name */
    public Cursor f972d;

    /* renamed from: e  reason: collision with root package name */
    public Context f973e;

    /* renamed from: f  reason: collision with root package name */
    public int f974f;

    /* renamed from: g  reason: collision with root package name */
    public C0019a f975g;
    public DataSetObserver h;
    public a.i.a.b i;

    /* renamed from: a.i.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0019a extends ContentObserver {
        public C0019a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            Cursor cursor;
            a aVar = a.this;
            if (aVar.f971c && (cursor = aVar.f972d) != null && !cursor.isClosed()) {
                aVar.f970b = aVar.f972d.requery();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f970b = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f970b = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z) {
        b bVar;
        boolean z2 = true;
        int i = z ? 1 : 2;
        if ((i & 1) == 1) {
            i |= 2;
            this.f971c = true;
        } else {
            this.f971c = false;
        }
        z2 = cursor == null ? false : z2;
        this.f972d = cursor;
        this.f970b = z2;
        this.f973e = context;
        this.f974f = z2 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i & 2) == 2) {
            this.f975g = new C0019a();
            bVar = new b();
        } else {
            bVar = null;
            this.f975g = null;
        }
        this.h = bVar;
        if (z2) {
            C0019a aVar = this.f975g;
            if (aVar != null) {
                cursor.registerContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.h;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract void a(View view, Context context, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.f972d;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                C0019a aVar = this.f975g;
                if (aVar != null) {
                    cursor2.unregisterContentObserver(aVar);
                }
                DataSetObserver dataSetObserver = this.h;
                if (dataSetObserver != null) {
                    cursor2.unregisterDataSetObserver(dataSetObserver);
                }
            }
            this.f972d = cursor;
            if (cursor != null) {
                C0019a aVar2 = this.f975g;
                if (aVar2 != null) {
                    cursor.registerContentObserver(aVar2);
                }
                DataSetObserver dataSetObserver2 = this.h;
                if (dataSetObserver2 != null) {
                    cursor.registerDataSetObserver(dataSetObserver2);
                }
                this.f974f = cursor.getColumnIndexOrThrow("_id");
                this.f970b = true;
                notifyDataSetChanged();
            } else {
                this.f974f = -1;
                this.f970b = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract CharSequence c(Cursor cursor);

    public abstract View d(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f970b || (cursor = this.f972d) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.f970b) {
            return null;
        }
        this.f972d.moveToPosition(i);
        if (view == null) {
            c cVar = (c) this;
            view = cVar.l.inflate(cVar.k, viewGroup, false);
        }
        a(view, this.f973e, this.f972d);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.i == null) {
            this.i = new a.i.a.b(this);
        }
        return this.i;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.f970b || (cursor = this.f972d) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.f972d;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (!this.f970b || (cursor = this.f972d) == null || !cursor.moveToPosition(i)) {
            return 0L;
        }
        return this.f972d.getLong(this.f974f);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.f970b) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        } else if (this.f972d.moveToPosition(i)) {
            if (view == null) {
                view = d(this.f973e, this.f972d, viewGroup);
            }
            a(view, this.f973e, this.f972d);
            return view;
        } else {
            throw new IllegalStateException(b.a.a.a.a.b("couldn't move cursor to position ", i));
        }
    }
}
