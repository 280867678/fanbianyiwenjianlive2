package com.one.cucumber.video;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.SwitchVideoModel;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.video.model.VideoClarity;
import java.util.List;

/* renamed from: com.one.cucumber.video.a */
/* loaded from: classes4.dex */
public class View$OnClickListenerC10809a extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    private View f36826a;

    /* renamed from: b */
    private LinearLayout f36827b;

    /* renamed from: c */
    private final Context f36828c;

    /* renamed from: d */
    private int f36829d;

    /* renamed from: e */
    private int f36830e;

    /* renamed from: f */
    private AbstractC10823d f36831f;

    public View$OnClickListenerC10809a(Context context) {
        super(context);
        this.f36828c = context;
        m35734a(context);
    }

    /* renamed from: a */
    public void m35734a(Context context) {
        View inflate = LinearLayout.inflate(context, C8607R.C8611layout.clarity_layout, null);
        setWidth(-1);
        setHeight(-1);
        setContentView(inflate);
        setBackgroundDrawable(null);
        setClippingEnabled(false);
        m35733a(inflate);
        m35729b();
    }

    /* renamed from: a */
    private void m35733a(View view) {
        this.f36826a = view.findViewById(C8607R.C8610id.blank_zone);
        this.f36827b = (LinearLayout) view.findViewById(C8607R.C8610id.ll_content);
    }

    /* renamed from: b */
    private void m35729b() {
        this.f36826a.setOnClickListener(this);
    }

    /* renamed from: a */
    public int m35736a() {
        return this.f36830e;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.blank_zone) {
            dismiss();
        }
    }

    /* renamed from: a */
    public void m35735a(int i) {
        this.f36829d = i;
        if (this.f36827b != null) {
            int i2 = 0;
            while (i2 < this.f36827b.getChildCount()) {
                this.f36827b.getChildAt(i2).setSelected(i == i2);
                i2++;
            }
        }
    }

    /* renamed from: a */
    public void m35730a(final List<SwitchVideoModel> list, int i) {
        this.f36827b.removeAllViews();
        this.f36829d = i;
        this.f36830e = list.size();
        final int i2 = 0;
        while (i2 < list.size()) {
            TextView textView = (TextView) LayoutInflater.from(this.f36828c).inflate(C8607R.C8611layout.change_video_clarity, (ViewGroup) this.f36827b, false);
            list.get(i2).setClarityIndex(i2);
            textView.setTag(Integer.valueOf(i2));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (View$OnClickListenerC10809a.this.f36831f != null) {
                        int intValue = ((Integer) view.getTag()).intValue();
                        if (intValue != View$OnClickListenerC10809a.this.f36829d) {
                            UserInfoBean l = C10633an.m36595a().m36558l();
                            int isExpired = l != null ? l.getIsExpired() : 0;
                            if (VideoClarity.TYPE_1080P.getType() != ((SwitchVideoModel) list.get(i2)).getType() || isExpired == 1) {
                                int i3 = 0;
                                while (i3 < View$OnClickListenerC10809a.this.f36827b.getChildCount()) {
                                    View$OnClickListenerC10809a.this.f36827b.getChildAt(i3).setSelected(intValue == i3);
                                    i3++;
                                }
                                View$OnClickListenerC10809a.this.f36831f.mo35682a((SwitchVideoModel) list.get(intValue));
                                View$OnClickListenerC10809a.this.f36829d = intValue;
                            } else {
                                View$OnClickListenerC10809a.this.f36831f.mo35683a();
                                C10650ay.m36465b(C8607R.string.pay_txt_no_vip_not_allow_player_vip, 0);
                                return;
                            }
                        } else {
                            View$OnClickListenerC10809a.this.f36831f.mo35683a();
                        }
                    }
                    View$OnClickListenerC10809a.this.dismiss();
                }
            });
            textView.setText(list.get(i2).getNameAndClarity());
            textView.setSelected(i2 == i);
            this.f36827b.addView(textView);
            i2++;
        }
    }

    public void setOnClarityCheckedListener(AbstractC10823d dVar) {
        this.f36831f = dVar;
    }
}
