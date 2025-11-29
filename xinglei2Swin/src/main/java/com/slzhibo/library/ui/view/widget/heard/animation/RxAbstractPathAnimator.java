package com.slzhibo.library.ui.view.widget.heard.animation;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import com.slzhibo.library.R;
import com.slzhibo.library.utils.SystemUtils;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class RxAbstractPathAnimator {
    protected final Config mConfig;
    private final Random mRandom = new Random();

    public static class Config {
        public int animDuration;
        public int animLength;
        public int animLengthRand;
        public int bezierFactor;
        public int heartHeight;
        public int heartWidth;
        public int initX;
        public int initY;
        public int xPointFactor;
        public int xRand;

        public static Config defaultConfig(int i, int i2) {
            Config config = new Config();
            config.initX = i;
            config.initY = i2;
            config.xRand = (int) SystemUtils.dp2px(1109393408);
            config.animLength = (int) SystemUtils.dp2px(1120403456);
            config.animLengthRand = (int) SystemUtils.dp2px(1125515264);
            config.bezierFactor = 6;
            config.xPointFactor = (int) SystemUtils.dp2px(30.0f);
            config.heartWidth = (int) SystemUtils.dp2px(30.0f);
            config.heartHeight = (int) SystemUtils.dp2px(30.0f);
            config.animDuration = 3000;
            return config;
        }

        public static Config fromTypeArray(TypedArray typedArray) {
            Config config = new Config();
            Resources resources = typedArray.getResources();
            config.initX = (int) typedArray.getDimension(R.styleable.RxHeartLayout_initX, (float) resources.getDimensionPixelOffset(R.dimen.heart_anim_init_x));
            config.initY = (int) typedArray.getDimension(R.styleable.RxHeartLayout_initY, (float) resources.getDimensionPixelOffset(R.dimen.heart_anim_init_y));
            config.xRand = (int) typedArray.getDimension(R.styleable.RxHeartLayout_xRand, (float) resources.getDimensionPixelOffset(R.dimen.heart_anim_bezier_x_rand));
            config.animLength = (int) typedArray.getDimension(R.styleable.RxHeartLayout_animLength, (float) resources.getDimensionPixelOffset(R.dimen.heart_anim_length));
            config.animLengthRand = (int) typedArray.getDimension(R.styleable.RxHeartLayout_animLengthRand, (float) resources.getDimensionPixelOffset(R.dimen.heart_anim_length_rand));
            config.bezierFactor = typedArray.getInteger(R.styleable.RxHeartLayout_bezierFactor, 6);
            config.xPointFactor = (int) typedArray.getDimension(R.styleable.RxHeartLayout_xPointFactor, (float) resources.getDimensionPixelOffset(R.dimen.heart_anim_x_point_factor));
            config.heartWidth = (int) typedArray.getDimension(R.styleable.RxHeartLayout_heart_width, (float) resources.getDimensionPixelOffset(R.dimen.heart_size_width));
            config.heartHeight = (int) typedArray.getDimension(R.styleable.RxHeartLayout_heart_height, (float) resources.getDimensionPixelOffset(R.dimen.heart_size_height));
            config.animDuration = typedArray.getInteger(R.styleable.RxHeartLayout_anim_duration, 3000);
            return config;
        }
    }

    public abstract void start(boolean z, View view, ViewGroup viewGroup);

    public RxAbstractPathAnimator(Config config) {
        this.mConfig = config;
    }

    public float randomRotation() {
        return (this.mRandom.nextFloat() * 28.6f) - 14.3f;
    }

    public Path createPath(AtomicInteger atomicInteger, View view, int i) {
        view = this.mRandom;
        int nextInt = view.nextInt(this.mConfig.xRand);
        int nextInt2 = view.nextInt(this.mConfig.xRand);
        int i2 = this.mConfig.initY;
        atomicInteger = atomicInteger.intValue() * 15;
        Config config = this.mConfig;
        atomicInteger = (atomicInteger + (config.animLength * i)) + view.nextInt(config.animLengthRand);
        view = this.mConfig;
        i = atomicInteger / view.bezierFactor;
        view = view.xPointFactor;
        nextInt += view;
        view += nextInt2;
        nextInt2 = i2 - atomicInteger;
        atomicInteger = i2 - (atomicInteger / 2);
        Path path = new Path();
        config = this.mConfig;
        path.moveTo((float) config.initX, (float) config.initY);
        float f = (float) nextInt;
        float f2 = (float) atomicInteger;
        Path path2 = path;
        path2.cubicTo((float) this.mConfig.initX, (float) (i2 - i), f, (float) (atomicInteger + i), f, f2);
        path.moveTo(f, f2);
        float f3 = (float) view;
        path2.cubicTo(f, (float) (atomicInteger - i), f3, (float) (i + nextInt2), f3, (float) nextInt2);
        return path;
    }
}
