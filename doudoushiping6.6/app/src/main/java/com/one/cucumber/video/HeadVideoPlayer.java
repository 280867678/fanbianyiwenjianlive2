package com.one.cucumber.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.one.cucumber.C8607R;
import com.shuyu.gsyvideoplayer.C11665e;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge;

/* loaded from: classes4.dex */
public class HeadVideoPlayer extends VideoPlayer {

    /* renamed from: ai */
    private static final String f36434ai = "kajshciwebckjbwec-HeadVideoPlayer";

    /* renamed from: a */
    protected ImageView f36435a;

    /* renamed from: b */
    public C11665e f36436b;

    public HeadVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
        m35975J();
    }

    public HeadVideoPlayer(Context context) {
        super(context);
        m35975J();
    }

    public HeadVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m35975J();
    }

    /* renamed from: J */
    private void m35975J() {
        this.f36435a = (ImageView) findViewById(C8607R.C8610id.restart_or_pause);
        this.f36435a.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.-$$Lambda$HeadVideoPlayer$JI93aMxdqw5kY7mGiAY3JybjwsY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeadVideoPlayer.this.m35974a(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m35974a(View view) {
        clickStartIcon();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public GSYVideoViewBridge getGSYVideoManager() {
        if (this.f36436b == null) {
            this.f36436b = C11665e.m33028a(C11665e.m33031a().listener());
            this.f36436b.m33067c(getContext().getApplicationContext());
        }
        return this.f36436b;
    }
}
