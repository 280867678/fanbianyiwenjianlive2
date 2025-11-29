package a.b.i;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a  reason: collision with root package name */
    public TextView f487a;

    /* renamed from: b  reason: collision with root package name */
    public TextClassifier f488b;

    public x(TextView textView) {
        this.f487a = textView;
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f488b;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) this.f487a.getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }
}
