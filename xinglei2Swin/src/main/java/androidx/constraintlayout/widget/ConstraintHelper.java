package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewParent;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Helper;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.widget.ConstraintSet.Constraint;
import java.util.Arrays;
import java.util.HashMap;

public abstract class ConstraintHelper extends View {
    protected int mCount;
    protected Helper mHelperWidget;
    protected int[] mIds;
    private HashMap<Integer, String> mMap;
    protected String mReferenceIds;
    protected boolean mUseViewMeasure;
    private View[] mViews;
    protected Context myContext;

    private int findId(androidx.constraintlayout.widget.ConstraintLayout r1, java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: androidx.constraintlayout.widget.ConstraintHelper.findId(androidx.constraintlayout.widget.ConstraintLayout, java.lang.String):int
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = 0;
        if (r9 == 0) goto L_0x0038;
        if (r8 != 0) goto L_0x0006;
        goto L_0x0038;
        r1 = r7.getResources();
        if (r1 != 0) goto L_0x000d;
        return r0;
        r2 = r8.getChildCount();
        r3 = 0;
        if (r3 >= r2) goto L_0x0038;
        r4 = r8.getChildAt(r3);
        r5 = r4.getId();
        r6 = -1;
        if (r5 == r6) goto L_0x0035;
        r5 = 0;
        r6 = r4.getId();
        r5 = r1.getResourceEntryName(r6);
        goto L_0x002a;
        r5 = r9.equals(r5);
        if (r5 == 0) goto L_0x0035;
        r8 = r4.getId();
        return r8;
        r3 = r3 + 1;
        goto L_0x0012;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintHelper.findId(androidx.constraintlayout.widget.ConstraintLayout, java.lang.String):int");
    }

    public void onDraw(Canvas canvas) {
    }

    public void resolveRtl(ConstraintWidget constraintWidget, boolean z) {
    }

    public void updatePostConstraints(ConstraintLayout constraintLayout) {
    }

    public void updatePostLayout(ConstraintLayout constraintLayout) {
    }

    public void updatePostMeasure(ConstraintLayout constraintLayout) {
    }

    public void updatePreDraw(ConstraintLayout constraintLayout) {
    }

    public ConstraintHelper(Context context) {
        super(context);
        this.mIds = new int[32];
        this.mUseViewMeasure = false;
        this.mViews = null;
        this.mMap = new HashMap();
        this.myContext = context;
        init(null);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIds = new int[32];
        this.mUseViewMeasure = false;
        this.mViews = null;
        this.mMap = new HashMap();
        this.myContext = context;
        init(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIds = new int[32];
        this.mUseViewMeasure = false;
        this.mViews = 0;
        this.mMap = new HashMap();
        this.myContext = context;
        init(attributeSet);
    }

    protected void init(AttributeSet attributeSet) {
        if (attributeSet != null) {
            attributeSet = getContext().obtainStyledAttributes(attributeSet, R.styleable.ConstraintLayout_Layout);
            int indexCount = attributeSet.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = attributeSet.getIndex(i);
                if (index == R.styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
                    this.mReferenceIds = attributeSet.getString(index);
                    setIds(this.mReferenceIds);
                }
            }
        }
    }

    public void addView(View view) {
        String str = "ConstraintHelper";
        if (view.getId() == -1) {
            Log.e(str, "Views added to a ConstraintHelper need to have an id");
        } else if (view.getParent() == null) {
            Log.e(str, "Views added to a ConstraintHelper need to have a parent");
        } else {
            this.mReferenceIds = null;
            addRscID(view.getId());
            requestLayout();
        }
    }

    public void removeView(View view) {
        view = view.getId();
        if (view != -1) {
            this.mReferenceIds = null;
            int i = 0;
            while (i < this.mCount) {
                if (this.mIds[i] == view) {
                    while (true) {
                        view = this.mCount;
                        if (i >= view - 1) {
                            break;
                        }
                        view = this.mIds;
                        int i2 = i + 1;
                        view[i] = view[i2];
                        i = i2;
                    }
                    this.mIds[view - 1] = 0;
                    this.mCount = view - 1;
                    requestLayout();
                }
                i++;
            }
            requestLayout();
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.mIds, this.mCount);
    }

