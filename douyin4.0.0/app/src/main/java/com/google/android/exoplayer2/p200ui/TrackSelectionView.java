package com.google.android.exoplayer2.p200ui;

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
    private final int f19946a;

    /* renamed from: b */
    private final LayoutInflater f19947b;

    /* renamed from: c */
    private final CheckedTextView f19948c;

    /* renamed from: d */
    private final CheckedTextView f19949d;

    /* renamed from: e */
    private final View$OnClickListenerC2829a f19950e;

    /* renamed from: f */
    private boolean f19951f;

    /* renamed from: g */
    private TrackNameProvider f19952g;

    /* renamed from: h */
    private CheckedTextView[][] f19953h;

    /* renamed from: i */
    private DefaultTrackSelector f19954i;

    /* renamed from: j */
    private int f19955j;

    /* renamed from: k */
    private TrackGroupArray f19956k;

    /* renamed from: l */
    private boolean f19957l;
    @Nullable

    /* renamed from: m */
    private DefaultTrackSelector.SelectionOverride f19958m;

    /* renamed from: a */
    public static Pair<AlertDialog, TrackSelectionView> m23294a(Activity activity, CharSequence charSequence, DefaultTrackSelector defaultTrackSelector, int i) {
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        View inflate = LayoutInflater.from(builder.getContext()).inflate(C2824R.C2827layout.exo_track_selection_dialog, (ViewGroup) null);
        TrackSelectionView trackSelectionView = (TrackSelectionView) inflate.findViewById(C2824R.C2826id.exo_track_selection_view);
        trackSelectionView.m23292a(defaultTrackSelector, i);
        return Pair.create(builder.setTitle(charSequence).setView(inflate).setPositiveButton(17039370, new DialogInterface.OnClickListener() { // from class: com.google.android.exoplayer2.ui.TrackSelectionView.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                TrackSelectionView.this.m23285c();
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
        this.f19946a = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        this.f19947b = LayoutInflater.from(context);
        this.f19950e = new View$OnClickListenerC2829a();
        this.f19952g = new DefaultTrackNameProvider(getResources());
        this.f19948c = (CheckedTextView) this.f19947b.inflate(17367055, (ViewGroup) this, false);
        this.f19948c.setBackgroundResource(this.f19946a);
        this.f19948c.setText(C2824R.string.exo_track_selection_none);
        this.f19948c.setEnabled(false);
        this.f19948c.setFocusable(true);
        this.f19948c.setOnClickListener(this.f19950e);
        this.f19948c.setVisibility(8);
        addView(this.f19948c);
        addView(this.f19947b.inflate(C2824R.C2827layout.exo_list_divider, (ViewGroup) this, false));
        this.f19949d = (CheckedTextView) this.f19947b.inflate(17367055, (ViewGroup) this, false);
        this.f19949d.setBackgroundResource(this.f19946a);
        this.f19949d.setText(C2824R.string.exo_track_selection_auto);
        this.f19949d.setEnabled(false);
        this.f19949d.setFocusable(true);
        this.f19949d.setOnClickListener(this.f19950e);
        addView(this.f19949d);
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.f19951f != z) {
            this.f19951f = z;
            m23295a();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.f19948c.setVisibility(z ? 0 : 8);
    }

    public void setTrackNameProvider(TrackNameProvider gVar) {
        this.f19952g = (TrackNameProvider) Assertions.m22991a(gVar);
        m23295a();
    }

    /* renamed from: a */
    public void m23292a(DefaultTrackSelector defaultTrackSelector, int i) {
        this.f19954i = defaultTrackSelector;
        this.f19955j = i;
        m23295a();
    }

    /* renamed from: a */
    private void m23295a() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        DefaultTrackSelector defaultTrackSelector = this.f19954i;
        MappingTrackSelector.C2798a d = defaultTrackSelector == null ? null : defaultTrackSelector.m23514d();
        if (this.f19954i == null || d == null) {
            this.f19948c.setEnabled(false);
            this.f19949d.setEnabled(false);
            return;
        }
        this.f19948c.setEnabled(true);
        this.f19949d.setEnabled(true);
        this.f19956k = d.m23507b(this.f19955j);
        DefaultTrackSelector.Parameters a = this.f19954i.m23602a();
        this.f19957l = a.m23564a(this.f19955j);
        this.f19958m = a.m23556b(this.f19955j, this.f19956k);
        this.f19953h = new CheckedTextView[this.f19956k.f17781b];
        for (int i = 0; i < this.f19956k.f17781b; i++) {
            TrackGroup a2 = this.f19956k.m24795a(i);
            boolean z = this.f19951f && this.f19956k.m24795a(i).f17777a > 1 && d.m23510a(this.f19955j, i, false) != 0;
            this.f19953h[i] = new CheckedTextView[a2.f17777a];
            for (int i2 = 0; i2 < a2.f17777a; i2++) {
                if (i2 == 0) {
                    addView(this.f19947b.inflate(C2824R.C2827layout.exo_list_divider, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f19947b.inflate(z ? 17367056 : 17367055, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f19946a);
                checkedTextView.setText(this.f19952g.mo23249a(a2.m24800a(i2)));
                if (d.m23506b(this.f19955j, i, i2) == 4) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setTag(Pair.create(Integer.valueOf(i), Integer.valueOf(i2)));
                    checkedTextView.setOnClickListener(this.f19950e);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f19953h[i][i2] = checkedTextView;
                addView(checkedTextView);
            }
        }
        m23288b();
    }

    /* renamed from: b */
    private void m23288b() {
        this.f19948c.setChecked(this.f19957l);
        this.f19949d.setChecked(!this.f19957l && this.f19958m == null);
        int i = 0;
        while (i < this.f19953h.length) {
            int i2 = 0;
            while (true) {
                CheckedTextView[][] checkedTextViewArr = this.f19953h;
                if (i2 < checkedTextViewArr[i].length) {
                    CheckedTextView checkedTextView = checkedTextViewArr[i][i2];
                    DefaultTrackSelector.SelectionOverride selectionOverride = this.f19958m;
                    checkedTextView.setChecked(selectionOverride != null && selectionOverride.f19640a == i && this.f19958m.m23552a(i2));
                    i2++;
                }
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m23285c() {
        DefaultTrackSelector.C2793c b = this.f19954i.m23578b();
        b.m23542a(this.f19955j, this.f19957l);
        DefaultTrackSelector.SelectionOverride selectionOverride = this.f19958m;
        if (selectionOverride != null) {
            b.m23543a(this.f19955j, this.f19956k, selectionOverride);
        } else {
            b.m23532c(this.f19955j);
        }
        this.f19954i.m23583a(b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m23293a(View view) {
        if (view == this.f19948c) {
            m23284d();
        } else if (view == this.f19949d) {
            m23283e();
        } else {
            m23287b(view);
        }
        m23288b();
    }

    /* renamed from: d */
    private void m23284d() {
        this.f19957l = true;
        this.f19958m = null;
    }

    /* renamed from: e */
    private void m23283e() {
        this.f19957l = false;
        this.f19958m = null;
    }

    /* renamed from: b */
    private void m23287b(View view) {
        this.f19957l = false;
        Pair pair = (Pair) view.getTag();
        int intValue = ((Integer) pair.first).intValue();
        int intValue2 = ((Integer) pair.second).intValue();
        DefaultTrackSelector.SelectionOverride selectionOverride = this.f19958m;
        if (selectionOverride == null || selectionOverride.f19640a != intValue || !this.f19951f) {
            this.f19958m = new DefaultTrackSelector.SelectionOverride(intValue, intValue2);
            return;
        }
        int i = this.f19958m.f19642c;
        int[] iArr = this.f19958m.f19641b;
        if (!((CheckedTextView) view).isChecked()) {
            this.f19958m = new DefaultTrackSelector.SelectionOverride(intValue, m23289a(iArr, intValue2));
        } else if (i == 1) {
            this.f19958m = null;
            this.f19957l = true;
        } else {
            this.f19958m = new DefaultTrackSelector.SelectionOverride(intValue, m23286b(iArr, intValue2));
        }
    }

    /* renamed from: a */
    private static int[] m23289a(int[] iArr, int i) {
        int[] copyOf = Arrays.copyOf(iArr, iArr.length + 1);
        copyOf[copyOf.length - 1] = i;
        return copyOf;
    }

    /* renamed from: b */
    private static int[] m23286b(int[] iArr, int i) {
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
    public class View$OnClickListenerC2829a implements View.OnClickListener {
        private View$OnClickListenerC2829a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.m23293a(view);
        }
    }
}
