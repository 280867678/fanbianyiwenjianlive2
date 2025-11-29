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
import com.umeng.analytics.pro.C6485aq;
import p006b.p040h.p041a.C1168b;

/* renamed from: b.h.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC1165a extends BaseAdapter implements Filterable, C1168b.AbstractC1169a {

    /* renamed from: a */
    protected boolean f5804a;

    /* renamed from: b */
    protected boolean f5805b;

    /* renamed from: c */
    protected Cursor f5806c;

    /* renamed from: d */
    protected Context f5807d;

    /* renamed from: e */
    protected int f5808e;

    /* renamed from: f */
    protected C1166a f5809f;

    /* renamed from: g */
    protected DataSetObserver f5810g;

    /* renamed from: h */
    protected C1168b f5811h;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.h.a.a$a */
    /* loaded from: classes.dex */
    public class C1166a extends ContentObserver {
        C1166a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            AbstractC1165a.this.m21458i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.h.a.a$b */
    /* loaded from: classes.dex */
    public class C1167b extends DataSetObserver {
        C1167b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            AbstractC1165a abstractC1165a = AbstractC1165a.this;
            abstractC1165a.f5804a = true;
            abstractC1165a.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            AbstractC1165a abstractC1165a = AbstractC1165a.this;
            abstractC1165a.f5804a = false;
            abstractC1165a.notifyDataSetInvalidated();
        }
    }

    public AbstractC1165a(Context context, Cursor cursor, boolean z) {
        m21459f(context, cursor, z ? 1 : 2);
    }

    /* renamed from: a */
    public void mo21456a(Cursor cursor) {
        Cursor m21457j = m21457j(cursor);
        if (m21457j != null) {
            m21457j.close();
        }
    }

    @Override // p006b.p040h.p041a.C1168b.AbstractC1169a
    /* renamed from: b */
    public Cursor mo21455b() {
        return this.f5806c;
    }

    /* renamed from: c */
    public abstract CharSequence mo21454c(Cursor cursor);

    /* renamed from: e */
    public abstract void mo21460e(View view, Context context, Cursor cursor);

    /* renamed from: f */
    void m21459f(Context context, Cursor cursor, int i) {
        C1167b c1167b;
        boolean z = false;
        if ((i & 1) == 1) {
            i |= 2;
            this.f5805b = true;
        } else {
            this.f5805b = false;
        }
        if (cursor != null) {
            z = true;
        }
        this.f5806c = cursor;
        this.f5804a = z;
        this.f5807d = context;
        this.f5808e = z ? cursor.getColumnIndexOrThrow(C6485aq.f26284d) : -1;
        if ((i & 2) == 2) {
            this.f5809f = new C1166a();
            c1167b = new C1167b();
        } else {
            c1167b = null;
            this.f5809f = null;
        }
        this.f5810g = c1167b;
        if (z) {
            C1166a c1166a = this.f5809f;
            if (c1166a != null) {
                cursor.registerContentObserver(c1166a);
            }
            DataSetObserver dataSetObserver = this.f5810g;
            if (dataSetObserver == null) {
                return;
            }
            cursor.registerDataSetObserver(dataSetObserver);
        }
    }

    /* renamed from: g */
    public abstract View mo21452g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f5804a || (cursor = this.f5806c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (this.f5804a) {
            this.f5806c.moveToPosition(i);
            if (view == null) {
                view = mo21452g(this.f5807d, this.f5806c, viewGroup);
            }
            mo21460e(view, this.f5807d, this.f5806c);
            return view;
        }
        return null;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f5811h == null) {
            this.f5811h = new C1168b(this);
        }
        return this.f5811h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.f5804a || (cursor = this.f5806c) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.f5806c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (!this.f5804a || (cursor = this.f5806c) == null || !cursor.moveToPosition(i)) {
            return 0L;
        }
        return this.f5806c.getLong(this.f5808e);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (this.f5804a) {
            if (this.f5806c.moveToPosition(i)) {
                if (view == null) {
                    view = mo21451h(this.f5807d, this.f5806c, viewGroup);
                }
                mo21460e(view, this.f5807d, this.f5806c);
                return view;
            }
            throw new IllegalStateException("couldn't move cursor to position " + i);
        }
        throw new IllegalStateException("this should only be called when the cursor is valid");
    }

    /* renamed from: h */
    public abstract View mo21451h(Context context, Cursor cursor, ViewGroup viewGroup);

    /* renamed from: i */
    protected void m21458i() {
        Cursor cursor;
        if (!this.f5805b || (cursor = this.f5806c) == null || cursor.isClosed()) {
            return;
        }
        this.f5804a = this.f5806c.requery();
    }

    /* renamed from: j */
    public Cursor m21457j(Cursor cursor) {
        Cursor cursor2 = this.f5806c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C1166a c1166a = this.f5809f;
            if (c1166a != null) {
                cursor2.unregisterContentObserver(c1166a);
            }
            DataSetObserver dataSetObserver = this.f5810g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f5806c = cursor;
        if (cursor != null) {
            C1166a c1166a2 = this.f5809f;
            if (c1166a2 != null) {
                cursor.registerContentObserver(c1166a2);
            }
            DataSetObserver dataSetObserver2 = this.f5810g;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f5808e = cursor.getColumnIndexOrThrow(C6485aq.f26284d);
            this.f5804a = true;
            notifyDataSetChanged();
        } else {
            this.f5808e = -1;
            this.f5804a = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }
}
