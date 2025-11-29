package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.p029h.Preconditions;

/* renamed from: androidx.appcompat.widget.k */
/* loaded from: classes.dex */
final class AppCompatTextClassifierHelper {
    @NonNull

    /* renamed from: a */
    private TextView f1606a;
    @Nullable

    /* renamed from: b */
    private TextClassifier f1607b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatTextClassifierHelper(TextView textView) {
        this.f1606a = (TextView) Preconditions.m35564a(textView);
    }

    @RequiresApi(api = 26)
    /* renamed from: a */
    public void m37645a(@Nullable TextClassifier textClassifier) {
        this.f1607b = textClassifier;
    }

    @NonNull
    @RequiresApi(api = 26)
    /* renamed from: a */
    public TextClassifier m37646a() {
        TextClassifier textClassifier = this.f1607b;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) this.f1606a.getContext().getSystemService(TextClassificationManager.class);
        if (textClassificationManager != null) {
            return textClassificationManager.getTextClassifier();
        }
        return TextClassifier.NO_OP;
    }
}
