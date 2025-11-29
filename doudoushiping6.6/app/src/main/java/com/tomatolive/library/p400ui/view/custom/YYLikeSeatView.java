package com.tomatolive.library.p400ui.view.custom;

import android.content.Context;
import android.support.p019v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.C3697q;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.p400ui.view.widget.progress.YYLikeSeatProgressView;

/* renamed from: com.tomatolive.library.ui.view.custom.YYLikeSeatView */
/* loaded from: classes5.dex */
public class YYLikeSeatView extends RelativeLayout {
    private boolean isStop;
    private TextView tvSendName;
    private YYLikeSeatProgressView yyLikeSeatProgressView;

    /* renamed from: com.tomatolive.library.ui.view.custom.YYLikeSeatView$OnProgressListener */
    /* loaded from: classes5.dex */
    public interface OnProgressListener {
        void onFinish();

        void onStart(boolean z, String str);
    }

    public YYLikeSeatView(Context context) {
        this(context, null);
    }

    public YYLikeSeatView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public YYLikeSeatView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
        initListener();
    }

    private void initListener() {
        this.yyLikeSeatProgressView.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.custom.-$$Lambda$YYLikeSeatView$S84yQv-DEEoQkgpYqEkRRs77BAM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YYLikeSeatView.this.lambda$initListener$0$YYLikeSeatView(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$YYLikeSeatView(View view) {
        if (!this.isStop) {
            this.yyLikeSeatProgressView.startAnim(false);
        }
    }

    public void stopClick(boolean z) {
        this.isStop = z;
    }

    private void initView() {
        inflate(getContext(), C14375R.C14379layout.fq_yy_like_seat_view, this);
        setBackground(ContextCompat.getDrawable(getContext(), C14375R.C14377drawable.fq_achieve_bg_shape_white_round_corner));
        setPadding(C3697q.m58303a(10.0f), C3697q.m58303a(10.0f), C3697q.m58303a(10.0f), C3697q.m58303a(10.0f));
        this.tvSendName = (TextView) findViewById(C14375R.C14378id.tv_name);
        this.yyLikeSeatProgressView = (YYLikeSeatProgressView) findViewById(C14375R.C14378id.progress);
    }

    public void setTargetName(String str) {
        this.tvSendName.setText(getResources().getString(C14375R.string.fq_yy_send_like, str));
    }

    public void setUserId(String str) {
        this.yyLikeSeatProgressView.setUserId(str);
    }

    public void setLikeCount(String str) {
        this.yyLikeSeatProgressView.setCurrentText(getResources().getString(C14375R.string.fq_yy_click_like, str));
    }

    public void startAnim() {
        this.yyLikeSeatProgressView.startAnim(true);
    }

    public void setListener(OnProgressListener onProgressListener) {
        this.yyLikeSeatProgressView.setListener(onProgressListener);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.yyLikeSeatProgressView.setVisibility(i);
    }

    public void onRelease() {
        this.yyLikeSeatProgressView.onRelease();
    }
}
