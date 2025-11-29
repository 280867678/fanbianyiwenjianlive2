package co.tinode.tinodesdk.basic.shadow;

import android.graphics.LinearGradient;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0237k;
import co.tinode.tinodesdk.C1908R;

/* loaded from: classes2.dex */
public class ShadowConfig {

    /* loaded from: classes2.dex */
    public static class Builder {
        private int[] mGradientColorArray;
        @AbstractC0209ag
        private float[] mGradientPositions;
        private LinearGradient mLinearGradient;
        private int mOffsetX;
        private int mOffsetY;
        @AbstractC0237k
        private int mColor = C1908R.color.primary_material_dark;
        @AbstractC0237k
        private int mShadowColor = C1908R.color.primary_text_disabled_material_dark;
        private int mRadius = 10;
        private int mShadowRadius = 16;

        public Builder() {
            this.mOffsetX = 0;
            this.mOffsetY = 0;
            this.mOffsetX = 0;
            this.mOffsetY = 0;
        }

        public Builder setColor(@AbstractC0237k int i) {
            this.mColor = i;
            return this;
        }

        public Builder setShadowColor(@AbstractC0237k int i) {
            this.mShadowColor = i;
            return this;
        }

        public Builder setGradientColorArray(@AbstractC0209ag int[] iArr) {
            this.mGradientColorArray = iArr;
            return this;
        }

        public Builder setGradientPositions(@AbstractC0209ag float[] fArr) {
            this.mGradientPositions = fArr;
            return this;
        }

        public Builder setLinearGradient(@AbstractC0209ag LinearGradient linearGradient) {
            this.mLinearGradient = linearGradient;
            return this;
        }

        public Builder setRadius(int i) {
            this.mRadius = i;
            return this;
        }

        public Builder setShadowRadius(int i) {
            this.mShadowRadius = i;
            return this;
        }

        public Builder setOffsetX(int i) {
            this.mOffsetX = i;
            return this;
        }

        public Builder setOffsetY(int i) {
            this.mOffsetY = i;
            return this;
        }

        public CustomShadowBackground builder() {
            return new CustomShadowBackground(this.mColor, this.mGradientColorArray, this.mGradientPositions, this.mShadowColor, this.mLinearGradient, this.mRadius, this.mShadowRadius, this.mOffsetX, this.mOffsetY);
        }
    }
}
