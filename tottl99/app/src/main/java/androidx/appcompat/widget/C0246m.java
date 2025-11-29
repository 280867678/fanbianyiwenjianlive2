package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import p006b.p028g.p037k.C1063h;

/* renamed from: androidx.appcompat.widget.m */
/* loaded from: classes.dex */
final class C0246m {

    /* renamed from: a */
    private TextView f1215a;

    /* renamed from: b */
    private TextClassifier f1216b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0246m(TextView textView) {
        this.f1215a = (TextView) C1063h.m5965c(textView);
    }

    /* renamed from: a */
    public TextClassifier mo1789a() {
        TextClassifier textClassifier = this.f1216b;
        if (textClassifier == null) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) this.f1215a.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
        return textClassifier;
    }

    /* renamed from: b */
    public void mo1790b(TextClassifier textClassifier) {
        this.f1216b = textClassifier;
    }
}
