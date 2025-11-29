package com.google.android.exoplayer2.p002ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import tencent.p650u6.DefaultTrackSelector;
import tencent.p681v6.DefaultTrackNameProvider;
import tencent.p681v6.TrackNameProvider;
import tencent.p804z5.TrackGroupArray;

/* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView */
/* loaded from: classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* renamed from: a */
    public final int f1849a;

    /* renamed from: b */
    public final LayoutInflater f1850b;

    /* renamed from: c */
    public final CheckedTextView f1851c;

    /* renamed from: d */
    public final CheckedTextView f1852d;

    /* renamed from: e */
    public final View$OnClickListenerC0328b f1853e;

    /* renamed from: f */
    public final SparseArray<DefaultTrackSelector.C5572f> f1854f;

    /* renamed from: g */
    public boolean f1855g;

    /* renamed from: h */
    public boolean f1856h;

    /* renamed from: i */
    public TrackNameProvider f1857i;

    /* renamed from: j */
    public TrackGroupArray f1858j;

    /* renamed from: k */
    public boolean f1859k;

    /* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0328b implements View.OnClickListener {
        public View$OnClickListenerC0328b(C0327a aVar) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView trackSelectionView = TrackSelectionView.this;
            if (view == trackSelectionView.f1851c) {
                trackSelectionView.f1859k = true;
                trackSelectionView.f1854f.clear();
            } else if (view == trackSelectionView.f1852d) {
                trackSelectionView.f1859k = false;
                trackSelectionView.f1854f.clear();
            } else {
                trackSelectionView.f1859k = false;
                Object tag = view.getTag();
                Objects.requireNonNull(tag);
                trackSelectionView.f1854f.get(((C0329c) tag).f1860a);
                throw null;
            }
            trackSelectionView.m11920a();
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView$c */
    /* loaded from: classes.dex */
    public static final class C0329c {

        /* renamed from: a */
        public final int f1860a;
    }

    public TrackSelectionView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m11920a() {
        this.f1851c.setChecked(this.f1859k);
        this.f1852d.setChecked(!this.f1859k && this.f1854f.size() == 0);
        throw null;
    }

    /* renamed from: b */
    public final void m11919b() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (childCount >= 3) {
                removeViewAt(childCount);
            } else {
                this.f1851c.setEnabled(false);
                this.f1852d.setEnabled(false);
                return;
            }
        }
    }

    public boolean getIsDisabled() {
        return this.f1859k;
    }

    public List<DefaultTrackSelector.C5572f> getOverrides() {
        ArrayList arrayList = new ArrayList(this.f1854f.size());
        for (int i = 0; i < this.f1854f.size(); i++) {
            arrayList.add(this.f1854f.valueAt(i));
        }
        return arrayList;
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.f1855g != z) {
            this.f1855g = z;
            m11919b();
        }
    }

    public void setAllowMultipleOverrides(boolean z) {
        if (this.f1856h != z) {
            this.f1856h = z;
            if (!z && this.f1854f.size() > 1) {
                for (int size = this.f1854f.size() - 1; size > 0; size--) {
                    this.f1854f.remove(size);
                }
            }
            m11919b();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.f1851c.setVisibility(z ? 0 : 8);
    }

    public void setTrackNameProvider(TrackNameProvider n0Var) {
        Objects.requireNonNull(n0Var);
        this.f1857i = n0Var;
        m11919b();
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setOrientation(1);
        this.f1854f = new SparseArray<>();
        setSaveFromParentEnabled(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16843534});
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        this.f1849a = resourceId;
        obtainStyledAttributes.recycle();
        LayoutInflater from = LayoutInflater.from(context);
        this.f1850b = from;
        View$OnClickListenerC0328b bVar = new View$OnClickListenerC0328b(null);
        this.f1853e = bVar;
        this.f1857i = new DefaultTrackNameProvider(getResources());
        this.f1858j = TrackGroupArray.f27209d;
        CheckedTextView checkedTextView = (CheckedTextView) from.inflate(17367055, (ViewGroup) this, false);
        this.f1851c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(R.string.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(bVar);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(from.inflate(R.layout.exo_list_divider, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) from.inflate(17367055, (ViewGroup) this, false);
        this.f1852d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(R.string.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(bVar);
        addView(checkedTextView2);
    }
}
