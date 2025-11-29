package androidx.core.widget;

import android.content.ClipData;
import android.content.ClipData.Item;
import android.content.ClipDescription;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.core.view.inputmethod.InputConnectionCompat.OnCommitContentListener;
import androidx.core.view.inputmethod.InputContentInfoCompat;
import java.util.Set;

public abstract class RichContentReceiverCompat<T extends View> {
    public static final int FLAG_CONVERT_TO_PLAIN_TEXT = 1;
    public static final int SOURCE_CLIPBOARD = 0;
    public static final int SOURCE_INPUT_METHOD = 1;
    private static final String TAG = "RichContentReceiver";

    @NonNull
    public abstract Set<String> getSupportedMimeTypes();

    public abstract boolean onReceive(@NonNull T t, @NonNull ClipData clipData, int i, int i2);

    @RestrictTo({Scope.LIBRARY})
    public final boolean supports(@NonNull ClipDescription clipDescription) {
        for (String hasMimeType : getSupportedMimeTypes()) {
            if (clipDescription.hasMimeType(hasMimeType)) {
                return true;
            }
        }
        return null;
    }

    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public final void populateEditorInfoContentMimeTypes(@Nullable InputConnection inputConnection, @Nullable EditorInfo editorInfo) {
        if (inputConnection == null) {
            return;
        }
        if (editorInfo != null) {
            EditorInfoCompat.setContentMimeTypes(editorInfo, (String[]) getSupportedMimeTypes().toArray(new String[0]));
        }
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public final OnCommitContentListener buildOnCommitContentListener(@NonNull final T t) {
        return new OnCommitContentListener() {
            public boolean onCommitContent(InputContentInfoCompat inputContentInfoCompat, int i, Bundle bundle) {
                bundle = inputContentInfoCompat.getDescription();
                if ((i & 1) != 0) {
                    try {
                        inputContentInfoCompat.requestPermission();
                    } catch (InputContentInfoCompat inputContentInfoCompat2) {
                        i = new StringBuilder();
                        i.append("Can't insert from IME; requestPermission() failed: ");
                        i.append(inputContentInfoCompat2);
                        Log.w(RichContentReceiverCompat.TAG, i.toString());
                        return false;
                    }
                }
                return RichContentReceiverCompat.this.onReceive(t, new ClipData(bundle, new Item(inputContentInfoCompat2.getContentUri())), 1, 0);
            }
        };
    }
}
