package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import com.qq.ssw6.R;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p271i.C2347a;
import tencent.p458o0.ContentInfoCompat;
import tencent.p458o0.OnReceiveContentViewBehavior;
import tencent.p458o0.ViewCompat;
import tencent.p488p.AppCompatBackgroundHelper;
import tencent.p488p.AppCompatReceiveContentHelper;
import tencent.p488p.AppCompatTextClassifierHelper;
import tencent.p488p.AppCompatTextHelper;
import tencent.p488p.ThemeUtils;
import tencent.p488p.TintContextWrapper;
import tencent.p520q0.InputConnectionCompat;
import tencent.p551r0.TextViewOnReceiveContentListener;

/* loaded from: classes.dex */
public class AppCompatEditText extends EditText implements OnReceiveContentViewBehavior {

    /* renamed from: a */
    public final AppCompatBackgroundHelper f255a;

    /* renamed from: b */
    public final AppCompatTextHelper f256b;

    /* renamed from: c */
    public final AppCompatTextClassifierHelper f257c;

    /* renamed from: d */
    public final TextViewOnReceiveContentListener f258d;

    public AppCompatEditText(Context context) {
        this(context, null);
    }

    @Override // tencent.p458o0.OnReceiveContentViewBehavior
    /* renamed from: a */
    public ContentInfoCompat mo6519a(ContentInfoCompat cVar) {
        return this.f258d.mo4453a(this, cVar);
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper eVar = this.f255a;
        if (eVar != null) {
            eVar.m5213a();
        }
        AppCompatTextHelper oVar = this.f256b;
        if (oVar != null) {
            oVar.m5145b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper eVar = this.f255a;
        if (eVar != null) {
            return eVar.m5212b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper eVar = this.f255a;
        if (eVar != null) {
            return eVar.m5211c();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        AppCompatTextClassifierHelper nVar;
        if (Build.VERSION.SDK_INT >= 28 || (nVar = this.f257c) == null) {
            return super.getTextClassifier();
        }
        return nVar.m5147a();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f256b.m5140g(this, onCreateInputConnection, editorInfo);
        C2347a.m8218a(onCreateInputConnection, editorInfo, this);
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        String[] strArr = (String[]) getTag(R.id.tag_on_receive_content_mime_types);
        if (onCreateInputConnection == null || strArr == null) {
            return onCreateInputConnection;
        }
        editorInfo.contentMimeTypes = strArr;
        return new InputConnectionCompat(onCreateInputConnection, false, new AppCompatReceiveContentHelper(this));
    }

    /* JADX WARN: Finally extract failed */
    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        boolean z = false;
        if (dragEvent.getLocalState() == null) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (((String[]) getTag(R.id.tag_on_receive_content_mime_types)) != null) {
                Context context = getContext();
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                        break;
                    } else if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                if (activity == null) {
                    Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
                } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                    activity.requestDragAndDropPermissions(dragEvent);
                    int offsetForPosition = getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
                    beginBatchEdit();
                    try {
                        Selection.setSelection((Spannable) getText(), offsetForPosition);
                        ViewCompat.m6527l(this, new ContentInfoCompat(new ContentInfoCompat.C3598a(dragEvent.getClipData(), 3)));
                        endBatchEdit();
                        z = true;
                    } catch (Throwable th) {
                        endBatchEdit();
                        throw th;
                    }
                }
            }
        }
        if (z) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        int i2 = 0;
        if (i == 16908322 || i == 16908337) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (((String[]) getTag(R.id.tag_on_receive_content_mime_types)) != null) {
                ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
                ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
                if (primaryClip != null && primaryClip.getItemCount() > 0) {
                    ContentInfoCompat.C3598a aVar = new ContentInfoCompat.C3598a(primaryClip, 1);
                    if (i != 16908322) {
                        i2 = 1;
                    }
                    aVar.f15265c = i2;
                    ViewCompat.m6527l(this, new ContentInfoCompat(aVar));
                }
                i2 = 1;
            }
        }
        if (i2 != 0) {
            return true;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper eVar = this.f255a;
        if (eVar != null) {
            eVar.m5209e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper eVar = this.f255a;
        if (eVar != null) {
            eVar.m5208f(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AppOpsManagerCompat.m9008J(this, callback));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper eVar = this.f255a;
        if (eVar != null) {
            eVar.m5206h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper eVar = this.f255a;
        if (eVar != null) {
            eVar.m5205i(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        AppCompatTextHelper oVar = this.f256b;
        if (oVar != null) {
            oVar.m5141f(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        AppCompatTextClassifierHelper nVar;
        if (Build.VERSION.SDK_INT >= 28 || (nVar = this.f257c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            nVar.f16760b = textClassifier;
        }
    }

    public AppCompatEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.editTextStyle);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        if (Build.VERSION.SDK_INT >= 28) {
            return super.getText();
        }
        return super.getEditableText();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TintContextWrapper.m5177a(context);
        ThemeUtils.m5197a(this, getContext());
        AppCompatBackgroundHelper eVar = new AppCompatBackgroundHelper(this);
        this.f255a = eVar;
        eVar.m5210d(attributeSet, i);
        AppCompatTextHelper oVar = new AppCompatTextHelper(this);
        this.f256b = oVar;
        oVar.m5142e(attributeSet, i);
        oVar.m5145b();
        this.f257c = new AppCompatTextClassifierHelper(this);
        this.f258d = new TextViewOnReceiveContentListener();
    }
}
