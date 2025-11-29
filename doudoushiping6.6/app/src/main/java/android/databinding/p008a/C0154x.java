package android.databinding.p008a;

import android.annotation.TargetApi;
import android.databinding.AbstractC0170d;
import android.databinding.AbstractC0173g;
import android.databinding.AbstractC0174h;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.widget.SearchView;

@AbstractC0174h(m72308a = {@AbstractC0173g(m72311a = SearchView.class, m72310b = "android:onQueryTextFocusChange", m72309c = "setOnQueryTextFocusChangeListener"), @AbstractC0173g(m72311a = SearchView.class, m72310b = "android:onSearchClick", m72309c = "setOnSearchClickListener"), @AbstractC0173g(m72311a = SearchView.class, m72310b = "android:onClose", m72309c = "setOnCloseListener")})
@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.x */
/* loaded from: classes3.dex */
public class C0154x {

    @TargetApi(11)
    /* renamed from: android.databinding.a.x$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0157a {
        /* renamed from: a */
        boolean m72324a(String str);
    }

    @TargetApi(11)
    /* renamed from: android.databinding.a.x$b */
    /* loaded from: classes3.dex */
    public interface AbstractC0158b {
        /* renamed from: a */
        boolean m72323a(String str);
    }

    @TargetApi(11)
    /* renamed from: android.databinding.a.x$c */
    /* loaded from: classes3.dex */
    public interface AbstractC0159c {
        /* renamed from: a */
        boolean m72322a(int i);
    }

    @TargetApi(11)
    /* renamed from: android.databinding.a.x$d */
    /* loaded from: classes3.dex */
    public interface AbstractC0160d {
        /* renamed from: a */
        boolean m72321a(int i);
    }

    @AbstractC0170d(m72314a = {"android:onQueryTextSubmit", "android:onQueryTextChange"}, m72313b = false)
    /* renamed from: a */
    public static void m72326a(SearchView searchView, final AbstractC0158b bVar, final AbstractC0157a aVar) {
        if (Build.VERSION.SDK_INT < 11) {
            return;
        }
        if (bVar == null && aVar == null) {
            searchView.setOnQueryTextListener(null);
        } else {
            searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: android.databinding.a.x.1
                @Override // android.widget.SearchView.OnQueryTextListener
                public boolean onQueryTextSubmit(String str) {
                    AbstractC0158b bVar2 = AbstractC0158b.this;
                    if (bVar2 != null) {
                        return bVar2.m72323a(str);
                    }
                    return false;
                }

                @Override // android.widget.SearchView.OnQueryTextListener
                public boolean onQueryTextChange(String str) {
                    AbstractC0157a aVar2 = aVar;
                    if (aVar2 != null) {
                        return aVar2.m72324a(str);
                    }
                    return false;
                }
            });
        }
    }

    @AbstractC0170d(m72314a = {"android:onSuggestionSelect", "android:onSuggestionClick"}, m72313b = false)
    /* renamed from: a */
    public static void m72325a(SearchView searchView, final AbstractC0160d dVar, final AbstractC0159c cVar) {
        if (Build.VERSION.SDK_INT < 11) {
            return;
        }
        if (dVar == null && cVar == null) {
            searchView.setOnSuggestionListener(null);
        } else {
            searchView.setOnSuggestionListener(new SearchView.OnSuggestionListener() { // from class: android.databinding.a.x.2
                @Override // android.widget.SearchView.OnSuggestionListener
                public boolean onSuggestionSelect(int i) {
                    AbstractC0160d dVar2 = AbstractC0160d.this;
                    if (dVar2 != null) {
                        return dVar2.m72321a(i);
                    }
                    return false;
                }

                @Override // android.widget.SearchView.OnSuggestionListener
                public boolean onSuggestionClick(int i) {
                    AbstractC0159c cVar2 = cVar;
                    if (cVar2 != null) {
                        return cVar2.m72322a(i);
                    }
                    return false;
                }
            });
        }
    }
}
