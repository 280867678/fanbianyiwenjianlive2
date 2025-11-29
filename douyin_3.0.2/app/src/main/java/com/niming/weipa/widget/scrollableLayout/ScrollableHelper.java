package com.niming.weipa.widget.scrollableLayout;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.niming.weipa.widget.scrollableLayout.a */
/* loaded from: classes2.dex */
public class ScrollableHelper {

    /* renamed from: a */
    private View f29506a;

    /* renamed from: b */
    private AbstractC5569a f29507b;

    /* renamed from: c */
    private int f29508c = Build.VERSION.SDK_INT;

    /* compiled from: ScrollableHelper.java */
    /* renamed from: com.niming.weipa.widget.scrollableLayout.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5569a {
        /* renamed from: a */
        View m6119a();
    }

    /* renamed from: a */
    public void m6121a(AbstractC5569a aVar) {
        this.f29507b = aVar;
    }

    /* renamed from: a */
    public void m6126a(View view) {
        this.f29506a = view;
    }

    /* renamed from: b */
    private View m6120b() {
        AbstractC5569a aVar = this.f29507b;
        if (aVar == null) {
            return this.f29506a;
        }
        return aVar.m6119a();
    }

    /* renamed from: a */
    public boolean m6128a() {
        View b = m6120b();
        if (b == null) {
            return false;
        }
        if (b instanceof AdapterView) {
            return m6124a((AdapterView) b);
        }
        if (b instanceof ScrollView) {
            return m6123a((ScrollView) b);
        }
        if (b instanceof RecyclerView) {
            return m6122a((RecyclerView) b);
        }
        if (b instanceof WebView) {
            return m6125a((WebView) b);
        }
        throw new IllegalStateException("scrollableView must be a instance of AdapterView|ScrollView|RecyclerView");
    }

    /* renamed from: a */
    private static boolean m6122a(RecyclerView recyclerView) {
        if (recyclerView != null) {
            RecyclerView.AbstractC0811g layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                int t = ((LinearLayoutManager) layoutManager).m33039t();
                View childAt = recyclerView.getChildAt(0);
                if (childAt == null) {
                    return true;
                }
                if (t == 0) {
                    if (childAt.getTop() >= ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m6124a(AdapterView adapterView) {
        if (adapterView != null) {
            int firstVisiblePosition = adapterView.getFirstVisiblePosition();
            View childAt = adapterView.getChildAt(0);
            if (childAt == null) {
                return true;
            }
            if (firstVisiblePosition == 0 && childAt != null && childAt.getTop() == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m6123a(ScrollView scrollView) {
        return scrollView != null && scrollView.getScrollY() <= 0;
    }

    /* renamed from: a */
    private static boolean m6125a(WebView webView) {
        return webView != null && webView.getScrollY() <= 0;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public void m6127a(int i, int i2, int i3) {
        View b = m6120b();
        if (b instanceof AbsListView) {
            AbsListView absListView = (AbsListView) b;
            if (this.f29508c >= 21) {
                absListView.fling(i);
            } else {
                absListView.smoothScrollBy(i2, i3);
            }
        } else if (b instanceof ScrollView) {
            ((ScrollView) b).fling(i);
        } else if (b instanceof RecyclerView) {
            ((RecyclerView) b).m32937c(0, i);
        } else if (b instanceof WebView) {
            ((WebView) b).flingScroll(0, i);
        }
    }
}
