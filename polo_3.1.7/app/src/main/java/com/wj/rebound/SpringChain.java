package com.wj.rebound;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public class SpringChain implements SpringListener {
    public static final int DEFAULT_ATTACHMENT_FRICTION = 10;
    public static final int DEFAULT_ATTACHMENT_TENSION = 70;
    public static final int DEFAULT_MAIN_FRICTION = 6;
    public static final int DEFAULT_MAIN_TENSION = 40;
    public final SpringConfig mAttachmentSpringConfig;
    public int mControlSpringIndex;
    public final CopyOnWriteArrayList<SpringListener> mListeners;
    public final SpringConfig mMainSpringConfig;
    public final SpringSystem mSpringSystem;
    public final CopyOnWriteArrayList<Spring> mSprings;
    public static final SpringConfigRegistry registry = SpringConfigRegistry.getInstance();
    public static int id = 0;

    public SpringChain() {
        this(40, 6, 70, 10);
    }

    public static SpringChain create() {
        return new SpringChain();
    }

    public SpringChain addSpring(SpringListener springListener) {
        this.mSprings.add(this.mSpringSystem.createSpring().addListener(this).setSpringConfig(this.mAttachmentSpringConfig));
        this.mListeners.add(springListener);
        return this;
    }

    public List<Spring> getAllSprings() {
        return this.mSprings;
    }

    public SpringConfig getAttachmentSpringConfig() {
        return this.mAttachmentSpringConfig;
    }

    public Spring getControlSpring() {
        return this.mSprings.get(this.mControlSpringIndex);
    }

    public SpringConfig getMainSpringConfig() {
        return this.mMainSpringConfig;
    }

    @Override // com.wj.rebound.SpringListener
    public void onSpringActivate(Spring spring) {
        this.mListeners.get(this.mSprings.indexOf(spring)).onSpringActivate(spring);
    }

    @Override // com.wj.rebound.SpringListener
    public void onSpringAtRest(Spring spring) {
        this.mListeners.get(this.mSprings.indexOf(spring)).onSpringAtRest(spring);
    }

    @Override // com.wj.rebound.SpringListener
    public void onSpringEndStateChange(Spring spring) {
        this.mListeners.get(this.mSprings.indexOf(spring)).onSpringEndStateChange(spring);
    }

    @Override // com.wj.rebound.SpringListener
    public void onSpringUpdate(Spring spring) {
        int i2;
        int i3;
        int indexOf = this.mSprings.indexOf(spring);
        SpringListener springListener = this.mListeners.get(indexOf);
        int i4 = this.mControlSpringIndex;
        if (indexOf == i4) {
            i2 = indexOf - 1;
            i3 = indexOf + 1;
        } else if (indexOf < i4) {
            i2 = indexOf - 1;
            i3 = -1;
        } else {
            i3 = indexOf > i4 ? indexOf + 1 : -1;
            i2 = -1;
        }
        if (i3 > -1 && i3 < this.mSprings.size()) {
            this.mSprings.get(i3).setEndValue(spring.getCurrentValue());
        }
        if (i2 > -1 && i2 < this.mSprings.size()) {
            this.mSprings.get(i2).setEndValue(spring.getCurrentValue());
        }
        springListener.onSpringUpdate(spring);
    }

    public SpringChain setControlSpringIndex(int i2) {
        this.mControlSpringIndex = i2;
        if (this.mSprings.get(this.mControlSpringIndex) == null) {
            return null;
        }
        for (Spring spring : this.mSpringSystem.getAllSprings()) {
            spring.setSpringConfig(this.mAttachmentSpringConfig);
        }
        getControlSpring().setSpringConfig(this.mMainSpringConfig);
        return this;
    }

    public SpringChain(int i2, int i3, int i4, int i5) {
        this.mSpringSystem = SpringSystem.create();
        this.mListeners = new CopyOnWriteArrayList<>();
        this.mSprings = new CopyOnWriteArrayList<>();
        this.mControlSpringIndex = -1;
        this.mMainSpringConfig = SpringConfig.fromOrigamiTensionAndFriction(i2, i3);
        this.mAttachmentSpringConfig = SpringConfig.fromOrigamiTensionAndFriction(i4, i5);
        SpringConfigRegistry springConfigRegistry = registry;
        SpringConfig springConfig = this.mMainSpringConfig;
        StringBuilder sb = new StringBuilder();
        sb.append("main spring ");
        int i6 = id;
        id = i6 + 1;
        sb.append(i6);
        springConfigRegistry.addSpringConfig(springConfig, sb.toString());
        SpringConfigRegistry springConfigRegistry2 = registry;
        SpringConfig springConfig2 = this.mAttachmentSpringConfig;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("attachment spring ");
        int i7 = id;
        id = i7 + 1;
        sb2.append(i7);
        springConfigRegistry2.addSpringConfig(springConfig2, sb2.toString());
    }

    public static SpringChain create(int i2, int i3, int i4, int i5) {
        return new SpringChain(i2, i3, i4, i5);
    }
}
