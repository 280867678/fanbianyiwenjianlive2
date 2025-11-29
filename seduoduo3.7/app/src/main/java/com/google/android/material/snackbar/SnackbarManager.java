package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class SnackbarManager {

    /* renamed from: a */
    public static SnackbarManager f23616a;
    @NonNull

    /* renamed from: b */
    public final Object f23617b = new Object();
    @NonNull

    /* renamed from: c */
    public final Handler f23618c = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.material.snackbar.SnackbarManager.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            if (message.what != 0) {
                return false;
            }
            SnackbarManager.this.m19843a((SnackbarRecord) message.obj);
            return true;
        }
    });
    @Nullable

    /* renamed from: d */
    public SnackbarRecord f23619d;
    @Nullable

    /* renamed from: e */
    public SnackbarRecord f23620e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface Callback {
        /* renamed from: a */
        void mo19833a(int i);

        void show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SnackbarRecord {
        @NonNull

        /* renamed from: a */
        public final WeakReference<Callback> f23621a;

        /* renamed from: b */
        public int f23622b;

        /* renamed from: c */
        public boolean f23623c;

        public SnackbarRecord(int i, Callback callback) {
            this.f23621a = new WeakReference<>(callback);
            this.f23622b = i;
        }

        /* renamed from: a */
        public boolean m19832a(@Nullable Callback callback) {
            return callback != null && this.f23621a.get() == callback;
        }
    }

    /* renamed from: a */
    public static SnackbarManager m19847a() {
        if (f23616a == null) {
            f23616a = new SnackbarManager();
        }
        return f23616a;
    }

    /* renamed from: b */
    public final void m19841b() {
        SnackbarRecord snackbarRecord = this.f23620e;
        if (snackbarRecord != null) {
            this.f23619d = snackbarRecord;
            this.f23620e = null;
            Callback callback = this.f23619d.f23621a.get();
            if (callback != null) {
                callback.show();
            } else {
                this.f23619d = null;
            }
        }
    }

    /* renamed from: c */
    public final boolean m19838c(Callback callback) {
        SnackbarRecord snackbarRecord = this.f23620e;
        return snackbarRecord != null && snackbarRecord.m19832a(callback);
    }

    /* renamed from: d */
    public void m19837d(Callback callback) {
        synchronized (this.f23617b) {
            if (m19840b(callback)) {
                this.f23619d = null;
                if (this.f23620e != null) {
                    m19841b();
                }
            }
        }
    }

    /* renamed from: e */
    public void m19836e(Callback callback) {
        synchronized (this.f23617b) {
            if (m19840b(callback)) {
                m19839b(this.f23619d);
            }
        }
    }

    /* renamed from: f */
    public void m19835f(Callback callback) {
        synchronized (this.f23617b) {
            if (m19840b(callback) && !this.f23619d.f23623c) {
                this.f23619d.f23623c = true;
                this.f23618c.removeCallbacksAndMessages(this.f23619d);
            }
        }
    }

    /* renamed from: g */
    public void m19834g(Callback callback) {
        synchronized (this.f23617b) {
            if (m19840b(callback) && this.f23619d.f23623c) {
                this.f23619d.f23623c = false;
                m19839b(this.f23619d);
            }
        }
    }

    /* renamed from: a */
    public void m19846a(int i, Callback callback) {
        synchronized (this.f23617b) {
            if (m19840b(callback)) {
                this.f23619d.f23622b = i;
                this.f23618c.removeCallbacksAndMessages(this.f23619d);
                m19839b(this.f23619d);
                return;
            }
            if (m19838c(callback)) {
                this.f23620e.f23622b = i;
            } else {
                this.f23620e = new SnackbarRecord(i, callback);
            }
            if (this.f23619d == null || !m19842a(this.f23619d, 4)) {
                this.f23619d = null;
                m19841b();
            }
        }
    }

    /* renamed from: b */
    public final boolean m19840b(Callback callback) {
        SnackbarRecord snackbarRecord = this.f23619d;
        return snackbarRecord != null && snackbarRecord.m19832a(callback);
    }

    /* renamed from: b */
    public final void m19839b(@NonNull SnackbarRecord snackbarRecord) {
        int i = snackbarRecord.f23622b;
        if (i != -2) {
            if (i <= 0) {
                i = i == -1 ? 1500 : 2750;
            }
            this.f23618c.removeCallbacksAndMessages(snackbarRecord);
            Handler handler = this.f23618c;
            handler.sendMessageDelayed(Message.obtain(handler, 0, snackbarRecord), i);
        }
    }

    /* renamed from: a */
    public void m19844a(Callback callback, int i) {
        synchronized (this.f23617b) {
            if (m19840b(callback)) {
                m19842a(this.f23619d, i);
            } else if (m19838c(callback)) {
                m19842a(this.f23620e, i);
            }
        }
    }

    /* renamed from: a */
    public boolean m19845a(Callback callback) {
        boolean z;
        synchronized (this.f23617b) {
            if (!m19840b(callback) && !m19838c(callback)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    /* renamed from: a */
    public final boolean m19842a(@NonNull SnackbarRecord snackbarRecord, int i) {
        Callback callback = snackbarRecord.f23621a.get();
        if (callback == null) {
            return false;
        }
        this.f23618c.removeCallbacksAndMessages(snackbarRecord);
        callback.mo19833a(i);
        return true;
    }

    /* renamed from: a */
    public void m19843a(@NonNull SnackbarRecord snackbarRecord) {
        synchronized (this.f23617b) {
            if (this.f23619d == snackbarRecord || this.f23620e == snackbarRecord) {
                m19842a(snackbarRecord, 2);
            }
        }
    }
}
