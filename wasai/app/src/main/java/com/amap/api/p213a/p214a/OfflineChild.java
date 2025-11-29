package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.offlinemap.DownloadProgressView;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import com.wasai.apk.R;

/* renamed from: com.amap.api.a.a.fl */
/* loaded from: classes.dex */
public class OfflineChild implements View.OnClickListener {

    /* renamed from: b */
    private Context f9667b;

    /* renamed from: c */
    private TextView f9668c;

    /* renamed from: d */
    private TextView f9669d;

    /* renamed from: e */
    private ImageView f9670e;

    /* renamed from: f */
    private TextView f9671f;

    /* renamed from: g */
    private OfflineMapManager f9672g;

    /* renamed from: h */
    private OfflineMapCity f9673h;

    /* renamed from: k */
    private View f9676k;

    /* renamed from: l */
    private DownloadProgressView f9677l;

    /* renamed from: a */
    private int f9666a = 0;

    /* renamed from: i */
    private boolean f9674i = false;

    /* renamed from: j */
    private Handler f9675j = new Handler() { // from class: com.amap.api.a.a.fl.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            try {
                OfflineChild.this.m15154a(message.arg1, message.arg2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m15154a(int i, int i2) throws Exception {
        if (this.f9666a != 2 || i2 <= 3 || i2 >= 100) {
            this.f9677l.setVisibility(8);
        } else {
            this.f9677l.setVisibility(0);
            this.f9677l.setProgress(i2);
        }
        switch (i) {
            case -1:
                m15144e();
                return;
            case 0:
                if (this.f9666a == 1) {
                    this.f9670e.setVisibility(8);
                    this.f9671f.setText("下载中");
                    this.f9671f.setTextColor(Color.parseColor("#4287ff"));
                    return;
                }
                m15143e(i2);
                return;
            case 1:
                m15145d(i2);
                return;
            case 2:
                m15149b(i2);
                return;
            case 3:
                m15147c(i2);
                return;
            case 4:
                m15142f();
                return;
            case 5:
                return;
            case 6:
                m15148c();
                return;
            case 7:
                m15146d();
                return;
            default:
                switch (i) {
                    case 101:
                    case 102:
                    case 103:
                        m15144e();
                        return;
                    default:
                        return;
                }
        }
    }

    public OfflineChild(Context context, OfflineMapManager offlineMapManager) {
        this.f9667b = context;
        m15150b();
        this.f9672g = offlineMapManager;
    }

    /* renamed from: a */
    public void m15155a(int i) {
        this.f9666a = i;
    }

    /* renamed from: a */
    public View m15156a() {
        return this.f9676k;
    }

    /* renamed from: b */
    private void m15150b() {
        this.f9676k = ServiceUtils.m15124a(this.f9667b, R.array.mirror_modes, null);
        this.f9677l = (DownloadProgressView) this.f9676k.findViewById(R.dimen.abc_alert_dialog_button_bar_height);
        this.f9668c = (TextView) this.f9676k.findViewById(R.dimen.abc_action_bar_subtitle_bottom_margin_material);
        this.f9669d = (TextView) this.f9676k.findViewById(R.dimen.abc_action_button_min_width_overflow_material);
        this.f9670e = (ImageView) this.f9676k.findViewById(R.dimen.abc_action_button_min_width_material);
        this.f9671f = (TextView) this.f9676k.findViewById(R.dimen.abc_action_button_min_height_material);
        this.f9670e.setOnClickListener(this);
    }

    /* renamed from: a */
    public void m15151a(OfflineMapCity offlineMapCity) {
        if (offlineMapCity != null) {
            this.f9673h = offlineMapCity;
            this.f9668c.setText(offlineMapCity.getCity());
            TextView textView = this.f9669d;
            textView.setText(String.valueOf(((int) (((offlineMapCity.getSize() / 1024.0d) / 1024.0d) * 100.0d)) / 100.0d) + " M");
            m15153a(this.f9673h.getState(), this.f9673h.getcompleteCode(), this.f9674i);
        }
    }

    /* renamed from: a */
    private void m15153a(int i, int i2, boolean z) {
        OfflineMapCity offlineMapCity = this.f9673h;
        if (offlineMapCity != null) {
            offlineMapCity.setState(i);
            this.f9673h.setCompleteCode(i2);
        }
        Message message = new Message();
        message.arg1 = i;
        message.arg2 = i2;
        this.f9675j.sendMessage(message);
    }

    /* renamed from: c */
    private void m15148c() {
        this.f9671f.setVisibility(8);
        this.f9670e.setVisibility(0);
        this.f9670e.setImageResource(R.animator.design_fab_show_motion_spec);
    }

    /* renamed from: d */
    private void m15146d() {
        this.f9671f.setVisibility(0);
        this.f9670e.setVisibility(0);
        this.f9670e.setImageResource(R.animator.design_fab_show_motion_spec);
        this.f9671f.setText("已下载-有更新");
    }

    /* renamed from: b */
    private void m15149b(int i) {
        if (this.f9666a == 1) {
            this.f9670e.setVisibility(8);
            this.f9671f.setVisibility(0);
            this.f9671f.setText("等待中");
            this.f9671f.setTextColor(Color.parseColor("#4287ff"));
            return;
        }
        this.f9671f.setVisibility(0);
        this.f9670e.setVisibility(8);
        this.f9671f.setTextColor(Color.parseColor("#4287ff"));
        this.f9671f.setText("等待中");
    }

    /* renamed from: e */
    private void m15144e() {
        this.f9671f.setVisibility(0);
        this.f9670e.setVisibility(8);
        this.f9671f.setTextColor(-65536);
        this.f9671f.setText("下载出现异常");
    }

    /* renamed from: c */
    private void m15147c(int i) {
        this.f9671f.setVisibility(0);
        this.f9670e.setVisibility(8);
        this.f9671f.setTextColor(-7829368);
        this.f9671f.setText("暂停");
    }

    /* renamed from: f */
    private void m15142f() {
        this.f9671f.setVisibility(0);
        this.f9670e.setVisibility(8);
        this.f9671f.setText("已下载");
        this.f9671f.setTextColor(Color.parseColor("#898989"));
    }

    /* renamed from: d */
    private void m15145d(int i) {
        if (this.f9666a != 1) {
            this.f9671f.setVisibility(0);
            this.f9670e.setVisibility(8);
            this.f9671f.setText("解压中");
            this.f9671f.setTextColor(Color.parseColor("#898989"));
        }
    }

    /* renamed from: e */
    private void m15143e(int i) {
        if (this.f9673h != null) {
            this.f9671f.setVisibility(0);
            this.f9671f.setText("下载中");
            this.f9670e.setVisibility(8);
            this.f9671f.setTextColor(Color.parseColor("#4287ff"));
        }
    }

    /* renamed from: g */
    private synchronized void m15141g() {
        this.f9672g.pause();
        this.f9672g.restart();
    }

    /* renamed from: h */
    private synchronized boolean m15140h() {
        try {
            this.f9672g.downloadByCityName(this.f9673h.getCity());
        } catch (AMapException e) {
            e.printStackTrace();
            Toast.makeText(this.f9667b, e.getErrorMessage(), 0).show();
            return false;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            if (!C2044en.m15377d(this.f9667b)) {
                Toast.makeText(this.f9667b, "无网络连接", 0).show();
            } else if (this.f9673h != null) {
                int state = this.f9673h.getState();
                int i = this.f9673h.getcompleteCode();
                if (state != 4) {
                    switch (state) {
                        case 0:
                            m15141g();
                            m15147c(i);
                            return;
                        case 1:
                            return;
                        default:
                            if (m15140h()) {
                                m15149b(i);
                                return;
                            } else {
                                m15144e();
                                return;
                            }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
