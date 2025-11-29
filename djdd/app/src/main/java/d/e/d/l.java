package d.e.d;

import a.b.a.g0;
import android.content.Context;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.shoujiduoduo.dj.R;
import java.util.List;

/* compiled from: EditItemAdapter.java */
/* loaded from: classes.dex */
public class l extends RecyclerView.g {
    public static final int TYPE_SELECTED_ITEM = 1;
    public static final int TYPE_SELECTE_TITLE = -1001;
    public static final int TYPE_UNSELECTE_ITEM = 2;
    public static final int TYPE_UNSELECTE_TITLE = -1002;

    /* renamed from: c  reason: collision with root package name */
    private int f8880c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f8881d;

    /* renamed from: e  reason: collision with root package name */
    private List<n0> f8882e;

    /* renamed from: f  reason: collision with root package name */
    private Context f8883f;

    /* compiled from: EditItemAdapter.java */
    /* loaded from: classes.dex */
    class a extends GridLayoutManager.b {
        a() {
        }

        public int b(int i2) {
            int b2 = l.this.b(i2);
            return (b2 == 1 || b2 == 2) ? 4 : 12;
        }
    }

    /* compiled from: EditItemAdapter.java */
    /* loaded from: classes.dex */
    private class b extends RecyclerView.d0 {
        TextView I;
        TextView J;

        /* compiled from: EditItemAdapter.java */
        /* loaded from: classes.dex */
        class a implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ l f8885a;

            a(l lVar) {
                this.f8885a = lVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                l lVar = l.this;
                lVar.f8881d = !lVar.f8881d;
                l.this.d();
            }
        }

