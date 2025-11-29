package com.shizhefei.view.indicator;

import android.content.Context;
import android.graphics.Canvas;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.shizhefei.view.indicator.Indicator;
import com.shizhefei.view.indicator.p399a.ScrollBar;

/* loaded from: classes.dex */
public class RecyclerIndicatorView extends RecyclerView implements Indicator {

    /* renamed from: a */
    private Indicator.AbstractC3804b f17839a;

    /* renamed from: b */
    private C3799a f17840b;

    /* renamed from: c */
    private LinearLayoutManager f17841c;

    /* renamed from: d */
    private float f17842d;

    /* renamed from: e */
    private int f17843e;

    /* renamed from: g */
    private Indicator.AbstractC3805c f17845g;

    /* renamed from: h */
    private Indicator.AbstractC3806d f17846h;

    /* renamed from: i */
    private ScrollBar f17847i;

    /* renamed from: j */
    private Indicator.AbstractC3807e f17848j;

    /* renamed from: m */
    private int f17851m;

    /* renamed from: n */
    private int f17852n;

    /* renamed from: o */
    private int f17853o;

    /* renamed from: p */
    private int f17854p;

    /* renamed from: f */
    private int f17844f = -1;

    /* renamed from: k */
    private int[] f17849k = {-1, -1};

    /* renamed from: l */
    private boolean f17850l = true;

    public Indicator.AbstractC3807e getOnTransitionListener() {
        return null;
    }

