package p006b.p040h.p041a;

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
import com.umeng.analytics.pro.C6458aq;
import p006b.p040h.p041a.C1150b;

/* renamed from: b.h.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC1147a extends BaseAdapter implements Filterable, C1150b.AbstractC1151a {

    /* renamed from: a */
    protected boolean f5798a;

    /* renamed from: b */
    protected boolean f5799b;

    /* renamed from: c */
    protected Cursor f5800c;

    /* renamed from: d */
    protected Context f5801d;

    /* renamed from: e */
    protected int f5802e;

    /* renamed from: f */
    protected C1148a f5803f;

    /* renamed from: g */
    protected DataSetObserver f5804g;

    /* renamed from: h */
    protected C1150b f5805h;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.h.a.a$a */
    /* loaded from: classes.dex */
    public class C1148a extends ContentObserver {
        C1148a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            AbstractC1147a.this.mo6128i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.h.a.a$b */
    /* loaded from: classes.dex */
    public class C1149b extends DataSetObserver {
        C1149b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            AbstractC1147a abstractC1147a = AbstractC1147a.this;
            abstractC1147a.f5798a = true;
            abstractC1147a.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            AbstractC1147a abstractC1147a = AbstractC1147a.this;
            abstractC1147a.f5798a = false;
            abstractC1147a.notifyDataSetInvalidated();
        }
    }

    public AbstractC1147a(Context context, Cursor cursor, boolean z) {
        mo6122f(context, cursor, z ? 1 : 2);
    }

    /* renamed from: a */
    public void mo1625a(Cursor cursor) {
        Cursor mo6129j = mo6129j(cursor);
        if (mo6129j != null) {
            mo6129j.close();
        }
    }

    @Override // p006b.p040h.p041a.C1150b.AbstractC1151a
    /* renamed from: b */
    public Cursor mo6121b() {
        return this.f5800c;
    }

    /* renamed from: c */
    public abstract CharSequence mo1626c(Cursor cursor);

    /* renamed from: e */
    public abstract void mo1628e(View view, Context context, Cursor cursor);

    /* renamed from: f */
    void mo6122f(Context context, Cursor cursor, int i) {
        C1149b c1149b;
        boolean z = false;
        if ((i & 1) == 1) {
            i |= 2;
            this.f5799b = true;
        } else {
            this.f5799b = false;
        }
        if (cursor != null) {
            z = true;
        }
        this.f5800c = cursor;
        this.f5798a = z;
        this.f5801d = context;
        this.f5802e = z ? cursor.getColumnIndexOrThrow(C6458aq.f24123d) : -1;
        if ((i & 2) == 2) {
            this.f5803f = new C1148a();
            c1149b = new C1149b();
        } else {
            c1149b = null;
            this.f5803f = null;
        }
        this.f5804g = c1149b;
        if (z) {
            C1148a c1148a = this.f5803f;
            if (c1148a != null) {
                cursor.registerContentObserver(c1148a);
            }
            DataSetObserver dataSetObserver = this.f5804g;
            if (dataSetObserver == null) {
                return;
            }
            cursor.registerDataSetObserver(dataSetObserver);
        }
    }

    /* renamed from: g */
    public abstract View mo6123g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f5798a || (cursor = this.f5800c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (this.f5798a) {
            this.f5800c.moveToPosition(i);
            if (view == null) {
                view = mo6123g(this.f5801d, this.f5800c, viewGroup);
            }
            mo1628e(view, this.f5801d, this.f5800c);
            return view;
        }
        return null;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f5805h == null) {
            this.f5805h = new C1150b(this);
        }
        return this.f5805h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.f5798a || (cursor = this.f5800c) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.f5800c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (!this.f5798a || (cursor = this.f5800c) == null || !cursor.moveToPosition(i)) {
            return 0L;
        }
        return this.f5800c.getLong(this.f5802e);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (this.f5798a) {
            if (this.f5800c.moveToPosition(i)) {
                if (view == null) {
                    view = mo1631h(this.f5801d, this.f5800c, viewGroup);
                }
                mo1628e(view, this.f5801d, this.f5800c);
                return view;
            }
            throw new IllegalStateException("couldn't move cursor to position " + i);
        }
        throw new IllegalStateException("this should only be called when the cursor is valid");
    }

    /* renamed from: h */
    public abstract View mo1631h(Context context, Cursor cursor, ViewGroup viewGroup);

    /* renamed from: i */
    protected void mo6128i() {
        Cursor cursor;
        if (!this.f5799b || (cursor = this.f5800c) == null || cursor.isClosed()) {
            return;
        }
        this.f5798a = this.f5800c.requery();
    }

    /* renamed from: j */
    public Cursor mo6129j(Cursor cursor) {
        Cursor cursor2 = this.f5800c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C1148a c1148a = this.f5803f;
            if (c1148a != null) {
                cursor2.unregisterContentObserver(c1148a);
            }
            DataSetObserver dataSetObserver = this.f5804g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f5800c = cursor;
        if (cursor != null) {
            C1148a c1148a2 = this.f5803f;
            if (c1148a2 != null) {
                cursor.registerContentObserver(c1148a2);
            }
            DataSetObserver dataSetObserver2 = this.f5804g;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f5802e = cursor.getColumnIndexOrThrow(C6458aq.f24123d);
            this.f5798a = true;
            notifyDataSetChanged();
        } else {
            this.f5802e = -1;
            this.f5798a = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }
}
