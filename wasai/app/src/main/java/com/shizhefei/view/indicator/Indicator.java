package com.shizhefei.view.indicator;

import android.view.View;
import android.view.ViewGroup;
import com.shizhefei.view.indicator.p399a.ScrollBar;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: com.shizhefei.view.indicator.b */
/* loaded from: classes.dex */
public interface Indicator {

    /* compiled from: Indicator.java */
    /* renamed from: com.shizhefei.view.indicator.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC3803a {
        /* renamed from: a */
        void m6430a();
    }

    /* compiled from: Indicator.java */
    /* renamed from: com.shizhefei.view.indicator.b$c */
    /* loaded from: classes.dex */
    public interface AbstractC3805c {
        /* renamed from: a */
        boolean m6425a(View view, int i);
    }

    /* compiled from: Indicator.java */
    /* renamed from: com.shizhefei.view.indicator.b$d */
    /* loaded from: classes.dex */
    public interface AbstractC3806d {
        /* renamed from: a */
        void mo6417a(View view, int i, int i2);
    }

    /* compiled from: Indicator.java */
    /* renamed from: com.shizhefei.view.indicator.b$e */
    /* loaded from: classes.dex */
    public interface AbstractC3807e {
        /* renamed from: a */
        void mo6424a(View view, int i, float f);
    }

    /* renamed from: a */
    void mo6433a(int i);

    /* renamed from: a */
    void mo6432a(int i, float f, int i2);

    /* renamed from: a */
    void mo6431a(int i, boolean z);

    int getPreSelectItem();

    void setAdapter(AbstractC3804b bVar);

    void setItemClickable(boolean z);

    void setOnItemSelectListener(AbstractC3806d dVar);

    void setScrollBar(ScrollBar bVar);

    /* compiled from: Indicator.java */
    /* renamed from: com.shizhefei.view.indicator.b$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3804b {

        /* renamed from: a */
        private boolean f17880a;

        /* renamed from: b */
        private Set<AbstractC3803a> f17881b = new LinkedHashSet(2);

        /* renamed from: a */
        public abstract int mo6415a();

        /* renamed from: a */
        public abstract View mo6414a(int i, View view, ViewGroup viewGroup);

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m6427a(boolean z) {
            this.f17880a = z;
        }

        /* renamed from: b */
        public void m6426b() {
            for (AbstractC3803a aVar : this.f17881b) {
                aVar.m6430a();
            }
        }
    }
}
