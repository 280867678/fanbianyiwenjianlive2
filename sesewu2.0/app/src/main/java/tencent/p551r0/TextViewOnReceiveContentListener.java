package tencent.p551r0;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import tencent.p458o0.ContentInfoCompat;
import tencent.p458o0.OnReceiveContentListener;

/* renamed from: tencent.r0.f */
/* loaded from: classes.dex */
public final class TextViewOnReceiveContentListener implements OnReceiveContentListener {
    /* renamed from: b */
    public static CharSequence m4452b(Context context, ClipData.Item item, int i) {
        if ((i & 1) == 0) {
            return item.coerceToStyledText(context);
        }
        CharSequence coerceToText = item.coerceToText(context);
        return coerceToText instanceof Spanned ? coerceToText.toString() : coerceToText;
    }

    /* renamed from: c */
    public static void m4451c(Editable editable, CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int max = Math.max(0, Math.min(selectionStart, selectionEnd));
        int max2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, max2);
        editable.replace(max, max2, charSequence);
    }

    @Override // tencent.p458o0.OnReceiveContentListener
    /* renamed from: a */
    public ContentInfoCompat mo4453a(View view, ContentInfoCompat cVar) {
        if (Log.isLoggable("ReceiveContent", 3)) {
            Log.d("ReceiveContent", "onReceive: " + cVar);
        }
        int i = cVar.f15259b;
        if (i == 2) {
            return cVar;
        }
        int i2 = 0;
        if (i == 3) {
            TextView textView = (TextView) view;
            ClipData clipData = cVar.f15258a;
            Context context = textView.getContext();
            int i3 = cVar.f15260c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            while (i2 < clipData.getItemCount()) {
                CharSequence b = m4452b(context, clipData.getItemAt(i2), i3);
                if (b != null) {
                    spannableStringBuilder.append(b);
                }
                i2++;
            }
            m4451c((Editable) textView.getText(), spannableStringBuilder);
            return null;
        }
        ClipData clipData2 = cVar.f15258a;
        int i4 = cVar.f15260c;
        TextView textView2 = (TextView) view;
        Editable editable = (Editable) textView2.getText();
        Context context2 = textView2.getContext();
        boolean z = false;
        while (i2 < clipData2.getItemCount()) {
            CharSequence b2 = m4452b(context2, clipData2.getItemAt(i2), i4);
            if (b2 != null) {
                if (!z) {
                    m4451c(editable, b2);
                    z = true;
                } else {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), b2);
                }
            }
            i2++;
        }
        return null;
    }
}
