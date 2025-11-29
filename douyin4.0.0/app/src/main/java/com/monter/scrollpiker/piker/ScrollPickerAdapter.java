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
public class ScrollPickerAdapter<T> extends RecyclerView.Adapter<C5101d> implements IPickerViewOperation {

    /* renamed from: a */
    private List<T> f28610a;

    /* renamed from: b */
    private Context f28611b;

    /* renamed from: c */
    private AbstractC5098a f28612c;

    /* renamed from: d */
    private AbstractC5099b f28613d;

    /* renamed from: e */
    private int f28614e;

    /* renamed from: f */
    private int f28615f;

    /* renamed from: g */
    private IViewProvider f28616g;

    /* renamed from: h */
    private int f28617h;

    /* renamed from: i */
    private int f28618i;

    /* renamed from: j */
    private int f28619j;

    /* compiled from: ScrollPickerAdapter.java */
    /* renamed from: com.monter.scrollpiker.piker.f$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5098a {
        /* renamed from: a */
        void m12288a(View view);
    }

    /* compiled from: ScrollPickerAdapter.java */
    /* renamed from: com.monter.scrollpiker.piker.f$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5099b {
        /* renamed from: a */
        void m12287a(View view, int i);
    }

    private ScrollPickerAdapter(Context context) {
        this.f28615f = 3;
        this.f28618i = 0;
        this.f28619j = 0;
        this.f28611b = context;
        this.f28610a = new ArrayList();
    }

    @NonNull
    /* renamed from: a */
    public C5101d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (this.f28616g == null) {
            this.f28616g = new DefaultItemViewProvider();
        }
        return new C5101d(LayoutInflater.from(this.f28611b).inflate(this.f28616g.mo12317a(), viewGroup, false));
    }

    /* renamed from: a */
    public void onBindViewHolder(@NonNull C5101d dVar, int i) {
        this.f28616g.mo12315a(dVar.f28622a, (View) this.f28610a.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f28610a.size();
    }

    @Override // com.monter.scrollpiker.piker.IPickerViewOperation
    /* renamed from: a */
    public int mo12306a() {
        return this.f28614e;
    }

    @Override // com.monter.scrollpiker.piker.IPickerViewOperation
    /* renamed from: b */
    public int mo12295b() {
        return this.f28615f;
    }

    @Override // com.monter.scrollpiker.piker.IPickerViewOperation
    /* renamed from: c */
    public int mo12292c() {
        return this.f28617h;
    }

    @Override // com.monter.scrollpiker.piker.IPickerViewOperation
    /* renamed from: a */
    public void mo12303a(View view, boolean z) {
        this.f28616g.mo12314a(view, z);
        m12305a(view);
        view.setOnClickListener(z ? new View.OnClickListener() { // from class: com.monter.scrollpiker.piker.f.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (ScrollPickerAdapter.this.f28612c != null) {
                    ScrollPickerAdapter.this.f28612c.m12288a(view2);
                }
            }
        } : null);
    }

    @Override // com.monter.scrollpiker.piker.IPickerViewOperation
    /* renamed from: a */
    public void mo12304a(View view, int i) {
        this.f28616g.mo12316a(view, i);
        m12305a(view);
        AbstractC5099b bVar = this.f28613d;
        if (bVar != null) {
            bVar.m12287a(view, i);
        }
    }

    /* renamed from: a */
    private void m12305a(View view) {
        int height = view.getHeight();
        if (height > this.f28618i) {
            this.f28618i = height;
        }
        int width = view.getWidth();
        if (width > this.f28619j) {
            this.f28619j = width;
        }
        view.setMinimumHeight(this.f28618i);
        view.setMinimumWidth(this.f28619j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ScrollPickerAdapter.java */
    /* renamed from: com.monter.scrollpiker.piker.f$d */
    /* loaded from: classes2.dex */
    public static class C5101d extends RecyclerView.AbstractC0959t {

        /* renamed from: a */
        private View f28622a;

        private C5101d(@NonNull View view) {
            super(view);
            this.f28622a = view;
        }
    }

    /* compiled from: ScrollPickerAdapter.java */
    /* renamed from: com.monter.scrollpiker.piker.f$c */
    /* loaded from: classes2.dex */
    public static class C5100c<T> {

        /* renamed from: a */
        private ScrollPickerAdapter f28621a;

        public C5100c(Context context) {
            this.f28621a = new ScrollPickerAdapter(context);
        }

        /* renamed from: a */
        public C5100c<T> m12285a(int i) {
            this.f28621a.f28614e = i;
            return this;
        }

        /* renamed from: a */
        public C5100c<T> m12280a(List<T> list) {
            this.f28621a.f28610a.clear();
            this.f28621a.f28610a.addAll(list);
            return this;
        }

        /* renamed from: a */
        public C5100c<T> m12283a(AbstractC5098a aVar) {
            this.f28621a.f28612c = aVar;
            return this;
        }

        /* renamed from: b */
        public C5100c<T> m12279b(int i) {
            this.f28621a.f28615f = i;
            return this;
        }

        /* renamed from: a */
        public C5100c<T> m12284a(IViewProvider cVar) {
            this.f28621a.f28616g = cVar;
            return this;
        }

        /* renamed from: a */
        public C5100c<T> m12281a(String str) {
            this.f28621a.f28617h = Color.parseColor(str);
            return this;
        }

        /* renamed from: a */
        public C5100c<T> m12282a(AbstractC5099b bVar) {
            this.f28621a.f28613d = bVar;
            return this;
        }

        /* renamed from: a */
        public ScrollPickerAdapter m12286a() {
            m12278b(this.f28621a.f28610a);
            this.f28621a.notifyDataSetChanged();
            return this.f28621a;
        }

        /* renamed from: b */
        private void m12278b(List list) {
            int i = this.f28621a.f28615f;
            int i2 = this.f28621a.f28614e;
            for (int i3 = 0; i3 < this.f28621a.f28614e; i3++) {
                list.add(0, null);
            }
            for (int i4 = 0; i4 < (i - i2) - 1; i4++) {
                list.add(null);
            }
        }
    }
}
