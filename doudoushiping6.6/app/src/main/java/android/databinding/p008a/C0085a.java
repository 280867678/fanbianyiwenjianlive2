package android.databinding.p008a;

import android.databinding.AbstractC0170d;
import android.databinding.AbstractC0173g;
import android.databinding.AbstractC0174h;
import android.support.annotation.RestrictTo;
import android.widget.AbsListView;

@AbstractC0174h(m72308a = {@AbstractC0173g(m72311a = AbsListView.class, m72310b = "android:listSelector", m72309c = "setSelector"), @AbstractC0173g(m72311a = AbsListView.class, m72310b = "android:scrollingCache", m72309c = "setScrollingCacheEnabled"), @AbstractC0173g(m72311a = AbsListView.class, m72310b = "android:smoothScrollbar", m72309c = "setSmoothScrollbarEnabled"), @AbstractC0173g(m72311a = AbsListView.class, m72310b = "android:onMovedToScrapHeap", m72309c = "setRecyclerListener")})
@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.a */
/* loaded from: classes3.dex */
public class C0085a {

    /* renamed from: android.databinding.a.a$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0087a {
        /* renamed from: a */
        void m72442a(AbsListView absListView, int i, int i2, int i3);
    }

    /* renamed from: android.databinding.a.a$b */
    /* loaded from: classes3.dex */
    public interface AbstractC0088b {
        /* renamed from: a */
        void m72441a(AbsListView absListView, int i);
    }

    @AbstractC0170d(m72314a = {"android:onScroll", "android:onScrollStateChanged"}, m72313b = false)
    /* renamed from: a */
    public static void m72443a(AbsListView absListView, final AbstractC0087a aVar, final AbstractC0088b bVar) {
        absListView.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: android.databinding.a.a.1
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView2, int i) {
                AbstractC0088b bVar2 = AbstractC0088b.this;
                if (bVar2 != null) {
                    bVar2.m72441a(absListView2, i);
                }
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView2, int i, int i2, int i3) {
                AbstractC0087a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.m72442a(absListView2, i, i2, i3);
                }
            }
        });
    }
}
