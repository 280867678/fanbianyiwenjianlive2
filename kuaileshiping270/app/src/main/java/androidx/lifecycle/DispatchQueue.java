package androidx.lifecycle;

import android.annotation.SuppressLint;
import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import com.google.android.exoplayer2.util.AbstractC1582ku;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.l00;
import com.google.android.exoplayer2.util.m10;
import java.util.ArrayDeque;
import java.util.Queue;

/* loaded from: classes3.dex */
public final class DispatchQueue {
    public boolean finished;
    public boolean isDraining;
    public boolean paused = true;
    public final Queue<Runnable> queue = new ArrayDeque();

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public final void enqueue(Runnable runnable) {
        if (this.queue.offer(runnable)) {
            drainQueue();
            return;
        }
        throw new IllegalStateException("cannot enqueue any more runnables".toString());
    }

    @MainThread
    public final boolean canRun() {
        return this.finished || !this.paused;
    }

    @AnyThread
    @SuppressLint({"WrongThread"})
    public final void dispatchAndEnqueue(final AbstractC1582ku kuVar, final Runnable runnable) {
        C1907tw.OooO0o0(kuVar, "context");
        C1907tw.OooO0o0(runnable, "runnable");
        m10 OooOOOo = l00.OooO0O0().OooOOOo();
        if (OooOOOo.isDispatchNeeded(kuVar) || canRun()) {
            OooOOOo.dispatch(kuVar, new Runnable() { // from class: androidx.lifecycle.DispatchQueue$dispatchAndEnqueue$$inlined$with$lambda$1
                @Override // java.lang.Runnable
                public final void run() {
                    DispatchQueue.this.enqueue(runnable);
                }
            });
        } else {
            enqueue(runnable);
        }
    }

    @MainThread
    public final void drainQueue() {
        if (!this.isDraining) {
            try {
                this.isDraining = true;
                while ((!this.queue.isEmpty()) && canRun()) {
                    Runnable poll = this.queue.poll();
                    if (poll != null) {
                        poll.run();
                    }
                }
            } finally {
                this.isDraining = false;
            }
        }
    }

    @MainThread
    public final void finish() {
        this.finished = true;
        drainQueue();
    }

    @MainThread
    public final void pause() {
        this.paused = true;
    }

    @MainThread
    public final void resume() {
        if (this.paused) {
            if (!this.finished) {
                this.paused = false;
                drainQueue();
                return;
            }
            throw new IllegalStateException("Cannot resume a finished dispatcher".toString());
        }
    }
}
