package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.p032h.Preconditions;

/* renamed from: androidx.appcompat.widget.k */
/* loaded from: classes.dex */
final class AppCompatTextClassifierHelper {
    @NonNull

    /* renamed from: a */
    private TextView f1600a;
    @Nullable

    /* renamed from: b */
    private TextClassifier f1601b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatTextClassifierHelper(@NonNull TextView textView) {
        this.f1600a = (TextView) Preconditions.m39339a(textView);
    }

    @RequiresApi(api = 26)
    /* renamed from: a */
    public void m42566a(@Nullable TextClassifier textClassifier) {
        this.f1601b = textClassifier;
    }

    @NonNull
    @RequiresApi(api = 26)
    /* renamed from: a */
    public TextClassifier m42567a() {
        TextClassifier textClassifier = this.f1601b;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) this.f1600a.getContext().getSystemService(TextClassificationManager.class);
        if (textClassificationManager != null) {
            return textClassificationManager.getTextClassifier();
        }
        return TextClassifier.NO_OP;
    }
}