    public void setReferencedIds(int[] iArr) {
        this.mReferenceIds = null;
        int i = 0;
        this.mCount = 0;
        while (i < iArr.length) {
            addRscID(iArr[i]);
            i++;
        }
    }

    private void addRscID(int i) {
        int i2 = this.mCount + 1;
        int[] iArr = this.mIds;
        if (i2 > iArr.length) {
            this.mIds = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.mIds;
        int i3 = this.mCount;
        iArr2[i3] = i;
        this.mCount = i3 + 1;
    }

    protected void onMeasure(int i, int i2) {
        if (this.mUseViewMeasure) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void validateParams() {
        if (this.mHelperWidget != null) {
            LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ((ConstraintLayout.LayoutParams) layoutParams).widget = (ConstraintWidget) this.mHelperWidget;
            }
        }
    }

    private void addID(String str) {
        if (str != null) {
            if (str.length() != 0) {
                if (this.myContext != null) {
                    str = str.trim();
                    ConstraintLayout constraintLayout = null;
                    if (getParent() instanceof ConstraintLayout) {
                        constraintLayout = (ConstraintLayout) getParent();
                    }
                    int i = 0;
                    if (isInEditMode() && constraintLayout != null) {
                        Object designInformation = constraintLayout.getDesignInformation(0, str);
                        if (designInformation != null && (designInformation instanceof Integer)) {
                            i = ((Integer) designInformation).intValue();
                        }
                    }
                    if (i == 0 && constraintLayout != null) {
                        i = findId(constraintLayout, str);
                    }
                    if (i == 0) {
                        i = this.myContext.getResources().getIdentifier(str, "id", this.myContext.getPackageName());
                    }
                    if (i != 0) {
                        this.mMap.put(Integer.valueOf(i), str);
                        addRscID(i);
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Could not find id of \"");
                        stringBuilder.append(str);
                        stringBuilder.append("\"");
                        Log.w("ConstraintHelper", stringBuilder.toString());
                    }
                }
            }
        }
    }

    protected void setIds(String str) {
        this.mReferenceIds = str;
        if (str != null) {
            int i = 0;
            this.mCount = 0;
            while (true) {
                int indexOf = str.indexOf(44, i);
                if (indexOf == -1) {
                    addID(str.substring(i));
                    return;
                } else {
                    addID(str.substring(i, indexOf));
                    i = indexOf + 1;
                }
            }
        }
    }

    protected void applyLayoutFeatures(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = VERSION.SDK_INT >= 21 ? getElevation() : 0.0f;
        for (int i = 0; i < this.mCount; i++) {
            View viewById = constraintLayout.getViewById(this.mIds[i]);
            if (viewById != null) {
                viewById.setVisibility(visibility);
                if (elevation > 0.0f && VERSION.SDK_INT >= 21) {
                    viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                }
            }
        }
    }

