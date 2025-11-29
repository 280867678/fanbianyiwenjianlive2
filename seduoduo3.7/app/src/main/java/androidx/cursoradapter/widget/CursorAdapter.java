package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.FilterQueryProvider;
import android.widget.Filterable;
import androidx.cursoradapter.widget.CursorFilter;

/* loaded from: classes.dex */
public abstract class CursorAdapter extends BaseAdapter implements Filterable, CursorFilter.CursorFilterClient {

    /* renamed from: a */
    public boolean f3849a;

    /* renamed from: b */
    public boolean f3850b;

    /* renamed from: c */
    public Cursor f3851c;

    /* renamed from: d */
    public Context f3852d;

    /* renamed from: e */
    public int f3853e;

    /* renamed from: f */
    public ChangeObserver f3854f;

    /* renamed from: g */
    public DataSetObserver f3855g;

    /* renamed from: h */
    public CursorFilter f3856h;

    /* renamed from: i */
    public FilterQueryProvider f3857i;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ChangeObserver extends ContentObserver {
        public ChangeObserver() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            CursorAdapter.this.m39161b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class MyDataSetObserver extends DataSetObserver {
        public MyDataSetObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CursorAdapter cursorAdapter = CursorAdapter.this;
            cursorAdapter.f3849a = true;
            cursorAdapter.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            CursorAdapter cursorAdapter = CursorAdapter.this;
            cursorAdapter.f3849a = false;
            cursorAdapter.notifyDataSetInvalidated();
        }
    }

    public CursorAdapter(Context context, Cursor cursor, boolean z) {
        m39162a(context, cursor, z ? 1 : 2);
    }

    /* renamed from: a */
    public void m39162a(Context context, Cursor cursor, int i) {
        boolean z = false;
        if ((i & 1) == 1) {
            i |= 2;
            this.f3850b = true;
        } else {
            this.f3850b = false;
        }
        if (cursor != null) {
            z = true;
        }
        this.f3851c = cursor;
        this.f3849a = z;
        this.f3852d = context;
        this.f3853e = z ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i & 2) == 2) {
            this.f3854f = new ChangeObserver();
            this.f3855g = new MyDataSetObserver();
        } else {
            this.f3854f = null;
            this.f3855g = null;
        }
        if (z) {
            ChangeObserver changeObserver = this.f3854f;
            if (changeObserver != null) {
                cursor.registerContentObserver(changeObserver);
            }
            DataSetObserver dataSetObserver = this.f3855g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    /* renamed from: a */
    public abstract void mo39154a(View view, Context context, Cursor cursor);

    /* renamed from: b */
    public Cursor mo39151b(Cursor cursor) {
        Cursor cursor2 = this.f3851c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            ChangeObserver changeObserver = this.f3854f;
            if (changeObserver != null) {
                cursor2.unregisterContentObserver(changeObserver);
            }
            DataSetObserver dataSetObserver = this.f3855g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f3851c = cursor;
        if (cursor != null) {
            ChangeObserver changeObserver2 = this.f3854f;
            if (changeObserver2 != null) {
                cursor.registerContentObserver(changeObserver2);
            }
            DataSetObserver dataSetObserver2 = this.f3855g;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f3853e = cursor.getColumnIndexOrThrow("_id");
            this.f3849a = true;
            notifyDataSetChanged();
        } else {
            this.f3853e = -1;
            this.f3849a = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }

    /* renamed from: b */
    public abstract View mo39156b(Context context, Cursor cursor, ViewGroup viewGroup);

    public CharSequence convertToString(Cursor cursor) {
        return cursor == null ? "" : cursor.toString();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f3849a || (cursor = this.f3851c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.f3849a) {
            return null;
        }
        this.f3851c.moveToPosition(i);
        if (view == null) {
            view = mo39157a(this.f3852d, this.f3851c, viewGroup);
        }
        mo39154a(view, this.f3852d, this.f3851c);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f3856h == null) {
            this.f3856h = new CursorFilter(this);
        }
        return this.f3856h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.f3849a || (cursor = this.f3851c) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.f3851c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (!this.f3849a || (cursor = this.f3851c) == null || !cursor.moveToPosition(i)) {
            return 0L;
        }
        return this.f3851c.getLong(this.f3853e);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.f3849a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        } else if (this.f3851c.moveToPosition(i)) {
            if (view == null) {
                view = mo39156b(this.f3852d, this.f3851c, viewGroup);
            }
            mo39154a(view, this.f3852d, this.f3851c);
            return view;
        } else {
            throw new IllegalStateException("couldn't move cursor to position " + i);
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    @Override // androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    /* renamed from: a */
    public Cursor mo39160a() {
        return this.f3851c;
    }

    /* renamed from: b */
    public void m39161b() {
        Cursor cursor;
        if (this.f3850b && (cursor = this.f3851c) != null && !cursor.isClosed()) {
            this.f3849a = this.f3851c.requery();
        }
    }

    /* renamed from: a */
    public View mo39157a(Context context, Cursor cursor, ViewGroup viewGroup) {
        return mo39156b(context, cursor, viewGroup);
    }

    /* renamed from: a */
    public void mo39159a(Cursor cursor) {
        Cursor b = mo39151b(cursor);
        if (b != null) {
            b.close();
        }
    }

    /* renamed from: a */
    public Cursor mo39158a(CharSequence charSequence) {
        FilterQueryProvider filterQueryProvider = this.f3857i;
        if (filterQueryProvider != null) {
            return filterQueryProvider.runQuery(charSequence);
        }
        return this.f3851c;
    }
}
