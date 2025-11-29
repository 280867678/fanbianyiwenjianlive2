package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.umeng.commonsdk.proguard.TBinaryProtocol;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import tencent.p020a0.C0820f;
import tencent.p020a0.ConstraintLayoutStates;
import tencent.p020a0.ConstraintSet;
import tencent.p020a0.ConstraintsChangedListener;
import tencent.p736x.LinearSystem;
import tencent.p767y.ConstraintWidget;
import tencent.p767y.ConstraintWidgetContainer;
import tencent.p767y.Guideline;
import tencent.p767y.Helper;
import tencent.p767y.Optimizer;
import tencent.p798z.BasicMeasure;
import tv.danmaku.ijk.media.exo2.C7298R;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: a */
    public SparseArray<View> f686a = new SparseArray<>();

    /* renamed from: b */
    public ArrayList<ConstraintHelper> f687b = new ArrayList<>(4);

    /* renamed from: c */
    public ConstraintWidgetContainer f688c = new ConstraintWidgetContainer();

    /* renamed from: d */
    public int f689d = 0;

    /* renamed from: e */
    public int f690e = 0;

    /* renamed from: f */
    public int f691f = Integer.MAX_VALUE;

    /* renamed from: g */
    public int f692g = Integer.MAX_VALUE;

    /* renamed from: h */
    public boolean f693h = true;

    /* renamed from: i */
    public int f694i = 263;

    /* renamed from: j */
    public ConstraintSet f695j = null;

    /* renamed from: k */
    public ConstraintLayoutStates f696k = null;

    /* renamed from: l */
    public int f697l = -1;

    /* renamed from: m */
    public HashMap<String, Integer> f698m = new HashMap<>();

    /* renamed from: n */
    public int f699n = -1;

    /* renamed from: o */
    public int f700o = -1;

    /* renamed from: p */
    public SparseArray<ConstraintWidget> f701p = new SparseArray<>();

    /* renamed from: q */
    public C0104b f702q = new C0104b(this, this);

    /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$b */
    /* loaded from: classes.dex */
    public class C0104b implements BasicMeasure.AbstractC7115b {

        /* renamed from: a */
        public ConstraintLayout f768a;

        /* renamed from: b */
        public int f769b;

        /* renamed from: c */
        public int f770c;

        /* renamed from: d */
        public int f771d;

        /* renamed from: e */
        public int f772e;

        /* renamed from: f */
        public int f773f;

        /* renamed from: g */
        public int f774g;

        public C0104b(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
            this.f768a = constraintLayout2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:104:0x016a  */
        /* JADX WARN: Removed duplicated region for block: B:109:0x0175  */
        /* JADX WARN: Removed duplicated region for block: B:115:0x0188 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:124:0x01a1  */
        /* JADX WARN: Removed duplicated region for block: B:130:0x01c0  */
        /* JADX WARN: Removed duplicated region for block: B:131:0x01cb  */
        /* JADX WARN: Removed duplicated region for block: B:133:0x01d7  */
        /* JADX WARN: Removed duplicated region for block: B:134:0x01e1  */
        /* JADX WARN: Removed duplicated region for block: B:137:0x01ee  */
        /* JADX WARN: Removed duplicated region for block: B:138:0x01f3  */
        /* JADX WARN: Removed duplicated region for block: B:141:0x01f8  */
        /* JADX WARN: Removed duplicated region for block: B:144:0x0200  */
        /* JADX WARN: Removed duplicated region for block: B:145:0x0205  */
        /* JADX WARN: Removed duplicated region for block: B:148:0x020a  */
        /* JADX WARN: Removed duplicated region for block: B:151:0x0212 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:154:0x021d A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:157:0x0227 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:161:0x0230  */
        /* JADX WARN: Removed duplicated region for block: B:163:0x0236  */
        /* JADX WARN: Removed duplicated region for block: B:166:0x024c  */
        /* JADX WARN: Removed duplicated region for block: B:167:0x024e  */
        /* JADX WARN: Removed duplicated region for block: B:170:0x0254  */
        /* JADX WARN: Removed duplicated region for block: B:176:0x0263  */
        /* JADX WARN: Removed duplicated region for block: B:178:0x0266  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x013b  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x014d  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x014f  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x0152  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x0154  */
        /* JADX WARN: Removed duplicated region for block: B:95:0x0159 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:99:0x0161 A[ADDED_TO_REGION] */
        /* JADX WARN: Type inference failed for: r19v1 */
        /* JADX WARN: Type inference failed for: r19v2 */
        /* JADX WARN: Type inference failed for: r19v3 */
        /* JADX WARN: Type inference failed for: r9v14, types: [int[]] */
        @android.annotation.SuppressLint({"WrongCall"})
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m12366a(tencent.p767y.ConstraintWidget r21, tencent.p798z.BasicMeasure.C7114a r22) {
            /*
                Method dump skipped, instructions count: 633
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.C0104b.m12366a(tencent.y.d, tencent.z.b$a):void");
        }
    }

    public ConstraintLayout(Context context) {
        super(context);
        m12373h(null, 0, 0);
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int max2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return max2 > 0 ? max2 : max;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01e6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:147:0x0311 -> B:148:0x0312). Please submit an issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m12378b(boolean r22, android.view.View r23, tencent.p767y.ConstraintWidget r24, androidx.constraintlayout.widget.ConstraintLayout.C0102a r25, android.util.SparseArray<tencent.p767y.ConstraintWidget> r26) {
        /*
            Method dump skipped, instructions count: 891
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.m12378b(boolean, android.view.View, tencent.y.d, androidx.constraintlayout.widget.ConstraintLayout$a, android.util.SparseArray):void");
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0102a;
    }

    /* renamed from: d */
    public C0102a generateDefaultLayoutParams() {
        return new C0102a(-2, -2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.f687b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                this.f687b.get(i).mo12381p(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (!(childAt.getVisibility() == 8 || (tag = childAt.getTag()) == null || !(tag instanceof String))) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i3 = (int) ((parseInt / 1080.0f) * width);
                        int i4 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(TBinaryProtocol.f4197a);
                        float f = i3;
                        float f2 = i4;
                        float f3 = i3 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float parseInt4 = i4 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f3, f2, f3, parseInt4, paint);
                        canvas.drawLine(f3, parseInt4, f, parseInt4, paint);
                        canvas.drawLine(f, parseInt4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, parseInt4, paint);
                        canvas.drawLine(f, parseInt4, f3, f2, paint);
                    }
                }
            }
        }
    }

    /* renamed from: e */
    public Object m12376e(int i, Object obj) {
        if (i != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> hashMap = this.f698m;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return null;
        }
        return this.f698m.get(str);
    }

    /* renamed from: f */
    public View m12375f(int i) {
        return this.f686a.get(i);
    }

    @Override // android.view.View
    public void forceLayout() {
        this.f693h = true;
        this.f699n = -1;
        this.f700o = -1;
        super.forceLayout();
    }

    /* renamed from: g */
    public final ConstraintWidget m12374g(View view) {
        if (view == this) {
            return this.f688c;
        }
        if (view == null) {
            return null;
        }
        return ((C0102a) view.getLayoutParams()).f752l0;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0102a(getContext(), attributeSet);
    }

    public int getMaxHeight() {
        return this.f692g;
    }

    public int getMaxWidth() {
        return this.f691f;
    }

    public int getMinHeight() {
        return this.f690e;
    }

    public int getMinWidth() {
        return this.f689d;
    }

    public int getOptimizationLevel() {
        return this.f688c.f25745O0;
    }

    /* renamed from: h */
    public final void m12373h(AttributeSet attributeSet, int i, int i2) {
        ConstraintWidgetContainer eVar = this.f688c;
        eVar.f25682c0 = this;
        eVar.m1142Q(this.f702q);
        this.f686a.put(getId(), this);
        this.f695j = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0820f.f5256b, i, i2);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = obtainStyledAttributes.getIndex(i3);
                if (index == 9) {
                    this.f689d = obtainStyledAttributes.getDimensionPixelOffset(index, this.f689d);
                } else if (index == 10) {
                    this.f690e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f690e);
                } else if (index == 7) {
                    this.f691f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f691f);
                } else if (index == 8) {
                    this.f692g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f692g);
                } else if (index == 89) {
                    this.f694i = obtainStyledAttributes.getInt(index, this.f694i);
                } else if (index == 38) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            mo12371l(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f696k = null;
                        }
                    }
                } else if (index == 18) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        ConstraintSet cVar = new ConstraintSet();
                        this.f695j = cVar;
                        cVar.m9941h(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f695j = null;
                    }
                    this.f697l = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f688c.m1141R(this.f694i);
    }

    /* renamed from: k */
    public boolean m12372k() {
        return ((getContext().getApplicationInfo().flags & 4194304) != 0) && 1 == getLayoutDirection();
    }

    /* renamed from: l */
    public void mo12371l(int i) {
        this.f696k = new ConstraintLayoutStates(getContext(), this, i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            C0102a aVar = (C0102a) childAt.getLayoutParams();
            ConstraintWidget dVar = aVar.f752l0;
            if ((childAt.getVisibility() != 8 || aVar.f727Y || aVar.f728Z || isInEditMode) && !aVar.f730a0) {
                int u = dVar.m1152u();
                int v = dVar.m1151v();
                int t = dVar.m1153t() + u;
                int n = dVar.m1159n() + v;
                childAt.layout(u, v, t, n);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(u, v, t, n);
                }
            }
        }
        int size = this.f687b.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.f687b.get(i6).mo12364n(this);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        boolean z;
        String str;
        int h;
        ConstraintWidget dVar;
        this.f688c.f25737G0 = m12372k();
        if (this.f693h) {
            this.f693h = false;
            int childCount = getChildCount();
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    z = false;
                    break;
                } else if (getChildAt(i3).isLayoutRequested()) {
                    z = true;
                    break;
                } else {
                    i3++;
                }
            }
            if (z) {
                boolean isInEditMode = isInEditMode();
                int childCount2 = getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    ConstraintWidget g = m12374g(getChildAt(i4));
                    if (g != null) {
                        g.mo1116z();
                    }
                }
                if (isInEditMode) {
                    for (int i5 = 0; i5 < childCount2; i5++) {
                        View childAt = getChildAt(i5);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            m12368r(0, resourceName, Integer.valueOf(childAt.getId()));
                            int indexOf = resourceName.indexOf(47);
                            if (indexOf != -1) {
                                resourceName = resourceName.substring(indexOf + 1);
                            }
                            int id = childAt.getId();
                            if (id == 0) {
                                dVar = this.f688c;
                            } else {
                                View view = this.f686a.get(id);
                                if (view == null && (view = findViewById(id)) != null && view != this && view.getParent() == this) {
                                    onViewAdded(view);
                                }
                                if (view == this) {
                                    dVar = this.f688c;
                                } else {
                                    dVar = view == null ? null : ((C0102a) view.getLayoutParams()).f752l0;
                                }
                            }
                            dVar.f25688f0 = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (this.f697l != -1) {
                    for (int i6 = 0; i6 < childCount2; i6++) {
                        View childAt2 = getChildAt(i6);
                        if (childAt2.getId() == this.f697l && (childAt2 instanceof Constraints)) {
                            this.f695j = ((Constraints) childAt2).getConstraintSet();
                        }
                    }
                }
                ConstraintSet cVar = this.f695j;
                if (cVar != null) {
                    cVar.m9946c(this, true);
                }
                this.f688c.f25809C0.clear();
                int size = this.f687b.size();
                if (size > 0) {
                    for (int i7 = 0; i7 < size; i7++) {
                        ConstraintHelper constraintHelper = this.f687b.get(i7);
                        if (constraintHelper.isInEditMode()) {
                            constraintHelper.setIds(constraintHelper.f683e);
                        }
                        Helper hVar = constraintHelper.f682d;
                        if (hVar != null) {
                            hVar.mo1125c();
                            for (int i8 = 0; i8 < constraintHelper.f680b; i8++) {
                                int i9 = constraintHelper.f679a[i8];
                                View f = m12375f(i9);
                                if (f == null && (h = constraintHelper.m12387h(this, (str = constraintHelper.f685g.get(Integer.valueOf(i9))))) != 0) {
                                    constraintHelper.f679a[i8] = h;
                                    constraintHelper.f685g.put(Integer.valueOf(h), str);
                                    f = m12375f(h);
                                }
                                if (f != null) {
                                    constraintHelper.f682d.mo1126a(m12374g(f));
                                }
                            }
                            constraintHelper.f682d.mo1120b(this.f688c);
                        }
                    }
                }
                for (int i10 = 0; i10 < childCount2; i10++) {
                    View childAt3 = getChildAt(i10);
                    if (childAt3 instanceof Placeholder) {
                        Placeholder placeholder = (Placeholder) childAt3;
                        if (placeholder.f789a == -1 && !placeholder.isInEditMode()) {
                            placeholder.setVisibility(placeholder.f791c);
                        }
                        View findViewById = findViewById(placeholder.f789a);
                        placeholder.f790b = findViewById;
                        if (findViewById != null) {
                            ((C0102a) findViewById.getLayoutParams()).f730a0 = true;
                            placeholder.f790b.setVisibility(0);
                            placeholder.setVisibility(0);
                        }
                    }
                }
                this.f701p.clear();
                this.f701p.put(0, this.f688c);
                this.f701p.put(getId(), this.f688c);
                for (int i11 = 0; i11 < childCount2; i11++) {
                    View childAt4 = getChildAt(i11);
                    this.f701p.put(childAt4.getId(), m12374g(childAt4));
                }
                for (int i12 = 0; i12 < childCount2; i12++) {
                    View childAt5 = getChildAt(i12);
                    ConstraintWidget g2 = m12374g(childAt5);
                    if (g2 != null) {
                        C0102a aVar = (C0102a) childAt5.getLayoutParams();
                        this.f688c.m1117a(g2);
                        m12378b(isInEditMode, childAt5, g2, aVar, this.f701p);
                    }
                }
            }
            if (z) {
                this.f688c.m1140S();
            }
        }
        m12369q(this.f688c, this.f694i, i, i2);
        int t = this.f688c.m1153t();
        int n = this.f688c.m1159n();
        ConstraintWidgetContainer eVar = this.f688c;
        m12370p(i, i2, t, n, eVar.f25746P0, eVar.f25747Q0);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        ConstraintWidget g = m12374g(view);
        if ((view instanceof Guideline) && !(g instanceof Guideline)) {
            C0102a aVar = (C0102a) view.getLayoutParams();
            Guideline gVar = new Guideline();
            aVar.f752l0 = gVar;
            aVar.f727Y = true;
            gVar.m1130L(aVar.f720R);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.m12379r();
            ((C0102a) view.getLayoutParams()).f728Z = true;
            if (!this.f687b.contains(constraintHelper)) {
                this.f687b.add(constraintHelper);
            }
        }
        this.f686a.put(view.getId(), view);
        this.f693h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f686a.remove(view.getId());
        ConstraintWidget g = m12374g(view);
        this.f688c.f25809C0.remove(g);
        g.f25663M = null;
        this.f687b.remove(view);
        this.f693h = true;
    }

    /* renamed from: p */
    public void m12370p(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        C0104b bVar = this.f702q;
        int i5 = bVar.f772e;
        int resolveSizeAndState = ViewGroup.resolveSizeAndState(i3 + bVar.f771d, i, 0);
        int min = Math.min(this.f691f, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.f692g, ViewGroup.resolveSizeAndState(i4 + i5, i2, 0) & 16777215);
        if (z) {
            min |= 16777216;
        }
        if (z2) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
        this.f699n = min;
        this.f700o = min2;
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01cb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d5  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m12369q(tencent.p767y.ConstraintWidgetContainer r27, int r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 1827
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.m12369q(tencent.y.e, int, int, int):void");
    }

    /* renamed from: r */
    public void m12368r(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f698m == null) {
                this.f698m = new HashMap<>();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.f698m.put(str, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f693h = true;
        this.f699n = -1;
        this.f700o = -1;
        super.requestLayout();
    }

    public void setConstraintSet(ConstraintSet cVar) {
        this.f695j = cVar;
    }

    @Override // android.view.View
    public void setId(int i) {
        this.f686a.remove(getId());
        super.setId(i);
        this.f686a.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i != this.f692g) {
            this.f692g = i;
            requestLayout();
        }
    }

    public void setMaxWidth(int i) {
        if (i != this.f691f) {
            this.f691f = i;
            requestLayout();
        }
    }

    public void setMinHeight(int i) {
        if (i != this.f690e) {
            this.f690e = i;
            requestLayout();
        }
    }

    public void setMinWidth(int i) {
        if (i != this.f689d) {
            this.f689d = i;
            requestLayout();
        }
    }

    public void setOnConstraintsChanged(ConstraintsChangedListener dVar) {
        ConstraintLayoutStates bVar = this.f696k;
        if (bVar != null) {
            Objects.requireNonNull(bVar);
        }
    }

    public void setOptimizationLevel(int i) {
        this.f694i = i;
        this.f688c.f25745O0 = i;
        LinearSystem.f24031p = Optimizer.m1123a(i, 256);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0102a(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m12373h(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m12373h(attributeSet, i, 0);
    }

    /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$a */
    /* loaded from: classes.dex */
    public static class C0102a extends ViewGroup.MarginLayoutParams {

        /* renamed from: A */
        public float f703A;

        /* renamed from: B */
        public String f704B;

        /* renamed from: C */
        public int f705C;

        /* renamed from: D */
        public float f706D;

        /* renamed from: E */
        public float f707E;

        /* renamed from: F */
        public int f708F;

        /* renamed from: G */
        public int f709G;

        /* renamed from: H */
        public int f710H;

        /* renamed from: I */
        public int f711I;

        /* renamed from: J */
        public int f712J;

        /* renamed from: K */
        public int f713K;

        /* renamed from: L */
        public int f714L;

        /* renamed from: M */
        public int f715M;

        /* renamed from: N */
        public float f716N;

        /* renamed from: O */
        public float f717O;

        /* renamed from: P */
        public int f718P;

        /* renamed from: Q */
        public int f719Q;

        /* renamed from: R */
        public int f720R;

        /* renamed from: S */
        public boolean f721S;

        /* renamed from: T */
        public boolean f722T;

        /* renamed from: U */
        public String f723U;

        /* renamed from: V */
        public boolean f724V;

        /* renamed from: W */
        public boolean f725W;

        /* renamed from: X */
        public boolean f726X;

        /* renamed from: Y */
        public boolean f727Y;

        /* renamed from: Z */
        public boolean f728Z;

        /* renamed from: a */
        public int f729a;

        /* renamed from: a0 */
        public boolean f730a0;

        /* renamed from: b */
        public int f731b;

        /* renamed from: b0 */
        public int f732b0;

        /* renamed from: c */
        public float f733c;

        /* renamed from: c0 */
        public int f734c0;

        /* renamed from: d */
        public int f735d;

        /* renamed from: d0 */
        public int f736d0;

        /* renamed from: e */
        public int f737e;

        /* renamed from: e0 */
        public int f738e0;

        /* renamed from: f */
        public int f739f;

        /* renamed from: f0 */
        public int f740f0;

        /* renamed from: g */
        public int f741g;

        /* renamed from: g0 */
        public int f742g0;

        /* renamed from: h */
        public int f743h;

        /* renamed from: h0 */
        public float f744h0;

        /* renamed from: i */
        public int f745i;

        /* renamed from: i0 */
        public int f746i0;

        /* renamed from: j */
        public int f747j;

        /* renamed from: j0 */
        public int f748j0;

        /* renamed from: k */
        public int f749k;

        /* renamed from: k0 */
        public float f750k0;

        /* renamed from: l */
        public int f751l;

        /* renamed from: l0 */
        public ConstraintWidget f752l0;

        /* renamed from: m */
        public int f753m;

        /* renamed from: n */
        public int f754n;

        /* renamed from: o */
        public float f755o;

        /* renamed from: p */
        public int f756p;

        /* renamed from: q */
        public int f757q;

        /* renamed from: r */
        public int f758r;

        /* renamed from: s */
        public int f759s;

        /* renamed from: t */
        public int f760t;

        /* renamed from: u */
        public int f761u;

        /* renamed from: v */
        public int f762v;

        /* renamed from: w */
        public int f763w;

        /* renamed from: x */
        public int f764x;

        /* renamed from: y */
        public int f765y;

        /* renamed from: z */
        public float f766z;

        /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$a$a */
        /* loaded from: classes.dex */
        public static class C0103a {

            /* renamed from: a */
            public static final SparseIntArray f767a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f767a = sparseIntArray;
                sparseIntArray.append(63, 8);
                sparseIntArray.append(64, 9);
                sparseIntArray.append(66, 10);
                sparseIntArray.append(67, 11);
                sparseIntArray.append(73, 12);
                sparseIntArray.append(72, 13);
                sparseIntArray.append(45, 14);
                sparseIntArray.append(44, 15);
                sparseIntArray.append(42, 16);
                sparseIntArray.append(46, 2);
                sparseIntArray.append(48, 3);
                sparseIntArray.append(47, 4);
                sparseIntArray.append(81, 49);
                sparseIntArray.append(82, 50);
                sparseIntArray.append(52, 5);
                sparseIntArray.append(53, 6);
                sparseIntArray.append(54, 7);
                sparseIntArray.append(0, 1);
                sparseIntArray.append(68, 17);
                sparseIntArray.append(69, 18);
                sparseIntArray.append(51, 19);
                sparseIntArray.append(50, 20);
                sparseIntArray.append(85, 21);
                sparseIntArray.append(88, 22);
                sparseIntArray.append(86, 23);
                sparseIntArray.append(83, 24);
                sparseIntArray.append(87, 25);
                sparseIntArray.append(84, 26);
                sparseIntArray.append(59, 29);
                sparseIntArray.append(74, 30);
                sparseIntArray.append(49, 44);
                sparseIntArray.append(61, 45);
                sparseIntArray.append(76, 46);
                sparseIntArray.append(60, 47);
                sparseIntArray.append(75, 48);
                sparseIntArray.append(40, 27);
                sparseIntArray.append(39, 28);
                sparseIntArray.append(77, 31);
                sparseIntArray.append(55, 32);
                sparseIntArray.append(79, 33);
                sparseIntArray.append(78, 34);
                sparseIntArray.append(80, 35);
                sparseIntArray.append(57, 36);
                sparseIntArray.append(56, 37);
                sparseIntArray.append(58, 38);
                sparseIntArray.append(62, 39);
                sparseIntArray.append(71, 40);
                sparseIntArray.append(65, 41);
                sparseIntArray.append(43, 42);
                sparseIntArray.append(41, 43);
                sparseIntArray.append(70, 51);
            }
        }

        public C0102a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            int i;
            this.f729a = -1;
            this.f731b = -1;
            this.f733c = -1.0f;
            this.f735d = -1;
            this.f737e = -1;
            this.f739f = -1;
            this.f741g = -1;
            this.f743h = -1;
            this.f745i = -1;
            this.f747j = -1;
            this.f749k = -1;
            this.f751l = -1;
            this.f753m = -1;
            this.f754n = 0;
            this.f755o = 0.0f;
            this.f756p = -1;
            this.f757q = -1;
            this.f758r = -1;
            this.f759s = -1;
            this.f760t = -1;
            this.f761u = -1;
            this.f762v = -1;
            this.f763w = -1;
            this.f764x = -1;
            this.f765y = -1;
            this.f766z = 0.5f;
            this.f703A = 0.5f;
            this.f704B = null;
            this.f705C = 1;
            this.f706D = -1.0f;
            this.f707E = -1.0f;
            this.f708F = 0;
            this.f709G = 0;
            this.f710H = 0;
            this.f711I = 0;
            this.f712J = 0;
            this.f713K = 0;
            this.f714L = 0;
            this.f715M = 0;
            this.f716N = 1.0f;
            this.f717O = 1.0f;
            this.f718P = -1;
            this.f719Q = -1;
            this.f720R = -1;
            this.f721S = false;
            this.f722T = false;
            this.f723U = null;
            this.f724V = true;
            this.f725W = true;
            this.f726X = false;
            this.f727Y = false;
            this.f728Z = false;
            this.f730a0 = false;
            this.f732b0 = -1;
            this.f734c0 = -1;
            this.f736d0 = -1;
            this.f738e0 = -1;
            this.f740f0 = -1;
            this.f742g0 = -1;
            this.f744h0 = 0.5f;
            this.f752l0 = new ConstraintWidget();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0820f.f5256b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                int i3 = C0103a.f767a.get(index);
                switch (i3) {
                    case 1:
                        this.f720R = obtainStyledAttributes.getInt(index, this.f720R);
                        break;
                    case 2:
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f753m);
                        this.f753m = resourceId;
                        if (resourceId == -1) {
                            this.f753m = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.f754n = obtainStyledAttributes.getDimensionPixelSize(index, this.f754n);
                        break;
                    case 4:
                        float f = obtainStyledAttributes.getFloat(index, this.f755o) % 360.0f;
                        this.f755o = f;
                        if (f < 0.0f) {
                            this.f755o = (360.0f - f) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.f729a = obtainStyledAttributes.getDimensionPixelOffset(index, this.f729a);
                        break;
                    case 6:
                        this.f731b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f731b);
                        break;
                    case 7:
                        this.f733c = obtainStyledAttributes.getFloat(index, this.f733c);
                        break;
                    case 8:
                        int resourceId2 = obtainStyledAttributes.getResourceId(index, this.f735d);
                        this.f735d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f735d = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        int resourceId3 = obtainStyledAttributes.getResourceId(index, this.f737e);
                        this.f737e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f737e = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        int resourceId4 = obtainStyledAttributes.getResourceId(index, this.f739f);
                        this.f739f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f739f = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        int resourceId5 = obtainStyledAttributes.getResourceId(index, this.f741g);
                        this.f741g = resourceId5;
                        if (resourceId5 == -1) {
                            this.f741g = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        int resourceId6 = obtainStyledAttributes.getResourceId(index, this.f743h);
                        this.f743h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f743h = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        int resourceId7 = obtainStyledAttributes.getResourceId(index, this.f745i);
                        this.f745i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f745i = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        int resourceId8 = obtainStyledAttributes.getResourceId(index, this.f747j);
                        this.f747j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f747j = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        int resourceId9 = obtainStyledAttributes.getResourceId(index, this.f749k);
                        this.f749k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f749k = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        int resourceId10 = obtainStyledAttributes.getResourceId(index, this.f751l);
                        this.f751l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f751l = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        int resourceId11 = obtainStyledAttributes.getResourceId(index, this.f756p);
                        this.f756p = resourceId11;
                        if (resourceId11 == -1) {
                            this.f756p = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        int resourceId12 = obtainStyledAttributes.getResourceId(index, this.f757q);
                        this.f757q = resourceId12;
                        if (resourceId12 == -1) {
                            this.f757q = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        int resourceId13 = obtainStyledAttributes.getResourceId(index, this.f758r);
                        this.f758r = resourceId13;
                        if (resourceId13 == -1) {
                            this.f758r = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        int resourceId14 = obtainStyledAttributes.getResourceId(index, this.f759s);
                        this.f759s = resourceId14;
                        if (resourceId14 == -1) {
                            this.f759s = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.f760t = obtainStyledAttributes.getDimensionPixelSize(index, this.f760t);
                        break;
                    case 22:
                        this.f761u = obtainStyledAttributes.getDimensionPixelSize(index, this.f761u);
                        break;
                    case 23:
                        this.f762v = obtainStyledAttributes.getDimensionPixelSize(index, this.f762v);
                        break;
                    case 24:
                        this.f763w = obtainStyledAttributes.getDimensionPixelSize(index, this.f763w);
                        break;
                    case 25:
                        this.f764x = obtainStyledAttributes.getDimensionPixelSize(index, this.f764x);
                        break;
                    case 26:
                        this.f765y = obtainStyledAttributes.getDimensionPixelSize(index, this.f765y);
                        break;
                    case 27:
                        this.f721S = obtainStyledAttributes.getBoolean(index, this.f721S);
                        break;
                    case 28:
                        this.f722T = obtainStyledAttributes.getBoolean(index, this.f722T);
                        break;
                    case 29:
                        this.f766z = obtainStyledAttributes.getFloat(index, this.f766z);
                        break;
                    case 30:
                        this.f703A = obtainStyledAttributes.getFloat(index, this.f703A);
                        break;
                    case 31:
                        int i4 = obtainStyledAttributes.getInt(index, 0);
                        this.f710H = i4;
                        if (i4 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        int i5 = obtainStyledAttributes.getInt(index, 0);
                        this.f711I = i5;
                        if (i5 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case C7298R.styleable.StyledPlayerView_unplayed_color /* 33 */:
                        try {
                            this.f712J = obtainStyledAttributes.getDimensionPixelSize(index, this.f712J);
                            break;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.f712J) == -2) {
                                this.f712J = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case C7298R.styleable.StyledPlayerView_use_artwork /* 34 */:
                        try {
                            this.f714L = obtainStyledAttributes.getDimensionPixelSize(index, this.f714L);
                            break;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.f714L) == -2) {
                                this.f714L = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case C7298R.styleable.StyledPlayerView_use_controller /* 35 */:
                        this.f716N = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f716N));
                        this.f710H = 2;
                        break;
                    case 36:
                        try {
                            this.f713K = obtainStyledAttributes.getDimensionPixelSize(index, this.f713K);
                            break;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.f713K) == -2) {
                                this.f713K = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.f715M = obtainStyledAttributes.getDimensionPixelSize(index, this.f715M);
                            break;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.f715M) == -2) {
                                this.f715M = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 38:
                        this.f717O = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f717O));
                        this.f711I = 2;
                        break;
                    default:
                        switch (i3) {
                            case IjkMediaMeta.FF_PROFILE_H264_CAVLC_444 /* 44 */:
                                String string = obtainStyledAttributes.getString(index);
                                this.f704B = string;
                                this.f705C = -1;
                                if (string == null) {
                                    break;
                                } else {
                                    int length = string.length();
                                    int indexOf = this.f704B.indexOf(44);
                                    if (indexOf <= 0 || indexOf >= length - 1) {
                                        i = 0;
                                    } else {
                                        String substring = this.f704B.substring(0, indexOf);
                                        if (substring.equalsIgnoreCase("W")) {
                                            this.f705C = 0;
                                        } else if (substring.equalsIgnoreCase("H")) {
                                            this.f705C = 1;
                                        }
                                        i = indexOf + 1;
                                    }
                                    int indexOf2 = this.f704B.indexOf(58);
                                    if (indexOf2 >= 0 && indexOf2 < length - 1) {
                                        String substring2 = this.f704B.substring(i, indexOf2);
                                        String substring3 = this.f704B.substring(indexOf2 + 1);
                                        if (substring2.length() > 0 && substring3.length() > 0) {
                                            try {
                                                float parseFloat = Float.parseFloat(substring2);
                                                float parseFloat2 = Float.parseFloat(substring3);
                                                if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                                                    if (this.f705C == 1) {
                                                        Math.abs(parseFloat2 / parseFloat);
                                                        break;
                                                    } else {
                                                        Math.abs(parseFloat / parseFloat2);
                                                        break;
                                                    }
                                                }
                                            } catch (NumberFormatException unused5) {
                                                break;
                                            }
                                        }
                                    } else {
                                        String substring4 = this.f704B.substring(i);
                                        if (substring4.length() <= 0) {
                                            break;
                                        } else {
                                            Float.parseFloat(substring4);
                                            continue;
                                        }
                                    }
                                }
                                break;
                            case 45:
                                this.f706D = obtainStyledAttributes.getFloat(index, this.f706D);
                                continue;
                            case 46:
                                this.f707E = obtainStyledAttributes.getFloat(index, this.f707E);
                                continue;
                            case 47:
                                this.f708F = obtainStyledAttributes.getInt(index, 0);
                                continue;
                            case 48:
                                this.f709G = obtainStyledAttributes.getInt(index, 0);
                                continue;
                            case 49:
                                this.f718P = obtainStyledAttributes.getDimensionPixelOffset(index, this.f718P);
                                continue;
                            case 50:
                                this.f719Q = obtainStyledAttributes.getDimensionPixelOffset(index, this.f719Q);
                                continue;
                            case 51:
                                this.f723U = obtainStyledAttributes.getString(index);
                                continue;
                        }
                }
            }
            obtainStyledAttributes.recycle();
            m12367a();
        }

        /* renamed from: a */
        public void m12367a() {
            this.f727Y = false;
            this.f724V = true;
            this.f725W = true;
            int i = ((ViewGroup.MarginLayoutParams) this).width;
            if (i == -2 && this.f721S) {
                this.f724V = false;
                if (this.f710H == 0) {
                    this.f710H = 1;
                }
            }
            int i2 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i2 == -2 && this.f722T) {
                this.f725W = false;
                if (this.f711I == 0) {
                    this.f711I = 1;
                }
            }
            if (i == 0 || i == -1) {
                this.f724V = false;
                if (i == 0 && this.f710H == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f721S = true;
                }
            }
            if (i2 == 0 || i2 == -1) {
                this.f725W = false;
                if (i2 == 0 && this.f711I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f722T = true;
                }
            }
            if (this.f733c != -1.0f || this.f729a != -1 || this.f731b != -1) {
                this.f727Y = true;
                this.f724V = true;
                this.f725W = true;
                if (!(this.f752l0 instanceof Guideline)) {
                    this.f752l0 = new Guideline();
                }
                ((Guideline) this.f752l0).m1130L(this.f720R);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @android.annotation.TargetApi(17)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void resolveLayoutDirection(int r10) {
            /*
                Method dump skipped, instructions count: 257
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.C0102a.resolveLayoutDirection(int):void");
        }

        public C0102a(int i, int i2) {
            super(i, i2);
            this.f729a = -1;
            this.f731b = -1;
            this.f733c = -1.0f;
            this.f735d = -1;
            this.f737e = -1;
            this.f739f = -1;
            this.f741g = -1;
            this.f743h = -1;
            this.f745i = -1;
            this.f747j = -1;
            this.f749k = -1;
            this.f751l = -1;
            this.f753m = -1;
            this.f754n = 0;
            this.f755o = 0.0f;
            this.f756p = -1;
            this.f757q = -1;
            this.f758r = -1;
            this.f759s = -1;
            this.f760t = -1;
            this.f761u = -1;
            this.f762v = -1;
            this.f763w = -1;
            this.f764x = -1;
            this.f765y = -1;
            this.f766z = 0.5f;
            this.f703A = 0.5f;
            this.f704B = null;
            this.f705C = 1;
            this.f706D = -1.0f;
            this.f707E = -1.0f;
            this.f708F = 0;
            this.f709G = 0;
            this.f710H = 0;
            this.f711I = 0;
            this.f712J = 0;
            this.f713K = 0;
            this.f714L = 0;
            this.f715M = 0;
            this.f716N = 1.0f;
            this.f717O = 1.0f;
            this.f718P = -1;
            this.f719Q = -1;
            this.f720R = -1;
            this.f721S = false;
            this.f722T = false;
            this.f723U = null;
            this.f724V = true;
            this.f725W = true;
            this.f726X = false;
            this.f727Y = false;
            this.f728Z = false;
            this.f730a0 = false;
            this.f732b0 = -1;
            this.f734c0 = -1;
            this.f736d0 = -1;
            this.f738e0 = -1;
            this.f740f0 = -1;
            this.f742g0 = -1;
            this.f744h0 = 0.5f;
            this.f752l0 = new ConstraintWidget();
        }

        public C0102a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f729a = -1;
            this.f731b = -1;
            this.f733c = -1.0f;
            this.f735d = -1;
            this.f737e = -1;
            this.f739f = -1;
            this.f741g = -1;
            this.f743h = -1;
            this.f745i = -1;
            this.f747j = -1;
            this.f749k = -1;
            this.f751l = -1;
            this.f753m = -1;
            this.f754n = 0;
            this.f755o = 0.0f;
            this.f756p = -1;
            this.f757q = -1;
            this.f758r = -1;
            this.f759s = -1;
            this.f760t = -1;
            this.f761u = -1;
            this.f762v = -1;
            this.f763w = -1;
            this.f764x = -1;
            this.f765y = -1;
            this.f766z = 0.5f;
            this.f703A = 0.5f;
            this.f704B = null;
            this.f705C = 1;
            this.f706D = -1.0f;
            this.f707E = -1.0f;
            this.f708F = 0;
            this.f709G = 0;
            this.f710H = 0;
            this.f711I = 0;
            this.f712J = 0;
            this.f713K = 0;
            this.f714L = 0;
            this.f715M = 0;
            this.f716N = 1.0f;
            this.f717O = 1.0f;
            this.f718P = -1;
            this.f719Q = -1;
            this.f720R = -1;
            this.f721S = false;
            this.f722T = false;
            this.f723U = null;
            this.f724V = true;
            this.f725W = true;
            this.f726X = false;
            this.f727Y = false;
            this.f728Z = false;
            this.f730a0 = false;
            this.f732b0 = -1;
            this.f734c0 = -1;
            this.f736d0 = -1;
            this.f738e0 = -1;
            this.f740f0 = -1;
            this.f742g0 = -1;
            this.f744h0 = 0.5f;
            this.f752l0 = new ConstraintWidget();
        }
    }
}
