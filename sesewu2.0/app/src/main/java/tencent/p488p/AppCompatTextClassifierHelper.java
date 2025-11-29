package tencent.p488p;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* renamed from: tencent.p.n */
/* loaded from: classes.dex */
public final class AppCompatTextClassifierHelper {

    /* renamed from: a */
    public TextView f16759a;

    /* renamed from: b */
    public TextClassifier f16760b;

    public AppCompatTextClassifierHelper(TextView textView) {
        this.f16759a = textView;
    }

    /* renamed from: a */
    public TextClassifier m5147a() {
        TextClassifier textClassifier = this.f16760b;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) this.f16759a.getContext().getSystemService(TextClassificationManager.class);
        if (textClassificationManager != null) {
            return textClassificationManager.getTextClassifier();
        }
        return TextClassifier.NO_OP;
    }
}
