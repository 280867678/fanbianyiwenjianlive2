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
    private OrientationHelper f13019a;

    /* renamed from: b */
    private OrientationHelper f13020b;

    /* renamed from: c */
    private int f13021c;

    /* renamed from: d */
    private boolean f13022d;

    /* renamed from: e */
    private boolean f13023e;

    /* renamed from: f */
    private GravitySnapHelper.AbstractC2060a f13024f;

    /* renamed from: g */
    private boolean f13025g;

    /* renamed from: h */
    private int f13026h;

    /* renamed from: i */
    private RecyclerView f13027i;

    /* renamed from: j */
    private RecyclerView.AbstractC0819k f13028j = new RecyclerView.AbstractC0819k() { // from class: com.github.rubensousa.gravitysnaphelper.b.1
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0819k
        /* renamed from: a */
        public void mo9905a(RecyclerView recyclerView, int i) {
            super.mo9905a(recyclerView, i);
            if (i == 0 && GravityDelegate.this.f13025g && GravityDelegate.this.f13024f != null) {
                if (GravityDelegate.this.f13026h != -1) {
                    GravityDelegate.this.f13024f.mo7965a(GravityDelegate.this.f13026h);
                }
                GravityDelegate.this.f13025g = false;
            }
        }
    };

    public GravityDelegate(int i, boolean z, @Nullable GravitySnapHelper.AbstractC2060a aVar) {
        if (i == 8388611 || i == 8388613 || i == 80 || i == 48) {
            this.f13023e = z;
            this.f13021c = i;
            this.f13024f = aVar;
            return;
        }
        throw new IllegalArgumentException("Invalid gravity value. Use START | END | BOTTOM | TOP constants");
    }

    /* renamed from: a */
    public void m23825a(@Nullable RecyclerView recyclerView) {
        if (recyclerView != null) {
            recyclerView.setOnFlingListener(null);
            int i = this.f13021c;
            if (i == 8388611 || i == 8388613) {
                boolean z = true;
                if (TextUtilsCompat.m35378a(Locale.getDefault()) != 1) {
                    z = false;
                }
                this.f13022d = z;
            }
            if (this.f13024f != null) {
                recyclerView.mo9914a(this.f13028j);
            }
            this.f13027i = recyclerView;
        }
    }

    /* renamed from: a */
    public void m23832a(int i) {
        m23831a(i, true);
    }

    /* renamed from: b */
    public void m23821b(int i) {
        m23831a(i, false);
    }

    /* renamed from: a */
    private void m23831a(int i, boolean z) {
        if (this.f13027i.getLayoutManager() != null) {
            RecyclerView.AbstractC0832u j = this.f13027i.m32906j(i);
            if (j != null) {
                int[] a = m23826a(this.f13027i.getLayoutManager(), j.f6243a);
                if (z) {
                    this.f13027i.m32951b(a[0], a[1]);
                } else {
                    this.f13027i.scrollBy(a[0], a[1]);
                }
            } else if (z) {
                this.f13027i.m32917g(i);
            } else {
                this.f13027i.m32926e(i);
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public int[] m23826a(@NonNull RecyclerView.AbstractC0811g gVar, @NonNull View view) {
        int[] iArr = new int[2];
        if (!(gVar instanceof LinearLayoutManager)) {
            return iArr;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) gVar;
        if (!linearLayoutManager.mo11857h()) {
            iArr[0] = 0;
        } else if ((!this.f13022d || this.f13021c != 8388613) && (this.f13022d || this.f13021c != 8388611)) {
            iArr[0] = m23820b(view, linearLayoutManager, m23817c(linearLayoutManager));
        } else {
            iArr[0] = m23830a(view, linearLayoutManager, m23817c(linearLayoutManager));
        }
        if (!linearLayoutManager.mo7841i()) {
            iArr[1] = 0;
        } else if (this.f13021c == 48) {
            iArr[1] = m23830a(view, linearLayoutManager, m23819b(linearLayoutManager));
        } else {
            iArr[1] = m23820b(view, linearLayoutManager, m23819b(linearLayoutManager));
        }
        return iArr;
    }

    @Nullable
    /* renamed from: a */
    public View m23827a(RecyclerView.AbstractC0811g gVar) {
        View view = null;
        if (!(gVar instanceof LinearLayoutManager)) {
            return null;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) gVar;
        int i = this.f13021c;
        boolean z = false;
        if (i == 48) {
            view = m23828a(linearLayoutManager, m23819b(linearLayoutManager), true);
        } else if (i == 80) {
            view = m23828a(linearLayoutManager, m23819b(linearLayoutManager), false);
        } else if (i == 8388611) {
            view = m23828a(linearLayoutManager, m23817c(linearLayoutManager), true);
        } else if (i == 8388613) {
            view = m23828a(linearLayoutManager, m23817c(linearLayoutManager), false);
        }
        if (view != null) {
            z = true;
        }
        this.f13025g = z;
        if (view != null) {
            this.f13026h = this.f13027i.m32915g(view);
        }
        return view;
    }

    /* renamed from: a */
    public void m23822a(boolean z) {
        this.f13023e = z;
    }

    /* renamed from: a */
    private int m23830a(View view, LinearLayoutManager linearLayoutManager, @NonNull OrientationHelper wVar) {
        int h = this.f13027i.m32911h(view);
        if (((h != 0 || (this.f13022d && !linearLayoutManager.mo11852l())) && (h != linearLayoutManager.mo28462U() - 1 || (!this.f13022d && !linearLayoutManager.mo11852l()))) || this.f13027i.getClipToPadding()) {
            return wVar.mo31977a(view);
        }
        int a = wVar.mo31977a(view);
        return a >= wVar.mo31973d() / 2 ? a - wVar.mo31973d() : a;
    }

    /* renamed from: b */
    private int m23820b(View view, LinearLayoutManager linearLayoutManager, @NonNull OrientationHelper wVar) {
        int h = this.f13027i.m32911h(view);
        if (((h != 0 || (!this.f13022d && !linearLayoutManager.mo11852l())) && (h != linearLayoutManager.mo28462U() - 1 || (this.f13022d && !linearLayoutManager.mo11852l()))) || this.f13027i.getClipToPadding()) {
            return wVar.mo31975b(view) - wVar.mo31969f();
        }
        int b = wVar.mo31975b(view);
        if (b >= wVar.mo31969f() - ((wVar.mo31969f() - wVar.mo31971e()) / 2)) {
            return wVar.mo31975b(view) - wVar.mo31969f();
        }
        return b - wVar.mo31971e();
    }

    @Nullable
    /* renamed from: a */
    private View m23828a(LinearLayoutManager linearLayoutManager, OrientationHelper wVar, boolean z) {
        int i;
        View view = null;
        if (linearLayoutManager.m32825G() == 0) {
            return null;
        }
        if (m23829a(linearLayoutManager) && !this.f13023e) {
            return null;
        }
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < linearLayoutManager.m32825G(); i3++) {
            View j = linearLayoutManager.m32732j(i3);
            if ((!z || this.f13022d) && (z || !this.f13022d)) {
                i = Math.abs(wVar.mo31975b(j) - wVar.mo31969f());
            } else {
                i = Math.abs(wVar.mo31977a(j));
            }
            if (i < i2) {
                view = j;
                i2 = i;
            }
        }
        return view;
    }

    /* renamed from: a */
    private boolean m23829a(LinearLayoutManager linearLayoutManager) {
        return ((linearLayoutManager.mo11852l() || this.f13021c != 8388611) && (!linearLayoutManager.mo11852l() || this.f13021c != 8388613)) ? linearLayoutManager.m33038u() == 0 : linearLayoutManager.m33036w() == linearLayoutManager.mo28462U() - 1;
    }

    /* renamed from: b */
    private OrientationHelper m23819b(RecyclerView.AbstractC0811g gVar) {
        if (this.f13019a == null) {
            this.f13019a = OrientationHelper.m31980b(gVar);
        }
        return this.f13019a;
    }

    /* renamed from: c */
    private OrientationHelper m23817c(RecyclerView.AbstractC0811g gVar) {
        if (this.f13020b == null) {
            this.f13020b = OrientationHelper.m31983a(gVar);
        }
        return this.f13020b;
    }
}
