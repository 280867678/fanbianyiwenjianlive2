package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.text.Selection;
import android.text.Spannable;
import android.util.Log;
import android.view.DragEvent;
import android.view.View;
import android.view.inputmethod.InputContentInfo;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.inputmethod.InputConnectionCompat;
import androidx.core.view.inputmethod.InputContentInfoCompat;

/* loaded from: classes.dex */
public final class AppCompatReceiveContentHelper {
    /* renamed from: a */
    public static boolean m42025a(@NonNull TextView textView, int i) {
        int i2 = 0;
        if ((i != 16908322 && i != 16908337) || ViewCompat.m39588u(textView) == null) {
            return false;
        }
        ClipboardManager clipboardManager = (ClipboardManager) textView.getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            ContentInfoCompat.Builder builder = new ContentInfoCompat.Builder(primaryClip, 1);
            if (i != 16908322) {
                i2 = 1;
            }
            ViewCompat.m39641a(textView, builder.m39752a(i2).m39753a());
        }
        return true;
    }

    @Nullable
    /* renamed from: b */
    public static Activity m42024b(@NonNull View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    /* loaded from: classes.dex */
    private static final class OnDropApi24Impl {
        /* JADX WARN: Finally extract failed */
        /* renamed from: a */
        public static boolean m42022a(@NonNull DragEvent dragEvent, @NonNull TextView textView, @NonNull Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
            textView.beginBatchEdit();
            try {
                Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
                ViewCompat.m39641a(textView, new ContentInfoCompat.Builder(dragEvent.getClipData(), 3).m39753a());
                textView.endBatchEdit();
                return true;
            } catch (Throwable th) {
                textView.endBatchEdit();
                throw th;
            }
        }

        /* renamed from: a */
        public static boolean m42023a(@NonNull DragEvent dragEvent, @NonNull View view, @NonNull Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            ViewCompat.m39641a(view, new ContentInfoCompat.Builder(dragEvent.getClipData(), 3).m39753a());
            return true;
        }
    }

    /* renamed from: a */
    public static boolean m42026a(@NonNull View view, @NonNull DragEvent dragEvent) {
        if (Build.VERSION.SDK_INT >= 24 && dragEvent.getLocalState() == null && ViewCompat.m39588u(view) != null) {
            Activity b = m42024b(view);
            if (b == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + view);
                return false;
            } else if (dragEvent.getAction() == 1) {
                return !(view instanceof TextView);
            } else {
                if (dragEvent.getAction() == 3) {
                    if (view instanceof TextView) {
                        return OnDropApi24Impl.m42022a(dragEvent, (TextView) view, b);
                    }
                    return OnDropApi24Impl.m42023a(dragEvent, view, b);
                }
            }
        }
        return false;
    }

    @NonNull
    /* renamed from: a */
    public static InputConnectionCompat.OnCommitContentListener m42027a(@NonNull final View view) {
        return new InputConnectionCompat.OnCommitContentListener() { // from class: androidx.appcompat.widget.AppCompatReceiveContentHelper.1
            @Override // androidx.core.view.inputmethod.InputConnectionCompat.OnCommitContentListener
            /* renamed from: a */
            public boolean mo39309a(InputContentInfoCompat inputContentInfoCompat, int i, Bundle bundle) {
                if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
                    try {
                        inputContentInfoCompat.m39304d();
                        InputContentInfo inputContentInfo = (InputContentInfo) inputContentInfoCompat.m39303e();
                        bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                        bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo);
                    } catch (Exception e) {
                        Log.w("ReceiveContent", "Can't insert content from IME; requestPermission() failed", e);
                        return false;
                    }
                }
                return ViewCompat.m39641a(view, new ContentInfoCompat.Builder(new ClipData(inputContentInfoCompat.m39306b(), new ClipData.Item(inputContentInfoCompat.m39308a())), 2).m39751a(inputContentInfoCompat.m39305c()).m39750a(bundle).m39753a()) == null;
            }
        };
    }
}
