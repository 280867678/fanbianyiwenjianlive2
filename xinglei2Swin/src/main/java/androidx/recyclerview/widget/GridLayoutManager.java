package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat.CollectionItemInfoCompat;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import androidx.recyclerview.widget.RecyclerView.LayoutManager.LayoutPrefetchRegistry;
import androidx.recyclerview.widget.RecyclerView.Recycler;
import androidx.recyclerview.widget.RecyclerView.State;
import java.util.Arrays;

public class GridLayoutManager extends LinearLayoutManager {
    private static final boolean DEBUG = false;
    public static final int DEFAULT_SPAN_COUNT = -1;
    private static final String TAG = "GridLayoutManager";
    int[] mCachedBorders;
    final Rect mDecorInsets = new Rect();
    boolean mPendingSpanCountChange = null;
    final SparseIntArray mPreLayoutSpanIndexCache = new SparseIntArray();
    final SparseIntArray mPreLayoutSpanSizeCache = new SparseIntArray();
    View[] mSet;
    int mSpanCount = -1;
    SpanSizeLookup mSpanSizeLookup = new DefaultSpanSizeLookup();
    private boolean mUsingSpansToEstimateScrollBarDimensions;

    public static abstract class SpanSizeLookup {
        private boolean mCacheSpanGroupIndices = false;
        private boolean mCacheSpanIndices = false;
        final SparseIntArray mSpanGroupIndexCache = new SparseIntArray();
        final SparseIntArray mSpanIndexCache = new SparseIntArray();

        public abstract int getSpanSize(int i);

        public void setSpanIndexCacheEnabled(boolean z) {
            if (!z) {
                this.mSpanGroupIndexCache.clear();
            }
            this.mCacheSpanIndices = z;
        }

        public void setSpanGroupIndexCacheEnabled(boolean z) {
            if (!z) {
                this.mSpanGroupIndexCache.clear();
            }
            this.mCacheSpanGroupIndices = z;
        }

        public void invalidateSpanIndexCache() {
            this.mSpanIndexCache.clear();
        }

        public void invalidateSpanGroupIndexCache() {
            this.mSpanGroupIndexCache.clear();
        }

        public boolean isSpanIndexCacheEnabled() {
            return this.mCacheSpanIndices;
        }

        public boolean isSpanGroupIndexCacheEnabled() {
            return this.mCacheSpanGroupIndices;
        }

        int getCachedSpanIndex(int i, int i2) {
            if (!this.mCacheSpanIndices) {
                return getSpanIndex(i, i2);
            }
            int i3 = this.mSpanIndexCache.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            i2 = getSpanIndex(i, i2);
            this.mSpanIndexCache.put(i, i2);
            return i2;
        }

        int getCachedSpanGroupIndex(int i, int i2) {
            if (!this.mCacheSpanGroupIndices) {
                return getSpanGroupIndex(i, i2);
            }
            int i3 = this.mSpanGroupIndexCache.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            i2 = getSpanGroupIndex(i, i2);
            this.mSpanGroupIndexCache.put(i, i2);
            return i2;
        }

        public int getSpanIndex(int r6, int r7) {
            /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r5 = this;
            r0 = r5.getSpanSize(r6);
            r1 = 0;
            if (r0 != r7) goto L_0x0008;
        L_0x0007:
            return r1;
        L_0x0008:
            r2 = r5.mCacheSpanIndices;
            if (r2 == 0) goto L_0x0020;
        L_0x000c:
            r2 = r5.mSpanIndexCache;
            r2 = findFirstKeyLessThan(r2, r6);
            if (r2 < 0) goto L_0x0020;
        L_0x0014:
            r3 = r5.mSpanIndexCache;
            r3 = r3.get(r2);
            r4 = r5.getSpanSize(r2);
            r3 = r3 + r4;
            goto L_0x0030;
        L_0x0020:
            r2 = 0;
            r3 = 0;
        L_0x0022:
            if (r2 >= r6) goto L_0x0033;
        L_0x0024:
            r4 = r5.getSpanSize(r2);
            r3 = r3 + r4;
            if (r3 != r7) goto L_0x002d;
        L_0x002b:
            r3 = 0;
            goto L_0x0030;
        L_0x002d:
            if (r3 <= r7) goto L_0x0030;
        L_0x002f:
            r3 = r4;
        L_0x0030:
            r2 = r2 + 1;
            goto L_0x0022;
        L_0x0033:
            r0 = r0 + r3;
            if (r0 > r7) goto L_0x0037;
        L_0x0036:
            return r3;
        L_0x0037:
            return r1;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup.getSpanIndex(int, int):int");
        }

        static int findFirstKeyLessThan(SparseIntArray sparseIntArray, int i) {
            int size = sparseIntArray.size() - 1;
            int i2 = 0;
            while (i2 <= size) {
                int i3 = (i2 + size) >>> 1;
                if (sparseIntArray.keyAt(i3) < i) {
                    i2 = i3 + 1;
                } else {
                    size = i3 - 1;
                }
            }
            i2--;
            return (i2 < 0 || i2 >= sparseIntArray.size()) ? -1 : sparseIntArray.keyAt(i2);
        }

