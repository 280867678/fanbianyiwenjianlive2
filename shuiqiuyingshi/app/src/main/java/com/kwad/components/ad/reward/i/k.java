package com.kwad.components.ad.reward.i;

import android.app.DialogFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.kwad.components.ad.reward.m;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class k extends d implements View.OnClickListener {

    /* renamed from: a */
    private AdTemplate f1993a;

    /* renamed from: b */
    private DialogFragment f1994b;
    private ViewGroup c;
    private KSCornerImageView d;
    private TextView e;
    private TextView f;
    private TextView g;
    private View h;
    private View i;
    private View j;
    private View k;
    private m.a l;

    public k(DialogFragment dialogFragment, AdTemplate adTemplate, LayoutInflater layoutInflater, ViewGroup viewGroup, m.a aVar) {
        this.f1994b = dialogFragment;
        this.f1993a = adTemplate;
        this.l = aVar;
        this.c = (ViewGroup) layoutInflater.inflate(R.layout.ksad_reward_jinniu_dialog, viewGroup, false);
        c();
    }

    private void c() {
        this.d = (KSCornerImageView) this.c.findViewById(R.id.ksad_reward_jinniu_dialog_icon);
        this.e = (TextView) this.c.findViewById(R.id.ksad_reward_jinniu_dialog_title);
        this.f = (TextView) this.c.findViewById(R.id.ksad_reward_jinniu_dialog_desc);
        this.g = (TextView) this.c.findViewById(R.id.ksad_reward_jinniu_dialog_play_time_tips);
        this.h = this.c.findViewById(R.id.ksad_reward_jinniu_dialog_detail);
        this.i = this.c.findViewById(R.id.ksad_reward_jinniu_dialog_btn_close);
        this.j = this.c.findViewById(R.id.ksad_reward_jinniu_dialog_btn_deny);
        this.k = this.c.findViewById(R.id.ksad_reward_jinniu_dialog_btn_continue);
        this.i.setOnClickListener(this);
        this.j.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.f.setOnClickListener(this);
        this.h.setOnClickListener(this);
    }

    @Override // com.kwad.components.ad.reward.i.d
    public final ViewGroup a() {
        return this.c;
    }

    public final void a(m.c cVar) {
        KSImageLoader.loadAppIcon(this.d, cVar.g(), this.f1993a, 4);
        this.e.setText(cVar.b());
        this.f.setText(cVar.h());
        this.g.setText(cVar.i());
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        m.a aVar;
        if (view.equals(this.i)) {
            this.f1994b.dismiss();
            m.a aVar2 = this.l;
            if (aVar2 == null) {
                return;
            }
            aVar2.b();
        } else if (view.equals(this.j)) {
            this.f1994b.dismiss();
            m.a aVar3 = this.l;
            if (aVar3 == null) {
                return;
            }
            aVar3.a(false);
        } else if (view.equals(this.k)) {
            this.f1994b.dismiss();
            m.a aVar4 = this.l;
            if (aVar4 == null) {
                return;
            }
            aVar4.b();
        } else if (view.equals(this.d)) {
            m.a aVar5 = this.l;
            if (aVar5 == null) {
                return;
            }
            aVar5.a(127, 2);
        } else if (view.equals(this.e)) {
            m.a aVar6 = this.l;
            if (aVar6 == null) {
                return;
            }
            aVar6.a(128, 2);
        } else if (view.equals(this.f)) {
            m.a aVar7 = this.l;
            if (aVar7 == null) {
                return;
            }
            aVar7.a(TsExtractor.TS_STREAM_TYPE_AC3, 2);
        } else if (!view.equals(this.h) || (aVar = this.l) == null) {
        } else {
            aVar.a(131, 2);
        }
    }
}
