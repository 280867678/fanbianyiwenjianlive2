package com.lody.virtual.client.hook.proxies.location;

import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes2.dex */
public class GPSStatusListenerThread extends TimerTask {
    public static GPSStatusListenerThread INSTANCE = new GPSStatusListenerThread();
    public boolean isRunning = false;
    public Map<Object, Long> listeners = new HashMap();
    public Timer timer = new Timer();

    public static GPSStatusListenerThread get() {
        return INSTANCE;
    }

    public void addListenerTransport(Object obj) {
        if (!this.isRunning) {
            synchronized (this) {
                if (!this.isRunning) {
                    this.isRunning = true;
                    this.timer.schedule(this, 100L, 800L);
                }
            }
        }
        this.listeners.put(obj, Long.valueOf(System.currentTimeMillis()));
    }

    public void removeListenerTransport(Object obj) {
        if (obj != null) {
            this.listeners.remove(obj);
        }
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        if (!this.listeners.isEmpty()) {
            for (Map.Entry<Object, Long> entry : this.listeners.entrySet()) {
                try {
                    Object key = entry.getKey();
                    MockLocationHelper.invokeSvStatusChanged(key);
                    MockLocationHelper.invokeNmeaReceived(key);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    public void stop() {
        this.timer.cancel();
    }
}
