package androidx.constraintlayout.motion.utils;

import android.util.Log;
import androidx.constraintlayout.motion.widget.MotionInterpolator;

public class StopLogic extends MotionInterpolator {
    private boolean mBackwards = false;
    private float mLastPosition;
    private int mNumberOfStages;
    private float mStage1Duration;
    private float mStage1EndPosition;
    private float mStage1Velocity;
    private float mStage2Duration;
    private float mStage2EndPosition;
    private float mStage2Velocity;
    private float mStage3Duration;
    private float mStage3EndPosition;
    private float mStage3Velocity;
    private float mStartPosition;
    private String mType;

    public void debug(String str, String str2, float f) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append(" ===== ");
        stringBuilder.append(this.mType);
        Log.v(str, stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append(this.mBackwards ? "backwards" : "forward ");
        stringBuilder.append(" time = ");
        stringBuilder.append(f);
        stringBuilder.append("  stages ");
        stringBuilder.append(this.mNumberOfStages);
        Log.v(str, stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        String str3 = " dur ";
        stringBuilder.append(str3);
        stringBuilder.append(this.mStage1Duration);
        String str4 = " vel ";
        stringBuilder.append(str4);
        stringBuilder.append(this.mStage1Velocity);
        String str5 = " pos ";
        stringBuilder.append(str5);
        stringBuilder.append(this.mStage1EndPosition);
        Log.v(str, stringBuilder.toString());
        if (this.mNumberOfStages > 1) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(str3);
            stringBuilder.append(this.mStage2Duration);
            stringBuilder.append(str4);
            stringBuilder.append(this.mStage2Velocity);
            stringBuilder.append(str5);
            stringBuilder.append(this.mStage2EndPosition);
            Log.v(str, stringBuilder.toString());
        }
        if (this.mNumberOfStages > 2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(str3);
            stringBuilder.append(this.mStage3Duration);
            stringBuilder.append(str4);
            stringBuilder.append(this.mStage3Velocity);
            stringBuilder.append(str5);
            stringBuilder.append(this.mStage3EndPosition);
            Log.v(str, stringBuilder.toString());
        }
        float f2 = this.mStage1Duration;
        if (f <= f2) {
            f = new StringBuilder();
            f.append(str2);
            f.append("stage 0");
            Log.v(str, f.toString());
            return;
        }
        int i = this.mNumberOfStages;
        if (i == 1) {
            f = new StringBuilder();
            f.append(str2);
            f.append("end stage 0");
            Log.v(str, f.toString());
            return;
        }
        f -= f2;
        f2 = this.mStage2Duration;
        if (f < f2) {
            f = new StringBuilder();
            f.append(str2);
            f.append(" stage 1");
            Log.v(str, f.toString());
        } else if (i == 2) {
            f = new StringBuilder();
            f.append(str2);
            f.append("end stage 1");
            Log.v(str, f.toString());
        } else if (f - f2 < this.mStage3Duration) {
            f = new StringBuilder();
            f.append(str2);
            f.append(" stage 2");
            Log.v(str, f.toString());
        } else {
            f = new StringBuilder();
            f.append(str2);
            f.append(" end stage 2");
            Log.v(str, f.toString());
        }
    }

    public float getVelocity(float f) {
        float f2 = this.mStage1Duration;
        if (f <= f2) {
            float f3 = this.mStage1Velocity;
            return f3 + (((this.mStage2Velocity - f3) * f) / f2);
        }
        int i = this.mNumberOfStages;
        if (i == 1) {
            return 0.0f;
        }
        f -= f2;
        f2 = this.mStage2Duration;
        if (f < f2) {
            f3 = this.mStage2Velocity;
            return f3 + (((this.mStage3Velocity - f3) * f) / f2);
        } else if (i == 2) {
            return this.mStage2EndPosition;
        } else {
            f -= f2;
            f2 = this.mStage3Duration;
            if (f >= f2) {
                return this.mStage3EndPosition;
            }
            f3 = this.mStage3Velocity;
            return f3 - ((f * f3) / f2);
        }
    }

    private float calcY(float f) {
        float f2 = this.mStage1Duration;
        if (f <= f2) {
            float f3 = this.mStage1Velocity;
            return (f3 * f) + ((((this.mStage2Velocity - f3) * f) * f) / (f2 * 2.0f));
        }
        int i = this.mNumberOfStages;
        if (i == 1) {
            return this.mStage1EndPosition;
        }
        f -= f2;
        f2 = this.mStage2Duration;
        float f4;
        if (f < f2) {
            f3 = this.mStage1EndPosition;
            f4 = this.mStage2Velocity;
            return (f3 + (f4 * f)) + ((((this.mStage3Velocity - f4) * f) * f) / (f2 * 2.0f));
        } else if (i == 2) {
            return this.mStage2EndPosition;
        } else {
            f -= f2;
            f2 = this.mStage3Duration;
            if (f >= f2) {
                return this.mStage3EndPosition;
            }
            f3 = this.mStage2EndPosition;
            f4 = this.mStage3Velocity;
            return (f3 + (f4 * f)) - (((f4 * f) * f) / (f2 * 2.0f));
        }
    }

