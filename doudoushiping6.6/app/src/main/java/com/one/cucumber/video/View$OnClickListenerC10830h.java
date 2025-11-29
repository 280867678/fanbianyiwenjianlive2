package com.one.cucumber.video;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.SwitchVideoModel;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10712p;
import com.one.cucumber.video.model.PlaySpeed;
import com.one.cucumber.video.model.VideoClarity;
import com.one.cucumber.video.p301a.AbstractC10812b;
import com.one.cucumber.widget.main.NestRadioGroup;
import java.util.List;

/* renamed from: com.one.cucumber.video.h */
/* loaded from: classes4.dex */
public class View$OnClickListenerC10830h extends PopupWindow implements View.OnClickListener, SeekBar.OnSeekBarChangeListener, NestRadioGroup.AbstractC11073b {

    /* renamed from: a */
    private View f36892a;

    /* renamed from: b */
    private ImageView f36893b;

    /* renamed from: c */
    private ImageView f36894c;

    /* renamed from: d */
    private ViewGroup f36895d;

    /* renamed from: e */
    private ViewGroup f36896e;

    /* renamed from: f */
    private ViewGroup f36897f;

    /* renamed from: g */
    private NestRadioGroup f36898g;

    /* renamed from: h */
    private ViewGroup f36899h;

    /* renamed from: i */
    private LinearLayout f36900i;

    /* renamed from: j */
    private SeekBar f36901j;

    /* renamed from: k */
    private final Context f36902k;

    /* renamed from: l */
    private final boolean f36903l;

    /* renamed from: m */
    private boolean f36904m = false;

    /* renamed from: n */
    private AbstractC10812b f36905n;

    /* renamed from: o */
    private int f36906o;

    /* renamed from: p */
    private int f36907p;

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    public View$OnClickListenerC10830h(Context context, boolean z) {
        super(context);
        this.f36902k = context;
        this.f36903l = z;
        m35656a(context);
    }

    /* renamed from: a */
    public void m35656a(Context context) {
        View inflate = LinearLayout.inflate(context, C8607R.C8611layout.layout_video_more_setting, null);
        setWidth(-1);
        setHeight(-1);
        setContentView(inflate);
        setBackgroundDrawable(null);
        setClippingEnabled(false);
        m35655a(inflate);
        m35645c();
    }

    /* renamed from: a */
    private void m35655a(View view) {
        this.f36892a = view.findViewById(C8607R.C8610id.blank_zone);
        this.f36895d = (ViewGroup) view.findViewById(C8607R.C8610id.btn_video_cast_screen);
        this.f36893b = (ImageView) view.findViewById(C8607R.C8610id.iv_video_download);
        this.f36894c = (ImageView) view.findViewById(C8607R.C8610id.iv_video_like);
        this.f36896e = (ViewGroup) view.findViewById(C8607R.C8610id.btn_video_download);
        this.f36897f = (ViewGroup) view.findViewById(C8607R.C8610id.btn_video_like);
        this.f36898g = (NestRadioGroup) view.findViewById(C8607R.C8610id.radio_group_speed);
        this.f36899h = (ViewGroup) view.findViewById(C8607R.C8610id.clarity_root_zone);
        this.f36900i = (LinearLayout) view.findViewById(C8607R.C8610id.ll_clarity_zone);
        this.f36901j = (SeekBar) view.findViewById(C8607R.C8610id.seek_bar_brightness);
    }

    /* renamed from: c */
    private void m35645c() {
        this.f36892a.setOnClickListener(this);
        this.f36895d.setOnClickListener(this);
        this.f36896e.setOnClickListener(this);
        this.f36897f.setOnClickListener(this);
        this.f36898g.setOnCheckedChangeListener(this);
        this.f36901j.setOnSeekBarChangeListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC10812b bVar;
        if (view.getId() == C8607R.C8610id.blank_zone) {
            dismiss();
        } else if (view.getId() == C8607R.C8610id.btn_video_cast_screen) {
            AbstractC10812b bVar2 = this.f36905n;
            if (bVar2 != null) {
                bVar2.mo35726a();
            }
            dismiss();
        } else if (view.getId() == C8607R.C8610id.btn_video_download) {
            AbstractC10812b bVar3 = this.f36905n;
            if (bVar3 != null) {
                bVar3.mo35722b();
            }
        } else if (view.getId() == C8607R.C8610id.btn_video_like && (bVar = this.f36905n) != null) {
            bVar.mo35721c();
        }
    }

    @Override // com.one.cucumber.widget.main.NestRadioGroup.AbstractC11073b
    public void onCheckedChanged(NestRadioGroup nestRadioGroup, int i) {
        PlaySpeed playSpeed = PlaySpeed.NORMAL;
        if (i == C8607R.C8610id.rb_slow) {
            playSpeed = PlaySpeed.SLOW;
        } else if (i == C8607R.C8610id.rb_normal) {
            playSpeed = PlaySpeed.NORMAL;
        } else if (i == C8607R.C8610id.rb_fast) {
            playSpeed = PlaySpeed.FAST;
        } else if (i == C8607R.C8610id.rb_faster) {
            playSpeed = PlaySpeed.FASTER;
        } else if (i == C8607R.C8610id.rb_fastest) {
            playSpeed = PlaySpeed.FASTEST;
        }
        AbstractC10812b bVar = this.f36905n;
        if (bVar != null) {
            bVar.mo35723a(playSpeed);
        }
    }

