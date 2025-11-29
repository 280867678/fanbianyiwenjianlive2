package com.one.cucumber.service;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.SystemClock;
import android.support.p019v4.app.NotificationCompat;
import android.text.TextUtils;
import com.one.cucumber.base.BaseApplication;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.io.Serializable;
import java.lang.invoke.SerializedLambda;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p026c.p027a.C1002b;

/* loaded from: classes4.dex */
public final class TimerService extends Service {

    /* renamed from: a */
    private static final String f30980a = "TimerService";

    /* renamed from: c */
    private static ServiceConnectionC9335c f30981c = new ServiceConnectionC9335c();

    /* renamed from: d */
    private static Map<String, TimeEntity> f30982d = new HashMap();

    /* renamed from: b */
    private AlarmManager f30983b;

    /* renamed from: e */
    private Map<String, PendingIntent> f30984e;

    /* renamed from: f */
    private BroadcastReceiver f30985f = new BroadcastReceiver() { // from class: com.one.cucumber.service.TimerService.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            TimeEntity timeEntity;
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action) && (timeEntity = (TimeEntity) TimerService.f30982d.get(action)) != null) {
                timeEntity.getTimeUp().timeUp(action);
                m40380a(timeEntity);
            }
        }

        /* renamed from: a */
        private void m40380a(TimeEntity timeEntity) {
            if (Build.VERSION.SDK_INT >= 23) {
                TimerService.this.f30983b.setExactAndAllowWhileIdle(2, SystemClock.elapsedRealtime() + timeEntity.getDuring(), (PendingIntent) TimerService.this.f30984e.get(timeEntity.getTag()));
            } else if (Build.VERSION.SDK_INT >= 19) {
                TimerService.this.f30983b.setExact(2, SystemClock.elapsedRealtime() + timeEntity.getDuring(), (PendingIntent) TimerService.this.f30984e.get(timeEntity.getTag()));
            }
        }
    };

    /* loaded from: classes4.dex */
    public interface TimeUp extends Serializable {
        void timeUp(String str);
    }

    /* renamed from: com.one.cucumber.service.TimerService$a */
    /* loaded from: classes4.dex */
    public static class C9333a {

        /* renamed from: a */
        public static final String f30987a = "SHORT_GAME_OPEN_REWARD";

        /* renamed from: b */
        public static final String f30988b = "GAME_GET_REWARD";

        /* renamed from: c */
        public static final String f30989c = "SHORT_SECOND_GAME_OPEN_REWARD";

        /* renamed from: d */
        public static final String f30990d = "SHORT_SECOND_GAME_GET_REWARD";
    }

    /* renamed from: a */
    public static boolean m40387a(Context context, String str) {
        ActivityManager activityManager;
        if (!("".equals(str) || str == null || (activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)) == null)) {
            ArrayList arrayList = (ArrayList) activityManager.getRunningServices(30);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((ActivityManager.RunningServiceInfo) arrayList.get(i)).service.getClassName().equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static void m40383a(String str, long j, TimeUp timeUp) {
        try {
            Intent intent = new Intent(BaseApplication.application(), TimerService.class);
            BaseApplication.application().startService(intent);
            TimeEntity timeEntity = new TimeEntity(str, j, timeUp);
            f30982d.put(timeEntity.getTag(), timeEntity);
            BaseApplication.application().bindService(intent, f30981c, 1);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static void m40388a() {
        try {
            Intent intent = new Intent(BaseApplication.application(), TimerService.class);
            if (m40387a(BaseApplication.application(), TimerService.class.getName())) {
                if (f30981c != null) {
                    BaseApplication.application().unbindService(f30981c);
                }
                BaseApplication.application().stopService(intent);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static void m40384a(String str) {
        f30982d.remove(str);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        Map<String, TimeEntity> map = f30982d;
        if (map != null) {
            for (String str : map.keySet()) {
                TimeEntity timeEntity = f30982d.get(str);
                if (timeEntity != null && !timeEntity.isRunState()) {
                    timeEntity.setRunState(true);
                    m40386a(timeEntity);
                }
            }
        }
        return super.onStartCommand(intent, i, i2);
    }

    /* renamed from: a */
    public void m40386a(TimeEntity timeEntity) {
        C1002b.m70391a(f30980a).mo70352c("launch: 启动定时器：%s", timeEntity.tag);
        if (f30982d == null) {
            f30982d = new HashMap();
        }
        if (this.f30984e == null) {
            this.f30984e = new HashMap();
        }
        registerReceiver(this.f30985f, new IntentFilter(timeEntity.getTag()));
        this.f30983b = (AlarmManager) getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intent intent = new Intent();
        intent.setAction(timeEntity.tag);
        f30982d.put(timeEntity.tag, timeEntity);
        PendingIntent broadcast = PendingIntent.getBroadcast(this, 0, intent, 0);
        this.f30984e.put(timeEntity.tag, broadcast);
        if (Build.VERSION.SDK_INT >= 23) {
            this.f30983b.setExactAndAllowWhileIdle(2, SystemClock.elapsedRealtime(), broadcast);
        } else if (Build.VERSION.SDK_INT >= 19) {
            this.f30983b.setExact(2, SystemClock.elapsedRealtime(), broadcast);
        } else {
            this.f30983b.setRepeating(2, SystemClock.elapsedRealtime(), timeEntity.getDuring(), broadcast);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        try {
            unregisterReceiver(this.f30985f);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return new BinderC9334b();
    }

    /* renamed from: com.one.cucumber.service.TimerService$b */
    /* loaded from: classes4.dex */
    class BinderC9334b extends Binder {
        BinderC9334b() {
        }

        /* renamed from: a */
        TimerService m40377a() {
            return TimerService.this;
        }
    }

    /* renamed from: com.one.cucumber.service.TimerService$c */
    /* loaded from: classes4.dex */
    public static class ServiceConnectionC9335c implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            BinderC9334b bVar = (BinderC9334b) iBinder;
            for (String str : TimerService.f30982d.keySet()) {
                TimeEntity timeEntity = (TimeEntity) TimerService.f30982d.get(str);
                if (timeEntity != null && !timeEntity.runState) {
                    timeEntity.setRunState(true);
                    bVar.m40377a().m40386a(timeEntity);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static class TimeEntity implements Serializable {
        private long during;
        private boolean runState;
        private String tag;
        private TimeUp timeUp;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m40379a(String str) {
        }

        /* renamed from: a */
        private static /* synthetic */ Object m40378a(SerializedLambda serializedLambda) {
            String implMethodName = serializedLambda.getImplMethodName();
            if (((implMethodName.hashCode() == 1781144229 && implMethodName.equals("lambda$getTimeUp$a1f9cef6$1")) ? (char) 0 : (char) 65535) == 0 && serializedLambda.getImplMethodKind() == 6 && serializedLambda.getFunctionalInterfaceClass().equals("com/one/cucumber/service/TimerService$TimeUp") && serializedLambda.getFunctionalInterfaceMethodName().equals("timeUp") && serializedLambda.getFunctionalInterfaceMethodSignature().equals("(Ljava/lang/String;)V") && serializedLambda.getImplClass().equals("com/one/cucumber/service/TimerService$TimeEntity") && serializedLambda.getImplMethodSignature().equals("(Ljava/lang/String;)V")) {
                return $$Lambda$TimerService$TimeEntity$aUdJlgCckeIV6zTAQMJ6qe0BpSk.INSTANCE;
            }
            throw new IllegalArgumentException("Invalid lambda deserialization");
        }

        public TimeEntity(String str, long j, TimeUp timeUp) {
            this.tag = str;
            this.during = j;
            this.timeUp = timeUp;
        }

        public boolean isRunState() {
            return this.runState;
        }

        public void setRunState(boolean z) {
            this.runState = z;
        }

        public String getTag() {
            return this.tag;
        }

        public long getDuring() {
            return this.during;
        }

        public TimeUp getTimeUp() {
            if (this.timeUp == null) {
                this.timeUp = $$Lambda$TimerService$TimeEntity$aUdJlgCckeIV6zTAQMJ6qe0BpSk.INSTANCE;
            }
            return this.timeUp;
        }
    }
}
