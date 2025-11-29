package android.databinding.p008a;

import android.content.Context;
import android.databinding.AbstractC0191t;
import android.support.annotation.RestrictTo;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.t */
/* loaded from: classes3.dex */
class C0147t<T> extends BaseAdapter {

    /* renamed from: a */
    private List<T> f175a;

    /* renamed from: b */
    private AbstractC0191t.AbstractC0192a f176b;

    /* renamed from: c */
    private final Context f177c;

    /* renamed from: d */
    private final int f178d;

    /* renamed from: e */
    private final int f179e;

    /* renamed from: f */
    private final int f180f;

    /* renamed from: g */
    private final LayoutInflater f181g;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public C0147t(Context context, List<T> list, int i, int i2, int i3) {
        this.f177c = context;
        this.f179e = i;
        this.f178d = i2;
        this.f180f = i3;
        this.f181g = i == 0 ? null : (LayoutInflater) context.getSystemService("layout_inflater");
        m72331a(list);
    }

    /* renamed from: a */
    public void m72331a(List<T> list) {
        List<T> list2 = this.f175a;
        if (list2 != list) {
            if (list2 instanceof AbstractC0191t) {
                ((AbstractC0191t) list2).removeOnListChangedCallback(this.f176b);
            }
            this.f175a = list;
            if (this.f175a instanceof AbstractC0191t) {
                if (this.f176b == null) {
                    this.f176b = new AbstractC0191t.AbstractC0192a() { // from class: android.databinding.a.t.1
                        @Override // android.databinding.AbstractC0191t.AbstractC0192a
                        /* renamed from: a */
                        public void mo72258a(AbstractC0191t tVar) {
                            C0147t.this.notifyDataSetChanged();
                        }

                        @Override // android.databinding.AbstractC0191t.AbstractC0192a
                        /* renamed from: a */
                        public void mo72257a(AbstractC0191t tVar, int i, int i2) {
                            C0147t.this.notifyDataSetChanged();
                        }

                        @Override // android.databinding.AbstractC0191t.AbstractC0192a
                        /* renamed from: b */
                        public void mo72255b(AbstractC0191t tVar, int i, int i2) {
                            C0147t.this.notifyDataSetChanged();
                        }

                        @Override // android.databinding.AbstractC0191t.AbstractC0192a
                        /* renamed from: a */
                        public void mo72256a(AbstractC0191t tVar, int i, int i2, int i3) {
                            C0147t.this.notifyDataSetChanged();
                        }

                        @Override // android.databinding.AbstractC0191t.AbstractC0192a
                        /* renamed from: c */
                        public void mo72254c(AbstractC0191t tVar, int i, int i2) {
                            C0147t.this.notifyDataSetChanged();
                        }
                    };
                }
                ((AbstractC0191t) this.f175a).addOnListChangedCallback(this.f176b);
            }
            notifyDataSetChanged();
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f175a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.f175a.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        return m72332a(this.f179e, i, view, viewGroup);
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        return m72332a(this.f178d, i, view, viewGroup);
    }

    /* renamed from: a */
    public View m72332a(int i, int i2, View view, ViewGroup viewGroup) {
        CharSequence charSequence;
        if (view == null) {
            if (i == 0) {
                view = new TextView(this.f177c);
            } else {
                view = this.f181g.inflate(i, viewGroup, false);
            }
        }
        int i3 = this.f180f;
        TextView textView = (TextView) (i3 == 0 ? view : view.findViewById(i3));
        T t = this.f175a.get(i2);
        if (t instanceof CharSequence) {
            charSequence = (CharSequence) t;
        } else {
            charSequence = String.valueOf(t);
        }
        textView.setText(charSequence);
        return view;
    }
}
