package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p271i.C2347a;
import tencent.p333k.AppCompatResources;
import tencent.p488p.AppCompatTextHelper;
import tencent.p488p.ThemeUtils;
import tencent.p488p.TintContextWrapper;
import tencent.p488p.TintTypedArray;

/* loaded from: classes.dex */
public class AppCompatCheckedTextView extends CheckedTextView {

    /* renamed from: b */
    public static final int[] f253b = {16843016};

    /* renamed from: a */
    public final AppCompatTextHelper f254a;

    public AppCompatCheckedTextView(Context context) {
        this(context, null);
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatTextHelper oVar = this.f254a;
        if (oVar != null) {
            oVar.m5145b();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        C2347a.m8218a(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(AppCompatResources.m7561a(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AppOpsManagerCompat.m9008J(this, callback));
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        AppCompatTextHelper oVar = this.f254a;
        if (oVar != null) {
            oVar.m5141f(context, i);
        }
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16843720);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TintContextWrapper.m5177a(context);
        ThemeUtils.m5197a(this, getContext());
        AppCompatTextHelper oVar = new AppCompatTextHelper(this);
        this.f254a = oVar;
        oVar.m5142e(attributeSet, i);
        oVar.m5145b();
        TintTypedArray r = TintTypedArray.m5157r(getContext(), attributeSet, f253b, i, 0);
        setCheckMarkDrawable(r.m5168g(0));
        r.f16731b.recycle();
    }
}
