package com.wj.rebound;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

public class Spring {
    private static int ID = 0;
    private static final double MAX_DELTA_TIME_SEC = 0.064d;
    private static final double SOLVER_TIMESTEP_SEC = 0.001d;
    private final PhysicsState mCurrentState = new PhysicsState();
    private double mDisplacementFromRestThreshold = 0.005d;
    private double mEndValue;
    private final String mId;
    private final CopyOnWriteArraySet<SpringListener> mListeners = new CopyOnWriteArraySet();
    private boolean mOvershootClampingEnabled;
    private final PhysicsState mPreviousState = new PhysicsState();
    private double mRestSpeedThreshold = 0.005d;
    private SpringConfig mSpringConfig;
    private final BaseSpringSystem mSpringSystem;
    private double mStartValue;
    private final PhysicsState mTempState = new PhysicsState();
    private double mTimeAccumulator = 0.0d;
    private boolean mWasAtRest = true;

    private static class PhysicsState {
        double position;
        double velocity;

        private PhysicsState() {
        }
    }

    Spring(BaseSpringSystem baseSpringSystem) {
        if (baseSpringSystem != null) {
            this.mSpringSystem = baseSpringSystem;
            baseSpringSystem = new StringBuilder();
            baseSpringSystem.append("spring:");
            int i = ID;
            ID = i + 1;
            baseSpringSystem.append(i);
            this.mId = baseSpringSystem.toString();
            setSpringConfig(SpringConfig.defaultConfig);
            return;
        }
        throw new IllegalArgumentException("Spring cannot be created outside of a BaseSpringSystem");
    }

    public void destroy() {
        this.mListeners.clear();
        this.mSpringSystem.deregisterSpring(this);
    }

    public String getId() {
        return this.mId;
    }

    public Spring setSpringConfig(SpringConfig springConfig) {
        if (springConfig != null) {
            this.mSpringConfig = springConfig;
            return this;
        }
        throw new IllegalArgumentException("springConfig is required");
    }

    public SpringConfig getSpringConfig() {
        return this.mSpringConfig;
    }

    public Spring setCurrentValue(double d) {
        return setCurrentValue(d, true);
    }

    public Spring setCurrentValue(double d, boolean z) {
        this.mStartValue = d;
        this.mCurrentState.position = d;
        this.mSpringSystem.activateSpring(getId());
        d = this.mListeners.iterator();
        while (d.hasNext()) {
            ((SpringListener) d.next()).onSpringUpdate(this);
        }
        if (z) {
            setAtRest();
        }
        return this;
    }

    public double getStartValue() {
        return this.mStartValue;
    }

    public double getCurrentValue() {
        return this.mCurrentState.position;
    }

    public double getCurrentDisplacementDistance() {
        return getDisplacementDistanceForState(this.mCurrentState);
    }

    private double getDisplacementDistanceForState(PhysicsState physicsState) {
        return Math.abs(this.mEndValue - physicsState.position);
    }

    public Spring setEndValue(double d) {
        if (this.mEndValue == d && isAtRest()) {
            return this;
        }
        this.mStartValue = getCurrentValue();
        this.mEndValue = d;
        this.mSpringSystem.activateSpring(getId());
        d = this.mListeners.iterator();
        while (d.hasNext()) {
            ((SpringListener) d.next()).onSpringEndStateChange(this);
        }
        return this;
    }

    public double getEndValue() {
        return this.mEndValue;
    }

    public Spring setVelocity(double d) {
        PhysicsState physicsState = this.mCurrentState;
        if (d == physicsState.velocity) {
            return this;
        }
        physicsState.velocity = d;
        this.mSpringSystem.activateSpring(getId());
        return this;
    }

    public double getVelocity() {
        return this.mCurrentState.velocity;
    }

    public Spring setRestSpeedThreshold(double d) {
        this.mRestSpeedThreshold = d;
        return this;
    }

    public double getRestSpeedThreshold() {
        return this.mRestSpeedThreshold;
    }

    public Spring setRestDisplacementThreshold(double d) {
        this.mDisplacementFromRestThreshold = d;
        return this;
    }

    public double getRestDisplacementThreshold() {
        return this.mDisplacementFromRestThreshold;
    }

    public Spring setOvershootClampingEnabled(boolean z) {
        this.mOvershootClampingEnabled = z;
        return this;
    }

    public boolean isOvershootClampingEnabled() {
        return this.mOvershootClampingEnabled;
    }

    public boolean isOvershooting() {
        return this.mSpringConfig.tension > 0.0d && ((this.mStartValue < this.mEndValue && getCurrentValue() > this.mEndValue) || (this.mStartValue > this.mEndValue && getCurrentValue() < this.mEndValue));
    }

