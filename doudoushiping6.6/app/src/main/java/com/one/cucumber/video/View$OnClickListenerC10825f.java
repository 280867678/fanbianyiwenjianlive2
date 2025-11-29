package com.one.cucumber.video;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.video.model.PlaySpeed;

/* renamed from: com.one.cucumber.video.f */
/* loaded from: classes4.dex */
public class View$OnClickListenerC10825f extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    private View f36873a;

    /* renamed from: b */
    private LinearLayout f36874b;

    /* renamed from: c */
    private final Context f36875c;

    /* renamed from: d */
    private PlaySpeed f36876d = PlaySpeed.NORMAL;

    /* renamed from: e */
    private AbstractC10824e f36877e;

    public View$OnClickListenerC10825f(Context context) {
        super(context);
        this.f36875c = context;
        m35678a(context);
    }

    /* renamed from: a */
    public void m35678a(Context context) {
        View inflate = LinearLayout.inflate(context, C8607R.C8611layout.layout_play_speed, null);
        setWidth(-1);
        setHeight(-1);
        setContentView(inflate);
        setBackgroundDrawable(null);
        setClippingEnabled(false);
        m35677a(inflate);
        m35679a();
        m35673a(PlaySpeed.values());
    }

    /* renamed from: a */
    private void m35677a(View view) {
        this.f36873a = view.findViewById(C8607R.C8610id.blank_zone);
        this.f36874b = (LinearLayout) view.findViewById(C8607R.C8610id.ll_content);
    }

    /* renamed from: a */
    private void m35679a() {
        this.f36873a.setOnClickListener(this);
    }

    /* renamed from: a */
    public void m35673a(PlaySpeed[] playSpeedArr) {
        this.f36874b.removeAllViews();
        for (int i = 0; i < playSpeedArr.length; i++) {
            TextView textView = (TextView) LayoutInflater.from(this.f36875c).inflate(C8607R.C8611layout.item_play_speed, (ViewGroup) this.f36874b, false);
            PlaySpeed playSpeed = playSpeedArr[i];
            textView.setTag(playSpeedArr[i]);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.f.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (View$OnClickListenerC10825f.this.f36877e != null) {
                        PlaySpeed playSpeed2 = (PlaySpeed) view.getTag();
                        if (playSpeed2 != View$OnClickListenerC10825f.this.f36876d) {
                            View$OnClickListenerC10825f.this.f36876d = playSpeed2;
                            View$OnClickListenerC10825f.this.m35672b();
                            View$OnClickListenerC10825f.this.f36877e.mo35680a(playSpeed2);
                        } else {
                            View$OnClickListenerC10825f.this.f36877e.mo35681a();
                        }
                    }
                    View$OnClickListenerC10825f.this.dismiss();
                }
            });
            textView.setText(playSpeed.getDisplaySpeed());
            textView.setSelected(playSpeed == this.f36876d);
            this.f36874b.addView(textView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m35672b() {
        if (this.f36874b != null) {
            for (int i = 0; i < this.f36874b.getChildCount(); i++) {
                TextView textView = (TextView) this.f36874b.getChildAt(i);
                textView.setSelected(((PlaySpeed) textView.getTag()) == this.f36876d);
            }
        }
    }

    /* renamed from: a */
    public void m35674a(PlaySpeed playSpeed) {
        this.f36876d = playSpeed;
        m35672b();
    }

    public void setOnPlaySpeedChangedListener(AbstractC10824e eVar) {
        this.f36877e = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.blank_zone) {
            dismiss();
        }
    }
}
