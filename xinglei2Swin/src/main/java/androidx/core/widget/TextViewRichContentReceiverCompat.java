package androidx.core.widget;

import android.content.ClipData;
import android.os.Build.VERSION;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.iceteck.silicompressorr.FileUtils;
import com.seven.movie.common.utils.IOUtils;
import java.util.Collections;
import java.util.Set;

public abstract class TextViewRichContentReceiverCompat extends RichContentReceiverCompat<TextView> {
    private static final Set<String> MIME_TYPES_ALL_TEXT = Collections.singleton(FileUtils.MIME_TYPE_TEXT);

    @NonNull
    public Set<String> getSupportedMimeTypes() {
        return MIME_TYPES_ALL_TEXT;
    }

    public boolean onReceive(@NonNull TextView textView, @NonNull ClipData clipData, int i, int i2) {
        if (i == 1 && supports(clipData.getDescription()) == 0) {
            return false;
        }
        Editable editable = (Editable) textView.getText();
        textView = textView.getContext();
        boolean z = false;
        for (int i3 = 0; i3 < clipData.getItemCount(); i3++) {
            CharSequence coerceToText;
            if ((i2 & 1) != 0) {
                coerceToText = clipData.getItemAt(i3).coerceToText(textView);
                if (coerceToText instanceof Spanned) {
                    coerceToText = coerceToText.toString();
                }
            } else if (VERSION.SDK_INT >= 16) {
                coerceToText = clipData.getItemAt(i3).coerceToStyledText(textView);
            } else {
                coerceToText = clipData.getItemAt(i3).coerceToText(textView);
            }
            if (coerceToText != null) {
                if (z) {
                    editable.insert(Selection.getSelectionEnd(editable), IOUtils.LINE_SEPARATOR_UNIX);
                    editable.insert(Selection.getSelectionEnd(editable), coerceToText);
                } else {
                    int selectionStart = Selection.getSelectionStart(editable);
                    int selectionEnd = Selection.getSelectionEnd(editable);
                    int max = Math.max(0, Math.min(selectionStart, selectionEnd));
                    selectionStart = Math.max(0, Math.max(selectionStart, selectionEnd));
                    Selection.setSelection(editable, selectionStart);
                    editable.replace(max, selectionStart, coerceToText);
                    z = true;
                }
            }
        }
        return z;
    }
}
