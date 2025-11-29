package androidx.transition;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import java.util.ArrayList;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
public class GhostViewHolder extends FrameLayout {
    @NonNull

    /* renamed from: a */
    public ViewGroup f6016a;

    /* renamed from: b */
    public boolean f6017b = true;

    public GhostViewHolder(ViewGroup viewGroup) {
        super(viewGroup.getContext());
        setClipChildren(false);
        this.f6016a = viewGroup;
        this.f6016a.setTag(C0661R.C0664id.ghost_view_holder, this);
        ViewGroupUtils.m36457a(this.f6016a).mo36459a(this);
    }

    /* renamed from: a */
    public static GhostViewHolder m36569a(@NonNull ViewGroup viewGroup) {
        return (GhostViewHolder) viewGroup.getTag(C0661R.C0664id.ghost_view_holder);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        if (this.f6017b) {
            super.onViewAdded(view);
            return;
        }
        throw new IllegalStateException("This GhostViewHolder is detached!");
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if ((getChildCount() == 1 && getChildAt(0) == view) || getChildCount() == 0) {
            this.f6016a.setTag(C0661R.C0664id.ghost_view_holder, null);
            ViewGroupUtils.m36457a(this.f6016a).mo36458b(this);
            this.f6017b = false;
        }
    }

    /* renamed from: a */
    public void m36572a() {
        if (this.f6017b) {
            ViewGroupUtils.m36457a(this.f6016a).mo36458b(this);
            ViewGroupUtils.m36457a(this.f6016a).mo36459a(this);
            return;
        }
        throw new IllegalStateException("This GhostViewHolder is detached!");
    }

    /* renamed from: a */
    public void m36568a(GhostViewPort ghostViewPort) {
        ArrayList<View> arrayList = new ArrayList<>();
        m36570a(ghostViewPort.f6027c, arrayList);
        int a = m36567a(arrayList);
        if (a < 0 || a >= getChildCount()) {
            addView(ghostViewPort);
        } else {
            addView(ghostViewPort, a);
        }
    }

    /* renamed from: a */
    public final int m36567a(ArrayList<View> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int childCount = getChildCount() - 1;
        int i = 0;
        while (i <= childCount) {
            int i2 = (i + childCount) / 2;
            m36570a(((GhostViewPort) getChildAt(i2)).f6027c, arrayList2);
            if (m36566a(arrayList, arrayList2)) {
                i = i2 + 1;
            } else {
                childCount = i2 - 1;
            }
            arrayList2.clear();
        }
        return i;
    }

    /* renamed from: a */
    public static boolean m36566a(ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        if (arrayList.isEmpty() || arrayList2.isEmpty() || arrayList.get(0) != arrayList2.get(0)) {
            return true;
        }
        int min = Math.min(arrayList.size(), arrayList2.size());
        for (int i = 1; i < min; i++) {
            View view = arrayList.get(i);
            View view2 = arrayList2.get(i);
            if (view != view2) {
                return m36571a(view, view2);
            }
        }
        return arrayList2.size() == min;
    }

    /* renamed from: a */
    public static void m36570a(View view, ArrayList<View> arrayList) {
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            m36570a((View) parent, arrayList);
        }
        arrayList.add(view);
    }

    /* renamed from: a */
    public static boolean m36571a(View view, View view2) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        int childCount = viewGroup.getChildCount();
        if (Build.VERSION.SDK_INT >= 21 && view.getZ() != view2.getZ()) {
            return view.getZ() > view2.getZ();
        }
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(ViewGroupUtils.m36456a(viewGroup, i));
            if (childAt == view) {
                return false;
            }
            if (childAt == view2) {
                return true;
            }
        }
        return true;
    }
}
