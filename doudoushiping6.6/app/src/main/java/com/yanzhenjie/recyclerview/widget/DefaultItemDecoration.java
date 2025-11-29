package com.yanzhenjie.recyclerview.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0237k;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.StaggeredGridLayoutManager;
import android.view.View;

/* loaded from: classes5.dex */
public class DefaultItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    static final /* synthetic */ boolean f54995a = !DefaultItemDecoration.class.desiredAssertionStatus();

    /* renamed from: b */
    private final int f54996b;

    /* renamed from: c */
    private final int f54997c;

    /* renamed from: d */
    private final C17305b f54998d;

    public DefaultItemDecoration(@AbstractC0237k int i) {
        this(i, 4, 4);
    }

    public DefaultItemDecoration(@AbstractC0237k int i, int i2, int i3) {
        this.f54996b = Math.round(i2 / 2.0f);
        this.f54997c = Math.round(i3 / 2.0f);
        this.f54998d = new C17304a(i, this.f54996b, this.f54997c);
    }

    @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@AbstractC0208af Rect rect, @AbstractC0208af View view, @AbstractC0208af RecyclerView recyclerView, @AbstractC0208af RecyclerView.State state) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            int a = m18864a(layoutManager);
            int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
            int b = m18860b(layoutManager);
            int itemCount = layoutManager.getItemCount();
            if (a == 1) {
                m18861b(rect, childLayoutPosition, b, itemCount);
            } else {
                m18865a(rect, childLayoutPosition, b, itemCount);
            }
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            int i = this.f54996b;
            int i2 = this.f54997c;
            rect.set(i, i2, i, i2);
        }
    }

    /* renamed from: a */
    private void m18865a(Rect rect, int i, int i2, int i3) {
        boolean a = m18867a(0, i, i2, i3);
        boolean b = m18863b(0, i, i2, i3);
        boolean c = m18859c(0, i, i2, i3);
        boolean d = m18858d(0, i, i2, i3);
        if (i2 == 1) {
            if (c && d) {
                rect.set(0, 0, 0, 0);
            } else if (c) {
                rect.set(0, 0, this.f54996b, 0);
            } else if (d) {
                rect.set(this.f54996b, 0, 0, 0);
            } else {
                int i4 = this.f54996b;
                rect.set(i4, 0, i4, 0);
            }
        } else if (c && a) {
            rect.set(0, 0, this.f54996b, this.f54997c);
        } else if (c && b) {
            rect.set(0, this.f54997c, this.f54996b, 0);
        } else if (d && a) {
            rect.set(this.f54996b, 0, 0, this.f54997c);
        } else if (d && b) {
            rect.set(this.f54996b, this.f54997c, 0, 0);
        } else if (c) {
            int i5 = this.f54997c;
            rect.set(0, i5, this.f54996b, i5);
        } else if (d) {
            int i6 = this.f54996b;
            int i7 = this.f54997c;
            rect.set(i6, i7, 0, i7);
        } else if (a) {
            int i8 = this.f54996b;
            rect.set(i8, 0, i8, this.f54997c);
        } else if (b) {
            int i9 = this.f54996b;
            rect.set(i9, this.f54997c, i9, 0);
        } else {
            int i10 = this.f54996b;
            int i11 = this.f54997c;
            rect.set(i10, i11, i10, i11);
        }
    }

    /* renamed from: b */
    private void m18861b(Rect rect, int i, int i2, int i3) {
        boolean a = m18867a(1, i, i2, i3);
        boolean b = m18863b(1, i, i2, i3);
        boolean c = m18859c(1, i, i2, i3);
        boolean d = m18858d(1, i, i2, i3);
        if (i2 == 1) {
            if (a && b) {
                rect.set(0, 0, 0, 0);
            } else if (a) {
                rect.set(0, 0, 0, this.f54997c);
            } else if (b) {
                rect.set(0, this.f54997c, 0, 0);
            } else {
                int i4 = this.f54997c;
                rect.set(0, i4, 0, i4);
            }
        } else if (a && c) {
            rect.set(0, 0, this.f54996b, this.f54997c);
        } else if (a && d) {
            rect.set(this.f54996b, 0, 0, this.f54997c);
        } else if (b && c) {
            rect.set(0, this.f54997c, this.f54996b, 0);
        } else if (b && d) {
            rect.set(this.f54996b, this.f54997c, 0, 0);
        } else if (a) {
            int i5 = this.f54996b;
            rect.set(i5, 0, i5, this.f54997c);
        } else if (b) {
            int i6 = this.f54996b;
            rect.set(i6, this.f54997c, i6, 0);
        } else if (c) {
            int i7 = this.f54997c;
            rect.set(0, i7, this.f54996b, i7);
        } else if (d) {
            int i8 = this.f54996b;
            int i9 = this.f54997c;
            rect.set(i8, i9, 0, i9);
        } else {
            int i10 = this.f54996b;
            int i11 = this.f54997c;
            rect.set(i10, i11, i10, i11);
        }
    }

    /* renamed from: a */
    private int m18864a(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).getOrientation();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            return ((StaggeredGridLayoutManager) layoutManager).getOrientation();
        }
        return 1;
    }

    /* renamed from: b */
    private int m18860b(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).getSpanCount();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            return ((StaggeredGridLayoutManager) layoutManager).getSpanCount();
        }
        return 1;
    }

    /* renamed from: a */
    private boolean m18867a(int i, int i2, int i3, int i4) {
        return i == 1 ? i2 < i3 : i3 == 1 || i2 % i3 == 0;
    }

    /* renamed from: b */
    private boolean m18863b(int i, int i2, int i3, int i4) {
        if (i != 1) {
            return i3 == 1 || (i2 + 1) % i3 == 0;
        }
        if (i3 == 1) {
            return i2 + 1 == i4;
        }
        int i5 = i4 % i3;
        int i6 = ((i4 - i5) / i3) + (i5 > 0 ? 1 : 0);
        int i7 = i2 + 1;
        int i8 = i7 % i3;
        return i8 == 0 ? i6 == i7 / i3 : i6 == ((i7 - i8) / i3) + 1;
    }

    /* renamed from: c */
    private boolean m18859c(int i, int i2, int i3, int i4) {
        return i == 1 ? i3 == 1 || i2 % i3 == 0 : i2 < i3;
    }

    /* renamed from: d */
    private boolean m18858d(int i, int i2, int i3, int i4) {
        if (i == 1) {
            return i3 == 1 || (i2 + 1) % i3 == 0;
        }
        if (i3 == 1) {
            return i2 + 1 == i4;
        }
        int i5 = i4 % i3;
        int i6 = ((i4 - i5) / i3) + (i5 > 0 ? 1 : 0);
        int i7 = i2 + 1;
        int i8 = i7 % i3;
        return i8 == 0 ? i6 == i7 / i3 : i6 == ((i7 - i8) / i3) + 1;
    }

    @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
    public void onDraw(@AbstractC0208af Canvas canvas, @AbstractC0208af RecyclerView recyclerView, @AbstractC0208af RecyclerView.State state) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (f54995a || layoutManager != null) {
            int a = m18864a(layoutManager);
            int b = m18860b(layoutManager);
            int childCount = layoutManager.getChildCount();
            if (layoutManager instanceof LinearLayoutManager) {
                canvas.save();
                for (int i = 0; i < childCount; i++) {
                    View childAt = layoutManager.getChildAt(i);
                    if (f54995a || childAt != null) {
                        int childLayoutPosition = recyclerView.getChildLayoutPosition(childAt);
                        if (a == 1) {
                            m18862b(canvas, childAt, childLayoutPosition, b, childCount);
                        } else {
                            m18866a(canvas, childAt, childLayoutPosition, b, childCount);
                        }
                    } else {
                        throw new AssertionError();
                    }
                }
                canvas.restore();
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                canvas.save();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt2 = layoutManager.getChildAt(i2);
                    this.f54998d.m18830a(childAt2, canvas);
                    this.f54998d.m18829b(childAt2, canvas);
                    this.f54998d.m18828c(childAt2, canvas);
                    this.f54998d.m18827d(childAt2, canvas);
                }
                canvas.restore();
            }
        } else {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    private void m18866a(Canvas canvas, View view, int i, int i2, int i3) {
        boolean a = m18867a(0, i, i2, i3);
        boolean b = m18863b(0, i, i2, i3);
        boolean c = m18859c(0, i, i2, i3);
        boolean d = m18858d(0, i, i2, i3);
        if (i2 == 1) {
            if (a && d) {
                return;
            }
            if (c) {
                this.f54998d.m18828c(view, canvas);
            } else if (d) {
                this.f54998d.m18830a(view, canvas);
            } else {
                this.f54998d.m18830a(view, canvas);
                this.f54998d.m18828c(view, canvas);
            }
        } else if (c && a) {
            this.f54998d.m18828c(view, canvas);
            this.f54998d.m18827d(view, canvas);
        } else if (c && b) {
            this.f54998d.m18829b(view, canvas);
            this.f54998d.m18828c(view, canvas);
        } else if (d && a) {
            this.f54998d.m18830a(view, canvas);
            this.f54998d.m18827d(view, canvas);
        } else if (d && b) {
            this.f54998d.m18830a(view, canvas);
            this.f54998d.m18829b(view, canvas);
        } else if (c) {
            this.f54998d.m18829b(view, canvas);
            this.f54998d.m18828c(view, canvas);
            this.f54998d.m18827d(view, canvas);
        } else if (d) {
            this.f54998d.m18830a(view, canvas);
            this.f54998d.m18829b(view, canvas);
            this.f54998d.m18827d(view, canvas);
        } else if (a) {
            this.f54998d.m18830a(view, canvas);
            this.f54998d.m18828c(view, canvas);
            this.f54998d.m18827d(view, canvas);
        } else if (b) {
            this.f54998d.m18830a(view, canvas);
            this.f54998d.m18829b(view, canvas);
            this.f54998d.m18828c(view, canvas);
        } else {
            this.f54998d.m18830a(view, canvas);
            this.f54998d.m18829b(view, canvas);
            this.f54998d.m18828c(view, canvas);
            this.f54998d.m18827d(view, canvas);
        }
    }

    /* renamed from: b */
    private void m18862b(Canvas canvas, View view, int i, int i2, int i3) {
        boolean a = m18867a(1, i, i2, i3);
        boolean b = m18863b(1, i, i2, i3);
        boolean c = m18859c(1, i, i2, i3);
        boolean d = m18858d(1, i, i2, i3);
        if (i2 == 1) {
            if (a && b) {
                return;
            }
            if (a) {
                this.f54998d.m18827d(view, canvas);
            } else if (b) {
                this.f54998d.m18829b(view, canvas);
            } else {
                this.f54998d.m18829b(view, canvas);
                this.f54998d.m18827d(view, canvas);
            }
        } else if (a && c) {
            this.f54998d.m18828c(view, canvas);
            this.f54998d.m18827d(view, canvas);
        } else if (a && d) {
            this.f54998d.m18830a(view, canvas);
            this.f54998d.m18827d(view, canvas);
        } else if (b && c) {
            this.f54998d.m18829b(view, canvas);
            this.f54998d.m18828c(view, canvas);
        } else if (b && d) {
            this.f54998d.m18830a(view, canvas);
            this.f54998d.m18829b(view, canvas);
        } else if (a) {
            this.f54998d.m18830a(view, canvas);
            this.f54998d.m18828c(view, canvas);
            this.f54998d.m18827d(view, canvas);
        } else if (b) {
            this.f54998d.m18830a(view, canvas);
            this.f54998d.m18829b(view, canvas);
            this.f54998d.m18828c(view, canvas);
        } else if (c) {
            this.f54998d.m18829b(view, canvas);
            this.f54998d.m18828c(view, canvas);
            this.f54998d.m18827d(view, canvas);
        } else if (d) {
            this.f54998d.m18830a(view, canvas);
            this.f54998d.m18829b(view, canvas);
            this.f54998d.m18827d(view, canvas);
        } else {
            this.f54998d.m18830a(view, canvas);
            this.f54998d.m18829b(view, canvas);
            this.f54998d.m18828c(view, canvas);
            this.f54998d.m18827d(view, canvas);
        }
    }
}
