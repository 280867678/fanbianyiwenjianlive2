package master.flame.danmaku.danmaku.model.android;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.android.AbstractC19890k.AbstractC19891a;
import master.flame.danmaku.danmaku.model.android.C19878a;

/* renamed from: master.flame.danmaku.danmaku.model.android.k */
/* loaded from: classes.dex */
public abstract class AbstractC19890k<VH extends AbstractC19891a> extends AbstractC19880b {
    public static final int CACHE_VIEW_TYPE = -3;
    public static final int DRAW_VIEW_TYPE = -3;
    public static final int INVALID_TYPE = -1;
    public static final int MEASURE_VIEW_TYPE = -2;
    private SparseArray<List<VH>> mViewHolderArray = new SparseArray<>();
    private final int mMaximumWidthPixels = -1;
    private final int mMaximumHeightPixels = -1;

    @Override // master.flame.danmaku.danmaku.model.android.AbstractC19880b
    public void clearCaches() {
    }

    public int getItemViewType(int i, AbstractC19894d dVar) {
        return 0;
    }

    public abstract void onBindViewHolder(int i, VH vh, AbstractC19894d dVar, C19878a.C19879a aVar, TextPaint textPaint);

    public abstract VH onCreateViewHolder(int i);

    /* renamed from: master.flame.danmaku.danmaku.model.android.k$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC19891a {
        protected final View itemView;

        public AbstractC19891a(View view) {
            if (view != null) {
                this.itemView = view;
                return;
            }
            throw new IllegalArgumentException("itemView may not be null");
        }

        public void measure(int i, int i2) {
            this.itemView.measure(i, i2);
        }

        public int getMeasureWidth() {
            return this.itemView.getMeasuredWidth();
        }

        public int getMeasureHeight() {
            return this.itemView.getMeasuredHeight();
        }

        public void layout(int i, int i2, int i3, int i4) {
            this.itemView.layout(i, i2, i3, i4);
        }

        public void draw(Canvas canvas, C19878a.C19879a aVar) {
            this.itemView.draw(canvas);
        }
    }

    @Override // master.flame.danmaku.danmaku.model.android.AbstractC19880b
    public void measure(AbstractC19894d dVar, TextPaint textPaint, boolean z) {
        int itemViewType = getItemViewType(dVar.f60864C, dVar);
        List<VH> list = this.mViewHolderArray.get(itemViewType);
        if (list == null) {
            list = new ArrayList<>();
            list.add(onCreateViewHolder(itemViewType));
            list.add(onCreateViewHolder(itemViewType));
            list.add(onCreateViewHolder(itemViewType));
            this.mViewHolderArray.put(itemViewType, list);
        }
        VH vh = list.get(0);
        onBindViewHolder(itemViewType, vh, dVar, null, textPaint);
        vh.measure(View.MeasureSpec.makeMeasureSpec(this.mMaximumWidthPixels, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.mMaximumHeightPixels, Integer.MIN_VALUE));
        vh.layout(0, 0, vh.getMeasureWidth(), vh.getMeasureHeight());
        dVar.f60899z = vh.getMeasureWidth();
        dVar.f60862A = vh.getMeasureHeight();
    }

    @Override // master.flame.danmaku.danmaku.model.android.AbstractC19880b
    public void releaseResource(AbstractC19894d dVar) {
        super.releaseResource(dVar);
        dVar.f60889p = null;
    }

    @Override // master.flame.danmaku.danmaku.model.android.AbstractC19880b
    public void drawDanmaku(AbstractC19894d dVar, Canvas canvas, float f, float f2, boolean z, C19878a.C19879a aVar) {
        VH vh;
        int itemViewType = getItemViewType(dVar.f60864C, dVar);
        List<VH> list = this.mViewHolderArray.get(itemViewType);
        boolean z2 = true;
        if (list != null) {
            vh = list.get(z ? 1 : 2);
        } else {
            vh = null;
        }
        if (vh != null) {
            aVar.m8988b(z);
            TextPaint a = aVar.m8995a(dVar, z);
            aVar.m8996a(dVar, (Paint) a, false);
            onBindViewHolder(itemViewType, vh, dVar, aVar, a);
            vh.measure(View.MeasureSpec.makeMeasureSpec(Math.round(dVar.f60899z), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(dVar.f60862A), 1073741824));
            if (!z) {
                canvas.save();
                canvas.translate(f, f2);
            } else {
                z2 = false;
            }
            if (dVar.f60894u != 0) {
                Paint c = aVar.m8985c(dVar);
                float f3 = (dVar.f60862A + f2) - aVar.f60768c;
                canvas.drawLine(f, f3, f + dVar.f60899z, f3, c);
            }
            if (dVar.f60896w != 0) {
                canvas.drawRect(f, f2, f + dVar.f60899z, f2 + dVar.f60862A, aVar.m8989b(dVar));
            }
            vh.layout(0, 0, (int) dVar.f60899z, (int) dVar.f60862A);
            vh.draw(canvas, aVar);
            if (z2) {
                canvas.restore();
            }
        }
    }
}
