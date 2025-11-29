package com.tomatolive.library.ui.view.widget.heard.animation;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.support.graphics.drawable.PathInterpolatorCompat;
import android.view.View;
import android.view.ViewGroup;
import com.tomatolive.library.R$dimen;
import com.tomatolive.library.R$styleable;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public abstract class RxAbstractPathAnimator {
    protected final Config mConfig;
    private final Random mRandom = new Random();

    /* loaded from: classes2.dex */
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

        public static Config fromTypeArray(TypedArray typedArray) {
            Config config = new Config();
            Resources resources = typedArray.getResources();
            config.initX = (int) typedArray.getDimension(R$styleable.RxHeartLayout_initX, resources.getDimensionPixelOffset(R$dimen.heart_anim_init_x));
            config.initY = (int) typedArray.getDimension(R$styleable.RxHeartLayout_initY, resources.getDimensionPixelOffset(R$dimen.heart_anim_init_y));
            config.xRand = (int) typedArray.getDimension(R$styleable.RxHeartLayout_xRand, resources.getDimensionPixelOffset(R$dimen.heart_anim_bezier_x_rand));
            config.animLength = (int) typedArray.getDimension(R$styleable.RxHeartLayout_animLength, resources.getDimensionPixelOffset(R$dimen.heart_anim_length));
            config.animLengthRand = (int) typedArray.getDimension(R$styleable.RxHeartLayout_animLengthRand, resources.getDimensionPixelOffset(R$dimen.heart_anim_length_rand));
            config.bezierFactor = typedArray.getInteger(R$styleable.RxHeartLayout_bezierFactor, 6);
            config.xPointFactor = (int) typedArray.getDimension(R$styleable.RxHeartLayout_xPointFactor, resources.getDimensionPixelOffset(R$dimen.heart_anim_x_point_factor));
            config.heartWidth = (int) typedArray.getDimension(R$styleable.RxHeartLayout_heart_width, resources.getDimensionPixelOffset(R$dimen.heart_size_width));
            config.heartHeight = (int) typedArray.getDimension(R$styleable.RxHeartLayout_heart_height, resources.getDimensionPixelOffset(R$dimen.heart_size_height));
            config.animDuration = typedArray.getInteger(R$styleable.RxHeartLayout_anim_duration, PathInterpolatorCompat.MAX_NUM_POINTS);
            return config;
        }
    }

    public RxAbstractPathAnimator(Config config) {
        this.mConfig = config;
    }

    public Path createPath(AtomicInteger atomicInteger, View view, int i) {
        Random random = this.mRandom;
        int nextInt = random.nextInt(this.mConfig.xRand);
        int nextInt2 = random.nextInt(this.mConfig.xRand);
        int height = view.getHeight() - this.mConfig.initY;
        Config config = this.mConfig;
        int intValue = (atomicInteger.intValue() * 15) + (config.animLength * i) + random.nextInt(config.animLengthRand);
        Config config2 = this.mConfig;
        int i2 = intValue / config2.bezierFactor;
        int i3 = config2.xPointFactor;
        int i4 = nextInt + i3;
        int i5 = i3 + nextInt2;
        int i6 = height - intValue;
        int i7 = height - (intValue / 2);
        Path path = new Path();
        path.moveTo(this.mConfig.initX, height);
        float f = height - i2;
        float f2 = i4;
        float f3 = i7;
        path.cubicTo(this.mConfig.initX, f, f2, i7 + i2, f2, f3);
        path.moveTo(f2, f3);
        float f4 = i5;
        path.cubicTo(f2, i7 - i2, f4, i2 + i6, f4, i6);
        return path;
    }

    public float randomRotation() {
        return (this.mRandom.nextFloat() * 28.6f) - 14.3f;
    }

    public abstract void start(View view, ViewGroup viewGroup);
}
