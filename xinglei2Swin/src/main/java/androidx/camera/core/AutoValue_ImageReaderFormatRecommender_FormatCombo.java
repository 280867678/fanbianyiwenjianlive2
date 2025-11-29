package androidx.camera.core;

import com.alipay.sdk.util.i;

final class AutoValue_ImageReaderFormatRecommender_FormatCombo extends FormatCombo {
    private final int imageAnalysisFormat;
    private final int imageCaptureFormat;

    AutoValue_ImageReaderFormatRecommender_FormatCombo(int i, int i2) {
        this.imageCaptureFormat = i;
        this.imageAnalysisFormat = i2;
    }

    int imageCaptureFormat() {
        return this.imageCaptureFormat;
    }

    int imageAnalysisFormat() {
        return this.imageAnalysisFormat;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FormatCombo{imageCaptureFormat=");
        stringBuilder.append(this.imageCaptureFormat);
        stringBuilder.append(", imageAnalysisFormat=");
        stringBuilder.append(this.imageAnalysisFormat);
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FormatCombo)) {
            return false;
        }
        FormatCombo formatCombo = (FormatCombo) obj;
        if (this.imageCaptureFormat != formatCombo.imageCaptureFormat() || this.imageAnalysisFormat != formatCombo.imageAnalysisFormat()) {
            z = false;
        }
        return z;
    }

    public int hashCode() {
        return ((this.imageCaptureFormat ^ 1000003) * 1000003) ^ this.imageAnalysisFormat;
    }
}
