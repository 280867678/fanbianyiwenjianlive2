package com.monter.scrollpiker.piker;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.monter.scrollpiker.piker.f */
/* loaded from: classes2.dex */
public class ScrollPickerAdapter<T> extends RecyclerView.AbstractC0805a<C4712d> implements IPickerViewOperation {

    /* renamed from: a */
    private List<T> f26414a;

    /* renamed from: b */
    private Context f26415b;

    /* renamed from: c */
    private AbstractC4709a f26416c;

    /* renamed from: d */
    private AbstractC4710b f26417d;

    /* renamed from: e */
    private int f26418e;

    /* renamed from: f */
    private int f26419f;

    /* renamed from: g */
    private IViewProvider f26420g;

    /* renamed from: h */
    private int f26421h;

    /* renamed from: i */
    private int f26422i;

    /* renamed from: j */
    private int f26423j;

    /* compiled from: ScrollPickerAdapter.java */
    /* renamed from: com.monter.scrollpiker.piker.f$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4709a {
        /* renamed from: a */
        void m9874a(View view);
    }

    /* compiled from: ScrollPickerAdapter.java */
    /* renamed from: com.monter.scrollpiker.piker.f$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4710b {
        /* renamed from: a */
        void m9873a(View view, int i);
    }

    private ScrollPickerAdapter(Context context) {
        this.f26419f = 3;
        this.f26422i = 0;
        this.f26423j = 0;
        this.f26415b = context;
        this.f26414a = new ArrayList();
    }

    @NonNull
    /* renamed from: a */
    public C4712d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (this.f26420g == null) {
            this.f26420g = new DefaultItemViewProvider();
        }
        return new C4712d(LayoutInflater.from(this.f26415b).inflate(this.f26420g.mo9903a(), viewGroup, false));
    }

    /* renamed from: a */
    public void onBindViewHolder(@NonNull C4712d dVar, int i) {
        this.f26420g.mo9901a(dVar.f26426F, (View) this.f26414a.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public int getItemCount() {
        return this.f26414a.size();
    }

    @Override // com.monter.scrollpiker.piker.IPickerViewOperation
    /* renamed from: a */
    public int mo9892a() {
        return this.f26418e;
    }

    @Override // com.monter.scrollpiker.piker.IPickerViewOperation
    /* renamed from: b */
    public int mo9881b() {
        return this.f26419f;
    }

    @Override // com.monter.scrollpiker.piker.IPickerViewOperation
    /* renamed from: c */
    public int mo9878c() {
        return this.f26421h;
    }

    @Override // com.monter.scrollpiker.piker.IPickerViewOperation
    /* renamed from: a */
    public void mo9889a(View view, boolean z) {
        this.f26420g.mo9900a(view, z);
        m9891a(view);
        view.setOnClickListener(z ? new View.OnClickListener() { // from class: com.monter.scrollpiker.piker.f.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (ScrollPickerAdapter.this.f26416c != null) {
                    ScrollPickerAdapter.this.f26416c.m9874a(view2);
                }
            }
        } : null);
    }

    @Override // com.monter.scrollpiker.piker.IPickerViewOperation
    /* renamed from: a */
    public void mo9890a(View view, int i) {
        this.f26420g.mo9902a(view, i);
        m9891a(view);
        AbstractC4710b bVar = this.f26417d;
        if (bVar != null) {
            bVar.m9873a(view, i);
        }
    }

    /* renamed from: a */
    private void m9891a(View view) {
        int height = view.getHeight();
        if (height > this.f26422i) {
            this.f26422i = height;
        }
        int width = view.getWidth();
        if (width > this.f26423j) {
            this.f26423j = width;
        }
        view.setMinimumHeight(this.f26422i);
        view.setMinimumWidth(this.f26423j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ScrollPickerAdapter.java */
    /* renamed from: com.monter.scrollpiker.piker.f$d */
    /* loaded from: classes2.dex */
    public static class C4712d extends RecyclerView.AbstractC0832u {

        /* renamed from: F */
        private View f26426F;

        private C4712d(@NonNull View view) {
            super(view);
            this.f26426F = view;
        }
    }

    /* compiled from: ScrollPickerAdapter.java */
    /* renamed from: com.monter.scrollpiker.piker.f$c */
    /* loaded from: classes2.dex */
    public static class C4711c<T> {

        /* renamed from: a */
        private ScrollPickerAdapter f26425a;

        public C4711c(Context context) {
            this.f26425a = new ScrollPickerAdapter(context);
        }

        /* renamed from: a */
        public C4711c<T> m9871a(int i) {
            this.f26425a.f26418e = i;
            return this;
        }

        /* renamed from: a */
        public C4711c<T> m9866a(List<T> list) {
            this.f26425a.f26414a.clear();
            this.f26425a.f26414a.addAll(list);
            return this;
        }

        /* renamed from: a */
        public C4711c<T> m9869a(AbstractC4709a aVar) {
            this.f26425a.f26416c = aVar;
            return this;
        }

        /* renamed from: b */
        public C4711c<T> m9865b(int i) {
            this.f26425a.f26419f = i;
            return this;
        }

        /* renamed from: a */
        public C4711c<T> m9870a(IViewProvider cVar) {
            this.f26425a.f26420g = cVar;
            return this;
        }

        /* renamed from: a */
        public C4711c<T> m9867a(String str) {
            this.f26425a.f26421h = Color.parseColor(str);
            return this;
        }

        /* renamed from: a */
        public C4711c<T> m9868a(AbstractC4710b bVar) {
            this.f26425a.f26417d = bVar;
            return this;
        }

        /* renamed from: a */
        public ScrollPickerAdapter m9872a() {
            m9864b(this.f26425a.f26414a);
            this.f26425a.notifyDataSetChanged();
            return this.f26425a;
        }

        /* renamed from: b */
        private void m9864b(List list) {
            int i = this.f26425a.f26419f;
            int i2 = this.f26425a.f26418e;
            for (int i3 = 0; i3 < this.f26425a.f26418e; i3++) {
                list.add(0, null);
            }
            for (int i4 = 0; i4 < (i - i2) - 1; i4++) {
                list.add(null);
            }
        }
    }
}
