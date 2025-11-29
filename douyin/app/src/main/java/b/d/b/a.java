package b.d.b;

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
import b.d.b.b;
import com.liulishuo.filedownloader.model.FileDownloadModel;

/* compiled from: CursorAdapter.java */
/* loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, b.a {
    @Deprecated
    public static final int x0 = 1;
    public static final int y0 = 2;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected boolean o0;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected boolean p0;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected Cursor q0;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected Context r0;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected int s0;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected C0080a t0;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected DataSetObserver u0;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected b.d.b.b v0;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected FilterQueryProvider w0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CursorAdapter.java */
    /* renamed from: b.d.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0080a extends ContentObserver {
        C0080a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            a.this.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CursorAdapter.java */
    /* loaded from: classes.dex */
    public class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.o0 = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.o0 = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    @Deprecated
    public a(Context context, Cursor cursor) {
        a(context, cursor, 1);
    }

    @Deprecated
    protected void a(Context context, Cursor cursor, boolean z) {
        a(context, cursor, z ? 1 : 2);
    }

    public abstract void a(View view, Context context, Cursor cursor);

    public abstract View b(Context context, Cursor cursor, ViewGroup viewGroup);

    public void b(Cursor cursor) {
        Cursor c2 = c(cursor);
        if (c2 != null) {
            c2.close();
        }
    }

    public Cursor c(Cursor cursor) {
        Cursor cursor2 = this.q0;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0080a aVar = this.t0;
            if (aVar != null) {
                cursor2.unregisterContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.u0;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.q0 = cursor;
        if (cursor != null) {
            C0080a aVar2 = this.t0;
            if (aVar2 != null) {
                cursor.registerContentObserver(aVar2);
            }
            DataSetObserver dataSetObserver2 = this.u0;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.s0 = cursor.getColumnIndexOrThrow(FileDownloadModel.C0);
            this.o0 = true;
            notifyDataSetChanged();
        } else {
            this.s0 = -1;
            this.o0 = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.o0 || (cursor = this.q0) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.o0) {
            return null;
        }
        this.q0.moveToPosition(i);
        if (view == null) {
            view = a(this.r0, this.q0, viewGroup);
        }
        a(view, this.r0, this.q0);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.v0 == null) {
            this.v0 = new b.d.b.b(this);
        }
        return this.v0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.o0 || (cursor = this.q0) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.q0;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (!this.o0 || (cursor = this.q0) == null || !cursor.moveToPosition(i)) {
            return 0L;
        }
        return this.q0.getLong(this.s0);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.o0) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        } else if (this.q0.moveToPosition(i)) {
            if (view == null) {
                view = b(this.r0, this.q0, viewGroup);
            }
            a(view, this.r0, this.q0);
            return view;
        } else {
            throw new IllegalStateException("couldn't move cursor to position " + i);
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    void a(Context context, Cursor cursor, int i) {
        boolean z = false;
        if ((i & 1) == 1) {
            i |= 2;
            this.p0 = true;
        } else {
            this.p0 = false;
        }
        if (cursor != null) {
            z = true;
        }
        this.q0 = cursor;
        this.o0 = z;
        this.r0 = context;
        this.s0 = z ? cursor.getColumnIndexOrThrow(FileDownloadModel.C0) : -1;
        if ((i & 2) == 2) {
            this.t0 = new C0080a();
            this.u0 = new b();
        } else {
            this.t0 = null;
            this.u0 = null;
        }
        if (z) {
            C0080a aVar = this.t0;
            if (aVar != null) {
                cursor.registerContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.u0;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public a(Context context, Cursor cursor, boolean z) {
        a(context, cursor, z ? 1 : 2);
    }

    public FilterQueryProvider b() {
        return this.w0;
    }

    public a(Context context, Cursor cursor, int i) {
        a(context, cursor, i);
    }

    protected void c() {
        Cursor cursor;
        if (this.p0 && (cursor = this.q0) != null && !cursor.isClosed()) {
            this.o0 = this.q0.requery();
        }
    }

    @Override // b.d.b.b.a
    public Cursor a() {
        return this.q0;
    }

    public View a(Context context, Cursor cursor, ViewGroup viewGroup) {
        return b(context, cursor, viewGroup);
    }

    public CharSequence a(Cursor cursor) {
        return cursor == null ? "" : cursor.toString();
    }

    public Cursor a(CharSequence charSequence) {
        FilterQueryProvider filterQueryProvider = this.w0;
        if (filterQueryProvider != null) {
            return filterQueryProvider.runQuery(charSequence);
        }
        return this.q0;
    }

    public void a(FilterQueryProvider filterQueryProvider) {
        this.w0 = filterQueryProvider;
    }
}
