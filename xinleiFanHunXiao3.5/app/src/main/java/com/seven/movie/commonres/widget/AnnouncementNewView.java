package com.seven.movie.commonres.widget;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.common.use.util.ArrayUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.utils.AnimationUtil;
import com.seven.movie.commonres.widget.marquee.MarqueeLayout;
import java.util.List;

/* loaded from: classes10.dex */
public class AnnouncementNewView extends FrameLayout {
    private OnItemClick onItemClick;
    private MarqueeLayout<String> tvVideoADMsg;

    /* loaded from: classes10.dex */
    public interface OnItemClick {
        void itemClick(int i);
    }

    public AnnouncementNewView(@NonNull Context context) {
        super(context);
    }

    public AnnouncementNewView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        View inflate = LayoutInflater.from(context).inflate(C4053R.C4060layout.view_new_announcement, (ViewGroup) null, true);
        addView(inflate);
        this.tvVideoADMsg = (MarqueeLayout) inflate.findViewById(C4053R.C4058id.tv_video_type_msg);
        this.tvVideoADMsg.setRightViewShow(false);
        this.tvVideoADMsg.setLeftViewShow(false);
        this.tvVideoADMsg.setMarqueeProvider($$Lambda$AnnouncementNewView$uNGlN6Kxyh5vaz1IrTaLpjKiM3Y.INSTANCE);
        this.tvVideoADMsg.setBackgroundColor(ContextCompat.getColor(getContext(), C4053R.C4056color.black_transparent_60));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initView$0(String str, View view, int i) {
        TextView textView = (TextView) view;
        textView.setTextSize(2, 10.0f);
        textView.setTextColor(ContextCompat.getColor(AppManager.getAppManager().getTopActivity(), C4053R.C4056color.marqueeview_new_text));
        textView.setText(str);
    }

    public void addContent(List<String> list) {
        if (ArrayUtils.isEmpty(list)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.tvVideoADMsg.setData(list);
    }

    public void hideView() {
        AnimationUtil.setStopAlphaAnimation(this);
        new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.commonres.widget.-$$Lambda$AnnouncementNewView$xrm7ZlsRjWr2YsN17GMJhKRQLXA
            @Override // java.lang.Runnable
            public final void run() {
                AnnouncementNewView.this.lambda$hideView$1$AnnouncementNewView();
            }
        }, 300L);
    }

    public /* synthetic */ void lambda$hideView$1$AnnouncementNewView() {
        setVisibility(8);
    }

    public void setOnItemClick(OnItemClick onItemClick) {
        this.onItemClick = onItemClick;
    }

    public void release() {
        this.tvVideoADMsg.release();
    }
}