        b(View view) {
            super(view);
            this.I = (TextView) view.findViewById(R.id.tv_subtitle);
            this.I.setText("长按拖拽排序");
            this.J = (TextView) view.findViewById(R.id.tv_edit);
            this.J.setOnClickListener(new a(l.this));
        }
    }

    /* compiled from: EditItemAdapter.java */
    /* loaded from: classes.dex */
    private class c extends RecyclerView.d0 {
        TextView I;
        View J;

        /* compiled from: EditItemAdapter.java */
        /* loaded from: classes.dex */
        class a implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ l f8887a;

            a(l lVar) {
                this.f8887a = lVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view.getTag() != null) {
                    if (l.this.f()) {
                        l lVar = l.this;
                        lVar.c(lVar.f8882e.size() - 1);
                    }
                    n0 n0Var = (n0) view.getTag();
                    n0Var.f8971c = false;
                    int indexOf = l.this.f8882e.indexOf(n0Var);
                    l.this.f8882e.remove(indexOf);
                    l.this.f8882e.add(n0Var);
                    l lVar2 = l.this;
                    lVar2.a(indexOf, lVar2.f8882e.size() - 1);
                    l.d(l.this);
                }
            }
        }

        c(View view) {
            super(view);
            this.I = (TextView) view.findViewById(R.id.tv_name);
            this.J = view.findViewById(R.id.iv_cancel);
            this.J.setOnClickListener(new a(l.this));
        }
    }

    /* compiled from: EditItemAdapter.java */
    /* loaded from: classes.dex */
    private class d extends RecyclerView.d0 {
        View I;

        d(View view) {
            super(view);
            view.findViewById(R.id.tv_edit).setVisibility(8);
            ((TextView) view.findViewById(R.id.tv_title)).setText("频道推荐");
            ((TextView) view.findViewById(R.id.tv_subtitle)).setText("点击添加频道");
            this.I = view;
        }
    }

    /* compiled from: EditItemAdapter.java */
    /* loaded from: classes.dex */
    private class e extends RecyclerView.d0 {
        TextView I;
        View J;

        /* compiled from: EditItemAdapter.java */
        /* loaded from: classes.dex */
        class a implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ l f8889a;

            a(l lVar) {
                this.f8889a = lVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view.getTag() != null) {
                    n0 n0Var = (n0) view.getTag();
                    n0Var.f8971c = true;
                    int indexOf = l.this.f8882e.indexOf(n0Var);
                    l.this.f8882e.remove(n0Var);
                    l.this.f8882e.add(l.this.f8880c, n0Var);
                    l lVar = l.this;
                    lVar.a(indexOf, lVar.f8880c);
                    l.c(l.this);
                    if (l.this.f()) {
                        l lVar2 = l.this;
                        lVar2.c(lVar2.f8882e.size() - 1);
                    }
                }
            }
        }

        e(View view) {
            super(view);
            this.J = view;
            this.I = (TextView) view.findViewById(R.id.tv_name);
            this.J.setOnClickListener(new a(l.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(Context context, int i2) {
        this.f8883f = context;
        this.f8880c = i2;
    }

    static /* synthetic */ int c(l lVar) {
        int i2 = lVar.f8880c;
        lVar.f8880c = i2 + 1;
        return i2;
    }

    static /* synthetic */ int d(l lVar) {
        int i2 = lVar.f8880c;
        lVar.f8880c = i2 - 1;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        return this.f8880c == this.f8882e.size() - 1;
    }

    @g0
    public RecyclerView.d0 b(@g0 ViewGroup viewGroup, int i2) {
        if (i2 == 1) {
            return new c(LayoutInflater.from(this.f8883f).inflate(R.layout.item_edit_item_selecte, viewGroup, false));
        }
        if (i2 == 2) {
            return new e(LayoutInflater.from(this.f8883f).inflate(R.layout.item_edit_item_unselecte, viewGroup, false));
        }
        if (i2 == -1001) {
            return new b(LayoutInflater.from(this.f8883f).inflate(R.layout.item_edit_title, viewGroup, false));
        }
        return new d(LayoutInflater.from(this.f8883f).inflate(R.layout.item_edit_title, viewGroup, false));
    }

    public List<n0> e() {
        return this.f8882e;
    }

    public void a(List<n0> list) {
        this.f8882e = list;
        d();
    }

    public void e(int i2, int i3) {
        this.f8882e.remove(i2);
        this.f8882e.add(i3, this.f8882e.get(i2));
        a(i2, i3);
    }

    public int a() {
        return this.f8882e.size();
    }

    public void a(@g0 RecyclerView recyclerView) {
        l.super.a(recyclerView);
        GridLayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            layoutManager.a(new a());
        }
    }

    public void b(@g0 RecyclerView.d0 d0Var, int i2) {
        int b2 = b(i2);
        n0 n0Var = this.f8882e.get(i2);
        if (b2 == 1) {
            c cVar = (c) d0Var;
            cVar.I.setText(n0Var.f8969a);
            if (i2 > 3) {
                cVar.I.setTextColor(-16777216);
            } else {
                cVar.I.setTextColor(-10066330);
            }
            cVar.J.setTag(n0Var);
            if (i2 <= 3 || !this.f8881d) {
                cVar.J.setVisibility(8);
            } else {
                cVar.J.setVisibility(0);
            }
        } else if (b2 == 2) {
            e eVar = (e) d0Var;
            eVar.I.setText(String.format("+%s", n0Var.f8969a));
            eVar.J.setTag(n0Var);
        } else if (b2 == -1001) {
            b bVar = (b) d0Var;
            if (this.f8881d) {
                bVar.J.setText("完成");
            } else {
                bVar.J.setText("编辑");
            }
        } else if (b2 == -1002) {
            d dVar = (d) d0Var;
            if (this.f8880c == this.f8882e.size() - 1) {
                dVar.I.setVisibility(8);
            } else {
                dVar.I.setVisibility(0);
            }
        }
    }

    public int b(int i2) {
        n0 n0Var = this.f8882e.get(i2);
        int i3 = n0Var.f8970b.f3681e;
        return i3 > -1000 ? n0Var.f8971c ? 1 : 2 : i3;
    }
}