    void advance(double d) {
        Spring spring = this;
        boolean isAtRest = isAtRest();
        if (!isAtRest || !spring.mWasAtRest) {
            double d2;
            Object obj;
            double d3 = MAX_DELTA_TIME_SEC;
            if (d <= MAX_DELTA_TIME_SEC) {
                d3 = d;
            }
            spring.mTimeAccumulator += d3;
            SpringConfig springConfig = spring.mSpringConfig;
            double d4 = springConfig.tension;
            double d5 = springConfig.friction;
            PhysicsState physicsState = spring.mCurrentState;
            double d6 = physicsState.position;
            double d7 = physicsState.velocity;
            physicsState = spring.mTempState;
            double d8 = physicsState.position;
            double d9 = physicsState.velocity;
            boolean z = isAtRest;
            while (true) {
                d2 = spring.mTimeAccumulator;
                if (d2 < SOLVER_TIMESTEP_SEC) {
                    break;
                }
                spring.mTimeAccumulator = d2 - SOLVER_TIMESTEP_SEC;
                if (spring.mTimeAccumulator < SOLVER_TIMESTEP_SEC) {
                    PhysicsState physicsState2 = spring.mPreviousState;
                    physicsState2.position = d6;
                    physicsState2.velocity = d7;
                }
                d2 = spring.mEndValue;
                d8 = ((d2 - d8) * d4) - (d5 * d7);
                double d10 = d7 + ((d8 * SOLVER_TIMESTEP_SEC) * 0.5d);
                d9 = ((d2 - (((d7 * SOLVER_TIMESTEP_SEC) * 0.5d) + d6)) * d4) - (d5 * d10);
                double d11 = d7 + ((d9 * SOLVER_TIMESTEP_SEC) * 0.5d);
                double d12 = ((d2 - (d6 + ((d10 * SOLVER_TIMESTEP_SEC) * 0.5d))) * d4) - (d5 * d11);
                double d13 = d6 + (d11 * SOLVER_TIMESTEP_SEC);
                double d14 = d7 + (d12 * SOLVER_TIMESTEP_SEC);
                d6 += (((d7 + ((d10 + d11) * 2.0d)) + d14) * 0.16666666666666666d) * SOLVER_TIMESTEP_SEC;
                d7 += (((d8 + ((d9 + d12) * 2.0d)) + (((d2 - d13) * d4) - (d5 * d14))) * 0.16666666666666666d) * SOLVER_TIMESTEP_SEC;
                d8 = d13;
                d9 = d14;
            }
            PhysicsState physicsState3 = spring.mTempState;
            physicsState3.position = d8;
            physicsState3.velocity = d9;
            physicsState3 = spring.mCurrentState;
            physicsState3.position = d6;
            physicsState3.velocity = d7;
            if (d2 > 0.0d) {
                interpolate(d2 / SOLVER_TIMESTEP_SEC);
            }
            boolean z2 = true;
            if (isAtRest() || (spring.mOvershootClampingEnabled && isOvershooting())) {
                if (d4 > 0.0d) {
                    d4 = spring.mEndValue;
                    spring.mStartValue = d4;
                    spring.mCurrentState.position = d4;
                } else {
                    spring.mEndValue = spring.mCurrentState.position;
                    spring.mStartValue = spring.mEndValue;
                }
                setVelocity(0.0d);
                z = true;
            }
            if (spring.mWasAtRest) {
                spring.mWasAtRest = false;
                obj = 1;
            } else {
                obj = null;
            }
            if (z) {
                spring.mWasAtRest = true;
            } else {
                z2 = false;
            }
            Iterator it = spring.mListeners.iterator();
            while (it.hasNext()) {
                SpringListener springListener = (SpringListener) it.next();
                if (obj != null) {
                    springListener.onSpringActivate(spring);
                }
                springListener.onSpringUpdate(spring);
                if (z2) {
                    springListener.onSpringAtRest(spring);
                }
            }
        }
    }

    public boolean systemShouldAdvance() {
        if (isAtRest()) {
            if (wasAtRest()) {
                return false;
            }
        }
        return true;
    }

    public boolean wasAtRest() {
        return this.mWasAtRest;
    }

    public boolean isAtRest() {
        return Math.abs(this.mCurrentState.velocity) <= this.mRestSpeedThreshold && (getDisplacementDistanceForState(this.mCurrentState) <= this.mDisplacementFromRestThreshold || this.mSpringConfig.tension == 0.0d);
    }

    public Spring setAtRest() {
        PhysicsState physicsState = this.mCurrentState;
        double d = physicsState.position;
        this.mEndValue = d;
        this.mTempState.position = d;
        physicsState.velocity = 0.0d;
        return this;
    }

    private void interpolate(double d) {
        PhysicsState physicsState = this.mCurrentState;
        double d2 = physicsState.position * d;
        PhysicsState physicsState2 = this.mPreviousState;
        double d3 = 1.0d - d;
        physicsState.position = d2 + (physicsState2.position * d3);
        physicsState.velocity = (physicsState.velocity * d) + (physicsState2.velocity * d3);
    }

    public Spring addListener(SpringListener springListener) {
        if (springListener != null) {
            this.mListeners.add(springListener);
            return this;
        }
        throw new IllegalArgumentException("newListener is required");
    }

    public Spring removeListener(SpringListener springListener) {
        if (springListener != null) {
            this.mListeners.remove(springListener);
            return this;
        }
        throw new IllegalArgumentException("listenerToRemove is required");
    }

    public Spring removeAllListeners() {
        this.mListeners.clear();
        return this;
    }

    public boolean currentValueIsApproximately(double d) {
        return Math.abs(getCurrentValue() - d) <= getRestDisplacementThreshold() ? Double.MIN_VALUE : 0.0d;
    }
}
