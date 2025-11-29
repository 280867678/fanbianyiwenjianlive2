package com.github.rubensousa.gravitysnaphelper;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.h.g;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y;
import com.github.rubensousa.gravitysnaphelper.d;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GravityDelegate.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private y f4427a;

    /* renamed from: b  reason: collision with root package name */
    private y f4428b;

    /* renamed from: c  reason: collision with root package name */
    private int f4429c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f4430d;
    private boolean e;
    private d.a f;
    private boolean g;
    private int h;
    private RecyclerView i;
    private RecyclerView.q j = new a();

    /* compiled from: GravityDelegate.java */
    /* loaded from: classes.dex */
    class a extends RecyclerView.q {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0 && b.this.g && b.this.f != null) {
                if (b.this.h != -1) {
                    b.this.f.a(b.this.h);
                }
                b.this.g = false;
            }
        }
    }

    public b(int i, boolean z, @Nullable d.a aVar) {
        if (i == 8388611 || i == 8388613 || i == 80 || i == 48) {
            this.e = z;
            this.f4429c = i;
            this.f = aVar;
            return;
        }
        throw new IllegalArgumentException("Invalid gravity value. Use START | END | BOTTOM | TOP constants");
    }

    private y c(RecyclerView.m mVar) {
        if (this.f4427a == null) {
            this.f4427a = y.b(mVar);
        }
        return this.f4427a;
    }

    public void b(int i) {
        a(i, true);
    }

    private int b(View view, LinearLayoutManager linearLayoutManager, @NonNull y yVar) {
        int childLayoutPosition = this.i.getChildLayoutPosition(view);
        if (((childLayoutPosition != 0 || (this.f4430d && !linearLayoutManager.getReverseLayout())) && (childLayoutPosition != linearLayoutManager.getItemCount() - 1 || (!this.f4430d && !linearLayoutManager.getReverseLayout()))) || this.i.getClipToPadding()) {
            return yVar.d(view);
        }
        int d2 = yVar.d(view);
        return d2 >= yVar.g() / 2 ? d2 - yVar.g() : d2;
    }

    public void a(@Nullable RecyclerView recyclerView) {
        if (recyclerView != null) {
            recyclerView.setOnFlingListener(null);
            int i = this.f4429c;
            if (i == 8388611 || i == 8388613) {
                boolean z = true;
                if (g.b(Locale.getDefault()) != 1) {
                    z = false;
                }
                this.f4430d = z;
            }
            if (this.f != null) {
                recyclerView.addOnScrollListener(this.j);
            }
            this.i = recyclerView;
        }
    }

    public void a(int i) {
        a(i, false);
    }

    private void a(int i, boolean z) {
        if (this.i.getLayoutManager() != null) {
            RecyclerView.a0 findViewHolderForAdapterPosition = this.i.findViewHolderForAdapterPosition(i);
            if (findViewHolderForAdapterPosition != null) {
                int[] a2 = a(this.i.getLayoutManager(), findViewHolderForAdapterPosition.itemView);
                if (z) {
                    this.i.smoothScrollBy(a2[0], a2[1]);
                } else {
                    this.i.scrollBy(a2[0], a2[1]);
                }
            } else if (z) {
                this.i.smoothScrollToPosition(i);
            } else {
                this.i.scrollToPosition(i);
            }
        }
    }

    private y b(RecyclerView.m mVar) {
        if (this.f4428b == null) {
            this.f4428b = y.a(mVar);
        }
        return this.f4428b;
    }

    @NonNull
    public int[] a(@NonNull RecyclerView.m mVar, @NonNull View view) {
        int[] iArr = new int[2];
        if (!(mVar instanceof LinearLayoutManager)) {
            return iArr;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) mVar;
        if (!linearLayoutManager.canScrollHorizontally()) {
            iArr[0] = 0;
        } else if ((!this.f4430d || this.f4429c != 8388613) && (this.f4430d || this.f4429c != 8388611)) {
            iArr[0] = a(view, linearLayoutManager, b(linearLayoutManager));
        } else {
            iArr[0] = b(view, linearLayoutManager, b(linearLayoutManager));
        }
        if (!linearLayoutManager.canScrollVertically()) {
            iArr[1] = 0;
        } else if (this.f4429c == 48) {
            iArr[1] = b(view, linearLayoutManager, c(linearLayoutManager));
        } else {
            iArr[1] = a(view, linearLayoutManager, c(linearLayoutManager));
        }
        return iArr;
    }

    @Nullable
    public View a(RecyclerView.m mVar) {
        View view = null;
        if (!(mVar instanceof LinearLayoutManager)) {
            return null;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) mVar;
        int i = this.f4429c;
        boolean z = false;
        if (i == 48) {
            view = a(linearLayoutManager, c(linearLayoutManager), true);
        } else if (i == 80) {
            view = a(linearLayoutManager, c(linearLayoutManager), false);
        } else if (i == 8388611) {
            view = a(linearLayoutManager, b(linearLayoutManager), true);
        } else if (i == 8388613) {
            view = a(linearLayoutManager, b(linearLayoutManager), false);
        }
        if (view != null) {
            z = true;
        }
        this.g = z;
        if (view != null) {
            this.h = this.i.getChildAdapterPosition(view);
        }
        return view;
    }

    public void a(boolean z) {
        this.e = z;
    }

    private int a(View view, LinearLayoutManager linearLayoutManager, @NonNull y yVar) {
        int i;
        int i2;
        int childLayoutPosition = this.i.getChildLayoutPosition(view);
        if (((childLayoutPosition != 0 || (!this.f4430d && !linearLayoutManager.getReverseLayout())) && (childLayoutPosition != linearLayoutManager.getItemCount() - 1 || (this.f4430d && !linearLayoutManager.getReverseLayout()))) || this.i.getClipToPadding()) {
            i2 = yVar.a(view);
            i = yVar.a();
        } else {
            int a2 = yVar.a(view);
            if (a2 < yVar.a() - ((yVar.a() - yVar.b()) / 2)) {
                return a2 - yVar.b();
            }
            i2 = yVar.a(view);
            i = yVar.a();
        }
        return i2 - i;
    }

    @Nullable
    private View a(LinearLayoutManager linearLayoutManager, y yVar, boolean z) {
        int i;
        View view = null;
        if (linearLayoutManager.getChildCount() == 0) {
            return null;
        }
        if (a(linearLayoutManager) && !this.e) {
            return null;
        }
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < linearLayoutManager.getChildCount(); i3++) {
            View childAt = linearLayoutManager.getChildAt(i3);
            if ((!z || this.f4430d) && (z || !this.f4430d)) {
                i = Math.abs(yVar.a(childAt) - yVar.a());
            } else {
                i = Math.abs(yVar.d(childAt));
            }
            if (i < i2) {
                view = childAt;
                i2 = i;
            }
        }
        return view;
    }

    private boolean a(LinearLayoutManager linearLayoutManager) {
        return ((linearLayoutManager.getReverseLayout() || this.f4429c != 8388611) && (!linearLayoutManager.getReverseLayout() || this.f4429c != 8388613)) ? linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0 : linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1;
    }
}
