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

/* compiled from: ScrollPickerAdapter.java */
/* loaded from: classes2.dex */
public class f<T> extends RecyclerView.Adapter<e> implements com.monter.scrollpiker.piker.b {
    private List<T> o0;
    private Context p0;
    private b q0;
    private c r0;
    private int s0;
    private int t0;
    private com.monter.scrollpiker.piker.c u0;
    private int v0;
    private int w0;
    private int x0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ScrollPickerAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (f.this.q0 != null) {
                f.this.q0.a(view);
            }
        }
    }

    /* compiled from: ScrollPickerAdapter.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(View view);
    }

    /* compiled from: ScrollPickerAdapter.java */
    /* loaded from: classes2.dex */
    public interface c {
        void a(View view, int i);
    }

    /* compiled from: ScrollPickerAdapter.java */
    /* loaded from: classes2.dex */
    public static class d<T> {

        /* renamed from: a  reason: collision with root package name */
        private f f8220a;

        public d(Context context) {
            this.f8220a = new f(context, null);
        }

        public d<T> a(int i) {
            this.f8220a.s0 = i;
            return this;
        }

        public d<T> b(int i) {
            this.f8220a.t0 = i;
            return this;
        }

        private void b(List list) {
            int i = this.f8220a.t0;
            int i2 = this.f8220a.s0;
            for (int i3 = 0; i3 < this.f8220a.s0; i3++) {
                list.add(0, null);
            }
            for (int i4 = 0; i4 < (i - i2) - 1; i4++) {
                list.add(null);
            }
        }

        public d<T> a(List<T> list) {
            this.f8220a.o0.clear();
            this.f8220a.o0.addAll(list);
            return this;
        }

        public d<T> a(b bVar) {
            this.f8220a.q0 = bVar;
            return this;
        }

        public d<T> a(com.monter.scrollpiker.piker.c cVar) {
            this.f8220a.u0 = cVar;
            return this;
        }

        public d<T> a(String str) {
            this.f8220a.v0 = Color.parseColor(str);
            return this;
        }

        public d<T> a(c cVar) {
            this.f8220a.r0 = cVar;
            return this;
        }

        public f a() {
            b(this.f8220a.o0);
            this.f8220a.notifyDataSetChanged();
            return this.f8220a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ScrollPickerAdapter.java */
    /* loaded from: classes2.dex */
    public static class e extends RecyclerView.a0 {

        /* renamed from: a  reason: collision with root package name */
        private View f8221a;

        /* synthetic */ e(View view, a aVar) {
            this(view);
        }

        private e(@NonNull View view) {
            super(view);
            this.f8221a = view;
        }
    }

    /* synthetic */ f(Context context, a aVar) {
        this(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.o0.size();
    }

    private f(Context context) {
        this.t0 = 3;
        this.w0 = 0;
        this.x0 = 0;
        this.p0 = context;
        this.o0 = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public e onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (this.u0 == null) {
            this.u0 = new com.monter.scrollpiker.piker.a();
        }
        return new e(LayoutInflater.from(this.p0).inflate(this.u0.a(), viewGroup, false), null);
    }

    @Override // com.monter.scrollpiker.piker.b
    public int b() {
        return this.v0;
    }

    @Override // com.monter.scrollpiker.piker.b
    public int c() {
        return this.t0;
    }

    /* renamed from: a */
    public void onBindViewHolder(@NonNull e eVar, int i) {
        this.u0.a(eVar.f8221a, (View) this.o0.get(i));
    }

    @Override // com.monter.scrollpiker.piker.b
    public int a() {
        return this.s0;
    }

    @Override // com.monter.scrollpiker.piker.b
    public void a(View view, boolean z) {
        this.u0.a(view, z);
        a(view);
        view.setOnClickListener(z ? new a() : null);
    }

    @Override // com.monter.scrollpiker.piker.b
    public void a(View view, int i) {
        this.u0.a(view, i);
        a(view);
        c cVar = this.r0;
        if (cVar != null) {
            cVar.a(view, i);
        }
    }

    private void a(View view) {
        int height = view.getHeight();
        if (height > this.w0) {
            this.w0 = height;
        }
        int width = view.getWidth();
        if (width > this.x0) {
            this.x0 = width;
        }
        view.setMinimumHeight(this.w0);
        view.setMinimumWidth(this.x0);
    }
}
