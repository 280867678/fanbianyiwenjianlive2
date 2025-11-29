package com.wasai.apk.p429d;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.p168a.p169a.JSON;
import com.p416ut.device.AidConstants;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.VideoSignBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;
import p054c.Call;
import p054c.Request;

/* renamed from: com.wasai.apk.d.b */
/* loaded from: classes2.dex */
public class AutoCallManager {

    /* renamed from: h */
    private static AutoCallManager f22066h;

    /* renamed from: a */
    private TimerTask f22067a;

    /* renamed from: b */
    private Timer f22068b;

    /* renamed from: d */
    private int f22070d;

    /* renamed from: f */
    private AbstractC5597a f22072f;

    /* renamed from: i */
    private boolean f22074i;

    /* renamed from: c */
    private int f22069c = 180;

    /* renamed from: g */
    private SimpleDateFormat f22073g = new SimpleDateFormat("mm:ss");

    /* renamed from: j */
    private int f22075j = 3;

    /* renamed from: e */
    private Handler f22071e = new Handler(Looper.getMainLooper()) { // from class: com.wasai.apk.d.b.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (AutoCallManager.this.f22072f != null) {
                AutoCallManager.this.f22072f.onTime(AutoCallManager.this.f22073g.format(Integer.valueOf(AutoCallManager.this.f22070d * AidConstants.EVENT_REQUEST_STARTED)));
            }
            boolean z = true;
            if ((message.what == 1 || message.what == 2) && AutoCallManager.this.f22072f != null) {
                AbstractC5597a aVar = AutoCallManager.this.f22072f;
                if (message.what != 2) {
                    z = false;
                }
                aVar.onRunning(z);
            }
        }
    };

    /* compiled from: AutoCallManager.java */
    /* renamed from: com.wasai.apk.d.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5597a {
        void onRunning(boolean z);

        void onTime(String str);
    }

    /* renamed from: d */
    static /* synthetic */ int m4451d(AutoCallManager bVar) {
        int i = bVar.f22070d;
        bVar.f22070d = i - 1;
        return i;
    }

    private AutoCallManager() {
        this.f22073g.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
    }

    /* renamed from: a */
    public final void m4465a() {
        this.f22075j = m4443i() ? 3 : 5;
    }

    /* renamed from: b */
    public final void m4456b() {
        this.f22075j = m4443i() ? 4 : 6;
    }

    /* renamed from: c */
    public final boolean m4454c() {
        return this.f22075j == (m4443i() ? 3 : 5);
    }

    /* renamed from: d */
    public final String m4452d() {
        return this.f22073g.format(Integer.valueOf(this.f22069c * AidConstants.EVENT_REQUEST_STARTED));
    }

    /* renamed from: e */
    public static AutoCallManager m4450e() {
        if (f22066h == null) {
            f22066h = new AutoCallManager();
        }
        return f22066h;
    }

    /* renamed from: a */
    public final void m4462a(AbstractC5597a aVar) {
        this.f22072f = aVar;
    }

    /* renamed from: f */
    public final void m4448f() {
        if (AppManager.m4489h().m4491f().t_role != 0) {
            m4446g();
            this.f22068b = new Timer();
            this.f22067a = new TimerTask() { // from class: com.wasai.apk.d.b.2
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    AutoCallManager.m4451d(AutoCallManager.this);
                    if (AutoCallManager.this.f22070d == 0) {
                        AutoCallManager.this.m4446g();
                        if (AutoCallManager.this.f22074i) {
                            AutoCallManager.this.m4444h();
                            return;
                        }
                        return;
                    }
                    AutoCallManager.this.f22071e.sendEmptyMessage(0);
                }
            };
            this.f22068b.schedule(this.f22067a, 1000L, 1000L);
            this.f22070d = this.f22069c;
            this.f22071e.sendEmptyMessage(2);
        }
    }

    /* renamed from: g */
    public final void m4446g() {
        Timer timer = this.f22068b;
        if (timer != null) {
            timer.cancel();
            this.f22071e.removeCallbacksAndMessages(null);
            this.f22071e.sendEmptyMessage(1);
        }
        TimerTask timerTask = this.f22067a;
        if (timerTask != null) {
            timerTask.cancel();
        }
        this.f22068b = null;
        this.f22067a = null;
    }

    /* renamed from: a */
    public final void m4457a(boolean z) {
        this.f22074i = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public boolean m4443i() {
        return AppManager.m4489h().m4491f().t_role == 1;
    }

    /* renamed from: h */
    public final void m4444h() {
        this.f22074i = true;
        m4458a(new OnCommonListener<Integer>() { // from class: com.wasai.apk.d.b.3
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo3663a(Integer num) {
                if (num.intValue() != 1) {
                    AutoCallManager.this.m4448f();
                }
            }
        });
    }

    /* renamed from: a */
    public final void m4458a(final OnCommonListener<Integer> aVar) {
        C6047k.m3851a("auto_call...");
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("chatType", Integer.valueOf(this.f22075j));
        OkHttpUtils.m387e().m380a(m4443i() ? ChatApi.f21930ct : ChatApi.f21931cu).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<String>>() { // from class: com.wasai.apk.d.b.4
            /* renamed from: a */
            public void onResponse(BaseResponse<String> baseResponse, int i) {
                int i2;
                boolean z = false;
                if (baseResponse == null) {
                    ToastUtil.m3823a((int) R.string.system_error);
                    i2 = 0;
                } else if (baseResponse.m_istatus == 1) {
                    if (baseResponse.m_object == null) {
                        ToastUtil.m3820a(baseResponse.m_strMessage);
                        i2 = -1;
                    } else {
                        AutoCallManager.this.m4463a(JSON.m17434b(baseResponse.m_object).m16960g("t_id"), aVar);
                        i2 = 0;
                        z = true;
                    }
                } else if (baseResponse.m_istatus == -4) {
                    i2 = baseResponse.m_istatus;
                } else if (baseResponse.m_istatus == -7) {
                    i2 = baseResponse.m_istatus;
                } else {
                    int i3 = baseResponse.m_istatus;
                    ToastUtil.m3820a(baseResponse.m_strMessage);
                    i2 = i3;
                }
                if (!z) {
                    aVar.mo3663a(Integer.valueOf(i2));
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3823a((int) R.string.system_error);
                aVar.mo3663a(0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4463a(final int i, final OnCommonListener<Integer> aVar) {
        if (!AppManager.m4489h().m4491f().isSexMan()) {
            long currentTimeMillis = (AppManager.m4489h().f22025b - System.currentTimeMillis()) / 1000;
            if (currentTimeMillis > 0) {
                ToastUtil.m3820a("修改收费设置，" + currentTimeMillis + "秒后可发起通话");
                return;
            } else if (Build.VERSION.SDK_INT >= 23 && AppManager.m4489h().checkSelfPermission("android.permission.CAMERA") != 0) {
                ToastUtil.m3820a("没有摄头权限，无法进入通话！");
                return;
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("anthorId", Integer.valueOf(i));
        if (m4443i()) {
            hashMap.put("userId", Integer.valueOf(i));
            hashMap.put("anthorId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        }
        OkHttpUtils.m387e().m380a(ChatApi.f21765N).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<VideoSignBean>>() { // from class: com.wasai.apk.d.b.5
            /* renamed from: a */
            public void onResponse(BaseResponse<VideoSignBean> baseResponse, int i2) {
                int i3;
                boolean z = false;
                if (baseResponse != null) {
                    z = true;
                    if (baseResponse.m_istatus == 1) {
                        VideoSignBean videoSignBean = baseResponse.m_object;
                        if (videoSignBean != null) {
                            AutoCallManager.this.m4464a(videoSignBean.roomId, i, aVar);
                        } else {
                            ToastUtil.m3822a(AppManager.m4489h(), (int) R.string.system_error);
                            z = false;
                        }
                        i3 = 0;
                    } else if (baseResponse.m_istatus == -7) {
                        i3 = baseResponse.m_istatus;
                    } else {
                        int i4 = baseResponse.m_istatus;
                        ToastUtil.m3820a(baseResponse.m_strMessage);
                        i3 = i4;
                    }
                } else {
                    i3 = 0;
                }
                if (!z) {
                    aVar.mo3663a(Integer.valueOf(i3));
                }
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onBefore(Request aaVar, int i2) {
                super.onBefore(aaVar, i2);
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(AppManager.m4489h(), (int) R.string.system_error);
                aVar.mo3663a(0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4464a(final int i, final int i2, final OnCommonListener<Integer> aVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("coverLinkUserId", Integer.valueOf(i2));
        hashMap.put("chatType", Integer.valueOf(this.f22075j));
        hashMap.put("roomId", String.valueOf(i));
        String str = ChatApi.f21767P;
        if (m4443i()) {
            hashMap.put("anchorUserId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
            hashMap.put("userId", Integer.valueOf(i2));
            str = ChatApi.f21825au;
        }
        OkHttpUtils.m387e().m380a(str).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.d.b.6
            /* JADX WARN: Removed duplicated region for block: B:41:0x00e7  */
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onResponse(com.wasai.apk.base.BaseResponse r5, int r6) {
                /*
                    Method dump skipped, instructions count: 240
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.wasai.apk.p429d.AutoCallManager.C55966.onResponse(com.wasai.apk.base.BaseResponse, int):void");
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i3) {
                super.onError(eVar, exc, i3);
                ToastUtil.m3822a(AppManager.m4489h(), (int) R.string.system_error);
                aVar.mo3663a(0);
            }
        });
    }
}