    /* renamed from: a */
    private void m35651a(PlaySpeed playSpeed) {
        if (playSpeed != null) {
            this.f36898g.setOnCheckedChangeListener(null);
            int i = C8607R.C8610id.rb_normal;
            int i2 = C108322.f36911a[playSpeed.ordinal()];
            if (i2 == 1) {
                i = C8607R.C8610id.rb_slow;
            } else if (i2 == 2) {
                i = C8607R.C8610id.rb_normal;
            } else if (i2 == 3) {
                i = C8607R.C8610id.rb_fast;
            } else if (i2 == 4) {
                i = C8607R.C8610id.rb_faster;
            } else if (i2 == 5) {
                i = C8607R.C8610id.rb_fastest;
            }
            this.f36898g.m34800a(i);
            this.f36898g.setOnCheckedChangeListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.video.h$2 */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C108322 {

        /* renamed from: a */
        static final /* synthetic */ int[] f36911a = new int[PlaySpeed.values().length];

        static {
            try {
                f36911a[PlaySpeed.SLOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36911a[PlaySpeed.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36911a[PlaySpeed.FAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36911a[PlaySpeed.FASTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36911a[PlaySpeed.FASTEST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    private void m35658a(float f) {
        if (f > 0.0f && f <= 1.0f) {
            this.f36901j.setOnSeekBarChangeListener(null);
            this.f36901j.setProgress((int) (f * 100.0f));
            this.f36901j.setOnSeekBarChangeListener(this);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        AbstractC10812b bVar;
        if (z && (bVar = this.f36905n) != null) {
            bVar.mo35725a((i * 1.0f) / 100.0f);
        }
    }

    public void setOnPlayerConfigChangedListener(AbstractC10812b bVar) {
        this.f36905n = bVar;
    }

    /* renamed from: a */
    public void m35654a(VideoPlayer videoPlayer) {
        m35651a(PlaySpeed.from(videoPlayer.getSpeed()));
        m35658a(videoPlayer.getScreenBrightness());
        if (C10712p.m36126a(videoPlayer.getMovId())) {
            this.f36893b.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
            this.f36904m = true;
        } else {
            this.f36893b.setImageResource(C8607R.C8609drawable.ic_download_secreen);
            this.f36904m = false;
        }
        if (this.f36903l) {
            this.f36899h.setVisibility(8);
            this.f36896e.setVisibility(8);
            this.f36897f.setVisibility(8);
            return;
        }
        this.f36899h.setVisibility(0);
        if (videoPlayer.m35800c()) {
            this.f36896e.setVisibility(8);
        } else {
            this.f36896e.setVisibility(0);
        }
        this.f36897f.setVisibility(0);
        m35649a(videoPlayer.m35875a());
    }

    /* renamed from: a */
    public void m35649a(boolean z) {
        this.f36894c.setImageResource(z ? C8607R.C8609drawable.common_icon_collect_selected : C8607R.C8609drawable.ic_common_icon_collect_white);
    }

    /* renamed from: b */
    public void m35646b(boolean z) {
        this.f36904m = z;
        this.f36893b.setImageResource(z ? C8607R.C8609drawable.common_shortvideo_icon_download_selected : C8607R.C8609drawable.ic_download_secreen);
    }

    /* renamed from: a */
    public boolean m35659a() {
        return this.f36904m;
    }

    /* renamed from: b */
    public int m35648b() {
        return this.f36907p;
    }

    /* renamed from: a */
    public void m35657a(int i) {
        this.f36906o = i;
        if (this.f36900i != null) {
            int i2 = 0;
            while (i2 < this.f36900i.getChildCount()) {
                this.f36900i.getChildAt(i2).setSelected(i == i2);
                i2++;
            }
        }
    }

    /* renamed from: a */
    public void m35650a(final List<SwitchVideoModel> list, int i) {
        this.f36906o = i;
        this.f36907p = list.size();
        this.f36900i.removeAllViews();
        final int i2 = 0;
        while (i2 < list.size()) {
            TextView textView = (TextView) LayoutInflater.from(this.f36902k).inflate(C8607R.C8611layout.change_video_clarity_item_hor, (ViewGroup) this.f36900i, false);
            list.get(i2).setClarityIndex(i2);
            textView.setTag(Integer.valueOf(i2));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.video.h.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int intValue;
                    if (!(View$OnClickListenerC10830h.this.f36905n == null || (intValue = ((Integer) view.getTag()).intValue()) == View$OnClickListenerC10830h.this.f36906o)) {
                        UserInfoBean l = C10633an.m36595a().m36558l();
                        int isExpired = l != null ? l.getIsExpired() : 0;
                        if (VideoClarity.TYPE_1080P.getType() != ((SwitchVideoModel) list.get(i2)).getType() || isExpired == 1) {
                            int i3 = 0;
                            while (i3 < View$OnClickListenerC10830h.this.f36900i.getChildCount()) {
                                View$OnClickListenerC10830h.this.f36900i.getChildAt(i3).setSelected(intValue == i3);
                                i3++;
                            }
                            View$OnClickListenerC10830h.this.f36905n.mo35724a((SwitchVideoModel) list.get(intValue));
                            View$OnClickListenerC10830h.this.f36906o = intValue;
                        } else {
                            C10650ay.m36465b(C8607R.string.pay_txt_no_vip_not_allow_player_vip, 0);
                            return;
                        }
                    }
                    View$OnClickListenerC10830h.this.dismiss();
                }
            });
            textView.setText(list.get(i2).getNameAndClarity());
            textView.setSelected(i2 == i);
            this.f36900i.addView(textView);
            i2++;
        }
    }
}
