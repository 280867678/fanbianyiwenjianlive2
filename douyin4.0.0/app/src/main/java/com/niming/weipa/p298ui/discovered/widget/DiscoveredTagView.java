package com.niming.weipa.p298ui.discovered.widget;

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
import com.beloo.widget.chipslayoutmanager.SpacingItemDecoration;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.weipa.model.SeriesType;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.discovered.widget.DiscoveredTagView */
/* loaded from: classes2.dex */
public class DiscoveredTagView extends RelativeLayout {

    /* renamed from: a */
    DiscoveredTagViewListener f29547a;

    /* renamed from: b */
    private Context f29548b;

    /* renamed from: c */
    private RecyclerView f29549c;

    /* renamed from: d */
    private TextView f29550d;

    /* renamed from: e */
    private List<SeriesType> f29551e;

    /* renamed from: f */
    private ImageView f29552f;

    /* renamed from: g */
    private LinearLayout f29553g;

    /* renamed from: h */
    private ChipsLayoutManager f29554h;

    /* renamed from: i */
    private boolean f29555i;

    /* renamed from: j */
    private C5351b f29556j;

    /* renamed from: k */
    private AbstractC5350a f29557k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.niming.weipa.ui.discovered.widget.DiscoveredTagView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5350a {
        /* renamed from: a */
        void mo10863a(int i);
    }

    public List<SeriesType> getDatas() {
        return this.f29551e;
    }

    public void setDatas(List<SeriesType> list) {
        this.f29551e = list;
        m10870a();
    }

    /* renamed from: a */
    private void m10870a() {
        if (ObjectUtils.m30709a((Collection) this.f29551e)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        if (this.f29551e.size() < 8) {
            this.f29553g.setVisibility(8);
        } else {
            this.f29553g.setVisibility(0);
        }
        this.f29556j.m10860a(this.f29551e, this.f29555i);
    }

    public void setDiscoveredTagViewListener(DiscoveredTagViewListener aVar) {
        this.f29547a = aVar;
    }

    public DiscoveredTagView(Context context) {
        this(context, null);
    }

    public DiscoveredTagView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DiscoveredTagView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29555i = false;
        this.f29557k = new AbstractC5350a() { // from class: com.niming.weipa.ui.discovered.widget.DiscoveredTagView.2
            @Override // com.niming.weipa.p298ui.discovered.widget.DiscoveredTagView.AbstractC5350a
            /* renamed from: a */
            public void mo10863a(int i2) {
                if (DiscoveredTagView.this.f29547a != null) {
                    DiscoveredTagView.this.f29547a.m10858a(((SeriesType) DiscoveredTagView.this.f29551e.get(i2)).getKeysTitle(), i2);
                }
            }
        };
        this.f29548b = context;
        m10867b();
    }

    /* renamed from: b */
    private void m10867b() {
        LayoutInflater.from(this.f29548b).inflate(R.layout.view_discovered_tag, this);
        this.f29549c = (RecyclerView) findViewById(R.id.recycler_view);
        this.f29553g = (LinearLayout) findViewById(R.id.ll_expend);
        this.f29550d = (TextView) findViewById(R.id.tv_expend);
        this.f29552f = (ImageView) findViewById(R.id.iv_expend);
        this.f29550d.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.discovered.widget.DiscoveredTagView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DiscoveredTagView discoveredTagView = DiscoveredTagView.this;
                discoveredTagView.f29555i = !discoveredTagView.f29555i;
                DiscoveredTagView.this.m10865c();
                if (DiscoveredTagView.this.f29547a != null) {
                    DiscoveredTagView.this.f29547a.m10857a(DiscoveredTagView.this.f29555i);
                }
            }
        });
        this.f29554h = ChipsLayoutManager.m32304a(getContext()).m32267a();
        this.f29549c.setLayoutManager(this.f29554h);
        this.f29549c.addItemDecoration(new SpacingItemDecoration(0, 20));
        this.f29556j = new C5351b(new ArrayList(), this.f29557k, R.layout.view_item_discovered_tag);
        this.f29549c.setAdapter(this.f29556j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m10865c() {
        m10870a();
        if (this.f29555i) {
            this.f29550d.setText("收起全部");
            this.f29552f.setRotation(180.0f);
            return;
        }
        this.f29550d.setText("加载更多");
        this.f29552f.setRotation(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.niming.weipa.ui.discovered.widget.DiscoveredTagView$c */
    /* loaded from: classes2.dex */
    public static class C5352c extends RecyclerView.AbstractC0959t {

        /* renamed from: a */
        TextView f29564a;

        public C5352c(View view, final AbstractC5350a aVar) {
            super(view);
            this.f29564a = (TextView) view.findViewById(R.id.tv_tag);
            this.f29564a.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.discovered.widget.DiscoveredTagView.c.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    AbstractC5350a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.mo10863a(C5352c.this.getAdapterPosition());
                    }
                }
            });
        }

        /* renamed from: a */
        void m10859a(String str) {
            this.f29564a.setText(str);
        }
    }

    /* renamed from: com.niming.weipa.ui.discovered.widget.DiscoveredTagView$b */
    /* loaded from: classes2.dex */
    public static class C5351b extends RecyclerView.Adapter<C5352c> {

        /* renamed from: a */
        protected List<SeriesType> f29560a;

        /* renamed from: b */
        protected AbstractC5350a f29561b;

        /* renamed from: c */
        protected int f29562c;

        /* renamed from: d */
        protected boolean f29563d;

        /* renamed from: a */
        public void m10860a(List<SeriesType> list, boolean z) {
            this.f29560a = list;
            this.f29563d = z;
            notifyDataSetChanged();
        }

        public C5351b(List<SeriesType> list, AbstractC5350a aVar, int i) {
            this.f29560a = list;
            this.f29562c = i;
            this.f29561b = aVar;
        }

        /* renamed from: a */
        public C5352c onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new C5352c(LayoutInflater.from(viewGroup.getContext()).inflate(this.f29562c, viewGroup, false), this.f29561b);
        }

        /* renamed from: a */
        public void onBindViewHolder(C5352c cVar, int i) {
            cVar.m10859a(this.f29560a.get(i).getKeysTitle());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (this.f29563d) {
                List<SeriesType> list = this.f29560a;
                if (list == null) {
                    return 0;
                }
                return list.size();
            }
            List<SeriesType> list2 = this.f29560a;
            if (list2 == null) {
                return 0;
            }
            if (list2.size() >= 8) {
                return 8;
            }
            return this.f29560a.size();
        }
    }
}
