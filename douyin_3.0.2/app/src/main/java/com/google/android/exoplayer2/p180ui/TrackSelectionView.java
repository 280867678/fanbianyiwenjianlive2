package com.google.android.exoplayer2.p180ui;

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
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView */
/* loaded from: classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* renamed from: a */
    private final int f17920a;

    /* renamed from: b */
    private final LayoutInflater f17921b;

    /* renamed from: c */
    private final CheckedTextView f17922c;

    /* renamed from: d */
    private final CheckedTextView f17923d;

    /* renamed from: e */
    private final View$OnClickListenerC2467a f17924e;

    /* renamed from: f */
    private boolean f17925f;

    /* renamed from: g */
    private TrackNameProvider f17926g;

    /* renamed from: h */
    private CheckedTextView[][] f17927h;

    /* renamed from: i */
    private DefaultTrackSelector f17928i;

    /* renamed from: j */
    private int f17929j;

    /* renamed from: k */
    private TrackGroupArray f17930k;

    /* renamed from: l */
    private boolean f17931l;
    @Nullable

    /* renamed from: m */
    private DefaultTrackSelector.SelectionOverride f17932m;

    /* renamed from: a */
    public static Pair<AlertDialog, TrackSelectionView> m20709a(Activity activity, CharSequence charSequence, DefaultTrackSelector defaultTrackSelector, int i) {
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        View inflate = LayoutInflater.from(builder.getContext()).inflate(C2462R.C2465layout.exo_track_selection_dialog, (ViewGroup) null);
        TrackSelectionView trackSelectionView = (TrackSelectionView) inflate.findViewById(C2462R.C2464id.exo_track_selection_view);
        trackSelectionView.m20707a(defaultTrackSelector, i);
        return Pair.create(builder.setTitle(charSequence).setView(inflate).setPositiveButton(17039370, new DialogInterface.OnClickListener() { // from class: com.google.android.exoplayer2.ui.TrackSelectionView.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                TrackSelectionView.this.m20700c();
            }
        }).setNegativeButton(17039360, (DialogInterface.OnClickListener) null).create(), trackSelectionView);
    }

    public TrackSelectionView(Context context) {
        this(context, null);
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16843534});
        this.f17920a = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        this.f17921b = LayoutInflater.from(context);
        this.f17924e = new View$OnClickListenerC2467a();
        this.f17926g = new DefaultTrackNameProvider(getResources());
        this.f17922c = (CheckedTextView) this.f17921b.inflate(17367055, (ViewGroup) this, false);
        this.f17922c.setBackgroundResource(this.f17920a);
        this.f17922c.setText(C2462R.string.exo_track_selection_none);
        this.f17922c.setEnabled(false);
        this.f17922c.setFocusable(true);
        this.f17922c.setOnClickListener(this.f17924e);
        this.f17922c.setVisibility(8);
        addView(this.f17922c);
        addView(this.f17921b.inflate(C2462R.C2465layout.exo_list_divider, (ViewGroup) this, false));
        this.f17923d = (CheckedTextView) this.f17921b.inflate(17367055, (ViewGroup) this, false);
        this.f17923d.setBackgroundResource(this.f17920a);
        this.f17923d.setText(C2462R.string.exo_track_selection_auto);
        this.f17923d.setEnabled(false);
        this.f17923d.setFocusable(true);
        this.f17923d.setOnClickListener(this.f17924e);
        addView(this.f17923d);
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.f17925f != z) {
            this.f17925f = z;
            m20710a();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.f17922c.setVisibility(z ? 0 : 8);
    }

    public void setTrackNameProvider(TrackNameProvider gVar) {
        this.f17926g = (TrackNameProvider) Assertions.m20406a(gVar);
        m20710a();
    }

    /* renamed from: a */
    public void m20707a(DefaultTrackSelector defaultTrackSelector, int i) {
        this.f17928i = defaultTrackSelector;
        this.f17929j = i;
        m20710a();
    }

    /* renamed from: a */
    private void m20710a() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        DefaultTrackSelector defaultTrackSelector = this.f17928i;
        MappingTrackSelector.C2436a d = defaultTrackSelector == null ? null : defaultTrackSelector.m20929d();
        if (this.f17928i == null || d == null) {
            this.f17922c.setEnabled(false);
            this.f17923d.setEnabled(false);
            return;
        }
        this.f17922c.setEnabled(true);
        this.f17923d.setEnabled(true);
        this.f17930k = d.m20922b(this.f17929j);
        DefaultTrackSelector.Parameters a = this.f17928i.m21017a();
        this.f17931l = a.m20979a(this.f17929j);
        this.f17932m = a.m20971b(this.f17929j, this.f17930k);
        this.f17927h = new CheckedTextView[this.f17930k.f15755b];
        for (int i = 0; i < this.f17930k.f15755b; i++) {
            TrackGroup a2 = this.f17930k.m22210a(i);
            boolean z = this.f17925f && this.f17930k.m22210a(i).f15751a > 1 && d.m20925a(this.f17929j, i, false) != 0;
            this.f17927h[i] = new CheckedTextView[a2.f15751a];
            for (int i2 = 0; i2 < a2.f15751a; i2++) {
                if (i2 == 0) {
                    addView(this.f17921b.inflate(C2462R.C2465layout.exo_list_divider, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f17921b.inflate(z ? 17367056 : 17367055, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f17920a);
                checkedTextView.setText(this.f17926g.mo20664a(a2.m22215a(i2)));
                if (d.m20921b(this.f17929j, i, i2) == 4) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setTag(Pair.create(Integer.valueOf(i), Integer.valueOf(i2)));
                    checkedTextView.setOnClickListener(this.f17924e);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f17927h[i][i2] = checkedTextView;
                addView(checkedTextView);
            }
        }
        m20703b();
    }

    /* renamed from: b */
    private void m20703b() {
        this.f17922c.setChecked(this.f17931l);
        this.f17923d.setChecked(!this.f17931l && this.f17932m == null);
        int i = 0;
        while (i < this.f17927h.length) {
            int i2 = 0;
            while (true) {
                CheckedTextView[][] checkedTextViewArr = this.f17927h;
                if (i2 < checkedTextViewArr[i].length) {
                    CheckedTextView checkedTextView = checkedTextViewArr[i][i2];
                    DefaultTrackSelector.SelectionOverride selectionOverride = this.f17932m;
                    checkedTextView.setChecked(selectionOverride != null && selectionOverride.f17614a == i && this.f17932m.m20967a(i2));
                    i2++;
                }
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m20700c() {
        DefaultTrackSelector.C2431c b = this.f17928i.m20993b();
        b.m20957a(this.f17929j, this.f17931l);
        DefaultTrackSelector.SelectionOverride selectionOverride = this.f17932m;
        if (selectionOverride != null) {
            b.m20958a(this.f17929j, this.f17930k, selectionOverride);
        } else {
            b.m20947c(this.f17929j);
        }
        this.f17928i.m20998a(b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m20708a(View view) {
        if (view == this.f17922c) {
            m20699d();
        } else if (view == this.f17923d) {
            m20698e();
        } else {
            m20702b(view);
        }
        m20703b();
    }

    /* renamed from: d */
    private void m20699d() {
        this.f17931l = true;
        this.f17932m = null;
    }

    /* renamed from: e */
    private void m20698e() {
        this.f17931l = false;
        this.f17932m = null;
    }

    /* renamed from: b */
    private void m20702b(View view) {
        this.f17931l = false;
        Pair pair = (Pair) view.getTag();
        int intValue = ((Integer) pair.first).intValue();
        int intValue2 = ((Integer) pair.second).intValue();
        DefaultTrackSelector.SelectionOverride selectionOverride = this.f17932m;
        if (selectionOverride == null || selectionOverride.f17614a != intValue || !this.f17925f) {
            this.f17932m = new DefaultTrackSelector.SelectionOverride(intValue, intValue2);
            return;
        }
        int i = this.f17932m.f17616c;
        int[] iArr = this.f17932m.f17615b;
        if (!((CheckedTextView) view).isChecked()) {
            this.f17932m = new DefaultTrackSelector.SelectionOverride(intValue, m20704a(iArr, intValue2));
        } else if (i == 1) {
            this.f17932m = null;
            this.f17931l = true;
        } else {
            this.f17932m = new DefaultTrackSelector.SelectionOverride(intValue, m20701b(iArr, intValue2));
        }
    }

    /* renamed from: a */
    private static int[] m20704a(int[] iArr, int i) {
        int[] copyOf = Arrays.copyOf(iArr, iArr.length + 1);
        copyOf[copyOf.length - 1] = i;
        return copyOf;
    }

    /* renamed from: b */
    private static int[] m20701b(int[] iArr, int i) {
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
    /* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC2467a implements View.OnClickListener {
        private View$OnClickListenerC2467a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.m20708a(view);
        }
    }
}