    public RecyclerIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m6451a();
    }

    /* renamed from: a */
    private void m6451a() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        this.f17841c = linearLayoutManager;
        setLayoutManager(linearLayoutManager);
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public void setAdapter(Indicator.AbstractC3804b bVar) {
        this.f17839a = bVar;
        this.f17840b = new C3799a(bVar);
        setAdapter(this.f17840b);
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public void setOnItemSelectListener(Indicator.AbstractC3806d dVar) {
        this.f17846h = dVar;
    }

    public Indicator.AbstractC3806d getOnItemSelectListener() {
        return this.f17846h;
    }

    public void setOnTransitionListener(Indicator.AbstractC3807e eVar) {
        this.f17848j = eVar;
        m6444c(this.f17853o);
        m6442d(this.f17853o);
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public void setScrollBar(ScrollBar bVar) {
        this.f17847i = bVar;
    }

    public Indicator.AbstractC3804b getIndicatorAdapter() {
        return this.f17839a;
    }

    public void setCurrentItem(int i) {
        mo6431a(i, true);
    }

    @Override // com.shizhefei.view.indicator.Indicator
    /* renamed from: a */
    public void mo6431a(int i, boolean z) {
        this.f17854p = this.f17853o;
        this.f17853o = i;
        if (this.f17851m == 0) {
            m6450a(i, 0.0f);
            m6444c(i);
            this.f17844f = i;
        } else if (this.f17846h == null) {
            m6444c(i);
        }
        Indicator.AbstractC3806d dVar = this.f17846h;
        if (dVar != null) {
            dVar.mo6417a(m6446b(i), this.f17853o, this.f17854p);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Indicator.AbstractC3804b bVar = this.f17839a;
        if (bVar != null && bVar.mo6415a() > 0) {
            m6450a(this.f17853o, 0.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = this.f17844f;
        if (i5 != -1) {
            this.f17841c.findViewByPosition(i5);
            m6450a(this.f17844f, 0.0f);
            this.f17844f = -1;
        }
    }

    /* renamed from: c */
    private void m6444c(int i) {
        View b = m6446b(this.f17854p);
        if (b != null) {
            b.setSelected(false);
        }
        View b2 = m6446b(i);
        if (b2 != null) {
            b2.setSelected(true);
        }
    }

    /* renamed from: d */
    private void m6442d(int i) {
        if (this.f17848j != null) {
            View b = m6446b(this.f17854p);
            if (b != null) {
                this.f17848j.mo6424a(b, this.f17854p, 0.0f);
            }
            View b2 = m6446b(i);
            if (b2 != null) {
                this.f17848j.mo6424a(b2, i, 1.0f);
            }
        }
    }

    /* renamed from: a */
    protected void m6450a(int i, float f) {
        int i2;
        int[] iArr;
        View findViewByPosition = this.f17841c.findViewByPosition(i);
        int i3 = i + 1;
        View findViewByPosition2 = this.f17841c.findViewByPosition(i3);
        if (findViewByPosition != null) {
            float measuredWidth = getMeasuredWidth() / 2.0f;
            float measuredWidth2 = measuredWidth - (findViewByPosition.getMeasuredWidth() / 2.0f);
            i2 = findViewByPosition2 != null ? (int) (measuredWidth2 - (((findViewByPosition.getMeasuredWidth() - (measuredWidth - (findViewByPosition2.getMeasuredWidth() / 2.0f))) + measuredWidth2) * f)) : (int) measuredWidth2;
        } else {
            i2 = 0;
        }
        if (this.f17848j != null) {
            for (int i4 : this.f17849k) {
                View b = m6446b(i4);
                if (!(i4 == i || i4 == i3 || b == null)) {
                    this.f17848j.mo6424a(b, i4, 0.0f);
                }
            }
            View b2 = m6446b(this.f17854p);
            if (b2 != null) {
                this.f17848j.mo6424a(b2, this.f17854p, 0.0f);
            }
            this.f17841c.scrollToPositionWithOffset(i, i2);
            View b3 = m6446b(i);
            if (b3 != null) {
                this.f17848j.mo6424a(b3, i, 1.0f - f);
                this.f17849k[0] = i;
            }
            View b4 = m6446b(i3);
            if (b4 != null) {
                this.f17848j.mo6424a(b4, i3, f);
                this.f17849k[1] = i3;
            }
        }
    }

    /* renamed from: b */
    public View m6446b(int i) {
        LinearLayout linearLayout = (LinearLayout) this.f17841c.findViewByPosition(i);
        return linearLayout != null ? linearLayout.getChildAt(0) : linearLayout;
    }

    public int getCurrentItem() {
        return this.f17853o;
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public int getPreSelectItem() {
        return this.f17854p;
    }

    @Override // com.shizhefei.view.indicator.Indicator
    /* renamed from: a */
    public void mo6432a(int i, float f, int i2) {
        this.f17843e = i2;
        this.f17852n = i;
        this.f17842d = f;
        ScrollBar bVar = this.f17847i;
        if (bVar != null) {
            bVar.mo6436a(this.f17852n, f, i2);
        }
        m6450a(i, f);
    }

    @Override // com.shizhefei.view.indicator.Indicator
    /* renamed from: a */
    public void mo6433a(int i) {
        this.f17851m = i;
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public void setItemClickable(boolean z) {
        this.f17850l = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.shizhefei.view.indicator.RecyclerIndicatorView$a */
    /* loaded from: classes.dex */
    public class C3799a extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

        /* renamed from: b */
        private Indicator.AbstractC3804b f17857b;

        /* renamed from: c */
        private View.OnClickListener f17858c = new View.OnClickListener() { // from class: com.shizhefei.view.indicator.RecyclerIndicatorView.a.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (RecyclerIndicatorView.this.f17850l) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (RecyclerIndicatorView.this.f17845g == null || !RecyclerIndicatorView.this.f17845g.m6425a(RecyclerIndicatorView.this.m6446b(intValue), intValue)) {
                        RecyclerIndicatorView.this.mo6431a(intValue, true);
                    }
                }
            }
        };

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
        public int getItemViewType(int i) {
            return 1;
        }

        public C3799a(Indicator.AbstractC3804b bVar) {
            this.f17857b = bVar;
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
        public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
            LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
            linearLayout.setLayoutParams(new RecyclerView.C0663j(-2, -1));
            return new RecyclerView.AbstractC0681x(linearLayout) { // from class: com.shizhefei.view.indicator.RecyclerIndicatorView.a.1
            };
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
        public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
            LinearLayout linearLayout = (LinearLayout) xVar.itemView;
            View childAt = linearLayout.getChildAt(0);
            linearLayout.removeAllViews();
            linearLayout.addView(this.f17857b.mo6414a(i, childAt, linearLayout));
            linearLayout.setTag(Integer.valueOf(i));
            linearLayout.setOnClickListener(this.f17858c);
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
        public void onViewAttachedToWindow(RecyclerView.AbstractC0681x xVar) {
            super.onViewAttachedToWindow(xVar);
            int layoutPosition = xVar.getLayoutPosition();
            boolean z = false;
            View childAt = ((LinearLayout) xVar.itemView).getChildAt(0);
            if (RecyclerIndicatorView.this.f17853o == layoutPosition) {
                z = true;
            }
            childAt.setSelected(z);
            if (RecyclerIndicatorView.this.f17848j == null) {
                return;
            }
            if (RecyclerIndicatorView.this.f17853o == layoutPosition) {
                RecyclerIndicatorView.this.f17848j.mo6424a(childAt, layoutPosition, 1.0f);
            } else {
                RecyclerIndicatorView.this.f17848j.mo6424a(childAt, layoutPosition, 0.0f);
            }
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
        public int getItemCount() {
            Indicator.AbstractC3804b bVar = this.f17857b;
            if (bVar == null) {
                return 0;
            }
            return bVar.mo6415a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ScrollBar bVar = this.f17847i;
        if (bVar != null && bVar.mo6435b() == ScrollBar.EnumC3802a.CENTENT_BACKGROUND) {
            m6448a(canvas);
        }
        super.dispatchDraw(canvas);
        ScrollBar bVar2 = this.f17847i;
        if (bVar2 != null && bVar2.mo6435b() != ScrollBar.EnumC3802a.CENTENT_BACKGROUND) {
            m6448a(canvas);
        }
    }

    /* renamed from: a */
    private void m6448a(Canvas canvas) {
        int i;
        int i2;
        float f;
        C3799a aVar = this.f17840b;
        if (aVar != null && this.f17847i != null && aVar.getItemCount() != 0) {
            switch (this.f17847i.mo6435b()) {
                case CENTENT_BACKGROUND:
                case CENTENT:
                    i = (getHeight() - this.f17847i.mo6437a(getHeight())) / 2;
                    break;
                case TOP:
                case TOP_FLOAT:
                    i = 0;
                    break;
                default:
                    i = getHeight() - this.f17847i.mo6437a(getHeight());
                    break;
            }
            if (this.f17851m == 0) {
                View findViewByPosition = this.f17841c.findViewByPosition(this.f17853o);
                i2 = m6449a(this.f17853o, 0.0f, true);
                if (findViewByPosition != null) {
                    f = findViewByPosition.getLeft();
                } else {
                    return;
                }
            } else {
                View findViewByPosition2 = this.f17841c.findViewByPosition(this.f17852n);
                i2 = m6449a(this.f17852n, this.f17842d, true);
                if (findViewByPosition2 != null) {
                    f = (findViewByPosition2.getMeasuredWidth() * this.f17842d) + findViewByPosition2.getLeft();
                } else {
                    return;
                }
            }
            int width = this.f17847i.mo6438a().getWidth();
            float f2 = f + ((i2 - width) / 2);
            int save = canvas.save();
            canvas.translate(f2, i);
            canvas.clipRect(0, 0, width, this.f17847i.mo6438a().getHeight());
            this.f17847i.mo6438a().draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    /* renamed from: a */
    private int m6449a(int i, float f, boolean z) {
        ScrollBar bVar = this.f17847i;
        if (bVar == null) {
            return 0;
        }
        View a = bVar.mo6438a();
        if (a.isLayoutRequested() || z) {
            View findViewByPosition = this.f17841c.findViewByPosition(i);
            View findViewByPosition2 = this.f17841c.findViewByPosition(i + 1);
            if (findViewByPosition != null) {
                int width = (int) ((findViewByPosition.getWidth() * (1.0f - f)) + (findViewByPosition2 == null ? 0.0f : findViewByPosition2.getWidth() * f));
                int b = this.f17847i.mo6434b(width);
                int a2 = this.f17847i.mo6437a(getHeight());
                a.measure(b, a2);
                a.layout(0, 0, b, a2);
                return width;
            }
        }
        return this.f17847i.mo6438a().getWidth();
    }

    public void setOnIndicatorItemClickListener(Indicator.AbstractC3805c cVar) {
        this.f17845g = cVar;
    }

    public Indicator.AbstractC3805c getOnIndicatorItemClickListener() {
        return this.f17845g;
    }
}
