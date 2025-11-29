package com.seven.movie.commonres.widget.marquee;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.common.use.delayclick.HOnClickListener;
import java.util.List;

interface MarqueeLayoutHelper<T> {
    void setCloseClickListener(HOnClickListener hOnClickListener);

    void setData(List<T> list);

    void setData(List<T> list, int i);

    void setDefaultItemPadding(Rect rect);

    void setItemClick(MarqueeItemClick<T> marqueeItemClick);

    void setLayoutManager(LayoutManager layoutManager);

    void setLeftViewIcon(int i);

    void setLeftViewShow(boolean z);

    void setMarqueeProvider(MarqueeProvider<T> marqueeProvider);

    void setRightViewShow(boolean z);
}
