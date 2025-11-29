package com.google.android.exoplayer2.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.d;
import java.util.Arrays;

/* loaded from: classes.dex */
public class TrackSelectionView extends LinearLayout {
    @Nullable
    private DefaultTrackSelector.SelectionOverride A0;
    private final int o0;
    private final LayoutInflater p0;
    private final CheckedTextView q0;
    private final CheckedTextView r0;
    private final b s0;
    private boolean t0;
    private g u0;
    private CheckedTextView[][] v0;
    private DefaultTrackSelector w0;
    private int x0;
    private TrackGroupArray y0;
    private boolean z0;

    /* loaded from: classes.dex */
    static class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            TrackSelectionView.this.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b implements View.OnClickListener {
        private b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.a(view);
        }

        /* synthetic */ b(TrackSelectionView trackSelectionView, a aVar) {
            this();
        }
    }

    public TrackSelectionView(Context context) {
        this(context, null);
    }

    private void b() {
        this.z0 = false;
        this.A0 = null;
    }

    private void c() {
        this.z0 = true;
        this.A0 = null;
    }

    private void d() {
        this.q0.setChecked(this.z0);
        this.r0.setChecked(!this.z0 && this.A0 == null);
        int i = 0;
        while (i < this.v0.length) {
            int i2 = 0;
            while (true) {
                CheckedTextView[][] checkedTextViewArr = this.v0;
                if (i2 < checkedTextViewArr[i].length) {
                    CheckedTextView checkedTextView = checkedTextViewArr[i][i2];
                    DefaultTrackSelector.SelectionOverride selectionOverride = this.A0;
                    checkedTextView.setChecked(selectionOverride != null && selectionOverride.o0 == i && selectionOverride.a(i2));
                    i2++;
                }
            }
            i++;
        }
    }

    private void e() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        DefaultTrackSelector defaultTrackSelector = this.w0;
        d.a b2 = defaultTrackSelector == null ? null : defaultTrackSelector.b();
        if (this.w0 == null || b2 == null) {
            this.q0.setEnabled(false);
            this.r0.setEnabled(false);
            return;
        }
        this.q0.setEnabled(true);
        this.r0.setEnabled(true);
        this.y0 = b2.c(this.x0);
        DefaultTrackSelector.Parameters e = this.w0.e();
        this.z0 = e.a(this.x0);
        this.A0 = e.a(this.x0, this.y0);
        this.v0 = new CheckedTextView[this.y0.o0];
        int i = 0;
        while (true) {
            TrackGroupArray trackGroupArray = this.y0;
            if (i < trackGroupArray.o0) {
                TrackGroup a2 = trackGroupArray.a(i);
                boolean z = this.t0 && this.y0.a(i).o0 > 1 && b2.a(this.x0, i, false) != 0;
                this.v0[i] = new CheckedTextView[a2.o0];
                for (int i2 = 0; i2 < a2.o0; i2++) {
                    if (i2 == 0) {
                        addView(this.p0.inflate(R.layout.exo_list_divider, (ViewGroup) this, false));
                    }
                    CheckedTextView checkedTextView = (CheckedTextView) this.p0.inflate(z ? 17367056 : 17367055, (ViewGroup) this, false);
                    checkedTextView.setBackgroundResource(this.o0);
                    checkedTextView.setText(this.u0.a(a2.a(i2)));
                    if (b2.b(this.x0, i, i2) == 4) {
                        checkedTextView.setFocusable(true);
                        checkedTextView.setTag(Pair.create(Integer.valueOf(i), Integer.valueOf(i2)));
                        checkedTextView.setOnClickListener(this.s0);
                    } else {
                        checkedTextView.setFocusable(false);
                        checkedTextView.setEnabled(false);
                    }
                    this.v0[i][i2] = checkedTextView;
                    addView(checkedTextView);
                }
                i++;
            } else {
                d();
                return;
            }
        }
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.t0 != z) {
            this.t0 = z;
            e();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.q0.setVisibility(z ? 0 : 8);
    }

    public void setTrackNameProvider(g gVar) {
        this.u0 = (g) com.google.android.exoplayer2.util.a.a(gVar);
        e();
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16843534});
        this.o0 = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        this.p0 = LayoutInflater.from(context);
        this.s0 = new b(this, null);
        this.u0 = new c(getResources());
        this.q0 = (CheckedTextView) this.p0.inflate(17367055, (ViewGroup) this, false);
        this.q0.setBackgroundResource(this.o0);
        this.q0.setText(R.string.exo_track_selection_none);
        this.q0.setEnabled(false);
        this.q0.setFocusable(true);
        this.q0.setOnClickListener(this.s0);
        this.q0.setVisibility(8);
        addView(this.q0);
        addView(this.p0.inflate(R.layout.exo_list_divider, (ViewGroup) this, false));
        this.r0 = (CheckedTextView) this.p0.inflate(17367055, (ViewGroup) this, false);
        this.r0.setBackgroundResource(this.o0);
        this.r0.setText(R.string.exo_track_selection_auto);
        this.r0.setEnabled(false);
        this.r0.setFocusable(true);
        this.r0.setOnClickListener(this.s0);
        addView(this.r0);
    }

    public static Pair<AlertDialog, TrackSelectionView> a(Activity activity, CharSequence charSequence, DefaultTrackSelector defaultTrackSelector, int i) {
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        View inflate = LayoutInflater.from(builder.getContext()).inflate(R.layout.exo_track_selection_dialog, (ViewGroup) null);
        TrackSelectionView trackSelectionView = (TrackSelectionView) inflate.findViewById(R.id.exo_track_selection_view);
        trackSelectionView.a(defaultTrackSelector, i);
        return Pair.create(builder.setTitle(charSequence).setView(inflate).setPositiveButton(17039370, new a()).setNegativeButton(17039360, (DialogInterface.OnClickListener) null).create(), trackSelectionView);
    }

    private void b(View view) {
        this.z0 = false;
        Pair pair = (Pair) view.getTag();
        int intValue = ((Integer) pair.first).intValue();
        int intValue2 = ((Integer) pair.second).intValue();
        DefaultTrackSelector.SelectionOverride selectionOverride = this.A0;
        if (selectionOverride == null || selectionOverride.o0 != intValue || !this.t0) {
            this.A0 = new DefaultTrackSelector.SelectionOverride(intValue, intValue2);
            return;
        }
        int i = selectionOverride.q0;
        int[] iArr = selectionOverride.p0;
        if (!((CheckedTextView) view).isChecked()) {
            this.A0 = new DefaultTrackSelector.SelectionOverride(intValue, a(iArr, intValue2));
        } else if (i == 1) {
            this.A0 = null;
            this.z0 = true;
        } else {
            this.A0 = new DefaultTrackSelector.SelectionOverride(intValue, b(iArr, intValue2));
        }
    }

    public void a(DefaultTrackSelector defaultTrackSelector, int i) {
        this.w0 = defaultTrackSelector;
        this.x0 = i;
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        DefaultTrackSelector.d c2 = this.w0.c();
        c2.a(this.x0, this.z0);
        DefaultTrackSelector.SelectionOverride selectionOverride = this.A0;
        if (selectionOverride != null) {
            c2.a(this.x0, this.y0, selectionOverride);
        } else {
            c2.a(this.x0);
        }
        this.w0.a(c2);
    }

    private static int[] b(int[] iArr, int i) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        if (view == this.q0) {
            c();
        } else if (view == this.r0) {
            b();
        } else {
            b(view);
        }
        d();
    }

    private static int[] a(int[] iArr, int i) {
        int[] copyOf = Arrays.copyOf(iArr, iArr.length + 1);
        copyOf[copyOf.length - 1] = i;
        return copyOf;
    }
}