        public int getSpanGroupIndex(int i, int i2) {
            int findFirstKeyLessThan;
            int i3;
            int i4;
            int spanSize;
            int spanSize2;
            if (this.mCacheSpanGroupIndices) {
                findFirstKeyLessThan = findFirstKeyLessThan(this.mSpanGroupIndexCache, i);
                if (findFirstKeyLessThan != -1) {
                    i3 = this.mSpanGroupIndexCache.get(findFirstKeyLessThan);
                    i4 = findFirstKeyLessThan + 1;
                    findFirstKeyLessThan = getSpanSize(findFirstKeyLessThan) + getCachedSpanIndex(findFirstKeyLessThan, i2);
                    if (findFirstKeyLessThan == i2) {
                        i3++;
                        findFirstKeyLessThan = 0;
                    }
                    spanSize = getSpanSize(i);
                    for (i4 = 
/*
Method generation error in method: androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup.getSpanGroupIndex(int, int):int
jadx.core.utils.exceptions.CodegenException: Error generate insn: PHI: (r3_2 'i4' int) = (r3_0 'i4' int), (r3_0 'i4' int), (r3_1 'i4' int) binds: {(r3_1 'i4' int)=B:7:0x0026, (r3_0 'i4' int)=B:5:0x001f, (r3_0 'i4' int)=B:6:0x0021} in method: androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup.getSpanGroupIndex(int, int):int
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:226)
	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:184)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:61)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:93)
	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:118)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:57)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:93)
	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:118)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:57)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:187)
	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:330)
	at jadx.core.codegen.ClassGen.addMethods(ClassGen.java:267)
	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:230)
	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:120)
	at jadx.core.codegen.ClassGen.addInnerClasses(ClassGen.java:243)
	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:229)
	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:120)
	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:85)
	at jadx.core.codegen.CodeGen.visit(CodeGen.java:19)
	at jadx.core.ProcessClass.process(ProcessClass.java:40)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: jadx.core.utils.exceptions.CodegenException: PHI can be used only in fallback mode
	at jadx.core.codegen.InsnGen.fallbackOnlyInsn(InsnGen.java:530)
	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:514)
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:220)
	... 28 more

*/
                }

                public static final class DefaultSpanSizeLookup extends SpanSizeLookup {
                    public int getSpanSize(int i) {
                        return 1;
                    }

                    public int getSpanIndex(int i, int i2) {
                        return i % i2;
                    }
                }

                public static class LayoutParams extends androidx.recyclerview.widget.RecyclerView.LayoutParams {
                    public static final int INVALID_SPAN_ID = -1;
                    int mSpanIndex = -1;
                    int mSpanSize = 0;

                    public LayoutParams(Context context, AttributeSet attributeSet) {
                        super(context, attributeSet);
                    }

                    public LayoutParams(int i, int i2) {
                        super(i, i2);
                    }

                    public LayoutParams(MarginLayoutParams marginLayoutParams) {
                        super(marginLayoutParams);
                    }

                    public LayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
                        super(layoutParams);
                    }

                    public LayoutParams(androidx.recyclerview.widget.RecyclerView.LayoutParams layoutParams) {
                        super(layoutParams);
                    }

                    public int getSpanIndex() {
                        return this.mSpanIndex;
                    }

                    public int getSpanSize() {
                        return this.mSpanSize;
                    }
                }

                public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
                    super(context, attributeSet, i, i2);
                    setSpanCount(LayoutManager.getProperties(context, attributeSet, i, i2).spanCount);
                }

                public GridLayoutManager(Context context, int i) {
                    super(context);
                    setSpanCount(i);
                }

                public GridLayoutManager(Context context, int i, int i2, boolean z) {
                    super(context, i2, z);
                    setSpanCount(i);
                }

                public void setStackFromEnd(boolean z) {
                    if (z) {
                        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
                    }
                    super.setStackFromEnd(false);
                }

                public int getRowCountForAccessibility(Recycler recycler, State state) {
                    if (this.mOrientation == 0) {
                        return this.mSpanCount;
                    }
                    if (state.getItemCount() < 1) {
                        return null;
                    }
                    return getSpanGroupIndex(recycler, state, state.getItemCount() - 1) + 1;
                }

                public int getColumnCountForAccessibility(Recycler recycler, State state) {
                    if (this.mOrientation == 1) {
                        return this.mSpanCount;
                    }
                    if (state.getItemCount() < 1) {
                        return null;
                    }
                    return getSpanGroupIndex(recycler, state, state.getItemCount() - 1) + 1;
                }

                public void onInitializeAccessibilityNodeInfoForItem(Recycler recycler, State state, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof LayoutParams) {
                        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
                        recycler = getSpanGroupIndex(recycler, state, layoutParams2.getViewLayoutPosition());
                        if (this.mOrientation == null) {
                            accessibilityNodeInfoCompat.setCollectionItemInfo(CollectionItemInfoCompat.obtain(layoutParams2.getSpanIndex(), layoutParams2.getSpanSize(), recycler, 1, false, false));
                        } else {
                            accessibilityNodeInfoCompat.setCollectionItemInfo(CollectionItemInfoCompat.obtain(recycler, 1, layoutParams2.getSpanIndex(), layoutParams2.getSpanSize(), false, false));
                        }
                        return;
                    }
                    super.onInitializeAccessibilityNodeInfoForItem(view, accessibilityNodeInfoCompat);
                }

                public void onLayoutChildren(Recycler recycler, State state) {
                    if (state.isPreLayout()) {
                        cachePreLayoutSpanMapping();
                    }
                    super.onLayoutChildren(recycler, state);
                    clearPreLayoutSpanMappingCache();
                }

                public void onLayoutCompleted(State state) {
                    super.onLayoutCompleted(state);
                    this.mPendingSpanCountChange = null;
                }

                private void clearPreLayoutSpanMappingCache() {
                    this.mPreLayoutSpanSizeCache.clear();
                    this.mPreLayoutSpanIndexCache.clear();
                }

                private void cachePreLayoutSpanMapping() {
                    int childCount = getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        LayoutParams layoutParams = (LayoutParams) getChildAt(i).getLayoutParams();
                        int viewLayoutPosition = layoutParams.getViewLayoutPosition();
                        this.mPreLayoutSpanSizeCache.put(viewLayoutPosition, layoutParams.getSpanSize());
                        this.mPreLayoutSpanIndexCache.put(viewLayoutPosition, layoutParams.getSpanIndex());
                    }
                }

