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
    private View f33138a;

    /* renamed from: b */
    private AbstractC6635a f33139b;

    /* renamed from: c */
    private int f33140c = Build.VERSION.SDK_INT;

    /* compiled from: ScrollableHelper.java */
    /* renamed from: com.niming.weipa.widget.scrollableLayout.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6635a {
        /* renamed from: a */
        View m6044a();
    }

    /* renamed from: a */
    public void m6046a(AbstractC6635a aVar) {
        this.f33139b = aVar;
    }

    /* renamed from: a */
    public void m6051a(View view) {
        this.f33138a = view;
    }

    /* renamed from: b */
    private View m6045b() {
        AbstractC6635a aVar = this.f33139b;
        if (aVar == null) {
            return this.f33138a;
        }
        return aVar.m6044a();
    }

    /* renamed from: a */
    public boolean m6053a() {
        View b = m6045b();
        if (b == null) {
            return false;
        }
        if (b instanceof AdapterView) {
            return m6049a((AdapterView) b);
        }
        if (b instanceof ScrollView) {
            return m6048a((ScrollView) b);
        }
        if (b instanceof RecyclerView) {
            return m6047a((RecyclerView) b);
        }
        if (b instanceof WebView) {
            return m6050a((WebView) b);
        }
        throw new IllegalStateException("scrollableView must be a instance of AdapterView|ScrollView|RecyclerView");
    }

    /* renamed from: a */
    private static boolean m6047a(RecyclerView recyclerView) {
        if (recyclerView != null) {
            RecyclerView.AbstractC0938f layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                int findFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
                View childAt = recyclerView.getChildAt(0);
                if (childAt == null) {
                    return true;
                }
                if (findFirstVisibleItemPosition == 0) {
                    if (childAt.getTop() >= ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m6049a(AdapterView adapterView) {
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
    private static boolean m6048a(ScrollView scrollView) {
        return scrollView != null && scrollView.getScrollY() <= 0;
    }

    /* renamed from: a */
    private static boolean m6050a(WebView webView) {
        return webView != null && webView.getScrollY() <= 0;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public void m6052a(int i, int i2, int i3) {
        View b = m6045b();
        if (b instanceof AbsListView) {
            AbsListView absListView = (AbsListView) b;
            if (this.f33140c >= 21) {
                absListView.fling(i);
            } else {
                absListView.smoothScrollBy(i2, i3);
            }
        } else if (b instanceof ScrollView) {
            ((ScrollView) b).fling(i);
        } else if (b instanceof RecyclerView) {
            ((RecyclerView) b).fling(0, i);
        } else if (b instanceof WebView) {
            ((WebView) b).flingScroll(0, i);
        }
    }
}
