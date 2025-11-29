package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.HandlerWrapper;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class SystemHandlerWrapper implements HandlerWrapper {

    /* renamed from: a */
    public static final List<SystemMessage> f19565a = new ArrayList(50);

    /* renamed from: b */
    public final Handler f19566b;

    public SystemHandlerWrapper(Handler handler) {
        this.f19566b = handler;
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: b */
    public boolean mo25403b(int i) {
        return this.f19566b.hasMessages(i);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: c */
    public boolean mo25401c(int i) {
        return this.f19566b.sendEmptyMessage(i);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: d */
    public void mo25400d(int i) {
        this.f19566b.removeMessages(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class SystemMessage implements HandlerWrapper.Message {
        @Nullable

        /* renamed from: a */
        public Message f19567a;
        @Nullable

        /* renamed from: b */
        public SystemHandlerWrapper f19568b;

        public SystemMessage() {
        }

        /* renamed from: a */
        public SystemMessage m25397a(Message message, SystemHandlerWrapper systemHandlerWrapper) {
            this.f19567a = message;
            this.f19568b = systemHandlerWrapper;
            return this;
        }

        /* renamed from: b */
        public final void m25396b() {
            this.f19567a = null;
            this.f19568b = null;
            SystemHandlerWrapper.m25402b(this);
        }

        /* renamed from: a */
        public boolean m25398a(Handler handler) {
            Message message = this.f19567a;
            Assertions.m25717a(message);
            boolean sendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue(message);
            m25396b();
            return sendMessageAtFrontOfQueue;
        }

        @Override // com.google.android.exoplayer2.util.HandlerWrapper.Message
        /* renamed from: a */
        public void mo25399a() {
            Message message = this.f19567a;
            Assertions.m25717a(message);
            message.sendToTarget();
            m25396b();
        }
    }

    /* renamed from: b */
    public static void m25402b(SystemMessage systemMessage) {
        synchronized (f19565a) {
            if (f19565a.size() < 50) {
                f19565a.add(systemMessage);
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public HandlerWrapper.Message mo25413a(int i) {
        return m25414a().m25397a(this.f19566b.obtainMessage(i), this);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public HandlerWrapper.Message mo25408a(int i, @Nullable Object obj) {
        return m25414a().m25397a(this.f19566b.obtainMessage(i, obj), this);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public HandlerWrapper.Message mo25411a(int i, int i2, int i3) {
        return m25414a().m25397a(this.f19566b.obtainMessage(i, i2, i3), this);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public HandlerWrapper.Message mo25410a(int i, int i2, int i3, @Nullable Object obj) {
        return m25414a().m25397a(this.f19566b.obtainMessage(i, i2, i3, obj), this);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public boolean mo25407a(HandlerWrapper.Message message) {
        return ((SystemMessage) message).m25398a(this.f19566b);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public boolean mo25412a(int i, int i2) {
        return this.f19566b.sendEmptyMessageDelayed(i, i2);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public boolean mo25409a(int i, long j) {
        return this.f19566b.sendEmptyMessageAtTime(i, j);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public void mo25405a(@Nullable Object obj) {
        this.f19566b.removeCallbacksAndMessages(obj);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public boolean mo25404a(Runnable runnable) {
        return this.f19566b.post(runnable);
    }

    /* renamed from: a */
    public static SystemMessage m25414a() {
        SystemMessage systemMessage;
        synchronized (f19565a) {
            if (f19565a.isEmpty()) {
                systemMessage = new SystemMessage();
            } else {
                systemMessage = f19565a.remove(f19565a.size() - 1);
            }
        }
        return systemMessage;
    }
}
