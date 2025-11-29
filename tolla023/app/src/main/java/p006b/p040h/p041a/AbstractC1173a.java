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
import com.umeng.analytics.pro.C6827aq;
import p006b.p040h.p041a.C1176b;

/* renamed from: b.h.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC1173a extends BaseAdapter implements Filterable, C1176b.AbstractC1177a {

    /* renamed from: a */
    protected boolean f5789a;

    /* renamed from: b */
    protected boolean f5790b;

    /* renamed from: c */
    protected Cursor f5791c;

    /* renamed from: d */
    protected Context f5792d;

    /* renamed from: e */
    protected int f5793e;

    /* renamed from: f */
    protected C1174a f5794f;

    /* renamed from: g */
    protected DataSetObserver f5795g;

    /* renamed from: h */
    protected C1176b f5796h;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.h.a.a$a */
    /* loaded from: classes.dex */
    public class C1174a extends ContentObserver {
        C1174a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            AbstractC1173a.this.m22503i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.h.a.a$b */
    /* loaded from: classes.dex */
    public class C1175b extends DataSetObserver {
        C1175b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            AbstractC1173a abstractC1173a = AbstractC1173a.this;
            abstractC1173a.f5789a = true;
            abstractC1173a.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            AbstractC1173a abstractC1173a = AbstractC1173a.this;
            abstractC1173a.f5789a = false;
            abstractC1173a.notifyDataSetInvalidated();
        }
    }

    public AbstractC1173a(Context context, Cursor cursor, boolean z) {
        m22504f(context, cursor, z ? 1 : 2);
    }

    /* renamed from: a */
    public void mo22501a(Cursor cursor) {
        Cursor m22502j = m22502j(cursor);
        if (m22502j != null) {
            m22502j.close();
        }
    }

    @Override // p006b.p040h.p041a.C1176b.AbstractC1177a
    /* renamed from: b */
    public Cursor mo22500b() {
        return this.f5791c;
    }

    /* renamed from: c */
    public abstract CharSequence mo22499c(Cursor cursor);

    /* renamed from: e */
    public abstract void mo22505e(View view, Context context, Cursor cursor);

    /* renamed from: f */
    void m22504f(Context context, Cursor cursor, int i) {
        C1175b c1175b;
        boolean z = false;
        if ((i & 1) == 1) {
            i |= 2;
            this.f5790b = true;
        } else {
            this.f5790b = false;
        }
        if (cursor != null) {
            z = true;
        }
        this.f5791c = cursor;
        this.f5789a = z;
        this.f5792d = context;
        this.f5793e = z ? cursor.getColumnIndexOrThrow(C6827aq.f27042d) : -1;
        if ((i & 2) == 2) {
            this.f5794f = new C1174a();
            c1175b = new C1175b();
        } else {
            c1175b = null;
            this.f5794f = null;
        }
        this.f5795g = c1175b;
        if (z) {
            C1174a c1174a = this.f5794f;
            if (c1174a != null) {
                cursor.registerContentObserver(c1174a);
            }
            DataSetObserver dataSetObserver = this.f5795g;
            if (dataSetObserver == null) {
                return;
            }
            cursor.registerDataSetObserver(dataSetObserver);
        }
    }

    /* renamed from: g */
    public abstract View mo22497g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f5789a || (cursor = this.f5791c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (this.f5789a) {
            this.f5791c.moveToPosition(i);
            if (view == null) {
                view = mo22497g(this.f5792d, this.f5791c, viewGroup);
            }
            mo22505e(view, this.f5792d, this.f5791c);
            return view;
        }
        return null;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f5796h == null) {
            this.f5796h = new C1176b(this);
        }
        return this.f5796h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.f5789a || (cursor = this.f5791c) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.f5791c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (!this.f5789a || (cursor = this.f5791c) == null || !cursor.moveToPosition(i)) {
            return 0L;
        }
        return this.f5791c.getLong(this.f5793e);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (this.f5789a) {
            if (this.f5791c.moveToPosition(i)) {
                if (view == null) {
                    view = mo22496h(this.f5792d, this.f5791c, viewGroup);
                }
                mo22505e(view, this.f5792d, this.f5791c);
                return view;
            }
            throw new IllegalStateException("couldn't move cursor to position " + i);
        }
        throw new IllegalStateException("this should only be called when the cursor is valid");
    }

    /* renamed from: h */
    public abstract View mo22496h(Context context, Cursor cursor, ViewGroup viewGroup);

    /* renamed from: i */
    protected void m22503i() {
        Cursor cursor;
        if (!this.f5790b || (cursor = this.f5791c) == null || cursor.isClosed()) {
            return;
        }
        this.f5789a = this.f5791c.requery();
    }

    /* renamed from: j */
    public Cursor m22502j(Cursor cursor) {
        Cursor cursor2 = this.f5791c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C1174a c1174a = this.f5794f;
            if (c1174a != null) {
                cursor2.unregisterContentObserver(c1174a);
            }
            DataSetObserver dataSetObserver = this.f5795g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f5791c = cursor;
        if (cursor != null) {
            C1174a c1174a2 = this.f5794f;
            if (c1174a2 != null) {
                cursor.registerContentObserver(c1174a2);
            }
            DataSetObserver dataSetObserver2 = this.f5795g;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f5793e = cursor.getColumnIndexOrThrow(C6827aq.f27042d);
            this.f5789a = true;
            notifyDataSetChanged();
        } else {
            this.f5793e = -1;
            this.f5789a = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }
}
