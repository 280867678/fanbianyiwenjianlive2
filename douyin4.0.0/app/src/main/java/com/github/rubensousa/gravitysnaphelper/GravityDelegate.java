package com.github.rubensousa.gravitysnaphelper;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.text.TextUtilsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.github.rubensousa.gravitysnaphelper.GravitySnapHelper;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.github.rubensousa.gravitysnaphelper.b */
/* loaded from: classes.dex */
public class GravityDelegate {

    /* renamed from: a */
    private OrientationHelper f15045a;

    /* renamed from: b */
    private OrientationHelper f15046b;

    /* renamed from: c */
    private int f15047c;

    /* renamed from: d */
    private boolean f15048d;

    /* renamed from: e */
    private boolean f15049e;

    /* renamed from: f */
    private GravitySnapHelper.AbstractC2422a f15050f;

    /* renamed from: g */
    private boolean f15051g;

    /* renamed from: h */
    private int f15052h;

    /* renamed from: i */
    private RecyclerView f15053i;

    /* renamed from: j */
    private RecyclerView.AbstractC0946j f15054j = new RecyclerView.AbstractC0946j() { // from class: com.github.rubensousa.gravitysnaphelper.b.1
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0946j
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0 && GravityDelegate.this.f15051g && GravityDelegate.this.f15050f != null) {
                if (GravityDelegate.this.f15052h != -1) {
                    GravityDelegate.this.f15050f.mo8910a(GravityDelegate.this.f15052h);
                }
                GravityDelegate.this.f15051g = false;
            }
        }
    };

    public GravityDelegate(int i, boolean z, @Nullable GravitySnapHelper.AbstractC2422a aVar) {
        if (i == 8388611 || i == 8388613 || i == 80 || i == 48) {
            this.f15049e = z;
            this.f15047c = i;
            this.f15050f = aVar;
            return;
        }
        throw new IllegalArgumentException("Invalid gravity value. Use START | END | BOTTOM | TOP constants");
    }

    /* renamed from: a */
    public void m26408a(@Nullable RecyclerView recyclerView) {
        if (recyclerView != null) {
            recyclerView.setOnFlingListener(null);
            int i = this.f15047c;
            if (i == 8388611 || i == 8388613) {
                boolean z = true;
                if (TextUtilsCompat.m39146a(Locale.getDefault()) != 1) {
                    z = false;
                }
                this.f15048d = z;
            }
            if (this.f15050f != null) {
                recyclerView.addOnScrollListener(this.f15054j);
            }
            this.f15053i = recyclerView;
        }
    }

    /* renamed from: a */
    public void m26415a(int i) {
        m26414a(i, true);
    }

    /* renamed from: b */
    public void m26404b(int i) {
        m26414a(i, false);
    }

    /* renamed from: a */
    private void m26414a(int i, boolean z) {
        if (this.f15053i.getLayoutManager() != null) {
            RecyclerView.AbstractC0959t findViewHolderForAdapterPosition = this.f15053i.findViewHolderForAdapterPosition(i);
            if (findViewHolderForAdapterPosition != null) {
                int[] a = m26409a(this.f15053i.getLayoutManager(), findViewHolderForAdapterPosition.itemView);
                if (z) {
                    this.f15053i.smoothScrollBy(a[0], a[1]);
                } else {
                    this.f15053i.scrollBy(a[0], a[1]);
                }
            } else if (z) {
                this.f15053i.smoothScrollToPosition(i);
            } else {
                this.f15053i.scrollToPosition(i);
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public int[] m26409a(@NonNull RecyclerView.AbstractC0938f fVar, @NonNull View view) {
        int[] iArr = new int[2];
        if (!(fVar instanceof LinearLayoutManager)) {
            return iArr;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) fVar;
        if (!linearLayoutManager.canScrollHorizontally()) {
            iArr[0] = 0;
        } else if ((!this.f15048d || this.f15047c != 8388613) && (this.f15048d || this.f15047c != 8388611)) {
            iArr[0] = m26403b(view, linearLayoutManager, m26400c(linearLayoutManager));
        } else {
            iArr[0] = m26413a(view, linearLayoutManager, m26400c(linearLayoutManager));
        }
        if (!linearLayoutManager.canScrollVertically()) {
            iArr[1] = 0;
        } else if (this.f15047c == 48) {
            iArr[1] = m26413a(view, linearLayoutManager, m26402b(linearLayoutManager));
        } else {
            iArr[1] = m26403b(view, linearLayoutManager, m26402b(linearLayoutManager));
        }
        return iArr;
    }

    @Nullable
    /* renamed from: a */
    public View m26410a(RecyclerView.AbstractC0938f fVar) {
        View view = null;
        if (!(fVar instanceof LinearLayoutManager)) {
            return null;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) fVar;
        int i = this.f15047c;
        boolean z = false;
        if (i == 48) {
            view = m26411a(linearLayoutManager, m26402b(linearLayoutManager), true);
        } else if (i == 80) {
            view = m26411a(linearLayoutManager, m26402b(linearLayoutManager), false);
        } else if (i == 8388611) {
            view = m26411a(linearLayoutManager, m26400c(linearLayoutManager), true);
        } else if (i == 8388613) {
            view = m26411a(linearLayoutManager, m26400c(linearLayoutManager), false);
        }
        if (view != null) {
            z = true;
        }
        this.f15051g = z;
        if (view != null) {
            this.f15052h = this.f15053i.getChildAdapterPosition(view);
        }
        return view;
    }

    /* renamed from: a */
    public void m26405a(boolean z) {
        this.f15049e = z;
    }

    /* renamed from: a */
    private int m26413a(View view, LinearLayoutManager linearLayoutManager, @NonNull OrientationHelper yVar) {
        int childLayoutPosition = this.f15053i.getChildLayoutPosition(view);
        if (((childLayoutPosition != 0 || (this.f15048d && !linearLayoutManager.getReverseLayout())) && (childLayoutPosition != linearLayoutManager.getItemCount() - 1 || (!this.f15048d && !linearLayoutManager.getReverseLayout()))) || this.f15053i.getClipToPadding()) {
            return yVar.mo36013a(view);
        }
        int a = yVar.mo36013a(view);
        return a >= yVar.mo36009d() / 2 ? a - yVar.mo36009d() : a;
    }

    /* renamed from: b */
    private int m26403b(View view, LinearLayoutManager linearLayoutManager, @NonNull OrientationHelper yVar) {
        int childLayoutPosition = this.f15053i.getChildLayoutPosition(view);
        if (((childLayoutPosition != 0 || (!this.f15048d && !linearLayoutManager.getReverseLayout())) && (childLayoutPosition != linearLayoutManager.getItemCount() - 1 || (this.f15048d && !linearLayoutManager.getReverseLayout()))) || this.f15053i.getClipToPadding()) {
            return yVar.mo36011b(view) - yVar.mo36005f();
        }
        int b = yVar.mo36011b(view);
        if (b >= yVar.mo36005f() - ((yVar.mo36005f() - yVar.mo36007e()) / 2)) {
            return yVar.mo36011b(view) - yVar.mo36005f();
        }
        return b - yVar.mo36007e();
    }

    @Nullable
    /* renamed from: a */
    private View m26411a(LinearLayoutManager linearLayoutManager, OrientationHelper yVar, boolean z) {
        int i;
        View view = null;
        if (linearLayoutManager.getChildCount() == 0) {
            return null;
        }
        if (m26412a(linearLayoutManager) && !this.f15049e) {
            return null;
        }
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < linearLayoutManager.getChildCount(); i3++) {
            View childAt = linearLayoutManager.getChildAt(i3);
            if ((!z || this.f15048d) && (z || !this.f15048d)) {
                i = Math.abs(yVar.mo36011b(childAt) - yVar.mo36005f());
            } else {
                i = Math.abs(yVar.mo36013a(childAt));
            }
            if (i < i2) {
                view = childAt;
                i2 = i;
            }
        }
        return view;
    }

    /* renamed from: a */
    private boolean m26412a(LinearLayoutManager linearLayoutManager) {
        return ((linearLayoutManager.getReverseLayout() || this.f15047c != 8388611) && (!linearLayoutManager.getReverseLayout() || this.f15047c != 8388613)) ? linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0 : linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1;
    }

    /* renamed from: b */
    private OrientationHelper m26402b(RecyclerView.AbstractC0938f fVar) {
        if (this.f15045a == null) {
            this.f15045a = OrientationHelper.m36016b(fVar);
        }
        return this.f15045a;
    }

    /* renamed from: c */
    private OrientationHelper m26400c(RecyclerView.AbstractC0938f fVar) {
        if (this.f15046b == null) {
            this.f15046b = OrientationHelper.m36019a(fVar);
        }
        return this.f15046b;
    }
}
