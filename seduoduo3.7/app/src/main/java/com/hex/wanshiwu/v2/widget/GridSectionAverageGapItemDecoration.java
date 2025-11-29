package com.hex.wanshiwu.v2.widget;

import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.entity.SectionEntity;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration */
/* loaded from: classes2.dex */
public class GridSectionAverageGapItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public float f32322a;

    /* renamed from: b */
    public float f32323b;

    /* renamed from: c */
    public float f32324c;

    /* renamed from: d */
    public float f32325d;

    /* renamed from: g */
    public int f32328g;

    /* renamed from: h */
    public int f32329h;

    /* renamed from: i */
    public int f32330i;

    /* renamed from: k */
    public BaseSectionQuickAdapter f32332k;

    /* renamed from: e */
    public int f32326e = -1;

    /* renamed from: f */
    public int f32327f = -1;

    /* renamed from: j */
    public List<Section> f32331j = new ArrayList();

    /* renamed from: l */
    public RecyclerView.AdapterDataObserver f32333l = new RecyclerView.AdapterDataObserver() { // from class: com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration.1
        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: a */
        public void mo8833a() {
            GridSectionAverageGapItemDecoration.this.m8839a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: b */
        public void mo8829b(int i, int i2) {
            GridSectionAverageGapItemDecoration.this.m8839a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: c */
        public void mo8828c(int i, int i2) {
            GridSectionAverageGapItemDecoration.this.m8839a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: a */
        public void mo8832a(int i, int i2) {
            GridSectionAverageGapItemDecoration.this.m8839a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: a */
        public void mo8830a(int i, int i2, @Nullable Object obj) {
            GridSectionAverageGapItemDecoration.this.m8839a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: a */
        public void mo8831a(int i, int i2, int i3) {
            GridSectionAverageGapItemDecoration.this.m8839a();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration$Section */
    /* loaded from: classes2.dex */
    public class Section {

        /* renamed from: a */
        public int f32334a;

        /* renamed from: b */
        public int f32335b;

        public Section() {
            this.f32334a = 0;
            this.f32335b = 0;
        }

        /* renamed from: a */
        public int m8827a() {
            return (this.f32335b - this.f32334a) + 1;
        }

        public String toString() {
            return "Section{startPos=" + this.f32334a + ", endPos=" + this.f32335b + '}';
        }

        /* renamed from: a */
        public boolean m8826a(int i) {
            return i >= this.f32334a && i <= this.f32335b;
        }
    }

    public GridSectionAverageGapItemDecoration(float f, float f2, float f3, float f4) {
        this.f32322a = f;
        this.f32323b = f2;
        this.f32324c = f3;
        this.f32325d = f4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /* renamed from: a */
    public void mo8803a(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (!(recyclerView.getLayoutManager() instanceof GridLayoutManager) || !(recyclerView.getAdapter() instanceof BaseSectionQuickAdapter)) {
            super.mo8803a(rect, view, recyclerView, state);
            return;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
        BaseSectionQuickAdapter<SectionEntity, BaseViewHolder> baseSectionQuickAdapter = (BaseSectionQuickAdapter) recyclerView.getAdapter();
        if (this.f32332k != baseSectionQuickAdapter) {
            m8835a(baseSectionQuickAdapter);
        }
        int Y = gridLayoutManager.m37809Y();
        int f = recyclerView.m37496f(view) - this.f32332k.m31946o();
        SectionEntity sectionEntity = (SectionEntity) baseSectionQuickAdapter.m31953i(f);
        if (sectionEntity == null || sectionEntity.mo11902b()) {
            rect.set(0, 0, 0, 0);
            return;
        }
        Section a = m8838a(f);
        if (this.f32326e < 0 || this.f32327f < 0) {
            m8836a(recyclerView, Y);
        }
        rect.top = this.f32327f;
        rect.bottom = 0;
        int i = (f + 1) - a.f32334a;
        int i2 = i % Y;
        if (i2 == 1) {
            int i3 = this.f32328g;
            rect.left = i3;
            rect.right = this.f32329h - i3;
        } else if (i2 == 0) {
            int i4 = this.f32329h;
            int i5 = this.f32328g;
            rect.left = i4 - i5;
            rect.right = i5;
        } else {
            int i6 = this.f32326e;
            int i7 = this.f32329h;
            rect.left = i6 - (i7 - this.f32328g);
            rect.right = i7 - rect.left;
        }
        if (i - Y <= 0) {
            rect.top = this.f32330i;
        }
        if (m8837a(i, Y, a.m8827a())) {
            rect.bottom = this.f32330i;
        }
    }

    /* renamed from: a */
    public final void m8835a(BaseSectionQuickAdapter<SectionEntity, BaseViewHolder> baseSectionQuickAdapter) {
        BaseSectionQuickAdapter baseSectionQuickAdapter2 = this.f32332k;
        if (baseSectionQuickAdapter2 != null) {
            baseSectionQuickAdapter2.m37432b(this.f32333l);
        }
        this.f32332k = baseSectionQuickAdapter;
        this.f32332k.m37436a(this.f32333l);
        m8839a();
    }

    /* renamed from: a */
    public final void m8839a() {
        BaseSectionQuickAdapter baseSectionQuickAdapter = this.f32332k;
        if (baseSectionQuickAdapter != null) {
            this.f32331j.clear();
            Section section = new Section();
            int b = baseSectionQuickAdapter.mo8888b();
            for (int i = 0; i < b; i++) {
                SectionEntity sectionEntity = (SectionEntity) baseSectionQuickAdapter.m31953i(i);
                if (sectionEntity == null || !sectionEntity.mo11902b()) {
                    section.f32335b = i;
                } else {
                    if (i != 0) {
                        section.f32335b = i - 1;
                        this.f32331j.add(section);
                    }
                    section = new Section();
                    section.f32334a = i + 1;
                }
            }
            if (!this.f32331j.contains(section)) {
                this.f32331j.add(section);
            }
        }
    }

    /* renamed from: a */
    public final void m8836a(RecyclerView recyclerView, int i) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 17) {
            recyclerView.getDisplay().getMetrics(displayMetrics);
        }
        this.f32326e = (int) TypedValue.applyDimension(1, this.f32322a, displayMetrics);
        this.f32327f = (int) TypedValue.applyDimension(1, this.f32323b, displayMetrics);
        this.f32328g = (int) TypedValue.applyDimension(1, this.f32324c, displayMetrics);
        this.f32330i = (int) TypedValue.applyDimension(1, this.f32325d, displayMetrics);
        this.f32329h = ((this.f32328g * 2) + (this.f32326e * (i - 1))) / i;
    }

    /* renamed from: a */
    public final Section m8838a(int i) {
        for (Section section : this.f32331j) {
            if (section.m8826a(i)) {
                return section;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final boolean m8837a(int i, int i2, int i3) {
        int i4 = i3 % i2;
        if (i4 != 0) {
            i2 = i4;
        }
        return i > i3 - i2;
    }
}
