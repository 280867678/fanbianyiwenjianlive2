package com.seven.movie.commonres.widget.marquee;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class MarqueeLayout<T> extends RelativeLayout implements MarqueeLayoutHelper<T> {
    MarqueeLayout<T>.MarqueeAdapter adapter;
    HOnClickListener closeClickListener;
    List<T> data;
    View letView;
    LinearLayoutManager linearLayoutManager;
    boolean loopState;
    int loopTimes;
    Handler mHandler;
    MarqueeItemClick<T> marqueeItemClick;
    MarqueeProvider<T> marqueeProvider;
    Rect paddingRect;
    RecyclerView recyclerView;
    View rightView;
    Runnable scrollRunnable;

    @Override // com.seven.movie.commonres.widget.marquee.MarqueeLayoutHelper
    public void setMarqueeProvider(MarqueeProvider<T> marqueeProvider) {
        this.marqueeProvider = marqueeProvider;
    }

    @Override // com.seven.movie.commonres.widget.marquee.MarqueeLayoutHelper
    public void setCloseClickListener(HOnClickListener hOnClickListener) {
        this.closeClickListener = hOnClickListener;
        View view = this.rightView;
        if (view != null) {
            view.setOnClickListener(hOnClickListener);
        }
    }

    @Override // com.seven.movie.commonres.widget.marquee.MarqueeLayoutHelper
    public void setRightViewShow(boolean z) {
        View view = this.rightView;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.seven.movie.commonres.widget.marquee.MarqueeLayoutHelper
    public void setLeftViewShow(boolean z) {
        View view = this.letView;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.seven.movie.commonres.widget.marquee.MarqueeLayoutHelper
    public void setLeftViewIcon(int i) {
        View view = this.letView;
        if (view != null) {
            ((ImageView) view).setImageResource(i);
        }
    }

    public MarqueeLayout(@NonNull Context context) {
        this(context, null);
    }

    public MarqueeLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MarqueeLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.loopState = false;
        this.loopTimes = 0;
        this.data = new ArrayList();
        this.paddingRect = new Rect(40, 0, 40, 0);
        this.scrollRunnable = new Runnable() { // from class: com.seven.movie.commonres.widget.marquee.MarqueeLayout.2
            @Override // java.lang.Runnable
            public void run() {
                MarqueeLayout marqueeLayout = MarqueeLayout.this;
                if (marqueeLayout.loopState) {
                    marqueeLayout.recyclerView.scrollBy(2, 0);
                    MarqueeLayout marqueeLayout2 = MarqueeLayout.this;
                    marqueeLayout2.mHandler.postDelayed(marqueeLayout2.scrollRunnable, 10L);
                }
            }
        };
        init(attributeSet);
    }

    private void init(AttributeSet attributeSet) {
        initLayout();
    }

    private void initLayout() {
        removeAllViews();
        int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 12.0f);
        int dpToPixel2 = (int) DeviceUtils.dpToPixel(getContext(), 8.0f);
        int dpToPixel3 = (int) DeviceUtils.dpToPixel(getContext(), 24.0f);
        int dpToPixel4 = (int) DeviceUtils.dpToPixel(getContext(), 4.0f);
        setPadding(dpToPixel, 0, dpToPixel, 0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        this.letView = new ImageView(getContext());
        this.letView.setId(View.generateViewId());
        layoutParams.addRule(9, -1);
        layoutParams.addRule(15);
        this.letView.setLayoutParams(layoutParams);
        ((ImageView) this.letView).setImageResource(C4053R.mipmap.home_notice_ic_horn);
        addView(this.letView);
        this.rightView = new ImageView(getContext());
        this.rightView.setId(View.generateViewId());
        this.rightView.setPadding(dpToPixel4, dpToPixel4, dpToPixel4, dpToPixel4);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(dpToPixel3, dpToPixel3);
        layoutParams2.addRule(11, -1);
        layoutParams2.addRule(15);
        this.rightView.setLayoutParams(layoutParams2);
        ((ImageView) this.rightView).setImageResource(C4053R.mipmap.common_toast_close_white);
        addView(this.rightView);
        this.rightView.setOnClickListener(this.closeClickListener);
        this.recyclerView = new RecyclerView(getContext());
        this.recyclerView.setPadding(dpToPixel2, 0, dpToPixel2, 0);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams3.addRule(15);
        layoutParams3.addRule(16, this.rightView.getId());
        layoutParams3.addRule(17, this.letView.getId());
        this.recyclerView.setLayoutParams(layoutParams3);
        addView(this.recyclerView);
        this.linearLayoutManager = new LinearLayoutManager(getContext(), 0, false) { // from class: com.seven.movie.commonres.widget.marquee.MarqueeLayout.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return true;
            }
        };
        this.recyclerView.setLayoutManager(this.linearLayoutManager);
        this.adapter = new MarqueeAdapter();
        this.recyclerView.setAdapter(this.adapter);
        this.mHandler = new Handler();
        this.scrollRunnable.run();
    }

    public void setLeftImageResource(int i) {
        View view = this.letView;
        if (view != null) {
            ((ImageView) view).setImageResource(i);
        }
    }

    public void setRightResource(int i) {
        View view = this.rightView;
        if (view != null) {
            ((ImageView) view).setImageResource(i);
        }
    }

    @Override // com.seven.movie.commonres.widget.marquee.MarqueeLayoutHelper
    public void setData(List<T> list, int i) {
        this.loopTimes = i;
        restData(list);
    }

    @Override // com.seven.movie.commonres.widget.marquee.MarqueeLayoutHelper
    public void setData(List<T> list) {
        this.loopTimes = 0;
        restData(list);
    }

    private void restData(List<T> list) {
        this.loopState = false;
        this.mHandler.removeCallbacks(this.scrollRunnable);
        this.data = list;
        this.adapter.notifyDataSetChanged();
        this.recyclerView.scrollToPosition(0);
        this.loopState = true;
        this.scrollRunnable.run();
    }

    public void release() {
        this.loopState = false;
        this.mHandler.removeCallbacks(this.scrollRunnable);
    }

    @Override // com.seven.movie.commonres.widget.marquee.MarqueeLayoutHelper
    public void setDefaultItemPadding(Rect rect) {
        this.paddingRect = rect;
    }

    @Override // com.seven.movie.commonres.widget.marquee.MarqueeLayoutHelper
    public void setItemClick(MarqueeItemClick<T> marqueeItemClick) {
        this.marqueeItemClick = marqueeItemClick;
    }

    public boolean checkInFrame(View view, Point point) {
        Rect rect = new Rect();
        view.getHitRect(rect);
        return rect.contains(point.x, point.y);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (checkInFrame(this.rightView, new Point((int) motionEvent.getX(), (int) motionEvent.getY()))) {
            this.rightView.callOnClick();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            motionEvent.setAction(0);
            this.recyclerView.dispatchTouchEvent(motionEvent);
            motionEvent.setAction(1);
            this.recyclerView.dispatchTouchEvent(motionEvent);
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.seven.movie.commonres.widget.marquee.MarqueeLayoutHelper
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        this.recyclerView.setLayoutManager(layoutManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes10.dex */
    public class MarqueeAdapter extends RecyclerView.Adapter<MarqueeLayout<T>.MarqueeAdapter.ViewHolder> {
        private MarqueeAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
            onBindViewHolder((ViewHolder) ((ViewHolder) viewHolder), i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public MarqueeLayout<T>.MarqueeAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            MarqueeProvider<T> marqueeProvider = MarqueeLayout.this.marqueeProvider;
            if (marqueeProvider == null || marqueeProvider.providerItemView() == null) {
                return new ViewHolder(createTextView(viewGroup));
            }
            return new ViewHolder(MarqueeLayout.this.marqueeProvider.providerItemView());
        }

        TextView createTextView(ViewGroup viewGroup) {
            TextView textView = new TextView(viewGroup.getContext());
            textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
            Rect rect = MarqueeLayout.this.paddingRect;
            textView.setPadding(rect.left, rect.top, rect.right, rect.bottom);
            textView.setTextColor(ContextCompat.getColor(viewGroup.getContext(), C4053R.C4056color.marquee_new_text_color));
            textView.setTextSize(12.0f);
            textView.setGravity(16);
            return textView;
        }

        public void onBindViewHolder(@NonNull MarqueeLayout<T>.MarqueeAdapter.ViewHolder viewHolder, int i) {
            int relativePosition = getRelativePosition(i);
            MarqueeLayout marqueeLayout = MarqueeLayout.this;
            MarqueeProvider<T> marqueeProvider = marqueeLayout.marqueeProvider;
            if (marqueeProvider != null) {
                marqueeProvider.setUpItem(marqueeLayout.data.get(relativePosition), viewHolder.itemView, relativePosition);
            } else if (marqueeLayout.data.get(relativePosition) instanceof String) {
                ((TextView) viewHolder.itemView).setText((String) MarqueeLayout.this.data.get(relativePosition));
            }
        }

        public int getRelativePosition(int i) {
            return i % MarqueeLayout.this.data.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            MarqueeLayout marqueeLayout = MarqueeLayout.this;
            if (marqueeLayout.loopTimes <= 0) {
                return marqueeLayout.data.size() == 0 ? 0 : Integer.MAX_VALUE;
            }
            return marqueeLayout.data.size() * MarqueeLayout.this.loopTimes;
        }

        /* loaded from: classes10.dex */
        public class ViewHolder extends RecyclerView.ViewHolder {
            public ViewHolder(@NonNull View view) {
                super(view);
                view.setOnClickListener(new HOnClickListener(1000) { // from class: com.seven.movie.commonres.widget.marquee.MarqueeLayout.MarqueeAdapter.ViewHolder.1
                    @Override // com.common.use.delayclick.HOnClickListener
                    public void onMultiClick(View view2) {
                        ViewHolder viewHolder = ViewHolder.this;
                        MarqueeAdapter marqueeAdapter = MarqueeAdapter.this;
                        if (MarqueeLayout.this.marqueeItemClick != null) {
                            int relativePosition = marqueeAdapter.getRelativePosition(viewHolder.getLayoutPosition());
                            MarqueeLayout marqueeLayout = MarqueeLayout.this;
                            marqueeLayout.marqueeItemClick.onItemClick(marqueeLayout.data.get(relativePosition), relativePosition);
                        }
                    }
                });
            }
        }
    }
}
