package com.noober.background.drawable;

import android.content.res.TypedArray;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.StyleableRes;
import com.noober.background.C2514R;

/* loaded from: classes6.dex */
public class AnimationDrawableCreator implements ICreateDrawable {
    public TypedArray animationTa;
    public int duration = 0;
    public AnimationDrawable drawable = new AnimationDrawable();

    public AnimationDrawableCreator(TypedArray typedArray) {
        this.animationTa = typedArray;
    }

    private void addFrame(@StyleableRes int i, @StyleableRes int i2) {
        Drawable drawable;
        if (this.animationTa.hasValue(i) && (drawable = this.animationTa.getDrawable(i)) != null) {
            if (this.animationTa.hasValue(i2)) {
                this.drawable.addFrame(drawable, this.animationTa.getInt(i2, 0));
            } else {
                this.drawable.addFrame(drawable, this.duration);
            }
        }
    }

    @Override // com.noober.background.drawable.ICreateDrawable
    public AnimationDrawable create() {
        Drawable drawable;
        for (int i = 0; i < this.animationTa.getIndexCount(); i++) {
            int index = this.animationTa.getIndex(i);
            if (index == C2514R.styleable.bl_anim_bl_duration) {
                this.duration = this.animationTa.getInt(index, 0);
            } else if (index == C2514R.styleable.bl_anim_bl_oneshot) {
                this.drawable.setOneShot(this.animationTa.getBoolean(index, false));
            }
        }
        if (this.animationTa.hasValue(C2514R.styleable.bl_anim_bl_frame_drawable_item0) && (drawable = this.animationTa.getDrawable(C2514R.styleable.bl_anim_bl_frame_drawable_item0)) != null) {
            if (this.animationTa.hasValue(C2514R.styleable.bl_anim_bl_duration_item0)) {
                this.drawable.addFrame(drawable, this.animationTa.getInt(C2514R.styleable.bl_anim_bl_duration_item0, 0));
            } else {
                this.drawable.addFrame(drawable, this.duration);
            }
        }
        addFrame(C2514R.styleable.bl_anim_bl_frame_drawable_item0, C2514R.styleable.bl_anim_bl_duration_item0);
        addFrame(C2514R.styleable.bl_anim_bl_frame_drawable_item1, C2514R.styleable.bl_anim_bl_duration_item1);
        addFrame(C2514R.styleable.bl_anim_bl_frame_drawable_item2, C2514R.styleable.bl_anim_bl_duration_item2);
        addFrame(C2514R.styleable.bl_anim_bl_frame_drawable_item3, C2514R.styleable.bl_anim_bl_duration_item3);
        addFrame(C2514R.styleable.bl_anim_bl_frame_drawable_item4, C2514R.styleable.bl_anim_bl_duration_item4);
        addFrame(C2514R.styleable.bl_anim_bl_frame_drawable_item5, C2514R.styleable.bl_anim_bl_duration_item5);
        addFrame(C2514R.styleable.bl_anim_bl_frame_drawable_item6, C2514R.styleable.bl_anim_bl_duration_item6);
        addFrame(C2514R.styleable.bl_anim_bl_frame_drawable_item7, C2514R.styleable.bl_anim_bl_duration_item7);
        addFrame(C2514R.styleable.bl_anim_bl_frame_drawable_item8, C2514R.styleable.bl_anim_bl_duration_item8);
        addFrame(C2514R.styleable.bl_anim_bl_frame_drawable_item9, C2514R.styleable.bl_anim_bl_duration_item9);
        addFrame(C2514R.styleable.bl_anim_bl_frame_drawable_item10, C2514R.styleable.bl_anim_bl_duration_item10);
        addFrame(C2514R.styleable.bl_anim_bl_frame_drawable_item11, C2514R.styleable.bl_anim_bl_duration_item11);
        addFrame(C2514R.styleable.bl_anim_bl_frame_drawable_item12, C2514R.styleable.bl_anim_bl_duration_item12);
        addFrame(C2514R.styleable.bl_anim_bl_frame_drawable_item13, C2514R.styleable.bl_anim_bl_duration_item13);
        addFrame(C2514R.styleable.bl_anim_bl_frame_drawable_item14, C2514R.styleable.bl_anim_bl_duration_item14);
        return this.drawable;
    }
}
