package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.annotation.AttrRes;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import e.j.a.a.t0.d;
import e.j.a.a.u0.g;
import e.j.a.a.w0.e;
import java.util.Arrays;

/* loaded from: classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public final int f2611b;

    /* renamed from: c  reason: collision with root package name */
    public final LayoutInflater f2612c;

    /* renamed from: d  reason: collision with root package name */
    public final CheckedTextView f2613d;

    /* renamed from: e  reason: collision with root package name */
    public final CheckedTextView f2614e;

    /* renamed from: f  reason: collision with root package name */
    public final b f2615f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f2616g;

    /* renamed from: h  reason: collision with root package name */
    public g f2617h;

    /* renamed from: i  reason: collision with root package name */
    public CheckedTextView[][] f2618i;
    public DefaultTrackSelector j;
    public int k;
    public TrackGroupArray l;
    public boolean m;
    @Nullable
    public DefaultTrackSelector.SelectionOverride n;

    /* loaded from: classes.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.a(view);
        }
    }

    public TrackSelectionView(Context context) {
        this(context, null);
    }

    public final void b() {
        this.m = true;
        this.n = null;
    }

    public final void c() {
        this.f2613d.setChecked(this.m);
        this.f2614e.setChecked(!this.m && this.n == null);
        int i2 = 0;
        while (i2 < this.f2618i.length) {
            int i3 = 0;
            while (true) {
                CheckedTextView[][] checkedTextViewArr = this.f2618i;
                if (i3 < checkedTextViewArr[i2].length) {
                    CheckedTextView checkedTextView = checkedTextViewArr[i2][i3];
                    DefaultTrackSelector.SelectionOverride selectionOverride = this.n;
                    checkedTextView.setChecked(selectionOverride != null && selectionOverride.f2555b == i2 && selectionOverride.a(i3));
                    i3++;
                }
            }
            i2++;
        }
    }

    public final void d() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        DefaultTrackSelector defaultTrackSelector = this.j;
        d.a b2 = defaultTrackSelector == null ? null : defaultTrackSelector.b();
        if (this.j == null || b2 == null) {
            this.f2613d.setEnabled(false);
            this.f2614e.setEnabled(false);
            return;
        }
        this.f2613d.setEnabled(true);
        this.f2614e.setEnabled(true);
        this.l = b2.b(this.k);
        DefaultTrackSelector.Parameters c2 = this.j.c();
        this.m = c2.a(this.k);
        this.n = c2.a(this.k, this.l);
        this.f2618i = new CheckedTextView[this.l.f2522b];
        int i2 = 0;
        while (true) {
            TrackGroupArray trackGroupArray = this.l;
            if (i2 < trackGroupArray.f2522b) {
                TrackGroup a2 = trackGroupArray.a(i2);
                boolean z = this.f2616g && this.l.a(i2).f2518b > 1 && b2.a(this.k, i2, false) != 0;
                this.f2618i[i2] = new CheckedTextView[a2.f2518b];
                for (int i3 = 0; i3 < a2.f2518b; i3++) {
                    if (i3 == 0) {
                        addView(this.f2612c.inflate(R$layout.exo_list_divider, (ViewGroup) this, false));
                    }
                    CheckedTextView checkedTextView = (CheckedTextView) this.f2612c.inflate(z ? 17367056 : 17367055, (ViewGroup) this, false);
                    checkedTextView.setBackgroundResource(this.f2611b);
                    checkedTextView.setText(this.f2617h.a(a2.a(i3)));
                    if (b2.b(this.k, i2, i3) == 4) {
                        checkedTextView.setFocusable(true);
                        checkedTextView.setTag(Pair.create(Integer.valueOf(i2), Integer.valueOf(i3)));
                        checkedTextView.setOnClickListener(this.f2615f);
                    } else {
                        checkedTextView.setFocusable(false);
                        checkedTextView.setEnabled(false);
                    }
                    this.f2618i[i2][i3] = checkedTextView;
                    addView(checkedTextView);
                }
                i2++;
            } else {
                c();
                return;
            }
        }
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.f2616g != z) {
            this.f2616g = z;
            d();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.f2613d.setVisibility(z ? 0 : 8);
    }

    public void setTrackNameProvider(g gVar) {
        e.a(gVar);
        this.f2617h = gVar;
        d();
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a(View view) {
        if (view == this.f2613d) {
            b();
        } else if (view == this.f2614e) {
            a();
        } else {
            b(view);
        }
        c();
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet, @AttrRes int i2) {
        super(context, attributeSet, i2);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16843534});
        this.f2611b = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        this.f2612c = LayoutInflater.from(context);
        this.f2615f = new b();
        this.f2617h = new e.j.a.a.u0.d(getResources());
        this.f2613d = (CheckedTextView) this.f2612c.inflate(17367055, (ViewGroup) this, false);
        this.f2613d.setBackgroundResource(this.f2611b);
        this.f2613d.setText(R$string.exo_track_selection_none);
        this.f2613d.setEnabled(false);
        this.f2613d.setFocusable(true);
        this.f2613d.setOnClickListener(this.f2615f);
        this.f2613d.setVisibility(8);
        addView(this.f2613d);
        addView(this.f2612c.inflate(R$layout.exo_list_divider, (ViewGroup) this, false));
        this.f2614e = (CheckedTextView) this.f2612c.inflate(17367055, (ViewGroup) this, false);
        this.f2614e.setBackgroundResource(this.f2611b);
        this.f2614e.setText(R$string.exo_track_selection_auto);
        this.f2614e.setEnabled(false);
        this.f2614e.setFocusable(true);
        this.f2614e.setOnClickListener(this.f2615f);
        addView(this.f2614e);
    }

    public final void b(View view) {
        this.m = false;
        Pair pair = (Pair) view.getTag();
        int intValue = ((Integer) pair.first).intValue();
        int intValue2 = ((Integer) pair.second).intValue();
        DefaultTrackSelector.SelectionOverride selectionOverride = this.n;
        if (selectionOverride == null || selectionOverride.f2555b != intValue || !this.f2616g) {
            this.n = new DefaultTrackSelector.SelectionOverride(intValue, intValue2);
            return;
        }
        int i2 = selectionOverride.f2557d;
        int[] iArr = selectionOverride.f2556c;
        if (!((CheckedTextView) view).isChecked()) {
            this.n = new DefaultTrackSelector.SelectionOverride(intValue, a(iArr, intValue2));
        } else if (i2 == 1) {
            this.n = null;
            this.m = true;
        } else {
            this.n = new DefaultTrackSelector.SelectionOverride(intValue, b(iArr, intValue2));
        }
    }

    public final void a() {
        this.m = false;
        this.n = null;
    }

    public static int[] a(int[] iArr, int i2) {
        int[] copyOf = Arrays.copyOf(iArr, iArr.length + 1);
        copyOf[copyOf.length - 1] = i2;
        return copyOf;
    }

    public static int[] b(int[] iArr, int i2) {
        int[] iArr2 = new int[iArr.length - 1];
        int i3 = 0;
        for (int i4 : iArr) {
            if (i4 != i2) {
                i3++;
                iArr2[i3] = i4;
            }
        }
        return iArr2;
    }
}
