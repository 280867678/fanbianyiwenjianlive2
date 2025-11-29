package com.github.ybq.android.spinkit.sprite;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import com.github.ybq.android.spinkit.animation.AnimationUtils;

/* loaded from: classes.dex */
public abstract class SpriteContainer extends Sprite {

    /* renamed from: E */
    public Sprite[] f13294E = mo31185t();

    /* renamed from: F */
    public int f13295F;

    public SpriteContainer() {
        m31188s();
        mo31186a(this.f13294E);
    }

    @Override // com.github.ybq.android.spinkit.sprite.Sprite
    /* renamed from: a */
    public int mo31193a() {
        return this.f13295F;
    }

    @Override // com.github.ybq.android.spinkit.sprite.Sprite
    /* renamed from: a */
    public void mo31192a(Canvas canvas) {
    }

    /* renamed from: a */
    public void mo31186a(Sprite... spriteArr) {
    }

    @Override // com.github.ybq.android.spinkit.sprite.Sprite
    /* renamed from: b */
    public void mo31191b(int i) {
        this.f13295F = i;
        for (int i2 = 0; i2 < m31189r(); i2++) {
            m31190h(i2).mo31191b(i);
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.Sprite, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        mo31187b(canvas);
    }

    /* renamed from: h */
    public Sprite m31190h(int i) {
        Sprite[] spriteArr = this.f13294E;
        if (spriteArr == null) {
            return null;
        }
        return spriteArr[i];
    }

    @Override // com.github.ybq.android.spinkit.sprite.Sprite, android.graphics.drawable.Animatable
    public boolean isRunning() {
        return AnimationUtils.m31280a(this.f13294E) || super.isRunning();
    }

    @Override // com.github.ybq.android.spinkit.sprite.Sprite, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        for (Sprite sprite : this.f13294E) {
            sprite.setBounds(rect);
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.Sprite
    /* renamed from: p */
    public ValueAnimator mo31184p() {
        return null;
    }

    /* renamed from: r */
    public int m31189r() {
        Sprite[] spriteArr = this.f13294E;
        if (spriteArr == null) {
            return 0;
        }
        return spriteArr.length;
    }

    /* renamed from: s */
    public final void m31188s() {
        Sprite[] spriteArr = this.f13294E;
        if (spriteArr != null) {
            for (Sprite sprite : spriteArr) {
                sprite.setCallback(this);
            }
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.Sprite, android.graphics.drawable.Animatable
    public void start() {
        super.start();
        AnimationUtils.m31278b(this.f13294E);
    }

    @Override // com.github.ybq.android.spinkit.sprite.Sprite, android.graphics.drawable.Animatable
    public void stop() {
        super.stop();
        AnimationUtils.m31277c(this.f13294E);
    }

    /* renamed from: t */
    public abstract Sprite[] mo31185t();

    /* renamed from: b */
    public void mo31187b(Canvas canvas) {
        Sprite[] spriteArr = this.f13294E;
        if (spriteArr != null) {
            for (Sprite sprite : spriteArr) {
                int save = canvas.save();
                sprite.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
    }
}
