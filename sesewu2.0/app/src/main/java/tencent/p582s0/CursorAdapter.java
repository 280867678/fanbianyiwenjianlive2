package tencent.p582s0;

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
import tencent.p582s0.CursorFilter;
import tencent.p583s1.outline;

/* renamed from: tencent.s0.a */
/* loaded from: classes.dex */
public abstract class CursorAdapter extends BaseAdapter implements Filterable, CursorFilter.AbstractC5253a {

    /* renamed from: a */
    public boolean f20093a;

    /* renamed from: b */
    public boolean f20094b;

    /* renamed from: c */
    public Cursor f20095c;

    /* renamed from: d */
    public Context f20096d;

    /* renamed from: e */
    public int f20097e;

    /* renamed from: f */
    public C5251a f20098f;

    /* renamed from: g */
    public DataSetObserver f20099g;

    /* renamed from: h */
    public CursorFilter f20100h;

    /* compiled from: CursorAdapter.java */
    /* renamed from: tencent.s0.a$a */
    /* loaded from: classes.dex */
    public class C5251a extends ContentObserver {
        public C5251a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            Cursor cursor;
            CursorAdapter aVar = CursorAdapter.this;
            if (aVar.f20094b && (cursor = aVar.f20095c) != null && !cursor.isClosed()) {
                aVar.f20093a = aVar.f20095c.requery();
            }
        }
    }

    /* compiled from: CursorAdapter.java */
    /* renamed from: tencent.s0.a$b */
    /* loaded from: classes.dex */
    public class C5252b extends DataSetObserver {
        public C5252b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CursorAdapter aVar = CursorAdapter.this;
            aVar.f20093a = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            CursorAdapter aVar = CursorAdapter.this;
            aVar.f20093a = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public CursorAdapter(Context context, Cursor cursor, boolean z) {
        boolean z2 = true;
        boolean z3 = z ? true : true;
        if (z3 && true) {
            z3 |= true;
            this.f20094b = true;
        } else {
            this.f20094b = false;
        }
        z2 = cursor == null ? false : z2;
        this.f20095c = cursor;
        this.f20093a = z2;
        this.f20096d = context;
        this.f20097e = z2 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if (z3 & true) {
            this.f20098f = new C5251a();
            this.f20099g = new C5252b();
        } else {
            this.f20098f = null;
            this.f20099g = null;
        }
        if (z2) {
            C5251a aVar = this.f20098f;
            if (aVar != null) {
                cursor.registerContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f20099g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    /* renamed from: a */
    public abstract void mo3669a(View view, Context context, Cursor cursor);

    /* renamed from: b */
    public void mo3668b(Cursor cursor) {
        Cursor cursor2 = this.f20095c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                C5251a aVar = this.f20098f;
                if (aVar != null) {
                    cursor2.unregisterContentObserver(aVar);
                }
                DataSetObserver dataSetObserver = this.f20099g;
                if (dataSetObserver != null) {
                    cursor2.unregisterDataSetObserver(dataSetObserver);
                }
            }
            this.f20095c = cursor;
            if (cursor != null) {
                C5251a aVar2 = this.f20098f;
                if (aVar2 != null) {
                    cursor.registerContentObserver(aVar2);
                }
                DataSetObserver dataSetObserver2 = this.f20099g;
                if (dataSetObserver2 != null) {
                    cursor.registerDataSetObserver(dataSetObserver2);
                }
                this.f20097e = cursor.getColumnIndexOrThrow("_id");
                this.f20093a = true;
                notifyDataSetChanged();
            } else {
                this.f20097e = -1;
                this.f20093a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    /* renamed from: c */
    public abstract CharSequence mo3667c(Cursor cursor);

    /* renamed from: d */
    public abstract View mo3666d(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f20093a || (cursor = this.f20095c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.f20093a) {
            return null;
        }
        this.f20095c.moveToPosition(i);
        if (view == null) {
            ResourceCursorAdapter cVar = (ResourceCursorAdapter) this;
            view = cVar.f20104k.inflate(cVar.f20103j, viewGroup, false);
        }
        mo3669a(view, this.f20096d, this.f20095c);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f20100h == null) {
            this.f20100h = new CursorFilter(this);
        }
        return this.f20100h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.f20093a || (cursor = this.f20095c) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.f20095c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (!this.f20093a || (cursor = this.f20095c) == null || !cursor.moveToPosition(i)) {
            return 0L;
        }
        return this.f20095c.getLong(this.f20097e);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.f20093a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        } else if (this.f20095c.moveToPosition(i)) {
            if (view == null) {
                view = mo3666d(this.f20096d, this.f20095c, viewGroup);
            }
            mo3669a(view, this.f20096d, this.f20095c);
            return view;
        } else {
            throw new IllegalStateException(outline.m3595w("couldn't move cursor to position ", i));
        }
    }
}
