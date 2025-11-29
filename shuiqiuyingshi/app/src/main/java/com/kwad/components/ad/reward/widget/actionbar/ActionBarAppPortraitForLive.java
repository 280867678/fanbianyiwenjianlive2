package com.kwad.components.ad.reward.widget.actionbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.kwad.components.ad.reward.l;
import com.kwad.components.ad.widget.DownloadProgressView;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.c.a.b;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.c;
import com.kwad.sdk.widget.f;

/* loaded from: classes6.dex */
public class ActionBarAppPortraitForLive extends LinearLayout implements c {

    /* renamed from: a  reason: collision with root package name */
    private AdTemplate f2308a;

    /* renamed from: b  reason: collision with root package name */
    private a f2309b;
    private DownloadProgressView c;
    private b d;
    private l e;

    /* loaded from: classes6.dex */
    public interface a {
        void a(boolean z);
    }

    public ActionBarAppPortraitForLive(Context context) {
        this(context, null);
    }

    public ActionBarAppPortraitForLive(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionBarAppPortraitForLive(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }

    private void a() {
        inflate(getContext(), R.layout.ksad_video_play_bar_app_portrait_for_live, this);
        this.c = (DownloadProgressView) findViewById(R.id.ksad_reward_app_download_btn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view, final boolean z) {
        com.kwad.components.core.c.a.a.a(new a.C0278a(view.getContext()).a(this.f2308a).a(this.d).a(true).a(this.e.j.i()).a(view == this.c ? 1 : 2).a(new a.b() { // from class: com.kwad.components.ad.reward.widget.actionbar.ActionBarAppPortraitForLive.2
            @Override // com.kwad.components.core.c.a.a.b
            public final void a() {
                if (ActionBarAppPortraitForLive.this.f2309b != null) {
                    ActionBarAppPortraitForLive.this.f2309b.a(z);
                }
            }
        }));
    }

    public final void a(l lVar, AdTemplate adTemplate, b bVar, a aVar) {
        this.e = lVar;
        this.f2308a = adTemplate;
        this.f2309b = aVar;
        this.d = bVar;
        this.c.a(adTemplate);
        if (this.d != null) {
            bVar.a(this.c.getAppDownloadListener());
            bVar.c(this.c.getAppDownloadListener());
        }
        setClickable(true);
        this.c.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.widget.actionbar.ActionBarAppPortraitForLive.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActionBarAppPortraitForLive.this.a(view, true);
            }
        });
        new f(this, this);
    }

    @Override // com.kwad.sdk.widget.c
    public final void a_(View view) {
        a(view, true);
    }

    @Override // com.kwad.sdk.widget.c
    public final void b(View view) {
        if (com.kwad.sdk.core.response.a.c.d(this.f2308a)) {
            a(view, false);
        }
    }
}
