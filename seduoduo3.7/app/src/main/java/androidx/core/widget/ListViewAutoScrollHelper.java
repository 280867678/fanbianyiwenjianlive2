package androidx.core.widget;

import android.widget.ListView;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class ListViewAutoScrollHelper extends AutoScrollHelper {

    /* renamed from: s */
    public final ListView f3804s;

    public ListViewAutoScrollHelper(@NonNull ListView listView) {
        super(listView);
        this.f3804s = listView;
    }

    @Override // androidx.core.widget.AutoScrollHelper
    /* renamed from: a */
    public void mo39254a(int i, int i2) {
        ListViewCompat.m39251b(this.f3804s, i2);
    }

    @Override // androidx.core.widget.AutoScrollHelper
    /* renamed from: a */
    public boolean mo39255a(int i) {
        return false;
    }

    @Override // androidx.core.widget.AutoScrollHelper
    /* renamed from: b */
    public boolean mo39253b(int i) {
        ListView listView = this.f3804s;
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
