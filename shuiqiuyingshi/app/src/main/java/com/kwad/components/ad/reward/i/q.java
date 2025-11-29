package com.kwad.components.ad.reward.i;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kwad.components.core.widget.KsStyledTextButton;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public final class q extends d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private ViewGroup f2014a;

    /* renamed from: b  reason: collision with root package name */
    private KsStyledTextButton f2015b;
    private View c;
    private com.kwad.components.ad.reward.e.b d;

    public q(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        this.f2014a = (ViewGroup) layoutInflater.inflate(R.layout.ksad_play_again_dialog, viewGroup, false);
        c();
    }

    private void c() {
        this.f2015b = (KsStyledTextButton) this.f2014a.findViewById(R.id.ksad_play_again_btn_action);
        this.c = this.f2014a.findViewById(R.id.ksad_play_again_btn_exit);
        this.f2015b.setOnClickListener(this);
        this.c.setOnClickListener(this);
    }

    @Override // com.kwad.components.ad.reward.i.d
    public final ViewGroup a() {
        return this.f2014a;
    }

    public final void a(com.kwad.components.ad.reward.e.b bVar) {
        this.d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.d == null) {
            return;
        }
        if (view.equals(this.f2015b)) {
            this.d.onPlayAgainClick();
        } else if (!view.equals(this.c)) {
        } else {
            this.d.h();
        }
    }
}
