package com.google.android.exoplayer2.p338ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView */
/* loaded from: classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* renamed from: a */
    public final int f19047a;

    /* renamed from: b */
    public final LayoutInflater f19048b;

    /* renamed from: c */
    public final CheckedTextView f19049c;

    /* renamed from: d */
    public final CheckedTextView f19050d;

    /* renamed from: e */
    public final ComponentListener f19051e;

    /* renamed from: f */
    public final SparseArray<DefaultTrackSelector.SelectionOverride> f19052f;

    /* renamed from: g */
    public boolean f19053g;

    /* renamed from: h */
    public boolean f19054h;

    /* renamed from: i */
    public TrackNameProvider f19055i;

    /* renamed from: j */
    public CheckedTextView[][] f19056j;

    /* renamed from: k */
    public MappingTrackSelector.MappedTrackInfo f19057k;

    /* renamed from: l */
    public int f19058l;

    /* renamed from: m */
    public TrackGroupArray f19059m;

    /* renamed from: n */
    public boolean f19060n;
    @Nullable

    /* renamed from: o */
    public Comparator<TrackInfo> f19061o;
    @Nullable

    /* renamed from: p */
    public TrackSelectionListener f19062p;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView$ComponentListener */
    /* loaded from: classes.dex */
    public class ComponentListener implements View.OnClickListener {
        public ComponentListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.m26046a(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView$TrackInfo */
    /* loaded from: classes.dex */
    public static final class TrackInfo {

        /* renamed from: a */
        public final int f19063a;

        /* renamed from: b */
        public final int f19064b;

        /* renamed from: c */
        public final Format f19065c;

        public TrackInfo(int i, int i2, Format format) {
            this.f19063a = i;
            this.f19064b = i2;
            this.f19065c = format;
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.TrackSelectionView$TrackSelectionListener */
    /* loaded from: classes.dex */
    public interface TrackSelectionListener {
        /* renamed from: a */
        void m26037a(boolean z, List<DefaultTrackSelector.SelectionOverride> list);
    }

    public TrackSelectionView(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public final void m26043b() {
        this.f19060n = true;
        this.f19052f.clear();
    }

    /* renamed from: c */
    public final boolean m26040c() {
        return this.f19054h && this.f19059m.f16881b > 1;
    }

    /* renamed from: d */
    public final void m26039d() {
        this.f19049c.setChecked(this.f19060n);
        this.f19050d.setChecked(!this.f19060n && this.f19052f.size() == 0);
        for (int i = 0; i < this.f19056j.length; i++) {
            DefaultTrackSelector.SelectionOverride selectionOverride = this.f19052f.get(i);
            int i2 = 0;
            while (true) {
                CheckedTextView[][] checkedTextViewArr = this.f19056j;
                if (i2 < checkedTextViewArr[i].length) {
                    if (selectionOverride != null) {
                        Object tag = checkedTextViewArr[i][i2].getTag();
                        Assertions.m25717a(tag);
                        this.f19056j[i][i2].setChecked(selectionOverride.m26545a(((TrackInfo) tag).f19064b));
                    } else {
                        checkedTextViewArr[i][i2].setChecked(false);
                    }
                    i2++;
                }
            }
        }
    }

    /* renamed from: e */
    public final void m26038e() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.f19057k == null) {
            this.f19049c.setEnabled(false);
            this.f19050d.setEnabled(false);
            return;
        }
        this.f19049c.setEnabled(true);
        this.f19050d.setEnabled(true);
        this.f19059m = this.f19057k.m26519c(this.f19058l);
        this.f19056j = new CheckedTextView[this.f19059m.f16881b];
        boolean c = m26040c();
        int i = 0;
        while (true) {
            TrackGroupArray trackGroupArray = this.f19059m;
            if (i < trackGroupArray.f16881b) {
                TrackGroup a = trackGroupArray.m27960a(i);
                boolean a2 = m26047a(i);
                CheckedTextView[][] checkedTextViewArr = this.f19056j;
                int i2 = a.f16877a;
                checkedTextViewArr[i] = new CheckedTextView[i2];
                TrackInfo[] trackInfoArr = new TrackInfo[i2];
                for (int i3 = 0; i3 < a.f16877a; i3++) {
                    trackInfoArr[i3] = new TrackInfo(i, i3, a.m27966a(i3));
                }
                Comparator<TrackInfo> comparator = this.f19061o;
                if (comparator != null) {
                    Arrays.sort(trackInfoArr, comparator);
                }
                for (int i4 = 0; i4 < trackInfoArr.length; i4++) {
                    if (i4 == 0) {
                        addView(this.f19048b.inflate(C3120R.C3124layout.exo_list_divider, (ViewGroup) this, false));
                    }
                    CheckedTextView checkedTextView = (CheckedTextView) this.f19048b.inflate((a2 || c) ? 17367056 : 17367055, (ViewGroup) this, false);
                    checkedTextView.setBackgroundResource(this.f19047a);
                    checkedTextView.setText(this.f19055i.mo26049a(trackInfoArr[i4].f19065c));
                    checkedTextView.setTag(trackInfoArr[i4]);
                    if (this.f19057k.m26524a(this.f19058l, i, i4) == 4) {
                        checkedTextView.setFocusable(true);
                        checkedTextView.setOnClickListener(this.f19051e);
                    } else {
                        checkedTextView.setFocusable(false);
                        checkedTextView.setEnabled(false);
                    }
                    this.f19056j[i][i4] = checkedTextView;
                    addView(checkedTextView);
                }
                i++;
            } else {
                m26039d();
                return;
            }
        }
    }

    public boolean getIsDisabled() {
        return this.f19060n;
    }

    public List<DefaultTrackSelector.SelectionOverride> getOverrides() {
        ArrayList arrayList = new ArrayList(this.f19052f.size());
        for (int i = 0; i < this.f19052f.size(); i++) {
            arrayList.add(this.f19052f.valueAt(i));
        }
        return arrayList;
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.f19053g != z) {
            this.f19053g = z;
            m26038e();
        }
    }

    public void setAllowMultipleOverrides(boolean z) {
        if (this.f19054h != z) {
            this.f19054h = z;
            if (!z && this.f19052f.size() > 1) {
                for (int size = this.f19052f.size() - 1; size > 0; size--) {
                    this.f19052f.remove(size);
                }
            }
            m26038e();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.f19049c.setVisibility(z ? 0 : 8);
    }

    public void setTrackNameProvider(TrackNameProvider trackNameProvider) {
        Assertions.m25717a(trackNameProvider);
        this.f19055i = trackNameProvider;
        m26038e();
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m26046a(View view) {
        if (view == this.f19049c) {
            m26043b();
        } else if (view == this.f19050d) {
            m26048a();
        } else {
            m26042b(view);
        }
        m26039d();
        TrackSelectionListener trackSelectionListener = this.f19062p;
        if (trackSelectionListener != null) {
            trackSelectionListener.m26037a(getIsDisabled(), getOverrides());
        }
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        setOrientation(1);
        this.f19052f = new SparseArray<>();
        setSaveFromParentEnabled(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16843534});
        this.f19047a = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        this.f19048b = LayoutInflater.from(context);
        this.f19051e = new ComponentListener();
        this.f19055i = new DefaultTrackNameProvider(getResources());
        this.f19059m = TrackGroupArray.f16880a;
        this.f19049c = (CheckedTextView) this.f19048b.inflate(17367055, (ViewGroup) this, false);
        this.f19049c.setBackgroundResource(this.f19047a);
        this.f19049c.setText(C3120R.string.exo_track_selection_none);
        this.f19049c.setEnabled(false);
        this.f19049c.setFocusable(true);
        this.f19049c.setOnClickListener(this.f19051e);
        this.f19049c.setVisibility(8);
        addView(this.f19049c);
        addView(this.f19048b.inflate(C3120R.C3124layout.exo_list_divider, (ViewGroup) this, false));
        this.f19050d = (CheckedTextView) this.f19048b.inflate(17367055, (ViewGroup) this, false);
        this.f19050d.setBackgroundResource(this.f19047a);
        this.f19050d.setText(C3120R.string.exo_track_selection_auto);
        this.f19050d.setEnabled(false);
        this.f19050d.setFocusable(true);
        this.f19050d.setOnClickListener(this.f19051e);
        addView(this.f19050d);
    }

    /* renamed from: b */
    public final void m26042b(View view) {
        this.f19060n = false;
        Object tag = view.getTag();
        Assertions.m25717a(tag);
        TrackInfo trackInfo = (TrackInfo) tag;
        int i = trackInfo.f19063a;
        int i2 = trackInfo.f19064b;
        DefaultTrackSelector.SelectionOverride selectionOverride = this.f19052f.get(i);
        Assertions.m25717a(this.f19057k);
        if (selectionOverride == null) {
            if (!this.f19054h && this.f19052f.size() > 0) {
                this.f19052f.clear();
            }
            this.f19052f.put(i, new DefaultTrackSelector.SelectionOverride(i, i2));
            return;
        }
        int i3 = selectionOverride.f18528c;
        int[] iArr = selectionOverride.f18527b;
        boolean isChecked = ((CheckedTextView) view).isChecked();
        boolean a = m26047a(i);
        boolean z = a || m26040c();
        if (!isChecked || !z) {
            if (isChecked) {
                return;
            }
            if (a) {
                this.f19052f.put(i, new DefaultTrackSelector.SelectionOverride(i, m26044a(iArr, i2)));
            } else {
                this.f19052f.put(i, new DefaultTrackSelector.SelectionOverride(i, i2));
            }
        } else if (i3 == 1) {
            this.f19052f.remove(i);
        } else {
            this.f19052f.put(i, new DefaultTrackSelector.SelectionOverride(i, m26041b(iArr, i2)));
        }
    }

    /* renamed from: a */
    public final void m26048a() {
        this.f19060n = false;
        this.f19052f.clear();
    }

    /* renamed from: a */
    public final boolean m26047a(int i) {
        return this.f19053g && this.f19059m.m27960a(i).f16877a > 1 && this.f19057k.m26523a(this.f19058l, i, false) != 0;
    }

    /* renamed from: a */
    public static int[] m26044a(int[] iArr, int i) {
        int[] copyOf = Arrays.copyOf(iArr, iArr.length + 1);
        copyOf[copyOf.length - 1] = i;
        return copyOf;
    }

    /* renamed from: b */
    public static int[] m26041b(int[] iArr, int i) {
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
