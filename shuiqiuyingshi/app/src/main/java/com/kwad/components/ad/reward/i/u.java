package com.kwad.components.ad.reward.i;

import android.app.DialogFragment;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.reward.m;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class u extends d implements View.OnClickListener {

    /* renamed from: a */
    private AdTemplate f2018a;

    /* renamed from: b */
    private LayoutInflater f2019b;
    private ViewGroup c;
    private DialogFragment d;
    private ViewGroup e;
    private KSCornerImageView f;
    private TextView g;
    private TextView h;
    private TextView i;
    private TextView j;
    private ImageView k;
    private View l;
    private View m;
    private Context n;
    private m.a o;

    public u(DialogFragment dialogFragment, AdTemplate adTemplate, LayoutInflater layoutInflater, ViewGroup viewGroup, m.a aVar) {
        this.d = dialogFragment;
        this.f2019b = layoutInflater;
        this.c = viewGroup;
        this.f2018a = adTemplate;
        this.o = aVar;
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.ksad_reward_time_close_dialog, viewGroup, false);
        this.e = viewGroup2;
        this.n = viewGroup2.getContext();
        c();
    }

    private SpannableString a(String str) {
        SpannableString spannableString = new SpannableString("再看" + str + "秒，即可获得奖励");
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(this.n.getResources().getColor(R.color.ksad_reward_main_color));
        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(this.n.getResources().getColor(R.color.ksad_reward_main_color));
        StyleSpan styleSpan = new StyleSpan(1);
        int length = spannableString.length();
        spannableString.setSpan(foregroundColorSpan, 2, length - 7, 34);
        spannableString.setSpan(foregroundColorSpan2, length - 2, length, 34);
        spannableString.setSpan(styleSpan, 0, length, 34);
        return spannableString;
    }

    private void c() {
        this.f = (KSCornerImageView) this.e.findViewById(R.id.ksad_reward_time_close_dialog_icon);
        this.g = (TextView) this.e.findViewById(R.id.ksad_reward_time_close_dialog_title);
        this.h = (TextView) this.e.findViewById(R.id.ksad_reward_time_close_dialog_desc);
        this.i = (TextView) this.e.findViewById(R.id.ksad_reward_time_close_dialog_play_time_tips);
        this.j = (TextView) this.e.findViewById(R.id.ksad_reward_time_close_dialog_detail);
        this.k = (ImageView) this.e.findViewById(R.id.ksad_reward_right_arrow);
        this.l = this.e.findViewById(R.id.ksad_reward_time_close_dialog_btn_deny);
        this.m = this.e.findViewById(R.id.ksad_reward_time_close_dialog_btn_continue);
        this.l.setOnClickListener(this);
        this.m.setOnClickListener(this);
        this.f.setOnClickListener(this);
        this.g.setOnClickListener(this);
        this.h.setOnClickListener(this);
        this.j.setOnClickListener(this);
        this.k.setOnClickListener(this);
    }

    @Override // com.kwad.components.ad.reward.i.d
    public final ViewGroup a() {
        return this.e;
    }

    public final void a(m.c cVar) {
        KSImageLoader.loadAppIcon(this.f, cVar.g(), this.f2018a, 12);
        this.g.setText(cVar.b());
        this.h.setText(cVar.h());
        this.i.setText(a(cVar.j));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        m.a aVar;
        if (view.equals(this.l)) {
            this.d.dismiss();
            m.a aVar2 = this.o;
            if (aVar2 == null) {
                return;
            }
            aVar2.a(false);
        } else if (view.equals(this.m)) {
            this.d.dismiss();
            m.a aVar3 = this.o;
            if (aVar3 == null) {
                return;
            }
            aVar3.b();
        } else if ((!view.equals(this.j) && !view.equals(this.k)) || (aVar = this.o) == null) {
        } else {
            aVar.a(131, 2);
        }
    }
}