    protected void applyLayoutFeatures() {
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ConstraintLayout)) {
            applyLayoutFeatures((ConstraintLayout) parent);
        }
    }

    public void updatePreLayout(ConstraintLayout constraintLayout) {
        if (isInEditMode()) {
            setIds(this.mReferenceIds);
        }
        String str = this.mReferenceIds;
        if (str != null) {
            setIds(str);
        }
        Helper helper = this.mHelperWidget;
        if (helper != null) {
            helper.removeAllIds();
            for (int i = 0; i < this.mCount; i++) {
                int i2 = this.mIds[i];
                View viewById = constraintLayout.getViewById(i2);
                if (viewById == null) {
                    String str2 = (String) this.mMap.get(Integer.valueOf(i2));
                    int findId = findId(constraintLayout, str2);
                    if (findId != 0) {
                        this.mIds[i] = findId;
                        this.mMap.put(Integer.valueOf(findId), str2);
                        viewById = constraintLayout.getViewById(findId);
                    }
                }
                if (viewById != null) {
                    this.mHelperWidget.add(constraintLayout.getViewWidget(viewById));
                }
            }
            this.mHelperWidget.updateConstraints(constraintLayout.mLayoutWidget);
        }
    }

    public void updatePreLayout(ConstraintWidgetContainer constraintWidgetContainer, Helper helper, SparseArray<ConstraintWidget> sparseArray) {
        helper.removeAllIds();
        for (constraintWidgetContainer = null; constraintWidgetContainer < this.mCount; constraintWidgetContainer++) {
            helper.add((ConstraintWidget) sparseArray.get(this.mIds[constraintWidgetContainer]));
        }
    }

    protected View[] getViews(ConstraintLayout constraintLayout) {
        View[] viewArr = this.mViews;
        if (viewArr == null || viewArr.length != this.mCount) {
            this.mViews = new View[this.mCount];
        }
        for (int i = 0; i < this.mCount; i++) {
            this.mViews[i] = constraintLayout.getViewById(this.mIds[i]);
        }
        return this.mViews;
    }

    public void loadParameters(Constraint constraint, HelperWidget helperWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        layoutParams = constraint.layout;
        int[] iArr = layoutParams.mReferenceIds;
        if (iArr != null) {
            setReferencedIds(iArr);
            return;
        }
        layoutParams = layoutParams.mReferenceIdString;
        if (layoutParams != null && layoutParams.length() > null) {
            layoutParams = constraint.layout;
            layoutParams.mReferenceIds = convertReferenceString(this, layoutParams.mReferenceIdString);
            helperWidget.removeAllIds();
            layoutParams = null;
            while (true) {
                iArr = constraint.layout.mReferenceIds;
                if (layoutParams < iArr.length) {
                    ConstraintWidget constraintWidget = (ConstraintWidget) sparseArray.get(iArr[layoutParams]);
                    if (constraintWidget != null) {
                        helperWidget.add(constraintWidget);
                    }
                    layoutParams++;
                } else {
                    return;
                }
            }
        }
    }

    private int[] convertReferenceString(android.view.View r10, java.lang.String r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = ",";
        r11 = r11.split(r0);
        r0 = r10.getContext();
        r1 = r11.length;
        r1 = new int[r1];
        r2 = 0;
        r3 = 0;
        r4 = 0;
    L_0x0010:
        r5 = r11.length;
        if (r3 >= r5) goto L_0x0064;
    L_0x0013:
        r5 = r11[r3];
        r5 = r5.trim();
        r6 = androidx.constraintlayout.widget.R.id.class;	 Catch:{ Exception -> 0x0025 }
        r6 = r6.getField(r5);	 Catch:{ Exception -> 0x0025 }
        r7 = 0;	 Catch:{ Exception -> 0x0025 }
        r6 = r6.getInt(r7);	 Catch:{ Exception -> 0x0025 }
        goto L_0x0026;
    L_0x0025:
        r6 = 0;
    L_0x0026:
        if (r6 != 0) goto L_0x0036;
    L_0x0028:
        r6 = r0.getResources();
        r7 = r0.getPackageName();
        r8 = "id";
        r6 = r6.getIdentifier(r5, r8, r7);
    L_0x0036:
        if (r6 != 0) goto L_0x005c;
    L_0x0038:
        r7 = r10.isInEditMode();
        if (r7 == 0) goto L_0x005c;
    L_0x003e:
        r7 = r10.getParent();
        r7 = r7 instanceof androidx.constraintlayout.widget.ConstraintLayout;
        if (r7 == 0) goto L_0x005c;
    L_0x0046:
        r7 = r10.getParent();
        r7 = (androidx.constraintlayout.widget.ConstraintLayout) r7;
        r5 = r7.getDesignInformation(r2, r5);
        if (r5 == 0) goto L_0x005c;
    L_0x0052:
        r7 = r5 instanceof java.lang.Integer;
        if (r7 == 0) goto L_0x005c;
    L_0x0056:
        r5 = (java.lang.Integer) r5;
        r6 = r5.intValue();
    L_0x005c:
        r5 = r4 + 1;
        r1[r4] = r6;
        r3 = r3 + 1;
        r4 = r5;
        goto L_0x0010;
    L_0x0064:
        r10 = r11.length;
        if (r4 == r10) goto L_0x006b;
    L_0x0067:
        r1 = java.util.Arrays.copyOf(r1, r4);
    L_0x006b:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintHelper.convertReferenceString(android.view.View, java.lang.String):int[]");
    }
}
