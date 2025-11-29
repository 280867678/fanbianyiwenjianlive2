package androidx.p014c.p015a;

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
import androidx.annotation.RestrictTo;
import androidx.p014c.p015a.CursorFilter;
import com.liulishuo.filedownloader.model.FileDownloadModel;

/* renamed from: androidx.c.a.a */
/* loaded from: classes.dex */
public abstract class CursorAdapter extends BaseAdapter implements Filterable, CursorFilter.AbstractC0298a {
    @Deprecated

    /* renamed from: n */
    public static final int f1836n = 1;

    /* renamed from: o */
    public static final int f1837o = 2;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: e */
    protected boolean f1838e;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: f */
    protected boolean f1839f;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: g */
    protected Cursor f1840g;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: h */
    protected Context f1841h;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: i */
    protected int f1842i;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: j */
    protected C0296a f1843j;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: k */
    protected DataSetObserver f1844k;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: l */
    protected CursorFilter f1845l;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: m */
    protected FilterQueryProvider f1846m;

    /* renamed from: a */
    public abstract View mo42164a(Context context, Cursor cursor, ViewGroup viewGroup);

    /* renamed from: a */
    public abstract void mo42156a(View view, Context context, Cursor cursor);

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    @Deprecated
    public CursorAdapter(Context context, Cursor cursor) {
        m42172a(context, cursor, 1);
    }

    public CursorAdapter(Context context, Cursor cursor, boolean z) {
        m42172a(context, cursor, z ? 1 : 2);
    }

    public CursorAdapter(Context context, Cursor cursor, int i) {
        m42172a(context, cursor, i);
    }

    @Deprecated
    /* renamed from: a */
    protected void m42171a(Context context, Cursor cursor, boolean z) {
        m42172a(context, cursor, z ? 1 : 2);
    }

    /* renamed from: a */
    void m42172a(Context context, Cursor cursor, int i) {
        boolean z = false;
        if ((i & 1) == 1) {
            i |= 2;
            this.f1839f = true;
        } else {
            this.f1839f = false;
        }
        if (cursor != null) {
            z = true;
        }
        this.f1840g = cursor;
        this.f1838e = z;
        this.f1841h = context;
        this.f1842i = z ? cursor.getColumnIndexOrThrow(FileDownloadModel.f27541c) : -1;
        if ((i & 2) == 2) {
            this.f1843j = new C0296a();
            this.f1844k = new C0297b();
        } else {
            this.f1843j = null;
            this.f1844k = null;
        }
        if (z) {
            C0296a aVar = this.f1843j;
            if (aVar != null) {
                cursor.registerContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f1844k;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    @Override // androidx.p014c.p015a.CursorFilter.AbstractC0298a
    /* renamed from: c */
    public Cursor mo42165c() {
        return this.f1840g;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f1838e || (cursor = this.f1840g) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.f1838e || (cursor = this.f1840g) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.f1840g;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (!this.f1838e || (cursor = this.f1840g) == null || !cursor.moveToPosition(i)) {
            return 0L;
        }
        return this.f1840g.getLong(this.f1842i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.f1838e) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        } else if (this.f1840g.moveToPosition(i)) {
            if (view == null) {
                view = mo42164a(this.f1841h, this.f1840g, viewGroup);
            }
            mo42156a(view, this.f1841h, this.f1840g);
            return view;
        } else {
            throw new IllegalStateException("couldn't move cursor to position " + i);
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.f1838e) {
            return null;
        }
        this.f1840g.moveToPosition(i);
        if (view == null) {
            view = mo42162b(this.f1841h, this.f1840g, viewGroup);
        }
        mo42156a(view, this.f1841h, this.f1840g);
        return view;
    }

    /* renamed from: b */
    public View mo42162b(Context context, Cursor cursor, ViewGroup viewGroup) {
        return mo42164a(context, cursor, viewGroup);
    }

    /* renamed from: a */
    public void mo42167a(Cursor cursor) {
        Cursor c = mo42149c(cursor);
        if (c != null) {
            c.close();
        }
    }

    /* renamed from: c */
    public Cursor mo42149c(Cursor cursor) {
        Cursor cursor2 = this.f1840g;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0296a aVar = this.f1843j;
            if (aVar != null) {
                cursor2.unregisterContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f1844k;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1840g = cursor;
        if (cursor != null) {
            C0296a aVar2 = this.f1843j;
            if (aVar2 != null) {
                cursor.registerContentObserver(aVar2);
            }
            DataSetObserver dataSetObserver2 = this.f1844k;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f1842i = cursor.getColumnIndexOrThrow(FileDownloadModel.f27541c);
            this.f1838e = true;
            notifyDataSetChanged();
        } else {
            this.f1842i = -1;
            this.f1838e = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }

    /* renamed from: b */
    public CharSequence mo42150b(Cursor cursor) {
        return cursor == null ? "" : cursor.toString();
    }

    /* renamed from: a */
    public Cursor mo42166a(CharSequence charSequence) {
        FilterQueryProvider filterQueryProvider = this.f1846m;
        if (filterQueryProvider != null) {
            return filterQueryProvider.runQuery(charSequence);
        }
        return this.f1840g;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f1845l == null) {
            this.f1845l = new CursorFilter(this);
        }
        return this.f1845l;
    }

    /* renamed from: d */
    public FilterQueryProvider m42169d() {
        return this.f1846m;
    }

    /* renamed from: a */
    public void m42170a(FilterQueryProvider filterQueryProvider) {
        this.f1846m = filterQueryProvider;
    }

    /* renamed from: e */
    protected void m42168e() {
        Cursor cursor;
        if (this.f1839f && (cursor = this.f1840g) != null && !cursor.isClosed()) {
            this.f1838e = this.f1840g.requery();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CursorAdapter.java */
    /* renamed from: androidx.c.a.a$a */
    /* loaded from: classes.dex */
    public class C0296a extends ContentObserver {
        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        C0296a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            CursorAdapter.this.m42168e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CursorAdapter.java */
    /* renamed from: androidx.c.a.a$b */
    /* loaded from: classes.dex */
    public class C0297b extends DataSetObserver {
        C0297b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CursorAdapter aVar = CursorAdapter.this;
            aVar.f1838e = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            CursorAdapter aVar = CursorAdapter.this;
            aVar.f1838e = false;
            aVar.notifyDataSetInvalidated();
        }
    }
}
