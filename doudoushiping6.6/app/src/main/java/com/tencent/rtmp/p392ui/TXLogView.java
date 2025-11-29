package com.tencent.rtmp.p392ui;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.rtmp.TXLiveBase;
import com.tencent.rtmp.TXLiveConstants;
import com.umeng.commonsdk.proguard.C16041ao;
import com.xiaomi.mipush.sdk.C16737c;
import java.text.SimpleDateFormat;

/* renamed from: com.tencent.rtmp.ui.TXLogView */
/* loaded from: classes5.dex */
public class TXLogView extends LinearLayout {

    /* renamed from: a */
    StringBuffer f45776a;

    /* renamed from: b */
    private TextView f45777b;

    /* renamed from: c */
    private TextView f45778c;

    /* renamed from: d */
    private ScrollView f45779d;

    /* renamed from: e */
    private ScrollView f45780e;

    /* renamed from: f */
    private final int f45781f;

    /* renamed from: g */
    private boolean f45782g;

    public TXLogView(Context context) {
        this(context, null);
    }

    public TXLogView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f45776a = new StringBuffer("");
        this.f45781f = 3000;
        this.f45782g = false;
        setOrientation(1);
        this.f45777b = new TextView(context);
        this.f45778c = new TextView(context);
        this.f45779d = new ScrollView(context);
        this.f45780e = new ScrollView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 0.2f;
        this.f45779d.setLayoutParams(layoutParams);
        this.f45779d.setBackgroundColor(1627389951);
        this.f45779d.setVerticalScrollBarEnabled(true);
        this.f45779d.setScrollbarFadingEnabled(true);
        this.f45777b.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.f45777b.setTextSize(2, 11.0f);
        this.f45777b.setTextColor(-16777216);
        this.f45777b.setTypeface(Typeface.MONOSPACE, 1);
        this.f45777b.setLineSpacing(4.0f, 1.0f);
        this.f45777b.setPadding(m27266a(context, 2.0f), m27266a(context, 2.0f), m27266a(context, 2.0f), m27266a(context, 2.0f));
        this.f45779d.addView(this.f45777b);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 0.8f;
        layoutParams2.topMargin = m27266a(context, 2.0f);
        this.f45780e.setLayoutParams(layoutParams2);
        this.f45780e.setBackgroundColor(1627389951);
        this.f45780e.setVerticalScrollBarEnabled(true);
        this.f45780e.setScrollbarFadingEnabled(true);
        this.f45778c.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f45778c.setTextSize(2, 13.0f);
        this.f45778c.setTextColor(-16777216);
        this.f45778c.setPadding(m27266a(context, 2.0f), m27266a(context, 2.0f), m27266a(context, 2.0f), m27266a(context, 2.0f));
        this.f45780e.addView(this.f45778c);
        addView(this.f45779d);
        addView(this.f45780e);
        setVisibility(8);
    }

    /* renamed from: a */
    public static int m27266a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    public void m27264a(Bundle bundle, Bundle bundle2, int i) {
        String string;
        if (!this.f45782g && i != 2011 && i != 2012) {
            if (bundle != null && getVisibility() == 0) {
                this.f45777b.setText(m27265a(bundle));
            }
            if (this.f45776a.length() <= 0) {
                StringBuffer stringBuffer = this.f45776a;
                stringBuffer.append("liteav sdk version:" + TXLiveBase.getSDKVersionStr());
            }
            if (bundle2 != null && (string = bundle2.getString("EVT_MSG")) != null && !string.isEmpty()) {
                m27267a(i, string);
                if (getVisibility() == 0) {
                    this.f45778c.setText(this.f45776a.toString());
                    m27263a(this.f45780e, this.f45778c);
                }
            }
        }
    }

    /* renamed from: a */
    protected void m27267a(int i, String str) {
        if (i != 1020) {
            String format = new SimpleDateFormat("HH:mm:ss.SSS").format(Long.valueOf(System.currentTimeMillis()));
            while (this.f45776a.length() > 3000) {
                int indexOf = this.f45776a.indexOf("\n");
                if (indexOf == 0) {
                    indexOf = 1;
                }
                this.f45776a = this.f45776a.delete(0, indexOf);
            }
            StringBuffer stringBuffer = this.f45776a;
            stringBuffer.append("\n[" + format + "]" + str);
            this.f45776a = stringBuffer;
        }
    }

    /* renamed from: a */
    protected String m27265a(Bundle bundle) {
        return String.format("%-16s %-16s %-16s\n%-12s %-12s %-12s %-12s\n%-14s %-14s %-14s\n%-16s %-16s", "CPU:" + bundle.getString("CPU_USAGE"), "RES:" + bundle.getInt("VIDEO_WIDTH") + "*" + bundle.getInt("VIDEO_HEIGHT"), "SPD:" + bundle.getInt("NET_SPEED") + "Kbps", "JIT:" + bundle.getInt("NET_JITTER"), "FPS:" + bundle.getInt("VIDEO_FPS"), "GOP:" + bundle.getInt(TXLiveConstants.NET_STATUS_VIDEO_GOP) + C16041ao.f49863ap, "ARA:" + bundle.getInt("AUDIO_BITRATE") + "Kbps", "QUE:" + bundle.getInt("CODEC_CACHE") + " | " + bundle.getInt("CACHE_SIZE") + C16737c.f52602r + bundle.getInt(TXLiveConstants.NET_STATUS_VIDEO_CACHE_SIZE) + C16737c.f52602r + bundle.getInt(TXLiveConstants.NET_STATUS_V_DEC_CACHE_SIZE) + " | " + bundle.getInt(TXLiveConstants.NET_STATUS_AV_RECV_INTERVAL) + C16737c.f52602r + bundle.getInt(TXLiveConstants.NET_STATUS_AV_PLAY_INTERVAL) + C16737c.f52602r + String.format("%.1f", Float.valueOf(bundle.getFloat(TXLiveConstants.NET_STATUS_AUDIO_PLAY_SPEED))).toString(), "VRA:" + bundle.getInt("VIDEO_BITRATE") + "Kbps", "DRP:" + bundle.getInt("CODEC_DROP_CNT") + "|" + bundle.getInt("DROP_SIZE"), "SVR:" + bundle.getString("SERVER_IP"), "AUDIO:" + bundle.getString(TXLiveConstants.NET_STATUS_AUDIO_INFO));
    }

    /* renamed from: a */
    public void m27268a() {
        this.f45776a.setLength(0);
        this.f45777b.setText("");
        this.f45778c.setText("");
    }

    /* renamed from: a */
    public void m27262a(boolean z) {
        setVisibility(z ? 0 : 8);
        if (z) {
            this.f45778c.setText(this.f45776a.toString());
            m27263a(this.f45780e, this.f45778c);
            return;
        }
        this.f45778c.setText("");
    }

    /* renamed from: b */
    public void m27261b(boolean z) {
        this.f45782g = z;
    }

    /* renamed from: a */
    private void m27263a(ScrollView scrollView, View view) {
        if (scrollView != null && view != null) {
            int measuredHeight = view.getMeasuredHeight() - scrollView.getMeasuredHeight();
            if (measuredHeight < 0) {
                measuredHeight = 0;
            }
            scrollView.scrollTo(0, measuredHeight);
        }
    }
}
