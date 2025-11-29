package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Preconditions;

/* loaded from: classes.dex */
public final class AppCompatTextClassifierHelper {
    @NonNull

    /* renamed from: a */
    public TextView f1023a;
    @Nullable

    /* renamed from: b */
    public TextClassifier f1024b;

    public AppCompatTextClassifierHelper(@NonNull TextView textView) {
        Preconditions.m39784a(textView);
        this.f1023a = textView;
    }

    /* renamed from: a */
    public void m41998a(@Nullable TextClassifier textClassifier) {
        this.f1024b = textClassifier;
    }

    @NonNull
    /* renamed from: a */
    public TextClassifier m41999a() {
        TextClassifier textClassifier = this.f1024b;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) this.f1023a.getContext().getSystemService(TextClassificationManager.class);
        if (textClassificationManager != null) {
            return textClassificationManager.getTextClassifier();
        }
        return TextClassifier.NO_OP;
    }
}
