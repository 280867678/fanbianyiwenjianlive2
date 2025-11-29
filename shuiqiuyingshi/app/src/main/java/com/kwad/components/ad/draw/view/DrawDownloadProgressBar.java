package com.kwad.components.ad.draw.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.kwad.components.core.page.widget.TextProgressBar;
import com.kwad.sdk.R;
import com.kwad.sdk.b.kwai.a;

/* loaded from: classes6.dex */
public class DrawDownloadProgressBar extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private Context f1442a;

    /* renamed from: b  reason: collision with root package name */
    private TextProgressBar f1443b;
    private View c;

    public DrawDownloadProgressBar(Context context) {
        super(context);
        a(context);
    }

    public DrawDownloadProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public DrawDownloadProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }

    private void a(Context context) {
        this.f1442a = context;
        inflate(context, R.layout.ksad_draw_download_bar, this);
        this.f1443b = (TextProgressBar) findViewById(R.id.ksad_download_progress);
        View findViewById = findViewById(R.id.ksad_download_progress_cover);
        this.c = findViewById;
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.draw.view.DrawDownloadProgressBar.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DrawDownloadProgressBar.this.performClick();
            }
        });
    }

    public final void a(String str, int i) {
        View view;
        int i2;
        if (i == 0 || i == getMax()) {
            view = this.c;
            i2 = 0;
        } else {
            view = this.c;
            i2 = 8;
        }
        view.setVisibility(i2);
        this.f1443b.a(str, i);
    }

    public int getMax() {
        return this.f1443b.getMax();
    }

    public void setTextColor(int i) {
        this.f1443b.setTextColor(i);
    }

    public void setTextSize(int i) {
        this.f1443b.setTextDimen(a.a(getContext(), i));
    }
}
