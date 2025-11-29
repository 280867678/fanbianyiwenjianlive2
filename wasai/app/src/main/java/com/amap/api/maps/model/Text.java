package com.amap.api.maps.model;

import android.graphics.Typeface;
import com.autonavi.amap.mapcore.interfaces.IText;

/* loaded from: classes.dex */
public final class Text {
    public static final int ALIGN_BOTTOM = 16;
    public static final int ALIGN_CENTER_HORIZONTAL = 4;
    public static final int ALIGN_CENTER_VERTICAL = 32;
    public static final int ALIGN_LEFT = 1;
    public static final int ALIGN_RIGHT = 2;
    public static final int ALIGN_TOP = 8;

    /* renamed from: a */
    private IText f12171a;

    public Text(IText iText) {
        this.f12171a = iText;
    }

    public void remove() {
        try {
            this.f12171a.remove();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void destroy() {
        try {
            if (this.f12171a != null) {
                this.f12171a.destroy(true);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public String getId() {
        try {
            return this.f12171a.getId();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void setPosition(LatLng latLng) {
        try {
            this.f12171a.setPosition(latLng);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public LatLng getPosition() {
        try {
            return this.f12171a.getPosition();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void setText(String str) {
        try {
            this.f12171a.setText(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public String getText() {
        try {
            return this.f12171a.getText();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void setBackgroundColor(int i) {
        try {
            this.f12171a.setBackgroundColor(i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public int getBackgroundColor() {
        try {
            return this.f12171a.getBackgroundColor();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public void setFontColor(int i) {
        try {
            this.f12171a.setFontColor(i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public int getFontColor() {
        try {
            return this.f12171a.getFontColor();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public void setFontSize(int i) {
        try {
            this.f12171a.setFontSize(i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public int getFontSize() {
        try {
            return this.f12171a.getFontSize();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public void setTypeface(Typeface typeface) {
        try {
            this.f12171a.setTypeface(typeface);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public Typeface getTypeface() {
        try {
            return this.f12171a.getTypeface();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void setAlign(int i, int i2) {
        try {
            this.f12171a.setAlign(i, i2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public int getAlignX() {
        try {
            return this.f12171a.getAlignX();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public int getAlignY() {
        try {
            return this.f12171a.getAlignY();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public void setVisible(boolean z) {
        try {
            this.f12171a.setVisible(z);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean isVisible() {
        try {
            return this.f12171a.isVisible();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public boolean equals(Object obj) {
        try {
            if (!(obj instanceof Text)) {
                return false;
            }
            return this.f12171a.equalsRemote(((Text) obj).f12171a);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public int hashCode() {
        return this.f12171a.hashCodeRemote();
    }

    public void setObject(Object obj) {
        this.f12171a.setObject(obj);
    }

    public Object getObject() {
        return this.f12171a.getObject();
    }

    public void setRotate(float f) {
        try {
            this.f12171a.setRotateAngle(f);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public float getRotate() {
        return this.f12171a.getRotateAngle();
    }

    public void setZIndex(float f) {
        this.f12171a.setZIndex(f);
    }

    public float getZIndex() {
        return this.f12171a.getZIndex();
    }
}
