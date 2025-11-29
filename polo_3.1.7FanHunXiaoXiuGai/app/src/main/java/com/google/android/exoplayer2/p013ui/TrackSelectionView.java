package com.google.android.exoplayer2.p013ui;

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
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p214t0.MappingTrackSelector;
import p067e.p170j.p171a.p172a.p215u0.DefaultTrackNameProvider;
import p067e.p170j.p171a.p172a.p215u0.TrackNameProvider;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView */
/* loaded from: classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* renamed from: b */
    public final int f3710b;

    /* renamed from: c */
    public final LayoutInflater f3711c;

    /* renamed from: d */
    public final CheckedTextView f3712d;

    /* renamed from: e */
    public final CheckedTextView f3713e;

    /* renamed from: f */
    public final View$OnClickListenerC1502b f3714f;

    /* renamed from: g */
    public boolean f3715g;

    /* renamed from: h */
    public TrackNameProvider f3716h;

    /* renamed from: i */
    public CheckedTextView[][] f3717i;

    /* renamed from: j */
    public DefaultTrackSelector f3718j;

    /* renamed from: k */
    public int f3719k;

    /* renamed from: l */
    public TrackGroupArray f3720l;

    /* renamed from: m */
    public boolean f3721m;
    @Nullable

    /* renamed from: n */
    public DefaultTrackSelector.SelectionOverride f3722n;

    /* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC1502b implements View.OnClickListener {
        public View$OnClickListenerC1502b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.m18917a(view);
        }
    }

    public TrackSelectionView(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public final void m18914b() {
        this.f3721m = true;
        this.f3722n = null;
    }

    /* renamed from: c */
    public final void m18911c() {
        this.f3712d.setChecked(this.f3721m);
        this.f3713e.setChecked(!this.f3721m && this.f3722n == null);
        int i = 0;
        while (i < this.f3717i.length) {
            int i2 = 0;
            while (true) {
                CheckedTextView[][] checkedTextViewArr = this.f3717i;
                if (i2 < checkedTextViewArr[i].length) {
                    CheckedTextView checkedTextView = checkedTextViewArr[i][i2];
                    DefaultTrackSelector.SelectionOverride selectionOverride = this.f3722n;
                    checkedTextView.setChecked(selectionOverride != null && selectionOverride.f3577b == i && selectionOverride.m19035a(i2));
                    i2++;
                }
            }
            i++;
        }
    }

    /* renamed from: d */
    public final void m18910d() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        DefaultTrackSelector defaultTrackSelector = this.f3718j;
        MappingTrackSelector.C4603a b = defaultTrackSelector == null ? null : defaultTrackSelector.m6666b();
        if (this.f3718j == null || b == null) {
            this.f3712d.setEnabled(false);
            this.f3713e.setEnabled(false);
            return;
        }
        this.f3712d.setEnabled(true);
        this.f3713e.setEnabled(true);
        this.f3720l = b.m6659b(this.f3719k);
        DefaultTrackSelector.Parameters c = this.f3718j.m19045c();
        this.f3721m = c.m19043a(this.f3719k);
        this.f3722n = c.m19042a(this.f3719k, this.f3720l);
        this.f3717i = new CheckedTextView[this.f3720l.f3518b];
        int i = 0;
        while (true) {
            TrackGroupArray trackGroupArray = this.f3720l;
            if (i < trackGroupArray.f3518b) {
                TrackGroup a = trackGroupArray.m19093a(i);
                boolean z = this.f3715g && this.f3720l.m19093a(i).f3514b > 1 && b.m6662a(this.f3719k, i, false) != 0;
                this.f3717i[i] = new CheckedTextView[a.f3514b];
                for (int i2 = 0; i2 < a.f3514b; i2++) {
                    if (i2 == 0) {
                        addView(this.f3711c.inflate(R$layout.exo_list_divider, (ViewGroup) this, false));
                    }
                    CheckedTextView checkedTextView = (CheckedTextView) this.f3711c.inflate(z ? 17367056 : 17367055, (ViewGroup) this, false);
                    checkedTextView.setBackgroundResource(this.f3710b);
                    checkedTextView.setText(this.f3716h.mo6609a(a.m19095a(i2)));
                    if (b.m6658b(this.f3719k, i, i2) == 4) {
                        checkedTextView.setFocusable(true);
                        checkedTextView.setTag(Pair.create(Integer.valueOf(i), Integer.valueOf(i2)));
                        checkedTextView.setOnClickListener(this.f3714f);
                    } else {
                        checkedTextView.setFocusable(false);
                        checkedTextView.setEnabled(false);
                    }
                    this.f3717i[i][i2] = checkedTextView;
                    addView(checkedTextView);
                }
                i++;
            } else {
                m18911c();
                return;
            }
        }
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.f3715g != z) {
            this.f3715g = z;
            m18910d();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.f3712d.setVisibility(z ? 0 : 8);
    }

    public void setTrackNameProvider(TrackNameProvider gVar) {
        Assertions.m6345a(gVar);
        this.f3716h = gVar;
        m18910d();
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m18917a(View view) {
        if (view == this.f3712d) {
            m18914b();
        } else if (view == this.f3713e) {
            m18918a();
        } else {
            m18913b(view);
        }
        m18911c();
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16843534});
        this.f3710b = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        this.f3711c = LayoutInflater.from(context);
        this.f3714f = new View$OnClickListenerC1502b();
        this.f3716h = new DefaultTrackNameProvider(getResources());
        this.f3712d = (CheckedTextView) this.f3711c.inflate(17367055, (ViewGroup) this, false);
        this.f3712d.setBackgroundResource(this.f3710b);
        this.f3712d.setText(R$string.exo_track_selection_none);
        this.f3712d.setEnabled(false);
        this.f3712d.setFocusable(true);
        this.f3712d.setOnClickListener(this.f3714f);
        this.f3712d.setVisibility(8);
        addView(this.f3712d);
        addView(this.f3711c.inflate(R$layout.exo_list_divider, (ViewGroup) this, false));
        this.f3713e = (CheckedTextView) this.f3711c.inflate(17367055, (ViewGroup) this, false);
        this.f3713e.setBackgroundResource(this.f3710b);
        this.f3713e.setText(R$string.exo_track_selection_auto);
        this.f3713e.setEnabled(false);
        this.f3713e.setFocusable(true);
        this.f3713e.setOnClickListener(this.f3714f);
        addView(this.f3713e);
    }

    /* renamed from: b */
    public final void m18913b(View view) {
        this.f3721m = false;
        Pair pair = (Pair) view.getTag();
        int intValue = ((Integer) pair.first).intValue();
        int intValue2 = ((Integer) pair.second).intValue();
        DefaultTrackSelector.SelectionOverride selectionOverride = this.f3722n;
        if (selectionOverride == null || selectionOverride.f3577b != intValue || !this.f3715g) {
            this.f3722n = new DefaultTrackSelector.SelectionOverride(intValue, intValue2);
            return;
        }
        int i = selectionOverride.f3579d;
        int[] iArr = selectionOverride.f3578c;
        if (!((CheckedTextView) view).isChecked()) {
            this.f3722n = new DefaultTrackSelector.SelectionOverride(intValue, m18915a(iArr, intValue2));
        } else if (i == 1) {
            this.f3722n = null;
            this.f3721m = true;
        } else {
            this.f3722n = new DefaultTrackSelector.SelectionOverride(intValue, m18912b(iArr, intValue2));
        }
    }

    /* renamed from: a */
    public final void m18918a() {
        this.f3721m = false;
        this.f3722n = null;
    }

    /* renamed from: a */
    public static int[] m18915a(int[] iArr, int i) {
        int[] copyOf = Arrays.copyOf(iArr, iArr.length + 1);
        copyOf[copyOf.length - 1] = i;
        return copyOf;
    }

    /* renamed from: b */
    public static int[] m18912b(int[] iArr, int i) {
        int[] iArr2 = new int[iArr.length - 1];
        int i2 = 0;
        for (int i3 : iArr) {
            if (i3 != i) {
                i2++;
                iArr2[i2] = i3;
            }
        }
        return iArr2;
    }
}
