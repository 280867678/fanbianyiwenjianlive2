package androidx.core.widget;

import android.content.ClipData;
import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.OnReceiveContentListener;

/* loaded from: classes.dex */
public final class TextViewOnReceiveContentListener implements OnReceiveContentListener {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Api16Impl {
        /* renamed from: a */
        public static CharSequence m39164a(@NonNull Context context, @NonNull ClipData.Item item, int i) {
            if ((i & 1) == 0) {
                return item.coerceToStyledText(context);
            }
            CharSequence coerceToText = item.coerceToText(context);
            return coerceToText instanceof Spanned ? coerceToText.toString() : coerceToText;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class ApiImpl {
        /* renamed from: a */
        public static CharSequence m39163a(@NonNull Context context, @NonNull ClipData.Item item, int i) {
            CharSequence coerceToText = item.coerceToText(context);
            return ((i & 1) == 0 || !(coerceToText instanceof Spanned)) ? coerceToText : coerceToText.toString();
        }
    }

    @Override // androidx.core.view.OnReceiveContentListener
    @Nullable
    /* renamed from: a */
    public ContentInfoCompat mo39166a(@NonNull View view, @NonNull ContentInfoCompat contentInfoCompat) {
        if (Log.isLoggable("ReceiveContent", 3)) {
            Log.d("ReceiveContent", "onReceive: " + contentInfoCompat);
        }
        int c = contentInfoCompat.m39754c();
        if (c == 2) {
            return contentInfoCompat;
        }
        if (c == 3) {
            m39165a((TextView) view, contentInfoCompat);
            return null;
        }
        ClipData a = contentInfoCompat.m39758a();
        int b = contentInfoCompat.m39756b();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z = false;
        for (int i = 0; i < a.getItemCount(); i++) {
            CharSequence a2 = m39168a(context, a.getItemAt(i), b);
            if (a2 != null) {
                if (!z) {
                    m39167a(editable, a2);
                    z = true;
                } else {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), a2);
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public static void m39165a(@NonNull TextView textView, @NonNull ContentInfoCompat contentInfoCompat) {
        m39167a((Editable) textView.getText(), m39169a(contentInfoCompat.m39758a(), textView.getContext(), contentInfoCompat.m39756b()));
    }

    @NonNull
    /* renamed from: a */
    public static CharSequence m39169a(@NonNull ClipData clipData, @NonNull Context context, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i2 = 0; i2 < clipData.getItemCount(); i2++) {
            CharSequence a = m39168a(context, clipData.getItemAt(i2), i);
            if (a != null) {
                spannableStringBuilder.append(a);
            }
        }
        return spannableStringBuilder;
    }

    /* renamed from: a */
    public static CharSequence m39168a(@NonNull Context context, @NonNull ClipData.Item item, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            return Api16Impl.m39164a(context, item, i);
        }
        return ApiImpl.m39163a(context, item, i);
    }

    /* renamed from: a */
    public static void m39167a(@NonNull Editable editable, @NonNull CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int max = Math.max(0, Math.min(selectionStart, selectionEnd));
        int max2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, max2);
        editable.replace(max, max2, charSequence);
    }
}
