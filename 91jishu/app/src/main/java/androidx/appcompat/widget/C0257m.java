package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import p006b.p028g.p037k.C1081h;

/* renamed from: androidx.appcompat.widget.m */
/* loaded from: classes.dex */
final class C0257m {

    /* renamed from: a */
    private TextView f1215a;

    /* renamed from: b */
    private TextClassifier f1216b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0257m(TextView textView) {
        this.f1215a = (TextView) C1081h.m21851c(textView);
    }

    /* renamed from: a */
    public TextClassifier m25645a() {
        TextClassifier textClassifier = this.f1216b;
        if (textClassifier == null) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) this.f1215a.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
        return textClassifier;
    }

    /* renamed from: b */
    public void m25644b(TextClassifier textClassifier) {
        this.f1216b = textClassifier;
    }
}
