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
public abstract class CursorAdapter extends BaseAdapter implements Filterable, CursorFilter.AbstractC0293a {
    @Deprecated

    /* renamed from: n */
    public static final int f1844n = 1;

    /* renamed from: o */
    public static final int f1845o = 2;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: e */
    protected boolean f1846e;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: f */
    protected boolean f1847f;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: g */
    protected Cursor f1848g;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: h */
    protected Context f1849h;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: i */
    protected int f1850i;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: j */
    protected C0291a f1851j;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: k */
    protected DataSetObserver f1852k;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: l */
    protected CursorFilter f1853l;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: m */
    protected FilterQueryProvider f1854m;

    /* renamed from: a */
    public abstract View mo37242a(Context context, Cursor cursor, ViewGroup viewGroup);

    /* renamed from: a */
    public abstract void mo37234a(View view, Context context, Cursor cursor);

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    @Deprecated
    public CursorAdapter(Context context, Cursor cursor) {
        m37250a(context, cursor, 1);
    }

    public CursorAdapter(Context context, Cursor cursor, boolean z) {
        m37250a(context, cursor, z ? 1 : 2);
    }

    public CursorAdapter(Context context, Cursor cursor, int i) {
        m37250a(context, cursor, i);
    }

    @Deprecated
    /* renamed from: a */
    protected void m37249a(Context context, Cursor cursor, boolean z) {
        m37250a(context, cursor, z ? 1 : 2);
    }

    /* renamed from: a */
    void m37250a(Context context, Cursor cursor, int i) {
        boolean z = false;
        if ((i & 1) == 1) {
            i |= 2;
            this.f1847f = true;
        } else {
            this.f1847f = false;
        }
        if (cursor != null) {
            z = true;
        }
        this.f1848g = cursor;
        this.f1846e = z;
        this.f1849h = context;
        this.f1850i = z ? cursor.getColumnIndexOrThrow(FileDownloadModel.f25357c) : -1;
        if ((i & 2) == 2) {
            this.f1851j = new C0291a();
            this.f1852k = new C0292b();
        } else {
            this.f1851j = null;
            this.f1852k = null;
        }
        if (z) {
            C0291a aVar = this.f1851j;
            if (aVar != null) {
                cursor.registerContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f1852k;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    @Override // androidx.p014c.p015a.CursorFilter.AbstractC0293a
    /* renamed from: c */
    public Cursor mo37243c() {
        return this.f1848g;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f1846e || (cursor = this.f1848g) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.f1846e || (cursor = this.f1848g) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.f1848g;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (!this.f1846e || (cursor = this.f1848g) == null || !cursor.moveToPosition(i)) {
            return 0L;
        }
        return this.f1848g.getLong(this.f1850i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.f1846e) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        } else if (this.f1848g.moveToPosition(i)) {
            if (view == null) {
                view = mo37242a(this.f1849h, this.f1848g, viewGroup);
            }
            mo37234a(view, this.f1849h, this.f1848g);
            return view;
        } else {
            throw new IllegalStateException("couldn't move cursor to position " + i);
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.f1846e) {
            return null;
        }
        this.f1848g.moveToPosition(i);
        if (view == null) {
            view = mo37240b(this.f1849h, this.f1848g, viewGroup);
        }
        mo37234a(view, this.f1849h, this.f1848g);
        return view;
    }

    /* renamed from: b */
    public View mo37240b(Context context, Cursor cursor, ViewGroup viewGroup) {
        return mo37242a(context, cursor, viewGroup);
    }

    /* renamed from: a */
    public void mo37245a(Cursor cursor) {
        Cursor c = mo37227c(cursor);
        if (c != null) {
            c.close();
        }
    }

    /* renamed from: c */
    public Cursor mo37227c(Cursor cursor) {
        Cursor cursor2 = this.f1848g;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0291a aVar = this.f1851j;
            if (aVar != null) {
                cursor2.unregisterContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f1852k;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1848g = cursor;
        if (cursor != null) {
            C0291a aVar2 = this.f1851j;
            if (aVar2 != null) {
                cursor.registerContentObserver(aVar2);
            }
            DataSetObserver dataSetObserver2 = this.f1852k;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f1850i = cursor.getColumnIndexOrThrow(FileDownloadModel.f25357c);
            this.f1846e = true;
            notifyDataSetChanged();
        } else {
            this.f1850i = -1;
            this.f1846e = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }

    /* renamed from: b */
    public CharSequence mo37228b(Cursor cursor) {
        return cursor == null ? "" : cursor.toString();
    }

    /* renamed from: a */
    public Cursor mo37244a(CharSequence charSequence) {
        FilterQueryProvider filterQueryProvider = this.f1854m;
        if (filterQueryProvider != null) {
            return filterQueryProvider.runQuery(charSequence);
        }
        return this.f1848g;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f1853l == null) {
            this.f1853l = new CursorFilter(this);
        }
        return this.f1853l;
    }

    /* renamed from: d */
    public FilterQueryProvider m37247d() {
        return this.f1854m;
    }

    /* renamed from: a */
    public void m37248a(FilterQueryProvider filterQueryProvider) {
        this.f1854m = filterQueryProvider;
    }

    /* renamed from: e */
    protected void m37246e() {
        Cursor cursor;
        if (this.f1847f && (cursor = this.f1848g) != null && !cursor.isClosed()) {
            this.f1846e = this.f1848g.requery();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CursorAdapter.java */
    /* renamed from: androidx.c.a.a$a */
    /* loaded from: classes.dex */
    public class C0291a extends ContentObserver {
        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        C0291a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            CursorAdapter.this.m37246e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CursorAdapter.java */
    /* renamed from: androidx.c.a.a$b */
    /* loaded from: classes.dex */
    public class C0292b extends DataSetObserver {
        C0292b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CursorAdapter aVar = CursorAdapter.this;
            aVar.f1846e = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            CursorAdapter aVar = CursorAdapter.this;
            aVar.f1846e = false;
            aVar.notifyDataSetInvalidated();
        }
    }
}