                public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
                    this.mSpanSizeLookup.invalidateSpanIndexCache();
                    this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
                }

                public void onItemsChanged(RecyclerView recyclerView) {
                    this.mSpanSizeLookup.invalidateSpanIndexCache();
                    this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
                }

                public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
                    this.mSpanSizeLookup.invalidateSpanIndexCache();
                    this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
                }

                public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
                    this.mSpanSizeLookup.invalidateSpanIndexCache();
                    this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
                }

                public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
                    this.mSpanSizeLookup.invalidateSpanIndexCache();
                    this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
                }

                public androidx.recyclerview.widget.RecyclerView.LayoutParams generateDefaultLayoutParams() {
                    if (this.mOrientation == 0) {
                        return new LayoutParams(-2, -1);
                    }
                    return new LayoutParams(-1, -2);
                }

                public androidx.recyclerview.widget.RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
                    return new LayoutParams(context, attributeSet);
                }

                public androidx.recyclerview.widget.RecyclerView.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
                    if (layoutParams instanceof MarginLayoutParams) {
                        return new LayoutParams((MarginLayoutParams) layoutParams);
                    }
                    return new LayoutParams(layoutParams);
                }

                public boolean checkLayoutParams(androidx.recyclerview.widget.RecyclerView.LayoutParams layoutParams) {
                    return layoutParams instanceof LayoutParams;
                }

                public void setSpanSizeLookup(SpanSizeLookup spanSizeLookup) {
                    this.mSpanSizeLookup = spanSizeLookup;
                }

                public SpanSizeLookup getSpanSizeLookup() {
                    return this.mSpanSizeLookup;
                }

                private void updateMeasurements() {
                    int width;
                    int paddingLeft;
                    if (getOrientation() == 1) {
                        width = getWidth() - getPaddingRight();
                        paddingLeft = getPaddingLeft();
                    } else {
                        width = getHeight() - getPaddingBottom();
                        paddingLeft = getPaddingTop();
                    }
                    calculateItemBorders(width - paddingLeft);
                }

                public void setMeasuredDimension(Rect rect, int i, int i2) {
                    if (this.mCachedBorders == null) {
                        super.setMeasuredDimension(rect, i, i2);
                    }
                    int paddingLeft = getPaddingLeft() + getPaddingRight();
                    int paddingTop = getPaddingTop() + getPaddingBottom();
                    if (this.mOrientation == 1) {
                        rect = LayoutManager.chooseSize(i2, rect.height() + paddingTop, getMinimumHeight());
                        i2 = this.mCachedBorders;
                        i = LayoutManager.chooseSize(i, i2[i2.length - 1] + paddingLeft, getMinimumWidth());
                    } else {
                        i = LayoutManager.chooseSize(i, rect.width() + paddingLeft, getMinimumWidth());
                        rect = this.mCachedBorders;
                        rect = LayoutManager.chooseSize(i2, rect[rect.length - 1] + paddingTop, getMinimumHeight());
                    }
                    setMeasuredDimension(i, rect);
                }

                private void calculateItemBorders(int i) {
                    this.mCachedBorders = calculateItemBorders(this.mCachedBorders, this.mSpanCount, i);
                }

                static int[] calculateItemBorders(int[] iArr, int i, int i2) {
                    int i3 = 1;
                    if (!(iArr != null && iArr.length == i + 1 && iArr[iArr.length - 1] == i2)) {
                        iArr = new int[(i + 1)];
                    }
                    int i4 = 0;
                    iArr[0] = 0;
                    int i5 = i2 / i;
                    i2 %= i;
                    int i6 = 0;
                    while (i3 <= i) {
                        int i7;
                        i4 += i2;
                        if (i4 <= 0 || i - i4 >= i2) {
                            i7 = i5;
                        } else {
                            i7 = i5 + 1;
                            i4 -= i;
                        }
                        i6 += i7;
                        iArr[i3] = i6;
                        i3++;
                    }
                    return iArr;
                }

                int getSpaceForSpanRange(int i, int i2) {
                    if (this.mOrientation == 1 && isLayoutRTL()) {
                        int[] iArr = this.mCachedBorders;
                        int i3 = this.mSpanCount;
                        return iArr[i3 - i] - iArr[(i3 - i) - i2];
                    }
                    iArr = this.mCachedBorders;
                    return iArr[i2 + i] - iArr[i];
                }

                void onAnchorReady(Recycler recycler, State state, AnchorInfo anchorInfo, int i) {
                    super.onAnchorReady(recycler, state, anchorInfo, i);
                    updateMeasurements();
                    if (state.getItemCount() > 0 && !state.isPreLayout()) {
                        ensureAnchorIsInCorrectSpan(recycler, state, anchorInfo, i);
                    }
                    ensureViewSet();
                }

                private void ensureViewSet() {
                    View[] viewArr = this.mSet;
                    if (viewArr == null || viewArr.length != this.mSpanCount) {
                        this.mSet = new View[this.mSpanCount];
                    }
                }

                public int scrollHorizontallyBy(int i, Recycler recycler, State state) {
                    updateMeasurements();
                    ensureViewSet();
                    return super.scrollHorizontallyBy(i, recycler, state);
                }

                public int scrollVerticallyBy(int i, Recycler recycler, State state) {
                    updateMeasurements();
                    ensureViewSet();
                    return super.scrollVerticallyBy(i, recycler, state);
                }

                private void ensureAnchorIsInCorrectSpan(Recycler recycler, State state, AnchorInfo anchorInfo, int i) {
                    i = i == 1 ? 1 : 0;
                    int spanIndex = getSpanIndex(recycler, state, anchorInfo.mPosition);
                    if (i != 0) {
                        while (spanIndex > 0) {
                            i = anchorInfo.mPosition;
                            if (i > 0) {
                                anchorInfo.mPosition = i - 1;
                                spanIndex = getSpanIndex(recycler, state, anchorInfo.mPosition);
                            } else {
                                return;
                            }
                        }
                        return;
                    }
                    i = state.getItemCount() - 1;
                    int i2 = anchorInfo.mPosition;
                    while (i2 < i) {
                        int i3 = i2 + 1;
                        int spanIndex2 = getSpanIndex(recycler, state, i3);
                        if (spanIndex2 <= spanIndex) {
                            break;
                        }
                        i2 = i3;
                        spanIndex = spanIndex2;
                    }
                    anchorInfo.mPosition = i2;
                }

                View findReferenceChild(Recycler recycler, State state, int i, int i2, int i3) {
                    ensureLayoutState();
                    int startAfterPadding = this.mOrientationHelper.getStartAfterPadding();
                    int endAfterPadding = this.mOrientationHelper.getEndAfterPadding();
                    int i4 = i2 > i ? 1 : -1;
                    View view = null;
                    View view2 = null;
                    while (i != i2) {
                        View childAt = getChildAt(i);
                        int position = getPosition(childAt);
                        if (position >= 0 && position < i3) {
                            if (getSpanIndex(recycler, state, position) == 0) {
                                if (!((androidx.recyclerview.widget.RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                                    if (this.mOrientationHelper.getDecoratedStart(childAt) < endAfterPadding) {
                                        if (this.mOrientationHelper.getDecoratedEnd(childAt) >= startAfterPadding) {
                                            return childAt;
                                        }
                                    }
                                    if (view == null) {
                                        view = childAt;
                                    }
                                } else if (view2 == null) {
                                    view2 = childAt;
                                }
                            }
                        }
                        i += i4;
                    }
                    if (view == null) {
                        view = view2;
                    }
                    return view;
                }

                private int getSpanGroupIndex(Recycler recycler, State state, int i) {
                    if (state.isPreLayout() == null) {
                        return this.mSpanSizeLookup.getCachedSpanGroupIndex(i, this.mSpanCount);
                    }
                    recycler = recycler.convertPreLayoutPositionToPostLayout(i);
                    if (recycler != -1) {
                        return this.mSpanSizeLookup.getCachedSpanGroupIndex(recycler, this.mSpanCount);
                    }
                    recycler = new StringBuilder();
                    recycler.append("Cannot find span size for pre layout position. ");
                    recycler.append(i);
                    Log.w(TAG, recycler.toString());
                    return null;
                }

                private int getSpanIndex(Recycler recycler, State state, int i) {
                    if (state.isPreLayout() == null) {
                        return this.mSpanSizeLookup.getCachedSpanIndex(i, this.mSpanCount);
                    }
                    state = this.mPreLayoutSpanIndexCache.get(i, -1);
                    if (state != -1) {
                        return state;
                    }
                    recycler = recycler.convertPreLayoutPositionToPostLayout(i);
                    if (recycler != -1) {
                        return this.mSpanSizeLookup.getCachedSpanIndex(recycler, this.mSpanCount);
                    }
                    recycler = new StringBuilder();
                    recycler.append("Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:");
                    recycler.append(i);
                    Log.w(TAG, recycler.toString());
                    return null;
                }

                private int getSpanSize(Recycler recycler, State state, int i) {
                    if (state.isPreLayout() == null) {
                        return this.mSpanSizeLookup.getSpanSize(i);
                    }
                    state = this.mPreLayoutSpanSizeCache.get(i, -1);
                    if (state != -1) {
                        return state;
                    }
                    recycler = recycler.convertPreLayoutPositionToPostLayout(i);
                    if (recycler != -1) {
                        return this.mSpanSizeLookup.getSpanSize(recycler);
                    }
                    recycler = new StringBuilder();
                    recycler.append("Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:");
                    recycler.append(i);
                    Log.w(TAG, recycler.toString());
                    return 1;
                }

                void collectPrefetchPositionsForLayoutState(State state, LayoutState layoutState, LayoutPrefetchRegistry layoutPrefetchRegistry) {
                    int i = this.mSpanCount;
                    for (int i2 = 0; i2 < this.mSpanCount && layoutState.hasMore(state) && i > 0; i2++) {
                        int i3 = layoutState.mCurrentPosition;
                        layoutPrefetchRegistry.addPosition(i3, Math.max(0, layoutState.mScrollingOffset));
                        i -= this.mSpanSizeLookup.getSpanSize(i3);
                        layoutState.mCurrentPosition += layoutState.mItemDirection;
                    }
                }

                void layoutChunk(Recycler recycler, State state, LayoutState layoutState, LayoutChunkResult layoutChunkResult) {
                    Recycler recycler2 = recycler;
                    State state2 = state;
                    LayoutState layoutState2 = layoutState;
                    LayoutChunkResult layoutChunkResult2 = layoutChunkResult;
                    int modeInOther = this.mOrientationHelper.getModeInOther();
                    boolean z = false;
                    Object obj = modeInOther != 1073741824 ? 1 : null;
                    int i = getChildCount() > 0 ? r6.mCachedBorders[r6.mSpanCount] : 0;
                    if (obj != null) {
                        updateMeasurements();
                    }
                    boolean z2 = layoutState2.mItemDirection == 1;
                    int i2 = r6.mSpanCount;
                    if (!z2) {
                        i2 = getSpanIndex(recycler2, state2, layoutState2.mCurrentPosition) + getSpanSize(recycler2, state2, layoutState2.mCurrentPosition);
                    }
                    int i3 = i2;
                    i2 = 0;
                    while (i2 < r6.mSpanCount && layoutState2.hasMore(state2) && i3 > 0) {
                        int i4 = layoutState2.mCurrentPosition;
                        int spanSize = getSpanSize(recycler2, state2, i4);
                        if (spanSize <= r6.mSpanCount) {
                            i3 -= spanSize;
                            if (i3 < 0) {
                                break;
                            }
                            View next = layoutState2.next(recycler2);
                            if (next == null) {
                                break;
                            }
                            r6.mSet[i2] = next;
                            i2++;
                        } else {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Item at position ");
                            stringBuilder.append(i4);
                            stringBuilder.append(" requires ");
                            stringBuilder.append(spanSize);
                            stringBuilder.append(" spans but GridLayoutManager has only ");
                            stringBuilder.append(r6.mSpanCount);
                            stringBuilder.append(" spans.");
                            throw new IllegalArgumentException(stringBuilder.toString());
                        }
                    }
                    if (i2 == 0) {
                        layoutChunkResult2.mFinished = true;
                        return;
                    }
                    int i5;
                    float f = 0.0f;
                    assignSpans(recycler2, state2, i2, z2);
                    int i6 = 0;
                    int i7 = 0;
                    while (i6 < i2) {
                        View view = r6.mSet[i6];
                        if (layoutState2.mScrapList == null) {
                            if (z2) {
                                addView(view);
                            } else {
                                addView(view, z);
                            }
                        } else if (z2) {
                            addDisappearingView(view);
                        } else {
                            addDisappearingView(view, z);
                        }
                        calculateItemDecorationsForChild(view, r6.mDecorInsets);
                        measureChild(view, modeInOther, z);
                        i4 = r6.mOrientationHelper.getDecoratedMeasurement(view);
                        if (i4 > i7) {
                            i7 = i4;
                        }
                        float decoratedMeasurementInOther = (((float) r6.mOrientationHelper.getDecoratedMeasurementInOther(view)) * 1.0f) / ((float) ((LayoutParams) view.getLayoutParams()).mSpanSize);
                        if (decoratedMeasurementInOther > f) {
                            f = decoratedMeasurementInOther;
                        }
                        i6++;
                        z = false;
                    }
                    if (obj != null) {
                        guessMeasurement(f, i);
                        i7 = 0;
                        for (i6 = 0; i6 < i2; i6++) {
                            View view2 = r6.mSet[i6];
                            measureChild(view2, 1073741824, true);
                            modeInOther = r6.mOrientationHelper.getDecoratedMeasurement(view2);
                            if (modeInOther > i7) {
                                i7 = modeInOther;
                            }
                        }
                    }
                    for (i6 = 0; i6 < i2; i6++) {
                        int spaceForSpanRange;
                        view2 = r6.mSet[i6];
                        if (r6.mOrientationHelper.getDecoratedMeasurement(view2) != i7) {
                            int childMeasureSpec;
                            LayoutParams layoutParams = (LayoutParams) view2.getLayoutParams();
                            Rect rect = layoutParams.mDecorInsets;
                            int i8 = ((rect.top + rect.bottom) + layoutParams.topMargin) + layoutParams.bottomMargin;
                            i = ((rect.left + rect.right) + layoutParams.leftMargin) + layoutParams.rightMargin;
                            spaceForSpanRange = getSpaceForSpanRange(layoutParams.mSpanIndex, layoutParams.mSpanSize);
                            if (r6.mOrientation == 1) {
                                childMeasureSpec = LayoutManager.getChildMeasureSpec(spaceForSpanRange, 1073741824, i, layoutParams.width, false);
                                spaceForSpanRange = MeasureSpec.makeMeasureSpec(i7 - i8, 1073741824);
                            } else {
                                i = MeasureSpec.makeMeasureSpec(i7 - i, 1073741824);
                                spaceForSpanRange = LayoutManager.getChildMeasureSpec(spaceForSpanRange, 1073741824, i8, layoutParams.height, false);
                                childMeasureSpec = i;
                            }
                            measureChildWithDecorationsAndMargin(view2, childMeasureSpec, spaceForSpanRange, true);
                        }
                    }
                    i3 = 0;
                    layoutChunkResult2.mConsumed = i7;
                    if (r6.mOrientation == 1) {
                        if (layoutState2.mLayoutDirection == -1) {
                            spaceForSpanRange = layoutState2.mOffset;
                            i7 = spaceForSpanRange - i7;
                            i5 = spaceForSpanRange;
                        } else {
                            spaceForSpanRange = layoutState2.mOffset;
                            i5 = spaceForSpanRange + i7;
                            i7 = spaceForSpanRange;
                        }
                        i6 = 0;
                        spaceForSpanRange = 0;
                    } else if (layoutState2.mLayoutDirection == -1) {
                        spaceForSpanRange = layoutState2.mOffset;
                        i6 = spaceForSpanRange - i7;
                        i7 = 0;
                        i5 = 0;
                    } else {
                        spaceForSpanRange = layoutState2.mOffset;
                        i6 = spaceForSpanRange + i7;
                        i7 = 0;
                        i5 = 0;
                        int i9 = spaceForSpanRange;
                        spaceForSpanRange = i6;
                        i6 = i9;
                    }
                    while (i3 < i2) {
                        int i10;
                        int decoratedMeasurementInOther2;
                        View view3 = r6.mSet[i3];
                        LayoutParams layoutParams2 = (LayoutParams) view3.getLayoutParams();
                        if (r6.mOrientation != 1) {
                            i7 = getPaddingTop() + r6.mCachedBorders[layoutParams2.mSpanIndex];
                            i10 = i6;
                            i4 = i7;
                            decoratedMeasurementInOther2 = r6.mOrientationHelper.getDecoratedMeasurementInOther(view3) + i7;
                            spanSize = spaceForSpanRange;
                        } else if (isLayoutRTL()) {
                            i6 = getPaddingLeft() + r6.mCachedBorders[r6.mSpanCount - layoutParams2.mSpanIndex];
                            spanSize = i6;
                            i4 = i7;
                            decoratedMeasurementInOther2 = i5;
                            i10 = i6 - r6.mOrientationHelper.getDecoratedMeasurementInOther(view3);
                        } else {
                            i6 = getPaddingLeft() + r6.mCachedBorders[layoutParams2.mSpanIndex];
                            i10 = i6;
                            i4 = i7;
                            decoratedMeasurementInOther2 = i5;
                            spanSize = r6.mOrientationHelper.getDecoratedMeasurementInOther(view3) + i6;
                        }
                        layoutDecoratedWithMargins(view3, i10, i4, spanSize, decoratedMeasurementInOther2);
                        if (layoutParams2.isItemRemoved() || layoutParams2.isItemChanged()) {
                            layoutChunkResult2.mIgnoreConsumed = true;
                        }
                        layoutChunkResult2.mFocusable |= view3.hasFocusable();
                        i3++;
                        i6 = i10;
                        i7 = i4;
                        spaceForSpanRange = spanSize;
                        i5 = decoratedMeasurementInOther2;
                    }
                    Arrays.fill(r6.mSet, null);
                }

                private void measureChild(View view, int i, boolean z) {
                    int childMeasureSpec;
                    LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
                    Rect rect = layoutParams.mDecorInsets;
                    int i2 = ((rect.top + rect.bottom) + layoutParams.topMargin) + layoutParams.bottomMargin;
                    int i3 = ((rect.left + rect.right) + layoutParams.leftMargin) + layoutParams.rightMargin;
                    int spaceForSpanRange = getSpaceForSpanRange(layoutParams.mSpanIndex, layoutParams.mSpanSize);
                    if (this.mOrientation == 1) {
                        i = LayoutManager.getChildMeasureSpec(spaceForSpanRange, i, i3, layoutParams.width, false);
                        childMeasureSpec = LayoutManager.getChildMeasureSpec(this.mOrientationHelper.getTotalSpace(), getHeightMode(), i2, layoutParams.height, true);
                    } else {
                        i = LayoutManager.getChildMeasureSpec(spaceForSpanRange, i, i2, layoutParams.height, false);
                        int childMeasureSpec2 = LayoutManager.getChildMeasureSpec(this.mOrientationHelper.getTotalSpace(), getWidthMode(), i3, layoutParams.width, true);
                        childMeasureSpec = i;
                        i = childMeasureSpec2;
                    }
                    measureChildWithDecorationsAndMargin(view, i, childMeasureSpec, z);
                }

                private void guessMeasurement(float f, int i) {
                    calculateItemBorders(Math.max(Math.round(f * ((float) this.mSpanCount)), i));
                }

                private void measureChildWithDecorationsAndMargin(View view, int i, int i2, boolean z) {
                    androidx.recyclerview.widget.RecyclerView.LayoutParams layoutParams = (androidx.recyclerview.widget.RecyclerView.LayoutParams) view.getLayoutParams();
                    if (z) {
                        z = shouldReMeasureChild(view, i, i2, layoutParams);
                    } else {
                        z = shouldMeasureChild(view, i, i2, layoutParams);
                    }
                    if (z) {
                        view.measure(i, i2);
                    }
                }

                private void assignSpans(Recycler recycler, State state, int i, boolean z) {
                    int i2 = 0;
                    int i3 = -1;
                    if (z) {
                        i3 = i;
                        i = 0;
                        z = true;
                    } else {
                        i--;
                        z = true;
                    }
                    while (i != i3) {
                        View view = this.mSet[i];
                        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
                        layoutParams.mSpanSize = getSpanSize(recycler, state, getPosition(view));
                        layoutParams.mSpanIndex = i2;
                        i2 += layoutParams.mSpanSize;
                        i += z;
                    }
                }

                public int getSpanCount() {
                    return this.mSpanCount;
                }

                public void setSpanCount(int i) {
                    if (i != this.mSpanCount) {
                        this.mPendingSpanCountChange = true;
                        if (i >= 1) {
                            this.mSpanCount = i;
                            this.mSpanSizeLookup.invalidateSpanIndexCache();
                            requestLayout();
                            return;
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Span count should be at least 1. Provided ");
                        stringBuilder.append(i);
                        throw new IllegalArgumentException(stringBuilder.toString());
                    }
                }

                public View onFocusSearchFailed(View view, int i, Recycler recycler, State state) {
                    LayoutManager layoutManager = this;
                    Recycler recycler2 = recycler;
                    State state2 = state;
                    View findContainingItemView = findContainingItemView(view);
                    View view2 = null;
                    if (findContainingItemView == null) {
                        return null;
                    }
                    LayoutParams layoutParams = (LayoutParams) findContainingItemView.getLayoutParams();
                    int i2 = layoutParams.mSpanIndex;
                    int i3 = layoutParams.mSpanSize + i2;
                    if (super.onFocusSearchFailed(view, i, recycler, state) == null) {
                        return null;
                    }
                    int childCount;
                    int i4;
                    int i5;
                    View view3;
                    if (((convertFocusDirectionToLayoutDirection(i) == 1) != layoutManager.mShouldReverseLayout ? 1 : null) != null) {
                        childCount = getChildCount() - 1;
                        i4 = -1;
                        i5 = -1;
                    } else {
                        i4 = getChildCount();
                        childCount = 0;
                        i5 = 1;
                    }
                    boolean z = layoutManager.mOrientation == 1 && isLayoutRTL();
                    int spanGroupIndex = getSpanGroupIndex(recycler2, state2, childCount);
                    View view4 = null;
                    int i6 = -1;
                    int i7 = 0;
                    int i8 = 0;
                    int i9 = -1;
                    while (childCount != i4) {
                        int spanGroupIndex2 = getSpanGroupIndex(recycler2, state2, childCount);
                        View childAt = getChildAt(childCount);
                        if (childAt == findContainingItemView) {
                            break;
                        }
                        View view5;
                        int min;
                        int i10;
                        int i11;
                        if (!childAt.hasFocusable() || spanGroupIndex2 == spanGroupIndex) {
                            LayoutParams layoutParams2 = (LayoutParams) childAt.getLayoutParams();
                            int i12 = layoutParams2.mSpanIndex;
                            view5 = findContainingItemView;
                            int i13 = layoutParams2.mSpanSize + i12;
                            if (childAt.hasFocusable() && i12 == i2 && i13 == i3) {
                                return childAt;
                            }
                            boolean z2;
                            if (!(childAt.hasFocusable() && view2 == null) && (childAt.hasFocusable() || view4 != null)) {
                                view3 = view4;
                                min = Math.min(i13, i3) - Math.max(i12, i2);
                                if (childAt.hasFocusable()) {
                                    if (min <= i7) {
                                        if (min == i7) {
                                            if (z == (i12 > i6)) {
                                            }
                                        }
                                    }
                                    i10 = i6;
                                } else if (view2 == null) {
                                    i10 = i6;
                                    i11 = i4;
                                    z2 = true;
                                    i6 = i8;
                                    if (isViewPartiallyVisible(childAt, false, true)) {
                                        if (min > i6) {
                                            min = i9;
                                            if (z2) {
                                                if (childAt.hasFocusable()) {
                                                    view4 = childAt;
                                                    i8 = Math.min(i13, i3) - Math.max(i12, i2);
                                                    i9 = layoutParams2.mSpanIndex;
                                                    i6 = i10;
                                                } else {
                                                    i7 = Math.min(i13, i3) - Math.max(i12, i2);
                                                    i8 = i6;
                                                    i9 = min;
                                                    view4 = view3;
                                                    i6 = layoutParams2.mSpanIndex;
                                                    view2 = childAt;
                                                }
                                                childCount += i5;
                                                recycler2 = recycler;
                                                state2 = state;
                                                findContainingItemView = view5;
                                                i4 = i11;
                                            }
                                        } else if (min == i6) {
                                            min = i9;
                                            if (i12 <= min) {
                                                z2 = false;
                                            }
                                            if (z == z2) {
                                                z2 = true;
                                                if (z2) {
                                                    if (childAt.hasFocusable()) {
                                                        view4 = childAt;
                                                        i8 = Math.min(i13, i3) - Math.max(i12, i2);
                                                        i9 = layoutParams2.mSpanIndex;
                                                        i6 = i10;
                                                    } else {
                                                        i7 = Math.min(i13, i3) - Math.max(i12, i2);
                                                        i8 = i6;
                                                        i9 = min;
                                                        view4 = view3;
                                                        i6 = layoutParams2.mSpanIndex;
                                                        view2 = childAt;
                                                    }
                                                    childCount += i5;
                                                    recycler2 = recycler;
                                                    state2 = state;
                                                    findContainingItemView = view5;
                                                    i4 = i11;
                                                }
                                            }
                                            z2 = false;
                                            if (z2) {
                                                if (childAt.hasFocusable()) {
                                                    i7 = Math.min(i13, i3) - Math.max(i12, i2);
                                                    i8 = i6;
                                                    i9 = min;
                                                    view4 = view3;
                                                    i6 = layoutParams2.mSpanIndex;
                                                    view2 = childAt;
                                                } else {
                                                    view4 = childAt;
                                                    i8 = Math.min(i13, i3) - Math.max(i12, i2);
                                                    i9 = layoutParams2.mSpanIndex;
                                                    i6 = i10;
                                                }
                                                childCount += i5;
                                                recycler2 = recycler;
                                                state2 = state;
                                                findContainingItemView = view5;
                                                i4 = i11;
                                            }
                                        }
                                    }
                                    min = i9;
                                    z2 = false;
                                    if (z2) {
                                        if (childAt.hasFocusable()) {
                                            view4 = childAt;
                                            i8 = Math.min(i13, i3) - Math.max(i12, i2);
                                            i9 = layoutParams2.mSpanIndex;
                                            i6 = i10;
                                        } else {
                                            i7 = Math.min(i13, i3) - Math.max(i12, i2);
                                            i8 = i6;
                                            i9 = min;
                                            view4 = view3;
                                            i6 = layoutParams2.mSpanIndex;
                                            view2 = childAt;
                                        }
                                        childCount += i5;
                                        recycler2 = recycler;
                                        state2 = state;
                                        findContainingItemView = view5;
                                        i4 = i11;
                                    }
                                }
                                i10 = i6;
                                i11 = i4;
                                i6 = i8;
                                min = i9;
                                z2 = false;
                                if (z2) {
                                    if (childAt.hasFocusable()) {
                                        i7 = Math.min(i13, i3) - Math.max(i12, i2);
                                        i8 = i6;
                                        i9 = min;
                                        view4 = view3;
                                        i6 = layoutParams2.mSpanIndex;
                                        view2 = childAt;
                                    } else {
                                        view4 = childAt;
                                        i8 = Math.min(i13, i3) - Math.max(i12, i2);
                                        i9 = layoutParams2.mSpanIndex;
                                        i6 = i10;
                                    }
                                    childCount += i5;
                                    recycler2 = recycler;
                                    state2 = state;
                                    findContainingItemView = view5;
                                    i4 = i11;
                                }
                            } else {
                                i10 = i6;
                                view3 = view4;
                            }
                            i11 = i4;
                            i6 = i8;
                            min = i9;
                            z2 = true;
                            if (z2) {
                                if (childAt.hasFocusable()) {
                                    view4 = childAt;
                                    i8 = Math.min(i13, i3) - Math.max(i12, i2);
                                    i9 = layoutParams2.mSpanIndex;
                                    i6 = i10;
                                } else {
                                    i7 = Math.min(i13, i3) - Math.max(i12, i2);
                                    i8 = i6;
                                    i9 = min;
                                    view4 = view3;
                                    i6 = layoutParams2.mSpanIndex;
                                    view2 = childAt;
                                }
                                childCount += i5;
                                recycler2 = recycler;
                                state2 = state;
                                findContainingItemView = view5;
                                i4 = i11;
                            }
                        } else if (view2 != null) {
                            break;
                        } else {
                            view5 = findContainingItemView;
                            i10 = i6;
                            view3 = view4;
                            i11 = i4;
                            i6 = i8;
                            min = i9;
                        }
                        i8 = i6;
                        i9 = min;
                        i6 = i10;
                        view4 = view3;
                        childCount += i5;
                        recycler2 = recycler;
                        state2 = state;
                        findContainingItemView = view5;
                        i4 = i11;
                    }
                    view3 = view4;
                    if (view2 == null) {
                        view2 = view3;
                    }
                    return view2;
                }

                public boolean supportsPredictiveItemAnimations() {
                    return this.mPendingSavedState == null && !this.mPendingSpanCountChange;
                }

                public int computeHorizontalScrollRange(State state) {
                    if (this.mUsingSpansToEstimateScrollBarDimensions) {
                        return computeScrollRangeWithSpanInfo(state);
                    }
                    return super.computeHorizontalScrollRange(state);
                }

                public int computeVerticalScrollRange(State state) {
                    if (this.mUsingSpansToEstimateScrollBarDimensions) {
                        return computeScrollRangeWithSpanInfo(state);
                    }
                    return super.computeVerticalScrollRange(state);
                }

                public int computeHorizontalScrollOffset(State state) {
                    if (this.mUsingSpansToEstimateScrollBarDimensions) {
                        return computeScrollOffsetWithSpanInfo(state);
                    }
                    return super.computeHorizontalScrollOffset(state);
                }

                public int computeVerticalScrollOffset(State state) {
                    if (this.mUsingSpansToEstimateScrollBarDimensions) {
                        return computeScrollOffsetWithSpanInfo(state);
                    }
                    return super.computeVerticalScrollOffset(state);
                }

                public void setUsingSpansToEstimateScrollbarDimensions(boolean z) {
                    this.mUsingSpansToEstimateScrollBarDimensions = z;
                }

                public boolean isUsingSpansToEstimateScrollbarDimensions() {
                    return this.mUsingSpansToEstimateScrollBarDimensions;
                }

                private int computeScrollRangeWithSpanInfo(State state) {
                    if (getChildCount() != 0) {
                        if (state.getItemCount() != 0) {
                            ensureLayoutState();
                            View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(isSmoothScrollbarEnabled() ^ true, true);
                            View findFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(isSmoothScrollbarEnabled() ^ true, true);
                            if (findFirstVisibleChildClosestToStart != null) {
                                if (findFirstVisibleChildClosestToEnd != null) {
                                    if (!isSmoothScrollbarEnabled()) {
                                        return this.mSpanSizeLookup.getCachedSpanGroupIndex(state.getItemCount() - 1, this.mSpanCount) + 1;
                                    }
                                    int decoratedEnd = this.mOrientationHelper.getDecoratedEnd(findFirstVisibleChildClosestToEnd) - this.mOrientationHelper.getDecoratedStart(findFirstVisibleChildClosestToStart);
                                    int cachedSpanGroupIndex = this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(findFirstVisibleChildClosestToStart), this.mSpanCount);
                                    return (int) ((((float) decoratedEnd) / ((float) ((this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(findFirstVisibleChildClosestToEnd), this.mSpanCount) - cachedSpanGroupIndex) + 1))) * ((float) (this.mSpanSizeLookup.getCachedSpanGroupIndex(state.getItemCount() - 1, this.mSpanCount) + 1)));
                                }
                            }
                        }
                    }
                    return 0;
                }

                private int computeScrollOffsetWithSpanInfo(State state) {
                    if (getChildCount() != 0) {
                        if (state.getItemCount() != 0) {
                            ensureLayoutState();
                            boolean isSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
                            View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(isSmoothScrollbarEnabled ^ 1, true);
                            View findFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(isSmoothScrollbarEnabled ^ 1, true);
                            if (findFirstVisibleChildClosestToStart != null) {
                                if (findFirstVisibleChildClosestToEnd != null) {
                                    int cachedSpanGroupIndex = this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(findFirstVisibleChildClosestToStart), this.mSpanCount);
                                    int cachedSpanGroupIndex2 = this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(findFirstVisibleChildClosestToEnd), this.mSpanCount);
                                    int min = Math.min(cachedSpanGroupIndex, cachedSpanGroupIndex2);
                                    cachedSpanGroupIndex = Math.max(cachedSpanGroupIndex, cachedSpanGroupIndex2);
                                    state = this.mSpanSizeLookup.getCachedSpanGroupIndex(state.getItemCount() - 1, this.mSpanCount) + 1;
                                    if (this.mShouldReverseLayout) {
                                        state = Math.max(0, (state - cachedSpanGroupIndex) - 1);
                                    } else {
                                        state = Math.max(0, min);
                                    }
                                    if (!isSmoothScrollbarEnabled) {
                                        return state;
                                    }
                                    return Math.round((((float) state) * (((float) Math.abs(this.mOrientationHelper.getDecoratedEnd(findFirstVisibleChildClosestToEnd) - this.mOrientationHelper.getDecoratedStart(findFirstVisibleChildClosestToStart))) / ((float) ((this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(findFirstVisibleChildClosestToEnd), this.mSpanCount) - this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(findFirstVisibleChildClosestToStart), this.mSpanCount)) + 1)))) + ((float) (this.mOrientationHelper.getStartAfterPadding() - this.mOrientationHelper.getDecoratedStart(findFirstVisibleChildClosestToStart))));
                                }
                            }
                        }
                    }
                    return 0;
                }
            }
