package com.gen.p172mh.webapp_extensions.task;

import android.os.Handler;
import android.os.Message;
import java.io.File;

/* renamed from: com.gen.mh.webapp_extensions.task.Task */
/* loaded from: classes4.dex */
public abstract class Task implements Runnable {

    /* renamed from: b */
    protected AbstractC5348a f15739b;

    /* renamed from: c */
    String f15740c;

    /* renamed from: d */
    private File f15741d = null;

    /* renamed from: e */
    private Handler f15742e = new Handler() { // from class: com.gen.mh.webapp_extensions.task.Task.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
        }
    };

    /* renamed from: a */
    private STATE f15738a = STATE.IDLE;

    /* renamed from: com.gen.mh.webapp_extensions.task.Task$STATE */
    /* loaded from: classes4.dex */
    public enum STATE {
        IDLE,
        PENDING,
        LOADING,
        FAILED,
        FINISHED,
        UNKNOWN
    }

    /* renamed from: com.gen.mh.webapp_extensions.task.Task$a */
    /* loaded from: classes4.dex */
    public interface AbstractC5348a {
        void onComplete(int i, int i2);
    }

    /* renamed from: a */
    public abstract void mo52139a();

    public Task(String str) {
        this.f15740c = str;
    }

    /* renamed from: b */
    public void m52143b() {
        C5351b.m52138a().m52137a(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        m52140e();
    }

    /* renamed from: e */
    private void m52140e() {
        if (this.f15738a != STATE.LOADING) {
            this.f15738a = STATE.LOADING;
            mo52139a();
        }
    }

    /* renamed from: c */
    public void m52142c() {
        this.f15738a = STATE.FINISHED;
        C5351b.m52138a().m52134b(this);
    }

    /* renamed from: a */
    public void m52145a(STATE state) {
        this.f15738a = state;
    }

    /* renamed from: d */
    public STATE m52141d() {
        return this.f15738a;
    }

    /* renamed from: a */
    public void m52144a(AbstractC5348a aVar) {
        this.f15739b = aVar;
    }

    public String toString() {
        return "Task{key=" + this.f15740c + '}';
    }
}
