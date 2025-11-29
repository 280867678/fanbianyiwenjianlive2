package androidx.core.widget;

import android.widget.ListView;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.widget.g */
/* loaded from: classes.dex */
public class ListViewAutoScrollHelper extends AutoScrollHelper {

    /* renamed from: l */
    private final ListView f5715l;

    @Override // androidx.core.widget.AutoScrollHelper
    /* renamed from: e */
    public boolean mo38172e(int i) {
        return false;
    }

    public ListViewAutoScrollHelper(@NonNull ListView listView) {
        super(listView);
        this.f5715l = listView;
    }

    @Override // androidx.core.widget.AutoScrollHelper
    /* renamed from: a */
    public void mo38173a(int i, int i2) {
        ListViewCompat.m38170a(this.f5715l, i2);
    }

    @Override // androidx.core.widget.AutoScrollHelper
    /* renamed from: f */
    public boolean mo38171f(int i) {
        ListView listView = this.f5715l;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i2 = firstVisiblePosition + childCount;
        if (i > 0) {
            if (i2 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else if (i >= 0) {
            return false;
        } else {
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }
}
