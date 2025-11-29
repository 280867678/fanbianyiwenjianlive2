package com.one.cucumber.video.model;

/* loaded from: classes4.dex */
public enum PlaySpeed {
    SLOW(0.75f, "0.75X"),
    NORMAL(1.0f, "1.0X"),
    FAST(1.25f, "1.25X"),
    FASTER(1.5f, "1.5X"),
    FASTEST(2.0f, "2.0X");
    
    private final String displaySpeed;
    private final float speed;

    PlaySpeed(float f, String str) {
        this.speed = f;
        this.displaySpeed = str;
    }

    public float getSpeed() {
        return this.speed;
    }

    public String getDisplaySpeed() {
        return this.displaySpeed;
    }

    public static PlaySpeed from(float f) {
        PlaySpeed[] values;
        for (PlaySpeed playSpeed : values()) {
            if (f == playSpeed.getSpeed()) {
                return playSpeed;
            }
        }
        return NORMAL;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "PlaySpeed{speed=" + this.speed + ", displaySpeed='" + this.displaySpeed + "'}";
    }
}
