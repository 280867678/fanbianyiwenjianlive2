package com.niming.weipa.ui.discovered.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.m;
import com.blankj.utilcode.util.k0;
import com.niming.weipa.model.SeriesType;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class DiscoveredTagView extends RelativeLayout {
    private Context o0;
    private RecyclerView p0;
    private TextView q0;
    private List<SeriesType> r0;
    private ImageView s0;
    private LinearLayout t0;
    private ChipsLayoutManager u0;
    private boolean v0;
    com.niming.weipa.ui.discovered.widget.a w0;
    private d x0;
    private c y0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DiscoveredTagView discoveredTagView = DiscoveredTagView.this;
            discoveredTagView.v0 = !discoveredTagView.v0;
            DiscoveredTagView.this.a();
            DiscoveredTagView discoveredTagView2 = DiscoveredTagView.this;
            com.niming.weipa.ui.discovered.widget.a aVar = discoveredTagView2.w0;
            if (aVar != null) {
                aVar.a(discoveredTagView2.v0);
            }
        }
    }

    /* loaded from: classes2.dex */
    class b implements c {
        b() {
        }

        @Override // com.niming.weipa.ui.discovered.widget.DiscoveredTagView.c
        public void a(int i) {
            DiscoveredTagView discoveredTagView = DiscoveredTagView.this;
            com.niming.weipa.ui.discovered.widget.a aVar = discoveredTagView.w0;
            if (aVar != null) {
                aVar.a(((SeriesType) discoveredTagView.r0.get(i)).getKeysTitle(), i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface c {
        void a(int i);
    }

    /* loaded from: classes2.dex */
    public static class d extends RecyclerView.Adapter<e> {

        /* renamed from: a  reason: collision with root package name */
        protected List<SeriesType> f8472a;

        /* renamed from: b  reason: collision with root package name */
        protected c f8473b;

        /* renamed from: c  reason: collision with root package name */
        protected int f8474c;

        /* renamed from: d  reason: collision with root package name */
        protected boolean f8475d;

        public d(List<SeriesType> list, c cVar, int i) {
            this.f8472a = list;
            this.f8474c = i;
            this.f8473b = cVar;
        }

        public void a(List<SeriesType> list, boolean z) {
            this.f8472a = list;
            this.f8475d = z;
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (this.f8475d) {
                List<SeriesType> list = this.f8472a;
                if (list == null) {
                    return 0;
                }
                return list.size();
            }
            List<SeriesType> list2 = this.f8472a;
            if (list2 == null) {
                return 0;
            }
            if (list2.size() >= 8) {
                return 8;
            }
            return this.f8472a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public e onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new e(LayoutInflater.from(viewGroup.getContext()).inflate(this.f8474c, viewGroup, false), this.f8473b);
        }

        /* renamed from: a */
        public void onBindViewHolder(e eVar, int i) {
            eVar.a(this.f8472a.get(i).getKeysTitle());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class e extends RecyclerView.a0 {

        /* renamed from: a  reason: collision with root package name */
        TextView f8476a;

        /* loaded from: classes2.dex */
        class a implements View.OnClickListener {
            final /* synthetic */ c o0;

            a(c cVar) {
                this.o0 = cVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                c cVar = this.o0;
                if (cVar != null) {
                    cVar.a(e.this.getAdapterPosition());
                }
            }
        }

        public e(View view, c cVar) {
            super(view);
            this.f8476a = (TextView) view.findViewById(R.id.tv_tag);
            this.f8476a.setOnClickListener(new a(cVar));
        }

        void a(String str) {
            this.f8476a.setText(str);
        }
    }

    public DiscoveredTagView(Context context) {
        this(context, null);
    }

    public List<SeriesType> getDatas() {
        return this.r0;
    }

    public void setDatas(List<SeriesType> list) {
        this.r0 = list;
        c();
    }

    public void setDiscoveredTagViewListener(com.niming.weipa.ui.discovered.widget.a aVar) {
        this.w0 = aVar;
    }

    public DiscoveredTagView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void b() {
        LayoutInflater.from(this.o0).inflate(R.layout.view_discovered_tag, this);
        this.p0 = (RecyclerView) findViewById(R.id.recycler_view);
        this.t0 = (LinearLayout) findViewById(R.id.ll_expend);
        this.q0 = (TextView) findViewById(R.id.tv_expend);
        this.s0 = (ImageView) findViewById(R.id.iv_expend);
        this.q0.setOnClickListener(new a());
        this.u0 = ChipsLayoutManager.a(getContext()).a();
        this.p0.setLayoutManager(this.u0);
        this.p0.addItemDecoration(new m(0, 20));
        this.x0 = new d(new ArrayList(), this.y0, R.layout.view_item_discovered_tag);
        this.p0.setAdapter(this.x0);
    }

    private void c() {
        if (k0.a((Collection) this.r0)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        if (this.r0.size() < 8) {
            this.t0.setVisibility(8);
        } else {
            this.t0.setVisibility(0);
        }
        this.x0.a(this.r0, this.v0);
    }

    public DiscoveredTagView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.v0 = false;
        this.y0 = new b();
        this.o0 = context;
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        c();
        if (this.v0) {
            this.q0.setText("收起全部");
            this.s0.setRotation(180.0f);
            return;
        }
        this.q0.setText("加载更多");
        this.s0.setRotation(0.0f);
    }
}
