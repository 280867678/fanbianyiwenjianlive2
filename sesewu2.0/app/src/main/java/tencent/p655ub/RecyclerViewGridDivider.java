package tencent.p655ub;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import tencent.p179f0.ContextCompat;
import tencent.p345kb.L;

/* renamed from: tencent.ub.a */
/* loaded from: classes.dex */
public class RecyclerViewGridDivider extends RecyclerView.AbstractC0168n {

    /* renamed from: a */
    public Drawable f21274a;

    /* renamed from: b */
    public int f21275b;

    public RecyclerViewGridDivider(Context context) {
        this.f21275b = 2;
        Object obj = ContextCompat.f8603a;
        Drawable drawable = context.getDrawable(R.drawable.recycler_view_custom);
        this.f21274a = drawable;
        this.f21275b = drawable.getIntrinsicHeight();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0168n
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0149a0 a0Var) {
        super.getItemOffsets(rect, view, recyclerView, a0Var);
        if (L.f12777a) {
            Log.d("qiancenglanglog", "getItemOffsets");
        }
        if (recyclerView.getLayoutManager() instanceof GridLayoutManager) {
            int i = this.f21275b;
            rect.set(0, i, i, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0168n
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0149a0 a0Var) {
        super.onDraw(canvas, recyclerView, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0168n
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0149a0 a0Var) {
        super.onDrawOver(canvas, recyclerView, a0Var);
    }
}
