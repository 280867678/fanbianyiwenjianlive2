package com.gen.p172mh.webapp_extensions.views;

import android.content.Context;
import android.widget.TextView;
import com.common.use.util.TimerHandler;
import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: com.gen.mh.webapp_extensions.views.a */
/* loaded from: classes4.dex */
public class C5510a {

    /* renamed from: a */
    private TextView f16056a;

    /* renamed from: b */
    private Context f16057b;

    /* renamed from: c */
    private TimerHandler f16058c = new TimerHandler(Integer.MAX_VALUE, 60000);

    public C5510a(TextView textView, Context context) {
        this.f16056a = textView;
        this.f16057b = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m51999c() {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            this.f16056a.setText(new SimpleDateFormat("HH:mm").format(new Date(currentTimeMillis)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m52002a() {
        this.f16058c.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.gen.mh.webapp_extensions.views.a.1
            /* renamed from: a */
            public void m51998a() {
            }

            /* renamed from: a */
            public void m51997a(int i) {
                C5510a.this.m51999c();
            }
        });
        this.f16058c.startTime();
    }

    /* renamed from: b */
    public void m52000b() {
        this.f16058c.execFinish();
    }
}
