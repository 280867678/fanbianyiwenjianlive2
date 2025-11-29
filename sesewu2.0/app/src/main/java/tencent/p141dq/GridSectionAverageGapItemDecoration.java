package tencent.p141dq;

import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p213g3.SectionEntity;
import tencent.p583s1.outline;

/* renamed from: tencent.dq.b */
/* loaded from: classes.dex */
public class GridSectionAverageGapItemDecoration extends RecyclerView.AbstractC0168n {

    /* renamed from: a */
    public float f8051a;

    /* renamed from: b */
    public float f8052b;

    /* renamed from: c */
    public float f8053c;

    /* renamed from: d */
    public float f8054d;

    /* renamed from: g */
    public int f8057g;

    /* renamed from: h */
    public int f8058h;

    /* renamed from: i */
    public int f8059i;

    /* renamed from: k */
    public BaseSectionQuickAdapter f8061k;

    /* renamed from: e */
    public int f8055e = -1;

    /* renamed from: f */
    public int f8056f = -1;

    /* renamed from: j */
    public List<C1665b> f8060j = new ArrayList();

    /* renamed from: l */
    public RecyclerView.AbstractC0160i f8062l = new C1664a();

    /* compiled from: GridSectionAverageGapItemDecoration.java */
    /* renamed from: tencent.dq.b$b */
    /* loaded from: classes.dex */
    public class C1665b {

        /* renamed from: a */
        public int f8063a = 0;

        /* renamed from: b */
        public int f8064b = 0;

        public C1665b(GridSectionAverageGapItemDecoration bVar, C1664a aVar) {
        }

        public String toString() {
            StringBuilder T = outline.m3646T("Section{startPos=");
            T.append(this.f8063a);
            T.append(", endPos=");
            return outline.m3658H(T, this.f8064b, '}');
        }
    }

    public GridSectionAverageGapItemDecoration(float f, float f2, float f3, float f4) {
        this.f8051a = f;
        this.f8052b = f2;
        this.f8053c = f3;
        this.f8054d = f4;
    }

    /* renamed from: d */
    public final void m9027d() {
        BaseSectionQuickAdapter cVar = this.f8061k;
        if (cVar != null) {
            this.f8060j.clear();
            C1665b bVar = new C1665b(this, null);
            int itemCount = cVar.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                SectionEntity bVar2 = (SectionEntity) cVar.m8742h(i);
                if (bVar2 == null || !bVar2.mo8405a()) {
                    bVar.f8064b = i;
                } else {
                    if (i != 0) {
                        bVar.f8064b = i - 1;
                        this.f8060j.add(bVar);
                    }
                    bVar = new C1665b(this, null);
                    bVar.f8063a = i + 1;
                }
            }
            if (!this.f8060j.contains(bVar)) {
                this.f8060j.add(bVar);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0168n
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0149a0 a0Var) {
        C1665b bVar;
        Object[] objArr;
        if (!(recyclerView.getLayoutManager() instanceof GridLayoutManager) || !(recyclerView.getAdapter() instanceof BaseSectionQuickAdapter)) {
            super.getItemOffsets(rect, view, recyclerView, a0Var);
            return;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
        BaseSectionQuickAdapter cVar = (BaseSectionQuickAdapter) recyclerView.getAdapter();
        BaseSectionQuickAdapter cVar2 = this.f8061k;
        if (cVar2 != cVar) {
            if (cVar2 != null) {
                cVar2.unregisterAdapterDataObserver(this.f8062l);
            }
            this.f8061k = cVar;
            cVar.registerAdapterDataObserver(this.f8062l);
            m9027d();
        }
        int i = gridLayoutManager.f975b;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view) - (this.f8061k.m8739k() ? 1 : 0);
        SectionEntity bVar2 = (SectionEntity) cVar.m8742h(childAdapterPosition);
        boolean z = false;
        if (bVar2 == null || bVar2.mo8405a()) {
            rect.set(0, 0, 0, 0);
            return;
        }
        Iterator<C1665b> it = this.f8060j.iterator();
        while (true) {
            if (!it.hasNext()) {
                bVar = null;
                break;
            }
            bVar = it.next();
            if (childAdapterPosition < bVar.f8063a || childAdapterPosition > bVar.f8064b) {
                objArr = null;
                continue;
            } else {
                objArr = 1;
                continue;
            }
            if (objArr != null) {
                break;
            }
        }
        if (this.f8055e < 0 || this.f8056f < 0) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            recyclerView.getDisplay().getMetrics(displayMetrics);
            this.f8055e = (int) TypedValue.applyDimension(1, this.f8051a, displayMetrics);
            this.f8056f = (int) TypedValue.applyDimension(1, this.f8052b, displayMetrics);
            this.f8057g = (int) TypedValue.applyDimension(1, this.f8053c, displayMetrics);
            this.f8059i = (int) TypedValue.applyDimension(1, this.f8054d, displayMetrics);
            this.f8058h = (((i - 1) * this.f8055e) + (this.f8057g * 2)) / i;
        }
        rect.top = this.f8056f;
        rect.bottom = 0;
        int i2 = bVar.f8063a;
        int i3 = (childAdapterPosition + 1) - i2;
        int i4 = i3 % i;
        if (i4 == 1) {
            int i5 = this.f8057g;
            rect.left = i5;
            rect.right = this.f8058h - i5;
        } else if (i4 == 0) {
            int i6 = this.f8058h;
            int i7 = this.f8057g;
            rect.left = i6 - i7;
            rect.right = i7;
        } else {
            int i8 = this.f8055e;
            int i9 = this.f8058h;
            int i10 = i8 - (i9 - this.f8057g);
            rect.left = i10;
            rect.right = i9 - i10;
        }
        if (i3 - i <= 0) {
            rect.top = this.f8059i;
        }
        int i11 = (bVar.f8064b - i2) + 1;
        int i12 = i11 % i;
        if (i12 != 0) {
            i = i12;
        }
        if (i3 > i11 - i) {
            z = true;
        }
        if (z) {
            rect.bottom = this.f8059i;
        }
    }

    /* compiled from: GridSectionAverageGapItemDecoration.java */
    /* renamed from: tencent.dq.b$a */
    /* loaded from: classes.dex */
    public class C1664a extends RecyclerView.AbstractC0160i {
        public C1664a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0160i
        public void onChanged() {
            GridSectionAverageGapItemDecoration.this.m9027d();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0160i
        public void onItemRangeChanged(int i, int i2) {
            GridSectionAverageGapItemDecoration.this.m9027d();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0160i
        public void onItemRangeInserted(int i, int i2) {
            GridSectionAverageGapItemDecoration.this.m9027d();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0160i
        public void onItemRangeMoved(int i, int i2, int i3) {
            GridSectionAverageGapItemDecoration.this.m9027d();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0160i
        public void onItemRangeRemoved(int i, int i2) {
            GridSectionAverageGapItemDecoration.this.m9027d();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0160i
        public void onItemRangeChanged(int i, int i2, Object obj) {
            GridSectionAverageGapItemDecoration.this.m9027d();
        }
    }
}
