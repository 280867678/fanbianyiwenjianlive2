package androidx.dynamicanimation.animation;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.SimpleArrayMap;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class AnimationHandler {

    /* renamed from: a */
    public static final ThreadLocal<AnimationHandler> f3964a = new ThreadLocal<>();

    /* renamed from: e */
    public AnimationFrameCallbackProvider f3968e;

    /* renamed from: b */
    public final SimpleArrayMap<AnimationFrameCallback, Long> f3965b = new SimpleArrayMap<>();

    /* renamed from: c */
    public final ArrayList<AnimationFrameCallback> f3966c = new ArrayList<>();

    /* renamed from: d */
    public final AnimationCallbackDispatcher f3967d = new AnimationCallbackDispatcher();

    /* renamed from: f */
    public long f3969f = 0;

    /* renamed from: g */
    public boolean f3970g = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class AnimationCallbackDispatcher {
        public AnimationCallbackDispatcher() {
        }

        /* renamed from: a */
        public void m38987a() {
            AnimationHandler.this.f3969f = SystemClock.uptimeMillis();
            AnimationHandler animationHandler = AnimationHandler.this;
            animationHandler.m38993a(animationHandler.f3969f);
            if (AnimationHandler.this.f3966c.size() > 0) {
                AnimationHandler.this.m38988c().mo38986a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface AnimationFrameCallback {
        /* renamed from: a */
        boolean mo38983a(long j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class AnimationFrameCallbackProvider {

        /* renamed from: a */
        public final AnimationCallbackDispatcher f3971a;

        public AnimationFrameCallbackProvider(AnimationCallbackDispatcher animationCallbackDispatcher) {
            this.f3971a = animationCallbackDispatcher;
        }

        /* renamed from: a */
        public abstract void mo38986a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class FrameCallbackProvider14 extends AnimationFrameCallbackProvider {

        /* renamed from: d */
        public long f3974d = -1;

        /* renamed from: b */
        public final Runnable f3972b = new Runnable() { // from class: androidx.dynamicanimation.animation.AnimationHandler.FrameCallbackProvider14.1
            @Override // java.lang.Runnable
            public void run() {
                FrameCallbackProvider14.this.f3974d = SystemClock.uptimeMillis();
                FrameCallbackProvider14.this.f3971a.m38987a();
            }
        };

        /* renamed from: c */
        public final Handler f3973c = new Handler(Looper.myLooper());

        public FrameCallbackProvider14(AnimationCallbackDispatcher animationCallbackDispatcher) {
            super(animationCallbackDispatcher);
        }

        @Override // androidx.dynamicanimation.animation.AnimationHandler.AnimationFrameCallbackProvider
        /* renamed from: a */
        public void mo38986a() {
            this.f3973c.postDelayed(this.f3972b, Math.max(10 - (SystemClock.uptimeMillis() - this.f3974d), 0L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class FrameCallbackProvider16 extends AnimationFrameCallbackProvider {

        /* renamed from: b */
        public final Choreographer f3975b = Choreographer.getInstance();

        /* renamed from: c */
        public final Choreographer.FrameCallback f3976c = new Choreographer.FrameCallback() { // from class: androidx.dynamicanimation.animation.AnimationHandler.FrameCallbackProvider16.1
            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                FrameCallbackProvider16.this.f3971a.m38987a();
            }
        };

        public FrameCallbackProvider16(AnimationCallbackDispatcher animationCallbackDispatcher) {
            super(animationCallbackDispatcher);
        }

        @Override // androidx.dynamicanimation.animation.AnimationHandler.AnimationFrameCallbackProvider
        /* renamed from: a */
        public void mo38986a() {
            this.f3975b.postFrameCallback(this.f3976c);
        }
    }

    /* renamed from: b */
    public static AnimationHandler m38990b() {
        if (f3964a.get() == null) {
            f3964a.set(new AnimationHandler());
        }
        return f3964a.get();
    }

    /* renamed from: a */
    public void m38991a(AnimationFrameCallback animationFrameCallback, long j) {
        if (this.f3966c.size() == 0) {
            m38988c().mo38986a();
        }
        if (!this.f3966c.contains(animationFrameCallback)) {
            this.f3966c.add(animationFrameCallback);
        }
        if (j > 0) {
            this.f3965b.put(animationFrameCallback, Long.valueOf(SystemClock.uptimeMillis() + j));
        }
    }

    /* renamed from: c */
    public AnimationFrameCallbackProvider m38988c() {
        if (this.f3968e == null) {
            if (Build.VERSION.SDK_INT >= 16) {
                this.f3968e = new FrameCallbackProvider16(this.f3967d);
            } else {
                this.f3968e = new FrameCallbackProvider14(this.f3967d);
            }
        }
        return this.f3968e;
    }

    /* renamed from: b */
    public final boolean m38989b(AnimationFrameCallback animationFrameCallback, long j) {
        Long l = this.f3965b.get(animationFrameCallback);
        if (l == null) {
            return true;
        }
        if (l.longValue() >= j) {
            return false;
        }
        this.f3965b.remove(animationFrameCallback);
        return true;
    }

    /* renamed from: a */
    public void m38992a(AnimationFrameCallback animationFrameCallback) {
        this.f3965b.remove(animationFrameCallback);
        int indexOf = this.f3966c.indexOf(animationFrameCallback);
        if (indexOf >= 0) {
            this.f3966c.set(indexOf, null);
            this.f3970g = true;
        }
    }

    /* renamed from: a */
    public void m38993a(long j) {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (int i = 0; i < this.f3966c.size(); i++) {
            AnimationFrameCallback animationFrameCallback = this.f3966c.get(i);
            if (animationFrameCallback != null && m38989b(animationFrameCallback, uptimeMillis)) {
                animationFrameCallback.mo38983a(j);
            }
        }
        m38994a();
    }

    /* renamed from: a */
    public final void m38994a() {
        if (this.f3970g) {
            for (int size = this.f3966c.size() - 1; size >= 0; size--) {
                if (this.f3966c.get(size) == null) {
                    this.f3966c.remove(size);
                }
            }
            this.f3970g = false;
        }
    }
}
