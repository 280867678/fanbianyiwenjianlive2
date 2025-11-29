package com.wj.rebound;

import com.wj.rebound.ChoreographerCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* loaded from: classes2.dex */
public class AnimationQueue {
    public boolean mRunning;
    public final Queue<Double> mPendingQueue = new LinkedList();
    public final Queue<Double> mAnimationQueue = new LinkedList();
    public final List<Callback> mCallbacks = new ArrayList();
    public final ArrayList<Double> mTempValues = new ArrayList<>();
    public final ChoreographerCompat mChoreographer = ChoreographerCompat.getInstance();
    public final ChoreographerCompat.FrameCallback mChoreographerCallback = new ChoreographerCompat.FrameCallback() { // from class: com.wj.rebound.AnimationQueue.1
        @Override // com.wj.rebound.ChoreographerCompat.FrameCallback
        public void doFrame(long j) {
            AnimationQueue.this.onFrame(j);
        }
    };

    /* loaded from: classes2.dex */
    public interface Callback {
        void onFrame(Double d2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFrame(long j) {
        int i2;
        Double poll = this.mPendingQueue.poll();
        if (poll != null) {
            this.mAnimationQueue.offer(poll);
            i2 = 0;
        } else {
            i2 = Math.max(this.mCallbacks.size() - this.mAnimationQueue.size(), 0);
        }
        this.mTempValues.addAll(this.mAnimationQueue);
        int size = this.mTempValues.size();
        while (true) {
            size--;
            if (size <= -1) {
                break;
            }
            Double d2 = this.mTempValues.get(size);
            int size2 = ((this.mTempValues.size() - 1) - size) + i2;
            if (this.mCallbacks.size() > size2) {
                this.mCallbacks.get(size2).onFrame(d2);
            }
        }
        this.mTempValues.clear();
        while (this.mAnimationQueue.size() + i2 >= this.mCallbacks.size()) {
            this.mAnimationQueue.poll();
        }
        if (!this.mAnimationQueue.isEmpty() || !this.mPendingQueue.isEmpty()) {
            this.mChoreographer.postFrameCallback(this.mChoreographerCallback);
        } else {
            this.mRunning = false;
        }
    }

    private void runIfIdle() {
        if (!this.mRunning) {
            this.mRunning = true;
            this.mChoreographer.postFrameCallback(this.mChoreographerCallback);
        }
    }

    public void addAllValues(Collection<Double> collection) {
        this.mPendingQueue.addAll(collection);
        runIfIdle();
    }

    public void addCallback(Callback callback) {
        this.mCallbacks.add(callback);
    }

    public void addValue(Double d2) {
        this.mPendingQueue.add(d2);
        runIfIdle();
    }

    public void clearCallbacks() {
        this.mCallbacks.clear();
    }

    public void clearValues() {
        this.mPendingQueue.clear();
    }

    public void removeCallback(Callback callback) {
        this.mCallbacks.remove(callback);
    }
}