    public void config(float f, float f2, float f3, float f4, float f5, float f6) {
        this.mStartPosition = f;
        this.mBackwards = f > f2;
        if (this.mBackwards) {
            setup(-f3, f - f2, f5, f6, f4);
        } else {
            setup(f3, f2 - f, f5, f6, f4);
        }
    }

    public float getInterpolation(float f) {
        float calcY = calcY(f);
        this.mLastPosition = f;
        return this.mBackwards != null ? this.mStartPosition - calcY : this.mStartPosition + calcY;
    }

    public float getVelocity() {
        return getVelocity(this.mLastPosition);
    }

    private void setup(float f, float f2, float f3, float f4, float f5) {
        if (f == 0.0f) {
            f = 1.0E-4f;
        }
        this.mStage1Velocity = f;
        float f6 = f / f3;
        float f7 = (f6 * f) / 2.0f;
        if (f < 0.0f) {
            f5 = (float) Math.sqrt((double) ((f2 - ((((-f) / f3) * f) / 2.0f)) * f3));
            if (f5 < f4) {
                this.mType = "backward accelerate, decelerate";
                this.mNumberOfStages = 2;
                this.mStage1Velocity = f;
                this.mStage2Velocity = f5;
                this.mStage3Velocity = 0.0f;
                this.mStage1Duration = (f5 - f) / f3;
                this.mStage2Duration = f5 / f3;
                this.mStage1EndPosition = ((f + f5) * this.mStage1Duration) / 2.0f;
                this.mStage2EndPosition = f2;
                this.mStage3EndPosition = f2;
                return;
            }
            this.mType = "backward accelerate cruse decelerate";
            this.mNumberOfStages = 3;
            this.mStage1Velocity = f;
            this.mStage2Velocity = f4;
            this.mStage3Velocity = f4;
            this.mStage1Duration = (f4 - f) / f3;
            this.mStage3Duration = f4 / f3;
            f = ((f + f4) * this.mStage1Duration) / 2.0f;
            f3 = (this.mStage3Duration * f4) / 2.0f;
            this.mStage2Duration = ((f2 - f) - f3) / f4;
            this.mStage1EndPosition = f;
            this.mStage2EndPosition = f2 - f3;
            this.mStage3EndPosition = f2;
        } else if (f7 >= f2) {
            this.mType = "hard stop";
            float f8 = (2.0f * f2) / f;
            this.mNumberOfStages = 1;
            this.mStage1Velocity = f;
            this.mStage2Velocity = 0.0f;
            this.mStage1EndPosition = f2;
            this.mStage1Duration = f8;
        } else {
            f7 = f2 - f7;
            float f9 = f7 / f;
            if (f9 + f6 < f5) {
                this.mType = "cruse decelerate";
                this.mNumberOfStages = 2;
                this.mStage1Velocity = f;
                this.mStage2Velocity = f;
                this.mStage3Velocity = 0.0f;
                this.mStage1EndPosition = f7;
                this.mStage2EndPosition = f2;
                this.mStage1Duration = f9;
                this.mStage2Duration = f6;
                return;
            }
            f5 = (float) Math.sqrt((double) ((f3 * f2) + ((f * f) / 2.0f)));
            f6 = (f5 - f) / f3;
            this.mStage1Duration = f6;
            f7 = f5 / f3;
            this.mStage2Duration = f7;
            if (f5 < f4) {
                this.mType = "accelerate decelerate";
                this.mNumberOfStages = 2;
                this.mStage1Velocity = f;
                this.mStage2Velocity = f5;
                this.mStage3Velocity = 0.0f;
                this.mStage1Duration = f6;
                this.mStage2Duration = f7;
                this.mStage1EndPosition = ((f + f5) * this.mStage1Duration) / 2.0f;
                this.mStage2EndPosition = f2;
                return;
            }
            this.mType = "accelerate cruse decelerate";
            this.mNumberOfStages = 3;
            this.mStage1Velocity = f;
            this.mStage2Velocity = f4;
            this.mStage3Velocity = f4;
            this.mStage1Duration = (f4 - f) / f3;
            this.mStage3Duration = f4 / f3;
            f = ((f + f4) * this.mStage1Duration) / 2.0f;
            f3 = (this.mStage3Duration * f4) / 2.0f;
            this.mStage2Duration = ((f2 - f) - f3) / f4;
            this.mStage1EndPosition = f;
            this.mStage2EndPosition = f2 - f3;
            this.mStage3EndPosition = f2;
        }
    }
}
