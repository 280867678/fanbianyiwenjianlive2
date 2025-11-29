package com.google.android.exoplayer2.p217ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0232f;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.AbstractC6683d;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.util.C6808a;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView */
/* loaded from: classes4.dex */
public class TrackSelectionView extends LinearLayout {

    /* renamed from: a */
    private final int f22017a;

    /* renamed from: b */
    private final LayoutInflater f22018b;

    /* renamed from: c */
    private final CheckedTextView f22019c;

    /* renamed from: d */
    private final CheckedTextView f22020d;

    /* renamed from: e */
    private final View$OnClickListenerC6714a f22021e;

    /* renamed from: f */
    private boolean f22022f;

    /* renamed from: g */
    private AbstractC6733h f22023g;

    /* renamed from: h */
    private CheckedTextView[][] f22024h;

    /* renamed from: i */
    private DefaultTrackSelector f22025i;

    /* renamed from: j */
    private int f22026j;

    /* renamed from: k */
    private TrackGroupArray f22027k;

    /* renamed from: l */
    private boolean f22028l;
    @AbstractC0209ag

    /* renamed from: m */
    private DefaultTrackSelector.SelectionOverride f22029m;

    /* renamed from: a */
    public static Pair<AlertDialog, TrackSelectionView> m48187a(Activity activity, CharSequence charSequence, DefaultTrackSelector defaultTrackSelector, int i) {
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        View inflate = LayoutInflater.from(builder.getContext()).inflate(C6709R.C6712layout.exo_track_selection_dialog, (ViewGroup) null);
        TrackSelectionView trackSelectionView = (TrackSelectionView) inflate.findViewById(C6709R.C6711id.exo_track_selection_view);
        trackSelectionView.m48185a(defaultTrackSelector, i);
        return Pair.create(builder.setTitle(charSequence).setView(inflate).setPositiveButton(17039370, new DialogInterface.OnClickListener() { // from class: com.google.android.exoplayer2.ui.TrackSelectionView.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                TrackSelectionView.this.m48178c();
            }
        }).setNegativeButton(17039360, (DialogInterface.OnClickListener) null).create(), trackSelectionView);
    }

    public TrackSelectionView(Context context) {
        this(context, null);
    }

    public TrackSelectionView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TrackSelectionView(Context context, @AbstractC0209ag AttributeSet attributeSet, @AbstractC0232f int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16843534});
        this.f22017a = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        this.f22018b = LayoutInflater.from(context);
        this.f22021e = new View$OnClickListenerC6714a();
        this.f22023g = new C6717c(getResources());
        this.f22019c = (CheckedTextView) this.f22018b.inflate(17367055, (ViewGroup) this, false);
        this.f22019c.setBackgroundResource(this.f22017a);
        this.f22019c.setText(C6709R.string.exo_track_selection_none);
        this.f22019c.setEnabled(false);
        this.f22019c.setFocusable(true);
        this.f22019c.setOnClickListener(this.f22021e);
        this.f22019c.setVisibility(8);
        addView(this.f22019c);
        addView(this.f22018b.inflate(C6709R.C6712layout.exo_list_divider, (ViewGroup) this, false));
        this.f22020d = (CheckedTextView) this.f22018b.inflate(17367055, (ViewGroup) this, false);
        this.f22020d.setBackgroundResource(this.f22017a);
        this.f22020d.setText(C6709R.string.exo_track_selection_auto);
        this.f22020d.setEnabled(false);
        this.f22020d.setFocusable(true);
        this.f22020d.setOnClickListener(this.f22021e);
        addView(this.f22020d);
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.f22022f != z) {
            this.f22022f = z;
            m48188a();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.f22019c.setVisibility(z ? 0 : 8);
    }

    public void setTrackNameProvider(AbstractC6733h hVar) {
        this.f22023g = (AbstractC6733h) C6808a.m47828a(hVar);
        m48188a();
    }

    /* renamed from: a */
    public void m48185a(DefaultTrackSelector defaultTrackSelector, int i) {
        this.f22025i = defaultTrackSelector;
        this.f22026j = i;
        m48188a();
    }

    /* renamed from: a */
    private void m48188a() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        DefaultTrackSelector defaultTrackSelector = this.f22025i;
        AbstractC6683d.C6684a d = defaultTrackSelector == null ? null : defaultTrackSelector.m48353d();
        if (this.f22025i == null || d == null) {
            this.f22019c.setEnabled(false);
            this.f22020d.setEnabled(false);
            return;
        }
        this.f22019c.setEnabled(true);
        this.f22020d.setEnabled(true);
        this.f22027k = d.m48346b(this.f22026j);
        DefaultTrackSelector.Parameters a = this.f22025i.m48441a();
        this.f22028l = a.m48403a(this.f22026j);
        this.f22029m = a.m48395b(this.f22026j, this.f22027k);
        this.f22024h = new CheckedTextView[this.f22027k.f19904b];
        for (int i = 0; i < this.f22027k.f19904b; i++) {
            TrackGroup a2 = this.f22027k.m49634a(i);
            boolean z = this.f22022f && this.f22027k.m49634a(i).f19900a > 1 && d.m48349a(this.f22026j, i, false) != 0;
            this.f22024h[i] = new CheckedTextView[a2.f19900a];
            for (int i2 = 0; i2 < a2.f19900a; i2++) {
                if (i2 == 0) {
                    addView(this.f22018b.inflate(C6709R.C6712layout.exo_list_divider, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f22018b.inflate(z ? 17367056 : 17367055, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f22017a);
                checkedTextView.setText(this.f22023g.mo48091a(a2.m49639a(i2)));
                if (d.m48345b(this.f22026j, i, i2) == 4) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setTag(Pair.create(Integer.valueOf(i), Integer.valueOf(i2)));
                    checkedTextView.setOnClickListener(this.f22021e);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f22024h[i][i2] = checkedTextView;
                addView(checkedTextView);
            }
        }
        m48181b();
    }

    /* renamed from: b */
    private void m48181b() {
        this.f22019c.setChecked(this.f22028l);
        this.f22020d.setChecked(!this.f22028l && this.f22029m == null);
        int i = 0;
        while (i < this.f22024h.length) {
            int i2 = 0;
            while (true) {
                CheckedTextView[][] checkedTextViewArr = this.f22024h;
                if (i2 < checkedTextViewArr[i].length) {
                    CheckedTextView checkedTextView = checkedTextViewArr[i][i2];
                    DefaultTrackSelector.SelectionOverride selectionOverride = this.f22029m;
                    checkedTextView.setChecked(selectionOverride != null && selectionOverride.f21757a == i && this.f22029m.m48391a(i2));
                    i2++;
                }
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m48178c() {
        DefaultTrackSelector.C6675c b = this.f22025i.m48417b();
        b.m48381a(this.f22026j, this.f22028l);
        DefaultTrackSelector.SelectionOverride selectionOverride = this.f22029m;
        if (selectionOverride != null) {
            b.m48382a(this.f22026j, this.f22027k, selectionOverride);
        } else {
            b.m48371c(this.f22026j);
        }
        this.f22025i.m48422a(b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m48186a(View view) {
        if (view == this.f22019c) {
            m48177d();
        } else if (view == this.f22020d) {
            m48176e();
        } else {
            m48180b(view);
        }
        m48181b();
    }

    /* renamed from: d */
    private void m48177d() {
        this.f22028l = true;
        this.f22029m = null;
    }

    /* renamed from: e */
    private void m48176e() {
        this.f22028l = false;
        this.f22029m = null;
    }

    /* renamed from: b */
    private void m48180b(View view) {
        this.f22028l = false;
        Pair pair = (Pair) view.getTag();
        int intValue = ((Integer) pair.first).intValue();
        int intValue2 = ((Integer) pair.second).intValue();
        DefaultTrackSelector.SelectionOverride selectionOverride = this.f22029m;
        if (selectionOverride == null || selectionOverride.f21757a != intValue || !this.f22022f) {
            this.f22029m = new DefaultTrackSelector.SelectionOverride(intValue, intValue2);
            return;
        }
        int i = this.f22029m.f21759c;
        int[] iArr = this.f22029m.f21758b;
        if (!((CheckedTextView) view).isChecked()) {
            this.f22029m = new DefaultTrackSelector.SelectionOverride(intValue, m48182a(iArr, intValue2));
        } else if (i == 1) {
            this.f22029m = null;
            this.f22028l = true;
        } else {
            this.f22029m = new DefaultTrackSelector.SelectionOverride(intValue, m48179b(iArr, intValue2));
        }
    }

    /* renamed from: a */
    private static int[] m48182a(int[] iArr, int i) {
        int[] copyOf = Arrays.copyOf(iArr, iArr.length + 1);
        copyOf[copyOf.length - 1] = i;
        return copyOf;
    }

    /* renamed from: b */
    private static int[] m48179b(int[] iArr, int i) {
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
    /* loaded from: classes4.dex */
    public class View$OnClickListenerC6714a implements View.OnClickListener {
        private View$OnClickListenerC6714a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.m48186a(view);
        }
    }
}
